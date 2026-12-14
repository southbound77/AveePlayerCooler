package com.daaw;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.daaw.sz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class ListErrorReporter implements ErrorReporter {
    public List a = new ArrayList();

    @Override // com.daaw.ErrorReporter
    public void a(String str) {
        this.a.add(str);
    }

    public List b() {
        return this.a;
    }
}
