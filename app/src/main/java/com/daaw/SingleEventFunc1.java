package com.daaw;

import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: renamed from: com.daaw.wg1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class SingleEventFunc1 {
    public WeakReference listener = new WeakReference(null);

    /* JADX INFO: renamed from: com.daaw.wg1$a */
    public interface Listener {
        Object invoke(Object obj);
    }

    public Object invoke(Object obj, Object obj2) {
        Listener aVar = (Listener) this.listener.get();
        return aVar != null ? aVar.invoke(obj) : obj2;
    }

    public SingleEventFunc1 subscribe(Listener aVar, List list) {
        list.add(aVar);
        this.listener = new WeakReference(aVar);
        return this;
    }
}
