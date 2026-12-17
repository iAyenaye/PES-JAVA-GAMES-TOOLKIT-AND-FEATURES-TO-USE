# Starting with another PES JAR

1. Copy the target JAR; leave the original intact. Choose only the requested features using `AI_HANDOFF.md` and `PORT_MAP.md`. `build.py` intentionally rejects unknown hashes and is not a generic JAR patcher.
2. Run `python3 tools/inspect_pes.py path/to/target.jar --out target-inventory.json`. This read-only inventory records source hash, Java ME metadata, class versions, candidate anchors, signature entries and hashes for each JAR entry. Search results are leads, not proof of matching code.
3. Copy `targets/PROFILE_TEMPLATE.json` to a target-specific name. Record each verified hook and descriptor, owner/field/slot, expected match count, and why that hook is safe. Confirm actual bytecode (`javap -classpath target.jar -p -c -s <class>` with JDK 8) against any decompile. Don't reuse e23 class names, offsets, setting indices, assets or save keys automatically.
4. Adapt the smallest recipe. For camera and branding use `CAMERA_BRANDING_PORT.md`; for earlier features keep the original `HUD_STAMINA_PORT.md` and `LAG_PORT.md` workflows. For Online/LAN reuse the settings/editor lifecycle tests and preserve the target transport. Keep signed originals intact.
5. Add input SHA guards, assertions for exact hook matches, and a test that would fail on the unpatched target. Use the documented CLDC stack-map procedure, not desktop-only classfiles. Build a new JAR/JAD.
6. Run `python3 tools/inspect_pes.py path/to/patched.jar --compare path/to/target.jar --out target-after.json`. Review `entry_delta` against your allowlist (the comparison baseline is `--compare`). Pass the tests, record limitations, and ship source/profile/build log beside the matching play files.

The ZIP includes the exact e23 sources and dependencies, a historical decompile for exploration, and release integrity checks in `SHA256SUMS.txt` (checksums only, no cryptographic signature). Start a new variant with the profile rather than editing or replacing the shipped e23 build.
