package com.daaw;

import android.content.Context;
import java.util.Locale;

/* JADX INFO: renamed from: com.daaw.Lh0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class MeasureBinding {
    public String measureWhat;
    public Vec2 b = new Vec2(0.0f, 0.0f);
    public Vec2 c = new Vec2(0.0f, 0.0f);

    public MeasureBinding(MeasureBinding measureBinding) {
        this.measureWhat = measureBinding.measureWhat;
        Vec2 vec2 = this.b;
        Vec2 vec22 = measureBinding.b;
        vec2.x = vec22.x;
        vec2.y = vec22.y;
        c();
    }

    public static final MeasureBinding a() {
        return new MeasureBinding("Nothing", 0.5f, 0.5f);
    }

    public static MeasureBinding b(String str, MeasureBinding measureBinding) {
        if (str == null) {
            if (measureBinding != null) {
                return measureBinding.clone();
            }
            return null;
        }
        try {
            int iIndexOf = str.indexOf(" ");
            int i = iIndexOf + 1;
            int iIndexOf2 = str.indexOf(" ", i);
            if (iIndexOf >= 0 && iIndexOf2 >= 0) {
                return new MeasureBinding(str.substring(0, iIndexOf), Float.parseFloat(str.substring(i, iIndexOf2)), Float.parseFloat(str.substring(iIndexOf2 + 1)));
            }
            if (measureBinding != null) {
                return measureBinding.clone();
            }
            return null;
        } catch (NumberFormatException unused) {
            if (measureBinding != null) {
                return measureBinding.clone();
            }
            return null;
        }
    }

    public final void c() {
        String str = this.measureWhat;
        if (str == null || str.length() < 1) {
            this.measureWhat = "";
        }
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public MeasureBinding clone() {
        String str = this.measureWhat;
        Vec2 vec2 = this.b;
        return new MeasureBinding(str, vec2.x, vec2.y);
    }

    public String e() {
        return this.measureWhat;
    }

    public float f() {
        return this.b.x;
    }

    public Vec2 g() {
        return this.b;
    }

    public String h(Context context) {
        int iA = MeasureTypes.a(this.measureWhat);
        return (iA <= 0 || context == null) ? this.measureWhat : context.getString(iA);
    }

    public float i(ViewportMapper viewportMapper) {
        Vec2 vec2N = viewportMapper.n(this.measureWhat, this.b, this.c);
        this.c = vec2N;
        return vec2N.x;
    }

    public float j(ViewportMapper viewportMapper, float f) {
        Vec2 vec2 = this.c;
        vec2.x = f;
        vec2.y = f;
        Vec2 vec2N = viewportMapper.n(this.measureWhat, this.b, vec2);
        this.c = vec2N;
        return vec2N.x;
    }

    public String k(ViewportMapper viewportMapper) {
        return viewportMapper.m(this.measureWhat);
    }

    public Vec2 l(ViewportMapper viewportMapper) {
        Vec2 vec2N = viewportMapper.n(this.measureWhat, this.b, this.c);
        this.c = vec2N;
        return vec2N;
    }

    public void m(PropertyGroup propertyGroup, String str, float f) {
        n(propertyGroup, str, f, f);
    }

    public void n(PropertyGroup propertyGroup, String str, float f, float f2) {
        if (propertyGroup == null) {
            return;
        }
        this.measureWhat = propertyGroup.getGroup("measureWhat").getObjType(str);
        this.b.x = propertyGroup.getFloat("A", f);
        this.b.y = propertyGroup.getFloat("B", f2);
        c();
    }

    public void o(PropertyGroup propertyGroup) {
        propertyGroup.putGroup("measureWhat", this.measureWhat, "misc", MeasureTypes.c);
        if (this.measureWhat.equals("Nothing")) {
            return;
        }
        propertyGroup.R("A", this.b.x, "misc", 0.0f, 1.0f, MeasureTypes.b(this.measureWhat));
        propertyGroup.R("B", this.b.y, "misc", 0.0f, 1.0f, MeasureTypes.c(this.measureWhat));
    }

    public void p(PropertyGroup propertyGroup) {
        propertyGroup.putGroup("measureWhat", this.measureWhat, "misc", new String[]{"Nothing", "BeatCamShakeMore", "BeatCamShakeLess", "BeatRandomShake", "ConstantShakeMore", "ConstantShake", "TrackPosition"});
        if (this.measureWhat.equals("Nothing")) {
            return;
        }
        propertyGroup.R("A", this.b.x, "misc", 0.0f, 2.0f, MeasureTypes.b(this.measureWhat));
        propertyGroup.R("B", this.b.y, "misc", 0.0f, 2.0f, MeasureTypes.c(this.measureWhat));
    }

    public void q(PropertyGroup propertyGroup) {
        propertyGroup.putGroup("measureWhat", this.measureWhat, "misc", MeasureTypes.c);
        if (this.measureWhat.equals("Nothing")) {
            return;
        }
        propertyGroup.R("A", this.b.x, "misc", -1.0f, 1.0f, MeasureTypes.b(this.measureWhat));
        propertyGroup.R("B", this.b.y, "misc", -1.0f, 1.0f, MeasureTypes.c(this.measureWhat));
    }

    public void r(PropertyGroup propertyGroup) {
        propertyGroup.putGroup("measureWhat", this.measureWhat, "misc", MeasureTypes.c);
        if (this.measureWhat.equals("Nothing")) {
            return;
        }
        propertyGroup.R("A", this.b.x, "misc", 0.0f, 2.0f, MeasureTypes.b(this.measureWhat));
        propertyGroup.R("B", this.b.y, "misc", 0.0f, 2.0f, MeasureTypes.c(this.measureWhat));
    }

    public void s(StringBuilder sb, boolean z, Context context) {
        if (!"Constant".equals(this.measureWhat) && !"Nothing".equals(this.measureWhat)) {
            sb.append(h(context));
            sb.append("(");
            Locale locale = Locale.US;
            sb.append(String.format(locale, "%.3f", Float.valueOf(this.b.x)));
            sb.append(" ");
            sb.append(String.format(locale, "%.3f", Float.valueOf(this.b.y)));
            sb.append(")");
            return;
        }
        if (z) {
            Locale locale2 = Locale.US;
            sb.append(String.format(locale2, "%.3f", Float.valueOf(this.b.x)));
            sb.append(" ");
            sb.append(String.format(locale2, "%.3f", Float.valueOf(this.b.y)));
            return;
        }
        sb.append("(");
        Locale locale3 = Locale.US;
        sb.append(String.format(locale3, "%.3f", Float.valueOf(this.b.x)));
        sb.append(" ");
        sb.append(String.format(locale3, "%.3f", Float.valueOf(this.b.y)));
        sb.append(")");
    }

    public void t(StringBuilder sb, boolean z, Context context) {
        boolean zD = MeasureTypes.d(this.measureWhat);
        if (!"Constant".equals(this.measureWhat) && !"Nothing".equals(this.measureWhat)) {
            sb.append(h(context));
            sb.append("(");
            Locale locale = Locale.US;
            sb.append(String.format(locale, "%.3f", Float.valueOf(this.b.x)));
            if (zD) {
                sb.append(" ");
                sb.append(String.format(locale, "%.3f", Float.valueOf(this.b.y)));
            }
            sb.append(")");
            return;
        }
        if (z) {
            Locale locale2 = Locale.US;
            sb.append(String.format(locale2, "%.3f", Float.valueOf(this.b.x)));
            if (zD) {
                sb.append(" ");
                sb.append(String.format(locale2, "%.3f", Float.valueOf(this.b.y)));
                return;
            }
            return;
        }
        sb.append("(");
        Locale locale3 = Locale.US;
        sb.append(String.format(locale3, "%.3f", Float.valueOf(this.b.x)));
        if (zD) {
            sb.append(" ");
            sb.append(String.format(locale3, "%.3f", Float.valueOf(this.b.y)));
        }
        sb.append(")");
    }

    public String toString() {
        return String.format(Locale.US, "%s %f %f", this.measureWhat, Float.valueOf(this.b.x), Float.valueOf(this.b.y));
    }

    public void u(StringBuilder sb) {
        sb.append(this.measureWhat);
        sb.append(" ");
        sb.append(this.b.x);
        sb.append(" ");
        sb.append(this.b.y);
    }

    public MeasureBinding(String str, float f) {
        this.measureWhat = str;
        Vec2 vec2 = this.b;
        vec2.x = f;
        vec2.y = f;
        c();
    }

    public MeasureBinding(String str, Vec2 vec2) {
        this.measureWhat = str;
        Vec2 vec22 = this.b;
        vec22.x = vec2.x;
        vec22.y = vec2.y;
        c();
    }

    public MeasureBinding(String str, float f, float f2) {
        this.measureWhat = str;
        Vec2 vec2 = this.b;
        vec2.x = f;
        vec2.y = f2;
        c();
    }
}
