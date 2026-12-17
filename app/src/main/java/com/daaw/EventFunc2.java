package com.daaw;

import java.util.concurrent.ConcurrentHashMap;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.daaw.Gg1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class EventFunc2 {
    public Map listeners = new ConcurrentHashMap();

    /* JADX INFO: renamed from: com.daaw.Gg1$a */
    public interface Listener {
        Object invoke(Object obj, Object obj2);
    }

    public Object invoke(Object obj, Object obj2, Object obj3) {
        for (WeakReference weakReference : (Iterable<WeakReference>) (Iterable) this.listeners.keySet()) {
            Listener aVar = (Listener) weakReference.get();
            if (aVar != null) {
                obj3 = aVar.invoke(obj, obj2);
            } else {
                this.listeners.remove(weakReference);
            }
        }
        return obj3;
    }

    public void subscribe(Listener aVar, List list) {
        list.add(aVar);
        this.listeners.put(new WeakReference(aVar), this);
    }
}
