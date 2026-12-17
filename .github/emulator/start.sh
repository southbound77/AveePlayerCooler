#!/bin/bash
# Starts the cached emulator from its snapshot (a few seconds). If the snapshot does not load on this
# machine's CPU, it boots normally instead: the songs and Avee are on its disk either way.
set -uo pipefail
cd "$(dirname "$0")/../.."
. .github/emulator/env.sh
T=$SECONDS
rm -rf "$ANDROID_AVD_HOME/$AVD.avd"/*.lock
start_emulator -snapshot $SNAP -no-snapshot-save
if wait_booted 45 && timeout 20 adb -s emulator-5554 shell am get-current-user > /dev/null && timeout 30 adb -s emulator-5554 exec-out screencap -p > /dev/null; then
  echo "emulator up from the snapshot in $((SECONDS - T)) s"
else
  echo "::warning::snapshot did not load here ($(lscpu | sed -n 's/^Model name: *//p')), booting normally"
  tail -20 emulator.log
  kill -9 $EMU_PID 2>/dev/null; pkill -9 qemu-system 2>/dev/null; sleep 2
  rm -rf "$ANDROID_AVD_HOME/$AVD.avd"/*.lock
  start_emulator -no-snapshot
  wait_booted 240 || { tail -40 emulator.log; exit 1; }
  adb -s emulator-5554 shell input keyevent 82
  sleep 10
  echo "emulator booted in $((SECONDS - T)) s"
fi
grep -iE "snapshot" emulator.log | tail -5
disown -a
exit 0
