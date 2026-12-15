package com.daaw;

import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.daaw.Wu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class ThemeData implements PropertyListSource {
    public JSONObject json;
    public JSONArray compositions;

    public ThemeData(JSONObject jSONObject) {
        if (jSONObject == null) {
            this.json = new JSONObject();
            n();
            return;
        }
        try {
            this.json = jSONObject;
            this.compositions = jSONObject.getJSONArray("compositions");
        } catch (JSONException e) {
            AbstractC0441Bk1.c("Failed to create from saved string: " + e.getMessage());
            this.json = new JSONObject();
            n();
        }
    }

    public static ThemeData createDefault() {
        return new ThemeData(null);
    }

    public static ThemeData fromSavedString(String str) {
        JSONObject jSONObject;
        if (str == null) {
            return null;
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException unused) {
            jSONObject = new JSONObject();
        }
        return new ThemeData(jSONObject);
    }

    public static ThemeData fromJson(String str) {
        return fromSavedString(str);
    }

    private JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        this.compositions.put(jSONObject);
        return jSONObject;
    }

    private void n() {
        try {
            JSONArray jSONArray = new JSONArray();
            this.compositions = jSONArray;
            this.json.put("compositions", jSONArray);
        } catch (JSONException e) {
            AbstractC0441Bk1.c(e.getMessage());
            this.compositions = null;
        }
    }

    @Override // com.daaw.PropertyListSource
    public int c() {
        return this.compositions.length();
    }

    @Override // com.daaw.PropertyListSource
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public ElementProperties b() {
        return ElementProperties.w0(this.compositions.length(), toJson());
    }

    public int h() {
        JSONObject jSONObject = this.json;
        if (jSONObject == null) {
            return -1;
        }
        try {
            return jSONObject.getInt("template");
        } catch (JSONException unused) {
            return -1;
        }
    }

    public PropertyGroup i(List list) {
        if (list == null) {
            return null;
        }
        int iX = list.size() > 0 ? AbstractC0405Bb1.x((String) list.get(0), -1) : -1;
        if (iX < 0) {
            return null;
        }
        ElementProperties elementPropertiesA = a(iX);
        if (elementPropertiesA == null) {
            AbstractC0441Bk1.c("entry is null");
            return null;
        }
        if (list.size() <= 1) {
            return elementPropertiesA;
        }
        if (AbstractC0405Bb1.x((String) list.get(1), -1) < 0) {
            return null;
        }
        return elementPropertiesA.C0(list, 1);
    }

    @Override // com.daaw.PropertyListSource
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public ElementProperties a(int i) {
        if (i >= 0 && i < this.compositions.length()) {
            try {
                return ElementProperties.y0(i, this.compositions.getJSONObject(i));
            } catch (JSONException e) {
                AbstractC0441Bk1.c(e.getMessage());
            }
        }
        return null;
    }

    public String l() {
        JSONObject jSONObject = this.json;
        if (jSONObject == null) {
            return "";
        }
        try {
            return jSONObject.getString("ver");
        } catch (JSONException unused) {
            return "";
        }
    }

    public void m() {
        n();
    }

    public String o() {
        JSONObject jSONObject = this.json;
        return jSONObject == null ? "" : jSONObject.toString();
    }

    public String p() {
        JSONObject jSONObject = this.json;
        if (jSONObject == null) {
            return "";
        }
        try {
            return jSONObject.toString(2);
        } catch (JSONException unused) {
            return "";
        }
    }

    public void q(int i) {
        JSONObject jSONObject = this.json;
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("template", i);
        } catch (JSONException unused) {
        }
    }

    public void r(int i, ElementProperties elementProperties) {
        try {
            this.compositions.put(i, elementProperties.json);
        } catch (JSONException unused) {
        }
    }

    public void s(String str) {
        try {
            this.json.put("objType", str);
        } catch (JSONException unused) {
        }
    }

    public void t(String str) {
        JSONObject jSONObject = this.json;
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("ver", str);
        } catch (JSONException unused) {
        }
    }
}
