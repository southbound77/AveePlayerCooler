package com.daaw;

import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: renamed from: com.daaw.sg1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class SingleEventAction1 {
    public WeakReference listener = new WeakReference(null);

    /* JADX INFO: renamed from: com.daaw.sg1$a */
    public interface Listener {
        void invoke(Object obj);
    }

    public void invoke(Object obj) {
        Listener aVar = (Listener) this.listener.get();
        if (aVar != null) {
            aVar.invoke(obj);
        }
    }

    public SingleEventAction1 subscribe(Listener aVar, List list) {
        list.add(aVar);
        this.listener = new WeakReference(aVar);
        return this;
    }
}
