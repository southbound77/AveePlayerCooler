package com.daaw;

import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: renamed from: com.daaw.ug1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class SingleEventAction4 {
    public WeakReference listener = new WeakReference(null);

    /* JADX INFO: renamed from: com.daaw.ug1$a */
    public interface Listener {
        void b(Object obj, Object obj2, Object obj3, Object obj4);
    }

    public void invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        Listener aVar = (Listener) this.listener.get();
        if (aVar != null) {
            aVar.b(obj, obj2, obj3, obj4);
        }
    }

    public SingleEventAction4 subscribe(Listener aVar, List list) {
        list.add(aVar);
        this.listener = new WeakReference(aVar);
        return this;
    }
}
