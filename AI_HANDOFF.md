# Give this to the next AI with your target PES JAR

> Port only the features I request from this toolkit. Treat the included e23 JARs as a reference, not as replacements for my target. Preserve my target’s assets, roster, gameplay, save compatibility and networking unless I ask otherwise. Identify matching hooks, rebuild a copy, and report exactly what changed and what was tested.

## Copy-paste starter for the next AI

> Use this toolkit as a behavioral reference and the other PES JAR as the target. Start with `docs/NEW_TARGET.md`, create a target profile, then port only the features I name. Match hooks by signatures, constants, and callers, not e23 class names or offsets. For a Low Memory camera port, check the menu, world renderer, HUD and persistence. Keep original game content and settings, build a separate JAR/JAD, test against the expected behavior, and state coverage gaps.

## Permanent HUD rule: the pass target never has an overhead name

Already implemented in the bundled e23 Java ME build. Start with `docs/PASS_TARGET_NAME_PORT.md`, which gives the exact renderer and legacy hooks, what not to touch, and the test to rerun. Keep the badge/arrow wherever PLAYER normally allows it. Leave controlled P1/P2 names and the bottom opponent label alone.

## Pick the smallest relevant source set

| If asked to port… | Read first |
|---|---|
| Low Memory → Normal 2D lock, saved-camera restore, and game name | `docs/CAMERA_BRANDING_PORT.md`, `source/patch/CameraLock.java`, `source/tests/CameraLockTest.java`, `tools/pes_metadata.py` |
| Normal 2D HUD parity and head gap | `docs/HUD_STAMINA_PORT.md`, `source/patch/zMatchHud.java`, `source/tests/MatchHudTest.java` |
| Full Formation stamina | `docs/HUD_STAMINA_PORT.md`, `source/patch/E23Port.java` → `freezeStamina`, `source/tests/StaminaTest.java` |
| Bottom-right opponent name | `source/patch/zMatchHud.java` → `drawOpponent`; `E23Port.java` → `zzOpponentHudName` lookup and `g.v()V` render exits; `source/tests/OpponentHudTest.java` |
| Overhead names, P1/P2, font sizes or weather | `zMatchHud.java`, `E23Port.java`, `MatchHudTest.java`, `HudRegressionTest.java`; `source/wok-reference/FontStyles.java` is a reading aid |
| Online/LAN options | `E23Port.java`, `docs/PORT_MAP.md`, `LanEditorTest.java`, `PortTest.java`; `server/` is optional, not part of the build |
| PNG caching | `LagPort.java`, `zLagCache.java`, `docs/LAG_PORT.md`, `LagCacheTest.java` |

All Java patch files are in `source/patch/`; tests are in `source/tests/`. Use `docs/PORT_MAP.md` for the cumulative e23 entry list. The two Java references are decompiled donor examples, not build inputs. Older releases, duplicate tools and old decompiles were left out. The kit still includes the exact base/donor binaries and build/test libraries; for other obfuscated classes inspect those JARs locally (`javap -p -c -s -classpath <jar> <class>` from the JDK).

## Right-side HUD recipe

1. Find the selected away player and the code that draws the bar/P2 in the target’s **final screen space**. Confirm against its own bar image and active camera paths. The e23 hook is `g.v()V`; it preserves the original three post-camera draw exits and `g.zzOpponentHudName()` lookup. Never assume obfuscated names are shared.
2. Anchor the text’s **right edge** to the left edge of P2 minus a small fixed gap. Keep the string in normal reading order. Use the target bitmap font’s right alignment, or measure pixel width and subtract it from the fixed edge. Vertically align with the name/badge row. In e23’s 240×320 layout: P2 frame starts at x=221 on the label row, name anchor is (218, 303), and the name clip is x=120–217 and y=297–307 inclusive. Recompute these for the new art and screen, not just a different emulator zoom.
3. Trim padding, skip invalid/empty names, and clip excess width at the **left** edge of the away area. The short and long label must end at the same x. Preserve the game’s graphics target, clip and color after drawing. Verify P1, P2, and the bar pixels are untouched, including styled P2. Keep visibility through camera/player modes unless requested otherwise.
4. Test switching the away selection, one-character/padded/long names, missing name, all supported cameras, and relevant Off/Low Memory and badge modes. Check in a full match on the target emulator/device if available.

## Build and verification

- For the bundled e23 only: `python3 build.py --jdk /path/to/jdk8 --out rebuilt --tests`. It checks base/donor hashes and the old release’s per-entry digest manifest. It is not a generic patcher.
- For another release: pin the new stock JAR; remap method signatures and field types by behavior and call graph; adapt tests and allowlists to the new release. Rebuild from a copy, verify JVM/CLDC constraints and exact JAR deltas, and regenerate the JAD from target manifest fields and actual packaged length. Don’t silence a failed guard or transplant unrelated classes just to get a build.
