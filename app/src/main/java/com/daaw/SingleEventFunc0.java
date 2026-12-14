package com.daaw;

import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: renamed from: com.daaw.vg1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class SingleEventFunc0 {
    public WeakReference listener = new WeakReference(null);

    /* JADX INFO: renamed from: com.daaw.vg1$a */
    public interface Listener {
        Object invoke();
    }

    public Object invoke(Object obj) {
        Listener aVar = (Listener) this.listener.get();
        return aVar != null ? aVar.invoke() : obj;
    }

    public SingleEventFunc0 subscribe(Listener aVar, List list) {
        list.add(aVar);
        this.listener = new WeakReference(aVar);
        return this;
    }
}
