# Port recipe · Normal 2D lock and launcher branding

## Behavior to copy

| Condition | Options row | Match | Stored preference |
| --- | --- | --- | --- |
| Low Memory Off | Shows and cycles the selected view | Uses selected view | Normal save behavior |
| Low Memory On | `NORMAL` (2D); cycling does nothing | Renders in normal 2D; releases zoom buffers | Unchanged, including across restart |
| Low Memory On → Off | Shows earlier selection immediately | Uses the earlier view | Unchanged until user changes it |

HUD mode, font and size remain independent. Keep the normal-view head gap even if a zoom preference was persisted before enabling Low Memory.

## Verified e23 bindings (do not blindly copy these to another JAR)

| Concern | Hook |
| --- | --- |
| Camera preference | `b.b:[I`, slot 38; `b.zzCameraMode()I` reads the raw preference; `b.zzCameraSetMode(I)V` loads/sets it |
| Low Memory | `zLowMemory.enabled()Z`, slot 46 in the shared settings array; e23 RMS `pes2016_low_memory` |
| Camera Options row | Row ID 122; `b.a([Ljava/lang/String;)V` value draw (two reads) and `b.d(Z)V` generic option cycle (one store); see `CameraLock.menu` |
| Selection persistence | `zCamera.load()V` / `save()V` leave `pes2016_camera` raw; do not substitute effective mode here |
| Render and memory | Stock `zPerf.camera(I)I` returns 0 when Low Memory is enabled; `zCamera.begin()V` releases the inactive zoom buffer and chooses its world surface via that guard |
| HUD | `source/patch/zMatchHud.java` → `drawPlayer` uses `zPerf.camera(b.zzCameraMode())` to select the head gap; avoids the raw-mode mismatch |

On the target, find the stored selection, Off/On toggle, actual Normal enum, both menu paths and the real world render selector. Keep the policy narrow: all other option slots pass through, raw preference stays available to RMS, all camera-sensitive render consumers use effective mode, and memory is reclaimed before the next frame once no zoom frame is active. If the target lacks a guard, add an effective-mode function; don't overwrite the preference when toggling. Check main menu and in-match Options. Bind by descriptor, verified field/index and expected occurrence count, and stop if they differ.

## Branding

`tools/pes_metadata.py` is the exact e23 example. In the target's main manifest, append `ONLINE BY Ayenaye` to `MIDlet-Name` and to the name field (before the first comma) of the intended `MIDlet-N` entry. Leave class, icon, vendor, version, permissions and unrelated entries as they are. For long fields, follow manifest continuation rules; never truncate launcher class names. Generate the companion JAD from the final manifest and the final JAR's real filename and byte count. If signed, don't silently invalidate signatures; plan authorized re-signing or an explicitly unsigned build. New suite names may change the app's identity on some devices, so do not promise old RMS data will migrate.

## Acceptance checks

1. With Low Memory off, select every supported camera and check the row, world viewport, HUD and cache path.
2. For each selection, switch Low Memory on and attempt cycling in both directions. Look for Normal in the menu, only the direct render surface, correct HUD positioning, and release of zoom buffers.
3. Save and reload while on; confirm the lock remains. Turn Low Memory off; confirm the earlier camera returns without resetting HUD preferences. Run a physical-device check if available.
4. Verify JAR/JAD names, `MIDlet-1` suffix, original class/vendor, actual JAR size, class version/CLDC verification and exact allowlisted changes. See `CameraLockTest.java`, `MatchHudTest.java`, `build.py` and the shipped build report.
