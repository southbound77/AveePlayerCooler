package com.daaw;

import com.daaw.ResourceLoader;

/* JADX INFO: renamed from: com.daaw.cR0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3708cR0 implements CX {
    public static final String[] e = {"composition:0"};
    public static String f = "Texture";
    public String name = "u_texture";
    public boolean c = false;
    public int d = 0;
    public final ResourceLoader a = new ResourceLoader(new ResourceLoader.b() { // from class: com.daaw.bR0
        @Override // com.daaw.C9264wF.b
        public final void a() {
            C3708cR0.this.j();
        }
    }, null, null, null);

    public C3708cR0() {
        setTargetImage("composition:1");
    }

    @Override // com.daaw.PropertyConfigurable
    public void readProperties(PropertyGroup propertyGroup) {
        this.name = propertyGroup.x("name", this.name);
        setTargetImage(propertyGroup.x("TargetImage", "composition:1"));
    }

    public String c() {
        return this.a.j();
    }

    public void j() {
        this.c = false;
        this.d = 0;
        ResourceLoader resourceLoader = this.a;
        if (resourceLoader != null) {
            resourceLoader.p();
        }
    }

    @Override // com.daaw.CX
    public String n() {
        return this.name;
    }

    @Override // com.daaw.CX
    public Object o() {
        return this.a;
    }

    @Override // com.daaw.PropertyConfigurable
    public void q(PropertyGroup propertyGroup) {
        propertyGroup.putText("name", this.name, "misc");
        propertyGroup.putImage("TargetImage", c(), "misc", e);
    }

    public void setTargetImage(String str) {
        this.a.C(str);
    }
}
