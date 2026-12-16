package com.daaw;

import android.graphics.RectF;
import com.daaw.ResourceLoader;

/* JADX INFO: renamed from: com.daaw.ft0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class ParticlesElement extends VisualElement {
    public static final String[] r0 = {"internalres:particle_blur01", "internalres:particle_circle_blur4", "internalres:particle_circle_w_a_64", "internalres:particle_sharp", "composition:0"};
    public static final String[] s0 = {"internalres:particle_blur01", "internalres:particle_circle_blur4", "internalres:particle_circle_w_a_64", "internalres:particle_sharp", "internalres:snowflake", "internalres:year2018", "composition:0"};
    public int G;
    public InterfaceC8213sX[] H;
    public float I;
    public SpawnArea J;
    public float spawnTime;
    public ParticleCollider L;
    public int color;
    public float particleScale;
    public float O;
    public MeasureBinding P;
    public MeasureBinding Q;
    public boolean mirrorY;
    public boolean mirrorX;
    public MotionCurve T;
    public float perspectiveDepth;
    public float perspectiveFov;
    public GlTextureRegion W;
    public C1665Nc1 X;
    public C1665Nc1 Y;
    public Vec2 Z;
    public Vec2 a0;
    public Vec2 b0;
    public Vec2 c0;
    public Vec2 d0;
    public float[] e0;
    public final float[] f0;
    public float g0;
    public float h0;
    public final float i0;
    public ResourceLoader j0;
    public final Matrix4 k0;
    public float nearCameraFadeOutDistance;
    public Action3 m0;
    public HQ n0;
    public HQ o0;
    public HQ p0;
    public HQ q0;

    /* JADX INFO: renamed from: com.daaw.ft0$a */
    public class a implements ResourceLoader.b {
        public a() {
        }

        @Override // com.daaw.C9264wF.b
        public void a() {
            ParticlesElement.this.resetLoadState();
        }
    }

    /* JADX INFO: renamed from: com.daaw.ft0$b */
    public class b implements Action3 {
        public b() {
        }

        @Override // com.daaw.Action3
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void invoke(Object _p0, Object _p1, Object _p2) {
        RenderContext renderContext = (RenderContext) _p0;
        GlShader glShader = (GlShader) _p1;
        RenderPass renderPass = (RenderPass) _p2;
            glShader.E("u_projView", false, ParticlesElement.this.k0.a());
        }
    }

    /* JADX INFO: renamed from: com.daaw.ft0$c */
    public class c implements HQ {
        public final /* synthetic */ RectF a;
        public final /* synthetic */ RenderContext b;
        public final /* synthetic */ float c;
        public final /* synthetic */ float d;
        public final /* synthetic */ float e;
        public final /* synthetic */ float f;
        public final /* synthetic */ Vec2 g;
        public final /* synthetic */ float h;

        public c(RectF rectF, RenderContext renderContext, float f, float f2, float f3, float f4, Vec2 vec2, float f5) {
            this.a = rectF;
            this.b = renderContext;
            this.c = f;
            this.d = f2;
            this.e = f3;
            this.f = f4;
            this.g = vec2;
            this.h = f5;
        }

        @Override // com.daaw.HQ
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean j(Object _p0, Object _p1, Object _p2) {
        Integer num = (Integer) _p0;
        float[] fArr = (float[]) _p1;
        int[] iArr = (int[]) _p2;
            float fR;
            if (!ParticlesElement.this.H[num.intValue()].e()) {
                return Boolean.FALSE;
            }
            if (ParticlesElement.this.T != null) {
                C1665Nc1 position = ParticlesElement.this.H[num.intValue()].getPosition();
                fR = ParticlesElement.this.T.r(position.a - this.a.centerX(), position.b - this.a.centerY(), ParticlesElement.this.b0);
            } else {
                fR = 0.0f;
            }
            if (!ParticlesElement.this.H[num.intValue()].d(this.b.E(), this.c, ParticlesElement.this.Z, ParticlesElement.this.a0, this.d, this.e, ParticlesElement.this.b0, fR, this.f, this.g, ParticlesElement.this.k0, this.h)) {
                return Boolean.FALSE;
            }
            if (!this.b.L(ParticlesElement.this.Z, Math.max(ParticlesElement.this.a0.x, ParticlesElement.this.a0.y))) {
                ParticlesElement.this.H[num.intValue()].setVisible(false);
                return Boolean.FALSE;
            }
            ParticlesElement.this.H[num.intValue()].setVisible(true);
            ParticlesElement.this.H[num.intValue()].f(this.b.E());
            ColorUtils.d(ParticlesElement.this.e0, ParticlesElement.this.H[num.intValue()].a(), ParticlesElement.this.f0);
            iArr[0] = ColorUtils.g(ParticlesElement.this.e0, 0);
            C1665Nc1 position2 = ParticlesElement.this.H[num.intValue()].getPosition();
            ParticlesElement particlesElement = ParticlesElement.this;
            particlesElement.k0(particlesElement.H[num.intValue()], position2.a, position2.b, position2.c, ParticlesElement.this.H[num.intValue()].g(), fArr);
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: com.daaw.ft0$d */
    public class d implements HQ {
        public d() {
        }

        @Override // com.daaw.HQ
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean j(Object _p0, Object _p1, Object _p2) {
        Integer num = (Integer) _p0;
        float[] fArr = (float[]) _p1;
        float[] fArr2 = (float[]) _p2;
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: renamed from: com.daaw.ft0$e */
    public class e implements HQ {
        public e() {
        }

        @Override // com.daaw.HQ
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean j(Object _p0, Object _p1, Object _p2) {
        Integer num = (Integer) _p0;
        float[] fArr = (float[]) _p1;
        int[] iArr = (int[]) _p2;
            C1665Nc1 position = ParticlesElement.this.H[num.intValue()].getPosition();
            ParticlesElement particlesElement = ParticlesElement.this;
            InterfaceC8213sX interfaceC8213sX = particlesElement.H[num.intValue()];
            ParticlesElement particlesElement2 = ParticlesElement.this;
            float f = particlesElement2.g0;
            particlesElement.k0(interfaceC8213sX, f + (f - position.a), position.b, position.c, -particlesElement2.H[num.intValue()].g(), fArr);
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: com.daaw.ft0$f */
    public class f implements HQ {
        public f() {
        }

        @Override // com.daaw.HQ
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean j(Object _p0, Object _p1, Object _p2) {
        Integer num = (Integer) _p0;
        float[] fArr = (float[]) _p1;
        int[] iArr = (int[]) _p2;
            C1665Nc1 position = ParticlesElement.this.H[num.intValue()].getPosition();
            ParticlesElement particlesElement = ParticlesElement.this;
            InterfaceC8213sX interfaceC8213sX = particlesElement.H[num.intValue()];
            float f = position.a;
            ParticlesElement particlesElement2 = ParticlesElement.this;
            float f2 = particlesElement2.h0;
            particlesElement.k0(interfaceC8213sX, f, f2 + (f2 - position.b), position.c, -particlesElement2.H[num.intValue()].g(), fArr);
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: com.daaw.ft0$g */
    public class g implements HQ {
        public g() {
        }

        @Override // com.daaw.HQ
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean j(Object _p0, Object _p1, Object _p2) {
        Integer num = (Integer) _p0;
        float[] fArr = (float[]) _p1;
        int[] iArr = (int[]) _p2;
            C1665Nc1 position = ParticlesElement.this.H[num.intValue()].getPosition();
            ParticlesElement particlesElement = ParticlesElement.this;
            InterfaceC8213sX interfaceC8213sX = particlesElement.H[num.intValue()];
            ParticlesElement particlesElement2 = ParticlesElement.this;
            float f = particlesElement2.g0;
            float f2 = f + (f - position.a);
            float f3 = particlesElement2.h0;
            particlesElement.k0(interfaceC8213sX, f2, f3 + (f3 - position.b), position.c, -particlesElement2.H[num.intValue()].g(), fArr);
            return Boolean.TRUE;
        }
    }

    public ParticlesElement() {
        super(2, 0.5f, 0.5f);
        this.G = 0;
        this.H = new InterfaceC8213sX[0];
        this.I = 0.0f;
        this.J = null;
        this.spawnTime = 0.03f;
        this.L = null;
        this.color = -1;
        this.particleScale = 1.0f;
        this.O = 1.0f;
        this.P = MeasureBinding.a();
        this.Q = MeasureBinding.a();
        this.mirrorY = false;
        this.mirrorX = false;
        this.T = null;
        this.perspectiveDepth = 0.0f;
        this.perspectiveFov = 90.0f;
        this.W = null;
        this.X = new C1665Nc1(0.0f, 0.0f, 0.0f);
        this.Y = new C1665Nc1(0.0f, 0.0f, 0.0f);
        this.Z = new Vec2(0.0f, 0.0f);
        this.a0 = new Vec2(0.0f, 0.0f);
        this.b0 = new Vec2(0.0f, 0.0f);
        this.c0 = new Vec2(0.0f, 0.0f);
        this.d0 = new Vec2(0.0f, 0.0f);
        this.e0 = new float[4];
        this.f0 = new float[4];
        this.i0 = 6.2831855f;
        this.k0 = new Matrix4();
        this.nearCameraFadeOutDistance = 40.0f;
        this.m0 = new b();
        this.n0 = new d();
        this.o0 = new e();
        this.p0 = new f();
        this.q0 = new g();
        this.j0 = new ResourceLoader(new a(), null, null, null);
        String[] strArr = r0;
        setCustomImage(strArr[0]);
        e0(new ParticleWaveBehaviour());
        setBlendMode(2);
        setScale(0.5f, 0.5f);
        setCountLimit(1500);
        t0(0.02f);
        l0(new DirectionalSpawnVector().setVectorAngleZ(1.0f));
        setBlendMode(2);
        n0(new MeasureBinding("Beat", 1.5f));
        s0(2.0f);
        setCustomImage(strArr[1]);
        setPerspectiveDepth(900.0f);
        setPerspectiveFov(150.0f);
        ParticleWaveBehaviour particleWaveBehaviourJ0 = j0();
        particleWaveBehaviourJ0.A(0.5f);
        particleWaveBehaviourJ0.B(0.25f);
        particleWaveBehaviourJ0.t(-1);
        particleWaveBehaviourJ0.u(-2139062144);
        particleWaveBehaviourJ0.z(8.0f);
        particleWaveBehaviourJ0.setFadeInAndOutTime(0.1f);
        particleWaveBehaviourJ0.C(0.0f);
        particleWaveBehaviourJ0.y(4.0f);
        particleWaveBehaviourJ0.v(4.0f);
        particleWaveBehaviourJ0.w(10.0f);
        particleWaveBehaviourJ0.c(100.0f);
        particleWaveBehaviourJ0.j(60.0f);
        particleWaveBehaviourJ0.s(0.0f);
    }

    @Override // com.daaw.VisualElement
    public void render(RenderContext renderContext, GlFramebufferBase glFramebufferBase) {
        Vec2 vec2;
        Action3 action3;
        float f2;
        float fWidth;
        float fHeight;
        Vec2 vec22;
        RenderContext renderContext2;
        super.render(renderContext, glFramebufferBase);
        this.j0.u(renderContext, glFramebufferBase);
        if (this.H.length != this.G) {
            return;
        }
        RectF rectFN = computeBounds(renderContext.u.b);
        Vec2 vec23 = new Vec2(0.0f, 0.0f);
        Vec2 vec24 = new Vec2(0.0f, 0.0f);
        float f3 = this.perspectiveDepth;
        if (f3 > 1.0f) {
            Action3 action32 = this.m0;
            renderContext.s(this.k0, vec23, glFramebufferBase, this.perspectiveFov, 0.01f, f3 - (-20.0f), -0.5f, -0.5f, -10.0f);
            vec2 = vec23;
            fWidth = rectFN.width() / vec2.x;
            fHeight = rectFN.height() / vec2.y;
            action3 = action32;
            f2 = -f3;
        } else {
            vec2 = vec23;
            action3 = null;
            f2 = 0.0f;
            fWidth = 1.0f;
            fHeight = 1.0f;
        }
        this.I += renderContext.E();
        if (this.L == null || this.J == null) {
            return;
        }
        float fMax = Math.max(0.01f, this.spawnTime);
        this.spawnTime = fMax;
        float f4 = this.I;
        this.I = Math.min(fMax * f4 * 100.0f, f4);
        while (true) {
            float f5 = this.I;
            float f6 = this.spawnTime;
            if (f5 <= f6) {
                break;
            }
            this.I = f5 - f6;
            int iG0 = g0();
            if (iG0 < 0 || iG0 >= this.H.length) {
                vec22 = vec24;
            } else {
                this.J.l(rectFN, this.X, this.Y, this.perspectiveDepth > 1.0f);
                if (this.perspectiveDepth > 1.0f) {
                    renderContext2 = renderContext;
                    vec22 = vec24;
                    renderContext2.t(vec22, f2, glFramebufferBase, vec2.x / vec2.y, this.perspectiveFov);
                    float fWidth2 = (vec22.x * 2.0f) / rectFN.width();
                    float fHeight2 = (vec22.y * 2.0f) / rectFN.height();
                    C1665Nc1 c1665Nc1 = this.X;
                    c1665Nc1.a = ((c1665Nc1.a - rectFN.centerX()) * fWidth2 * fWidth) + rectFN.centerX();
                    C1665Nc1 c1665Nc12 = this.X;
                    c1665Nc12.b = ((c1665Nc12.b - rectFN.centerY()) * fHeight2 * fHeight) + rectFN.centerY();
                } else {
                    renderContext2 = renderContext;
                    vec22 = vec24;
                    this.Y.c = 0.0f;
                }
                ParticleCollider particleCollider = this.L;
                InterfaceC8213sX interfaceC8213sX = this.H[iG0];
                C1665Nc1 c1665Nc13 = this.X;
                particleCollider.g(renderContext2, interfaceC8213sX, new C1665Nc1(c1665Nc13.a, c1665Nc13.b, f2), this.Y);
            }
            vec24 = vec22;
        }
        TextureRegion iwM = this.j0.m(renderContext);
        if (iwM == null) {
            iwM = renderContext.u.c();
        }
        RenderPass renderPass = new RenderPass(getBlendMode(), iwM, renderContext.u.u(), action3);
        if (this.perspectiveDepth > 1.0f) {
            w0(renderContext, glFramebufferBase, rectFN, this.L.b(), renderPass, new Vec2(vec2.x * 0.5f, vec2.y * 0.5f));
        } else {
            w0(renderContext, glFramebufferBase, rectFN, this.L.b(), renderPass, null);
        }
    }

    public void e0(ParticleCollider particleCollider) {
        this.L = particleCollider;
        invalidateResources();
    }

    public int g0() {
        int i = 0;
        while (true) {
            InterfaceC8213sX[] interfaceC8213sXArr = this.H;
            if (i >= interfaceC8213sXArr.length || !interfaceC8213sXArr[i].e()) {
                break;
            }
            i++;
        }
        if (i < this.H.length) {
            return i;
        }
        return -1;
    }

    @Override // com.daaw.VisualElement
    public String getTypeName() {
        return "Particles";
    }

    public float h0() {
        return this.nearCameraFadeOutDistance;
    }

    public int i0() {
        return this.G;
    }

    public ParticleWaveBehaviour j0() {
        return (ParticleWaveBehaviour) this.L;
    }

    public void k0(InterfaceC8213sX interfaceC8213sX, float f2, float f3, float f4, float f5, float[] fArr) {
        this.c0.x = -interfaceC8213sX.b();
        this.c0.y = -interfaceC8213sX.c();
        this.c0.r(f5);
        this.d0.x = interfaceC8213sX.b();
        this.d0.y = -interfaceC8213sX.c();
        this.d0.r(f5);
        Vec2 vec2 = this.c0;
        float f6 = vec2.x;
        fArr[0] = f2 + f6;
        float f7 = vec2.y;
        fArr[1] = f3 + f7;
        Vec2 vec22 = this.d0;
        float f8 = vec22.x;
        fArr[2] = f2 + f8;
        float f9 = vec22.y;
        fArr[3] = f3 + f9;
        fArr[4] = f2 - f8;
        fArr[5] = f3 - f9;
        fArr[6] = f2 - f6;
        fArr[7] = f3 - f7;
        fArr[8] = f4;
    }

    @Override // com.daaw.VisualElement
    public void invalidateResources() {
        super.invalidateResources();
        ResourceLoader resourceLoader = this.j0;
        if (resourceLoader != null) {
            resourceLoader.p();
        }
    }

    public void l0(SpawnArea hw) {
        this.J = hw;
    }

    public void setCustomImage(String str) {
        this.j0.C(str);
    }

    public void n0(MeasureBinding measureBinding) {
        this.Q = measureBinding;
    }

    public void setMirrorX(boolean z) {
        this.mirrorX = z;
    }

    public void setMirrorY(boolean z) {
        this.mirrorY = z;
    }

    public void setNearCameraFadeOutDistance(float f2) {
        this.nearCameraFadeOutDistance = f2;
    }

    public void setCountLimit(int i) {
        if (this.G == i) {
            return;
        }
        this.G = i;
        invalidateResources();
    }

    public void s0(float f2) {
        this.particleScale = f2;
    }

    @Override // com.daaw.VisualElement
    public void readProperties(PropertyGroup propertyGroup) {
        super.readProperties(propertyGroup);
        setCustomImage(propertyGroup.x("customImage", r0[0]));
        this.color = propertyGroup.getInt("color", -1);
        setCountLimit(propertyGroup.getInt("CountLimit", 1500));
        this.particleScale = propertyGroup.getFloat("particleScale", 2.0f);
        this.spawnTime = propertyGroup.getFloat("spawnTime", 0.02f);
        setMirrorX(propertyGroup.getBool("mirrorX", false));
        setMirrorY(propertyGroup.getBool("mirrorY", false));
        setPerspectiveDepth(propertyGroup.getFloat("perspectiveDepth", 900.0f));
        setPerspectiveFov(propertyGroup.getFloat("perspectiveFov", 150.0f));
        PropertyGroup propertyGroupH = propertyGroup.getGroup("SpawnArea");
        l0(SpawnAreaFactory.create(propertyGroupH.getObjType("Rectangle"), this.J));
        SpawnArea hw = this.J;
        if (hw != null) {
            hw.readProperties(propertyGroupH);
        }
        this.Q.m(propertyGroup.getGroup("MeasureOverallSpeed"), "Beat", 1.5f);
        ParticleCollider particleCollider = this.L;
        if (particleCollider != null) {
            particleCollider.readProperties(propertyGroup);
        }
        PropertyGroup propertyGroupH2 = propertyGroup.getGroup("ForceField");
        MotionCurve motionCurveA = XO.a(propertyGroupH2.getObjType("None"), this.T);
        this.T = motionCurveA;
        if (motionCurveA != null) {
            motionCurveA.readProperties(propertyGroupH2);
        }
        setNearCameraFadeOutDistance(propertyGroup.getFloat("nearCameraFadeOutDistance", h0()));
    }

    public void t0(float f2) {
        this.spawnTime = f2;
    }

    public void setPerspectiveDepth(float f2) {
        this.perspectiveDepth = f2;
    }

    @Override // com.daaw.VisualElement
    public boolean onLoadResources(RenderContext renderContext) {
        super.onLoadResources(renderContext);
        int length = this.H.length;
        int i = this.G;
        if (length != i) {
            if (this.L != null) {
                this.H = new InterfaceC8213sX[i];
                int i2 = 0;
                while (true) {
                    InterfaceC8213sX[] interfaceC8213sXArr = this.H;
                    if (i2 >= interfaceC8213sXArr.length) {
                        break;
                    }
                    interfaceC8213sXArr[i2] = this.L.h();
                    i2++;
                }
            } else {
                this.H = new InterfaceC8213sX[0];
            }
        }
        this.j0.q(renderContext, new RectF(0.0f, 0.0f, 256.0f, 256.0f), 0);
        return true;
    }

    public void setPerspectiveFov(float f2) {
        this.perspectiveFov = f2;
    }

    @Override // com.daaw.VisualElement
    public void onPrepareFrame(RenderContext renderContext, int i) {
        super.onPrepareFrame(renderContext, i);
        this.j0.r(renderContext, i);
    }

    public final void w0(RenderContext renderContext, GlFramebufferBase glFramebufferBase, RectF rectF, float f2, RenderPass renderPass, Vec2 vec2) {
        float fI = this.particleScale + this.P.i(renderContext.u.b);
        float fI2 = this.O + (this.Q.i(renderContext.u.b) * 5.0f);
        float fE = renderContext.b().a().e(fI) * 0.001f;
        float fE2 = renderContext.b().a().e(f2) * 0.0013888889f;
        float fE3 = renderContext.b().a().e(0.0013888889f);
        rectF.centerX();
        rectF.centerY();
        this.g0 = rectF.centerX();
        this.h0 = rectF.centerY();
        ColorUtils.n(this.f0, this.color);
        float fMax = Math.max(1.0E-6f, this.nearCameraFadeOutDistance);
        SpriteBatch spriteBatchP = renderContext.u.p();
        c cVar = new c(rectF, renderContext, fE3, fE, fI2, fE2, vec2, fMax);
        boolean z = this.mirrorX;
        HQ hq = null;
        HQ hq2 = z ? this.o0 : null;
        boolean z2 = this.mirrorY;
        HQ hq3 = z2 ? this.p0 : null;
        if (z && z2) {
            hq = this.q0;
        }
        spriteBatchP.j(renderContext, cVar, hq2, hq3, hq, this.G, 0.0f, new Vec2(0.0f, 1.0f), new Vec2(1.0f, 0.0f), renderPass);
    }

    @Override // com.daaw.VisualElement
    public void onRelease(RenderContext renderContext) {
        super.onRelease(renderContext);
        ResourceLoader resourceLoader = this.j0;
        if (resourceLoader != null) {
            resourceLoader.s(renderContext);
        }
    }

    @Override // com.daaw.VisualElement
    public void y(RenderTarget renderTarget, GlFramebufferBase glFramebufferBase, ProgressCallback mw) {
        super.y(renderTarget, glFramebufferBase, mw);
        this.j0.t(renderTarget, glFramebufferBase, mw);
    }

    @Override // com.daaw.VisualElement
    public void writeProperties(PropertyGroup propertyGroup, ErrorReporter errorReporter) {
        super.writeProperties(propertyGroup, errorReporter);
        propertyGroup.setName(getString(RString2.title_particles));
        errorReporter.a(this.j0.j());
        propertyGroup.i0("customImage", this.j0.j(), "appearance", LaunchIntentHandler.o ? s0 : r0);
        propertyGroup.V("color", this.color, "1_overall");
        propertyGroup.putIntRange("CountLimit", i0(), "1_overall", 1, 5000);
        propertyGroup.putFloat("particleScale", this.particleScale, "appearance", 0.25f, 8.0f);
        propertyGroup.putFloat("spawnTime", this.spawnTime, "behaviour", 0.005f, 0.05f);
        propertyGroup.putBool("mirrorX", this.mirrorX, "1_overall");
        propertyGroup.putBool("mirrorY", this.mirrorY, "1_overall");
        propertyGroup.putFloat("perspectiveDepth", this.perspectiveDepth, "1_overall", 0.0f, 1000.0f);
        propertyGroup.putFloat("perspectiveFov", this.perspectiveFov, "1_overall", 30.0f, 180.0f);
        PropertyGroup propertyGroupG = propertyGroup.putGroup("SpawnArea", SpawnAreaFactory.b(this.J), "1_overall", SpawnAreaFactory.a);
        SpawnArea hw = this.J;
        if (hw != null) {
            hw.q(propertyGroupG);
        }
        PropertyGroup propertyGroupG2 = propertyGroup.putGroup("MeasureOverallSpeed", "", "behaviour", new String[0]);
        MeasureBinding measureBinding = this.Q;
        if (measureBinding != null) {
            measureBinding.r(propertyGroupG2);
        }
        ParticleCollider particleCollider = this.L;
        if (particleCollider != null) {
            particleCollider.q(propertyGroup);
        }
        PropertyGroup propertyGroupG3 = propertyGroup.putGroup("ForceField", XO.b(this.T), "1_overall", XO.a);
        MotionCurve motionCurve = this.T;
        if (motionCurve != null) {
            motionCurve.q(propertyGroupG3);
        }
        propertyGroup.putFloat("nearCameraFadeOutDistance", h0(), "appearance", 0.0f, 500.0f);
    }
}
