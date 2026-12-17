# shared by the emulator scripts: one fixed virtual phone (Android 14, 1080x2340, 440 dpi)
export ANDROID_HOME=${ANDROID_HOME:-/usr/local/lib/android/sdk}
export ANDROID_SDK_ROOT=$ANDROID_HOME ANDROID_USER_HOME=$HOME/.android ANDROID_AVD_HOME=$HOME/.android/avd
mkdir -p "$ANDROID_AVD_HOME"
export PATH=$ANDROID_HOME/emulator:$ANDROID_HOME/platform-tools:$ANDROID_HOME/cmdline-tools/latest/bin:$PATH
AVD=vizee
SNAP=ready
EMU_OPTS="-avd $AVD -port 5554 -no-window -noaudio -no-boot-anim -gpu swiftshader_indirect -camera-back none -camera-front none -no-metrics"

start_emulator() { # extra emulator options
  nohup emulator $EMU_OPTS "$@" > emulator.log 2>&1 &
  EMU_PID=$!
}

# waits until Android answers; $1 = seconds to allow
wait_booted() {
  local end=$((SECONDS + $1))
  while [ $SECONDS -lt $end ]; do
    kill -0 $EMU_PID 2>/dev/null || { echo "emulator stopped"; return 1; }
    if [ "$(timeout 5 adb -s emulator-5554 shell getprop sys.boot_completed 2>/dev/null | tr -d '\r')" = 1 ] &&
       timeout 10 adb -s emulator-5554 shell pm path android > /dev/null 2>&1; then return 0; fi
    sleep 1
  done
  echo "no answer after $1 s"; return 1
}

stop_emulator() {
  timeout 60 adb -s emulator-5554 emu kill > /dev/null 2>&1 || true
  for _ in $(seq 60); do kill -0 $EMU_PID 2>/dev/null || return 0; sleep 1; done
  kill -9 $EMU_PID 2>/dev/null || true
}
