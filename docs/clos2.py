import os,re,sys
root='/home/claude/decomp-probe/app/src/main/java'
files={}
for d,_,fs in os.walk(os.path.join(root,'com/daaw')):
    for f in fs:
        if f.endswith('.java'): files.setdefault(f[:-5],os.path.join(d,f))
def deps(c):
    src=re.sub(r'/\*.*?\*/','',open(files[c],errors='ignore').read(),flags=re.S)
    src=re.sub(r'//[^\n]*','',src)
    src=re.sub(r'"(?:[^"\\]|\\.)*"','""',src)
    inner=set(re.findall(r'\b(?:class|interface|enum)\s+([A-Za-z0-9_]+)',src))
    pkg=re.search(r'package ([\w.]+);',src).group(1)
    out=set()
    for m in re.finditer(r'(?<![\w.])([A-Z][A-Za-z0-9_]*)\b(?!\s*\()',src):
        n=m.group(1)
        if n in files and n!=c and n not in inner: out.add(n)
    for m in re.finditer(r'new\s+([A-Z][A-Za-z0-9_]*)\s*\(',src):
        n=m.group(1)
        if n in files and n!=c and n not in inner: out.add(n)
    for m in re.finditer(r'import com\.daaw\.([\w.]+);',src):
        n=m.group(1).split('.')[-1]
        if n in files: out.add(n)
    return out
stop=set(sys.argv[2].split(',')) if len(sys.argv)>2 and sys.argv[2] else set()
seen=set();q=sys.argv[1].split(',');hits={}
while q:
    c=q.pop()
    if c in seen: continue
    if c in stop or c.startswith('R') and c in ('R','RColor','RDrawable','RId2','RLayout','RPlurals','RRaw','RString2','RDimen','RStyle','RInteger','RBool','RAttr'):
        continue
    seen.add(c)
    for d in deps(c):
        if d in stop: hits.setdefault(d,set()).add(c)
        q.append(d)
tot=0
for c in sorted(seen):
    n=sum(1 for _ in open(files[c],errors='ignore')); tot+=n
    if '-v' in sys.argv: print(n,c)
print(len(seen),'classes',tot,'lines')
for s,v in sorted(hits.items()): print('STOP',s,'<-',','.join(sorted(v)))
if '-why' in sys.argv:
    # BFS parent tracking
    from collections import deque
    par={};dq=deque(sys.argv[1].split(','))
    for s in dq: par[s]=None
    while dq:
        c=dq.popleft()
        if c in stop: continue
        for d in deps(c):
            if d not in par and not (d.startswith('R') and d in ('R','RColor','RDrawable','RId2','RLayout','RPlurals','RRaw','RString2')):
                par[d]=c; dq.append(d)
    for t in sys.argv[sys.argv.index('-why')+1].split(','):
        p=[];x=t
        while x: p.append(x); x=par.get(x)
        print(' <- '.join(p))
