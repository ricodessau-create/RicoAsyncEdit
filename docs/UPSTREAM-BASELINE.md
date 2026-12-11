# Upstream baseline assessment

Assessment date: 2026-12-11

## Selected upstream source

- Repository: https://github.com/IntellectualSites/FastAsyncWorldEdit
- Branch: `main`
- Commit: `547751987d11c881dbb9c9b997201d59345d459d`
- Commit date: 2026-12-09T05:11:44Z
- Commit subject: `fix: WorldEdit#2875 tree generator (#3759)`
- Recursive tree: 2,550 entries (1,992 files and 558 directories) at the assessed commit.
- Top-level project areas include `worldedit-bukkit`, `worldedit-core`, `worldedit-cli`, `worldedit-libs`, `worldedit-fabric`, `worldedit-forge`, `worldedit-mod`, and `worldedit-sponge`.

The complete upstream repository must be retained for provenance, feature parity, shared libraries, and upstream build logic. The first server deliverable will target Paper, but modules must not be deleted merely because they are not part of the Paper runtime.

## Compatibility finding

The upstream `settings.gradle.kts` at this commit includes Bukkit adapters for:

`1_21`, `1_21_4`, `1_21_5`, `1_21_6`, `1_21_9`, `1_21_11`, `26.1`, `26.2`, and `26.3`.

There is no `26.4` adapter in that upstream build configuration. The 26.4 work must therefore be implemented and tested as a new compatibility adapter (or the upstream adapter strategy must be deliberately refactored), not achieved by changing a version string.

Paper's current developer guidance specifies the 26.4 API coordinate pattern and Java 25 toolchain. Pin a concrete Paper 26.4 build in CI rather than relying on an unbounded version for release validation.

## Licensing

The upstream `LICENSE.txt` identifies the WorldEdit codebase as GNU General Public License, version 3 (GPL-3.0). Preserve the complete upstream license and notices, mark downstream modifications, and comply with the applicable source and redistribution obligations. This note is not a substitute for reviewing every license and notice in the imported tree and its dependencies.

## Next technical actions

1. Import/fork the full upstream Git repository with history; do not download a source ZIP.
2. Keep the upstream commit above as the initial baseline or record a newer commit if the fork is created later.
3. Build the unmodified upstream baseline first.
4. Inventory every Bukkit adapter and trace the 26.3 adapter's implementation and tests.
5. Implement the 26.4 adapter, including API/NMS changes and safe chunk/world scheduling.
6. Run the full regression suite before adding RicoAsyncEdit-specific features.
