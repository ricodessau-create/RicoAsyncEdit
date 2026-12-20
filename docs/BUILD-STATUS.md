# Build verification

## Latest verified build

- Workflow: **RicoAsyncEdit build**
- Run: [#13](https://github.com/ricodessau-create/RicoAsyncEdit/actions/runs/48809305302)
- Commit: `4eab68d8a31ab73f1240055f0e5bfde74d7178b0`
- Runtime: Eclipse Temurin **Java 25**
- Command: `./gradlew clean build --no-daemon`
- Result: **successful**; all Gradle modules compiled and automated tests completed successfully.
- Bukkit artifact: `bukkit-build`
- Artifact size: **33,781,077 bytes** (33.78 MB decimal)
- SHA-256: `74e7ca23e549dfc215ddd40ce90a2888ca318639b01962289ba3e81e8c319f61`
- Artifact retention: 14 days from upload.

The successful build proves that the current source compiles and its automated build tests pass. It does **not** prove that the plugin starts on a live Paper server, that every FAWE feature works, or that Paper 26.1–26.4 is supported.

## Paper 26.4 adapter build

- Branch: `adapter-26.4`, run [50659950650](https://github.com/ricodessau-create/RicoAsyncEdit/actions/runs/50659950650), Java 25, `./gradlew clean build --no-daemon`: **successful** (includes `adapter-26.4`, compiled against Paper dev bundle `26.4.build.71-alpha`).
- `RicoAsyncEdit-Paper-2.16.4-SNAPSHOT.jar` SHA-256: `ea58e971b0c43c6747afa0d1077e85d76ba1e45afd60eed6876b696a56e19acb`
- `RicoAsyncEdit-Bukkit-2.16.4-SNAPSHOT.jar` SHA-256: `89aa14e0312496ae1f0826b427eaf3693167e37f971c12b355fb01b8a50f63be`
- `adapter-26.4` has no unit tests yet (`test NO-SOURCE`). No live 26.4 server run has been done.

## Remaining verification

- Start and stop the generated Paper JAR on real Paper servers.
- Exercise editing, clipboard, schematic, history, block entity/NBT, biome and entity operations.
- Test each supported Paper line independently.
- Implement and validate a dedicated 26.4 adapter before claiming 26.4 support.
- Complete the feature parity and stability test matrix before a production release.
