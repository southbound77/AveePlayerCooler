package com.daaw;

import java.util.concurrent.ConcurrentHashMap;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.daaw.yg1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class EventAction0 {
    public Map<WeakReference, Object> listeners = new ConcurrentHashMap();

    /* JADX INFO: renamed from: com.daaw.yg1$a */
    public interface Listener {
        void invoke();
    }

    public void invoke() {
        for (WeakReference weakReference : this.listeners.keySet()) {
            Listener aVar = (Listener) weakReference.get();
            if (aVar != null) {
                aVar.invoke();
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
