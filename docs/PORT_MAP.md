# Port map

| Component | Change |
| --- | --- |
| `b.class` | Preserve Online/LAN editor and HUD hooks. `CameraLock.java` hooks the Options value reads and cycle write, scoped to the camera preference slot. |
| `META-INF/MANIFEST.MF` and JAD | Append `ONLINE BY Ayenaye` to the suite and launcher display names. Keep vendor, launch class and icon; emit final JAR size in JAD. |
| Stock `zPerf.class` | Restored byte for byte from the e23 base. Low Memory uses effective camera 0 (Normal 2D); other modes return their saved preference. |
| `zOnline.class` | Resolve the relay through Wok's saved settings, preserving the original transport implementation. |
| `zLocal.class` | Apply Wok's multiplayer ordering without changing action IDs. |
| `zOnlineEditor.class`, `online.txt` | Add Wok's Online form, settings validation, Save/Cancel/Defaults, and shipped relay configuration. |
| `zPlayer.class` | Port Wok option rows, labels, defaults and saved mode bounds; keep e23 Low Memory guard. Add the name-specific pixel path for zoomed views. |
| `PlayerMenuOrder.class` | Report six player display options with a round-trippable mapping, including Name. |
| `FontStyles.class` | Default/fallback to PES CLASSIC and use the Wok stock font label; port Wok’s renderer, including distinct Retro Cup 50% and 75% glyphs; keep Low Memory behavior. |
| `zCamera.class` | Preserve the Low Memory zoom-buffer release path; use the name-specific pixel renderer in zoom views. Project head anchors, route styled edge badges, and composite after the world. |
| `c.class`, `d.class` | Capture the head anchor from the parts of the animation frame just drawn, before advancing the sprite. Route the highlighted receiver through the same pre-advance HUD path as styled P1. |
| `g.class` | Hook the existing weather pass; preserve the previous visual RNG calls but replace clipped precipitation strokes. Expose selected control state for the match HUD; port Wok’s current-opponent lookup and draw the corner label at all three match-render exits, and redraw the end badges of the original player bar. |
| `zMatchHud.class` | Match the Normal 2D head gap to the effective camera, not the saved camera. Composite rain/snow and player overlays at the original HUD resolution. Reuse classic atlas rows or styled P1/P2 badges, plus existing indicator sprites. Draw one right-aligned opponent label beside P2 in the stock match font, in every PLAYER mode, including Off and Low Memory. |
| `b.class`, `g.class`, `zLagCache.class` | Reuse decoded PNGs in ten specific render paths; release the transition background when done and clear cache entries when a match loads. See `LAG_PORT.md`. |

These are cumulative changes against the original bundled e23 baseline. Against the preceding **playable** JAR supplied in the original toolkit, only `zMatchHud.class` and `PlayerMenuOrder.class` changed; the entry set is unchanged.

Pass-target name rule: `zMatchHud.offer` suppresses the receiver label (slot 2), and `E23Port` neutralizes the legacy `PlayerMenuOrder.receiverName` helper. See `PASS_TARGET_NAME_PORT.md`.
