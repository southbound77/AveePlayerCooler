package com.daaw;

import android.graphics.RectF;
import java.util.Random;

/* JADX INFO: renamed from: com.daaw.Aa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0295Aa implements SpawnArea {
    public Random a = new Random();
    public float b = 0.0f;
    public float c = 1.0f;
    public Vec2 d = new Vec2(0.0f, 0.0f);
    public boolean useRandomVectorInstead = true;
    public boolean f = false;

    public C0295Aa() {
        setVectorAngle(270.0f);
    }

    @Override // com.daaw.PropertyConfigurable
    public void readProperties(PropertyGroup propertyGroup) {
        setVerticalOrientation(propertyGroup.getBool("verticalOrientation", false));
        this.useRandomVectorInstead = propertyGroup.getBool("useRandomVectorInstead", true);
        setVectorAngle(propertyGroup.getFloat("vectorAngle", 270.0f));
        setVectorAngleZ(propertyGroup.getFloat("vectorAngleZ", 1.0f));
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
        c1665Nc12.c = 0.0f;
        if (this.f) {
            c1665Nc1.a = rectF.centerX();
            c1665Nc1.b = rectF.top + (rectF.height() * fNextFloat);
            c1665Nc1.c = 0.0f;
        } else {
            c1665Nc1.a = rectF.left + (rectF.width() * fNextFloat);
            c1665Nc1.b = rectF.centerY();
            c1665Nc1.c = 0.0f;
        }
        if (this.useRandomVectorInstead) {
            float fNextFloat2 = this.a.nextFloat();
            float fNextFloat3 = this.a.nextFloat();
            c1665Nc12.a = (fNextFloat2 * 2.0f) - 1.0f;
            c1665Nc12.b = (fNextFloat3 * 2.0f) - 1.0f;
        } else {
            Vec2 vec2 = this.d;
            c1665Nc12.a = vec2.x;
            c1665Nc12.b = vec2.y;
        }
        if (z) {
            float fAbs = 1.0f - Math.abs(this.c);
            c1665Nc12.a *= fAbs;
            c1665Nc12.b *= fAbs;
            c1665Nc12.c = this.c;
            c1665Nc12.c();
        }
    }

    @Override // com.daaw.PropertyConfigurable
    public void q(PropertyGroup propertyGroup) {
        propertyGroup.putBool("verticalOrientation", s(), "misc");
        propertyGroup.putBool("useRandomVectorInstead", this.useRandomVectorInstead, "misc");
        propertyGroup.putFloat("vectorAngle", c(), "misc", 0.0f, 360.0f);
        propertyGroup.putFloat("vectorAngleZ", j(), "misc", -1.0f, 1.0f);
    }

    public boolean s() {
        return this.f;
    }

    public C0295Aa setVectorAngle(float f) {
        this.b = f;
        this.d = Vec2.h(f);
        return this;
    }

    public C0295Aa setVectorAngleZ(float f) {
        this.c = f;
        return this;
    }

    public C0295Aa setVerticalOrientation(boolean z) {
        this.f = z;
        return this;
    }
}
