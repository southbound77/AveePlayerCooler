package com.daaw;

import android.graphics.RectF;
import java.util.Random;

/* JADX INFO: renamed from: com.daaw.Ca, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0503Ca implements SpawnArea {
    public Random a = new Random();
    public float b = 0.0f;
    public float c = 1.0f;
    public C1665Nc1 d = new C1665Nc1(0.0f, 0.0f, 0.0f);
    public boolean useRandomVectorInstead = false;
    public boolean use3dVectorInstead = false;

    public C0503Ca() {
        setVectorAngle(270.0f);
    }

    @Override // com.daaw.PropertyConfigurable
    public void readProperties(PropertyGroup propertyGroup) {
        this.use3dVectorInstead = propertyGroup.getBool("use3dVectorInstead", this.use3dVectorInstead);
        this.useRandomVectorInstead = propertyGroup.getBool("useRandomVectorInstead", this.useRandomVectorInstead);
        setVectorAngle(propertyGroup.getFloat("vectorAngle", c()));
        setVectorAngleZ(propertyGroup.getFloat("vectorAngleZ", j()));
    }

    public float c() {
        return this.b;
    }

    public float j() {
        return this.c;
    }

    @Override // com.daaw.SpawnArea
    public void l(RectF rectF, C1665Nc1 c1665Nc1, C1665Nc1 c1665Nc12, boolean z) {
        float fNextFloat = this.a.nextFloat();
        float fNextFloat2 = this.a.nextFloat();
        c1665Nc1.a = rectF.left + (rectF.width() * fNextFloat);
        c1665Nc1.b = rectF.top + (rectF.height() * fNextFloat2);
        c1665Nc1.c = 0.0f;
        C1665Nc1 c1665Nc13 = this.d;
        c1665Nc12.c = c1665Nc13.c;
        if (this.use3dVectorInstead) {
            c1665Nc12.a = (fNextFloat * 2.0f) - 1.0f;
            c1665Nc12.b = (fNextFloat2 * 2.0f) - 1.0f;
        } else if (!this.useRandomVectorInstead) {
            c1665Nc12.a = c1665Nc13.a;
            c1665Nc12.b = c1665Nc13.b;
        } else {
            float fNextFloat3 = this.a.nextFloat();
            float fNextFloat4 = this.a.nextFloat();
            c1665Nc12.a = (fNextFloat3 * 2.0f) - 1.0f;
            c1665Nc12.b = (fNextFloat4 * 2.0f) - 1.0f;
        }
    }

    @Override // com.daaw.PropertyConfigurable
    public void q(PropertyGroup propertyGroup) {
        propertyGroup.putBool("use3dVectorInstead", this.use3dVectorInstead, "misc");
        propertyGroup.putBool("useRandomVectorInstead", this.useRandomVectorInstead, "misc");
        propertyGroup.putFloat("vectorAngle", c(), "misc", 0.0f, 360.0f);
        propertyGroup.putFloat("vectorAngleZ", j(), "misc", -1.0f, 1.0f);
    }

    public C0503Ca setVectorAngle(float f) {
        this.b = f;
        u();
        return this;
    }

    public C0503Ca setVectorAngleZ(float f) {
        this.c = f;
        u();
        return this;
    }

    public final void u() {
        Vec2 vec2H = Vec2.h(this.b);
        float fAbs = 1.0f - Math.abs(this.c);
        C1665Nc1 c1665Nc1 = new C1665Nc1(vec2H.x * fAbs, vec2H.y * fAbs, this.c);
        this.d = c1665Nc1;
        c1665Nc1.c();
    }
}
