// PES2016 Online: standalone TCP matchmaking and isolated two-player relay.
// No third-party dependencies. Build with Go; running the EXE needs no runtime.
package main

import (
 "bytes"
 "errors"
 "flag"
 "fmt"
 "io"
 "log"
 "net"
 "os"
 "os/signal"
 "path/filepath"
 "strconv"
 "sync"
 "time"
)

const buildVersion = "1.0.0"
const publicEndpoint = "88988m63.free.tryportwarp.cc:17019"
const baseGameID = "A4CE1249EAF90C334496E2F0DA602709"
var magic = []byte{'P', '1', '6', 'O', 1}

// Wire format is deliberately identical to the supplied zOnline.java client:
// one unsigned length byte, followed by 0..255 payload bytes.
func readFrame(r io.Reader) ([]byte, error) {
 var length [1]byte
 if _, err := io.ReadFull(r, length[:]); err != nil { return nil, err }
 payload := make([]byte, int(length[0]))
 _, err := io.ReadFull(r, payload)
 return payload, err
}

func writeFrame(w io.Writer, payload []byte) error {
 if len(payload) > 255 { return errors.New("frame exceeds 255 bytes") }
 frame := make([]byte, len(payload)+1)
 frame[0] = byte(len(payload))
 copy(frame[1:], payload)
 for len(frame) > 0 {
  n, err := w.Write(frame)
  if err != nil { return err }
  if n <= 0 || n > len(frame) { return io.ErrShortWrite }
  frame = frame[n:]
 }
 return nil
}

func parseHello(payload []byte) (string, byte, error) {
 if len(payload) < 7 || !bytes.Equal(payload[:5], magic) || payload[5] > 1 {
  return "", 0, errors.New("unsupported handshake")
 }
 id := string(payload[6:])
 // These are the three actual game identifiers accepted by the supplied relay.
 if id != baseGameID && id != baseGameID[1:] && id != baseGameID[2:] {
  return "", 0, errors.New("incompatible game version")
 }
 return id, payload[5], nil
}

type player struct {
 conn net.Conn
 done chan struct{}
 stopOnce sync.Once
 writeMu sync.Mutex
 // All remaining fields are protected by server.mu.
 id string
 sprint byte
 closed bool
 room *room
}

func (p *player) stop() {
 p.stopOnce.Do(func() { close(p.done); _ = p.conn.Close() })
}

func (p *player) send(payload []byte, timeout time.Duration) error {
 p.writeMu.Lock()
 defer p.writeMu.Unlock()
 select { case <-p.done: return net.ErrClosed; default: }
 if err := p.conn.SetWriteDeadline(time.Now().Add(timeout)); err != nil { return err }
 return writeFrame(p.conn, payload)
}

type room struct {
 number uint64
 host, guest *player
 ready chan struct{}
}

func (r *room) other(p *player) *player {
 if p == r.host { return r.guest }
 return r.host
}

type server struct {
 mu sync.Mutex
 queues map[string][]*player
 clients map[*player]struct{}
 rooms map[uint64]*room
 nextRoom uint64
 maxPlayers int
 closing bool
 handshakeTimeout time.Duration
 writeTimeout time.Duration
 logger *log.Logger
}

func newServer(maxPlayers int, logger *log.Logger) *server {
 return &server{
  queues: make(map[string][]*player), clients: make(map[*player]struct{}),
  rooms: make(map[uint64]*room), maxPlayers: maxPlayers,
  handshakeTimeout: 15*time.Second, writeTimeout: 15*time.Second, logger: logger,
 }
}

func (s *server) admit(p *player) bool {
 s.mu.Lock()
 defer s.mu.Unlock()
 if s.closing || len(s.clients) >= s.maxPlayers { return false }
 s.clients[p] = struct{}{}
 return true
}

// Registration and pairing are atomic. Separate game IDs never share a room.
// No network I/O is performed while holding server.mu.
func (s *server) enqueue(p *player, id string, sprint byte) (*room, error) {
 s.mu.Lock()
 defer s.mu.Unlock()
 if s.closing || p.closed { return nil, net.ErrClosed }
 p.id, p.sprint = id, sprint
 q := s.queues[id]
 var opponent *player
 for len(q) > 0 {
  candidate := q[0]
  q[0] = nil
  q = q[1:]
  if !candidate.closed { opponent = candidate; break }
 }
 if opponent == nil {
  s.queues[id] = append(q, p)
  return nil, nil
 }
 if len(q) == 0 { delete(s.queues, id) } else { s.queues[id] = q }
 s.nextRoom++
 r := &room{number: s.nextRoom, host: opponent, guest: p, ready: make(chan struct{})}
 opponent.room, p.room = r, r
 s.rooms[r.number] = r
 return r, nil
}

func (s *server) stats() (connected, waiting, matches int) {
 s.mu.Lock()
 defer s.mu.Unlock()
 for _, q := range s.queues { waiting += len(q) }
 return len(s.clients), waiting, len(s.rooms)
}

func (s *server) logStats(event string) {
 connected, waiting, matches := s.stats()
 s.logger.Printf("%s | connected=%d waiting=%d matches=%d", event, connected, waiting, matches)
}

// One departure ends only that player's own match, never any other room.
func (s *server) disconnect(p *player) {
 s.mu.Lock()
 if p.closed { s.mu.Unlock(); return }
 p.closed = true
 delete(s.clients, p)
 q := s.queues[p.id]
 for i, candidate := range q {
  if candidate == p {
   copy(q[i:], q[i+1:]); q[len(q)-1] = nil; q = q[:len(q)-1]; break
  }
 }
 if len(q) == 0 { delete(s.queues, p.id) } else { s.queues[p.id] = q }
 toStop := []*player{p}
 var endedRoom uint64
 if p.room != nil {
  endedRoom = p.room.number
  delete(s.rooms, endedRoom)
  mate := p.room.other(p)
  if !mate.closed { mate.closed = true; delete(s.clients, mate); toStop = append(toStop, mate) }
 }
 s.mu.Unlock()
 for _, x := range toStop { x.stop() }
 if endedRoom != 0 { s.logStats(fmt.Sprintf("Room %d ended", endedRoom)) } else { s.logStats("Player disconnected") }
}

func (s *server) close() {
 s.mu.Lock()
 s.closing = true
 all := make([]*player, 0, len(s.clients))
 for p := range s.clients { p.closed = true; all = append(all, p) }
 s.clients = make(map[*player]struct{})
 s.queues = make(map[string][]*player)
 s.rooms = make(map[uint64]*room)
 s.mu.Unlock()
 for _, p := range all { p.stop() }
}

func (s *server) startRoom(r *room) error {
 // Readers may already be receiving host game data. ready prevents any game
 // packet being written before BOTH match announcements have been sent.
 defer close(r.ready)
 sprint := r.host.sprint
 if err := r.host.send([]byte{1, 6, sprint}, s.writeTimeout); err != nil { return err }
 if err := r.guest.send([]byte{1, 8, sprint}, s.writeTimeout); err != nil { return err }
 s.logStats(fmt.Sprintf("Room %d paired", r.number))
 return nil
}

func (s *server) handle(conn net.Conn) {
 if tcp, ok := conn.(*net.TCPConn); ok {
  _ = tcp.SetNoDelay(true)
  _ = tcp.SetKeepAlive(true)
  _ = tcp.SetKeepAlivePeriod(30*time.Second)
 }
 p := &player{conn: conn, done: make(chan struct{})}
 if !s.admit(p) {
  _ = p.send([]byte{2}, time.Second)
  p.stop()
  s.logger.Print("Connection refused: server full or stopping")
  return
 }
 defer s.disconnect(p)
 if err := conn.SetReadDeadline(time.Now().Add(s.handshakeTimeout)); err != nil { return }
 hello, err := readFrame(conn)
 if err != nil { return }
 id, sprint, err := parseHello(hello)
 if err != nil { _ = p.send([]byte{2}, s.writeTimeout); return }
 if err := conn.SetReadDeadline(time.Time{}); err != nil { return }
 r, err := s.enqueue(p, id, sprint)
 if err != nil { return }
 if r == nil { s.logStats("Player waiting for opponent") } else if err := s.startRoom(r); err != nil { return }
 for {
  payload, err := readFrame(conn)
  if err != nil { return }
  s.mu.Lock()
  r, closed := p.room, p.closed
  s.mu.Unlock()
  if closed || r == nil { return } // Unmatched clients may not send gameplay.
  select { case <-r.ready: case <-p.done: return }
  if err := r.other(p).send(payload, s.writeTimeout); err != nil { return }
 }
}

func run() int {
 host := flag.String("host", "0.0.0.0", "local listening interface")
 port := flag.Int("port", 17019, "local TCP port; must match the Portwarp target")
 maxPlayers := flag.Int("max-players", 512, "maximum connected players, including waiting and handshaking")
 flag.Parse()
 if *port < 1 || *port > 65535 || *maxPlayers < 2 || *maxPlayers > 65536 {
  fmt.Fprintln(os.Stderr, "Use --port 1..65535 and --max-players 2..65536.")
  return 2
 }
 logger := log.New(os.Stdout, "", log.LstdFlags)
 executable, err := os.Executable()
 if err == nil {
  logPath := filepath.Join(filepath.Dir(executable), "PES2016_Server.log")
  f, e := os.OpenFile(logPath, os.O_CREATE|os.O_WRONLY|os.O_APPEND, 0644)
  if e == nil { defer f.Close(); logger.SetOutput(io.MultiWriter(os.Stdout, f)) } else { logger.Printf("Warning: cannot open log file: %v", e) }
 }
 logger.Printf("PES2016 Online Server v%s (standalone; no Python required)", buildVersion)
 logger.Printf("Game endpoint: %s", publicEndpoint)
 logger.Printf("Limit: %d connected players; up to %d simultaneous 1-vs-1 rooms", *maxPlayers, *maxPlayers/2)
 logger.Print("Waiting players are paired automatically with the next compatible player.")
 listener, err := net.Listen("tcp", net.JoinHostPort(*host, strconv.Itoa(*port)))
 if err != nil { logger.Printf("Cannot listen: %v. Check the port or whether another server is running.", err); return 1 }
 defer listener.Close()
 s := newServer(*maxPlayers, logger)
 defer s.close()
 logger.Printf("Listening on %s", listener.Addr())
 logger.Printf("Point your Portwarp RAW TCP tunnel at 127.0.0.1:%d on this PC.", *port)
 logger.Print("Keep this window and Portwarp running. Press Ctrl+C to stop the server.")
 interrupt := make(chan os.Signal, 1)
 signal.Notify(interrupt, os.Interrupt)
 defer signal.Stop(interrupt)
 finished := make(chan struct{})
 defer close(finished)
 go func() {
  select { case <-interrupt: logger.Print("Stopping server..."); s.close(); _ = listener.Close(); case <-finished: }
 }()
 var handlers sync.WaitGroup
 for {
  conn, err := listener.Accept()
  if err != nil {
   if errors.Is(err, net.ErrClosed) { break }
   logger.Printf("Accept failed: %v", err)
   s.close(); handlers.Wait(); return 1
  }
  handlers.Add(1)
  go func(c net.Conn) { defer handlers.Done(); s.handle(c) }(conn)
 }
 s.close()
 handlers.Wait()
 logger.Print("Server stopped.")
 return 0
}

func main() { os.Exit(run()) }
