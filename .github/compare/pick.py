"""Writes the list of compare jobs: everything, or the suites named in "[only ...]" in the commit message."""
import json, re, sys
BOTH = ["library", "player", "settings", "visualizer", "editor-a", "editor-b", "animations", "notch"]
jobs = [(s, o) for s in BOTH for o in ("portrait", "landscape")] + [("templates-" + x, "portrait") for x in "abcdef"] + [("language", "portrait"), ("files", "portrait"), ("notips", "portrait"), ("automax", "portrait"), ("extras", "portrait"), ("lag", "portrait"), ("lag", "landscape"), ("valuelag", "landscape"), ("valuelag", "portrait"), ("wing", "landscape"), ("switching", "portrait"), ("skip", "portrait"), ("p2p2natural", "landscape"), ("p2winga", "landscape"), ("p2wingb", "landscape"), ("p2v18red", "landscape")]
m = re.search(r"\[only ([^\]]+)\]", sys.argv[1] if len(sys.argv) > 1 else "")
if m: jobs = [(s, o) for s, o in jobs if any(s.startswith(w) or (s + "-" + o).startswith(w) for w in m[1].split())] or jobs
print("matrix=" + json.dumps({"include": [dict(app=a, suite=s, orient=o) for s, o in jobs for a in (("vizee", "avee") if s == "p2p2natural" else ("vizee",) if s.startswith("p2") else ("avee", "vizee"))]}))

