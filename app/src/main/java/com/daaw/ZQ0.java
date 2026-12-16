package com.daaw;

/* JADX INFO: loaded from: classes.dex */
public class ZQ0 implements CX {
    public static String c = "Value";
    public String name = "u_value";
    public ValueCurve value = ValueCurve.a(1.0f);

    @Override // com.daaw.PropertyConfigurable
    public void readProperties(PropertyGroup propertyGroup) {
        this.name = propertyGroup.x("name", this.name);
        this.value = propertyGroup.getCurve("value", this.value);
    }

    @Override // com.daaw.CX
    public String n() {
        return this.name;
    }

    @Override // com.daaw.CX
    public Object o() {
        return this.value;
    }

    @Override // com.daaw.PropertyConfigurable
    public void q(PropertyGroup propertyGroup) {
        propertyGroup.putText("name", this.name, "misc");
        propertyGroup.putCurve("value", this.value, "misc", 0.0f, 2.0f);
    }
}
