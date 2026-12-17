package com.daaw;

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.daaw.Lf0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class ValueCurve {
    public final List a;
    public float b = 0.0f;

    public ValueCurve(MeasureBinding measureBinding) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        arrayList.add(measureBinding);
    }

    public static ValueCurve a(float f) {
        return new ValueCurve(new MeasureBinding("Constant", f));
    }

    public static ValueCurve b(float f, float f2) {
        return new ValueCurve(new MeasureBinding("Constant", f, f2));
    }

    public static ValueCurve c(String str, ValueCurve valueCurve) {
        String[] strArrSplit = TextUtils.split(str, ";");
        ArrayList arrayList = new ArrayList(strArrSplit.length);
        for (String str2 : strArrSplit) {
            MeasureBinding measureBindingB = MeasureBinding.b(str2, null);
            if (measureBindingB != null) {
                arrayList.add(measureBindingB);
            }
        }
        return arrayList.size() <= 0 ? valueCurve : new ValueCurve(arrayList);
    }

    public String d(Context context) {
        StringBuilder sb = new StringBuilder();
        if (this.a.size() > 1) {
            int i = 0;
            while (true) {
                ((MeasureBinding) this.a.get(i)).s(sb, false, context);
                i++;
                if (i >= this.a.size()) {
                    break;
                }
                sb.append("+");
            }
        } else if (this.a.size() == 1) {
            ((MeasureBinding) this.a.get(0)).s(sb, true, context);
        }
        return sb.toString();
    }

    public String e(Context context) {
        StringBuilder sb = new StringBuilder();
        if (this.a.size() > 1) {
            int i = 0;
            while (true) {
                ((MeasureBinding) this.a.get(i)).t(sb, false, context);
                i++;
                if (i >= this.a.size()) {
                    break;
                }
                sb.append("+");
            }
        } else if (this.a.size() == 1) {
            ((MeasureBinding) this.a.get(0)).t(sb, true, context);
        }
        return sb.toString();
    }

    public float f() {
        float f = 0.0f;
        if (this.a.size() <= 1) {
            if (this.a.size() == 1) {
                return ((MeasureBinding) this.a.get(0)).f();
            }
            return 0.0f;
        }
        for (int i = 0; i < this.a.size(); i++) {
            f += ((MeasureBinding) this.a.get(i)).f();
        }
        return f / this.a.size();
    }

    public MeasureBinding g(int i) {
        return (MeasureBinding) this.a.get(i);
    }

    public int h() {
        return this.a.size();
    }

    public float i(ViewportMapper viewportMapper) {
        this.b = 0.0f;
        for (int i = 0; i < this.a.size(); i++) {
            this.b += ((MeasureBinding) this.a.get(i)).i(viewportMapper);
        }
        return this.b;
    }

    public Vec2 j(ViewportMapper viewportMapper, Vec2 vec2) {
        vec2.x = 0.0f;
        vec2.y = 0.0f;
        for (int i = 0; i < this.a.size(); i++) {
            Vec2 vec2L = ((MeasureBinding) this.a.get(i)).l(viewportMapper);
            vec2.x += vec2L.x;
            vec2.y += vec2L.y;
        }
        return vec2;
    }

    public void k(int i, MeasureBinding measureBinding) {
        this.a.set(i, measureBinding);
    }

    public String toString() {
        if (this.a.size() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (true) {
            ((MeasureBinding) this.a.get(i)).u(sb);
            i++;
            if (i >= this.a.size()) {
                return sb.toString();
            }
            sb.append(";");
        }
    }

    public ValueCurve(ValueCurve valueCurve, int i, int i2) {
        this.a = new ArrayList(i2);
        int i3 = 0;
        while (i < valueCurve.a.size() && i2 > i3) {
            i3++;
            this.a.add(new MeasureBinding((MeasureBinding) valueCurve.a.get(i)));
            i++;
        }
    }

    public ValueCurve(ValueCurve valueCurve, MeasureBinding measureBinding) {
        this.a = new ArrayList(valueCurve.a.size() + 1);
        for (int i = 0; i < valueCurve.a.size(); i++) {
            this.a.add(new MeasureBinding((MeasureBinding) valueCurve.a.get(i)));
        }
        this.a.add(new MeasureBinding(measureBinding));
    }

    public ValueCurve(ValueCurve valueCurve) {
        this.a = new ArrayList(valueCurve.a.size());
        for (int i = 0; i < valueCurve.a.size(); i++) {
            this.a.add(new MeasureBinding((MeasureBinding) valueCurve.a.get(i)));
        }
    }

    public ValueCurve(List list) {
        this.a = list;
    }
}
