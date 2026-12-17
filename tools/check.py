#!/usr/bin/env python3
"""Source check that needs no Android SDK: finds in seconds the mistakes that would cost a CI round.
 - every resource file is valid XML, and every @type/name in it exists
 - every R.type.name used in Kotlin/Java exists
 - every Java file parses (javac's own parser), and every Kotlin file if kotlinc is installed
It does not check types; tools/check.sh does that when the Android SDK is there."""
import glob, os, re, shutil, subprocess, sys, tempfile
import xml.etree.ElementTree as ET

os.chdir(os.path.join(os.path.dirname(os.path.abspath(__file__)), ".."))
errors = []
MODULES = ("app", "vizengine")
defined = {}          # type -> names (dots become underscores, as in R)
add = lambda t, n: defined.setdefault(t, set()).add(n.replace(".", "_"))
xmls, deps_prefix = [], ("abc_", "mtrl_", "m3_", "design_", "exo_", "material_")

for m in MODULES:
    for f in glob.glob(f"{m}/src/main/res/*/*"):
        folder, base = f.split("/")[-2].split("-")[0], os.path.basename(f).split(".")[0]
        if folder != "values": add(folder, base)
        if not f.endswith(".xml"): continue
        try: root = ET.parse(f).getroot()
        except ET.ParseError as e: errors.append(f"{f}: {e}"); continue
        text = open(f, encoding="utf-8").read(); xmls.append((f, text))
        for n in re.findall(r'"@\+id/([\w.]+)"', text): add("id", n)
        if folder == "values":
            for e in root:
                t = e.attrib.get("type") if e.tag == "item" else {"declare-styleable": "styleable", "string-array": "array", "integer-array": "array"}.get(e.tag, e.tag)
                if t and "name" in e.attrib: add(t, e.attrib["name"])
                if e.tag == "declare-styleable":
                    for a in e: add("attr", a.attrib.get("name", "")); add("styleable", e.attrib["name"] + "_" + a.attrib.get("name", "").replace(":", "_"))

for f, text in xmls:
    for t, n in set(re.findall(r'@(?:\+)?(drawable|layout|string|color|dimen|menu|raw|anim|animator|font|mipmap|array|integer|bool)/([\w.]+)', re.sub(r"<!--.*?-->", "", text, flags=re.S))):
        if n.replace(".", "_") not in defined.get(t, ()) and not n.startswith(deps_prefix): errors.append(f"{f}: @{t}/{n} does not exist")

src = [f for m in MODULES for f in glob.glob(f"{m}/src/main/java/**/*.*", recursive=True) if f.endswith((".java", ".kt"))]
strip = lambda s: re.sub(r'"""(?:.|\n)*?"""|"(?:\\.|[^"\\\n])*"|/\*(?:.|\n)*?\*/|//[^\n]*', lambda m: "\n" * m.group(0).count("\n"), s)
for f in src:
    code = strip(open(f, encoding="utf-8").read())
    local_r = re.search(r"^import ([\w.]+)\.R;?$", code, re.M)
    if local_r and not local_r[1].startswith(("com.southbound", "com.daaw")): continue
    for mm in re.finditer(r"(?<![\w.])R\.(id|layout|string|drawable|color|dimen|menu|raw|style|anim|array|attr|integer|bool|font|mipmap)\.(\w+)", code):
        t, n = mm.groups()
        if n not in defined.get(t, ()) and not n.startswith(deps_prefix):
            errors.append(f"{f}:{code.count(chr(10), 0, mm.start()) + 1}: R.{t}.{n} does not exist")

java = [f for f in src if f.endswith(".java")]
if shutil.which("java"):
    tool = os.path.join(tempfile.mkdtemp(), "Parse.java")
    open(tool, "w").write("""
import com.sun.source.util.JavacTask; import javax.tools.*; import java.nio.file.*; import java.util.*;
public class Parse { public static void main(String[] a) throws Exception {
  var c = ToolProvider.getSystemJavaCompiler(); var d = new DiagnosticCollector<JavaFileObject>();
  var fm = c.getStandardFileManager(d, null, null);
  var t = (JavacTask) c.getTask(null, fm, d, List.of("--release", "17"), null, fm.getJavaFileObjectsFromStrings(Files.readAllLines(Path.of(a[0]))));
  t.parse();
  for (var x : d.getDiagnostics()) if (x.getKind() == Diagnostic.Kind.ERROR)
    System.out.println(x.getSource().getName() + ":" + x.getLineNumber() + ": " + x.getMessage(Locale.ENGLISH));
}}""")
    lst = tool + ".txt"; open(lst, "w").write("\n".join(java))
    r = subprocess.run(["java", tool, lst], capture_output=True, text=True)
    errors += r.stdout.split("\n")[:-1]
    if r.returncode: errors.append("java parser did not run: " + r.stderr[-400:])
else: print("java is not installed: Java files not parsed")

kt = [f for f in src if f.endswith(".kt")]
if shutil.which("kotlinc"):
    # without the Android SDK every name is unknown, so only real grammar errors are kept
    r = subprocess.run(["kotlinc", "-d", tempfile.mkdtemp(), *kt], capture_output=True, text=True)
    errors += [l for l in r.stderr.split("\n") if re.search(r"error: (expecting|unexpected tokens|missing|unclosed|incorrect|illegal)", l, re.I)]
else: print(f"kotlinc is not installed: {len(kt)} Kotlin files not parsed")

for e in errors[:80]: print("ERROR", e)
print(f"checked {len(java)} Java, {len(kt)} Kotlin, {len(xmls)} XML files: {len(errors)} problems")
sys.exit(bool(errors))
