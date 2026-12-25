"""Puts Avee 1.2.252 and Vizee side by side: every screenshot pair with a difference picture, every view
whose place, size or text differs, every screen only one of them has, and each animation's timing.

  python3 report.py <folder with run-<app>-<suite>-<orientation>/ folders> <output folder>
"""
import glob, json, os, re, sys
import xml.etree.ElementTree as ET
from concurrent.futures import ProcessPoolExecutor
import cv2
import numpy as np

SRC, OUT = sys.argv[1:3]
os.makedirs(OUT, exist_ok=True)
DP = 440 / 160
FONT = cv2.FONT_HERSHEY_SIMPLEX
# the same view under another name: Vizee -> Avee
ALIAS = {"btnVisTemplates": "action_bar_viz_btn0", "btnVisEdit": "action_bar_viz_btn1", "btnVisExport": "action_bar_viz_btn5",
         "btnSearch": "action_bar_search", "list": "recyclerViewItems", "queueList": "recyclerViewItems", "navView": "nav_view",
         "mediaControlsHost": "media_control_view"}


def views(path):
    try: root = ET.parse(path).getroot()
    except Exception: return []
    out = []
    for e in root.iter("node"):
        a = e.attrib
        if a.get("package") in ("com.android.systemui", "android"): continue
        b = list(map(int, re.findall(r"-?\d+", a.get("bounds", ""))))
        if len(b) != 4 or b[2] <= b[0] or b[3] <= b[1]: continue
        i = a.get("resource-id", "").split("/")[-1]
        out.append(dict(id=ALIAS.get(i, i), text=a.get("text", ""), box=b, cls=a.get("class", "").split(".")[-1]))
    return out


# left out of Vizee on purpose (store, adverts, Avee's own links), so not counted as missing
ON_PURPOSE = {"Get free Premium", "Premium", "Website / FAQ", "Contact Us", "Buy us a coffee", "Disable Ads", "Don't show advertisements", "Avee Player", "Vizee Player", "More…"}
TIME = re.compile(r"^\d+:\d\d(:\d\d)?$")


def view_diff(a, v):
    """Pairs views by id + text (else id + order) and lists what differs, in dp."""
    res, used = [], set()
    count = {}
    for x in a:
        if (not x["id"] and not x["text"]) or x["text"] in ON_PURPOSE: continue
        label = x["id"] or '"%s"' % x["text"][:40]
        k = (x["id"], x["text"]); nth = count.get(k, 0); count[k] = nth + 1
        cand = [j for j, y in enumerate(v) if j not in used and y["text"] == x["text"] and (y["id"] == x["id"] or (x["text"] and not TIME.match(x["text"])))]
        cand.sort(key=lambda j: (v[j]["id"] != x["id"], abs(v[j]["box"][1] - x["box"][1]) + abs(v[j]["box"][0] - x["box"][0])))
        if not cand and x["id"]:
            cand = [j for j, y in enumerate(v) if j not in used and y["id"] == x["id"]]
            cand.sort(key=lambda j: abs(v[j]["box"][1] - x["box"][1]) + abs(v[j]["box"][0] - x["box"][0]))
        if not cand:
            res.append(dict(view=label, text=x["text"][:60], kind="missing", avee=x["box"])); continue
        y = v[cand[0]]; used.add(cand[0])
        if y["text"] != x["text"] and not (TIME.match(x["text"]) and TIME.match(y["text"])):
            res.append(dict(view=label, kind="text", avee=x["text"][:80], vizee=y["text"][:80]))
        dv = [q - p for p, q in zip(x["box"], y["box"])]
        if max(map(abs, dv)) > 1:
            res.append(dict(view=label, text=x["text"][:40], kind="place", avee=x["box"], vizee=y["box"],
                            move_dp=[round(dv[0] / DP, 1), round(dv[1] / DP, 1)],
                            grow_dp=[round((dv[2] - dv[0]) / DP, 1), round((dv[3] - dv[1]) / DP, 1)]))
    for j, y in enumerate(v):
        if j not in used and (y["text"] or y["id"]):
            res.append(dict(view=y["id"] or '"%s"' % y["text"][:40], text=y["text"][:60], kind="extra", vizee=y["box"]))
    return res


def pixel(a, v):
    if a.shape != v.shape: v = cv2.resize(v, (a.shape[1], a.shape[0]), interpolation=cv2.INTER_AREA)
    df = cv2.absdiff(a, v).max(axis=2)
    return df, float((df > 16).mean() * 100), float(df.mean())


def panel(im, title, h=820):
    if im is None: im = np.full((h, 380, 3), 60, np.uint8); title += " (not there)"
    im = cv2.resize(im, (max(1, im.shape[1] * h // im.shape[0]), h), interpolation=cv2.INTER_AREA)
    head = np.zeros((30, im.shape[1], 3), np.uint8)
    cv2.putText(head, title, (6, 21), FONT, .55, (0, 255, 255), 1, cv2.LINE_AA)
    return np.vstack([head, im])


def row(panels):
    gap = np.zeros((panels[0].shape[0], 12, 3), np.uint8)
    out = []
    for p in panels: out += [p, gap]
    return np.hstack(out[:-1])


def one_shot(job):
    suite, orient, name, fa, fv = job
    a = cv2.imread(fa) if fa else None
    v = cv2.imread(fv) if fv else None
    r = dict(suite=suite, orient=orient, name=name, both=a is not None and v is not None)
    if r["both"]:
        df, r["pct"], r["mean"] = pixel(a, v)
        r["views"] = view_diff(views(fa[:-3] + "xml"), views(fv[:-3] + "xml"))
        heat = cv2.applyColorMap(cv2.convertScaleAbs(df, alpha=3), cv2.COLORMAP_INFERNO)
        ps = [panel(a, "Avee  " + name, H(orient)), panel(v, "Vizee", H(orient)), panel(heat, "difference %.1f%%" % r["pct"], H(orient))]
    else:
        r["only"] = "avee" if a is not None else "vizee"
        ps = [panel(a, "Avee  " + name, H(orient)), panel(v, "Vizee  " + name, H(orient))]
    f = f"{OUT}/pairs/{suite}-{orient}-{name}.jpg"
    cv2.imwrite(f, row(ps), [cv2.IMWRITE_JPEG_QUALITY, 86]); r["pic"] = f
    return r


def H(orient): return 820 if orient == "portrait" else 400


def template(job):
    """Templates move, so each Avee picture is compared with the nearest of Vizee's three."""
    suite, o, t, fa, fv = job
    A, V = [cv2.imread(f) for f in fa], [cv2.imread(f) for f in fv]
    r = dict(suite="templates", orient=o, name=t, both=bool(A and V))
    ps = [panel(A[0] if A else None, "Avee  " + t, H(o)), panel(V[0] if V else None, "Vizee  " + t, H(o))]
    if r["both"]:
        best = min((pixel(a, v) for a in A for v in V), key=lambda x: x[1])
        r["pct"], r["mean"] = best[1], best[2]
        r["own_pct"] = max([pixel(A[i], A[j])[1] for i in range(len(A)) for j in range(i)] or [0])   # how much it moves by itself
        r["bright"] = [round(float(np.mean([x.mean() for x in s])), 1) for s in (A, V)]
        ps.append(panel(cv2.applyColorMap(cv2.convertScaleAbs(best[0], alpha=3), cv2.COLORMAP_INFERNO), "difference %.1f%% (own %.1f%%)" % (r["pct"], r["own_pct"]), H(o)))
    f = f"{OUT}/pairs/templates-{o}-{t}.jpg"; cv2.imwrite(f, row(ps), [cv2.IMWRITE_JPEG_QUALITY, 86]); r["pic"] = f
    return r


def film(path):
    """Frames with their times, and how far along the change each one is (0 = before, 1 = done)."""
    if not path or not os.path.exists(path): return None
    import av
    fr, ts = [], []
    try:
        with av.open(path) as c:
            for f in c.decode(video=0):
                fr.append(f.to_ndarray(format="bgr24")); ts.append(float(f.pts * f.time_base))
    except Exception as e: print("film", path, e)
    if len(fr) < 2: return dict(fr=fr, ts=ts, p=np.zeros(len(fr)), start=0, dur=0, moved=0)
    g = [cv2.cvtColor(cv2.resize(x, None, fx=.5, fy=.5, interpolation=cv2.INTER_AREA), cv2.COLOR_BGR2GRAY) for x in fr]
    moved = float(cv2.absdiff(g[0], g[-1]).mean())
    a = np.array([cv2.absdiff(x, g[0]).mean() for x in g]); z = np.array([cv2.absdiff(x, g[-1]).mean() for x in g])
    p = a / np.maximum(a + z, 1e-6); ts = np.array(ts)
    i0 = int(np.argmax(a > max(.25, .02 * a.max()))); i0 = max(0, i0 - 1)
    late = np.nonzero(z > max(.25, .02 * z.max()))[0]; i1 = min(len(g) - 1, int(late[-1]) + 1) if len(late) else i0
    return dict(fr=fr, ts=ts, p=p, start=float(ts[min(i0 + 1, len(ts) - 1)]), dur=float(ts[i1] - ts[min(i0 + 1, len(ts) - 1)]), moved=moved)


def animation(job):
    orient, name, fa, fv, slow = job
    A, V = film(fa), film(fv)
    r = dict(suite="animations", orient=orient, name=name, both=bool(A and V), slow=slow)
    if not r["both"]: r["only"] = "avee" if A else "vizee"
    span = max([x["dur"] for x in (A, V) if x] + [.05]) * 1.05
    N, h = 9, (300 if orient == "portrait" else 150)
    strips = []
    for nm, x in (("Avee", A), ("Vizee", V)):
        cells = []
        for k in range(N):
            t = span * k / (N - 1)
            if x and x["fr"]:
                i = max(0, int(np.searchsorted(x["ts"], x["start"] + t, side="right")) - 1) if k else max(0, int(np.searchsorted(x["ts"], x["start"])) - 1)
                cells.append(panel(x["fr"][i], "%s %d ms" % (nm if k == 0 else "", t * 1000 / slow), h))
            else: cells.append(panel(None, nm if k == 0 else "", h)[:, :h * 1080 // 2340])
        strips.append(row(cells))
    if r["both"]:
        r["ms"] = [round(x["dur"] * 1000 / slow) for x in (A, V)]
        r["frames"] = [len(x["fr"]) for x in (A, V)]
        r["moved"] = [round(x["moved"], 1) for x in (A, V)]
        q = np.linspace(0, span, 40)
        pa, pv = (np.interp(x["start"] + q, x["ts"], x["p"]) if len(x["p"]) > 1 else q * 0 for x in (A, V))
        r["curve_off"] = round(float(np.abs(pa - pv).mean()), 3)
        ia, iv = A["fr"][-1], V["fr"][-1]
        r["end_pct"] = round(pixel(ia, iv)[1], 1)
    W = max(s.shape[1] for s in strips)
    strips = [cv2.copyMakeBorder(s, 0, 0, 0, W - s.shape[1], cv2.BORDER_CONSTANT) for s in strips]
    head = np.zeros((34, W, 3), np.uint8)
    cv2.putText(head, "%s  %s  %s" % (name, orient, "Avee %d ms, Vizee %d ms" % tuple(r["ms"]) if r["both"] else "only in " + r["only"]), (6, 24), FONT, .7, (255, 255, 255), 1, cv2.LINE_AA)
    f = f"{OUT}/pairs/anim-{orient}-{name}.jpg"; cv2.imwrite(f, np.vstack([head] + strips), [cv2.IMWRITE_JPEG_QUALITY, 86]); r["pic"] = f
    return r


def sheets(rs, key, per_col):
    """Contact sheets small enough to open on a phone."""
    cols = 2 if per_col else 1
    pages, page, hgt = [], [], 0
    for r in rs:
        im = cv2.imread(r["pic"])
        im = cv2.resize(im, (1000, im.shape[0] * 1000 // im.shape[1]), interpolation=cv2.INTER_AREA)
        page.append(im); hgt += im.shape[0] / cols
        if hgt > 4200: pages.append(page); page, hgt = [], 0
    if page: pages.append(page)
    for n, pg in enumerate(pages):
        rows = []
        for i in range(0, len(pg), cols):
            g = pg[i:i + cols]; hh = max(x.shape[0] for x in g)
            g = [cv2.copyMakeBorder(x, 0, hh - x.shape[0] + 10, 0, 10, cv2.BORDER_CONSTANT) for x in g]
            while len(g) < cols: g.append(np.zeros_like(g[0]))
            rows.append(np.hstack(g))
        cv2.imwrite(f"{OUT}/sheet-{key}-{n + 1}.jpg", np.vstack(rows), [cv2.IMWRITE_JPEG_QUALITY, 82])


def main():
    os.makedirs(f"{OUT}/pairs", exist_ok=True)
    runs = {}
    for f in glob.glob(f"{SRC}/run-*/run.json"):
        j = json.load(open(f)); j["dir"] = os.path.dirname(f); runs[(j["app"], j["suite"], j["orient"])] = j
    jobs, tj, aj = [], {}, []
    for suite, orient in sorted({k[1:] for k in runs}):
        a, v = runs.get(("avee", suite, orient)), runs.get(("vizee", suite, orient))
        da, dv = (x["dir"] if x else None for x in (a, v))
        ls = lambda dr, ext: {os.path.basename(f)[:-4] for f in glob.glob(f"{dr}/*.{ext}")} if dr else set()
        at = lambda dr, n, ext: f"{dr}/{n}.{ext}" if dr and os.path.exists(f"{dr}/{n}.{ext}") else None
        for n in sorted(ls(da, "png") | ls(dv, "png")):
            m = re.match(r"(t\d\d)_(portrait|landscape)_\d$", n)
            if m:
                tj.setdefault((m[2], m[1]), ([], []))
                for k, dr in enumerate((da, dv)):
                    if at(dr, n, "png"): tj[(m[2], m[1])][k].append(at(dr, n, "png"))
            else: jobs.append((suite, orient, n, at(da, n, "png"), at(dv, n, "png")))
        for n in sorted(ls(da, "mp4") | ls(dv, "mp4")):
            slow = next((x["shots"].get("anim:" + n, {}).get("slow") for x in (a, v) if x and x["shots"].get("anim:" + n, {}).get("slow")), 1)
            aj.append((orient, n, at(da, n, "mp4"), at(dv, n, "mp4"), slow))
    with ProcessPoolExecutor() as ex:
        shots = list(ex.map(one_shot, jobs))
        temps = list(ex.map(template, [("templates", o, t, *p) for (o, t), p in sorted(tj.items())]))
        anims = list(ex.map(animation, aj))
    for r in shots: r["sheet"] = r["suite"] + "-" + r["orient"]
    for k in sorted({r["sheet"] for r in shots}): sheets([r for r in shots if r["sheet"] == k], k, True)
    for o in ("portrait", "landscape"):
        sheets([r for r in temps if r["orient"] == o], "templates-" + o, True)
        sheets([r for r in anims if r["orient"] == o], "animations-" + o, False)

    L = ["# Avee 1.2.252 next to Vizee", ""]
    both = [r for r in shots if r["both"]]
    L += [f"- Screens compared: {len(both)}; only in Avee: {sum(r.get('only') == 'avee' for r in shots)}; only in Vizee: {sum(r.get('only') == 'vizee' for r in shots)}",
          f"- Templates compared: {sum(r['both'] for r in temps)} of 36 (18 each way up)", f"- Animations compared: {sum(r['both'] for r in anims)}; in one app only: {sum(not r['both'] for r in anims)}", ""]
    L += ["## Runs", "", "| app | suite | way up | stops | seconds | stopped early | crashed |", "|---|---|---|---|---|---|---|"]
    for k, j in sorted(runs.items()):
        L.append(f"| {j['app']} | {j['suite']} | {j['orient']} | {len(j['shots'])} | {j['seconds']} | {'yes' if j['stopped'] else ''} | {'yes' if j['crash'] else ''} |")
    L += ["", "## Screens only one app has", ""]
    for r in shots:
        if not r["both"]: L.append(f"- {r['sheet']}: `{r['name']}` only in {r['only']}")
    L += ["", "## Templates", "", "| template | way up | pixels that differ | moves by itself | brightness Avee / Vizee |", "|---|---|---|---|---|"]
    for r in temps: L.append(f"| {r['name']} | {r['orient']} | " + (f"{r['pct']:.1f}% | {r['own_pct']:.1f}% | {r['bright'][0]} / {r['bright'][1]} |" if r["both"] else "in one app only | | |"))
    L += ["", "## Animations", "", "| animation | way up | Avee ms | Vizee ms | progress differs by | last picture differs |", "|---|---|---|---|---|---|"]
    for r in anims: L.append(f"| {r['name']} | {r['orient']} | " + (f"{r['ms'][0]} | {r['ms'][1]} | {r['curve_off']} | {r['end_pct']}% |" if r["both"] else f"only in {r['only']} | | | |"))
    L += ["", "## Screens, biggest difference first", ""]
    for r in sorted(both, key=lambda r: -r["pct"]):
        vs = r["views"]; n = lambda k: sum(x["kind"] == k for x in vs)
        L += [f"### {r['sheet']} / {r['name']}: {r['pct']:.1f}% of pixels", f"missing {n('missing')}, extra {n('extra')}, text {n('text')}, place or size {n('place')}", ""]
        for x in vs[:60]:
            if x["kind"] == "missing": L.append(f"- missing `{x['view']}` {x['text']!r} at {x['avee']}")
            elif x["kind"] == "extra": L.append(f"- extra `{x['view']}` {x['text']!r} at {x['vizee']}")
            elif x["kind"] == "text": L.append(f"- text `{x['view']}`: {x['avee']!r} in Avee, {x['vizee']!r} in Vizee")
            else: L.append(f"- `{x['view']}` {x['text']!r}: moved {x['move_dp']} dp, size {x['grow_dp']} dp (Avee {x['avee']}, Vizee {x['vizee']})")
        L.append("")
    open(f"{OUT}/report.md", "w").write("\n".join(L))
    json.dump(dict(shots=shots, templates=temps, animations=anims, runs={"/".join(k): {x: v for x, v in j.items() if x != "dir"} for k, j in runs.items()}), open(f"{OUT}/report.json", "w"), indent=1)
    print("\n".join(L[:400]))


main()
