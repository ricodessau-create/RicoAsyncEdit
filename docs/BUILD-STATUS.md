# Build verification

The first build after the FAWE source import is intentionally a clean, full Gradle build using Java 25. CI command: `./gradlew clean build --no-daemon`.

The first workflow attempt was cancelled while concurrent repository commits were landing; it did not report a compilation result. The workflow now avoids cancelling an in-progress build. A successful build verifies compilation and automated tests only. Runtime compatibility remains separately gated for Paper 26.1.2, 26.2, 26.3, and 26.4.
