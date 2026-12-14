package com.daaw;

import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: renamed from: com.daaw.tg1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class SingleEventAction3 {
    public WeakReference listener = new WeakReference(null);

    /* JADX INFO: renamed from: com.daaw.tg1$a */
    public interface Listener {
        void invoke(Object obj, Object obj2, Object obj3);
    }

    public void invoke(Object obj, Object obj2, Object obj3) {
        Listener aVar = (Listener) this.listener.get();
        if (aVar != null) {
            aVar.invoke(obj, obj2, obj3);
        }
    }

    public SingleEventAction3 subscribe(Listener aVar, List list) {
        list.add(aVar);
        this.listener = new WeakReference(aVar);
        return this;
    }
}
