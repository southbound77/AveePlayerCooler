package com.daaw;

import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.daaw.Su, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class ElementProperties extends PropertyGroup implements PropertyListSource {
    public JSONArray elements;
    public int f;

    public ElementProperties(int i, JSONObject jSONObject, boolean z) {
        super(i, jSONObject, (PropertyGroup) null);
        this.f = i;
        if (z) {
            H0();
            return;
        }
        try {
            this.elements = this.json.getJSONArray("elements");
        } catch (JSONException e) {
            AbstractC0441Bk1.c("Failed to create from saved string: " + e.getMessage());
            H0();
        }
    }

    public static ElementProperties w0(int i, JSONObject jSONObject) {
        return new ElementProperties(i, jSONObject, true);
    }

    public static ElementProperties y0(int i, JSONObject jSONObject) {
        return new ElementProperties(i, jSONObject, false);
    }

    public PropertyGroup A0(PropertyGroup propertyGroup) {
        return new PropertyGroup(-1, F0(propertyGroup.json), this);
    }

    public PropertyGroup B0(int i) {
        if (i >= 0 && i < this.elements.length()) {
            try {
                return new PropertyGroup(i, this.elements.getJSONObject(i), this);
            } catch (JSONException e) {
                AbstractC0441Bk1.c(e.getMessage());
            }
        }
        return null;
    }

    public PropertyGroup C0(List list, int i) {
        int iX = list.size() > i ? AbstractC0405Bb1.x((String) list.get(i), -1) : -1;
        if (iX < 0) {
            return null;
        }
        PropertyGroup propertyGroupB0 = B0(iX);
        if (propertyGroupB0 == null) {
            AbstractC0441Bk1.c("entry is null");
            return null;
        }
        while (true) {
            i++;
            if (i >= list.size()) {
                return propertyGroupB0;
            }
            propertyGroupB0 = propertyGroupB0.getGroup((String) list.get(i));
        }
    }

    @Override // com.daaw.PropertyListSource
    /* JADX INFO: renamed from: D0, reason: merged with bridge method [inline-methods] */
    public PropertyGroup a(int i) {
        return B0(i);
    }

    public final JSONObject E0() {
        return F0(null);
    }

    public final JSONObject F0(JSONObject jSONObject) {
        JSONObject jSONObject2;
        if (jSONObject != null) {
            try {
                jSONObject2 = new JSONObject(jSONObject.toString());
            } catch (JSONException unused) {
                AbstractC0441Bk1.c("json obj cloning failed");
                jSONObject2 = new JSONObject();
            }
        } else {
            jSONObject2 = new JSONObject();
        }
        this.elements.put(jSONObject2);
        return jSONObject2;
    }

    public void G0() {
        H0();
    }

    public final void H0() {
        try {
            JSONArray jSONArray = new JSONArray();
            this.elements = jSONArray;
            this.json.put("elements", jSONArray);
        } catch (JSONException e) {
            AbstractC0441Bk1.c(e.getMessage());
            this.elements = null;
        }
    }

    public void I0(int i, PropertyGroup propertyGroup) {
        try {
            this.elements.put(i, propertyGroup.json);
        } catch (JSONException unused) {
        }
    }

    @Override // com.daaw.PropertyListSource
    public int c() {
        return this.elements.length();
    }

    public int x0() {
        return this.f;
    }

    @Override // com.daaw.PropertyListSource
    /* JADX INFO: renamed from: z0, reason: merged with bridge method [inline-methods] */
    public PropertyGroup b() {
        return new PropertyGroup(-1, E0(), this);
    }
}
