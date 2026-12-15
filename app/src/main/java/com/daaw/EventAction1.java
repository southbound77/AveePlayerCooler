package com.daaw;

import java.util.concurrent.ConcurrentHashMap;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.daaw.zg1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class EventAction1 {
    public Map<WeakReference, Object> listeners = new ConcurrentHashMap();

    /* JADX INFO: renamed from: com.daaw.zg1$a */
    public interface Listener {
        void invoke(Object obj);
    }

    public void invoke(Object obj) {
        for (WeakReference weakReference : this.listeners.keySet()) {
            Listener aVar = (Listener) weakReference.get();
            if (aVar != null) {
                aVar.invoke(obj);
            } else {
                this.listeners.remove(weakReference);
            }
        }
    }

    public void subscribe(Listener aVar, List list) {
        list.add(aVar);
        this.listeners.put(new WeakReference(aVar), this);
    }

    public void unsubscribeAll(List list) {
        for (WeakReference weakReference : this.listeners.keySet()) {
            Listener aVar = (Listener) weakReference.get();
            if (aVar == null || list.remove(aVar)) {
                this.listeners.remove(weakReference);
            }
        }
    }
}
