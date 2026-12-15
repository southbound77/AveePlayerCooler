package com.daaw;

import android.content.Context;
import com.daaw.EventAction2;
import com.daaw.EventAction3;
import com.daaw.EventAction4;
import com.daaw.EventFunc1;
import com.daaw.EventAction1;
import com.daaw.EventFunc3;
import com.daaw.CustomizeVisDialog;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.daaw.If1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1158If1 extends ListenerHolder {

    /* JADX INFO: renamed from: com.daaw.If1$a */
    public class a implements EventFunc1.Listener {
        public a() {
        }

        @Override // com.daaw.C0850Fg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean invoke(Object _p0) {
        CustomizeVisDialog customizeVisDialog = (CustomizeVisDialog) _p0;
            if (customizeVisDialog != null) {
                if (customizeVisDialog.i()) {
                    return Boolean.TRUE;
                }
                if (customizeVisDialog.m(0)) {
                    return Boolean.TRUE;
                }
            }
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: renamed from: com.daaw.If1$b */
    public class b implements Action1 {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ int b;
        public b(boolean z, int i) {
            this.a = z;
            this.b = i;
        }
        /** 1.2: VisualizerController.a0 -> the live scene goes back into the open editor (customizeVisDialog.x). */
        @Override // com.daaw.Action1
        public void invoke(Object obj) {
            CustomizeVisDialog customizeVisDialogK = CustomizeVisDialog.k();
            if (customizeVisDialogK != null && obj instanceof ThemeData) {
                customizeVisDialogK.x((ThemeData) obj, this.a, this.b);
            }
        }
    }
    public class c implements EventFunc1.Listener {
        public c() {
        }

        @Override // com.daaw.C0850Fg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean invoke(Object _p0) {
        String str = (String) _p0;
            return Boolean.valueOf(!"Composition".equals(str));
        }
    }

    /* JADX INFO: renamed from: com.daaw.If1$d */
    public class e implements EventAction4.Listener {
        public e() {
        }

        @Override // com.daaw.C0529Cg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(Object _p0, Object _p1, Object _p2, Object _p3) {
        Integer num = (Integer) _p0;
        Integer num2 = (Integer) _p1;
        ThemeData themeData = (ThemeData) _p2;
        String str = (String) _p3;
            C1158If1.this.c(themeData, str);
            C1158If1.this.d(themeData, true, -1);
        }
    }

    /* JADX INFO: renamed from: com.daaw.If1$f */
    public class f implements EventAction2.Listener {
        public f() {
        }

        @Override // com.daaw.C0321Ag1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(Object _p0, Object _p1) {
        Integer num = (Integer) _p0;
        ThemeData themeData = (ThemeData) _p1;
            PropertyGroup propertyGroupB;
            PropertyGroup propertyGroupM;
            CustomizeVisDialog customizeVisDialogK = CustomizeVisDialog.k();
            if (customizeVisDialogK == null) {
                return;
            }
            CustomizeVisDialog.i iVarL = customizeVisDialogK.l(num.intValue());
            if (iVarL.a() == null && (propertyGroupB = iVarL.b()) != null && (propertyGroupM = propertyGroupB.getParent()) != null && (propertyGroupM instanceof ElementProperties)) {
                ElementProperties elementProperties = (ElementProperties) propertyGroupM;
                elementProperties.A0(propertyGroupB);
                C1158If1.this.d(themeData, false, elementProperties.x0());
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.If1$g */
    public class g implements EventAction2.Listener {
        public g() {
        }

        @Override // com.daaw.C0321Ag1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(Object _p0, Object _p1) {
        Integer num = (Integer) _p0;
        ThemeData themeData = (ThemeData) _p1;
            CustomizeVisDialog customizeVisDialogK = CustomizeVisDialog.k();
            if (customizeVisDialogK != null) {
                customizeVisDialogK.z(num.intValue());
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.If1$h */
    public class h implements EventAction3.Listener {
        public h() {
        }

        @Override // com.daaw.C0425Bg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(Object _p0, Object _p1, Object _p2) {
        CustomizeVisDialog customizeVisDialog = (CustomizeVisDialog) _p0;
        String str = (String) _p1;
        String str2 = (String) _p2;
            if ("AppLogo".equals(str)) {
                LicensesFragment.e(customizeVisDialog.getFragmentManager(), true, RRaw.element_app_logo, 0, "");
                return;
            }
            if ("AudioProvider".equals(str)) {
                LicensesFragment.e(customizeVisDialog.getFragmentManager(), true, RRaw.element_audio_provider, 0, "");
                return;
            }
            if ("BlurEffect".equals(str)) {
                LicensesFragment.e(customizeVisDialog.getFragmentManager(), true, RRaw.element_blur_effect, 0, "");
                return;
            }
            if ("Composition".equals(str)) {
                LicensesFragment.e(customizeVisDialog.getFragmentManager(), true, RRaw.element_composition, 0, "");
                return;
            }
            if ("Image".equals(str)) {
                LicensesFragment.e(customizeVisDialog.getFragmentManager(), true, RRaw.element_image, 0, "");
                return;
            }
            if ("MirrorEffect".equals(str)) {
                LicensesFragment.e(customizeVisDialog.getFragmentManager(), true, RRaw.element_mirror_effect, 0, "");
                return;
            }
            if ("MotionBlurEffect".equals(str)) {
                LicensesFragment.e(customizeVisDialog.getFragmentManager(), true, RRaw.element_motion_blur_effect, 0, "");
                return;
            }
            if ("Particles".equals(str)) {
                LicensesFragment.e(customizeVisDialog.getFragmentManager(), true, RRaw.element_particles_element, 0, "");
                return;
            }
            if ("RgbSplitEffect".equals(str)) {
                LicensesFragment.e(customizeVisDialog.getFragmentManager(), true, RRaw.element_rgb_split_effect, 0, "");
            } else if ("Bars".equals(str)) {
                LicensesFragment.e(customizeVisDialog.getFragmentManager(), true, RRaw.element_segment_bars, 0, "");
            } else if ("Text".equals(str)) {
                LicensesFragment.e(customizeVisDialog.getFragmentManager(), true, RRaw.element_text, 0, "");
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.If1$i */
    public class i implements EventAction4.Listener {
        public i() {
        }

        @Override // com.daaw.C0529Cg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(Object _p0, Object _p1, Object _p2, Object _p3) {
        CustomizeVisDialog customizeVisDialog = (CustomizeVisDialog) _p0;
        ThemeData themeData = (ThemeData) _p1;
        PropertyGroup propertyGroup = (PropertyGroup) _p2;
        String str = (String) _p3;
            if (themeData == null || propertyGroup == null) {
                return;
            }
            propertyGroup.g(propertyGroup.C(), propertyGroup.E());
            Context contextI = CustomizeVisDialog.k() != null ? CustomizeVisDialog.k().getActivity() : null;
            if (contextI != null) {
                AbstractC5075hI.a.invoke(contextI.getString(RString2.vis_customization_element_reset));
            }
            C1158If1.this.d(themeData, false, -1);
        }
    }

    /* JADX INFO: renamed from: com.daaw.If1$j */
    public class j implements EventFunc1.Listener {
        public j() {
        }

        @Override // com.daaw.C0850Fg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer invoke(Object _p0) {
        String str = (String) _p0;
            if ("customization_general".equals(str)) {
                return Integer.valueOf(RRaw.customization_general);
            }
            if ("customization_segment_renderers".equals(str)) {
                return Integer.valueOf(RRaw.customization_segment_renderers);
            }
            return 0;
        }
    }

    /* JADX INFO: renamed from: com.daaw.If1$k */
    public class k implements EventFunc3.Listener {
        public k() {
        }

        @Override // com.daaw.C1058Hg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ObjectPair invoke(Object _p0, Object _p1, Object _p2) {
        CustomizeVisDialog customizeVisDialog = (CustomizeVisDialog) _p0;
        String str = (String) _p1;
        String str2 = (String) _p2;
            return new ObjectPair(new String[]{"10"}, "10");
        }
    }

    public C1158If1() {
        CustomizeVisDialog.f0.subscribe(new c(), this.listenerRefs);
        CustomizeVisDialog.R.subscribe(new e(), this.listenerRefs);
        CustomizeVisDialog.d0.subscribe(new f(), this.listenerRefs);
        CustomizeVisDialog.c0.subscribe(new g(), this.listenerRefs);
        CustomizeVisDialog.Z.subscribe(new h(), this.listenerRefs);
        CustomizeVisDialog.e0.subscribe(new i(), this.listenerRefs);
        LicensesFragment.G.subscribe(new j(), this.listenerRefs);
        CustomizeVisDialog.a0.subscribe(new k(), this.listenerRefs);
        CustomizeVisDialog.b0.subscribe(new a(), this.listenerRefs);
    }

    public void c(ThemeData themeData, String str) {
        PropertyGroup propertyGroupB = "Composition".equals(str) ? themeData.b() : themeData.c() > 0 ? themeData.a(themeData.c() - 1).b() : null;
        if (propertyGroupB != null) {
            propertyGroupB.setObjType(str);
        }
    }

    public final void d(ThemeData themeData, boolean z, int i2) {
        if (EditorHost.page != null) {
            EditorHost.page.applyAndRead(themeData, new b(z, i2));
        }
    }
}
