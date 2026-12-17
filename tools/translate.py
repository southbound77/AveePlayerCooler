"""Takes Avee 1.2.252's own translations (its six languages) for every text Vizee shares with it.
usage: translate.py AVEE_RES_FOLDER   -> app/src/main/res/values-XX/avee_1_2_texts.xml"""
import glob, os, re, sys
A, V = sys.argv[1], os.path.join(os.path.dirname(os.path.abspath(__file__)), '../app/src/main/res')
RE = re.compile(r'<(string|plurals|array|string-array) name="([^"]+)"((?:(?!/>)[^>])*)>(.*?)</\1>', re.S)
def read(files):
    out = {}
    for f in files:
        for k, n, attrs, body in RE.findall(open(f, encoding='utf-8').read().replace('\r', '')): out[('array' if 'array' in k else k, n)] = (attrs, body)
    return out
same = lambda s: re.sub(r'\s+', ' ', s).strip()
args = lambda s: sorted(re.findall(r'%(?:\d+\$)?[-\d.]*[a-zA-Z%]', s))
ours, base = read(glob.glob(V + '/values/*.xml')), read(glob.glob(A + '/values/*.xml'))
by_text = {}
for (k, n), (_, t) in base.items():
    if k == 'string': by_text.setdefault(same(t), n)
for lang in ('de', 'es', 'ru', 'hi', 'in'):
    theirs, lines = read(glob.glob(f'{A}/values-{lang}/*.xml')), []
    for (k, n), (attrs, t) in sorted(ours.items()):
        if 'translatable="false"' in attrs or n in ('app_name', 'app_settings_default'): continue
        src = n if (k, n) in base and (k != 'string' or same(base[(k, n)][1]) == same(t)) else by_text.get(same(t)) if k == 'string' else None
        if src is None or (k, src) not in theirs: continue
        new = theirs[(k, src)][1]
        if same(new) == same(t) or (k == 'string' and args(new) != args(t)): continue
        tag = 'string-array' if k == 'array' else k
        lines.append(f'    <{tag} name="{n}">{new}</{tag}>')
    os.makedirs(f'{V}/values-{lang}', exist_ok=True)
    open(f'{V}/values-{lang}/avee_1_2_texts.xml', 'w', encoding='utf-8').write('<?xml version="1.0" encoding="utf-8"?>\n<!-- Avee 1.2.252\'s own translations, picked out by tools/translate.py -->\n<resources>\n' + '\n'.join(lines) + '\n</resources>\n')
    print(lang, len(lines), 'of', len(ours))
