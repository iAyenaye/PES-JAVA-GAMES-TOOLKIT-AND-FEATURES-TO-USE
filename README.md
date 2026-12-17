# PES Java Games Toolkit and Features

A reuse toolkit for adding modern features to **PES / eFootball Java ME (J2ME) games**. It holds the source, tests, docs and build tools behind my *eFootball 23 ONLINE BY Ayenaye* mod, so you (or an AI) can port the same features to **other PES Java games**.

> The easy way: give an AI assistant this toolkit plus the PES `.jar` you want to mod, tell it which features you want, and point it to [`AI_HANDOFF.md`](AI_HANDOFF.md).

**Play my finished versions in the browser:**
[eFootball 23](https://efootball23-java.ayenaye.workers.dev/) · [PES 2016](https://pes2016-java.ayenaye.workers.dev/)
Community: [Discord](https://discord.gg/tMEt9cnbJ) · [X](https://x.com/iAyenaye/)

## What it can do
These are the features the toolkit lets you port, each with source, tests and a written recipe:

| Feature | What it does |
|---|---|
| **Low Memory mode** | Locks the camera to Normal 2D and frees zoom buffers, so the game runs on old phones. Restores your previous camera when turned off. |
| **Player overlays** | Player names, P1/P2 badges and indicators above the players' heads, with choosable font and size. |
| **Opponent name HUD** | Shows the selected opponent's name at the bottom right, next to P2. |
| **Pass target handling** | The highlighted pass target gets a marker (and never an overhead name). |
| **Stamina fix** | Match exertion no longer drains stamina. |
| **Lag fixes** | Caches decoded images at menu, transition and match draw sites. |
| **Rain and snow** | Weather renders in every supported camera view. |
| **Online / LAN options** | Editable server address and port, Online and LAN host/join menus. |
| **Custom branding** | Updates the suite and launcher name in the JAR and JAD. |

## Why it is easy with AI
Obfuscated PES jars share ideas but not class names, so a blind copy won't work. This toolkit gives an AI what it needs to do the port correctly:
1. **A handoff guide** ([`AI_HANDOFF.md`](AI_HANDOFF.md)) with a copy-paste starter prompt, and a table that tells the AI exactly which files to read for each feature.
2. **A read-only inspector** (`tools/inspect_pes.py`) that inventories your target JAR: hashes, Java ME metadata, class versions and candidate hook points.
3. **A target profile template** (`targets/PROFILE_TEMPLATE.json`) to record each verified hook, so nothing is guessed.
4. **Reference patches and regression tests** that define the expected behavior, so the AI can prove each port works.
5. **A written recipe per feature** in `docs/`, including what not to touch (original assets, rosters, saves and networking stay as they are).

### Quick start
1. Attach this toolkit and your target PES `.jar` to an AI assistant.
2. Paste this:
   > Use this toolkit as a behavioral reference and the other PES JAR as the target. Start with `docs/NEW_TARGET.md`, create a target profile, then port only the features I name. Match hooks by signatures, constants, and callers, not e23 class names or offsets. Keep original game content and settings, build a separate JAR/JAD, test against the expected behavior, and state coverage gaps.
3. Name the features, for example: *Low Memory camera lock, player names, and lag fixes*.
4. Test the resulting JAR/JAD in an emulator (see below) or on a phone.

Note: `build.py` rebuilds the **bundled e23 build only** and rejects unknown JARs on purpose; it is not a generic patcher. For another game the AI follows `docs/NEW_TARGET.md` and builds a separate JAR.

## What's inside
| Path | Contents |
|---|---|
| `START_HERE.md` | Overview, release notes and rebuild steps |
| `AI_HANDOFF.md` | Instructions and starter prompt for the AI, plus which files to read per feature |
| `docs/` | Port recipes (camera and branding, HUD and stamina, lag, pass target name), new-target guide, port map, JDK 8 setup, validation and build log |
| `source/patch/` | Editable Java patch sources (`E23Port`, `zMatchHud`, `CameraLock`, `LagPort`, `zLagCache`) |
| `source/tests/` | Regression tests and a test runner |
| `source/wok-reference/` | Reading-aid sources (`zOpponentHud`, `FontStyles`) |
| `tools/` | `inspect_pes.py`, `pes_metadata.py`, and build and test dependencies (ASM, MicroEmu, BlueCove) |
| `targets/` | Target profile template and the e23 release inventory |
| `inputs/` | Base and donor JARs and the fingerprint manifest for rebuilding e23 |
| `play/` | The finished e23 JAR/JAD to install |
| `server/` | Optional Go relay source (`PES2016_Server.go`), not part of the game build |
| `Decompiled_Vineflower e23_online.jar/` | Decompiled e23 for exploration (read-only reference) |
| `build.py`, `SHA256SUMS.txt` | Reproducible build script and integrity checksums |

## Rebuild the bundled e23
Install Python 3 and a JDK 8 (see [`docs/JDK8.md`](docs/JDK8.md)), then:
```
python build.py --jdk "/path/to/jdk8" --out rebuilt --tests
```

## Run the games
- PC: [KEmulator 2.22.1](https://github.com/shinovon/KEmulator/releases/tag/v2.22.1)
- Android: [J2ME Loader (GitHub)](https://github.com/nikita36078/J2ME-Loader/releases/tag/1.8.2) or [J2ME Loader (Google Play)](https://play.google.com/store/apps/details?id=ru.playsoftware.j2meloader&hl=en)

## Disclaimer
This is an unofficial fan project, not affiliated with or endorsed by Konami or the PES / eFootball rights holders. The original game binaries, decompiled code and assets included for reference remain the property of their respective owners, and no license to redistribute them is granted by this repository. Back up your saves before installing a modded JAR. Always keep your original JAR intact.
