package com.daaw;

import android.content.SharedPreferences;
import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;

/* JADX INFO: renamed from: com.daaw.bz0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class PreferenceValue {
    public final InterfaceC7550q70 a;
    public final String key;
    public final Object defaultValue;
    public final SharedPreferences prefs;

    public PreferenceValue(InterfaceC7550q70 interfaceC7550q70, String str, Object obj, SharedPreferences sharedPreferences) {
        KotlinIntrinsics.g(interfaceC7550q70, "type");
        KotlinIntrinsics.g(str, SubscriberAttributeKt.JSON_NAME_KEY);
        KotlinIntrinsics.g(sharedPreferences, "prefs");
        this.a = interfaceC7550q70;
        this.key = str;
        this.defaultValue = obj;
        this.prefs = sharedPreferences;
    }

    public final Object get() {
        if (!this.prefs.contains(this.key)) {
            return this.defaultValue;
        }
        InterfaceC5580j60 interfaceC5580j60J = this.a.j();
        J50 j50 = interfaceC5580j60J instanceof J50 ? (J50) interfaceC5580j60J : null;
        if (KotlinIntrinsics.c(j50, AbstractC5624jG0.b(Long.TYPE))) {
            SharedPreferences sharedPreferences = this.prefs;
            String str = this.key;
            Object obj = this.defaultValue;
            Long l = obj instanceof Long ? (Long) obj : null;
            return Long.valueOf(sharedPreferences.getLong(str, l != null ? l.longValue() : -1L));
        }
        if (KotlinIntrinsics.c(j50, AbstractC5624jG0.b(String.class))) {
            SharedPreferences sharedPreferences2 = this.prefs;
            String str2 = this.key;
            Object obj2 = this.defaultValue;
            return sharedPreferences2.getString(str2, obj2 instanceof String ? (String) obj2 : null);
        }
        if (KotlinIntrinsics.c(j50, AbstractC5624jG0.b(Integer.TYPE))) {
            SharedPreferences sharedPreferences3 = this.prefs;
            String str3 = this.key;
            Object obj3 = this.defaultValue;
            Integer num = obj3 instanceof Integer ? (Integer) obj3 : null;
            return Integer.valueOf(sharedPreferences3.getInt(str3, num != null ? num.intValue() : -1));
        }
        if (KotlinIntrinsics.c(j50, AbstractC5624jG0.b(Boolean.TYPE))) {
            SharedPreferences sharedPreferences4 = this.prefs;
            String str4 = this.key;
            Object obj4 = this.defaultValue;
            Boolean bool = obj4 instanceof Boolean ? (Boolean) obj4 : null;
            return Boolean.valueOf(sharedPreferences4.getBoolean(str4, bool != null ? bool.booleanValue() : false));
        }
        if (!KotlinIntrinsics.c(j50, AbstractC5624jG0.b(Float.TYPE))) {
            return this.defaultValue;
        }
        SharedPreferences sharedPreferences5 = this.prefs;
        String str5 = this.key;
        Object obj5 = this.defaultValue;
        Float f = obj5 instanceof Float ? (Float) obj5 : null;
        return Float.valueOf(sharedPreferences5.getFloat(str5, f != null ? f.floatValue() : -1.0f));
    }

    public final void set(Object obj) {
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        if (obj == null) {
            editorEdit.remove(this.key);
        } else if (obj instanceof Long) {
            editorEdit.putLong(this.key, ((Number) obj).longValue());
        } else if (obj instanceof String) {
            editorEdit.putString(this.key, (String) obj);
        } else if (obj instanceof Integer) {
            editorEdit.putInt(this.key, ((Number) obj).intValue());
        } else if (obj instanceof Boolean) {
            editorEdit.putBoolean(this.key, ((Boolean) obj).booleanValue());
        } else if (obj instanceof Float) {
            editorEdit.putFloat(this.key, ((Number) obj).floatValue());
        }
        editorEdit.apply();
    }
}
