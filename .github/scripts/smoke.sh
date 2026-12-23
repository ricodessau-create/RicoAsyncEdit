#!/usr/bin/env bash
# Starts a real Paper server through the run-paper Gradle task, waits for startup, checks that RicoAsyncEdit
# enabled cleanly, then stops the server. Usage: smoke.sh <minecraft-version>
set -u

VERSION="${1:?minecraft version required, e.g. 26.4}"
LOG="smoke-${VERSION}.log"
FIFO="$(mktemp -u)"
mkfifo "$FIFO"
: > "$LOG"

# configure-on-demand (gradle.properties) breaks the runServer-* tasks: they evaluate :worldedit-bukkit lazily
RICO_SELFTEST=1 ./gradlew ":runServer-${VERSION}" --no-configure-on-demand --no-daemon --console=plain < "$FIFO" > "$LOG" 2>&1 &
GRADLE_PID=$!
exec 3> "$FIFO"

started=0
for _ in $(seq 1 120); do # up to 10 minutes
  if grep -q 'Done (' "$LOG"; then started=1; break; fi
  if ! kill -0 "$GRADLE_PID" 2>/dev/null; then break; fi
  sleep 5
done

if [ "$started" = 1 ]; then
  echo "version RicoAsyncEdit" >&3
  for _ in $(seq 1 60); do # up to 5 minutes for the editing self-test
    if grep -q 'RICO-SELFTEST DONE' "$LOG"; then break; fi
    sleep 5
  done
fi
echo "stop" >&3
for _ in $(seq 1 24); do
  kill -0 "$GRADLE_PID" 2>/dev/null || break
  sleep 5
done
kill "$GRADLE_PID" 2>/dev/null || true
exec 3>&-
rm -f "$FIFO"

echo "================ relevant log lines ($VERSION) ================"
grep -n -i -E 'RICO-SELFTEST|RicoAsyncEdit|FastAsyncWorldEdit|WorldEdit|Done \(|Error occurred|Could not load|Exception|FAILURE|What went wrong|Caused by' "$LOG" | grep -v -E '^[0-9]+:> Task|paperweight' | head -80
echo "================ last 60 lines of the run ===================="
tail -60 "$LOG" | cut -c1-300
echo "================================================================"

fail=0
if [ "$started" != 1 ]; then echo "FAIL: server did not reach 'Done' in time"; fail=1; fi
if ! grep -q 'RICO-SELFTEST DONE failures=0' "$LOG"; then echo "FAIL: editing self-test did not finish with 0 failures"; fail=1; fi
if ! grep -q 'Enabling RicoAsyncEdit' "$LOG"; then echo "FAIL: RicoAsyncEdit was never enabled"; fail=1; fi
if grep -q -E 'Error occurred while enabling RicoAsyncEdit|Could not load .*RicoAsyncEdit|Disabling RicoAsyncEdit' "$LOG" \
   && ! grep -q 'Stopping server' "$LOG"; then echo "FAIL: RicoAsyncEdit failed to enable"; fail=1; fi
if grep -q -E 'Error occurred while enabling RicoAsyncEdit|Could not load .*RicoAsyncEdit' "$LOG"; then
  echo "FAIL: enable error found"; fail=1
fi
if [ "$fail" = 0 ]; then echo "PASS: Paper ${VERSION} started and RicoAsyncEdit enabled"; fi
exit "$fail"
