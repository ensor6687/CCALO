package com.twca.mid.cert;

import com.twca.twid.client.TwidCrypto;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class m extends p<m> {
    public com.twca.mid.core.c f;
    public final String g;
    public final String h;
    public String i;
    public String j;

    public class a implements TwidCrypto.ResultHandler {
        public a() {
        }

        @Override // com.twca.twid.client.TwidCrypto.ResultHandler, com.twca.android.task.b
        public final void onResult(String str, String str2, Map<String, String> map) throws JSONException {
            if (!j.c(str)) {
                m mVar = m.this;
                com.twca.mid.core.c.a(str, str2);
                mVar.f = com.twca.mid.core.c.SDK_COMBINED_ERRNO;
                m mVar2 = m.this;
                com.twca.mid.f.b(mVar2.f, "MIDSDK.signPDF", mVar2.g);
                m mVar3 = m.this;
                mVar3.a(mVar3.f, (Map<String, Object>) null);
                return;
            }
            m mVar4 = m.this;
            mVar4.getClass();
            JSONObject[] jSONObjectArr = {null};
            String str3 = mVar4.g + "/PdfSDKProcessS1";
            HashMap map2 = new HashMap();
            map2.put("Token", mVar4.h);
            map2.put("IdentifyNo", j.a(mVar4.h));
            com.twca.mid.core.c cVarA = j.a(str3, new String[]{"Token", "ResultCode", "ReturnCode", "TobeSignArr"}, map2, jSONObjectArr);
            mVar4.f = cVarA;
            if (j.b(cVarA.f69a)) {
                mVar4.i = jSONObjectArr[0].optString("TobeSignArr");
            }
            com.twca.mid.core.c cVar = mVar4.f;
            mVar4.f = cVar;
            if (j.b(cVar.f69a)) {
                mVar4.d();
            } else {
                com.twca.mid.f.b(mVar4.f, "MIDSDK.signPDF", mVar4.g);
                mVar4.a(mVar4.f, (Map<String, Object>) null);
            }
        }
    }

    public m(String str, String str2) {
        this.g = str == null ? "" : str;
        this.h = str2 == null ? "" : str2;
        this.i = "";
        this.j = "";
        this.f = com.twca.mid.core.c.TWID_OK;
    }

    @Override // com.twca.mid.cert.p
    public final void a() throws InterruptedException {
        p.d.a(new Runnable() { // from class: com.twca.mid.cert.m$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.c();
            }
        });
    }

    public final void c() {
        p.c.signPkcs1FromHash("a665a45920422f9d417e4867efdc4fb8a04a1f3fff1fa07e998e86f7f7a27ae3", new a());
    }

    public final void d() {
        TwidCrypto twidCrypto = p.c;
        String str = this.i;
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayList.add(jSONArray.optString(i));
            }
        } catch (JSONException unused) {
        }
        twidCrypto.signPkcs1FromHashBatch(arrayList, new TwidCrypto.ResultHandler() { // from class: com.twca.mid.cert.m$$ExternalSyntheticLambda0
            @Override // com.twca.twid.client.TwidCrypto.ResultHandler
            public final void onResult(String str2, String str3, Map map) throws JSONException {
                this.f$0.a(str2, str3, map);
            }
        });
    }

    public final void a(String str, String str2, Map<String, String> map) throws JSONException {
        if (!j.c(str)) {
            com.twca.mid.core.c.a(str, str2);
            com.twca.mid.core.c cVar = com.twca.mid.core.c.SDK_COMBINED_ERRNO;
            this.f = cVar;
            com.twca.mid.f.b(cVar, "MIDSDK.signPDF", this.g);
            a(this.f, (Map<String, Object>) null);
            return;
        }
        this.j = map.get("certb64") + "||" + map.get("signature");
        String str3 = this.g + "/PdfSDKProcessS2";
        HashMap map2 = new HashMap();
        map2.put("Token", this.h);
        map2.put("Code", this.f.f69a);
        map2.put("CertAndSignArr", this.j);
        map2.put("DeviceType", "HG");
        map2.put("IdentifyNo", j.a(this.h + this.f.f69a + this.j + "HG"));
        com.twca.mid.core.c cVarA = j.a(str3, new String[]{"Token", "ResultCode", "ReturnCode"}, map2, new JSONObject[]{null});
        this.f = cVarA;
        com.twca.mid.core.c cVarA2 = com.twca.mid.core.c.a(cVarA);
        this.f = cVarA2;
        if (cVarA2 != com.twca.mid.core.c.SUCCESS && cVarA2 != com.twca.mid.core.c.SUCCESS_NEW && !"S0000".equals(cVarA2.a())) {
            com.twca.mid.f.b(this.f, "MIDSDK.signPDF", this.g);
            a(this.f, (Map<String, Object>) null);
            return;
        }
        HashMap map3 = new HashMap();
        map3.put("sn", map.get("sn"));
        map3.put("cn", map.get("cn"));
        map3.put("ntb", map.get("ntb"));
        map3.put("nta", map.get("nta"));
        map3.put("issdn", map.get("issdn"));
        map3.put("subdn", map.get("subdn"));
        map3.put("certfinger", map.get("certfinger"));
        map3.put("certb64", map.get("certb64"));
        map3.put("token", this.h);
        a(this.f, map3);
    }
}
