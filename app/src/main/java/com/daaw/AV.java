package com.daaw;

import com.daaw.LazyHeaders;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface AV {
    public static final AV a = new a();
    public static final AV b = new LazyHeaders.a().a();

    public static class a implements AV {
        @Override // com.daaw.AV
        public Map a() {
            return Collections.EMPTY_MAP;
        }
    }

    Map a();
}
