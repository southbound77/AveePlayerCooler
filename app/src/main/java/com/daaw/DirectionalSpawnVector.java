package com.daaw;

import android.graphics.RectF;
import java.util.Random;

/* JADX INFO: renamed from: com.daaw.Da, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class DirectionalSpawnVector implements SpawnArea {
    public Random a = new Random();
    public float b = 0.0f;
    public float c = 1.0f;
    public Vec2 d = new Vec2(0.0f, 0.0f);
    public boolean useRandomVectorInstead = false;
    public boolean vectorRelativeToCenter = false;

    public DirectionalSpawnVector() {
        setVectorAngle(270.0f);
    }

    @Override // com.daaw.PropertyConfigurable
    public void readProperties(PropertyGroup propertyGroup) {
        this.vectorRelativeToCenter = propertyGroup.getBool("vectorRelativeToCenter", false);
        this.useRandomVectorInstead = propertyGroup.getBool("useRandomVectorInstead", false);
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
        float fNextFloat2 = this.a.nextFloat();
        c1665Nc1.a = rectF.left + (rectF.width() * fNextFloat);
        c1665Nc1.b = rectF.top + (rectF.height() * fNextFloat2);
        c1665Nc1.c = 0.0f;
        c1665Nc12.c = 0.0f;
        if (this.useRandomVectorInstead) {
            float fNextFloat3 = this.a.nextFloat();
            float fNextFloat4 = this.a.nextFloat();
            c1665Nc12.a = (fNextFloat3 * 2.0f) - 1.0f;
            c1665Nc12.b = (fNextFloat4 * 2.0f) - 1.0f;
        } else if (this.vectorRelativeToCenter) {
            Vec2.i(c1665Nc12, ((float) Math.toRadians(this.b)) + Vec2.j((fNextFloat * 2.0f) - 1.0f, (fNextFloat2 * 2.0f) - 1.0f));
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
        propertyGroup.putBool("vectorRelativeToCenter", this.vectorRelativeToCenter, "misc");
        propertyGroup.putBool("useRandomVectorInstead", this.useRandomVectorInstead, "misc");
        propertyGroup.putFloat("vectorAngle", c(), "misc", 0.0f, 360.0f);
        propertyGroup.putFloat("vectorAngleZ", j(), "misc", -1.0f, 1.0f);
    }

    public DirectionalSpawnVector setVectorAngle(float f) {
        this.b = f;
        this.d = Vec2.h(f);
        return this;
    }

    public DirectionalSpawnVector setVectorAngleZ(float f) {
        this.c = f;
        return this;
    }
}
