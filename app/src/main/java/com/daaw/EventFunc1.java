package com.daaw;

import java.util.concurrent.ConcurrentHashMap;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.daaw.Fg1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class EventFunc1 {
    public Map<WeakReference, Object> listeners = new ConcurrentHashMap();

    /* JADX INFO: renamed from: com.daaw.Fg1$a */
    public interface Listener {
        Object invoke(Object obj);
    }

    public Object invoke(Object obj, Object obj2) {
        for (WeakReference weakReference : this.listeners.keySet()) {
            Listener aVar = (Listener) weakReference.get();
            if (aVar != null) {
                obj2 = aVar.invoke(obj);
            } else {
                this.listeners.remove(weakReference);
            }
        }
        return obj2;
    }

    public void subscribe(Listener aVar, List list) {
        list.add(aVar);
        this.listeners.put(new WeakReference(aVar), this);
    }
}
