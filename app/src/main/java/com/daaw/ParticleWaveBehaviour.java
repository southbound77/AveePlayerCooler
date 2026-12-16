package com.daaw;

import java.util.Random;

/* JADX INFO: renamed from: com.daaw.Se, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class ParticleWaveBehaviour extends AbstractC3031a {
    public float D;
    public final Random f = new Random();
    public String g = null;
    public float lifetime = 1.5f;
    public float fadeInAndOutTime = 0.1f;
    public Vec2 gravity = new Vec2(0.0f, 0.0f);
    public boolean velocityAngle = true;
    public float[] colorFrom = {1.0f, 1.0f, 1.0f, 1.0f};
    public float[] colorTo = {1.0f, 1.0f, 1.0f, 1.0f};
    public float sideSineWaveFreq = 0.0f;
    public float sideSineWaveFreqRandom = 0.0f;
    public float sideSineWaveMag = 0.0f;
    public float sideSineWaveMagRandom = 0.0f;
    public float sizeAspectRatio = 1.0f;
    public float startSize = 4.0f;
    public float fadeInSize = 4.0f;
    public float endSize = 4.0f;
    public float endSizeRandom = 0.0f;
    public float endSizeZFactor = 0.0f;
    public float[] x = new float[4];
    public float[] y = new float[4];
    public float z = 0.1f;
    public float A = 0.1f;
    public float B = 0.1f;
    public float C = 0.1f;

    public ParticleWaveBehaviour() {
        setFadeInAndOutTime(0.1f);
    }

    public void A(float f) {
        this.sideSineWaveFreq = f;
    }

    public void B(float f) {
        this.sideSineWaveMag = f;
    }

    public void C(float f) {
        this.startSize = f;
    }

    @Override // com.daaw.AbstractC3031a, com.daaw.PropertyConfigurable
    public void readProperties(PropertyGroup propertyGroup) {
        super.readProperties(propertyGroup);
        this.colorFrom = propertyGroup.getFloatArray("ColorFrom", new float[]{1.0f, 1.0f, 1.0f, 1.0f});
        this.colorTo = propertyGroup.getFloatArray("ColorTo", new float[]{0.0f, 0.0f, 0.5f, 0.5f});
        this.lifetime = propertyGroup.getFloat("lifetime", 8.0f);
        setFadeInAndOutTime(propertyGroup.getFloat("fadeInAndOutTime", 0.1f));
        this.gravity = propertyGroup.getVec2("gravity", new Vec2(0.0f, 0.0f));
        this.velocityAngle = propertyGroup.getBool("velocityAngle", true);
        this.sizeAspectRatio = propertyGroup.getFloat("sizeAspectRatio", 1.0f);
        this.startSize = propertyGroup.getFloat("startSize", 0.0f);
        this.fadeInSize = propertyGroup.getFloat("fadeInSize", 4.0f);
        this.endSize = propertyGroup.getFloat("endSize", 4.0f);
        this.endSizeRandom = propertyGroup.getFloat("endSizeRandom", 10.0f);
        this.endSizeZFactor = propertyGroup.getFloat("endSizeZFactor", 0.0f);
        this.sideSineWaveFreq = propertyGroup.getFloat("sideSineWaveFreq", 0.0f);
        this.sideSineWaveFreqRandom = propertyGroup.getFloat("sideSineWaveFreqRandom", 0.0f);
        this.sideSineWaveMag = propertyGroup.getFloat("sideSineWaveMag", 0.0f);
        this.sideSineWaveMagRandom = propertyGroup.getFloat("sideSineWaveMagRandom", 0.0f);
    }

    @Override // com.daaw.ParticleCollider
    public boolean g(RenderContext renderContext, InterfaceC8213sX interfaceC8213sX, C1665Nc1 c1665Nc1, C1665Nc1 c1665Nc12) {
        C4117dt0 c4117dt0 = (C4117dt0) interfaceC8213sX;
        float fNextFloat = this.f.nextFloat();
        float f = 1.0f - fNextFloat;
        C1665Nc1 c1665Nc13 = new C1665Nc1(c1665Nc12.a * 0.2f, c1665Nc12.b * 0.2f, c1665Nc12.c * 0.02f);
        c1665Nc13.c();
        float f2 = this.endSizeRandom * fNextFloat;
        this.D = this.endSize + (this.endSizeZFactor * c1665Nc13.c);
        this.e = this.speed + (this.speedRandom * fNextFloat);
        c4117dt0.h(4);
        c4117dt0.i(0).g = this.sideSineWaveFreq + (this.sideSineWaveFreqRandom * f);
        c4117dt0.i(0).h = this.sideSineWaveMag + (this.sideSineWaveMagRandom * fNextFloat);
        c4117dt0.i(1).g = this.sideSineWaveFreq + (this.sideSineWaveFreqRandom * f);
        c4117dt0.i(1).h = this.sideSineWaveMag + (this.sideSineWaveMagRandom * fNextFloat);
        c4117dt0.i(2).g = this.sideSineWaveFreq + (this.sideSineWaveFreqRandom * f);
        c4117dt0.i(2).h = this.sideSineWaveMag + (this.sideSineWaveMagRandom * fNextFloat);
        c4117dt0.i(3).g = this.sideSineWaveFreq + (this.sideSineWaveFreqRandom * f);
        c4117dt0.i(3).h = this.sideSineWaveMag + (this.sideSineWaveMagRandom * fNextFloat);
        c4117dt0.i(0).a = 0.0f;
        c4117dt0.i(1).a = this.z;
        c4117dt0.i(2).a = this.A;
        c4117dt0.i(3).a = 1.0f;
        c4117dt0.i(0).e = this.velocityAngle;
        c4117dt0.i(1).e = this.velocityAngle;
        c4117dt0.i(2).e = this.velocityAngle;
        c4117dt0.i(3).e = this.velocityAngle;
        C4396et0 c4396et0I = c4117dt0.i(0);
        C4396et0 c4396et0I2 = c4117dt0.i(0);
        float f3 = this.startSize + f2;
        c4396et0I2.c = f3;
        c4396et0I.b = f3;
        C4396et0 c4396et0I3 = c4117dt0.i(1);
        C4396et0 c4396et0I4 = c4117dt0.i(1);
        float f4 = ((this.fadeInSize + f2) * this.B) + (this.D * this.z);
        c4396et0I4.c = f4;
        c4396et0I3.b = f4;
        C4396et0 c4396et0I5 = c4117dt0.i(2);
        C4396et0 c4396et0I6 = c4117dt0.i(2);
        float f5 = ((this.fadeInSize + f2) * this.C) + (this.D * this.A);
        c4396et0I6.c = f5;
        c4396et0I5.b = f5;
        C4396et0 c4396et0I7 = c4117dt0.i(3);
        C4396et0 c4396et0I8 = c4117dt0.i(3);
        float f6 = this.D + f2;
        c4396et0I8.c = f6;
        c4396et0I7.b = f6;
        c4117dt0.i(0).b = c4117dt0.i(0).c * this.sizeAspectRatio;
        c4117dt0.i(1).b = c4117dt0.i(1).c * this.sizeAspectRatio;
        c4117dt0.i(2).b = c4117dt0.i(2).c * this.sizeAspectRatio;
        c4117dt0.i(3).b = c4117dt0.i(3).c * this.sizeAspectRatio;
        AbstractC0405Bb1.r(this.colorFrom, this.colorTo, this.x, fNextFloat);
        ColorUtils.j(this.x, this.y);
        c4117dt0.i(0).c(0);
        c4117dt0.i(1).d(this.y);
        c4117dt0.i(2).d(this.y);
        c4117dt0.i(3).c(0);
        C1665Nc1 c1665Nc14 = c4117dt0.o;
        c1665Nc14.a = c1665Nc1.a;
        c1665Nc14.b = c1665Nc1.b;
        c1665Nc14.c = c1665Nc1.c;
        C1665Nc1 c1665Nc15 = c4117dt0.l;
        float f7 = c1665Nc13.a;
        float f8 = this.e;
        c1665Nc15.a = f7 * f8;
        c1665Nc15.b = c1665Nc13.b * f8;
        c1665Nc15.c = c1665Nc13.c * f8;
        c4117dt0.n = this.gravity;
        c4117dt0.a = AbstractC0405Bb1.F();
        c4117dt0.b = 0.0f;
        c4117dt0.e = 0.0f;
        c4117dt0.f = 0.0f;
        c4117dt0.g = this.lifetime;
        c4117dt0.i = false;
        c4117dt0.h = false;
        c4117dt0.j = null;
        c4117dt0.j(true);
        return true;
    }

    @Override // com.daaw.ParticleCollider
    public InterfaceC8213sX h() {
        return new C4117dt0();
    }

    @Override // com.daaw.AbstractC3031a, com.daaw.PropertyConfigurable
    public void q(PropertyGroup propertyGroup) {
        super.q(propertyGroup);
        propertyGroup.K("ColorFrom", this.colorFrom, "appearance");
        propertyGroup.K("ColorTo", this.colorTo, "appearance");
        propertyGroup.putFloat("lifetime", this.lifetime, "behaviour", 0.1f, 10.0f);
        propertyGroup.putFloat("fadeInAndOutTime", this.fadeInAndOutTime, "appearance", 0.0f, 0.5f);
        propertyGroup.putVec2("gravity", this.gravity, "behaviour", -300.0f, 300.0f);
        propertyGroup.putBool("velocityAngle", this.velocityAngle, "appearance");
        propertyGroup.putFloat("sizeAspectRatio", this.sizeAspectRatio, "appearance", 0.1f, 10.0f);
        propertyGroup.putFloat("startSize", this.startSize, "appearance", 0.0f, 20.0f);
        propertyGroup.putFloat("fadeInSize", this.fadeInSize, "appearance", 0.0f, 20.0f);
        propertyGroup.putFloat("endSize", this.endSize, "appearance", 0.0f, 20.0f);
        propertyGroup.putFloat("endSizeRandom", this.endSizeRandom, "appearance", 0.0f, 20.0f);
        propertyGroup.putFloat("endSizeZFactor", this.endSizeZFactor, "appearance", 0.0f, 40.0f);
        propertyGroup.putFloat("sideSineWaveFreq", this.sideSineWaveFreq, "waveBehaviour", 0.0f, 10.0f);
        propertyGroup.putFloat("sideSineWaveFreqRandom", this.sideSineWaveFreqRandom, "waveBehaviour", -10.0f, 10.0f);
        propertyGroup.putFloat("sideSineWaveMag", this.sideSineWaveMag, "waveBehaviour", 0.0f, 10.0f);
        propertyGroup.putFloat("sideSineWaveMagRandom", this.sideSineWaveMagRandom, "waveBehaviour", -10.0f, 10.0f);
    }

    public void t(int i) {
        ColorUtils.p(this.colorFrom, i);
    }

    public void u(int i) {
        ColorUtils.p(this.colorTo, i);
    }

    public void v(float f) {
        this.endSize = f;
    }

    public void w(float f) {
        this.endSizeRandom = f;
    }

    public void setFadeInAndOutTime(float f) {
        float fMin = Math.min(Math.max(0.0f, f), 0.5f);
        this.fadeInAndOutTime = fMin;
        this.z = fMin;
        float f2 = 1.0f - fMin;
        this.A = f2;
        this.B = 1.0f - fMin;
        this.C = 1.0f - f2;
    }

    public void y(float f) {
        this.fadeInSize = f;
    }

    public void z(float f) {
        this.lifetime = f;
    }
}
