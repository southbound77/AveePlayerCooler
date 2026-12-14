package com.daaw;

import android.os.LocaleList;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class Z5 implements InterfaceC3291av0 {
    @Override // com.daaw.InterfaceC3291av0
    public List a() {
        LocaleList localeList = LocaleList.getDefault();
        KotlinIntrinsics.f(localeList, "getDefault()");
        ArrayList arrayList = new ArrayList();
        int size = localeList.size();
        for (int i = 0; i < size; i++) {
            Locale locale = localeList.get(i);
            KotlinIntrinsics.f(locale, "localeList[i]");
            arrayList.add(new U5(locale));
        }
        return arrayList;
    }

    @Override // com.daaw.InterfaceC3291av0
    public InterfaceC3008Zu0 b(String str) {
        KotlinIntrinsics.g(str, "languageTag");
        Locale localeForLanguageTag = Locale.forLanguageTag(str);
        KotlinIntrinsics.f(localeForLanguageTag, "forLanguageTag(languageTag)");
        return new U5(localeForLanguageTag);
    }
}
