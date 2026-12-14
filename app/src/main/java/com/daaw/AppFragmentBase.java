package com.daaw;

import android.app.Fragment;
import android.content.Context;
import com.daaw.EventAction1;
import com.daaw.NW;
import java.util.List;

/* JADX INFO: renamed from: com.daaw.zb0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class AppFragmentBase extends Fragment implements NW.b {
    public static EventFunc0 B = new EventFunc0();
    public static EventAction2 C = new EventAction2();
    public static EventAction4 D = new EventAction4();
    public static EventFunc0 E = new EventFunc0();
    public static EventAction2 F = new EventAction2();
    public static EventFunc0 G = AbstractC4157e20.a;
    public static EventFunc0 H = AbstractC4157e20.b;
    public static EventAction1 I = AbstractC4157e20.e;
    public static EventAction2 J = AbstractC4157e20.h;
    public static EventAction2 K = AbstractC4157e20.f;
    public static EventAction3 L = AbstractC4157e20.g;
    public static EventAction1 M = AbstractC4157e20.c;
    public static EventAction1 N = AbstractC4157e20.d;
    public static EventAction1 O = AbstractC3879d20.d;
    public static EventAction1 P = AbstractC3879d20.c;
    public static EventFunc1 Q = AbstractC3879d20.a;
    public static EventAction0 R = AbstractC3879d20.b;
    public static EventAction3 S = AbstractC4436f20.a;
    public static EventAction3 T = AbstractC4725g20.a;
    public static EventAction2 U = AbstractC3600c20.a;
    public static EventAction2 V = AbstractC3600c20.b;
    public static EventAction2 W = AbstractC3600c20.c;
    public static EventAction2 X = AbstractC3322b20.a;
    public static EventAction1 Y = AbstractC3322b20.b;
    public static EventAction3 Z = C6363ls.I;
    public static EventFunc0 a0 = C6363ls.J;
    public static EventAction1 b0 = C6363ls.K;
    public static EventAction2 c0 = AbstractC8524te.z;
    public static EventAction0 d0 = AbstractC8524te.A;
    public static EventAction2 e0 = AbstractC8524te.B;
    public static EventFunc0 f0 = AbstractC8524te.v;
    public static EventAction1 g0 = AbstractC8524te.w;
    public static EventAction1 h0 = AbstractC8524te.x;
    public static EventAction1 i0 = AbstractC8524te.y;
    public static EventFunc3 j0 = C6572me.c;
    public static EventFunc2 k0 = AbstractC9991yr.r;
    public static EventFunc2 l0 = AbstractC9991yr.s;
    public static EventFunc3 m0 = AbstractC9991yr.t;
    public static EventFunc1 n0 = AbstractC9991yr.u;
    public static EventAction2 o0 = AbstractC9991yr.v;
    public static EventAction3 p0 = AbstractC9991yr.w;
    public static EventAction4 q0 = AbstractC9991yr.p;
    public static EventFunc0 r0 = AbstractC9991yr.q;
    public static EventFunc1 s0 = AbstractC9991yr.x;
    public static EventFunc2 t0 = AbstractC9991yr.y;
    public static EventAction3 u0 = AbstractC9991yr.z;
    public static EventAction1 v0 = AbstractC9991yr.A;
    public static EventFunc1 w0 = AbstractC9991yr.B;
    public static SingleEventAction3 x0 = C2267Sr.O;
    public static EventAction1 y0 = new EventAction1();
    public static EventAction1 z0 = new EventAction1();
    public static EventAction1 A0 = new EventAction1();

    public static C4821gO0 h(Context context, C1773Od1 c1773Od1) {
        if (c1773Od1 == null) {
            return C4821gO0.d;
        }
        String[] strArr = new String[1];
        InterfaceC5694jX[] interfaceC5694jXArr = new InterfaceC5694jX[1];
        c1773Od1.B().x(context, strArr, interfaceC5694jXArr);
        String str = strArr[0];
        if (str == null || str.isEmpty()) {
            C4821gO0 c4821gO0 = new C4821gO0();
            c4821gO0.a = false;
            c4821gO0.b = "";
            c4821gO0.c = null;
            return c4821gO0;
        }
        InterfaceC5694jX interfaceC5694jX = interfaceC5694jXArr[0];
        String str2 = strArr[0];
        C4821gO0 c4821gO02 = new C4821gO0();
        c4821gO02.a = true;
        c4821gO02.b = str2;
        c4821gO02.c = interfaceC5694jX;
        return c4821gO02;
    }

    public static void i(boolean z) {
        z0.invoke(Boolean.valueOf(z));
    }

    public static void j(boolean z) {
        A0.invoke(Boolean.valueOf(z));
    }

    public static void k(int i) {
        y0.invoke(Integer.valueOf(i));
    }

    @Override // com.daaw.NW.b
    public void a(String str, String str2) {
        C.invoke(str, str2);
    }

    @Override // com.daaw.NW.b
    public void b(EventAction1.Listener aVar, List list) {
        y0.subscribe(aVar, list);
    }

    @Override // com.daaw.NW.b
    public int c() {
        return ((Integer) B.invoke(0)).intValue();
    }

    @Override // com.daaw.NW.b
    public int d() {
        return ((Integer) E.invoke(0)).intValue();
    }

    @Override // com.daaw.NW.b
    public void e(EventAction1.Listener aVar, List list) {
        z0.subscribe(aVar, list);
    }

    @Override // com.daaw.NW.b
    public String f(String str, String str2) {
        String str3;
        if (str2.length() <= 0) {
            return str;
        }
        if (str.length() <= 0) {
            return str + str2;
        }
        if (str.charAt(str.length() - 1) == '/') {
            if (str2.charAt(0) != '/') {
                str3 = str + str2;
            } else {
                str3 = str + str2.substring(1);
            }
        } else if (str2.charAt(0) != '/') {
            str3 = str + "/" + str2;
        } else {
            str3 = str + str2;
        }
        int length = str3.length();
        if (length > 0 && str3.charAt(length - 1) == '/') {
            return str3;
        }
        return str3 + "/";
    }

    @Override // com.daaw.NW.b
    public void g(EventAction1.Listener aVar, List list) {
        A0.subscribe(aVar, list);
    }
}
