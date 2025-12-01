package com.twca.mid;

import android.app.Activity;
import android.os.Build;
import android.util.Base64;
import android.util.Log;
import com.google.firebase.messaging.Constants;
import com.silkimen.http.HttpRequest;
import com.twca.mid.cert.j;
import com.twca.mid.cert.p;
import com.twca.twid.crypto.v;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import me.leolin.shortcutbadger.BuildConfig;
import org.apache.commons.io.IOUtils;
import org.json.JSONException;
import org.json.JSONObject;
import org.spongycastle.util.encoders.Hex;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class e extends p<e> {
    public static a p = null;
    public static MidReqParam q = null;
    public static b r = null;
    public static g s = null;
    public final String f;
    public final String g;
    public final String h;
    public final boolean i;
    public String j;
    public String k;
    public long l;
    public long m;
    public String n;
    public String o;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public String f73a;
        public String b;
    }

    public e(MidReqParam midReqParam, String str, String str2, String str3, boolean z) {
        q = midReqParam;
        this.f = str;
        this.g = str3;
        this.h = str2;
        this.k = "auth";
        this.i = z;
        p = new a();
    }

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

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.twca.mid.core.f fVar, Map map) {
        a(fVar.a(), (Map<String, Object>) map);
    }

    public static byte[] a(byte[] bArr) throws NoSuchAlgorithmException, InvalidKeyException {
        try {
            byte[] bArr2 = s.k;
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(bArr2, "HmacSHA256"));
            return mac.doFinal(bArr);
        } catch (Exception e) {
            com.twca.mid.core.b.b("calculate mac error: " + e.toString());
            return new byte[0];
        }
    }

    public static byte[] a(byte[] bArr, byte[] bArr2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            cipher.init(1, new SecretKeySpec(bArr2, "AES"), new IvParameterSpec(Arrays.copyOf(bArr2, 16)));
            return cipher.doFinal(bArr);
        } catch (Exception e) {
            Log.e("ReportSDKUtils", "encrypt payload error: " + e.toString());
            com.twca.mid.core.b.b("encrypt payload error: " + e.toString());
            return null;
        }
    }

    public static byte[] b(byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        try {
            byte[] bArr2 = s.k;
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            cipher.init(1, new SecretKeySpec(bArr2, "AES"), new IvParameterSpec(Arrays.copyOf(bArr2, 16)));
            return cipher.doFinal(bArr);
        } catch (Exception e) {
            com.twca.mid.core.b.b("encrypt payload error: " + e.toString());
            return null;
        }
    }

    public static JSONObject c() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appid", r.f60a);
            jSONObject.put("buildModel", r.b);
            jSONObject.put("deviceId", r.e);
            jSONObject.put("osVersion", r.c);
            jSONObject.put("sdkid", MidProxy.getVersion());
        } catch (JSONException e) {
            com.twca.mid.core.b.b("generate info failed: " + e.toString());
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() throws Exception {
        a(q, this.f, this.h, this.g);
    }

    public final JSONObject d() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("birthday", q.getBirthday());
            jSONObject.put("clausever", q.getClauseVer());
            jSONObject.put("msisdn", q.getMsisdn());
            jSONObject.put("rocid", q.getRocid());
            jSONObject.put("imsi", "");
            jSONObject.put("operator", p.b);
            jSONObject.put("validationData", p.f73a);
            jSONObject.put("validationType", "AAA");
            jSONObject.put("validationCost", String.valueOf(this.l));
            jSONObject.put("startAAA", this.n);
            jSONObject.put("endAAA", this.o);
        } catch (JSONException e) {
            com.twca.mid.core.b.b("generate MID param failed: " + e.toString());
        }
        return jSONObject;
    }

    /* JADX WARN: Code restructure failed: missing block: B:77:0x0279, code lost:
    
        r7 = com.twca.mid.core.c.a(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002d A[Catch: Exception -> 0x0048, LOOP:0: B:4:0x0011->B:13:0x002d, LOOP_END, TryCatch #0 {Exception -> 0x0048, blocks: (B:3:0x0002, B:4:0x0011, B:6:0x0015, B:13:0x002d, B:14:0x0034, B:9:0x001e, B:10:0x0027), top: B:89:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0034 A[EDGE_INSN: B:93:0x0034->B:14:0x0034 BREAK  A[LOOP:0: B:4:0x0011->B:13:0x002d], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f() {
        /*
            Method dump skipped, instructions count: 717
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.twca.mid.e.f():void");
    }

    public static JSONObject b(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            b bVar = r;
            jSONObject.put("operator", bVar.f + bVar.g);
            jSONObject.put("validationType", "AAA");
            jSONObject.put(Constants.IPC_BUNDLE_KEY_SEND_ERROR, str);
            MidReqParam midReqParam = q;
            jSONObject.put("msisdn", midReqParam == null ? "" : midReqParam.getMsisdn());
        } catch (JSONException e) {
            com.twca.mid.core.b.b("generate AAA param failed: " + e.toString());
        }
        return jSONObject;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0200, code lost:
    
        if (android.text.TextUtils.isEmpty(com.twca.mid.e.q.getMsisdn()) != false) goto L36;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:22:0x01c8. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:71:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(com.twca.mid.MidReqParam r16, java.lang.String r17, java.lang.String r18, java.lang.String r19) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 800
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.twca.mid.e.a(com.twca.mid.MidReqParam, java.lang.String, java.lang.String, java.lang.String):void");
    }

    public static void b(com.twca.mid.core.c cVar, String str) {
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
        if (s == null) {
            com.twca.mid.core.b.c("null session info");
            Log.d("ReportSDKUtils", "null session info");
            return;
        }
        try {
            JSONObject jSONObjectPut = new JSONObject().put("EncReportData", new String(Base64.encode(a(jSONObjectA.toString().getBytes(StandardCharsets.UTF_8), new v().b(Hex.decode("7b94cbfe04e2f7d12bb3428d9cec735fb619f2e4e5d6a8200923bd91d2c33611"))), 8), StandardCharsets.UTF_8).replace(IOUtils.LINE_SEPARATOR_UNIX, ""));
            for (int i = 0; i < 3; i++) {
                com.twca.mid.core.a aVar = new com.twca.mid.core.a(s.f + "ClientSideSDKErrorReport", Boolean.TRUE);
                aVar.a(HttpRequest.METHOD_POST).f67a = jSONObjectPut.toString();
                String[] strArr = j.f;
                com.twca.mid.core.c cVarA = strArr != null ? aVar.a(strArr) : aVar.a(s.c);
                com.twca.mid.core.c cVar2 = com.twca.mid.core.c.SUCCESS;
                if (cVarA != cVar2) {
                    Log.d("ReportSDKUtils", "reportSDKFail code = " + cVarA.a());
                    return;
                }
                com.twca.mid.core.c cVarA2 = aVar.a();
                Log.d("ReportSDKUtils", "errno = " + cVarA2);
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

    @Override // com.twca.mid.cert.p
    public final void a() throws InterruptedException {
        p.d.a(new Runnable() { // from class: com.twca.mid.e$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() throws Exception {
                this.f$0.e();
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.util.Map] */
    public static Void a(com.twca.mid.core.f fVar, com.twca.mid.core.f fVar2) {
        String str = fVar2.f71a;
        fVar.f71a = str;
        fVar.b = fVar2.b;
        fVar.c = (Map) fVar2.c;
        if (!j.b(str)) {
            return null;
        }
        p.f73a = ((Map) fVar2.c).get("token").toString();
        p.b = ((Map) fVar2.c).get("mno").toString();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Void a(com.twca.mid.core.c cVar) throws InterruptedException {
        if (cVar == com.twca.mid.core.c.SUCCESS) {
            p.d.a(new e$$ExternalSyntheticLambda4(this));
        } else {
            b(com.twca.mid.core.c.a(cVar), "MIDSDK.doMid");
            a(com.twca.mid.core.c.a(cVar), (Map<String, Object>) null);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.twca.mid.lock.c cVar) {
        cVar.a((Activity) this.b, new com.twca.mid.core.d() { // from class: com.twca.mid.e$$ExternalSyntheticLambda1
            @Override // com.twca.mid.core.d
            public final Object apply(Object obj) {
                return this.f$0.a((com.twca.mid.core.c) obj);
            }
        });
    }

    public static void a(com.twca.mid.core.c cVar, String str) {
        JSONObject jSONObject;
        String str2 = cVar.toString() + ", data = " + str;
        try {
            jSONObject = new JSONObject();
            jSONObject.put("param", b(str2));
            jSONObject.put("info", c());
        } catch (Exception e) {
            com.twca.mid.core.b.b("wrap AAA payload failed: " + e.toString());
            jSONObject = null;
        }
        if (jSONObject == null) {
            return;
        }
        Map mapA = a(jSONObject, "aaa");
        if (s == null) {
            com.twca.mid.core.b.c("null session info");
            return;
        }
        for (int i = 0; i < 3; i++) {
            try {
                com.twca.mid.core.a aVar = new com.twca.mid.core.a(s.f + "v1/report.json", "MID");
                aVar.a(HttpRequest.METHOD_POST).f67a = com.twca.mid.core.a.a(mapA);
                String[] strArr = j.f;
                com.twca.mid.core.c cVarA = strArr != null ? aVar.a(strArr) : aVar.a(s.c);
                com.twca.mid.core.c cVar2 = com.twca.mid.core.c.SUCCESS;
                if (cVarA != cVar2) {
                    return;
                }
                com.twca.mid.core.c cVarA2 = aVar.a();
                aVar.b();
                if (cVarA2 == cVar2) {
                    return;
                }
            } catch (Exception unused) {
                return;
            }
        }
    }

    public static Map a(JSONObject jSONObject, String str) throws Exception {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            linkedHashMap.put("ver", BuildConfig.VERSION_NAME);
            linkedHashMap.put("reqId", s.b);
            linkedHashMap.put("reqSeq", s.g);
            linkedHashMap.put("reqType", str);
            if (s.a() != com.twca.mid.core.c.SUCCESS) {
                throw new Exception("decrypt session key failed");
            }
            byte[] bArrB = b(jSONObject.toString().getBytes());
            linkedHashMap.put("payload", Base64.encodeToString(bArrB, 11));
            linkedHashMap.put("mac", Base64.encodeToString(a(bArrB), 11));
            return linkedHashMap;
        } catch (Exception e) {
            com.twca.mid.core.b.b("wrap payload error: " + e.toString());
            return Collections.emptyMap();
        }
    }
}
