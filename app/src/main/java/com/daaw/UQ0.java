package com.daaw;

/* JADX INFO: loaded from: classes.dex */
public class UQ0 implements CX {
    public static String c = "Checkbox";
    public boolean value = true;
    public String name = "u_value";

    @Override // com.daaw.PropertyConfigurable
    public void readProperties(PropertyGroup propertyGroup) {
        this.name = propertyGroup.x("name", this.name);
        this.value = propertyGroup.getBool("value", this.value);
    }

    @Override // com.daaw.CX
    public String n() {
        return this.name;
    }

    @Override // com.daaw.CX
    public Object o() {
        return Boolean.valueOf(this.value);
    }

    @Override // com.daaw.PropertyConfigurable
    public void q(PropertyGroup propertyGroup) {
        propertyGroup.putText("name", this.name, "misc");
        propertyGroup.putBool("value", this.value, "misc");
    }
}
