"""Drives one app (the real Avee Player 1.2.252, or Vizee) through one suite of screens and saves, for
every stop, a screenshot and the list of views on it. Both apps get exactly the same steps, so
report.py can lay the results side by side. A step an app has no button for is written down as missing
and the run goes on: that is a finding, not a failure.

  python3 drive.py <avee|vizee> <suite> <portrait|landscape> <output folder>
"""
import json, os, re, signal, subprocess, sys, time, traceback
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
    if re.match(r"(input|monkey|am|wm|pm|settings)\b", cmd): globals().get("touched", lambda: 0)()
    try:
        r = subprocess.run(["adb", "-s", SERIAL, "exec-out" if raw else "shell", cmd], capture_output=True, timeout=timeout)
        return r.stdout if raw else r.stdout.decode(errors="replace").replace("\r", "")
    except subprocess.TimeoutExpired:
        log("!! timeout:", cmd); return b"" if raw else ""


import uiautomator2 as u2
d = u2.connect(SERIAL)
try:      # read the screen at once: with music playing it never goes "idle" and each look would wait 10 s
    conf = d.jsonrpc.getConfigurator()
    for k in conf:
        if "imeout" in k: conf[k] = 0
    d.jsonrpc.setConfigurator(conf)
    log("screen reader:", conf)
except Exception as e: log("!! configurator:", repr(e)[:200])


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


class Hands:
    """Passes taps and keys on to the phone and remembers that the screen may have changed."""
    def __init__(s, real): s.real = real
    def __getattr__(s, k):
        f = getattr(s.real, k)
        if k not in ("click", "long_click", "press"): return f
        def act(*a, **kw): touched(); return f(*a, **kw)
        return act


d = Hands(d)
LAST_XML = ""
LAST_NODES = None


def touched():
    global LAST_NODES
    LAST_NODES = None


def nodes(fresh=False):
    """Views on screen. While music plays a look takes about 5 s (each view is asked of an app busy drawing),
    so the last one is used again until something is touched."""
    global LAST_XML, LAST_NODES
    if LAST_NODES is not None and not fresh: return LAST_NODES
    LAST_NODES = look()
    return LAST_NODES


def look():
    global LAST_XML
    for _ in range(3):
        try:
            LAST_XML = d.dump_hierarchy(compressed=False)
            ns = [Node(e) for e in ET.fromstring(LAST_XML).iter("node")]
            return [n for n in ns if n.w > 0 and n.h > 0 and n.pkg != "com.android.systemui"]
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
    sh("settings put system accelerometer_rotation 0; wm user-rotation lock %d" % (o == "landscape"))
    if o != ROT: time.sleep(3)
    ROT = o


def check_rotation():
    """The launcher only stands upright and can leave the phone that way: turn it again if so."""
    for _ in range(3):
        b = max((n.box[2] - n.box[3] for n in nodes() if n.w > 900 and n.h > 900), default=None)
        if b is None or (b > 0) == (ROT == "landscape"): return
        log("turning the phone again")
        r = int(ROT == "landscape")
        sh("wm user-rotation lock %d" % (1 - r)); time.sleep(1.5); sh("wm user-rotation lock %d" % r); time.sleep(3)


# ------------------------------------------------------------------ doing things

missing = []


def bar_top(ns=None):
    """Top edge of the player bar, which lies over the lists."""
    b = find("id:layoutMediaControlsContainer", "id:layoutMediaControlsNarrow", "id:layoutMediaControls", ns=ns)
    return b.box[1] if b else 99999


def tap(*sels, nth=0, wait=1.2, scroll=False, why=None):
    n = find(*sels, nth=nth)
    if n and scroll and n.id in ("txtItemLine1", "title", "design_menu_item_text", "") and n.mid[1] > bar_top() and not find("t:Sleep Timer"): n = None
    if n is None and scroll:
        n = scroll_to(*sels, nth=nth)
    if n is None:
        missing.append(why or sels[0]); log("   not here:", sels); return False
    d.click(*n.mid); time.sleep(wait); return True


def hold(*sels, nth=0, wait=1.2):
    n = find(*sels, nth=nth)
    if n is None: missing.append("hold " + sels[0]); return False
    d.long_click(*n.mid, 0.9); time.sleep(wait); return True


POPUP_PARTS = ("id:seekBarVolume", "id:btnRepeatAll", "id:layoutCheckOptions", "t:Sleep Timer", "id:gridLayoutElements")


def page(ns=None):
    """Which of the three main pages is in front: lib, queue, vis; None if something else is."""
    ns = nodes() if ns is None else ns
    ids = {n.id for n in ns}
    if ids & {"surfaceViewVisualizer", "visRoot", "visHost"}: return "vis"
    if ids & {"tabStripPath", "tabStrip"}: return "lib"
    if ids & {"queueList", "recyclerViewItems"}: return "queue"
    return None


def back(wait=1.2):
    """Back, except on the first Library screen, where it would leave the app."""
    ns = nodes()
    if page(ns) == "lib" and find("t:Everything", ns=ns) and find("t:Recently Added", ns=ns) and not find(*POPUP_PARTS, ns=ns): return
    d.press("back"); time.sleep(wait)


def close_dialog():
    """Closes a dialog with its own button if it has one, else with Back."""
    n = find("t:Cancel", "t:Close")
    if n: d.click(*n.mid); time.sleep(1.2)
    else: back()


def library_root():
    for _ in range(6):
        ns = nodes()
        if page(ns) == "lib" and find("t:Everything", ns=ns) and find("t:Recently Added", "t:Albums", "t:Artists", ns=ns): return
        if page(ns) == "lib" and (n := find("t:Library", ns=ns)) and not find("t:Sleep Timer", ns=ns): d.click(*n.mid); time.sleep(1.5); continue
        back()


def everything():
    """The Everything list, from its top."""
    library_root(); tap("t:Everything", wait=2, scroll=True)
    for _ in range(8):
        if find("t:Play All"): break
        if not scroll(-1, .8): break


def drag(x1, y1, x2, y2, sec=0.35, wait=1.5):
    sh("input swipe %d %d %d %d %d" % (x1, y1, x2, y2, sec * 1000)); time.sleep(wait)


def scroll_area():
    """The list to scroll: the side menu if it is open, else the biggest, without the part under the player bar."""
    side = find("id:design_navigation_view")
    if side: return side.box
    ns = [n for n in nodes() if n.scrollable and n.h > 200 and "Pager" not in n.cls and "Horizontal" not in n.cls]
    if not ns: return None
    b = list(max(ns, key=lambda n: n.w * n.h).box)
    if page():
        b[3] = min(b[3], bar_top())
        b[1] = max([b[1]] + [n.box[3] for n in nodes() if n.id in ("tabStripPathGroup", "tabStrip", "toolbar", "appBar") and n.h < 900])
    return b if b[3] - b[1] > 120 else None


def scroll(dirn=1, part=0.7):
    """Scrolls the list; returns True if its contents moved."""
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
        ns = nodes(fresh=True)                 # bubbles come up by themselves a moment later
        x = find("id:imageViewShowCaseClose", ns=ns)
        if x is None: return
        t = find("id:textViewShowCaseTitle", "id:textViewShowCaseText", ns=ns)
        save("tip_" + slug(t.text if t else "bubble"))
        d.click(*x.mid); time.sleep(1)


def shot(name):
    tips()
    ns = nodes()
    if ns and all("launcher" in n.pkg for n in ns):
        log("!! the app was left; opening it again"); missing.append("left the app")
        sh(f"monkey -p {PKG} -c android.intent.category.LAUNCHER 1 > /dev/null 2>&1"); time.sleep(6); tips()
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
        ns = nodes(fresh=True)
        agree = find("t:I AGREE", "t:AGREE", ns=ns)
        if agree:
            if first_shots and not seen_agree: save("first_licence")
            seen_agree = True
            d.click(*agree.mid); time.sleep(2); continue
        if find("t:Everything", ns=ns) and (seen_agree or i > 5 or not fresh): break
    time.sleep(1); check_rotation()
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
    for k in range(7):
        p = page()
        if p == "queue": return True
        if p and k > 2: menu_pick("Queue"); continue
        if p == "vis": swipe_page(-1)
        elif p == "lib": swipe_page(1)
        else: back()
        tips()
    log("!! no queue page"); return False


def queue_top():
    for _ in range(8):
        if find("t:Clear Queue") or not scroll(-1, .8): break


def to_visualizer(again=False):
    for k in range(7):
        p = page(nodes(fresh=True))
        if p == "vis": return True
        if p is None: log("   on screen:", [n.text or n.id for n in nodes() if n.text or n.id][:12])
        if p and k > 3: menu_pick("Visualizer"); continue
        if p: swipe_page(1)
        else: back()
        tips()
    if again: return False
    log("!! no visualizer page; starting the app again")
    launch(fresh=False); play()
    return to_visualizer(True)


def bars():
    """Shows the visualizer's bars again if they are hidden."""
    for _ in range(3):
        if find(*VIZ_GRID, ns=nodes(fresh=True)): return True
        tips()
        if find(*VIZ_GRID): return True
        w, h = size(); d.click(w // 2, int(h * .45)); time.sleep(1.8)
    return bool(find(*VIZ_GRID))


def viz_tap(sels, wait=2.5):
    bars()
    return tap(*sels, wait=wait)


def menu():
    """Opens the side menu with the button at the top left."""
    n = find("d:Navigate up", "d:Open navigation", "id:btnMenu", "id:btnVisMenu", "d:Menu")
    if n: d.click(*n.mid)
    else: d.click(int(28 * DP), int(24 * DP + 28 * DP))
    time.sleep(1.5)


def menu_pick(item, wait=2):
    """Opens the side menu, taps item and waits for the menu to be gone (slow while a visualizer is drawing)."""
    for _ in range(2):
        menu()
        if not tap("t:" + item, wait=1, scroll=True): back(); continue
        for _ in range(8):
            if not find("id:design_navigation_view", ns=nodes(fresh=True)): time.sleep(wait); touched(); return True
            time.sleep(1)
    return False


def close_to_main():
    """Closes whatever is open on top of the main screen."""
    for _ in range(5):
        ns = nodes()
        if page(ns) and not find("id:layoutPropertyContent", "id:btnExpandAdd", *POPUP_PARTS, ns=ns): return
        back(0.8)


def lst_texts(): return [n.text for n in nodes() if n.text]


# ------------------------------------------------------------------ the suites

def suite_library():
    launch(first_shots=True)
    shot("root")
    for sec, first in (("Recently Added", None), ("Albums", "Second Album"), ("Artists", "Bravo"), ("Genres", "Rock"), ("Playlists", "Test list"), ("Folders", None)):
        library_root()
        if not tap("t:" + sec, wait=2.5, scroll=True): continue
        shot(slug(sec))
        if sec == "Playlists":
            for n in [m for m in nodes() if re.fullmatch(r"txt[1-7]", m.id)]:
                d.click(*n.mid); time.sleep(2); shot("playlists_" + slug(n.text)); close_dialog()
                if not find("t:" + n.text): library_root(); tap("t:Playlists", wait=2, scroll=True)
        if sec == "Folders":                       # two levels down, whatever the first rows are called
            for k in (1, 2):
                n = find("id:txtItemLine1")
                if n: d.click(*n.mid); time.sleep(2); shot("folders_open_%d" % k)
        if first and tap("t:" + first, wait=2.5, scroll=True): shot(slug(sec) + "_open")
    library_root()
    tap("t:Everything", wait=2.5, scroll=True); shot("everything")
    w, h = size()
    drag(w // 2, h * .7, w // 2, h * .35, 0.15, 0.25); save("everything_scrolling")
    time.sleep(2); shot("everything_scrolled")
    for _ in range(8):
        if not scroll(1, .8): break
    shot("everything_end")
    everything()
    if tap("t:Sort"): shot("sort_dialog"); close_dialog()
    everything()
    for v in ("", "Large", "Medium", "Small"):
        if not tap("t:View"): break
        if not v: shot("view_popup"); back(.8)
        elif tap("c:" + v, wait=1.5):
            if find("id:layoutCheckOptions"): back(.8)
            shot("view_" + v.lower())
        everything()
    everything()
    if hold("id:txtItemLine1", nth=1):
        shot("song_selected")
        n = find("id:txtItemLine1", nth=3)
        if n: d.click(*n.mid); time.sleep(1); shot("songs_selected")
        d.press("back"); time.sleep(1)
    everything()
    if tap("d:Search", "id:action_bar_search", "id:btnSearch"):
        shot("search_open"); sh("input text Beat"); time.sleep(2); shot("search_results"); back(); back()
    everything()
    if tap("id:btnItemMore", nth=1):
        shot("song_menu")
        if tap("d:More options"): shot("song_menu_overflow")
        items = [n.text for n in nodes() if n.text and n.id in ("title", "text1")]
        log("   song menu items:", items)
        for it in sorted(items, key=lambda x: x.startswith(("Play", "Enqueue"))):
            if it in ("Share", "Delete", "Set as Ringtone"): continue
            everything()
            if tap("id:btnItemMore", nth=1) and (find("t:" + it) or tap("d:More options")) and tap("t:" + it, wait=2):
                shot("song_" + slug(it)); close_dialog()
    everything()
    tap("t:0 Steady Tone", wait=3); shot("playing")


def suite_player():
    launch(); play()
    shot("bar_narrow")
    if tap("id:btnVolume"):
        shot("volume_popup")
        if tap("id:btnExpand"): shot("volume_popup_open")
        back()
    if tap("id:btnMediaControlsOverflow"): shot("overflow_popup"); back()
    close_to_main()
    if to_queue():
        shot("queue"); queue_top(); shot("queue_top")
        for b in ("Add by URL", "Save Queue", "View"):
            queue_top()
            if tap("t:" + b, wait=2): shot("queue_" + slug(b)); close_dialog(); close_to_main()
            to_queue()
        if tap("id:btnItemMore", nth=1):
            shot("queue_song_menu")
            if tap("d:More options"): shot("queue_song_menu_overflow"); back()
            back()
        to_queue()
        if hold("id:txtItemLine1", nth=1): shot("queue_song_selected"); back()
        to_queue(); queue_top()
        if tap("t:Follow Current"): shot("queue_follow_current")
        queue_top()
        if tap("t:Shuffle"): shot("queue_shuffled")
    menu(); shot("drawer")
    if scroll(): shot("drawer_end")
    back(); close_to_main()
    for it, nm in (("Sleep Timer", "sleep_timer"), ("Equalizer", "equalizer")):
        if menu_pick(it):
            shot(nm)
            if nm == "equalizer":
                if tap("id:switchEnable"): shot("equalizer_on")
                if tap("id:spinnerPresets"):
                    shot("equalizer_presets")
                    if tap("t:Rock"): shot("equalizer_rock")
                    else: back()
        back(); close_to_main()
    if to_queue():
        queue_top()
        if tap("t:Clear Queue", wait=2): shot("queue_clear"); close_dialog(); to_queue(); shot("queue_empty")


SETTING_ROWS = ("t:Tool button texts", "t:Headset resume playing", "t:Fade audio", "t:Back button closes app", "t:High quality blur",
                "t:Reset Tips", "t:Third party fonts", "t:Color Theme", "t:Always hide App Logo", "t:Language")


def in_settings():
    for _ in range(5):
        if find(*SETTING_ROWS): return True
        ns = nodes()
        if page(ns) or find("id:design_navigation_view", ns=ns): menu_pick("Settings") if page(ns) else back()
        else: close_dialog()
    return False


def suite_settings():
    launch()
    if not in_settings(): return
    shot("settings")
    for i in range(1, 8):
        if not scroll(1, .8): break
        shot("settings_%d" % i)
    for it in ("Language", "Color Theme", "Default path for playlist files", "Visualizer audio offset Ms (Exo)", "Clear Cache", "Reset to default",
               "Third party fonts", "Third party libraries", "Privacy Policy", "End-User License Agreement"):
        in_settings()
        if tap("t:" + it, wait=3, scroll=True): shot("settings_" + slug(it)); close_dialog()
    close_to_main(); launch(fresh=False); play()
    for theme in range(1, 12):       # every colour theme, on the Library with a song playing
        if not in_settings() or not tap("t:Color Theme", wait=1.5, scroll=True): break
        opts = [n for n in nodes() if n.cls == "CheckedTextView"]
        if theme >= len(opts): break
        d.click(*opts[theme].mid); time.sleep(2.5); tips()
        for _ in range(4):
            if page() and not find(*SETTING_ROWS): break
            back(1.5)
        if not find("t:0 Steady Tone"): everything()     # Vizee starts its Library over after a theme change
        save("theme_%02d" % theme); log("shot theme", theme)


def open_chooser():
    """Opens the template grid. The first time, Avee's "follow us" advert (left out of Vizee on purpose) covers it."""
    for _ in range(3):
        if find("id:btnElement"): return True
        if not to_visualizer() or not viz_tap(VIZ_GRID): continue
        for _ in range(8):
            ns = nodes(fresh=True)
            if find("id:btnElement", ns=ns): return True
            x = find("d:Close", ns=ns)
            if x and APP == "avee":
                if "avee_advert" not in taken: save("avee_advert")
                d.click(*x.mid)
            time.sleep(1)
    return False


GRID_AT, TILES_AT = {}, {}          # per way up: the chooser button and its tiles, once seen


def pick_template(i):
    """Opens the template grid and taps tile i."""
    if ROT in GRID_AT and len(TILES_AT.get(ROT, ())) > i:
        d.click(*GRID_AT[ROT])
        for _ in range(10):                      # Avee can take a while to open it
            time.sleep(1)
            if find("id:btnElement", ns=nodes(fresh=True)): break
        else: log("   grid slow to open")
        if find("id:btnElement"):
            d.click(*TILES_AT[ROT][i]); time.sleep(2)
            if find("id:btnElement", ns=nodes(fresh=True)): d.press("back"); time.sleep(1.5)
            if page(nodes(fresh=True)) == "vis": return True
        log("   quick pick failed for template", i)
    bars(); g = find(*VIZ_GRID)
    if not open_chooser(): log("!! chooser did not open for template", i); return False
    tiles = [n.mid for n in nodes() if n.id == "btnElement"]
    if g and len(tiles) >= 18: GRID_AT[ROT], TILES_AT[ROT] = g.mid, tiles
    ok = tap("id:btnElement", nth=i, wait=2, scroll=True, why="template %d" % i)
    for _ in range(3):
        if not find("id:btnElement", ns=nodes(fresh=True)): break
        d.press("back"); time.sleep(1)
    return ok


def suite_visualizer():
    launch(); play()
    if not to_visualizer(): return
    tips(); bars(); time.sleep(4); shot("page")
    w, h = size(); d.click(w // 2, int(h * .45)); time.sleep(1.5); shot("fullscreen")
    bars()
    if open_chooser():
        time.sleep(6); shot("chooser")
        if scroll(): shot("chooser_end")
        d.press("back"); time.sleep(1.2)
    if viz_tap(VIZ_EXPORT, wait=3):
        shot("export_dialog")
        if scroll(): shot("export_dialog_end")
        for _ in range(4):
            if find(*VIZ_GRID): break
            back(1)


def suite_notch():
    """The main screens on a phone with a camera notch and the three navigation buttons (they sit at the sides when it is turned)."""
    sh("cmd overlay enable-exclusive --category com.android.internal.systemui.navbar.threebutton")
    sh("cmd overlay enable-exclusive --category com.android.internal.display.cutout.emulation.tall")
    time.sleep(6); d.press("home"); time.sleep(2)
    log("overlays on:", [l.strip() for l in sh("cmd overlay list").splitlines() if "[x]" in l and ("cutout" in l or "navbar" in l)])
    launch(); shot("library")
    everything(); shot("everything")
    menu(); shot("drawer"); close_to_main()
    play(); shot("playing")
    if to_queue(): shot("queue")
    if not to_visualizer(): return
    tips(); bars(); time.sleep(4); shot("vis_bars")
    w, h = size(); d.click(w // 2, int(h * .45)); time.sleep(2); shot("vis_fullscreen")
    bars(); time.sleep(1); shot("vis_bars_again")
    if open_chooser():
        time.sleep(5); shot("chooser"); d.press("back"); time.sleep(1.2)
    bars()
    if viz_tap(VIZ_EDIT, wait=3):
        tips(); shot("editor")
        if tap("t:AudioProvider", wait=2): shot("editor_element")
    close_to_main()
    if in_settings(): shot("settings"); scroll(1, .8); shot("settings_1")


def dial_values():
    """The big number dial: what it shows while it is turned a little at a time."""
    n = find("id:iSeekBar", ns=nodes(fresh=True))
    if not n: log("!! no dial"); return
    out = []; x, y = n.mid
    for _ in range(8):
        drag(x - 100, y, x + 12 - 100 + 24, y, .6, 1); e = find("id:iEditTxt", ns=nodes(fresh=True)); out.append(e.text if e else None)
    log("dial after small turns:", out)


def jank(name, act):
    """Runs act and writes down how smooth the app was: slow frames, and freezes from the log."""
    sh(f"dumpsys gfxinfo {PKG} reset > /dev/null"); sh("logcat -c")
    t = time.time(); act(); took = time.time() - t
    g = sh(f"dumpsys gfxinfo {PKG}")
    pick = lambda k: (re.search(k + r": *([0-9.]+)", g) or [0, "?"])[1]
    skipped = [int(x) for x in re.findall(r"Skipped (\d+) frames", sh("logcat -d -s Choreographer:I"))]
    anr = "ANR in " + PKG in sh("logcat -d -b system,main | grep -i 'ANR in'")
    log("JANK %-14s frames %s, janky %s, 90th %s ms, 99th %s ms, biggest freeze %d frames, ANR %s, %.1f s" % (
        name, pick("Total frames rendered"), pick("Janky frames"), pick("90th percentile"), pick("99th percentile"), max(skipped, default=0), anr, took))


def record_freezes(name, act, secs=24):
    """Films the screen while act runs and logs where the picture stood still (per band of the screen)."""
    import cv2, numpy as np
    sh("rm -f /sdcard/r.mp4")
    rec = subprocess.Popen(["adb", "-s", SERIAL, "shell", f"screenrecord --time-limit {secs} --bit-rate 8000000 /sdcard/r.mp4"])
    time.sleep(1); t = time.time(); act(); log("REC %s act took %.1f s" % (name, time.time() - t))
    rec.wait(timeout=secs + 15); time.sleep(2)
    subprocess.run(["adb", "-s", SERIAL, "pull", "/sdcard/r.mp4", f"{OUT}/{name}.mp4"], capture_output=True)
    c = cv2.VideoCapture(f"{OUT}/{name}.mp4"); prev = None; ts = []; diffs = []
    while True:
        ok, f = c.read()
        if not ok: break
        g = cv2.cvtColor(cv2.resize(f, (f.shape[1] // 4, f.shape[0] // 4)), cv2.COLOR_BGR2GRAY).astype(np.int16)
        if prev is not None:
            ts.append(c.get(cv2.CAP_PROP_POS_MSEC) / 1000); h = g.shape[0]
            diffs.append([float(np.abs(g[h * k // 10:h * (k + 1) // 10] - prev[h * k // 10:h * (k + 1) // 10]).mean()) for k in range(10)])
        prev = g
    diffs = np.array(diffs); log("REC %s %d frames over %.1f s" % (name, len(ts), ts[-1] if ts else 0))
    for k in range(10):
        moving = diffs[:, k] > 0.15 if len(diffs) else []
        gaps = []; last = None
        for i, m in enumerate(moving):
            if m:
                if last is not None and ts[i] - last > 0.15: gaps.append((round(last, 2), round(ts[i] - last, 2)))
                last = ts[i]
        log("REC %s band %d moving %.0f%%, still gaps over 0.15 s: %s" % (name, k, 100 * moving.mean() if len(diffs) else 0, gaps[:25]))


def suite_valuelag():
    """Changes Audio Provider values the way people do and films whether the visualizer keeps going."""
    launch(); play()
    if not to_visualizer(): return
    tips()
    if not pick_template(1): return
    time.sleep(3)
    record_freezes("idle", lambda: time.sleep(6), 8)
    if not viz_tap(VIZ_EDIT, wait=4): return
    tips()
    if not tap("t:AudioProvider", wait=2) or not tap("t:Audio Capture", wait=2): save("no_capture"); return
    shot("capture")
    def toggles():
        for _ in range(8):
            tap("t:High Quality Audio Capture", wait=1.2)
    record_freezes("checkbox", toggles, 16)
    def dial():
        if not tap("t:Audio Duration Ms", wait=2): return
        n = find("id:iSeekBar", ns=nodes(fresh=True))
        if not n: return
        x, y = n.mid
        for k in range(5): drag(x - 200, y, x + 200, y, 1.5, .2); drag(x + 200, y, x - 200, y, 1.5, .2)
    record_freezes("dial", dial, 22)
    save("end")
    if APP == "vizee":
        for l in sh("logcat -d -s VizeeLag:I", timeout=60).splitlines()[-400:]: log("LAG", l)


def load_viz(name):
    """Template chooser > Load > name, then picks the new (last) tile."""
    if not open_chooser(): return False
    n = find("id:txt2")
    for _ in range(3):
        if n: break
        scroll(1, .8); n = find("id:txt2", ns=nodes(fresh=True))
    if not n: log("!! no Load button"); save("no_load_" + slug(name)); return False
    d.click(*n.mid); time.sleep(4)
    f = find("t:" + name)
    if not f:
        save("picker_" + slug(name)); log("!! %s not in the picker:" % name, lst_texts()[:30]); d.press("back"); return False
    d.click(*f.mid); time.sleep(8)
    for _ in range(5):
        if not scroll(1, .8): break
    t = [x for x in nodes(fresh=True) if x.id == "btnElement"]
    if not t: log("!! no tiles after load"); save("after_load_" + slug(name)); return False
    d.click(*t[-1].mid); time.sleep(5)
    for _ in range(3):
        if not find("id:btnElement", ns=nodes(fresh=True)): break
        d.press("back"); time.sleep(1.5)
    return True


def hide_bars():
    w, h = size()
    for _ in range(3):
        if not find(*VIZ_GRID, ns=nodes(fresh=True)): return
        d.click(w // 2, int(h * 0.85)); time.sleep(1.5)


def suite_wing():
    """The pr1svx-style wing template: loads the .viz files like a user would, plays the beat track and films it."""
    sh("rm -f /sdcard/Download/*.viz")
    for f in ("redwing.viz",):
        subprocess.run(["adb", "-s", SERIAL, "push", ".github/wing/" + f, "/sdcard/Download/" + f], capture_output=True)
    subprocess.run(["adb", "-s", SERIAL, "push", ".github/wing/beat.mp3", "/sdcard/Music/wing_beat.mp3"], capture_output=True)
    sh("am broadcast -a android.intent.action.MEDIA_SCANNER_SCAN_FILE -d file:///sdcard/Music/wing_beat.mp3 > /dev/null")
    sh("content call --method scan_volume --uri content://media --arg external_primary > /dev/null 2>&1")
    for _ in range(15):
        q = sh("content query --uri content://media/external/audio/media --projection title --where \"title='Wing Beat'\"")
        if "Wing Beat" in q: break
        time.sleep(2)
    log("WING in media library:", "Wing Beat" in q)
    launch(); play("1 Beat")
    sid = None and re.search(r"_id=(\d+)", sh("content query --uri content://media/external/audio/media --projection _id --where \"title='Wing Beat'\""))
    if sid:
        sh(f"am start -a android.intent.action.VIEW -d content://media/external/audio/media/{sid.group(1)} -t audio/mpeg -p {PKG}"); time.sleep(4); tips()
        for p in POPUPS + ("t:Just once", "t:JUST ONCE", "t:Always", "t:ALWAYS"):
            n = find(p, ns=nodes(fresh=True))
            if n: d.click(*n.mid); time.sleep(1.5)
    if not to_visualizer(): return
    for _ in range(4): tips(); time.sleep(1)
    log("WING position now:", sh("dumpsys media_session | grep -m2 -o 'position=[0-9]*'").replace("\\n", " "))
    for f in ("redwing.viz",):
        if load_viz(f):
            hide_bars(); time.sleep(3); save("look_" + slug(f))
    hide_bars()
    log("WING position at film start:", sh("dumpsys media_session | grep -m2 -o 'position=[0-9]*'").replace("\n", " "), "at", round(time.time() - T0, 1))
    rec = subprocess.Popen(["adb", "-s", SERIAL, "shell", "screenrecord --time-limit 50 --bit-rate 6000000 /sdcard/wing.mp4"])
    t0 = time.time()
    while time.time() - t0 < 48:
        time.sleep(6); save("wing_%02d" % int(time.time() - t0))
    rec.wait(timeout=30); time.sleep(2)
    subprocess.run(["adb", "-s", SERIAL, "pull", "/sdcard/wing.mp4", f"{OUT}/wing.mp4"], capture_output=True)
    log("WING position after:", sh("dumpsys media_session | grep -m2 -o 'position=[0-9]*'").replace("\n", " "))


def suite_switching():
    """Leaves the visualizer and comes back in every way there is, and changes visualizers in between: the picture must stay right."""
    launch(); play()
    if not to_visualizer(): return
    tips()
    def look_at(name):
        tips(); hide_bars(); time.sleep(4)
        for k in range(2): save("%s_%d" % (name, k)); time.sleep(.5)
        log("looked at", name)
    def pages():
        bars(); swipe_page(-1); time.sleep(1.5); swipe_page(-1); time.sleep(1.5)
        if not to_visualizer(): raise RuntimeError("could not get back to the visualizer")
    def apps():
        d.press("home"); time.sleep(4)
        sh(f"monkey -p {PKG} -c android.intent.category.LAUNCHER 1 > /dev/null 2>&1"); time.sleep(5)
        to_visualizer()
    for i in (1, 11):
        if not pick_template(i): continue
        look_at("t%02d_a_first" % i)
        pages(); look_at("t%02d_b_after_pages" % i)
        apps(); look_at("t%02d_c_after_other_app" % i)
        pages(); apps(); look_at("t%02d_d_after_both" % i)
    for i in (17, 5, 1):
        if pick_template(i): look_at("z%02d_after_switching" % i)
    log("PID", sh("pidof " + PKG).strip())


def suite_skip():
    """Next and previous, playing and paused, and past the last song: which song is on, and does it play?"""
    launch(); play()
    if not to_queue(): return              # the full player bar, with the buttons
    tips()
    def now(what):
        time.sleep(3); touched()
        t = find("id:txtSongTitle", ns=nodes(fresh=True))
        s = sh("dumpsys media_session | grep -A40 '%s' | grep -m1 -oE 'state=(PlaybackState \\{state=)?[A-Z]*\\(?[0-9]'" % PKG).strip()
        log("SKIP %-28s %-24s %s" % (what, t.text if t else "?", s))
    now("start")
    for what, sels in (("next, playing", ["id:btnNext"]), ("next, paused", ["id:btnPause", "id:btnNext"]),
                       ("previous, paused", ["id:btnPause", "id:btnPrev"]), ("previous, playing", ["id:btnPrev"]),
                       ("previous again", ["id:btnPrev"]), ("previous again", ["id:btnPrev"]), ("next, right after pause", ["id:btnPause", "id:btnNext"])):
        for k in sels:
            n = find(k)
            if not n: log("!! no", k); continue
            d.click(*n.mid)
            if "right" not in what: time.sleep(1.5)
        now(what)
    sh("input keyevent 127"); time.sleep(1.5); sh("input keyevent 87"); now("headset next, paused")
    shot("end")


def suite_lag():
    """How smooth each app is doing everyday things."""
    launch(); play()
    w, h = size()
    def fling(n, up=False):
        for _ in range(n): drag(w // 2, int(h * (.3 if up else .7)), w // 2, int(h * (.7 if up else .3)), .12, .6)
    jank("library_fling", lambda: (tap("t:Everything", wait=2), fling(6), fling(6, True)))
    jank("to_queue", lambda: to_queue())
    jank("queue_fling", lambda: (fling(5), fling(5, True)))
    jank("to_visualizer", lambda: to_visualizer())
    tips()
    jank("vis_taps", lambda: [(d.click(w // 2, int(h * .45)), time.sleep(1.2)) for _ in range(4)])
    jank("chooser", lambda: (open_chooser(), time.sleep(3), back()))
    jank("open_editor", lambda: (viz_tap(VIZ_EDIT, wait=4)))
    tips()
    jank("editor_scroll", lambda: (scroll(1, .8), scroll(1, .8), scroll(-1, .8), scroll(-1, .8)))
    jank("open_element", lambda: (tap("t:AudioProvider", wait=2), tap("t:Spectrum", wait=1.5)))
    def turn():
        if not tap("t:Smooth", wait=2): return
        n = find("id:iSeekBar", ns=nodes(fresh=True))
        if n:
            x, y = n.mid
            for k in range(6): drag(x - 250, y, x + 250, y, .8, .4); drag(x + 250, y, x - 250, y, .8, .4)
    jank("dial", turn)
    jank("close_editor", lambda: close_to_main())
    jank("drawer", lambda: (menu(), back()))
    jank("settings", lambda: (in_settings(), scroll(1, .8), scroll(1, .8), close_to_main()))
    save("end")


def suite_extras():
    """The number dial in both apps; in Vizee then AveeCraft's parts with "Extra features" on."""
    launch(); play()
    if not to_visualizer(): return
    tips()
    if not pick_template(1) or not viz_tap(VIZ_EDIT, wait=4): return
    tips()
    if tap("t:AudioProvider", wait=2):
        tap("t:Spectrum", wait=1.5); shot("spectrum")
        if tap("t:Smooth", wait=2): shot("dial"); dial_values(); shot("dial_turned")
    if APP == "avee": return
    launch(fresh=False)
    if not in_settings() or not tap("t:Extra features", wait=1, scroll=True): log("!! no extras setting"); return
    save("switched_on"); close_to_main()
    play()
    if not to_visualizer(): return
    tips()
    if not viz_tap(VIZ_EDIT, wait=4): return
    if tap("t:AudioProvider", wait=2) and tap("t:General", wait=1.5):
        for now, new in (("Spectrum", "AESpectrum"), ("AESpectrum", "AEWaveform")):
            if not tap("id:spinnerType", wait=1.5): break
            save("drop_down_" + slug(new))
            if not tap("t:" + new, wait=3): break
            for k in range(2): save("%s_%d" % (slug(new), k)); time.sleep(1)
        tap("id:btnBack", wait=1.5)
    close_to_main(); time.sleep(2); save("drawn_aewaveform")
    if not viz_tap(VIZ_EDIT, wait=4): return
    if not find("t:AppLogo", ns=nodes(fresh=True)): tap("id:btnBack", wait=1.5)
    if not tap("t:AppLogo", wait=2): save("no_applogo"); return           # new parts go after the chosen one
    tap("id:btnBack", wait=1.5)
    for name in ("Audio Provider (AE)", "Color Correction"):
        if not find("t:" + name, ns=nodes(fresh=True)): tap("id:btnExpandAdd", wait=1.5, scroll=True)
        if tap("t:" + name, wait=3, scroll=True): shot("added_" + slug(name))
    log("parts now:", [n.text for n in nodes(fresh=True) if n.id == "txtItemLine1"])
    tap("id:btnExpandAdd", wait=1.5)
    if tap("t:Color Correction", wait=2, scroll=True):
        tap("c:ariables", wait=1.5); shot("color_values")
        for val, num in (("Brightness", "1.5"), ("Invert", "1.0")):
            if not tap("t:" + val, wait=2): continue
            e = next((n for n in reversed(nodes(fresh=True)) if n.cls == "EditText"), None)
            if e:      # a steady value
                d.click(*e.mid); time.sleep(1); sh("input keyevent KEYCODE_MOVE_END"); sh("input keyevent " + "67 " * 24); sh("input text " + num); time.sleep(1); back(); time.sleep(1)
                save("color_" + slug(val)); back()
        for _ in range(4): back()
    close_to_main(); time.sleep(3); save("drawn")


def suite_language():
    """The app in another language, and holding Back to close it. Texts can't be looked up by their English names here."""
    launch(); play()
    for lang, code in (("Русский", "ru"), ("Deutsch", "de")):
        for _ in range(4):                       # Settings is the row under the equalizer in the side menu
            if find("id:design_navigation_view"): break
            menu()
        shot(code + "_before_drawer")
        n = find("id:menu_settings")
        if not n: scroll(); n = find("id:menu_settings")
        if not n: log("!! no settings row"); return
        d.click(*n.mid); time.sleep(3)
        for k in range(6):                       # the language row is the one with the globe
            rows = [x for x in nodes() if x.id == "summary" and x.text in ("English", "Русский", "Deutsch")]
            if rows or not scroll(-1, .8): break
        if not rows: log("!! no language row"); return
        d.click(*rows[0].mid); time.sleep(2); shot(code + "_choice")
        if not tap("t:" + lang, wait=5): return
        shot(code + "_settings")
        if scroll(1, .8): shot(code + "_settings_1")
        d.press("back"); time.sleep(3); tips(); shot(code + "_library")
        menu(); shot(code + "_drawer"); d.press("back"); time.sleep(1.5)
        swipe_page(1); tips(); shot(code + "_queue")
        if tap("id:btnItemMore", nth=1): shot(code + "_queue_song_menu"); d.press("back"); time.sleep(1)
        swipe_page(1); time.sleep(3); tips(); shot(code + "_visualizer")
        swipe_page(-1); swipe_page(-1)
    sh("input keyevent --longpress 4"); time.sleep(.8); save("hold_back_let_go")
    time.sleep(4)
    # a key of the phone itself, really held down
    os.system("adb root > /dev/null 2>&1; adb wait-for-device"); time.sleep(3)
    dev = sh("getevent -pl 2>/dev/null | awk '/^add device/{d=$NF} /KEY_BACK/{print d}' | head -1").strip()
    sh(f"sendevent {dev} 1 158 1; sendevent {dev} 0 0 0; sleep 0.75; screencap -p /sdcard/hold.png; sleep 1; sendevent {dev} 1 158 0; sendevent {dev} 0 0 0")
    time.sleep(2)
    log("held Back on", dev, "; task:", "still there" if PKG in sh("dumpsys activity recents | grep -i 'Recent #'") else "gone",
        "; media:", "playing" if "state=PLAYING" in sh(f"dumpsys media_session | grep -A25 {PKG}") else "stopped")


def suite_files():
    """Template chooser: save, duplicate, remove, load; then an edit of a built-in, and what is left of it later."""
    def count():
        last = None
        for _ in range(4):
            ns = nodes(fresh=True); t = [n for n in ns if n.id == "btnElement"]
            if not scroll(1, .8): break
        return len(t)
    def downloads(): return sh("ls -l /sdcard/Download").split("\n")
    def button(i, held=False):
        for _ in range(3):
            n = find("id:" + i)
            if n: break
            scroll(1, .8)
        if not n: log("!! no button", i); return False
        d.long_click(*n.mid, 0.9) if held else d.click(*n.mid)
        time.sleep(1.0); return True
    sh("rm -f /sdcard/Download/*.viz")
    launch(); play()
    if not to_visualizer(): return
    for _ in range(6): tips(); time.sleep(1)
    if not open_chooser(): return
    time.sleep(6); shot("chooser")
    log("tiles:", count())
    if button("txt1"): save("saved"); time.sleep(.6); save("saved_later"); log("downloads:", downloads(), sh("logcat -d -v time -s VisualizerPage:I ToastPresenter:* NotificationService:* | tail -5"))
    time.sleep(3)
    if button("txt1"): log("downloads:", downloads())
    time.sleep(4)
    if button("txt3"): time.sleep(5); log("tiles after duplicate:", count()); save("duplicated")
    t = [n for n in nodes() if n.id == "btnElement"]
    if t:
        d.click(*t[-1].mid); time.sleep(3); save("copy_selected")
        if button("btnRemoveTxt"): save("remove_tapped")
        time.sleep(4)
        if button("btnRemoveTxt", held=True): time.sleep(4); log("tiles after remove:", count()); save("removed")
    if button("txt2"):
        time.sleep(4); save("picker")
        f = find("t:visualizer_14.viz") or next((n for n in nodes(fresh=True) if n.text.endswith(".viz")), None)
        if not f:
            log("   picker shows:", lst_texts()[:30])
        else:
            d.click(*f.mid); time.sleep(6); log("tiles after load:", count()); save("loaded")
            t = [n for n in nodes() if n.id == "btnElement"]
            if t: d.click(*t[-1].mid); time.sleep(3); save("loaded_selected")
    for _ in range(3):
        if not find("id:btnElement", ns=nodes(fresh=True)): break
        d.press("back"); time.sleep(1.5)
    if pick_template(1):
        for turn in ("edit", "again"):
            if not viz_tap(VIZ_EDIT, wait=4): break
            tips()
            if tap("t:Bars", wait=2, scroll=True) or tap("t:AudioProvider", wait=2, scroll=True):
                g = find("id:groupTitle")
                if g: tap("t:" + g.text, wait=1.5)
                shot(turn + "_element")
                if turn == "edit":
                    n = find("id:lineBarBg")
                    if n:
                        d.click(*n.mid); time.sleep(1.8); shot("edit_number")
                        e = next((x for x in nodes() if x.cls == "EditText"), None)
                        if e:
                            d.click(*e.mid); time.sleep(1.5); shot("edit_number_keys")
                            sh("input keyevent 123"); [sh("input keyevent 67") for _ in range(8)]; sh("input text 0.321"); sh("input keyevent 66")
                            time.sleep(1.5); save("edit_number_typed")
                            if sh("dumpsys input_method | grep mInputShown=true"): d.press("back"); time.sleep(1)
                            save("edit_number_done")
            for _ in range(5):
                if find(*VIZ_GRID) and not find("id:btnExpandAdd", "id:txtItemLine1"): break
                back(1)
            for _ in range(3): tips(); time.sleep(1)
        if open_chooser(): time.sleep(5); log("tiles after editing a built-in:", count()); save("chooser_after_edit")


def suite_automax():
    """"Video/Visualizer auto maximize": how long until the bars go, and that a touch starts the wait over."""
    launch(); play()
    if not in_settings() or not tap("t:Video/Visualizer auto maximize", wait=1, scroll=True): log("!! setting not found"); return
    save("on"); close_to_main()
    for _ in range(5):
        if page(nodes(fresh=True)) == "vis": break
        tips(); swipe_page(1)
    for _ in range(4): tips(); time.sleep(1)
    def hidden(): return not find(*VIZ_GRID, ns=nodes(fresh=True))
    def until_hidden(limit=15):
        t = time.time()
        while time.time() - t < limit:
            if hidden(): return round(time.time() - t, 1)
        return None
    w, h = size()
    time.sleep(8); save("after_waiting"); log("hidden after waiting:", hidden())
    for n in range(3):
        d.click(w // 2, int(h * .45)); log("shown by a tap; hidden again after", until_hidden(), "s")
        time.sleep(1.5)
    record("bars_go", lambda: d.click(w // 2, int(h * .45)), 6)
    d.click(w // 2, int(h * .45)); time.sleep(1.2)
    v = find("id:btnVolume", ns=nodes(fresh=True))
    if v: d.click(*v.mid); time.sleep(8); save("volume_left_open"); d.press("back")


def suite_notips():
    """Vizee only: with "Tip bubbles" off, a fresh app shows none."""
    if APP == "avee": launch(); return
    launch()
    if not in_settings() or not tap("t:Tip bubbles", wait=1, scroll=True): log("!! no tips setting"); return
    save("tips_off")
    sh("run-as %s cat shared_prefs/settings.xml | grep -i -E 'tips|hasSeen'" % PKG)
    log("settings:", sh("run-as %s cat shared_prefs/settings.xml | grep -E 'showTips|hasSeen'" % PKG))
    # forget which tips were seen, as on a new phone
    sh("am force-stop %s" % PKG)
    sh("run-as %s sed -i /hasSeen/d shared_prefs/settings.xml" % PKG)
    sh("monkey -p %s -c android.intent.category.LAUNCHER 1 > /dev/null 2>&1" % PKG)
    seen = 0
    def watch(sec):
        nonlocal seen
        end = time.time() + sec
        while time.time() < end: seen += find("id:imageViewShowCaseClose", ns=nodes(fresh=True)) is not None
    watch(14); save("library_no_tip")
    sh("input keyevent 126"); watch(6)
    for _ in range(4):
        if page(nodes(fresh=True)) == "vis": break
        swipe_page(1)
    watch(10); save("visualizer_no_tip")
    log("tips seen with the setting off:", seen)


def suite_editor(templates, only=None):
    launch(); play()
    if not to_visualizer(): return
    tips()
    done = set()
    for tpl in templates:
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
            if key in done or (only and not key.startswith(only)): continue
            if not tap("t:" + el, wait=2, scroll=True): continue
            if not find("id:groupTitle", "id:txtElementTitle"): continue
            done.add(key); base = "el_" + slug(key)
            shot(base)
            groups = [n.text for n in nodes() if n.id == "groupTitle"]
            log("   groups:", el, groups)
            for g in groups:
                if not tap("t:" + g, scroll=True):
                    if "zz_" + base not in taken: save("zz_" + base)
                    continue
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
            rotate(o); tips(); bars(); tips(); time.sleep(5)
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
    if ORIENT == "portrait":         # the launcher only stands upright, so these only make sense this way up
        sh("am force-stop " + PKG); d.press("home"); time.sleep(2)
        record("app_open", start, 9)
        time.sleep(2); tips()
        record("app_leave", lambda: d.press("home"), 1.0, 5)
        record("app_return", start, 1.2, 5)
        sh("am force-stop " + PKG); d.press("home"); time.sleep(2)
        record("app_open_slow", start, 4, 5)
        time.sleep(3)
    tips(); check_rotation(); close_to_main()
    w, h = size()
    library_root()
    film_tap("library_enter", "t:Albums", slow=5, close="library_back")
    record("menu_open", lambda: (d.click(int(28 * DP), int(52 * DP))), 1.5)
    record("menu_close", lambda: d.press("back"), 1.5); time.sleep(.5)
    film_tap("volume_open", "id:btnVolume")
    film_tap("volume_expand", "id:btnExpand")
    record("volume_close", lambda: d.press("back"), 1.0, 5)
    film_tap("overflow_open", "id:btnMediaControlsOverflow", close="overflow_close")
    for it, nm in (("Sleep Timer", "sleep_timer"), ("Equalizer", "equalizer"), ("Settings", "settings")):
        menu(); film_tap(nm + "_open", "t:" + it, close=nm + "_close"); close_to_main()
    everything()
    film_tap("sort_open", "t:Sort", close="sort_close"); close_to_main()
    everything()
    film_tap("list_view_open", "t:View", close="list_view_close"); close_to_main()
    film_tap("search_open", "id:action_bar_search", "id:btnSearch", "d:Search", close="search_close")
    library_root()
    y = int(h * .62)
    swipe = lambda a, b: (lambda: sh("input swipe %d %d %d %d 200" % (w * a, y, w * b, y)))
    record("page_to_queue", swipe(.8, .25), 1.8)
    tips()
    queue_top()
    film_tap("add_url_open", "t:Add by URL", close="add_url_close"); close_to_main()
    record("page_to_visualizer", swipe(.8, .25), 1.8); time.sleep(1); tips()
    if to_visualizer():
        bars()
        record("bars_hide", lambda: d.click(w // 2, int(h * .45)), 1.0, 5)
        record("bars_show", lambda: d.click(w // 2, int(h * .45)), 1.0, 5)
        bars()
        pick_template(14)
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

def player_state():
    s = sh("dumpsys media_session | grep -A40 '%s' | grep -m1 -oE 'state=(PlaybackState \\{state=)?[A-Z]*\\(?[0-9]|position=[0-9]+'" % PKG)
    p = sh("dumpsys media_session | grep -A40 '%s' | grep -m1 -oE 'position=[0-9]+'" % PKG)
    return " ".join((s + " " + p).split())


def export_video(label, preset="720p @30", stop_after=None):
    """The export button: the dialog, then a preview (15 s) of the song, and the file it makes."""
    if not viz_tap(("id:btnVisExport", "id:action_bar_viz_btn2", "d:Export"), wait=3): return
    shot(label + "_dialog")
    n = find("id:spinnerProfile")
    if n and preset:
        d.click(*n.mid); time.sleep(1.5); save(label + "_presets")
        if not tap("c:" + preset, wait=1.5): back()
    tap("id:btnExportPreview", wait=2, scroll=True)
    t0 = time.time(); k = 0
    while time.time() - t0 < 420:
        time.sleep(4); ns = nodes(fresh=True)
        ring = find("id:progressBarRender", ns=ns)
        t = find("id:txtRenderValue", ns=ns)
        if k % 6 == 0: log("EXPORT", label, t.text if t else "-", player_state())
        if k == 2: save(label + "_progress")
        k += 1
        if stop_after and time.time() - t0 > stop_after:
            tap("id:btnStopExport", wait=6); break
        if ring is None and k > 1: break
    log("EXPORT", label, "took", round(time.time() - t0), "s"); time.sleep(2)
    save(label + "_after")
    log("EXPORT files:", sh("ls -l /sdcard/Download/ | grep -i mp4").replace("\n", " | "))
    tap("t:OK", wait=1); back(); time.sleep(1)


def suite_export():
    sh("rm -f /sdcard/Download/*.mp4")
    launch(); play("1 Beat")
    if not to_visualizer(): return
    tips()
    export_video("a_first")
    log("after:", player_state()); bars(); save("b_page_after")
    if APP == "vizee":
        export_video("c_stopped", stop_after=14)
        log("alive after stopping:", alive())
        if pick_template(1):
            for k in range(3):
                viz_tap(("id:btnVisExport",), wait=4); touched()
                opened = bool(find("id:btnExportPreview")); log("EXPORT button, try", k, "dialog:", opened)
                if opened: back(); time.sleep(1); break
                save("d_not_open_%d" % k)
            export_video("d_other")
    for f in sh("ls /sdcard/Download/ | grep -i mp4").split():
        subprocess.run(["adb", "-s", SERIAL, "pull", "/sdcard/Download/" + f, f"{OUT}/{f}"], capture_output=True)


def suite_engine():
    """The Native engine: does it play, seek, go on to the next song, and does the visualizer hear it?"""
    launch(); play("1 Beat")
    if not to_queue(): return
    tips(); log("ENGINE exo:", player_state())
    def choose(i):
        n = find("id:btnMediaControlsOverflow")
        if n is None: log("!! no overflow button", [x.id for x in nodes() if x.id][:60]); return
        d.click(*n.mid); time.sleep(1.5); save("popup_before_%d" % i)
        tap("id:groupPlaybackEngine%d" % i, wait=3); tips(); save("popup_after_%d" % i); back(); time.sleep(1)
    def look(what):
        a = player_state(); time.sleep(4); touched(); b = player_state()
        t = find("id:txtSongTitle", ns=nodes(fresh=True)); log("ENGINE %-22s %-20s %s -> %s" % (what, t.text if t else "?", a, b))
    choose(0); look("native")
    log("ENGINE players:", sh("dumpsys audio | grep -E 'player piid|state:started' | grep -i -E 'started' | tail -4").replace("\n", " | "))
    for what, k in (("pause", "id:btnPause"), ("play", "id:btnPause"), ("next", "id:btnNext"), ("previous", "id:btnPrev")):
        n = find(k)
        if n: d.click(*n.mid); time.sleep(2); look(what)
    n = find("id:seekBarSongProgress")
    if n: d.click(int(n.box[0] + n.w * .95), n.mid[1]); time.sleep(1.5); look("seek near the end"); time.sleep(12); look("on to the next")
    launch(fresh=False); play("1 Beat"); log("ENGINE after restart:", player_state())
    if to_visualizer():
        tips(); hide_bars(); time.sleep(3)
        for k in range(4): save("native_look_%d" % k); time.sleep(.4)
        if APP == "vizee": export_video("native_export")
        log("ENGINE after export:", player_state())
    if to_queue(): choose(1); look("exo again")


SUITES = {
    "library": suite_library, "player": suite_player, "settings": suite_settings, "visualizer": suite_visualizer, "animations": suite_animations, "notch": suite_notch, "language": suite_language, "files": suite_files, "notips": suite_notips, "automax": suite_automax, "extras": suite_extras, "lag": suite_lag, "valuelag": suite_valuelag, "wing": suite_wing, "switching": suite_switching, "skip": suite_skip, "export": suite_export, "engine": suite_engine,
    # together templates 1, 11 and 17 have every element type of 1.2.252
    "editor-a": lambda: suite_editor((1,)), "editor-b": lambda: suite_editor((11, 17), ("MotionBlur", "RgbSplit", "Mirror")),
    **{"templates-" + x: (lambda k=k: suite_templates(k * 3, k * 3 + 3)) for k, x in enumerate("abcdef")},
}


def out_of_time(*_): raise TimeoutError("the suite ran out of time")


def main():
    signal.signal(signal.SIGTERM, out_of_time)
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
    if SUITE in ("export", "engine"):
        with open(f"{OUT}/logcat.txt", "w") as lf: lf.write(sh("logcat -d --uid=$(cmd package list packages -U %s | grep -oE 'uid:[0-9]+' | head -1 | cut -d: -f2)" % PKG))
    crash = sh("logcat -d -b crash") if not alive() else ""
    if PKG in crash:
        top = [l for l in crash.splitlines() if re.search(r"signal|Abort|Cause|backtrace|#0[0-9] |#1[0-9] |#2[0-9] |Exception|at com\\.|Caused", l)]
        log("!! app crashed:\n" + "\n".join(top[:60]))
    json.dump({"app": APP, "suite": SUITE, "orient": ORIENT, "seconds": round(time.time() - T0), "stopped": err,
               "crash": crash[-3000:] if PKG in crash else "", "shots": taken}, open(f"{OUT}/run.json", "w"), indent=1)
    log(f"{APP} {SUITE} {ORIENT}: {len(taken)} stops in {time.time() - T0:.0f} s")
    # Avee's results are kept for later runs, so only a complete run counts as good
    sys.exit(1 if err and APP == "avee" else 0)


main()
