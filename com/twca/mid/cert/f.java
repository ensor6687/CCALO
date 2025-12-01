package com.twca.mid.cert;

import com.twca.twid.client.TwidCrypto;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class f extends p<f> {
    public com.twca.mid.core.c f;
    public final String g;
    public final String h;
    public final String i;
    public String j;
    public String k;
    public String l;
    public final String[] m = {"signature", "cn", "sn", "issdn", "subdn", "nta", "ntb", "certb64", "certfinger"};

    public f(String str, String str2, String str3) {
        this.g = str;
        this.h = str2 == null ? "" : str2;
        this.i = str3 == null ? "" : str3;
        this.f = com.twca.mid.core.c.TWID_OK;
    }

    @Override // com.twca.mid.cert.p
    public final void a() throws InterruptedException {
        p.d.a(new Runnable() { // from class: com.twca.mid.cert.f$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.c();
            }
        });
    }

    public final void b(String str, String str2, Map<String, String> map) throws JSONException {
        if (!j.c(str)) {
            com.twca.mid.core.c.a(str, str2);
            com.twca.mid.core.c cVar = com.twca.mid.core.c.SDK_COMBINED_ERRNO;
            this.f = cVar;
            com.twca.mid.f.b(cVar, "MIDSDK.GenerateSignatureSDKProcessS1", this.g);
            a(this.f, (Map<String, Object>) null);
            return;
        }
        this.k = map.get("certb64") + "||" + map.get("signature");
        String str3 = this.g + "/GenerateSignatureSDKProcessS2";
        HashMap map2 = new HashMap();
        map2.put("Token", this.h);
        map2.put("Action", this.i);
        map2.put("Code", this.f.f69a);
        map2.put("CertAndSignArr", this.k);
        map2.put("DeviceType", "HG");
        map2.put("IdentifyNo", j.a(this.h + this.i + this.f.f69a + this.k + "HG"));
        com.twca.mid.core.c cVarA = j.a(str3, new String[]{"Token", "Action", "ResultCode", "ReturnCode"}, map2, new JSONObject[]{null});
        this.f = cVarA;
        if (!j.b(cVarA.f69a)) {
            com.twca.mid.f.b(this.f, "MIDSDK.GenerateSignatureSDKProcessS2", this.g);
        }
        com.twca.mid.core.c cVarA2 = com.twca.mid.core.c.a(this.f);
        this.f = cVarA2;
        "Token".toLowerCase();
        HashMap map3 = new HashMap();
        for (String str4 : this.m) {
            map3.put(str4, map.get(str4));
        }
        a(cVarA2, map3);
    }

    public final void c() {
        p.c.signPkcs1FromHash("a665a45920422f9d417e4867efdc4fb8a04a1f3fff1fa07e998e86f7f7a27ae3", new TwidCrypto.ResultHandler() { // from class: com.twca.mid.cert.f$$ExternalSyntheticLambda2
            @Override // com.twca.twid.client.TwidCrypto.ResultHandler
            public final void onResult(String str, String str2, Map map) throws JSONException {
                this.f$0.a(str, str2, map);
            }
        });
    }

    public final void d() {
        TwidCrypto twidCrypto = p.c;
        String str = this.j;
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayList.add(jSONArray.optString(i));
            }
        } catch (JSONException unused) {
        }
        twidCrypto.signPkcs1FromHashBatch(arrayList, new TwidCrypto.ResultHandler() { // from class: com.twca.mid.cert.f$$ExternalSyntheticLambda0
            @Override // com.twca.twid.client.TwidCrypto.ResultHandler
            public final void onResult(String str2, String str3, Map map) throws JSONException {
                this.f$0.b(str2, str3, map);
            }
        });
    }

    public final void a(String str, String str2, Map<String, String> map) throws JSONException {
        if (!j.c(str)) {
            com.twca.mid.core.c.a(str, str2);
            com.twca.mid.core.c cVar = com.twca.mid.core.c.SDK_COMBINED_ERRNO;
            this.f = cVar;
            a(cVar, (Map<String, Object>) null);
            return;
        }
        this.l = map.get("certb64");
        JSONObject[] jSONObjectArr = {null};
        String str3 = this.g + "/GenerateSignatureSDKProcessS1";
        HashMap map2 = new HashMap();
        map2.put("Token", this.h);
        map2.put("Action", this.i);
        map2.put("B64Cert", this.l);
        map2.put("IdentifyNo", j.a(this.h + this.i + this.l));
        com.twca.mid.core.c cVarA = j.a(str3, new String[]{"ResultCode", "ReturnCode", "Token", "Action", "TobeSignArr"}, map2, jSONObjectArr);
        this.f = cVarA;
        if (!j.b(cVarA.f69a)) {
            com.twca.mid.f.b(this.f, "MIDSDK.GenerateSignatureSDKProcessS1", this.g);
            a(this.f, (Map<String, Object>) null);
        } else {
            this.j = jSONObjectArr[0].optString("TobeSignArr");
            d();
        }
    }
}
