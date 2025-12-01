package com.twca.mid.cert;

import android.content.Context;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import com.silkimen.http.HttpRequest;
import com.twca.twid.TwidWebCrypto;
import com.twca.twid.client.TwidCrypto;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
import org.spongycastle.util.encoders.Hex;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public static String f64a = "";
    public static TwidCrypto b = null;
    public static JSONObject c = null;
    public static String d = "70759028";
    public static int e = 0;
    public static String[] f = null;
    public static boolean g = true;
    public static boolean h = false;
    public static boolean i = true;
    public static int j = 9700;

    public j() throws JSONException {
        e = 0;
        p.a((com.twca.android.task.d<com.twca.mid.core.c>) new com.twca.android.task.d(com.twca.mid.core.c.SUCCESS, com.twca.mid.core.c.SDK_ERROR, com.twca.mid.core.c.SDK_CANCEL));
        JSONObject jSONObject = new JSONObject();
        c = jSONObject;
        try {
            jSONObject.put("errLimit", 5);
            c.put("isDeviceBinding", false);
            c.put("isEraseKey", true);
        } catch (Exception unused) {
        }
    }

    public j(Context context) {
        this();
        a(context, d, "TWCA", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS);
    }

    public j(Context context, String str, String str2, String str3) {
        this();
        d = str;
        a(context, str, str2, str3);
    }

    public static com.twca.mid.core.c a(String str, String[] strArr, HashMap map, JSONObject[] jSONObjectArr) {
        com.twca.mid.core.c cVar;
        com.twca.mid.core.a aVar = new com.twca.mid.core.a(str, "CERT");
        aVar.a(HttpRequest.METHOD_POST).f67a = com.twca.mid.core.a.a(map);
        String[] strArr2 = f;
        if (strArr2 != null) {
            aVar.a(strArr2);
        }
        com.twca.mid.core.c cVarA = aVar.a();
        if (cVarA != com.twca.mid.core.c.SUCCESS) {
            if (cVarA == com.twca.mid.core.c.MID_PORTAL_TIMEOUT) {
                aVar.b();
                return cVarA;
            }
            Log.e("j", "Server connect failed");
            aVar.b();
            return com.twca.mid.core.c.a(com.twca.mid.core.c.MID_NETWORK_ERR);
        }
        try {
            JSONObject jSONObject = new JSONObject(aVar.c());
            jSONObjectArr[0] = jSONObject;
            com.twca.mid.core.b.a("j", jSONObject.toString());
            StringBuilder sb = new StringBuilder();
            for (String str2 : strArr) {
                sb.append(jSONObject.optString(str2));
            }
            if (!jSONObject.optString("IdentifyNo").equals(a(sb.toString()))) {
                Log.e("j", "Verify hash failed");
                return com.twca.mid.core.c.a(com.twca.mid.core.c.MID_MISMATCH_INFO_ERR);
            }
            String strOptString = jSONObject.optString("ReturnCode");
            String strOptString2 = jSONObject.optString("fullcode");
            if (strOptString2.trim().isEmpty()) {
                strOptString2 = strOptString;
            }
            if (strOptString2.trim().isEmpty()) {
                strOptString2 = "1133003";
            }
            if (strOptString.trim().isEmpty()) {
                strOptString = "3003";
            }
            if (e != 1) {
                strOptString2 = strOptString;
            }
            String strOptString3 = jSONObject.optString("ReturnCodeDesc");
            if (jSONObject.optString("ResultCode").toUpperCase().equals(ExifInterface.LATITUDE_SOUTH)) {
                return com.twca.mid.core.c.SUCCESS;
            }
            aVar.b();
            Log.e("j", "Server reply failed: " + jSONObject.toString());
            if (e != 1) {
                cVar = com.twca.mid.core.c.SDK_COMBINED_ERRNO;
                strOptString2 = "M".concat(strOptString2);
            } else {
                cVar = com.twca.mid.core.c.SDK_COMBINED_ERRNO;
            }
            cVar.f69a = strOptString2;
            com.twca.mid.core.c cVar2 = com.twca.mid.core.c.SDK_COMBINED_ERRNO;
            cVar2.b = new String(strOptString3);
            return cVar2;
        } catch (Exception e2) {
            Log.e("j", "connectServer: " + e2.toString());
            return com.twca.mid.core.c.a(com.twca.mid.core.c.MID_PARSE_RESPONSE_ERR);
        }
    }

    public static String a(String str) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            return Hex.toHexString(messageDigest.digest(("TWCA" + Hex.toHexString(messageDigest.digest(str.getBytes(StandardCharsets.UTF_16LE))) + "@2018").getBytes(StandardCharsets.UTF_16LE)));
        } catch (NoSuchAlgorithmException unused) {
            Log.e("j", "generateQueryVerifyResultParam: no such algorithm");
            return null;
        }
    }

    public static boolean b(String str) {
        return com.twca.mid.core.c.SUCCESS.a().equals(str) || com.twca.mid.core.c.SUCCESS_NEW.a().equals(str) || str.equals("S0000");
    }

    public static boolean c(String str) {
        return com.twca.mid.core.c.TWID_OK.a().equals(str);
    }

    public static void a(Context context, String str, String str2, String str3) {
        if (!TwidWebCrypto.isInitialized()) {
            TwidWebCrypto.initWeb(context, str, str2, str3);
        }
        if (b == null) {
            b = TwidWebCrypto.newTwidCrypto();
        }
        p.c = b;
    }
}
