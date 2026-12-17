import sys; sys.argv=[sys.argv[0],sys.argv[1],"library","portrait","probe"]
src=open(".github/compare/drive.py").read().rsplit("\nmain()",1)[0]; exec(src)
def T(label,f,n=4):
    r=[]
    for _ in range(n):
        t=time.time(); x=f(); r.append(round(time.time()-t,2))
    log(label,r); return x
def battery(tag):
    log("=====",tag)
    T("echo",lambda:sh("echo hi"))
    T("u2 dump",lambda:d.dump_hierarchy(compressed=False))
    T("u2 dump compressed",lambda:d.dump_hierarchy(compressed=True))
    T("u2 info",lambda:d.info)
    T("click none",lambda:d.jsonrpc.getConfigurator())
    T("uiautomator",lambda:sh("uiautomator dump /sdcard/x.xml"),1)
    T("dumpsys top",lambda:sh(f"dumpsys activity {PKG}"),2)
    T("screencap",lambda:sh("screencap -p",raw=True),2)
    print(sh("top -H -b -n 2 -d 2 -m 14 | tail -16"),flush=True)
launch(); battery("library, nothing playing"); play(); battery("library, playing")
n=find("id:btnPauseS"); d.click(*n.mid); time.sleep(2); battery("library, paused")
n=find("id:btnPauseS"); d.click(*n.mid); time.sleep(2)
to_visualizer(); battery("visualizer, playing")
