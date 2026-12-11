# RicoAsyncEdit

**RicoAsyncEdit** is an independent downstream continuation of [FastAsyncWorldEdit (FAWE)](https://github.com/IntellectualSites/FastAsyncWorldEdit), targeting **Paper / Minecraft Java 26.1, 26.2, 26.3, and 26.4**.

The project goal is full FAWE feature parity. This is not intended to be a reduced WorldEdit clone.

## Project status

**Bootstrap / upstream import pending.** The repository exists and the project scope is defined, but the upstream FAWE source tree has not yet been imported. No compatibility or feature-completeness claim is made until the complete source is imported, built, and tested against pinned Paper builds for 26.1, 26.2, 26.3, and 26.4.

## Non-negotiable goals

- Preserve the complete upstream FAWE and WorldEdit feature set, including commands, tools, brushes, masks, patterns, clipboard and schematic formats, history, integrations, permissions, configuration, and APIs.
- Keep upstream functionality and fixes traceable; do not silently remove or weaken existing behavior.
- Add RicoAsyncEdit improvements in isolated, testable modules.
- Support Paper 26.1, 26.2, 26.3, and 26.4 using supported Paper APIs wherever possible; isolate version-specific internals behind adapters.
- Never access unsafe server/world state from arbitrary asynchronous threads. Follow Paper's threading and scheduling contracts.
- Publish reproducible builds and test reports. A successful compilation alone is not a stability claim.

## Development principles

1. Import and pin an identifiable upstream FAWE commit/tag before changing implementation code.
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

The supported target range is Paper 26.1 through 26.4 inclusive. Each Minecraft minor version must be validated against a pinned Paper build and have a matching version adapter where required. The shared engine should remain common; version-specific API/NMS code belongs in isolated adapters. Java 25 is the intended toolchain, subject to verification against each pinned Paper build. See [Paper's project setup documentation](https://docs.papermc.io/paper/dev/project-setup/) and [Paper's getting-started requirements](https://docs.papermc.io/paper/getting-started/).

There is no distributable JAR until the upstream source import and build pipeline are in place.

## Upstream and licensing

RicoAsyncEdit is intended to remain a compliant downstream fork. Upstream copyright notices, license texts, attribution, and source-distribution obligations must be preserved. Before redistribution, verify the exact license files and notices in the pinned upstream revision and include all required notices for the complete dependency/source tree.

- Upstream: https://github.com/IntellectualSites/FastAsyncWorldEdit
- Paper: https://github.com/PaperMC/Paper

## Contributing

See [CONTRIBUTING.md](CONTRIBUTING.md) for the development and validation rules.
