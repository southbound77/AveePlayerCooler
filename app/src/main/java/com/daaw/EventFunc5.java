package com.daaw;

import java.util.concurrent.ConcurrentHashMap;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.daaw.Ig1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class EventFunc5 {
    public Map listeners = new ConcurrentHashMap();

    /* JADX INFO: renamed from: com.daaw.Ig1$a */
    public interface Listener {
        Object e(Object obj, Object obj2, Object obj3, Object obj4, Object obj5);
    }

    public Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        Object obj7;
        Object obj8;
        Object obj9;
        Object obj10;
        Object obj11;
        for (WeakReference weakReference : (Iterable<WeakReference>) (Iterable) this.listeners.keySet()) {
            Listener aVar = (Listener) weakReference.get();
            if (aVar != null) {
                obj7 = obj;
                obj8 = obj2;
                obj9 = obj3;
                obj10 = obj4;
                obj11 = obj5;
                obj6 = aVar.e(obj7, obj8, obj9, obj10, obj11);
            } else {
                obj7 = obj;
                obj8 = obj2;
                obj9 = obj3;
                obj10 = obj4;
                obj11 = obj5;
                this.listeners.remove(weakReference);
            }
            obj = obj7;
            obj2 = obj8;
            obj3 = obj9;
            obj4 = obj10;
            obj5 = obj11;
        }
        return obj6;
    }

    public void subscribe(Listener aVar, List list) {
        list.add(aVar);
        this.listeners.put(new WeakReference(aVar), this);
    }
}
