package com.daaw;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.daaw.Vu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class PropertyGroup {
    public String name;
    public PropertyGroup parent;
    public JSONObject json;
    public int version;

    /* JADX INFO: renamed from: com.daaw.Vu$a */
    public class a implements Comparator<ObjectPair> {
        public a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(ObjectPair objectPair, ObjectPair objectPair2) {
            return ((Integer) objectPair.second).intValue() - ((Integer) objectPair2.second).intValue();
        }
    }

    /* JADX INFO: renamed from: com.daaw.Vu$b */
    public class b implements Comparator<String> {
        public b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(String str, String str2) {
            return str.compareToIgnoreCase(str2);
        }
    }

    /* JADX INFO: renamed from: com.daaw.Vu$c */
    public class c implements Comparator<ObjectPair> {
        public c() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(ObjectPair objectPair, ObjectPair objectPair2) {
            return ((Integer) objectPair.second).intValue() - ((Integer) objectPair2.second).intValue();
        }
    }

    public PropertyGroup(int i, JSONObject jSONObject, PropertyGroup propertyGroup) {
        this.name = "" + i;
        this.parent = propertyGroup;
        this.json = jSONObject;
        r0();
    }

    public static String f(List list, String str) {
        StringBuilder sb = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
            sb.append(";");
        }
        sb.append(";");
        sb.append(str);
        return sb.toString();
    }

    public static String[] splitWhitespace(String str) {
        String[] strArrSplit = str.split("\\s+");
        return strArrSplit.length < 1 ? new String[]{str} : strArrSplit;
    }

    public Vec2 getVec2(String str, Vec2 vec2) {
        try {
            return Vec2.a(this.json.getJSONObject(str).getString("v"), vec2);
        } catch (JSONException unused) {
            return vec2;
        }
    }

    public String getTagValue() {
        return x("tag", "");
    }

    public String C() {
        return getObjType("");
    }

    public String getObjType(String str) {
        try {
            return this.json.getString("v");
        } catch (JSONException unused) {
            return str;
        }
    }

    public String E() {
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

    public void setObjType(String str) {
        try {
            this.json.put("v", str);
            this.json.put("objType", str);
        } catch (JSONException unused) {
        }
    }

    public PropertyGroup putGroup(String str, String str2, String str3, String[] strArr) {
        return putGroup(str, str2, str3, strArr, false);
    }

    public PropertyGroup putGroup(String str, String str2, String str3, String[] strArr, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("_child");
            for (String str4 : strArr) {
                sb.append(" ");
                sb.append(str4);
            }
            jSONObject.put("v", str2);
            jSONObject.put("t", sb.toString());
            int i = this.version;
            this.version = i + 1;
            jSONObject.put("o", i);
            jSONObject.put("tag", str3);
            this.json.put(str, jSONObject);
        } catch (JSONException unused) {
        }
        return new PropertyGroup(str, jSONObject, this);
    }

    public PropertyGroup I(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("t", "_dyn");
            int i = this.version;
            this.version = i + 1;
            jSONObject.put("o", i);
            jSONObject.put("tag", str2);
            this.json.put(str, jSONObject);
        } catch (JSONException unused) {
        }
        return new PropertyGroup(str, jSONObject, this);
    }

    public final void J(String str, float[] fArr, String str2, String str3, String str4) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("v", FloatArrayCodec.b(fArr));
            jSONObject.put("t", str3);
            int i = this.version;
            this.version = i + 1;
            jSONObject.put("o", i);
            jSONObject.put("tag", str2);
            jSONObject.put("hint", str4);
            this.json.put(str, jSONObject);
        } catch (JSONException unused) {
        }
    }

    public void K(String str, float[] fArr, String str2) {
        L(str, fArr, str2, null);
    }

    public void L(String str, float[] fArr, String str2, String str3) {
        J(str, fArr, str2, "chsla4f", str3);
    }

    public void setFloatArray(String str, float[] fArr) {
        try {
            JSONObject jSONObjectOptJSONObject = this.json.optJSONObject(str);
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            jSONObjectOptJSONObject.put("v", FloatArrayCodec.b(fArr));
            this.json.put(str, jSONObjectOptJSONObject);
        } catch (JSONException unused) {
        }
    }

    public void putBool(String str, boolean z, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("v", z ? 1 : 0);
            jSONObject.put("t", "b");
            int i = this.version;
            this.version = i + 1;
            jSONObject.put("o", i);
            jSONObject.put("tag", str2);
            jSONObject.put("hint", (Object) null);
            this.json.put(str, jSONObject);
        } catch (JSONException unused) {
        }
    }

    public void setBool(String str, boolean z) {
        try {
            JSONObject jSONObjectOptJSONObject = this.json.optJSONObject(str);
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            jSONObjectOptJSONObject.put("v", z ? 1 : 0);
            this.json.put(str, jSONObjectOptJSONObject);
        } catch (JSONException unused) {
        }
    }

    public final void putFloatRaw(String str, float f, String str2, String str3, String str4) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("v", f);
            jSONObject.put("t", str3);
            int i = this.version;
            this.version = i + 1;
            jSONObject.put("o", i);
            jSONObject.put("tag", str2);
            jSONObject.put("hint", str4);
            this.json.put(str, jSONObject);
        } catch (JSONException unused) {
        }
    }

    public void putFloat(String str, float f, String str2, float f2, float f3) {
        putFloatRaw(str, f, str2, "f " + f2 + " " + f3, null);
    }

    public void R(String str, float f, String str2, float f2, float f3, String str3) {
        putFloatRaw(str, f, str2, "f " + f2 + " " + f3, str3);
    }

    public void setFloat(String str, float f) {
        try {
            JSONObject jSONObjectOptJSONObject = this.json.optJSONObject(str);
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            jSONObjectOptJSONObject.put("v", f);
            this.json.put(str, jSONObjectOptJSONObject);
        } catch (JSONException unused) {
        }
    }

    public final void putIntRaw(String str, int i, String str2, String str3, String str4) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("v", i);
            jSONObject.put("t", str3);
            int i2 = this.version;
            this.version = i2 + 1;
            jSONObject.put("o", i2);
            jSONObject.put("tag", str2);
            jSONObject.put("hint", str4);
            this.json.put(str, jSONObject);
        } catch (JSONException unused) {
        }
    }

    public void putColor(String str, int i, String str2) {
        putIntRaw(str, i, str2, "crgb", null);
    }

    public void V(String str, int i, String str2) {
        putIntRaw(str, i, str2, "crgba", null);
    }

    public void putHighlightColor(String str, int i, String str2) {
        putIntRaw(str, i, str2, "crgb_hl", null);
    }

    public void X(String str, int i, String str2) {
        putIntRaw(str, i, str2, "ih", null);
    }

    public void putIntRange(String str, int i, String str2, int i2, int i3) {
        putIntRaw(str, i, str2, "i " + i2 + " " + i3, null);
    }

    public void Z(String str, int i, String str2, int i2, int i3) {
        putIntRaw(str, i, str2, "ih " + i2 + " " + i3, null);
    }

    public void setInt(String str, int i) {
        try {
            JSONObject jSONObjectOptJSONObject = this.json.optJSONObject(str);
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            jSONObjectOptJSONObject.put("v", i);
            this.json.put(str, jSONObjectOptJSONObject);
        } catch (JSONException unused) {
        }
    }

    public void putCurve(String str, ValueCurve valueCurve, String str2, float f, float f2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("v", valueCurve.toString());
            jSONObject.put("t", "mvarf " + f + " " + f2);
            int i = this.version;
            this.version = i + 1;
            jSONObject.put("o", i);
            jSONObject.put("tag", str2);
            this.json.put(str, jSONObject);
        } catch (JSONException unused) {
        }
    }

    public void setCurve(String str, ValueCurve valueCurve) {
        try {
            JSONObject jSONObjectOptJSONObject = this.json.optJSONObject(str);
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            jSONObjectOptJSONObject.put("v", valueCurve.toString());
            this.json.put(str, jSONObjectOptJSONObject);
        } catch (JSONException unused) {
        }
    }

    public Map getSortedEntries() {
        Iterator<String> itKeys = this.json.keys();
        TreeMap treeMap = new TreeMap(new b());
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strQ = getTag(next, "0_general");
            if (strQ.length() > 0) {
                C2138Rl0 c2138Rl0 = (C2138Rl0) treeMap.get(strQ);
                if (c2138Rl0 == null) {
                    c2138Rl0 = new C2138Rl0();
                    treeMap.put(strQ, c2138Rl0);
                }
                c2138Rl0.add(new ObjectPair(next, Integer.valueOf(u(next))));
            }
        }
        Iterator it = treeMap.values().iterator();
        while (it.hasNext()) {
            Collections.sort((C2138Rl0) it.next(), new c());
        }
        return treeMap;
    }

    public void putCurve2(String str, ValueCurve valueCurve, String str2, float f, float f2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("v", valueCurve.toString());
            jSONObject.put("t", "mvarf2 " + f + " " + f2);
            int i = this.version;
            this.version = i + 1;
            jSONObject.put("o", i);
            jSONObject.put("tag", str2);
            this.json.put(str, jSONObject);
        } catch (JSONException unused) {
        }
    }

    public Iterator entries() {
        Iterator<String> itKeys = this.json.keys();
        C2138Rl0 c2138Rl0 = new C2138Rl0();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            c2138Rl0.add(new ObjectPair(next, Integer.valueOf(u(next))));
        }
        Collections.sort(c2138Rl0, new a());
        return c2138Rl0.F();
    }

    public void setString(String str, String str2) {
        try {
            JSONObject jSONObjectOptJSONObject = this.json.optJSONObject(str);
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            if (str2 == null) {
                str2 = "";
            }
            jSONObjectOptJSONObject.put("v", str2);
            this.json.put(str, jSONObjectOptJSONObject);
        } catch (JSONException unused) {
        }
    }

    public final void f0(String str, String str2, String str3, String str4) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (str2 == null) {
                str2 = "";
            }
            jSONObject.put("v", str2);
            jSONObject.put("t", str4);
            int i = this.version;
            this.version = i + 1;
            jSONObject.put("o", i);
            jSONObject.put("tag", str3);
            this.json.put(str, jSONObject);
        } catch (JSONException unused) {
        }
    }

    public void g(String str, String str2) {
        if (this.json == null) {
            return;
        }
        while (this.json.length() > 0) {
            JSONObject jSONObject = this.json;
            jSONObject.remove(jSONObject.keys().next());
        }
        setObjType(str);
        setVersion(str2);
    }

    public void putAssetPath(String str, String str2, String str3, String[] strArr) {
        StringBuilder sb = new StringBuilder();
        sb.append("passet");
        for (String str4 : strArr) {
            sb.append(" ");
            sb.append(str4);
        }
        f0(str, str2, str3, sb.toString());
    }

    public PropertyGroup getGroup(String str) {
        try {
            return new PropertyGroup(str, this.json.getJSONObject(str), this);
        } catch (JSONException unused) {
            return new PropertyGroup(str, new JSONObject(), this);
        }
    }

    public void putImage(String str, String str2, String str3, String[] strArr) {
        StringBuilder sb = new StringBuilder();
        sb.append("img");
        for (String str4 : strArr) {
            sb.append(" ");
            sb.append(str4);
        }
        f0(str, str2, str3, sb.toString());
    }

    public String getName() {
        try {
            return this.json.getString("_name");
        } catch (JSONException unused) {
            return "";
        }
    }

    public void i0(String str, String str2, String str3, String[] strArr) {
        StringBuilder sb = new StringBuilder();
        sb.append("pimg");
        for (String str4 : strArr) {
            sb.append(" ");
            sb.append(str4);
        }
        f0(str, str2, str3, sb.toString());
    }

    public int countIndexed(String str) {
        int i = 0;
        while (true) {
            try {
                if (!this.json.has(str + i)) {
                    return i;
                }
                i++;
            } catch (Exception unused) {
                return 0;
            }
        }
    }

    public void putEditableText(String str, String str2, String str3) {
        f0(str, str2, str3, "etxt");
    }

    public ArrayList k() {
        ArrayList arrayList = new ArrayList();
        l(arrayList);
        return arrayList;
    }

    public void putText(String str, String str2, String str3) {
        f0(str, str2, str3, "ptxt");
    }

    public final void l(List list) {
        PropertyGroup propertyGroup = this.parent;
        if (propertyGroup != null) {
            propertyGroup.l(list);
        }
        list.add(this.name);
    }

    public void l0(String str, String str2) {
        try {
            JSONObject jSONObjectOptJSONObject = this.json.optJSONObject(str);
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            if (str2 == null) {
                str2 = "";
            }
            jSONObjectOptJSONObject.put("v", str2);
            this.json.put(str, jSONObjectOptJSONObject);
        } catch (JSONException unused) {
        }
    }

    public PropertyGroup getParent() {
        return this.parent;
    }

    public final void putVec2Raw(String str, Vec2 vec2, String str2, String str3, String str4) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("v", vec2.toString());
            jSONObject.put("t", str3);
            int i = this.version;
            this.version = i + 1;
            jSONObject.put("o", i);
            jSONObject.put("tag", str2);
            jSONObject.put("hint", str4);
            this.json.put(str, jSONObject);
        } catch (JSONException unused) {
        }
    }

    public float[] getFloatArray(String str, float[] fArr) {
        try {
            float[] fArr2 = new float[4];
            FloatArrayCodec.a(this.json.getJSONObject(str).getString("v"), fArr2, fArr);
            return fArr2;
        } catch (JSONException unused) {
            return fArr;
        }
    }

    public void putVec2(String str, Vec2 vec2, String str2, float f, float f2) {
        putVec2Raw(str, vec2, str2, "f2 " + f + " " + f2, null);
    }

    public boolean getBool(String str, boolean z) {
        try {
            return this.json.getJSONObject(str).getInt("v") != 0;
        } catch (JSONException unused) {
            return z;
        }
    }

    public void setVec2(String str, Vec2 vec2) {
        try {
            JSONObject jSONObjectOptJSONObject = this.json.optJSONObject(str);
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            jSONObjectOptJSONObject.put("v", vec2.toString());
            this.json.put(str, jSONObjectOptJSONObject);
        } catch (JSONException unused) {
        }
    }

    public float getFloat(String str, float f) {
        try {
            return (float) this.json.getJSONObject(str).getDouble("v");
        } catch (JSONException unused) {
            return f;
        }
    }

    public void putEnum(String str, String str2, String str3, String[] strArr) {
        try {
            JSONObject jSONObject = new JSONObject();
            StringBuilder sb = new StringBuilder();
            sb.append("sel");
            for (String str4 : strArr) {
                sb.append(" ");
                sb.append(str4);
            }
            jSONObject.put("v", str2);
            jSONObject.put("t", sb.toString());
            int i = this.version;
            this.version = i + 1;
            jSONObject.put("o", i);
            jSONObject.put("tag", str3);
            this.json.put(str, jSONObject);
        } catch (JSONException unused) {
        }
    }

    public String getTag(String str, String str2) {
        try {
            return this.json.getJSONObject(str).getString("tag");
        } catch (JSONException unused) {
            return str2;
        }
    }

    public void remove(String str) {
        this.json.remove(str);
    }

    public String r(String str) {
        try {
            return this.json.getJSONObject(str).getString("hint");
        } catch (JSONException unused) {
            return "";
        }
    }

    public final void r0() {
        this.version = 0;
    }

    public int getInt(String str, int i) {
        try {
            return this.json.getJSONObject(str).getInt("v");
        } catch (JSONException unused) {
            return i;
        }
    }

    public void setName(String str) {
        try {
            this.json.put("_name", str);
        } catch (JSONException unused) {
        }
    }

    public ValueCurve getCurve(String str, ValueCurve valueCurve) {
        try {
            return ValueCurve.c(this.json.getJSONObject(str).getString("v"), valueCurve);
        } catch (JSONException unused) {
            return valueCurve;
        }
    }

    public void setTag(String str) {
        putText("tag", str, "0_general");
    }

    public int u(String str) {
        try {
            return this.json.getJSONObject(str).getInt("o");
        } catch (JSONException unused) {
            return -1;
        }
    }

    public void setVersion(String str) {
        JSONObject jSONObject = this.json;
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("ver", str);
        } catch (JSONException unused) {
        }
    }

    public String getString(String str, String str2) {
        try {
            return this.json.getJSONObject(str).getString("v");
        } catch (JSONException unused) {
            return str2;
        }
    }

    public void v0(String str, String str2, String str3) {
        try {
            JSONObject jSONObject = this.json.getJSONObject(str);
            jSONObject.put("t", str2);
            jSONObject.put("hint", str3);
            this.json.put(str, jSONObject);
        } catch (JSONException unused) {
        }
    }

    public int getEnumIndex(String str, String[] strArr, int i) {
        return AbstractC0405Bb1.f(strArr, getString(str, AbstractC0405Bb1.a(strArr, i, strArr[0])), i);
    }

    public String x(String str, String str2) {
        try {
            return this.json.getJSONObject(str).getString("v");
        } catch (JSONException unused) {
            return str2;
        }
    }

    public String getPropType(String str) {
        try {
            return this.json.getJSONObject(str).getString("t");
        } catch (JSONException unused) {
            return "";
        }
    }

    public PropertyGroup(String str, JSONObject jSONObject, PropertyGroup propertyGroup) {
        this.name = str;
        this.parent = propertyGroup;
        this.json = jSONObject;
        r0();
    }
}
