# FAWE feature parity tracking

This is the tracking index for the full upstream feature set. The complete upstream source is present at commit `547751987d11c881dbb9c9b997201d59345d459d`; implementation has not yet been individually inventoried or validated. The authoritative inventory must cover command registrations, permission nodes, configuration defaults, public API, formats, and integrations.

| Feature family | Inventory | Port/compatibility | Tests | Status |
|---|---:|---:|---:|---|
| WorldEdit selections and tools | Pending | Pending | Pending | Not assessed |
| Editing commands and operations | Pending | Pending | Pending | Not assessed |
| Clipboard, transforms and paste | Pending | Pending | Pending | Not assessed |
| Undo, redo and history | Pending | Pending | Pending | Not assessed |
| Brushes, shapes and generators | Pending | Pending | Pending | Not assessed |
| Patterns, masks and filters | Pending | Pending | Pending | Not assessed |
| Schematics and clipboard formats | Pending | Pending | Pending | Not assessed |
| Blocks, block states, NBT and block entities | Pending | Pending | Pending | Not assessed |
| Biomes, entities and structures | Pending | Pending | Pending | Not assessed |
| Queue, async processing and scheduling | Pending | Pending | Pending | Not assessed |
| Permissions, limits and protections | Pending | Pending | Pending | Not assessed |
| APIs, integrations and extensions | Pending | Pending | Pending | Not assessed |
| Configuration, translations and aliases | Pending | Pending | Pending | Not assessed |

## Status definitions

- **Not assessed:** upstream implementation has not yet been inventoried.
- **Mapped:** exact upstream implementation and expected behavior are recorded.
- **Adapted:** compatibility changes exist but are not yet fully validated.
- **Verified:** automated tests and documented integration tests pass on Paper 26.1.2, 26.2, 26.3, and 26.4.
- **Regressed:** a previously verified behavior no longer passes.

Do not infer parity from a successful build or a short manual smoke test.
