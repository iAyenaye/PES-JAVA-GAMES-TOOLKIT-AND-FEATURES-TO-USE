# Port recipe: Low Memory HUD parity, head gap, and match stamina

These are independent changes. First record both JAR hashes and the original behavior. Decompile the target for navigation, then use its actual bytecode and call graph as the source of truth. The `Decompiled_Vineflower e23_online.jar/` folder is a historical reference for the bundled baseline, not the patched source. Use `source/patch/` and `build.py` for the implementation.

## A. Low Memory as a performance setting, not a HUD style

1. Trace every read of the Low Memory flag. Separate memory/particle/cache policies from player display, size, font selection, drawing and projection. Check the menu both in the frontend and in-game, and trace the saved settings through their own load/save paths. Do not change defaults, row IDs or stored settings layout unless the target needs it.
2. Reuse the same HUD renderer and placement in both states at matched effective views. `E23Port.useNormalPresentation` neutralizes verified HUD gates in `zPlayer.percent`, `zPlayer.region` and `FontStyles.marker`. The `zPerf.camera` guard and `zCamera.begin` buffer-release logic stay intact. `zMatchHud` uses the effective view for its head gap. Keep bounded HUD caches and any target allocation fallback.
3. Hook the overhead HUD to the pose just drawn, before the animation tick advances. Transform the head through the effective camera, then composite on the final screen. On this 240×320 build the stack bottom is 4 px above the head in Normal 2D and 2 px above it in other views. Keep names, P1/P2 badges and arrows on the same anchor path. Re-measure those offsets for other resolutions.
4. Test names plus badges, names only, arrows and Off across fonts and sizes. Compare same-pose HUD frames: Normal 2D with Low Memory off versus Low Memory on with each saved view. Verify the zoom views separately with Low Memory off. Isolate intentionally different weather; check pause/replay and actual device memory stress separately.

## B. Full stamina in Formation

1. Trace the Formation stamina bar back to the real player field. In e23, the roster renderer calculations read integer `c.F`, initialized and reset to 65536 (100%); normal game movement also reads it. In the Formation list, fill width is `26 * F >> 16`. Find the equivalent value, maximum, and all writers in the target. Do not confuse it with player condition, attributes, sprint controls, or weather.
2. Match the actual exertion updater, not a name from another JAR. In e23, `c.j(I)V` multiplies a signed input by `g.b:I`, applies a scaled adjustment, and clamps `c.F`. Two exertion callers pass -8 and -20. The guarded patch replaces only the multiplier load at this site with zero. It does not zero global tick timing, overwrite unrelated fields, or change the bar renderer. Stock start/reset behavior and positive recovery remain. A normal match starts full and stays full on both teams. If a target loads depleted stamina or has other drain paths, handle those based on evidence instead of assuming this one change is sufficient.
3. Verify both rosters after repeated real updater calls. Confirm the unmodified Formation display reads the unchanged full value. Exercise substitutions, halftime, pause/resume, and multiple match types in a live match on the target if available. For multiplayer use matching builds and test both peers; this patch changes simulation state and mixed versions are not validated.

## Release gates

Run `python3 build.py --jdk /path/to/jdk8 --out rebuilt --tests` for this exact e23. For a different target, update the hash guards and ZIP entry allowlists only after identifying the equivalent hooks. Preserve the class version and valid CLDC stack maps; check JAR CRC and JAD JAR size. Keep the test log and a clean rollback JAR. See `docs/VALIDATION.md` for this release's limits.
