"""Drives one app (the real Avee Player 1.2.252, or Vizee) through one suite of screens and saves, for
every stop, a screenshot and the list of views on it. Both apps get exactly the same steps, so
report.py can lay the results side by side. A step an app has no button for is written down as missing
and the run goes on: that is a finding, not a failure.

  python3 drive.py <avee|vizee> <suite> <portrait|landscape> <output folder>
"""
import json, os, re, subprocess, sys, time, traceback
import xml.etree.ElementTree as ET

APP, SUITE, ORIENT, OUT = sys.argv[1:5]
PKG = {"avee": "com.daaw.avee", "vizee": "com.southbound.vizee"}[APP]
OTHER = {"avee": "com.southbound.vizee", "vizee": "com.daaw.avee"}[APP]
SERIAL = "emulator-5554"
os.makedirs(OUT, exist_ok=True)
T0 = time.time()
DP = 440 / 160


def log(*a): print("%6.1f" % (time.time() - T0), *a, flush=True)


def sh(cmd, timeout=40, raw=False):
    try:
        r = subprocess.run(["adb", "-s", SERIAL, "exec-out" if raw else "shell", cmd], capture_output=True, timeout=timeout)
        return r.stdout if raw else r.stdout.decode(errors="replace").replace("\r", "")
    except subprocess.TimeoutExpired:
        log("!! timeout:", cmd); return b"" if raw else ""


import uiautomator2 as u2
d = u2.connect(SERIAL)


# ------------------------------------------------------------------ looking at the screen

class Node:
    def __init__(s, e):
        a = e.attrib
        s.pkg, s.cls, s.text, s.desc = a.get("package", ""), a.get("class", "").split(".")[-1], a.get("text", ""), a.get("content-desc", "")
        s.id = a.get("resource-id", "").split("/")[-1]
        m = list(map(int, re.findall(r"-?\d+", a.get("bounds", "[0,0][0,0]"))))
        s.box = m if len(m) == 4 else [0, 0, 0, 0]
        s.checked, s.selected, s.enabled = (a.get(k) == "true" for k in ("checked", "selected", "enabled"))
        s.clickable, s.scrollable = a.get("clickable") == "true", a.get("scrollable") == "true"
    w = property(lambda s: s.box[2] - s.box[0])
    h = property(lambda s: s.box[3] - s.box[1])
    mid = property(lambda s: ((s.box[0] + s.box[2]) // 2, (s.box[1] + s.box[3]) // 2))


LAST_XML = ""


def nodes(every=False):
    """Views on screen now (this app's windows only, unless every)."""
    global LAST_XML
    for _ in range(3):
        try:
            LAST_XML = d.dump_hierarchy(compressed=False)
            ns = [Node(e) for e in ET.fromstring(LAST_XML).iter("node")]
            return [n for n in ns if n.w > 0 and n.h > 0 and (every or n.pkg != "com.android.systemui")]
        except Exception as e:
            log("dump failed:", repr(e)[:120]); time.sleep(1)
    return []


def match(n, sel):
    kind, key = sel.split(":", 1)
    if kind == "id": return n.id == key
    if kind == "t": return n.text.strip().lower() == key.lower()
    if kind == "c": return key.lower() in n.text.lower()
    if kind == "d": return key.lower() in n.desc.lower()
    raise ValueError(sel)


def find(*sels, nth=0, ns=None):
    """First selector that matches something wins: id:x, t:exact text, c:part of text, d:part of description."""
    ns = nodes() if ns is None else ns
    for s in sels:
        hit = [n for n in ns if match(n, s)]
        if len(hit) > nth: return hit[nth]
    return None


def size():
    return (1080, 2340) if ROT == "portrait" else (2340, 1080)


ROT = "portrait"


def rotate(o):
    global ROT
    sh("settings put system accelerometer_rotation 0; settings put system user_rotation %d" % (o == "landscape"))
    if o != ROT: time.sleep(3)
    ROT = o


# ------------------------------------------------------------------ doing things

missing = []


def tap(*sels, nth=0, wait=1.2, scroll=False, why=None):
    n = find(*sels, nth=nth)
    if n is None and scroll:
        n = scroll_to(*sels, nth=nth)
    if n is None:
        missing.append(why or sels[0]); log("   not here:", sels); return False
    d.click(*n.mid); time.sleep(wait); return True


def hold(*sels, nth=0, wait=1.2):
    n = find(*sels, nth=nth)
    if n is None: missing.append("hold " + sels[0]); return False
    d.long_click(*n.mid, 0.9); time.sleep(wait); return True


def back(wait=1.2): d.press("back"); time.sleep(wait)


def drag(x1, y1, x2, y2, sec=0.35, wait=1.5):
    sh("input swipe %d %d %d %d %d" % (x1, y1, x2, y2, sec * 1000)); time.sleep(wait)


def scroll_area():
    ns = [n for n in nodes() if n.scrollable and n.h > 200 and "Pager" not in n.cls and "Horizontal" not in n.cls]
    return max(ns, key=lambda n: n.w * n.h).box if ns else None


def scroll(dirn=1, part=0.7):
    """Scrolls the biggest list; returns True if its contents moved."""
    b = scroll_area()
    if not b: return False
    before = [(n.text, tuple(n.box)) for n in nodes() if n.text]
    x, h = b[0] + (b[2] - b[0]) // 3, b[3] - b[1]
    a, z = b[1] + h * (0.5 + part / 2), b[1] + h * (0.5 - part / 2)
    if dirn < 0: a, z = z, a
    drag(x, a, x, z, 0.8, 0.9)
    return before != [(n.text, tuple(n.box)) for n in nodes() if n.text]


def scroll_to(*sels, nth=0, tries=8):
    for _ in range(tries):
        if not scroll(): break
        n = find(*sels, nth=nth)
        if n: return n
    for _ in range(tries):
        if not scroll(-1): break
        n = find(*sels, nth=nth)
        if n: return n
    return None


taken = {}
pending_tips = set()


def slug(s): return re.sub(r"[^a-z0-9]+", "_", s.lower()).strip("_")[:40] or "x"


def save(name):
    png = sh("screencap -p", raw=True)
    with open(f"{OUT}/{name}.png", "wb") as f: f.write(png)
    nodes()
    with open(f"{OUT}/{name}.xml", "w") as f: f.write(LAST_XML)
    taken[name] = {"t": round(time.time() - T0, 1), "missing": missing[:]}
    missing.clear()


POPUPS = ("t:Not now", "t:Later", "t:Maybe later", "t:No thanks", "t:Skip", "d:Close sheet")


def tips():
    """Takes a picture of each first-time tip bubble, then closes it like a user would."""
    for _ in range(4):
        ns = nodes()
        x = find("id:imageViewShowCaseClose", ns=ns)
        if x is None: return
        t = find("id:textViewShowCaseTitle", "id:textViewShowCaseText", ns=ns)
        save("tip_" + slug(t.text if t else "bubble"))
        d.click(*x.mid); time.sleep(1)


def shot(name):
    tips()
    save(name)
    log("shot", name, ("(missing before it: %s)" % taken[name]["missing"]) if taken[name]["missing"] else "")


def alive():
    return bool(sh("pidof " + PKG).strip())


def launch(fresh=True, first_shots=False):
    """Starts the app the way a user does (launcher icon); fresh = as if just installed."""
    sh("am force-stop " + OTHER); sh("am force-stop " + PKG)
    if fresh:
        sh("pm clear " + PKG)
        for p in ("READ_MEDIA_AUDIO", "READ_MEDIA_IMAGES", "READ_MEDIA_VIDEO", "POST_NOTIFICATIONS", "RECORD_AUDIO"):
            sh(f"pm grant {PKG} android.permission.{p} 2>/dev/null")
    d.press("home"); time.sleep(0.5)
    sh(f"monkey -p {PKG} -c android.intent.category.LAUNCHER 1 > /dev/null 2>&1")
    seen_agree = False
    for i in range(25):
        time.sleep(1)
        ns = nodes()
        agree = find("t:I AGREE", "t:AGREE", ns=ns)
        if agree:
            if first_shots and not seen_agree: save("first_licence")
            seen_agree = True
            d.click(*agree.mid); time.sleep(2); continue
        if find("t:Everything", ns=ns) and (seen_agree or i > 5 or not fresh): break
    time.sleep(1)
    if first_shots: save("first_library")
    tips()
    for s in POPUPS:
        n = find(s)
        if n: save("popup_" + slug(n.text or n.desc)); d.click(*n.mid); time.sleep(1)


def play(song="0 Steady Tone"):
    """Library > Everything > the song."""
    tap("t:Everything", wait=2.5); tips()
    tap("t:" + song, wait=2.5, scroll=True); tips()


def swipe_page(dirn):
    w, h = size()
    y = int(h * 0.62)
    if dirn > 0: drag(int(w * .85), y, int(w * .15), y, 0.25, 2)
    else: drag(int(w * .15), y, int(w * .85), y, 0.25, 2)


VIZ_GRID = ("id:action_bar_viz_btn0", "id:btnVisTemplates", "d:Select Visualizer")
VIZ_EDIT = ("id:action_bar_viz_btn1", "id:btnVisEdit", "d:Edit Visualizer")
VIZ_EXPORT = ("id:action_bar_viz_btn5", "id:btnVisExport", "d:Export Video")


def to_queue():
    for _ in range(3):
        if find("t:Clear Queue", "t:Shuffle"): return True
        swipe_page(1); tips()
    return False


def to_visualizer():
    for _ in range(5):
        if find(*VIZ_GRID): return True
        if find("t:Clear Queue", "t:Shuffle", "t:Library"): swipe_page(1); tips()
        else: bars()
    log("!! no visualizer page"); return False


def bars():
    """Shows the visualizer's bars again if they are hidden."""
    if not find(*VIZ_GRID):
        w, h = size(); d.click(w // 2, int(h * .45)); time.sleep(1.2)


def viz_tap(sels, wait=2.5):
    bars()
    return tap(*sels, wait=wait)


def menu():
    """Opens the side menu with the button at the top left."""
    n = find("d:Navigate up", "d:Open navigation", "id:btnMenu", "id:btnVisMenu", "d:Menu")
    if n: d.click(*n.mid)
    else: d.click(int(28 * DP), int(24 * DP + 28 * DP))
    time.sleep(1.5)


def close_to_main():
    """Closes whatever is open on top of the main screen."""
    for _ in range(5):
        ns = nodes()
        if find("id:media_control_view", "id:mediaControlsHost", ns=ns) and not find("t:Sleep Timer", ns=ns) and \
           not find("id:layoutPropertyContent", "id:gridLayoutElements", "id:btnExpandAdd", ns=ns): return
        back(0.8)


def lst_texts(): return [n.text for n in nodes() if n.text]


# ------------------------------------------------------------------ the suites

def suite_library():
    launch(first_shots=True)
    shot("root")
    if tap("t:More…", "c:More"): shot("root_more")
    for radio in ("Icecast", "SHOUTcast"):
        if tap("c:" + radio, wait=3, scroll=True): shot("radio_" + slug(radio)); back()
    for sec in ("Recently Added", "Albums", "Artists", "Genres", "Playlists", "Folders"):
        scroll(-1)
        if not tap("t:" + sec, wait=2.5, scroll=True): continue
        shot(slug(sec))
        first = {"Albums": "First Album", "Artists": "Alpha Band", "Genres": "Rock", "Folders": "Music", "Playlists": "Test list"}.get(sec)
        if sec == "Albums" and tap("t:View"): shot("albums_view_popup"); back()
        if first and tap("c:" + first, wait=2.5, scroll=True):
            shot(slug(sec) + "_open")
            if sec == "Artists" and tap("c:First Album", wait=2): shot("artists_open_album"); back()
            back()
        if sec == "Playlists":
            for b in ("Create", "Create Playlist", "New", "Scan", "Scan Playlists"):
                if find("t:" + b): tap("t:" + b, wait=2); shot("playlists_" + slug(b)); back(); close_to_main()
        back()
    scroll(-1)
    tap("t:Everything", wait=2.5); shot("everything")
    drag(size()[0] // 2, size()[1] * .7, size()[0] // 2, size()[1] * .35, 0.15, 0.25); save("everything_scrolling")
    time.sleep(2); shot("everything_scrolled")
    for _ in range(6):
        if not scroll(): break
    shot("everything_end")
    for _ in range(8):
        if not scroll(-1): break
    if tap("t:Sort"):
        shot("sort_dialog"); back(); close_to_main()
    if tap("t:View"):
        shot("view_popup")
        for v in ("Large", "Medium", "Small"):
            if tap("c:" + v, wait=1.5): back(.8) if find("t:" + v) else None; shot("view_" + v.lower()); tap("t:View")
        back()
    close_to_main()
    if tap("id:btnItemMore"):
        shot("song_menu")
        for n_sel in ("d:More options", "c:More options"):
            if find(n_sel): tap(n_sel); shot("song_menu_overflow"); break
        items = [n.text for n in nodes() if n.text and n.cls == "TextView" and n.id == "title"]
        log("   song menu items:", items)
        back(); back()
    tap("t:Everything") if find("t:Recently Added") else None
    for act in ("Details", "Song Details", "Send to playlist", "Add to Playlist", "Send To"):
        if tap("id:btnItemMore", wait=1):
            if find("d:More options") and not find("c:" + act): tap("d:More options", wait=1)
            if tap("c:" + act, wait=2): shot("song_" + slug(act))
            back(.8); back(.8)
        if find("t:Recently Added"): tap("t:Everything")
    if hold("id:txtItemLine1", nth=1): shot("song_selected"); back()
    if find("t:Recently Added"): tap("t:Everything")
    if tap("id:action_bar_search", "id:btnSearch", "d:Search"):
        shot("search_open"); sh("input text Beat"); time.sleep(2); shot("search_results"); back(); back()
    if find("t:Recently Added"): tap("t:Everything")
    tap("t:0 Steady Tone", wait=3, scroll=True); shot("playing")


def suite_player():
    launch(); play()
    shot("bar_narrow")
    if tap("id:btnVolume"):
        shot("volume_popup")
        if tap("id:btnExpand"): shot("volume_popup_open")
        back()
    if tap("id:btnMediaControlsOverflow"):
        shot("overflow_popup"); back()
    close_to_main()
    if to_queue():
        shot("queue")
        for b in ("Add by URL", "Save Queue", "View"):
            if tap("t:" + b, wait=2): shot("queue_" + slug(b)); back(); close_to_main()
        to_queue()
        if tap("id:btnItemMore"): shot("queue_song_menu"); back()
        to_queue()
        if hold("id:txtItemLine1", nth=1): shot("queue_song_selected"); back()
        to_queue()
        if tap("t:Follow Current"): shot("queue_follow_current")
    menu(); shot("drawer")
    if scroll(): shot("drawer_end")
    back()
    for it, nm in (("Sleep Timer", "sleep_timer"), ("Equalizer", "equalizer")):
        menu()
        if tap("t:" + it, wait=2.5, scroll=True):
            shot(nm)
            if nm == "equalizer":
                if tap("id:switchEnable"): shot("equalizer_on")
                if tap("id:spinnerPresets"): shot("equalizer_presets"); back()
        back(); close_to_main()
    menu()
    if tap("t:Settings", wait=2.5, scroll=True):
        shot("settings")
        for i in range(1, 7):
            if not scroll(1, .8): break
            shot("settings_%d" % i)
        for _ in range(8):
            if not scroll(-1, .8): break
        for it in ("Language", "Color Theme", "Default path for playlist files", "Visualizer audio offset Ms (Exo)", "Reset to default",
                   "Third party fonts", "Third party libraries"):
            if tap("t:" + it, wait=2.5, scroll=True): shot("settings_" + slug(it)); back()
        if not find("t:Language", "t:Color Theme"): scroll_to("t:Color Theme")
        for theme in range(1, 10):       # every colour theme, on the Library and the queue
            if not tap("t:Color Theme", wait=1.5, scroll=True): break
            opts = [n for n in nodes() if n.cls == "CheckedTextView"]
            if theme >= len(opts): back(); break
            d.click(*opts[theme].mid); time.sleep(2.5); tips()
            if not find("t:Color Theme"): menu(); tap("t:Settings", wait=2, scroll=True)
            for _ in range(3):
                if find("id:media_control_view", "id:mediaControlsHost") and not find("t:Color Theme"): break
                back(1.5)
            save("theme_%d" % theme)
            menu(); tap("t:Settings", wait=2, scroll=True)


def pick_template(i):
    """Opens the template grid and taps tile i."""
    if not viz_tap(VIZ_GRID): return False
    follow_popup()
    if not tap("id:btnElement", nth=i, wait=2, scroll=True, why="template %d" % i): back(); return False
    if find("id:gridLayoutElements", "id:btnElement"): back(1)
    return True


def follow_popup():
    """Avee's "follow us" advert (left out of Vizee on purpose) sits over the grid the first time."""
    ns = nodes()
    if APP == "avee" and not find("id:btnElement", ns=ns):
        save("avee_advert")
        for s in ("d:close", "id:btnClose", "id:close", "t:x", "t:✕"):
            n = find(s, ns=ns)
            if n: d.click(*n.mid); time.sleep(1.5); return
        back(1.5)
        if not find("id:btnElement"): viz_tap(VIZ_GRID)


def suite_visualizer():
    launch(); play()
    if not to_visualizer(): return
    tips(); bars(); time.sleep(4); shot("page")
    w, h = size(); d.click(w // 2, int(h * .45)); time.sleep(1.5); shot("fullscreen")
    bars()
    if viz_tap(VIZ_GRID, wait=4):
        follow_popup(); time.sleep(6); shot("chooser")
        if scroll(): shot("chooser_end")
        back()
    if viz_tap(VIZ_EXPORT, wait=3):
        shot("export_dialog")
        if scroll(): shot("export_dialog_end")
        for _ in range(4):
            if find(*VIZ_GRID): break
            back(1)
    done = set()
    for tpl in (1, 11, 17):              # together these have every element type of 1.2.252
        if not pick_template(tpl): continue
        if not viz_tap(VIZ_EDIT, wait=4): continue
        tips()
        shot("editor_t%d" % tpl)
        if tpl == 1:
            if tap("id:btnExpandAdd"): shot("editor_add"); tap("id:btnExpandAdd")
            if tap("id:btnExpandReset"): shot("editor_reset"); tap("id:btnExpandReset")
        names = []
        for _ in range(4):
            names += [n.text for n in nodes() if n.id == "txtItemLine1" and n.text not in names]
            if not scroll(1, .6): break
        for _ in range(4):
            if not scroll(-1, .6): break
        log("   elements:", names)
        for el in names:
            key = re.sub(r" \d+$", "", el)
            if key in done: continue
            if not tap("t:" + el, wait=2, scroll=True): continue
            if not find("id:groupTitle", "id:txtElementTitle"): continue
            done.add(key); base = "el_" + slug(key)
            shot(base)
            groups = [n.text for n in nodes() if n.id == "groupTitle"]
            log("   groups:", el, groups)
            for g in groups:
                if not tap("t:" + g, scroll=True): continue
                shot(base + "_" + slug(g))
                if scroll(1, .6): shot(base + "_" + slug(g) + "_more")
                detail(base + "_" + slug(g))
                tap("t:" + g, wait=.8, scroll=True)
            if key == "Bars" and tap("id:spinnerVersion"): shot(base + "_versions"); back()
            tap("id:btnBack")
        for _ in range(5):
            if find(*VIZ_GRID) and not find("id:btnExpandAdd", "id:txtItemLine1"): break
            back(1)


details_done = set()


def detail(base):
    """Opens one property of each kind not seen yet: number, colour, text, picture, switch, drop-down."""
    for n in nodes():
        if n.id not in ("lineBarBg", "solidValue", "elemValue", "spinnerType", "txtValue"): continue
        if n.id in details_done: continue
        if n.id == "txtValue" and any(m.id == "lineBarBg" and abs(m.mid[1] - n.mid[1]) < n.h * 2 for m in nodes()): continue
        details_done.add(n.id)
        d.click(*n.mid); time.sleep(1.8)
        shot("detail_" + {"lineBarBg": "number", "solidValue": "colour", "elemValue": "picture", "spinnerType": "dropdown", "txtValue": "text"}[n.id])
        if find("id:btnClose"): tap("id:btnClose")
        elif n.id == "spinnerType": back()
        else: d.click(*n.mid); time.sleep(1)


def suite_templates(lo, hi):
    """Templates lo..hi-1, full page: three pictures each way up, a moment apart."""
    launch(); play()
    if not to_visualizer(): return
    tips()
    for i in range(lo, hi):
        if not pick_template(i): continue
        for o in ("portrait", "landscape"):
            rotate(o); bars(); time.sleep(5)
            for k in range(3):
                save("t%02d_%s_%d" % (i, o, k)); time.sleep(.4)
            log("shot template", i, o)
        rotate("portrait")


# ------------------------------------------------------------------ animations

def record(name, act, sec=2.5, slow=1, end=None):
    """Films what act() does. slow = Android's own animation speed setting (5 = five times slower)."""
    sh("settings put global window_animation_scale %s; settings put global transition_animation_scale %s; settings put global animator_duration_scale %s" % (slow, slow, slow))
    time.sleep(.6)
    w, h = size(); w, h = w // 2 - (w // 2) % 2, h // 2 - (h // 2) % 2
    sh("rm -f /sdcard/a.mp4")
    p = subprocess.Popen(["adb", "-s", SERIAL, "shell", f"screenrecord --size {w}x{h} --bit-rate 12000000 --time-limit 40 /sdcard/a.mp4"],
                         stdout=subprocess.DEVNULL, stderr=subprocess.DEVNULL)
    time.sleep(1.6)
    t = time.time(); act(); time.sleep(max(0, sec * max(1, slow * .8) - (time.time() - t)))
    sh("pkill -INT screenrecord")
    try: p.wait(15)
    except subprocess.TimeoutExpired: p.kill()
    time.sleep(.3)
    subprocess.run(["adb", "-s", SERIAL, "pull", "/sdcard/a.mp4", f"{OUT}/{name}.mp4"], capture_output=True)
    sh("settings put global window_animation_scale 1; settings put global transition_animation_scale 1; settings put global animator_duration_scale 1")
    taken["anim:" + name] = {"t": round(time.time() - T0, 1), "slow": slow, "missing": missing[:]}; missing.clear()
    time.sleep(.5)
    if end: end()
    log("filmed", name)


def click_at(n): return lambda: d.click(*n.mid)


def film_tap(name, *sels, slow=5, sec=1.0, close=None):
    """Films opening something with a tap and, if close is named, closing it with Back."""
    n = find(*sels)
    if n is None:
        taken["anim:" + name] = {"missing": [sels[0]]}; log("   nothing to film for", name); return False
    record(name, click_at(n), sec, slow)
    tips()
    if close: record(close, lambda: d.press("back"), sec, slow); time.sleep(1)
    return True


def suite_animations():
    launch(); play()
    tips()
    pause = find("id:btnPauseS", "id:btnPause")
    if pause: d.click(*pause.mid); time.sleep(1.5)            # still picture: only the animation moves
    start = lambda: sh(f"monkey -p {PKG} -c android.intent.category.LAUNCHER 1 > /dev/null 2>&1")
    sh("am force-stop " + PKG); d.press("home"); time.sleep(2)
    record("app_open", start, 9)
    time.sleep(2); tips()
    record("app_leave", lambda: d.press("home"), 1.0, 5)
    record("app_return", start, 1.2, 5)
    sh("am force-stop " + PKG); d.press("home"); time.sleep(2)
    record("app_open_slow", start, 4, 5)
    time.sleep(3); tips(); close_to_main()
    w, h = size()
    tap("t:Everything") if not find("t:Play All") else None
    while find("t:Play All"): back(1)
    film_tap("library_enter", "t:Albums", slow=5, close="library_back")
    film_tap("library_more", "c:More", slow=5)
    record("menu_open", lambda: (d.click(int(28 * DP), int(52 * DP))), 1.5)
    record("menu_close", lambda: d.press("back"), 1.5); time.sleep(.5)
    film_tap("volume_open", "id:btnVolume")
    film_tap("volume_expand", "id:btnExpand")
    record("volume_close", lambda: d.press("back"), 1.0, 5)
    film_tap("overflow_open", "id:btnMediaControlsOverflow", close="overflow_close")
    for it, nm in (("Sleep Timer", "sleep_timer"), ("Equalizer", "equalizer"), ("Settings", "settings")):
        menu(); film_tap(nm + "_open", "t:" + it, close=nm + "_close"); close_to_main()
    tap("t:Everything")
    film_tap("sort_open", "t:Sort", close="sort_close"); close_to_main()
    film_tap("list_view_open", "t:View", close="list_view_close"); close_to_main()
    film_tap("search_open", "id:action_bar_search", "id:btnSearch", "d:Search", close="search_close")
    if find("t:Play All"): back(1)
    y = int(h * .62)
    swipe = lambda a, b: (lambda: sh("input swipe %d %d %d %d 200" % (w * a, y, w * b, y)))
    record("page_to_queue", swipe(.8, .25), 1.8)
    tips()
    film_tap("add_url_open", "t:Add by URL", close="add_url_close"); close_to_main()
    record("page_to_visualizer", swipe(.8, .25), 1.8); time.sleep(1); tips()
    if to_visualizer():
        bars()
        record("bars_hide", lambda: d.click(w // 2, int(h * .45)), 1.0, 5)
        record("bars_show", lambda: d.click(w // 2, int(h * .45)), 1.0, 5)
        bars()
        viz_tap(VIZ_GRID); follow_popup()
        while not find(*VIZ_GRID) and find("id:btnElement"): back(1)
        film_tap("chooser_open", *VIZ_GRID, close="chooser_close")
        bars(); film_tap("export_open", *VIZ_EXPORT, close="export_close")
        for _ in range(3):
            if find(*VIZ_GRID): break
            back(1)
        bars(); film_tap("editor_open", *VIZ_EDIT); tips()
        film_tap("editor_add_open", "id:btnExpandAdd"); tap("id:btnExpandAdd")
        film_tap("editor_element_open", "t:AudioProvider")
        g = find("id:groupTitle")
        if g: film_tap("editor_group_open", "t:" + g.text); film_tap("editor_group_close", "t:" + g.text)
        film_tap("editor_element_close", "id:btnBack")
        record("editor_close", lambda: d.press("back"), 1.0, 5)


# ------------------------------------------------------------------

SUITES = {
    "library": suite_library, "player": suite_player, "visualizer": suite_visualizer, "animations": suite_animations,
    "templates-a": lambda: suite_templates(0, 6), "templates-b": lambda: suite_templates(6, 12), "templates-c": lambda: suite_templates(12, 18),
}


def main():
    sh("am broadcast -a com.android.systemui.demo -e command enter")
    sh("am broadcast -a com.android.systemui.demo -e command clock -e hhmm 1200")
    sh("am broadcast -a com.android.systemui.demo -e command notifications -e visible false")
    sh("am broadcast -a com.android.systemui.demo -e command battery -e level 100 -e plugged false")
    sh("am broadcast -a com.android.systemui.demo -e command network -e airplane hide -e wifi hide -e mobile hide")
    sh("logcat -c")
    rotate("landscape" if ORIENT == "landscape" else "portrait")
    err = None
    try: SUITES[SUITE]()
    except Exception:
        err = traceback.format_exc(); log("!! suite stopped early\n" + err)
        try: save("zz_stopped_here"); log("on screen:", lst_texts()[:40])
        except Exception: pass
    crash = sh("logcat -d -b crash") if not alive() else ""
    if PKG in crash: log("!! app crashed:\n" + crash[-3000:])
    json.dump({"app": APP, "suite": SUITE, "orient": ORIENT, "seconds": round(time.time() - T0), "stopped": err,
               "crash": crash[-3000:] if PKG in crash else "", "shots": taken}, open(f"{OUT}/run.json", "w"), indent=1)
    log(f"{APP} {SUITE} {ORIENT}: {len(taken)} stops in {time.time() - T0:.0f} s")
    # Avee's results are kept for later runs, so only a complete run counts as good
    sys.exit(1 if err and APP == "avee" else 0)


main()
