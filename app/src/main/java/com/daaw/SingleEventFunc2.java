package com.daaw;

import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: renamed from: com.daaw.xg1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class SingleEventFunc2 {
    public WeakReference listener = new WeakReference(null);

    /* JADX INFO: renamed from: com.daaw.xg1$a */
    public interface Listener {
        Object invoke(Object obj, Object obj2);
    }

    public Object invoke(Object obj, Object obj2, Object obj3) {
        Listener aVar = (Listener) this.listener.get();
        return aVar != null ? aVar.invoke(obj, obj2) : obj3;
    }

    public SingleEventFunc2 subscribe(Listener aVar, List list) {
        list.add(aVar);
        this.listener = new WeakReference(aVar);
        return this;
    }
}
