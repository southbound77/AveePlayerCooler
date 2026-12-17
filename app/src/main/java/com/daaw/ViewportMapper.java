package com.daaw;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.daaw.kk0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class ViewportMapper {
    public RenderTarget a;
    public ViewportSize b = new ViewportSize();
    public List c = new ArrayList();

    public ViewportMapper(RenderTarget renderTarget) {
        this.a = renderTarget;
    }

    public void a(AudioSampleSource audioSampleSource) {
        this.c.add(new WeakReference(audioSampleSource));
    }

    public AudioSampleSource b(int i) {
        if (i < 0 || i >= this.c.size()) {
            return null;
        }
        return (AudioSampleSource) ((WeakReference) this.c.get(i)).get();
    }

    public float c(float f, boolean z, float f2, float f3) {
        return (!z || f3 >= f2) ? f * f2 : f * f3;
    }

    public float d(float f, boolean z, float f2, float f3) {
        return (!z || f2 >= f3) ? f * f3 : f * f2;
    }

    public float e(float f) {
        return f(f, true);
    }

    public float f(float f, boolean z) {
        return f * ((!z || this.a.a() >= this.a.f()) ? this.a.f() : this.a.a());
    }

    public float g(float f, boolean z) {
        return f * ((!z || this.a.f() >= this.a.a()) ? this.a.a() : this.a.f());
    }

    public float h(float f) {
        return f * (this.a.a() < this.a.f() ? this.a.a() : this.a.f());
    }

    public float i(int i) {
        if (i == 1) {
            return this.a.f() * 0.0f;
        }
        if (i == 2) {
            return this.a.f() * 0.5f;
        }
        if (i != 3) {
            return 0.0f;
        }
        return this.a.f() * 1.0f;
    }

    public float j(int i) {
        if (i == 1) {
            return this.a.a() * 0.0f;
        }
        if (i == 2) {
            return this.a.a() * 0.5f;
        }
        if (i != 3) {
            return 0.0f;
        }
        return this.a.a() * 1.0f;
    }

    public float k(float f, boolean z) {
        return f * ((!z || this.a.a() >= this.a.f()) ? this.a.f() : this.a.a());
    }

    public float l(float f, boolean z) {
        return f * ((!z || this.a.f() >= this.a.a()) ? this.a.a() : this.a.f());
    }

    public String m(String str) {
        String strD = this.a.b().b().d(str);
        if (strD != null) {
            return strD;
        }
        AbstractC0441Bk1.c("result null, " + str);
        return str;
    }

    public Vec2 n(String str, Vec2 vec2, Vec2 vec22) {
        Vec2 vec2A = this.a.b().b().a(str, vec2, vec22, this.b, this.a);
        if (vec2A != null) {
            return vec2A;
        }
        AbstractC0441Bk1.c("result null, " + str);
        return new Vec2(0.0f, 0.0f);
    }

    public void o() {
        this.c.clear();
    }

    public void p(float f) {
        this.b.width = f;
    }

    public void q(float f) {
        this.b.height = f;
    }
}
