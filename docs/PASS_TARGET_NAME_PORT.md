# Never draw an overhead name on the pass target

The target is the highlighted teammate the ball carrier can pass to, not the controlled P1/P2 actors. Hide its overhead name in every PLAYER mode. Preserve its existing badge/arrow and marker visibility rules. Do not change passing, bottom HUD labels, other player names, or saved options.

## Java ME hooks

- `source/patch/zMatchHud.java`, method `offer(c,int,int)`: third branch, `g.zzHudReceivers()` indexed by `b.zzHudP1Index()`, HUD slot 2. Leave the controlled P1/P2 branches intact. For the receiver, return when markers are off; otherwise keep `WHITE` / styled `P1` and set `names=false` before `record(...)`.
- `source/patch/E23Port.java`: keep the original signature of `PlayerMenuOrder.receiverName(...)` for legacy callers including `c.zzPassTarget`, but make the name-only helper return immediately. Leave its sibling `zPassTarget.draw` call alone. The decompiled tree is a reference, not an editable build input.
- For another PES version, match actor role and callers, not these obfuscated names. Follow both the main actor renderer and any legacy overlay path. Never change `zPlayer.namesVisible()` globally for this feature.
- Run `build.py --tests` with JDK 8 and a fresh output directory. `MatchHudTest` compares per-mode receiver pixels before and after changing only the actor name; `HudRegressionTest` independently tests pass markers and edges. Existing tests cover controlled names and other HUD features.

## Browser builds

Replacing the downloadable JAR does not change the game compiled into `e23-buffer.wasm`. Port this to TeaVM using the matching source, or verify the equivalent receiver-only render hook against the exact WASM revision. Never reuse Java bytecode offsets in WASM. This toolkit release does not modify any browser WASM.
