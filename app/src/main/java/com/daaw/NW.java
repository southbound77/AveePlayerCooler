package com.daaw;

import android.content.Context;
import android.view.View;
import com.daaw.EventAction1;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface NW {

    public interface a {
        void a(String str);

        void b(int i, int i2, boolean z, boolean z2);
    }

    public interface b {
        void a(String str, String str2);

        void b(EventAction1.Listener aVar, List list);

        int c();

        int d();

        void e(EventAction1.Listener aVar, List list);

        String f(String str, String str2);

        void g(EventAction1.Listener aVar, List list);
    }

    public interface c {
        void a(View view);
    }

    int a();

    boolean b();

    void c(boolean z);

    C1773Od1 d(Context context, String str);

    String e();

    boolean g(boolean z);

    int h();

    HX k();

    void l(int i);

    boolean m(int i, Context context);

    void n(WeakReference weakReference);

    void o(Context context, String str);

    String p(String str);

    void q(WeakReference weakReference);

    ObjectPair s();

    c u();

    b w();

    void x(Context context, String[] strArr, InterfaceC5694jX[] interfaceC5694jXArr);

    boolean y(InterfaceC5694jX interfaceC5694jX);

    boolean z();
}
