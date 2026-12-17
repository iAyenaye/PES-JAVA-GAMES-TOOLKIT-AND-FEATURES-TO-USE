# eFootball 23 ONLINE BY Ayenaye · PES reuse toolkit

**To play:** Install the JAR from `play/` (use the paired JAD if required).
**To port:** Give the next AI this ZIP and the new PES JAR. Start with `AI_HANDOFF.md`; use the read-only inventory tool in `docs/NEW_TARGET.md`.
**To rebuild this exact e23:** `python3 build.py --jdk /path/to/jdk8 --out rebuilt --tests`.

### What changed in this release

- **Low Memory On** locks **Camera View** to **NORMAL (2D)** in Options and in the match. The camera row cannot cycle while locked. Turning Low Memory **Off** restores the previously selected view. Player display, font and size stay as selected, and Normal 2D retains the extra two-pixel head gap.
- Low Memory releases the zoom render buffers and keeps lighter weather, smaller terrain caches, and existing cache cleanup. Device speed and peak memory were not measured.
- Player stamina no longer drops from normal match exertion for either side, independent of the HUD and memory options. Formation reads the real stamina value; no display-only override was added. For LAN/Online, use the same patched build at both ends (mixed versions were not tested).

## Play

Install or open the JAR under `play/` in your Java ME emulator/device. If you need the JAD, keep both files in the same folder with their names unchanged. The suite name is **eFootball 23 ONLINE BY Ayenaye** and the launcher entry is **e23 ONLINE BY Ayenaye**. Some installers use the suite name as part of save identity, so back up the old installation and saves before upgrading. The e23 graphics, teams, and arrow assets are unchanged in this release.

In Multiplayer, **Online** is first, then **LAN Host Game**, **LAN Join (Auto)** and **LAN Join (Manual)**. Highlight Online or a LAN action and press `*` to edit its address and port; select the action normally to connect. **Defaults** fills the shipped values; **Save** applies them. **Cancel** keeps what was previously saved. Saving does not connect. Online and LAN have separate settings. Online needs a compatible raw TCP relay, not a website or WebSocket URL. Both Online players must use the same relay. Existing emulator property `pes.online.address` can override the Online fallback before the first explicit save. LAN can be configured independently; the original e23 LAN transport was retained.

In Options, **PES CLASSIC** is the fresh-install font default, player name/indicator size starts at **100%**, and **Name** is available as a separate player-overlay mode. Saved settings take precedence over fresh defaults. Camera view, player display, size and font use the existing e23 save path together. Player names and P1/P2 badges follow the head of the sprite that was actually drawn, in each camera view. P1/P2 use the chosen font and size; the stock sprite remains in PES CLASSIC. The existing indicator option still uses colored arrows. In badge modes, off-screen P1/P2 indicators, the two ends of the player bar, and the highlighted pass target use the chosen font. Retro Cup 50% and 75% are distinct. This is a match HUD update, not a camera-geometry replacement.

Choose **Rain** or **Snow** in match weather settings. Falling rain and snow render in every supported view. Low Memory reduces particle density and locks the view, but it does not override the player-name, font or size options. The existing paused/replay weather behavior is retained.

**Opponent name HUD:** The selected opposing footballer’s name is on the bottom right, just to the left of **P2**. The right edge stays in place whether the name is short or long, and very long names are clipped at the center so they cannot cover P1. It updates with opponent selection, including in PLAYER Off and Low Memory. No label is drawn if the selection or name is missing.

**Lag fixes only:** Reuse decoded images at ten audited menu, transition and match draw sites. One slot is shared by full-screen backgrounds, six smaller assets are cached separately, and cache cleanup is tied to the transition and match-load lifecycle. No new LAN or Online changes. See `docs/LAG_PORT.md`.

## Rebuild or modify

1. Install Python 3 and a JDK 8 (see `docs/JDK8.md`).
2. From this folder run:

   ```text
   python build.py --jdk "/path/to/jdk8" --out rebuilt --tests
   ```

   On Windows, `py -3 build.py --jdk "C:\path\to\jdk8" --out rebuilt --tests` works with the Python launcher. You can omit `--tests` for a quicker rebuild. Use a fresh output folder; the tool won't overwrite an existing build.
3. `source/patch/` and `source/tests/` are the editable patch and regression sources. `inputs/` contains the exact base and donor JARs plus a small fingerprint manifest of the old playable build. `build.py` verifies that only `zMatchHud.class` and `PlayerMenuOrder.class` changed from that build, preserves the entry set, and regenerates the JAD and report. For a new target, start with `AI_HANDOFF.md` rather than bypassing the e23 input checks.

The included relay source is an optional unchanged Wok reference, not part of the game build. No public server was contacted. See `docs/VALIDATION.md` for tested and untested behavior.

## Pass-target name (already hidden)

The highlighted teammate you can pass to never shows an overhead name, regardless of the PLAYER option or Low Memory. Its badge/arrow still follows the normal PLAYER rules. Next time, attach this ZIP and the target build and point the AI to `AI_HANDOFF.md`.
