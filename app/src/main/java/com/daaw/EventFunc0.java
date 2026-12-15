package com.daaw;

import java.util.concurrent.ConcurrentHashMap;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.daaw.Eg1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class EventFunc0 {
    public Map<WeakReference, Object> listeners = new ConcurrentHashMap();

    /* JADX INFO: renamed from: com.daaw.Eg1$a */
    public interface Listener {
        Object invoke();
    }

    public Object invoke(Object obj) {
        for (WeakReference weakReference : this.listeners.keySet()) {
            Listener aVar = (Listener) weakReference.get();
            if (aVar != null) {
                obj = aVar.invoke();
            } else {
                this.listeners.remove(weakReference);
            }
        }
        return obj;
    }

    public void subscribe(Listener aVar, List list) {
        list.add(aVar);
        this.listeners.put(new WeakReference(aVar), this);
    }
}
