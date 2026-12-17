#!/bin/bash
# Makes the cached emulator once: install Android 14, boot it, add the test songs and the real
# Avee Player 1.2.252, then save a snapshot of the running phone. Every test job starts from it.
set -euo pipefail
cd "$(dirname "$0")/../.."
. .github/emulator/env.sh
IMAGE="system-images;android-34;google_apis;x86_64"
yes 2>/dev/null | sdkmanager --licenses > /dev/null || true
sdkmanager --install emulator platform-tools "$IMAGE" > /dev/null
rm -rf "$ANDROID_AVD_HOME/$AVD.avd" "$ANDROID_AVD_HOME/$AVD.ini"
echo no | avdmanager create avd -n $AVD -k "$IMAGE" --force > /dev/null
cfg=$ANDROID_AVD_HOME/$AVD.avd/config.ini
sed -i -E '/^(hw\.lcd\.|hw\.ramSize|hw\.cpu\.ncore|hw\.mainKeys|hw\.keyboard|disk\.dataPartition|vm\.heapSize|skin\.|showDeviceFrame|fastboot\.)/d' "$cfg"
cat >> "$cfg" <<'C'
hw.lcd.width=1080
hw.lcd.height=2340
hw.lcd.density=440
hw.ramSize=3072
hw.cpu.ncore=4
hw.mainKeys=no
hw.keyboard=yes
disk.dataPartition.size=4G
vm.heapSize=576
skin.name=1080x2340
skin.path=1080x2340
C
start_emulator -no-snapshot
wait_booted 300
A="adb -s emulator-5554"
$A shell input keyevent 82
# a still, repeatable phone: no clock changes, no notifications icons, offline (no ads), no first-run hints
$A shell settings put global sysui_demo_allowed 1
$A shell settings put secure immersive_mode_confirmations confirmed
$A shell settings put system screen_off_timeout 2147483647
$A shell settings put global verifier_verify_adb_installs 0
$A shell settings put global package_verifier_enable 0
$A shell svc power stayon true
$A shell cmd connectivity airplane-mode enable || true
$A shell svc wifi disable || true; $A shell svc data disable || true
python3 .github/compare/songs.py test-songs
$A push test-songs/. /sdcard/Music/ > /dev/null
$A shell content call --method scan_volume --uri content://media --arg external_primary > /dev/null 2>&1 || true
for _ in $(seq 30); do
  n=$($A shell content query --uri content://media/external/audio/media --projection _id --where "is_music=1" | grep -c "^Row" || true)
  [ "$n" -ge 43 ] && break; sleep 2
done
echo "songs in the media library: $n"
[ "$n" -ge 43 ]
$A install -r -g avee-ref.apk
sleep 20   # let first-boot work finish before the snapshot
$A emu avd snapshot save $SNAP
$A emu avd snapshot list
stop_emulator
rm -f "$ANDROID_AVD_HOME/$AVD.avd"/*.lock
du -sh "$ANDROID_HOME/emulator" "$ANDROID_HOME/system-images" "$ANDROID_AVD_HOME"
