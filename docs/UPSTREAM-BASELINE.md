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

The complete upstream repository and Git history have been imported into `ricodessau-create/RicoAsyncEdit` as merge commit `102a99bd7a6d92b34c8e88c9a0c98575c56f3aca`, with upstream commit `547751987d11c881dbb9c9b997201d59345d459d` as its second parent. The import contains 2,559 tree entries and retains `LICENSE.txt` and `NOTICE.txt`. The upstream CI workflows are archived under `ci/upstream-workflows/`; RicoAsyncEdit has its own Java 25 build workflow. The first server deliverable will target Paper, but modules must not be deleted merely because they are not part of the Paper runtime.

## Compatibility finding

The upstream `settings.gradle.kts` at this commit includes Bukkit adapters for:

`1_21`, `1_21_4`, `1_21_5`, `1_21_6`, `1_21_9`, `1_21_11`, `26.1`, `26.2`, and `26.3`.

The upstream build already lists adapters for 26.1, 26.2, and 26.3, but no 26.4 adapter. RicoAsyncEdit's target is the complete range 26.1–26.4 inclusive. We should preserve and validate the three existing adapter lines, then implement and test a 26.4 adapter (or deliberately refactor the adapter strategy). Support must not be claimed for any minor version until its exact Paper build passes the compatibility suite.

Paper's current developer guidance specifies the 26.4 API coordinate pattern and Java 25 toolchain. Pin a concrete Paper 26.4 build in CI rather than relying on an unbounded version for release validation.

## Licensing

The upstream `LICENSE.txt` identifies the WorldEdit codebase as GNU General Public License, version 3 (GPL-3.0). Preserve the complete upstream license and notices, mark downstream modifications, and comply with the applicable source and redistribution obligations. This note is not a substitute for reviewing every license and notice in the imported tree and its dependencies.

## Next technical actions

1. Build the imported upstream baseline with Java 25 and fix only verified build integration issues.
2. Keep the upstream commit above as the initial baseline and record every downstream change.
3. Trace the existing 26.3 adapter and map every version-specific NMS dependency.
4. Compare the 26.3 adapter's referenced NMS/API classes with Paper 26.4 and implement a dedicated 26.4 adapter.
5. Validate the existing 26.1, 26.2, and 26.3 adapters against pinned Paper builds.
6. Validate 26.4 startup, chunk/block mutation, NBT/block entities, entities, lighting, biome handling, scheduling, and shutdown.
7. Run the full regression suite on all four versions before adding RicoAsyncEdit-specific features.
