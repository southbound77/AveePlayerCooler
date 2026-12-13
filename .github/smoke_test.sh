#!/bin/bash
# Smoke test: install, open, tap around randomly, fail if the app crashed.
set -u
PKG=com.southbound.aveecooler

adb logcat -c
adb install -r -g AveePlayerCooler-debug.apk

# test songs, so the library has something to play
adb shell mkdir -p /sdcard/Music
adb push test1.mp3 test2.mp3 /sdcard/Music/ > /dev/null
adb shell content call --method scan_volume --uri content://media --arg external_primary > /dev/null 2>&1 || true
sleep 5

# permissions are pre-granted by `install -g`; grant the runtime ones explicitly too
adb shell pm grant $PKG android.permission.READ_MEDIA_AUDIO || true
adb shell pm grant $PKG android.permission.POST_NOTIFICATIONS || true

echo "== launch"
adb shell am start -W -n $PKG/.MainActivity
sleep 12   # launch animation + library load

echo "== random taps (monkey)"
adb shell monkey -p $PKG --throttle 250 --pct-syskeys 0 --pct-appswitch 0 --pct-anyevent 0 -s 42 -v 700 > smoke-monkey.txt 2>&1 || true
sleep 3

echo "== relaunch"
adb shell am start -W -n $PKG/.MainActivity
sleep 6

adb logcat -d > smoke-logcat.txt

FAIL=0
if grep -q "FATAL EXCEPTION" smoke-logcat.txt && grep -A3 "FATAL EXCEPTION" smoke-logcat.txt | grep -q "$PKG"; then
  echo "!! app crashed:"
  grep -A30 "FATAL EXCEPTION" smoke-logcat.txt | head -60
  FAIL=1
fi
if grep -q "// CRASH: $PKG" smoke-monkey.txt; then
  echo "!! monkey found a crash:"
  grep -A30 "// CRASH" smoke-monkey.txt | head -60
  FAIL=1
fi
if grep -q "ANR in $PKG" smoke-logcat.txt; then
  echo "!! app froze (ANR):"
  grep -A10 "ANR in $PKG" smoke-logcat.txt | head -30
  FAIL=1
fi
if [ -z "$(adb shell pidof $PKG)" ]; then
  echo "!! app is not running after relaunch"
  FAIL=1
fi
[ $FAIL -eq 0 ] && echo "== smoke test passed"
exit $FAIL
