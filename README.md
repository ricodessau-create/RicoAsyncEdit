# RicoAsyncEdit

**RicoAsyncEdit** is an independent downstream continuation of [FastAsyncWorldEdit (FAWE)](https://github.com/IntellectualSites/FastAsyncWorldEdit), targeting **Paper / Minecraft Java 26.1, 26.2, 26.3, and 26.4**.

The project goal is full FAWE feature parity. This is not intended to be a reduced WorldEdit clone.

## Project status

**Initial build verified; compatibility work in progress.** The complete FAWE source tree is imported at upstream commit `547751987d11c881dbb9c9b997201d59345d`, including its Git history, GPL-3.0 license, and NOTICE. The first Java 25 clean build and automated tests passed in [GitHub Actions run #13](https://github.com/ricodessau-create/RicoAsyncEdit/actions/runs/48809305302) before the current rename and 26.4 work. Paper 26.1.2, 26.2, and 26.3 have upstream adapter modules. A first-pass 26.4 source scaffold exists, but its first compile against the 26.4 dev bundle reported 38 API incompatibilities. It is temporarily excluded from the default Gradle build so the already-supported adapter builds can be validated independently; 26.4 is not yet buildable. The generated JAR is an experimental test build, not a release; no runtime compatibility or complete FAWE-parity claim is made.

## Non-negotiable goals

- Preserve the complete upstream FAWE and WorldEdit feature set, including commands, tools, brushes, masks, patterns, clipboard and schematic formats, history, integrations, permissions, configuration, and APIs.
- Keep upstream functionality and fixes traceable; do not silently remove or weaken existing behavior.
- Add RicoAsyncEdit improvements in isolated, testable modules.
- Target Paper 26.1, 26.2, 26.3, and 26.4 using the supported Paper API wherever possible; isolate version-specific internals behind adapters. 26.4 requires a new adapter and compatibility validation.
- Never access unsafe server/world state from arbitrary asynchronous threads. Follow Paper's threading and scheduling contracts.
- Publish reproducible builds and test reports. A successful compilation alone is not a stability claim.

## Development principles

1. Preserve and pin the identifiable upstream FAWE commit/tag before changing implementation code.
2. Maintain an upstream-to-downstream change log and regularly review upstream updates.
3. Build a complete feature inventory and map every feature to source modules and tests.
4. Keep compatibility changes separate from RicoAsyncEdit-specific features.
5. Test commands, formats, integrations, permissions, large edits, cancellation, history, restart behavior, and failure recovery.
6. Mark a feature complete only when its implementation and relevant tests pass.

## Planned RicoAsyncEdit additions

- Adaptive edit scheduling with configurable server-load limits.
- Detailed queue and operation progress reporting.
- More robust cancellation and shutdown handling.
- Improved history storage controls and observability.
- Optional recovery journal for interrupted operations, with explicit safety guarantees.
- Performance diagnostics for queue depth, throughput, memory use, and chunk workload.

These additions must not compromise FAWE behavior, data integrity, or compatibility.

## Build and compatibility

The intended target range is Paper 26.1 through 26.4 inclusive. Paper 26.1–26.3 have imported adapters; the 26.4 adapter is in active porting and currently excluded from the default Gradle build because its API differences are unresolved. Each Minecraft minor version must be validated against a pinned Paper build and have a matching version adapter where required. The shared engine should remain common; version-specific API/NMS code belongs in isolated adapters. Java 25 is the intended toolchain, subject to verification against each pinned Paper build. See [Paper's project setup documentation](https://docs.papermc.io/paper/dev/project-setup/) and [Paper's getting-started requirements](https://docs.papermc.io/paper/getting-started/).

The experimental Bukkit JAR is available as the `bukkit-build` artifact in GitHub Actions. It must not be used as a production release until the 26.4 adapter, runtime tests for every target, feature-parity checks, and release review are complete.

## Upstream and licensing

RicoAsyncEdit is intended to remain a compliant downstream fork. Upstream copyright notices, license texts, attribution, and source-distribution obligations must be preserved. Before redistribution, verify the exact license files and notices in the pinned upstream revision and include all required notices for the complete dependency/source tree.

- Upstream: https://github.com/IntellectualSites/FastAsyncWorldEdit
- Paper: https://github.com/PaperMC/Paper

## Contributing

See [CONTRIBUTING.md](CONTRIBUTING.md) for the development and validation rules.
