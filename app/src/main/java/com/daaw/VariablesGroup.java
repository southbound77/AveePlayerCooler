package com.daaw;

import java.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.daaw.aR0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class VariablesGroup implements PropertyConfigurable {
    public List a = new ArrayList();
    public Map b = new HashMap();
    public String newVariable = "None";

    @Override // com.daaw.PropertyConfigurable
    public void readProperties(PropertyGroup propertyGroup) {
        PropertyGroup propertyGroupH = propertyGroup.getGroup("varGroup");
        for (int i = 0; i < propertyGroupH.countIndexed("var"); i++) {
            if (this.a.size() <= i) {
                this.a.add(null);
            }
            PropertyGroup propertyGroupH2 = propertyGroupH.getGroup("var" + i);
            CX cxA = YQ0.a(propertyGroupH2.getObjType("None"), (CX) this.a.get(i));
            if (cxA != null) {
                cxA.readProperties(propertyGroupH2);
            }
            this.a.set(i, cxA);
        }
        String strD = propertyGroupH.getGroup("newVariable").getObjType("None");
        this.newVariable = strD;
        if (Objects.equals(strD, "None")) {
            return;
        }
        this.a.add(YQ0.a(this.newVariable, null));
        this.newVariable = "None";
    }

    public Map c() {
        j();
        return this.b;
    }

    public void j() {
        this.b.clear();
        for (CX cx : (Iterable<CX>) (Iterable) this.a) {
            if (cx != null) {
                this.b.put(cx.n(), cx.o());
            }
        }
    }

    @Override // com.daaw.PropertyConfigurable
    public void q(PropertyGroup propertyGroup) {
        PropertyGroup propertyGroupI = propertyGroup.I("varGroup", "variables");
        int i = 0;
        while (i < this.a.size()) {
            CX cx = (CX) this.a.get(i);
            if (cx == null) {
                this.a.remove(i);
                i--;
            } else {
                cx.q(propertyGroupI.putGroup("var" + i, YQ0.b(cx), "dyn", YQ0.c()));
            }
            i++;
        }
        propertyGroupI.putGroup("newVariable", this.newVariable, "dyn", YQ0.c());
    }
}
