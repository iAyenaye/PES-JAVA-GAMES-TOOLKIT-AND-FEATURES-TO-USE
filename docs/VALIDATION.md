# Validation · Normal 2D lock and Ayenaye release

Built with Azul Zulu OpenJDK 8u452 on Linux. All seven headless Java 8 / MicroEmulator suites passed with `-Xverify:all`:

- PASS 111 LAN editor checks: real key hooks, validation, Save/Cancel/Defaults, RMS reload, and actual LAN host/auto/manual role settings.
- PASS 32 e23 port checks: menu order, Online editor lifecycle and defaults, settings mapping and RMS persistence.
- PASS 5569 e23 match HUD and weather checks (4 cameras, 5 sizes, 6 styles).
- PASS 227 e23 opponent HUD checks (four cameras, fixed right edge, selection, bar and glyph pixels, modes, safe inputs and renderer exits).
- PASS 145 e23 edge badges, player bar, Retro Cup sizes and pass-target regressions.
- PASS 38 e23 lag cache checks (10 guarded routes, image identity/pixels, single-slot eviction, transition/match lifecycle).
- PASS 11926 e23 match stamina and Formation-value checks (both teams).

HUD parity: the real actor-render/projection/HUD fixture compares Normal 2D with Low Memory off against Low Memory on with each of four saved views, across five sizes, six styles and four player-display choices (480 configuration pairs). The saved zoom setting must not affect the rendered head gap. Weather is tested separately.

Stamina: the test exercises the real signed exertion updater and stock recovery over 540 repeated updates for 22 players across both teams. It checks the fixed-point stamina field used by Formation and the resulting full-width bar input. It does not simulate a full match or navigate the Formation menu.

The build checks source input hashes, an exact JAR entry allowlist against the preceding playable JAR, CRCs, class version, CLDC StackMap and JAD size. No manual hardware, full match, RAM benchmark, or peer-to-peer multiplayer test was run. The archived decompile is for inspection only, not the source of the build.

## This release

- `CameraLockTest`: **44 checks** covering what the Options hooks display and accept, all four saved views, the real 2D graphics path and zoom-buffer release, RMS reload in the same suite, and toggling off. The Options hooks were tested headlessly, not by tapping a physical device.
- Verified both install/launcher names, vendor, MIDlet class, matching JAD fields and exact JAR byte length. JAR entry contents differ from the uploaded playable build only at `META-INF/MANIFEST.MF`, `b.class`, `zCamera.class`, `zMatchHud.class` and `zPerf.class`; no entries were added or removed.
- Two clean JDK 8 builds emitted byte-identical JAR and JAD files. See `BUILD_LOG.txt` and the JSON build report in `play/`.
- No on-device OTA install, saved-data migration, complete manual match, live LAN/Online two-peer match, or device memory benchmark was performed for this release.

## Pass-target overhead name release

`python build.py --jdk PATH_TO_JDK_8 --tests` rebuilt the Java ME JAR and JAD. `MatchHudTest` compares named and unnamed receiver pixels for all six PLAYER values, four camera selections, all six font styles and Low Memory on/off; it also checks that the legacy receiver-name helper paints nothing. Existing tests cover controlled-player names, pass markers, opponent HUD, camera and stamina. Only `zMatchHud.class` and `PlayerMenuOrder.class` differ from the immediately preceding playable JAR, with no entries added or removed. See `BUILD_LOG.txt`. No physical device, browser WASM or live online match was tested for this change.
