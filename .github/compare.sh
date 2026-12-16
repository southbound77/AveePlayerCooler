#!/bin/bash
# Side-by-side check: drives the real Avee Player 1.2.252 and Vizee through the same screens
# with the same taps, and screenshots both, so differences show up without anyone pointing at them.
# Output: compare/<app>_<nn>_<screen>.png (app = avee or vizee).
set -u
mkdir -p compare
[ -f avee-ref.apk ] || { echo "no reference APK"; exit 0; }

AVEE=com.daaw.avee
VIZEE=com.southbound.vizee

adb install -r -g avee-ref.apk > /dev/null || { echo "reference install failed"; exit 0; }
# offline, so the free version's full-screen ads can't load over the screens being compared
adb shell svc wifi disable; adb shell svc data disable; adb shell cmd connectivity airplane-mode enable 2>/dev/null || true
sleep 3
for p in $AVEE $VIZEE; do
  adb shell pm grant $p android.permission.READ_MEDIA_AUDIO 2>/dev/null || true
  adb shell pm grant $p android.permission.POST_NOTIFICATIONS 2>/dev/null || true
done

portrait()  { adb shell settings put system accelerometer_rotation 0; adb shell settings put system user_rotation 0; sleep 3; }
landscape() { adb shell settings put system accelerometer_rotation 0; adb shell settings put system user_rotation 1; sleep 4; }

# centre of the first on-screen view whose resource id ends in :id/$1 (or whose text is $1 with -t)
find_view() {
  adb shell uiautomator dump /sdcard/ui.xml > /dev/null 2>&1
  adb shell cat /sdcard/ui.xml 2>/dev/null | python3 -c '
import sys, re
x = sys.stdin.read(); mode, key = sys.argv[1], sys.argv[2]
for n in re.finditer(r"<node [^>]*>", x):
    t = n.group(0)
    ok = (mode == "id" and re.search(r"resource-id=\"[^\"]*:id/%s\"" % re.escape(key), t)) or \
         (mode == "text" and re.search(r"text=\"[^\"]*%s[^\"]*\"" % re.escape(key), t, re.I)) or \
         (mode == "desc" and re.search(r"content-desc=\"[^\"]*%s[^\"]*\"" % re.escape(key), t, re.I))
    if not ok: continue
    b = re.search(r"bounds=\"\[(\d+),(\d+)\]\[(\d+),(\d+)\]\"", t)
    if b:
        x1, y1, x2, y2 = map(int, b.groups())
        if x2 > x1 and y2 > y1:
            print((x1 + x2) // 2, (y1 + y2) // 2); break
' "$1" "$2"
}
tap_id()   { local p; p=$(find_view id "$1");   [ -n "$p" ] && adb shell input tap $p && return 0; echo "   (no $1)"; return 1; }
tap_desc() { local p; p=$(find_view desc "$1"); [ -n "$p" ] && adb shell input tap $p && return 0; echo "   (no desc $1)"; return 1; }
tap_text() { local p; p=$(find_view text "$1"); [ -n "$p" ] && adb shell input tap $p && return 0; echo "   (no \"$1\")"; return 1; }

size() { adb shell wm size | tail -1 | sed 's/.*: //'; }
swipe_left()  { local w h; IFS=x read w h <<< "$(cur)"; adb shell input swipe $((w*85/100)) $((h/2)) $((w*15/100)) $((h/2)) 250; sleep 2; }
swipe_right() { local w h; IFS=x read w h <<< "$(cur)"; adb shell input swipe $((w*15/100)) $((h/2)) $((w*85/100)) $((h/2)) 250; sleep 2; }
# current screen size, rotated if landscape
cur() {
  local w h r; IFS=x read w h <<< "$(size)"; r=$(adb shell settings get system user_rotation | tr -d '\r')
  if [ "$r" = "1" ] || [ "$r" = "3" ]; then echo "${h}x${w}"; else echo "${w}x${h}"; fi
}

shot() { adb exec-out screencap -p > "compare/${APP}_$(printf %02d $N)_$1.png"; N=$((N + 1)); }

run_app() {
  APP=$1; PKG=$2; N=0
  echo "== $APP"
  adb shell am force-stop $AVEE; adb shell am force-stop $VIZEE
  # fresh start for both (the earlier random-tap test may have changed Vizee's settings)
  adb shell pm clear $PKG > /dev/null
  adb shell pm grant $PKG android.permission.READ_MEDIA_AUDIO 2>/dev/null || true
  adb shell pm grant $PKG android.permission.POST_NOTIFICATIONS 2>/dev/null || true
  for perm in RECORD_AUDIO READ_MEDIA_IMAGES READ_MEDIA_VIDEO; do   # Avee asks for these on first start
    adb shell pm grant $PKG android.permission.$perm 2>/dev/null || true
  done
  portrait
  adb shell monkey -p $PKG -c android.intent.category.LAUNCHER 1 > /dev/null 2>&1
  sleep 14                                   # splash + library load
  # first start of Avee: its licence screen and the welcome tip (the same taps a first-time user makes)
  tap_text "I AGREE" > /dev/null && sleep 4
  tap_text "get started" > /dev/null && sleep 2
  shot library
  # play the first test song: Library > Everything > test1
  tap_text "Everything" && sleep 3
  tap_text "test1" && sleep 4
  shot library_playing
  adb shell input keyevent BACK; sleep 2
  shot library_bar
  tap_id btnVolume && sleep 2 && shot volume_popup && adb shell input keyevent BACK && sleep 1
  tap_id btnMediaControlsOverflow && sleep 2 && shot overflow_popup && adb shell input keyevent BACK && sleep 1
  swipe_left;  shot queue
  swipe_left;  sleep 3
  # a swipe can be dropped while the page is busy: still on the queue page? swipe again
  for t in 1 2; do [ -n "$(find_view text 'Clear Queue')" ] && { swipe_left; sleep 3; }; done
  shot visualizer
  local w h; IFS=x read w h <<< "$(cur)"
  adb shell input tap $((w/2)) $((h/2)); sleep 2; shot visualizer_fullscreen
  adb shell input tap $((w/2)) $((h/2)); sleep 2
  # The visualizer animates, so uiautomator can't read that screen: use the icons' places instead
  # (measured from earlier screenshots at 1080x1920; Avee: grid 749, pencil 880; Vizee: grid 665, pencil 819; y 142).
  python3 -c 'import PIL' 2>/dev/null || pip install --quiet pillow > /dev/null 2>&1
  local gx px; if [ "$APP" = avee ]; then gx=749; px=880; else gx=665; px=819; fi
  bar_shown() { adb exec-out screencap -p > /tmp/bar.png; python3 -c "
from PIL import Image; im=Image.open('/tmp/bar.png').convert('L'); print(1 if max(im.getpixel(($gx+dx,142+dy)) for dx in range(-12,13,3) for dy in range(-12,13,3))>200 else 0)"; }
  vis_btn() { [ "$(bar_shown)" = 1 ] || { adb shell input tap $((w/2)) $((h/2)); sleep 2; }; [ "$(bar_shown)" = 1 ] || return 1; adb shell input tap $1 142; }
  if vis_btn $gx; then
    sleep 4
    [ "$APP" = avee ] && { adb shell input tap 993 690; sleep 2; }   # Avee: close its "follow us" popup (the X) first
    shot chooser; adb shell input keyevent BACK; sleep 2
  fi
  # editor (pencil): the list, then the first element's settings
  if vis_btn $px; then
    sleep 5; shot editor
    tap_text "AudioProvider" > /dev/null || tap_text "Bars" > /dev/null; sleep 3; shot editor_element
    landscape; sleep 3; shot land_editor_element
    portrait; sleep 3
    adb shell input keyevent BACK; sleep 2; adb shell input keyevent BACK; sleep 2
  fi
  # drawer: swipe in from the left edge
  adb shell input swipe 2 $((h/2)) $((w*70/100)) $((h/2)) 300; sleep 2; shot drawer; adb shell input keyevent BACK; sleep 1
  landscape
  shot land_visualizer
  swipe_right; shot land_queue
  swipe_right; shot land_library
  portrait
  adb shell am force-stop $PKG
}

run_app avee $AVEE
run_app vizee $VIZEE
adb shell settings put system user_rotation 0
ls compare | wc -l
