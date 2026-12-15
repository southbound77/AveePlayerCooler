package com.daaw;

import java.util.HashMap;

/* JADX INFO: renamed from: com.daaw.ty, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C8620ty {
    public static final C8620ty b = new C8620ty();
    public HashMap a;

    public C8620ty() {
        HashMap map = new HashMap();
        this.a = map;
        map.put("anim128_g_m10_15", Integer.valueOf(RDrawable.anim128_g_m10_15));
        this.a.put("particle_blur01", Integer.valueOf(RDrawable.particle_blur01));
        this.a.put("particle_circle_blur4", Integer.valueOf(RDrawable.particle_circle_blur4));
        this.a.put("particle_circle_w_a_64", Integer.valueOf(RDrawable.particle_circle_w_a_64));
        this.a.put("placeholderart5", Integer.valueOf(RDrawable.placeholderart5));
        this.a.put("vignette80", Integer.valueOf(RDrawable.vignette80));
        this.a.put("transparent", Integer.valueOf(RDrawable.transparent));
        this.a.put("white", Integer.valueOf(RDrawable.white));
        this.a.put("black", Integer.valueOf(RDrawable.black));
        this.a.put("rainbow128", Integer.valueOf(RDrawable.rainbow128));
        this.a.put("particle_blur01_more", Integer.valueOf(RDrawable.particle_blur01_more));
        this.a.put("lens_flare", Integer.valueOf(RDrawable.lens_flare_a_512));
        this.a.put("lens_flare_2", Integer.valueOf(RDrawable.lens_flare_2_a_512));
        this.a.put("particle_sharp", Integer.valueOf(RDrawable.particle_sharp_128));
        this.a.put("particle_blur_inv", Integer.valueOf(RDrawable.particle_blur01_inv));
        this.a.put("year2017", Integer.valueOf(RDrawable.year2017));
        this.a.put("year2018", Integer.valueOf(RDrawable.year2018));
        this.a.put("snowflake", Integer.valueOf(RDrawable.snowflake));
    }

    public static C8620ty b() {
        return b;
    }

    public int a(String str, int i) {
        Integer num = (Integer) this.a.get(str);
        return num == null ? i : num.intValue();
    }
}
