package com.daaw;

import android.content.SharedPreferences;
import android.util.Base64;
import com.revenuecat.purchases.common.Constants;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.daaw.aY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C3178aY {
    public static final String[] c = {"*", "FCM", "GCM", ""};
    public final SharedPreferences comGoogleAndroidGmsAppid;
    public final String b;

    public C3178aY(FirebaseApp firebaseApp) {
        this.comGoogleAndroidGmsAppid = firebaseApp.k().getSharedPreferences("com.google.android.gms.appid", 0);
        this.b = b(firebaseApp);
    }

    public static String b(FirebaseApp firebaseApp) {
        String strD = firebaseApp.n().d();
        if (strD != null) {
            return strD;
        }
        String strC = firebaseApp.n().c();
        if (!strC.startsWith("1:") && !strC.startsWith("2:")) {
            return strC;
        }
        String[] strArrSplit = strC.split(Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR);
        if (strArrSplit.length != 4) {
            return null;
        }
        String str = strArrSplit[1];
        if (str.isEmpty()) {
            return null;
        }
        return str;
    }

    public static String c(PublicKey publicKey) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(publicKey.getEncoded());
            bArrDigest[0] = (byte) (((bArrDigest[0] & 15) + 112) & 255);
            return Base64.encodeToString(bArrDigest, 0, 8, 11);
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    public final String a(String str, String str2) {
        return "|T|" + str + "|" + str2;
    }

    public final String d(String str) {
        try {
            return new JSONObject(str).getString("token");
        } catch (JSONException unused) {
            return null;
        }
    }

    public final PublicKey e(String str) {
        try {
            return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str, 8)));
        } catch (IllegalArgumentException | NoSuchAlgorithmException | InvalidKeySpecException e) {
            e.toString();
            return null;
        }
    }

    public String f() {
        synchronized (this.comGoogleAndroidGmsAppid) {
            try {
                String strG = g();
                if (strG != null) {
                    return strG;
                }
                return h();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String g() {
        String string;
        synchronized (this.comGoogleAndroidGmsAppid) {
            string = this.comGoogleAndroidGmsAppid.getString("|S|id", null);
        }
        return string;
    }

    public final String h() {
        synchronized (this.comGoogleAndroidGmsAppid) {
            try {
                String string = this.comGoogleAndroidGmsAppid.getString("|S||P|", null);
                if (string == null) {
                    return null;
                }
                PublicKey publicKeyE = e(string);
                if (publicKeyE == null) {
                    return null;
                }
                return c(publicKeyE);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String i() {
        synchronized (this.comGoogleAndroidGmsAppid) {
            try {
                for (String str : c) {
                    String string = this.comGoogleAndroidGmsAppid.getString(a(this.b, str), null);
                    if (string != null && !string.isEmpty()) {
                        if (string.startsWith("{")) {
                            string = d(string);
                        }
                        return string;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
