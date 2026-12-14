package com.daaw;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class L7 implements InvocationHandler {
    public final Class a;
    public final Map b;
    public final KLazy c;
    public final KLazy d;
    public final List e;

    public L7(Class cls, Map map, KLazy kLazy, KLazy kLazy2, List list) {
        this.a = cls;
        this.b = map;
        this.c = kLazy;
        this.d = kLazy2;
        this.e = list;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        return N7.o(this.a, this.b, this.c, this.d, this.e, obj, method, objArr);
    }
}
