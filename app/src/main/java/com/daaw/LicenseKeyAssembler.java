package com.daaw;

import com.daaw.SingleEventFunc1;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.daaw.pO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class LicenseKeyAssembler {
    public List a = new ArrayList(1);

    public LicenseKeyAssembler() {
        BillingClientHelper.k.subscribe(new SingleEventFunc1.Listener() { // from class: com.daaw.oO0
            @Override // com.daaw.C9380wg1.a
            public final Object invoke(Object obj) {
                return LicenseKeyAssembler.a((String) obj);
            }
        }, this.a);
    }

    public static /* synthetic */ String a(String str) {
        String[] strArr = {"NIIBIjANBgk", "mM7QIDAQAB", "QEFAAOCAQ8AMIIBCgKCAQEAn6rIjxdIvNH", "Bs"};
        List listD = AbstractC2315Td.d(strArr[0], strArr[1], new String[]{"NIIBIjANBgk", "qhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAn6rIjxdIvNH1aPnlAozdrEl4l6wexfq8SNhI4ivGLRYYjIZC4VIT/aXfOHJh7fsG", "wexfq8SNhI4ivGLRYYjIZC4VIT/a", "kq"}, new String[]{"8b/6GSIc9p3IvY", "D1mQ9V67Q", "o0i12PBXsxn7troWnLBgNYbQt8UIRv5PVP4H3roIxt2w5gls", "Q8"}, new String[]{"+hZ/oOkTg2B7jGyLmbS9dXgLcJ", "+hZ/oOkTg2B7jGyLmbS9dXgLcJ2A/JiqUVWdrsLP88UYuOCbq", "k1FIo0i12PBXsxn7troWnLBgNYbQt8UIRv5PVP4H3roIxt2w5gls9LW", "qk"}, new String[]{"rzPHcrixoclj2Pt1sv4m0ibYd1S8", "8KJbDnF6RMMstOj6DFzlHbUmkphNObjfgaES", "pMzf1dKvxoofxoOMnx9ITN6u8KJbDnF6RMMstOj6DFzlHbUmkphNObjfgaES", "8p"}, new String[]{"+NdJ6hZSWwzcDUoHEwdn5FtiUk04LiJ8/7BeXDyES/xACbcT2J3", "8KJbDnF6RMMstOj6DFzlHbUmkphNObjfgaES", "50IQ0I47mM7QIDAQAB", "xoofxoOMnx9ITN6u8KJbDnF", "35"});
        AbstractC2315Td.e(listD);
        char[] charArray = AbstractC2315Td.f(listD).toCharArray();
        charArray[0] = str.charAt(0);
        return String.valueOf(charArray);
    }
}
