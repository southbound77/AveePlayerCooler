package com.daaw;

import java.util.concurrent.ConcurrentHashMap;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.daaw.Cg1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class EventAction4 {
    public Map<WeakReference, Object> listeners = new ConcurrentHashMap();

    /* JADX INFO: renamed from: com.daaw.Cg1$a */
    public interface Listener {
        void b(Object obj, Object obj2, Object obj3, Object obj4);
    }

    public void invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        for (WeakReference weakReference : this.listeners.keySet()) {
            Listener aVar = (Listener) weakReference.get();
            if (aVar != null) {
                aVar.b(obj, obj2, obj3, obj4);
            } else {
                this.listeners.remove(weakReference);
            }
        }
    }

    public void subscribe(Listener aVar, List list) {
        list.add(aVar);
        this.listeners.put(new WeakReference(aVar), this);
    }
}
