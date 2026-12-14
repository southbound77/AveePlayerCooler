package com.daaw;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import com.daaw.TI0;

/* JADX INFO: renamed from: com.daaw.s9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8116s9 {
    public static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    public static C8116s9 c;
    public TI0 a;

    /* JADX INFO: renamed from: com.daaw.s9$a */
    public class a implements TI0.f {
        public final int[] a = {RDrawable3.abc_textfield_search_default_mtrl_alpha, RDrawable3.abc_textfield_default_mtrl_alpha, RDrawable3.abc_ab_share_pack_mtrl_alpha};
        public final int[] b = {RDrawable3.abc_ic_commit_search_api_mtrl_alpha, RDrawable3.abc_seekbar_tick_mark_material, RDrawable3.abc_ic_menu_share_mtrl_alpha, RDrawable3.abc_ic_menu_copy_mtrl_am_alpha, RDrawable3.abc_ic_menu_cut_mtrl_alpha, RDrawable3.abc_ic_menu_selectall_mtrl_alpha, RDrawable3.abc_ic_menu_paste_mtrl_am_alpha};
        public final int[] c = {RDrawable3.abc_textfield_activated_mtrl_alpha, RDrawable3.abc_textfield_search_activated_mtrl_alpha, RDrawable3.abc_cab_background_top_mtrl_alpha, RDrawable3.abc_text_cursor_material, RDrawable3.abc_text_select_handle_left_mtrl, RDrawable3.abc_text_select_handle_middle_mtrl, RDrawable3.abc_text_select_handle_right_mtrl};
        public final int[] d = {RDrawable3.abc_popup_background_mtrl_mult, RDrawable3.abc_cab_background_internal_bg, RDrawable3.abc_menu_hardkey_panel_mtrl_mult};
        public final int[] e = {RDrawable3.abc_tab_indicator_material, RDrawable3.abc_textfield_search_material};
        public final int[] f = {RDrawable3.abc_btn_check_material, RDrawable3.abc_btn_radio_material, RDrawable3.abc_btn_check_material_anim, RDrawable3.abc_btn_radio_material_anim};

        @Override // com.daaw.TI0.f
        public Drawable a(TI0 ti0, Context context, int i) {
            if (i == RDrawable3.abc_cab_background_top_material) {
                return new LayerDrawable(new Drawable[]{ti0.j(context, RDrawable3.abc_cab_background_internal_bg), ti0.j(context, RDrawable3.abc_cab_background_top_mtrl_alpha)});
            }
            if (i == RDrawable3.abc_ratingbar_material) {
                return l(ti0, context, RDimen6.abc_star_big);
            }
            if (i == RDrawable3.abc_ratingbar_indicator_material) {
                return l(ti0, context, RDimen6.abc_star_medium);
            }
            if (i == RDrawable3.abc_ratingbar_small_material) {
                return l(ti0, context, RDimen6.abc_star_small);
            }
            return null;
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0052  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0067 A[RETURN] */
        @Override // com.daaw.TI0.f
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean b(android.content.Context r7, int r8, android.graphics.drawable.Drawable r9) {
            /*
                r6 = this;
                android.graphics.PorterDuff$Mode r0 = com.daaw.C8116s9.a()
                int[] r1 = r6.a
                boolean r1 = r6.f(r1, r8)
                r2 = 1
                r3 = 0
                r4 = -1
                if (r1 == 0) goto L15
                int r8 = com.daaw.KC0.u
            L11:
                r1 = r0
            L12:
                r0 = -1
                r5 = 1
                goto L50
            L15:
                int[] r1 = r6.c
                boolean r1 = r6.f(r1, r8)
                if (r1 == 0) goto L20
                int r8 = com.daaw.KC0.s
                goto L11
            L20:
                int[] r1 = r6.d
                boolean r1 = r6.f(r1, r8)
                r5 = 16842801(0x1010031, float:2.3693695E-38)
                if (r1 == 0) goto L32
                android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.MULTIPLY
            L2d:
                r1 = r0
                r8 = 16842801(0x1010031, float:2.3693695E-38)
                goto L12
            L32:
                int r1 = com.daaw.AbstractC4209eD0.u
                if (r8 != r1) goto L47
                r8 = 1109603123(0x42233333, float:40.8)
                int r8 = java.lang.Math.round(r8)
                r1 = 16842800(0x1010030, float:2.3693693E-38)
                r1 = r0
                r5 = 1
                r0 = r8
                r8 = 16842800(0x1010030, float:2.3693693E-38)
                goto L50
            L47:
                int r1 = com.daaw.AbstractC4209eD0.l
                if (r8 != r1) goto L4c
                goto L2d
            L4c:
                r1 = r0
                r8 = 0
                r0 = -1
                r5 = 0
            L50:
                if (r5 == 0) goto L67
                android.graphics.drawable.Drawable r9 = r9.mutate()
                int r7 = com.daaw.AbstractC4163e31.c(r7, r8)
                android.graphics.PorterDuffColorFilter r7 = com.daaw.C8116s9.e(r7, r1)
                r9.setColorFilter(r7)
                if (r0 == r4) goto L66
                r9.setAlpha(r0)
            L66:
                return r2
            L67:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.daaw.C8116s9.a.b(android.content.Context, int, android.graphics.drawable.Drawable):boolean");
        }

        @Override // com.daaw.TI0.f
        public PorterDuff.Mode c(int i) {
            if (i == RDrawable3.abc_switch_thumb_material) {
                return PorterDuff.Mode.MULTIPLY;
            }
            return null;
        }

        @Override // com.daaw.TI0.f
        public ColorStateList d(Context context, int i) {
            if (i == RDrawable3.abc_edit_text_material) {
                return G9.a(context, RColor4.abc_tint_edittext);
            }
            if (i == RDrawable3.abc_switch_track_mtrl_alpha) {
                return G9.a(context, RColor4.abc_tint_switch_track);
            }
            if (i == RDrawable3.abc_switch_thumb_material) {
                return k(context);
            }
            if (i == RDrawable3.abc_btn_default_mtrl_shape) {
                return j(context);
            }
            if (i == RDrawable3.abc_btn_borderless_material) {
                return g(context);
            }
            if (i == RDrawable3.abc_btn_colored_material) {
                return i(context);
            }
            if (i == RDrawable3.abc_spinner_mtrl_am_alpha || i == RDrawable3.abc_spinner_textfield_background_material) {
                return G9.a(context, RColor4.abc_tint_spinner);
            }
            if (f(this.b, i)) {
                return AbstractC4163e31.e(context, RAttr4.colorControlNormal);
            }
            if (f(this.e, i)) {
                return G9.a(context, RColor4.abc_tint_default);
            }
            if (f(this.f, i)) {
                return G9.a(context, RColor4.abc_tint_btn_checkable);
            }
            if (i == RDrawable3.abc_seekbar_thumb_material) {
                return G9.a(context, RColor4.abc_tint_seek_thumb);
            }
            return null;
        }

        @Override // com.daaw.TI0.f
        public boolean e(Context context, int i, Drawable drawable) {
            if (i == RDrawable3.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                m(layerDrawable.findDrawableByLayerId(R.id.background), AbstractC4163e31.c(context, RAttr4.colorControlNormal), C8116s9.b);
                m(layerDrawable.findDrawableByLayerId(R.id.secondaryProgress), AbstractC4163e31.c(context, RAttr4.colorControlNormal), C8116s9.b);
                m(layerDrawable.findDrawableByLayerId(R.id.progress), AbstractC4163e31.c(context, RAttr4.colorControlActivated), C8116s9.b);
                return true;
            }
            if (i != RDrawable3.abc_ratingbar_material && i != RDrawable3.abc_ratingbar_indicator_material && i != RDrawable3.abc_ratingbar_small_material) {
                return false;
            }
            LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
            m(layerDrawable2.findDrawableByLayerId(R.id.background), AbstractC4163e31.b(context, RAttr4.colorControlNormal), C8116s9.b);
            m(layerDrawable2.findDrawableByLayerId(R.id.secondaryProgress), AbstractC4163e31.c(context, RAttr4.colorControlActivated), C8116s9.b);
            m(layerDrawable2.findDrawableByLayerId(R.id.progress), AbstractC4163e31.c(context, RAttr4.colorControlActivated), C8116s9.b);
            return true;
        }

        public final boolean f(int[] iArr, int i) {
            for (int i2 : iArr) {
                if (i2 == i) {
                    return true;
                }
            }
            return false;
        }

        public final ColorStateList g(Context context) {
            return h(context, 0);
        }

        public final ColorStateList h(Context context, int i) {
            int iC = AbstractC4163e31.c(context, RAttr4.colorControlHighlight);
            return new ColorStateList(new int[][]{AbstractC4163e31.b, AbstractC4163e31.e, AbstractC4163e31.c, AbstractC4163e31.i}, new int[]{AbstractC4163e31.b(context, RAttr4.colorButtonNormal), AbstractC6338ln.j(iC, i), AbstractC6338ln.j(iC, i), i});
        }

        public final ColorStateList i(Context context) {
            return h(context, AbstractC4163e31.c(context, RAttr4.colorAccent));
        }

        public final ColorStateList j(Context context) {
            return h(context, AbstractC4163e31.c(context, RAttr4.colorButtonNormal));
        }

        public final ColorStateList k(Context context) {
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            ColorStateList colorStateListE = AbstractC4163e31.e(context, RAttr4.colorSwitchThumbNormal);
            if (colorStateListE == null || !colorStateListE.isStateful()) {
                iArr[0] = AbstractC4163e31.b;
                iArr2[0] = AbstractC4163e31.b(context, RAttr4.colorSwitchThumbNormal);
                iArr[1] = AbstractC4163e31.f;
                iArr2[1] = AbstractC4163e31.c(context, RAttr4.colorControlActivated);
                iArr[2] = AbstractC4163e31.i;
                iArr2[2] = AbstractC4163e31.c(context, RAttr4.colorSwitchThumbNormal);
            } else {
                int[] iArr3 = AbstractC4163e31.b;
                iArr[0] = iArr3;
                iArr2[0] = colorStateListE.getColorForState(iArr3, 0);
                iArr[1] = AbstractC4163e31.f;
                iArr2[1] = AbstractC4163e31.c(context, RAttr4.colorControlActivated);
                iArr[2] = AbstractC4163e31.i;
                iArr2[2] = colorStateListE.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }

        public final LayerDrawable l(TI0 ti0, Context context, int i) {
            BitmapDrawable bitmapDrawable;
            BitmapDrawable bitmapDrawable2;
            BitmapDrawable bitmapDrawable3;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
            Drawable drawableJ = ti0.j(context, RDrawable3.abc_star_black_48dp);
            Drawable drawableJ2 = ti0.j(context, RDrawable3.abc_star_half_black_48dp);
            if ((drawableJ instanceof BitmapDrawable) && drawableJ.getIntrinsicWidth() == dimensionPixelSize && drawableJ.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable = (BitmapDrawable) drawableJ;
                bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
            } else {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                drawableJ.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableJ.draw(canvas);
                bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
                bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
            }
            bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
            if ((drawableJ2 instanceof BitmapDrawable) && drawableJ2.getIntrinsicWidth() == dimensionPixelSize && drawableJ2.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable3 = (BitmapDrawable) drawableJ2;
            } else {
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                drawableJ2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableJ2.draw(canvas2);
                bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
            layerDrawable.setId(0, R.id.background);
            layerDrawable.setId(1, R.id.secondaryProgress);
            layerDrawable.setId(2, R.id.progress);
            return layerDrawable;
        }

        public final void m(Drawable drawable, int i, PorterDuff.Mode mode) {
            Drawable drawableMutate = drawable.mutate();
            if (mode == null) {
                mode = C8116s9.b;
            }
            drawableMutate.setColorFilter(C8116s9.e(i, mode));
        }
    }

    public static synchronized C8116s9 b() {
        try {
            if (c == null) {
                h();
            }
        } catch (Throwable th) {
            throw th;
        }
        return c;
    }

    public static synchronized PorterDuffColorFilter e(int i, PorterDuff.Mode mode) {
        return TI0.l(i, mode);
    }

    public static synchronized void h() {
        if (c == null) {
            C8116s9 c8116s9 = new C8116s9();
            c = c8116s9;
            c8116s9.a = TI0.h();
            c.a.u(new a());
        }
    }

    public static void i(Drawable drawable, X31 x31, int[] iArr) {
        TI0.w(drawable, x31, iArr);
    }

    public synchronized Drawable c(Context context, int i) {
        return this.a.j(context, i);
    }

    public synchronized Drawable d(Context context, int i, boolean z) {
        return this.a.k(context, i, z);
    }

    public synchronized ColorStateList f(Context context, int i) {
        return this.a.m(context, i);
    }

    public synchronized void g(Context context) {
        this.a.s(context);
    }
}
