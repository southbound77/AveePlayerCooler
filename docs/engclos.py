import os,re,sys,collections
exec(open('clos2.py').read().split("stop=set")[0])
roots=sys.argv[1].split(',')
stop=set(sys.argv[2].split(','))
def libby(c):
    s=open(files[c],errors='ignore').read()
    sc=0
    for k in ['kotlin','Continuation','Lambda','coroutine','Intrinsics','androidx','Parcelable','Composer','compose','okhttp','revenuecat','firebase','gms.','exoplayer','media3','Lkotlin','JvmStatic','KProperty','@Metadata']:
        if k in s: sc+=1
    return sc
def shortreal(c,d):
    src=open(files[c],errors='ignore').read()
    src=re.sub(r'"(?:[^"\\]|\\.)*"','""',src)
    return re.search(r'(new\s+%s\s*\(|(?<![\w.])%s\s+[a-z]\w*\s*[=;,)]|\(%s\)\s*\w|(?<![\w.])%s\.[a-z]\w*\s*\(|extends %s\b|implements [\w, ]*\b%s\b|import com\.daaw\.%s;)'%((re.escape(d),)*7),src) is not None
par={r:None for r in roots}; dq=collections.deque(roots); depth={r:0 for r in roots}; out=[]
while dq:
    c=dq.popleft()
    if c in stop or c not in files: continue
    L=libby(c)
    out.append((depth[c],c,sum(1 for _ in open(files[c],errors='ignore')),L,par[c]))
    if L>=2 and depth[c]>0: continue   # don't expand library-looking classes
    for d in deps(c):
        if (len(d)<=2 and not shortreal(c,d)) or d in ('R','RString2','RDrawable','RRaw','RLayout','RId2','RColor','RPlurals','KotlinIntrinsics'): continue
        if d not in par:
            par[d]=c; depth[d]=depth[c]+1; dq.append(d)
eng=[o for o in out if o[3]<2 or o[0]==0]
print(len(out),'seen;',len(eng),'engine-like, lines',sum(o[2] for o in eng))
open('/tmp/eng_list.txt','w').write('\n'.join('%d %s %d lib=%d <-%s'%o for o in out))
