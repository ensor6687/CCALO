package com.twca.mid;

import android.os.Build;
import android.util.Base64;
import android.util.Log;
import com.silkimen.http.HttpRequest;
import com.twca.mid.cert.j;
import com.twca.twid.crypto.v;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.apache.commons.io.IOUtils;
import org.json.JSONException;
import org.json.JSONObject;
import org.spongycastle.util.encoders.Hex;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class f {
    public static String a(String str) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            return Hex.toHexString(messageDigest.digest(("TWCA" + Hex.toHexString(messageDigest.digest(str.getBytes(StandardCharsets.UTF_16LE))) + "@2018").getBytes(StandardCharsets.UTF_16LE)));
        } catch (NoSuchAlgorithmException unused) {
            Log.e("ReportSDKUtils", "generateQueryVerifyResultParam: no such algorithm");
            return null;
        }
    }

    public static JSONObject a(com.twca.mid.core.c cVar, String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Token", "NONE");
            com.twca.mid.core.c cVar2 = com.twca.mid.core.c.SUCCESS;
            jSONObject.put("SDKType", "113");
            jSONObject.put("ErrorCode", "113".concat(cVar.a()));
            jSONObject.put("ErrorMsg", cVar.b());
            StringBuilder sb = new StringBuilder();
            String str3 = Build.BRAND;
            StringBuilder sbAppend = sb.append(str3).append(',');
            String str4 = Build.DEVICE;
            jSONObject.put("DeviceModel", sbAppend.append(str4).toString());
            jSONObject.put("OSVersion", str3 + ',' + str4);
            jSONObject.put("APIName", str);
            jSONObject.put("ResponseData", str2);
            jSONObject.put("IdentifyNo", a("NONE113113" + cVar.a() + cVar.b() + str3 + ',' + str4 + str3 + ',' + str4 + str + str2));
        } catch (JSONException e) {
            com.twca.mid.core.b.b("generate MID param failed: " + e.toString());
        }
        return jSONObject;
    }

    public static byte[] a(byte[] bArr, byte[] bArr2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            cipher.init(1, new SecretKeySpec(bArr2, "AES"), new IvParameterSpec(Arrays.copyOf(bArr2, 16)));
            return cipher.doFinal(bArr);
        } catch (Exception e) {
            com.twca.mid.core.b.b("encrypt payload error: " + e.toString());
            return null;
        }
    }

    public static void b(com.twca.mid.core.c cVar, String str, String str2) throws JSONException {
        JSONObject jSONObjectA;
        Log.d("ReportSDKUtils", "reportSDKFail");
        try {
            jSONObjectA = a(cVar, str, cVar.toString() + ", data = " + com.twca.mid.core.b.b.toString());
        } catch (Exception e) {
            com.twca.mid.core.b.b("wrap Client Side SDK Error Report payload failed: " + e.toString());
            jSONObjectA = null;
        }
        if (jSONObjectA == null) {
            Log.e("ReportSDKUtils", "payload is null");
            return;
        }
        Log.d("ReportSDKUtils", "payload = " + jSONObjectA.toString());
        try {
            JSONObject jSONObjectPut = new JSONObject().put("EncReportData", new String(Base64.encode(a(jSONObjectA.toString().getBytes(StandardCharsets.UTF_8), new v().b(Hex.decode("7b94cbfe04e2f7d12bb3428d9cec735fb619f2e4e5d6a8200923bd91d2c33611"))), 8), StandardCharsets.UTF_8).replace(IOUtils.LINE_SEPARATOR_UNIX, ""));
            for (int i = 0; i < 3; i++) {
                Log.d("ReportSDKUtils", "portalUrl = " + str2);
                com.twca.mid.core.a aVar = new com.twca.mid.core.a(str2 + "/ClientSideSDKErrorReport", Boolean.TRUE);
                aVar.a(HttpRequest.METHOD_POST).f67a = jSONObjectPut.toString();
                String[] strArr = j.f;
                if (strArr == null) {
                    Log.d("ReportSDKUtils", "NUll portalTurstCerts");
                    return;
                }
                com.twca.mid.core.c cVarA = aVar.a(strArr);
                com.twca.mid.core.c cVar2 = com.twca.mid.core.c.SUCCESS;
                if (cVarA != cVar2) {
                    Log.d("ReportSDKUtils", "reportSDKFail code = " + cVarA.a());
                    return;
                }
                com.twca.mid.core.c cVarA2 = aVar.a();
                aVar.b();
                if (cVarA2 == cVar2) {
                    Log.d("ReportSDKUtils", "Successfully report SDK error.");
                    return;
                }
                Log.e("ReportSDKUtils", "Fail to report SDK error. (" + cVarA2.a() + ")");
            }
        } catch (Exception e2) {
            Log.e("ReportSDKUtils", "Fail to report SDK error.", e2);
        }
    }
}
