# RicoAsyncEdit roadmap

## Gate 0 — Establish the upstream baseline

- [ ] Import the complete upstream FastAsyncWorldEdit repository history/source.
- [ ] Record the exact upstream tag and commit SHA.
- [ ] Preserve upstream licenses, notices, authorship, and attribution.
- [ ] Verify the repository's license obligations before distributing modified binaries/source.
- [ ] Establish reproducible local and CI builds.

**Exit condition:** RicoAsyncEdit builds from the complete upstream source with no feature-removal patch.

## Gate 1 — Complete feature inventory

Inventory and map upstream code, commands, permissions, configuration keys, APIs, integrations, and data formats. At minimum, track:

- [ ] WorldEdit selection, regions, tools, wand, navigation, and CUI.
- [ ] Block editing commands: set, replace, walls, faces, overlay, naturalize, stack, move, smooth, drain, fix water/lava, and all upstream commands.
- [ ] Copy, cut, paste, rotate, flip, transforms, clipboard and lazy clipboard.
- [ ] Undo, redo, history storage, rollback, and history limits.
- [ ] Brushes, brush tools, shapes, generators, and tree generation.
- [ ] Patterns, masks, expressions, filters, block states, NBT, and block entities.
- [ ] Schematics and every upstream-supported import/export format and version.
- [ ] Biomes, entities, block entities, structures, and registry-aware operations.
- [ ] Queues, parallel processing, chunk scheduling, cancellation, progress, and limits.
- [ ] Permissions, region restrictions, protection integrations, and platform integrations.
- [ ] Configuration, translations, messages, commands, aliases, and public APIs.
- [ ] FAWE-specific optimizations and compatibility behavior.

Each item must be mapped to upstream implementation, downstream changes (if any), and automated/manual test evidence. Do not mark an item complete based only on the command existing.

## Gate 2 — Paper 26.1–26.4 compatibility

- [ ] Pin an exact Paper build for each supported target: 26.1.2 (26.1 line), 26.2, 26.3, and 26.4.
- [ ] Keep one shared engine and isolate version-specific API/NMS code in adapters.
- [ ] Pin JDK 25 and the upstream Gradle wrapper/toolchain after verifying each target.
- [ ] Resolve API and implementation changes without broad unsafe reflection.
- [ ] Verify registries, block states, item types, biomes, entities, NBT and serialization on every target.
- [ ] Verify chunk loading, mutation, lighting, entities, and scheduler/thread ownership on every target.
- [ ] Run startup, shutdown, reload-policy, and plugin integration tests for every target.
- [ ] Run the same command, schematic, history, and editing regression suite against all four Paper targets.

## Gate 3 — Regression and stability

- [ ] Command and permission regression suite.
- [ ] Schematic round-trip and cross-version format tests.
- [ ] Clipboard transform and entity/block-entity tests.
- [ ] Undo/redo and rollback integrity tests.
- [ ] Large edit throughput and memory profiling.
- [ ] Concurrent player operations, queue fairness, cancellation and server shutdown.
- [ ] Crash/restart behavior and data-integrity tests.
- [ ] Protection and region integration tests.

## Gate 4 — RicoAsyncEdit improvements

Only after parity and regression baselines are measurable:

- [ ] Adaptive, configurable queue throttling.
- [ ] Queue and operation diagnostics.
- [ ] Robust cancellation and graceful shutdown.
- [ ] History storage controls and metrics.
- [ ] Optional recovery journal, designed and tested for consistency.
- [ ] Performance dashboard/diagnostic commands.

## Gate 5 — Release

- [ ] Full feature matrix reviewed.
- [ ] No known critical data-loss or server-crash defects.
- [ ] Paper 26.1.2, 26.2, 26.3, and 26.4 compatibility suites pass on documented builds.
- [ ] Reproducible release artifact and checksums.
- [ ] Source, licenses, notices, changelog, and installation documentation published.

A release may be labelled experimental until all required gates pass. Full FAWE parity is not claimed before the feature matrix is complete.
