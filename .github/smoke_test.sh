#!/bin/bash
# Smoke test: install, open, tap around randomly, fail if the app crashed.
set -u
PKG=com.southbound.vizee

adb logcat -c
# test at a normal phone resolution (the emulator default is a tiny 320x640)
adb shell wm size 1080x2340
adb shell wm density 440
adb install -r -g VizeePlayer-debug.apk

# test songs, so the library has something to play
adb shell mkdir -p /sdcard/Music
adb push test1.wav test2.wav /sdcard/Music/ > /dev/null
adb shell content call --method scan_volume --uri content://media --arg external_primary > /dev/null 2>&1 || true
sleep 5

# permissions are pre-granted by `install -g`; grant the runtime ones explicitly too
adb shell pm grant $PKG android.permission.READ_MEDIA_AUDIO || true
adb shell pm grant $PKG android.permission.POST_NOTIFICATIONS || true

echo "== launch"
adb shell am start -W -n $PKG/com.southbound.aveecooler.MainActivity
sleep 12   # launch animation + library load

echo "== scripted playback + visualizer check"
adb shell am force-stop $PKG
adb logcat -c
adb shell am start -W -n $PKG/com.southbound.aveecooler.MainActivity --ez smokeTest true
sleep 25
# if the app is stuck, show where its main and GL threads are
PID=$(adb shell pidof $PKG | tr -d '\r')
if [ -n "$PID" ]; then
  adb shell debuggerd -j $PID > smoke-stacks.txt 2>/dev/null || true
  if ! adb logcat -d | grep -q "SMOKE"; then
    echo "!! no SMOKE output after 25 s; thread stacks:"
    awk '/^"main"/,/^$/' smoke-stacks.txt | head -40
    awk '/^"GLThread/,/^$/' smoke-stacks.txt | head -40
  fi
fi
sleep 95  # play, open visualizer, cycle through all 18 Avee templates + test variants
adb logcat -d > smoke-playback.txt
grep "SMOKE" smoke-playback.txt || true
if grep -q "VizeeCrash" smoke-playback.txt; then
  echo "!! app crashed (crash reporter):"; grep -A40 "VizeeCrash" smoke-playback.txt | head -60
fi
adb exec-out screencap -p > smoke-screen.png || true
echo "== waveform values"
grep -E "waveform in=" smoke-playback.txt | head -12 || echo "(none)"
echo "== engine messages"
grep -E "AveeEngine|cubiq-dbg|VizGLView" smoke-playback.txt | sort | uniq -c | sort -rn | head -40 || true
if ! grep -qE "SMOKE.*viz grid tiles=(1[89]|[2-9][0-9])" smoke-playback.txt; then
  echo "!! template grid did not fill"; exit 1
fi
mkdir -p smoke-viz
adb pull /sdcard/Android/data/$PKG/files/smoke/. smoke-viz/ > /dev/null 2>&1 || true
ls smoke-viz || true
if ! grep -q "SMOKE.*viz templates done" smoke-playback.txt; then
  echo "!! visualizer template test did not finish"
  grep -iE "VizGLView|VisualizerActivity|AndroidRuntime" smoke-playback.txt | head -40
  exit 1
fi
if grep -q "SMOKE.*viz template=.*failed=true" smoke-playback.txt; then
  echo "!! visualizer engine failed on a template:"
  grep -A25 -E "VizGLView|engine error" smoke-playback.txt | head -60
  exit 1
fi
grep -E "ExoPlayerImplInternal.*(Playback error|ExoPlaybackException)" smoke-playback.txt | head -5 || true
if grep -q "FATAL EXCEPTION" smoke-playback.txt && grep -A3 "FATAL EXCEPTION" smoke-playback.txt | grep -q "$PKG"; then
  echo "!! crash during playback/visualizer:"; grep -A30 "FATAL EXCEPTION" smoke-playback.txt | head -50; exit 1
fi
if grep -q "Playback error" smoke-playback.txt; then
  echo "!! playback error:"; grep -A15 "Playback error" smoke-playback.txt | head -40; exit 1
fi

echo "== random taps (monkey)"
adb shell monkey -p $PKG --throttle 250 --pct-syskeys 0 --pct-appswitch 0 --pct-anyevent 0 -s 42 -v 700 > smoke-monkey.txt 2>&1 || true
sleep 3

echo "== relaunch"
adb shell am start -W -n $PKG/com.southbound.aveecooler.MainActivity
sleep 6

adb logcat -d > smoke-logcat.txt

FAIL=0
echo "-- app warnings/errors (last 60):"
grep -E " [EW] (VizGLView|Avee|AndroidRuntime|VisualizerPage|vizengine|System.err)" smoke-logcat.txt | tail -60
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
  echo "-- where the app was stuck (main + GL threads):"
  adb root > /dev/null 2>&1; sleep 2
  T=$(adb shell ls -t /data/anr 2>/dev/null | head -1)
  [ -n "$T" ] && adb shell cat /data/anr/$T 2>/dev/null | awk '/^"(main|GLThread)/{p=1} p{print} /^$/{p=0}' | head -120
  FAIL=1
fi
if [ -z "$(adb shell pidof $PKG)" ]; then
  echo "!! app is not running after relaunch"
  FAIL=1
fi
[ $FAIL -eq 0 ] && echo "== smoke test passed"
exit $FAIL
