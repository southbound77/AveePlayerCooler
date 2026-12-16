package com.daaw;

import com.daaw.SpriteFont;

/* JADX INFO: loaded from: classes.dex */
public class TextRenderer {
    public SpriteBatch a;

    public TextRenderer(SpriteBatch spriteBatch) {
        this.a = spriteBatch;
    }

    public void a(RenderContext renderContext, SpriteFont spriteFont, C1665Nc1 c1665Nc1, String str, int i, int i2, boolean z, int i3, int i4, int i5, int i6, RenderPass renderPass) {
        Vec2 vec2;
        Vec2 vec22;
        SpriteFont spriteFont2 = spriteFont;
        int length = str.length();
        float f = c1665Nc1.a;
        float f2 = c1665Nc1.b;
        float f3 = i3 + i5;
        float f4 = i4 + i6;
        Vec2 vec23 = new Vec2(0.0f, 0.0f);
        Vec2 vec24 = new Vec2(0.0f, 0.0f);
        char c = '\n';
        if (!z) {
            float fB = f2;
            float f5 = f;
            int i7 = i2;
            while (i7 < length) {
                char cCharAt = str.charAt(i7);
                if (cCharAt == c) {
                    fB += spriteFont2.b();
                    f5 = f;
                } else {
                    SpriteFont.a aVarD = spriteFont2.d(cCharAt);
                    vec23.x = aVarD.a / spriteFont2.h().x;
                    vec23.y = aVarD.b / spriteFont2.h().y;
                    vec24.x = (aVarD.a + aVarD.c) / spriteFont2.h().x;
                    vec24.y = (aVarD.b + aVarD.d) / spriteFont2.h().y;
                    Vec2 vec25 = vec23;
                    SpriteBatch spriteBatch = this.a;
                    float f6 = aVarD.e + f5;
                    float f7 = aVarD.f + fB;
                    float f8 = aVarD.d;
                    Vec2 vec26 = vec24;
                    spriteBatch.n(renderContext, f6, f7 - f8, 1.0f, aVarD.c, f8, i, vec25, vec26, renderPass, false);
                    vec23 = vec25;
                    vec24 = vec26;
                    f5 += aVarD.g;
                }
                i7++;
                c = '\n';
            }
            return;
        }
        float f9 = f;
        float fB2 = f2;
        int i8 = i2;
        while (i8 < length) {
            char cCharAt2 = str.charAt(i8);
            if (cCharAt2 == c) {
                fB2 += spriteFont2.b();
                vec2 = vec23;
                vec22 = vec24;
            } else {
                SpriteFont.a aVarD2 = spriteFont2.d(cCharAt2);
                float f10 = i3 - f9;
                float f11 = i4 - fB2;
                float f12 = aVarD2.c;
                float f13 = (f12 + f9) - f3;
                float f14 = aVarD2.d;
                float f15 = (f14 + fB2) - f4;
                if (f10 < 0.0f) {
                    f10 = 0.0f;
                }
                if (f11 < 0.0f) {
                    f11 = 0.0f;
                }
                if (f13 < 0.0f) {
                    f13 = 0.0f;
                }
                if (f15 < 0.0f) {
                    f15 = 0.0f;
                }
                if (f10 > f12 || f13 > f12 || f11 > f14 || f15 > f14) {
                    vec2 = vec23;
                    vec22 = vec24;
                    f9 += aVarD2.g;
                } else {
                    float f16 = f9 + f10;
                    float f17 = f10;
                    float f18 = fB2 + f11;
                    float f19 = aVarD2.a + f17;
                    float f20 = aVarD2.b + f11;
                    float f21 = f12 - f13;
                    float f22 = f14 - f15;
                    vec23.x = f19 / spriteFont.h().x;
                    vec23.y = f20 / spriteFont.h().y;
                    vec24.x = (f19 + f21) / spriteFont.h().x;
                    vec24.y = (f20 + f22) / spriteFont.h().y;
                    vec2 = vec23;
                    vec22 = vec24;
                    this.a.n(renderContext, f16, f18, 1.0f, f21, f22, i, vec2, vec22, renderPass, false);
                    f9 = f16 + aVarD2.g;
                }
            }
            i8++;
            spriteFont2 = spriteFont;
            vec23 = vec2;
            vec24 = vec22;
            c = '\n';
        }
    }

    public SizeI b(SpriteFont spriteFont, String str) {
        float f = 0.0f;
        for (int i = 0; i < str.length(); i++) {
            f += spriteFont.d(str.charAt(i)).g;
        }
        return new SizeI((int) f, (int) spriteFont.b());
    }
}
