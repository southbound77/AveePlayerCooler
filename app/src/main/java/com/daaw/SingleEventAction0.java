package com.daaw;

import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: renamed from: com.daaw.rg1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class SingleEventAction0 {
    public WeakReference listener = new WeakReference(null);

    /* JADX INFO: renamed from: com.daaw.rg1$a */
    public interface Listener {
        void invoke();
    }

    public void invoke() {
        Listener aVar = (Listener) this.listener.get();
        if (aVar != null) {
            aVar.invoke();
        }
    }

    public SingleEventAction0 subscribe(Listener aVar, List list) {
        list.add(aVar);
        this.listener = new WeakReference(aVar);
        return this;
    }
}
