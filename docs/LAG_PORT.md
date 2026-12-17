# Lag-only port: stop decoding the same PNG in a draw loop

The supplied GraN/Ervan J2ME toolkit uses loose `/Ervan/` PNGs. e23 uses `/Latifanz/`, with different resource names, sizes and obfuscated methods. Do not transplant or run the old bytecode scripts against e23. The e23 source of truth is `source/patch/LagPort.java` (method, pathname, expected dimensions, cache slot), plus `zLagCache.java`. The old Ervan scripts are not needed for this build.

| Route | Exact e23 assets under `/Latifanz/` | Policy |
|---|---|---|
| `b.j(II)V`, `b.E()V`, `b.ci()V`, `g.C()V` | `B/BG Suara.png`, `B/back.png`, `B/BG Disclaimer.png`, `G/BG Kedip.png` | One shared full-screen slot, keyed by path. Drop the old image before decoding a replacement. Clear the wipe at the end of its transition. |
| `b.aO()V`, `b.aQ()V` (two), `b.aW()V` | `B/Profil Tim.png`, `B/BG Kostum.png`, `B/Lantai.png`, `B/BG Formasi.png` | One lazy slot per asset. |
| `g.v()V` (two) | `G/komentator.png`, `G/bgscore.png` | One lazy slot per asset. |

`g.a(Z)V` clears every cache slot before the original `/t` match resource load. `g.C()V` checks the original `g.an:I` counter at its normal exits, without changing the transition timer or draw. Only the listed `Image.createImage(String)` calls are redirected; image paths, draw positions, exception behavior, and gameplay logic are unchanged. The original stage 1 overlays without e23 equivalents in the audited paths are not installed. This does not touch the original toolkit’s LAN changes, the Wok transport, timing, frame cap, camera, artwork, or Low Memory settings.

## Reuse checklist

1. Hash the target JAR and disassemble candidate classes. Find `Image.createImage(String)` in recurring draws, not initializers or paths already loading once. Compare the actual JAR entries and image dimensions. Confirm frequency in the target, then map exact descriptors, resource names/case, and call counts. Never assume `b`, `g` or an `an` field mean the same thing.
2. Keep large assets in one mutually exclusive slot only if the target does not need two of them every frame. Use fixed entries for small overlays that can coexist, and clear at the target’s own match-load / transition points. Leave unrelated decode sites and all network code alone.
3. Validate original drawing pixels, cache reuse and eviction, normal/replay/paused exits, CLDC StackMap / legacy class version, exact JAR diffs and JAD length/name. Test a representative device if possible, including memory at transitions; measure frame pacing before claiming any gain.
