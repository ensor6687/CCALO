package com.twca.mid.cert;

import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import com.twca.twid.client.TwidCrypto;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class d extends p<d> {
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public String l;
    public String m;
    public String j = "";
    public String k = "";
    public final String[] n = {"cn", "sn", "issdn", "subdn", "nta", "ntb", "certb64", "certfinger"};

    public d(String str, String str2, String str3, String str4) {
        this.f = str;
        this.g = str2;
        this.h = str3;
        this.i = str4;
    }

    public final void a(String str, String str2, Map<String, String> map) throws JSONException, InterruptedException {
        com.twca.mid.core.c cVarC;
        String str3 = j.f64a;
        if (j.c(str)) {
            str3.getClass();
            if (!str3.equals("Apply")) {
                if (!str3.equals("Renew")) {
                    Log.e("d", "process: should not be here: ".concat(str3));
                    com.twca.mid.core.c cVar = com.twca.mid.core.c.ENV_REQ_TYPE_ERR;
                    com.twca.mid.f.b(com.twca.mid.core.c.a(cVar), "MIDSDK.doCert", this.i);
                    a(cVar, (Map<String, Object>) null);
                    return;
                }
                try {
                    this.j = map.get("csr");
                } catch (Exception e) {
                    e.printStackTrace();
                    this.j = "";
                }
                p.c.selectSignerEx(this.b, String.format("//S_CN=%s//", this.g), this.h, "", 12L, 0L, new TwidCrypto.ResultHandler() { // from class: com.twca.mid.cert.d$$ExternalSyntheticLambda3
                    @Override // com.twca.twid.client.TwidCrypto.ResultHandler
                    public final void onResult(String str4, String str5, Map map2) throws JSONException {
                        this.f$0.e(str4, str5, map2);
                    }
                });
                return;
            }
            try {
                this.j = map.get("csr");
            } catch (Exception e2) {
                e2.printStackTrace();
                this.j = "";
            }
            cVarC = c();
            if (j.b(cVarC.f69a)) {
                p.c.importCert(this.b, j.d, this.g, this.l, this.h, new d$$ExternalSyntheticLambda0(this));
                return;
            }
            com.twca.mid.f.b(cVarC, "MIDSDK.doCert", this.i);
        } else {
            com.twca.mid.core.c.a(str, str2);
            cVarC = com.twca.mid.core.c.SDK_COMBINED_ERRNO;
            com.twca.mid.f.b(cVarC, "MIDSDK.doCert", this.i);
            com.twca.mid.core.c.a(str, str2);
        }
        a(cVarC, (Map<String, Object>) null);
    }

    public final void b(String str, String str2, Map<String, String> map) {
        if (!j.c(str)) {
            com.twca.mid.core.c.a(str, str2);
            com.twca.mid.core.c cVar = com.twca.mid.core.c.SDK_COMBINED_ERRNO;
            com.twca.mid.f.b(cVar, "MIDSDK.doCert", this.i);
            com.twca.mid.core.c.a(str, str2);
            a(cVar, (Map<String, Object>) null);
            return;
        }
        j.f64a = "";
        com.twca.mid.core.c cVarA = com.twca.mid.core.c.a(com.twca.mid.core.c.SUCCESS);
        HashMap map2 = new HashMap();
        for (String str3 : this.n) {
            map2.put(str3, map.get(str3));
        }
        a(cVarA, map2);
    }

    public final com.twca.mid.core.c c() throws InterruptedException {
        com.twca.mid.core.c cVarA = com.twca.mid.core.c.a(com.twca.mid.core.c.MID_PARSE_RESPONSE_ERR);
        String[] strArr = {"ResultCode", "ReturnCode", "X509Cert"};
        JSONObject[] jSONObjectArr = {null};
        String str = this.i + "/CertProcess";
        HashMap map = new HashMap();
        map.put("Token", this.f);
        map.put("DeviceType", "HG");
        map.put("DeviceId", this.m);
        map.put("VenderId", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS);
        map.put("RAFunc", j.f64a);
        map.put("CSR", this.j);
        map.put("Sign", this.k);
        map.put("IdentifyNo", j.a(this.f + "HG" + this.m + ExifInterface.GPS_MEASUREMENT_IN_PROGRESS + j.f64a + this.j + this.k));
        for (int i = 0; i <= 2; i++) {
            cVarA = j.a(str, strArr, map, jSONObjectArr);
            if (cVarA == com.twca.mid.core.c.SUCCESS || cVarA == com.twca.mid.core.c.SUCCESS_NEW || "S0000".equals(cVarA.a())) {
                JSONObject jSONObject = jSONObjectArr[0];
                if (!jSONObject.has("X509Cert")) {
                    cVarA = com.twca.mid.core.c.a(com.twca.mid.core.c.MID_PARSE_RESPONSE_ERR);
                }
                this.l = jSONObject.optString("X509Cert");
                return cVarA;
            }
            if (cVarA.f69a.equals("M2550") || cVarA.f69a.equals("1132550")) {
                if (i == 2) {
                    return com.twca.mid.core.c.a(com.twca.mid.core.c.MID_PARSE_RESPONSE_ERR);
                }
                try {
                    Thread.sleep(3000L);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            } else if (!cVarA.f69a.equals(com.twca.mid.core.c.MID_PORTAL_TIMEOUT.a())) {
                return com.twca.mid.core.c.a(com.twca.mid.core.c.MID_PARSE_RESPONSE_ERR);
            }
        }
        return cVarA;
    }

    public final void d() throws JSONException, InterruptedException {
        String str = j.f64a;
        if (TextUtils.isEmpty(str)) {
            com.twca.mid.core.c cVar = com.twca.mid.core.c.PORTAL_NO_ACTION;
            com.twca.mid.f.b(com.twca.mid.core.c.a(cVar), "MIDSDK.doCert", this.i);
            a(com.twca.mid.core.c.a(cVar), (Map<String, Object>) null);
        }
        str.getClass();
        str.hashCode();
        switch (str) {
            case "None":
                com.twca.mid.core.c cVar2 = com.twca.mid.core.c.PORTAL_NO_NEED_TO_DO_CERT;
                a(com.twca.mid.core.c.a(cVar2), (Map<String, Object>) null);
                com.twca.mid.f.b(com.twca.mid.core.c.a(cVar2), "MIDSDK.doCert", this.i);
                break;
            case "Apply":
                p.c.deleteCert(j.d, this.g, null);
                p.c.queryDeviceID(this.b, j.d, this.g, new TwidCrypto.ResultHandler() { // from class: com.twca.mid.cert.d$$ExternalSyntheticLambda4
                    @Override // com.twca.twid.client.TwidCrypto.ResultHandler
                    public final void onResult(String str2, String str3, Map map) throws JSONException, InterruptedException {
                        this.f$0.c(str2, str3, map);
                    }
                });
                break;
            case "Renew":
                p.c.queryDeviceID(this.b, j.d, this.g, new TwidCrypto.ResultHandler() { // from class: com.twca.mid.cert.d$$ExternalSyntheticLambda4
                    @Override // com.twca.twid.client.TwidCrypto.ResultHandler
                    public final void onResult(String str2, String str3, Map map) throws JSONException, InterruptedException {
                        this.f$0.c(str2, str3, map);
                    }
                });
                break;
            default:
                Log.e("d", "process: should not be here: ".concat(str));
                com.twca.mid.core.c cVar3 = com.twca.mid.core.c.SDK_COMBINED_ERRNO;
                cVar3.f69a = new String("");
                cVar3.b = new String("");
                com.twca.mid.f.b(cVar3, "MIDSDK.doCert", this.i);
                cVar3.f69a = new String("");
                cVar3.b = new String("");
                a(cVar3, (Map<String, Object>) null);
                break;
        }
    }

    public final void e(String str, String str2, Map<String, String> map) throws JSONException {
        if (j.c(str)) {
            p.c.signPkcs7(this.j, PlaybackStateCompat.ACTION_PLAY_FROM_URI, new TwidCrypto.ResultHandler() { // from class: com.twca.mid.cert.d$$ExternalSyntheticLambda2
                @Override // com.twca.twid.client.TwidCrypto.ResultHandler
                public final void onResult(String str3, String str4, Map map2) throws JSONException, InterruptedException {
                    this.f$0.d(str3, str4, map2);
                }
            });
            return;
        }
        com.twca.mid.core.c.a(str, str2);
        com.twca.mid.core.c cVar = com.twca.mid.core.c.SDK_COMBINED_ERRNO;
        com.twca.mid.f.b(cVar, "MIDSDK.doCert", this.i);
        com.twca.mid.core.c.a(str, str2);
        a(cVar, (Map<String, Object>) null);
    }

    public final void c(String str, String str2, Map<String, String> map) throws JSONException, InterruptedException {
        this.m = map.get("deviceId");
        if (this.h.isEmpty()) {
            com.twca.mid.core.c cVar = com.twca.mid.core.c.PORTAL_INVALID_PARAM;
            com.twca.mid.f.b(com.twca.mid.core.c.a(cVar), "MIDSDK.doCert", this.i);
            a(com.twca.mid.core.c.a(cVar), (Map<String, Object>) null);
            return;
        }
        p.c.makeCSREx(this.b, 2048, j.d, this.g, this.h, 0, j.c.toString(), new TwidCrypto.ResultHandler() { // from class: com.twca.mid.cert.d$$ExternalSyntheticLambda5
            @Override // com.twca.twid.client.TwidCrypto.ResultHandler
            public final void onResult(String str3, String str4, Map map2) throws JSONException, InterruptedException {
                this.f$0.a(str3, str4, map2);
            }
        });
    }

    @Override // com.twca.mid.cert.p
    public final void a() throws InterruptedException {
        p.d.a(new Runnable() { // from class: com.twca.mid.cert.d$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() throws JSONException, InterruptedException {
                this.f$0.d();
            }
        });
    }

    public final void d(String str, String str2, Map<String, String> map) throws JSONException, InterruptedException {
        com.twca.mid.core.c cVarC;
        if (j.c(str)) {
            try {
                this.k = map.get("signature");
            } catch (Exception e) {
                e.printStackTrace();
                this.k = "";
            }
            cVarC = c();
            if (j.b(cVarC.f69a)) {
                p.c.importCert(this.b, j.d, this.g, this.l, this.h, new d$$ExternalSyntheticLambda0(this));
                return;
            }
            com.twca.mid.f.b(cVarC, "MIDSDK.doCert", this.i);
        } else {
            com.twca.mid.core.c.a(str, str2);
            cVarC = com.twca.mid.core.c.SDK_COMBINED_ERRNO;
            com.twca.mid.f.b(cVarC, "MIDSDK.doCert", this.i);
            com.twca.mid.core.c.a(str, str2);
        }
        a(cVarC, (Map<String, Object>) null);
    }
}
