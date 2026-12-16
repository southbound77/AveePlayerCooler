package com.daaw;

import android.content.Context;
import android.graphics.RectF;
import android.graphics.Typeface;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.daaw.a21, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class TextElement extends VisualElement {
    public static final String[] O = {"internal_0:" + RDrawable.font0, "internal_1:" + RDrawable.font1, "internal_2:" + RDrawable.font2, "internal_3:" + RDrawable.font3, "internal_4:" + RDrawable.font_akshar, "internal_5:" + RDrawable.font_hibana, "internal_6:" + RDrawable.font_russo, "internal_7:" + RDrawable.font_space, "internal_8:" + RDrawable.font_valden};
    public static Map P = new a();
    public SpriteFont G;
    public String text;
    public int fontSize;
    public int color;
    public String K;
    public int L;
    public final Matrix4 M;
    public Action3 N;

    /* JADX INFO: renamed from: com.daaw.a21$a */
    public static class a extends HashMap {
        public a() {
            put("internal_0", "fonts/greatvibes-regular.otf");
            put("internal_1", "fonts/notomono-regular.ttf");
            put("internal_2", "fonts/orbitron-medium.otf");
            put("internal_3", "fonts/orkney-light.otf");
            put("internal_4", "fonts/Akshar-Medium.ttf");
            put("internal_5", "fonts/Hibana-SubMedium.otf");
            put("internal_6", "fonts/Russo_One.ttf");
            put("internal_7", "fonts/Space-Fray.ttf");
            put("internal_8", "fonts/Valden.otf");
        }
    }

    /* JADX INFO: renamed from: com.daaw.a21$b */
    public class b implements Action3 {
        public b() {
        }

        @Override // com.daaw.Action3
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void invoke(Object _p0, Object _p1, Object _p2) {
        RenderContext renderContext = (RenderContext) _p0;
        GlShader glShader = (GlShader) _p1;
        RenderPass renderPass = (RenderPass) _p2;
            glShader.E("u_projView", false, TextElement.this.M.a());
        }
    }

    public TextElement() {
        super(0, 0.5f, 0.5f);
        this.text = "{ArtistOrTitle}";
        this.fontSize = 30;
        this.color = -1;
        this.K = "";
        this.L = 500;
        this.M = new Matrix4();
        this.N = new b();
    }

    @Override // com.daaw.VisualElement
    public void render(RenderContext renderContext, GlFramebufferBase glFramebufferBase) {
        super.render(renderContext, glFramebufferBase);
        SpriteFont spriteFont = this.G;
        if (spriteFont == null || !spriteFont.f()) {
            return;
        }
        String strM = renderContext.u.b.m(this.text);
        new SizeI(0, 0);
        SizeI textSize = renderContext.u.w().b(this.G, strM);
        RectF rectFO = computeBoundsWithSize(renderContext.u.b, textSize);
        float fS = getCurrentRotation(renderContext.b().a());
        float f = rectFO.left + (textSize.width * 0.5f);
        float f2 = rectFO.top - (textSize.height * 0.5f);
        Vec2 vec2Z = Z(rectFO);
        applyRotation(renderContext, this.M, f, f2, fS);
        renderContext.u.w().a(renderContext, this.G, new C1665Nc1(rectFO.left + vec2Z.x, rectFO.top + vec2Z.y, 0.0f), strM, this.color, 0, false, 0, 0, 0, 0, new RenderPass(getBlendMode(), this.G.c(), renderContext.u.u(), this.N));
        e0(renderContext, rectFO);
    }

    public String Y() {
        return this.K;
    }

    public Vec2 Z(RectF rectF) {
        return new Vec2(0.0f, 0.0f);
    }

    public void a0(float f, float f2) {
        float[] fArr = {1.0f, 1.0f, 1.0f, 1.0f};
        ColorUtils.q(fArr, this.color);
        fArr[2] = Math.max(f2, fArr[2]);
        fArr[3] = Math.max(f, fArr[3]);
        setColor(ColorUtils.m(fArr));
    }

    public void b0(int i) {
        this.fontSize = Math.max(i, this.fontSize);
    }

    public void c0(PropertyGroup propertyGroup) {
        setTypeFace(propertyGroup.x("typeFace", Y()));
    }

    public void d0(PropertyGroup propertyGroup) {
        propertyGroup.putAssetPath("typeFace", Y(), "appearance", O);
    }

    public void setColor(int i) {
        this.color = i;
    }

    public void setTypeFace(String str) {
        if (AbstractC0405Bb1.h(this.K, str)) {
            return;
        }
        this.K = str;
        invalidateResources();
    }

    @Override // com.daaw.VisualElement
    public String getTypeName() {
        return "Text";
    }

    public void setFontSize(int i) {
        if (this.fontSize == i) {
            return;
        }
        this.fontSize = Math.min(500, i);
        invalidateResources();
    }

    public void setText(String str) {
        this.text = str;
    }

    @Override // com.daaw.VisualElement
    public void readProperties(PropertyGroup propertyGroup) {
        super.readProperties(propertyGroup);
        super.readRotationProps(propertyGroup);
        setText(propertyGroup.x("text", "{ArtistOrTitle}"));
        setColor(propertyGroup.getInt("color", -1));
        setFontSize(propertyGroup.getInt("fontSize", 30));
        setTypeFace(propertyGroup.x("typeFace", ""));
    }

    @Override // com.daaw.VisualElement
    public boolean onLoadResources(RenderContext renderContext) {
        Context contextI;
        int iMin = Math.min((int) renderContext.b().a().h(this.fontSize * 0.14f * 0.01f), this.L);
        Typeface typefaceCreateFromAsset = Typeface.DEFAULT;
        if (!"".equals(this.K) && P.containsKey(this.K) && (contextI = com.daaw.avee.a.i()) != null) {
            try {
                typefaceCreateFromAsset = Typeface.createFromAsset(contextI.getAssets(), (String) P.get(this.K));
            } catch (Exception unused) {
                typefaceCreateFromAsset = Typeface.DEFAULT;
            }
        }
        SpriteFont spriteFont = this.G;
        if (spriteFont != null) {
            spriteFont.a();
        }
        this.G = new SpriteFont(typefaceCreateFromAsset, iMin, CharRange.c(), CharRange.l(), CharRange.f(), CharRange.g(), CharRange.e(), CharRange.k(), CharRange.h(), CharRange.b(), CharRange.i(), CharRange.j());
        return super.onLoadResources(renderContext);
    }

    @Override // com.daaw.VisualElement
    public void onRelease(RenderContext renderContext) {
        super.onRelease(renderContext);
        SpriteFont spriteFont = this.G;
        if (spriteFont != null) {
            spriteFont.a();
        }
        this.G = null;
    }

    @Override // com.daaw.VisualElement
    public void writeProperties(PropertyGroup propertyGroup, ErrorReporter errorReporter) {
        super.writeProperties(propertyGroup, errorReporter);
        super.writeRotationProps(propertyGroup);
        propertyGroup.setName(getString(RString2.title_text));
        propertyGroup.putText("text", this.text, "appearance");
        propertyGroup.V("color", this.color, "appearance");
        propertyGroup.putIntRange("fontSize", this.fontSize, "appearance", 8, 100);
        d0(propertyGroup);
    }

    public void e0(RenderContext renderContext, RectF rectF) {
    }
}
