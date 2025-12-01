package com.twca.mid.cert;

import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import com.twca.twid.client.TwidCrypto;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class n extends p<n> {
    public final String[] f;
    public final String g;
    public JSONArray i;
    public String j;
    public boolean h = false;
    public final String[] k = {"cn", "sn", "issdn", "subdn", "nta", "ntb", "certb64", "certfinger"};

    public n(String[] strArr, String str) {
        this.f = strArr;
        this.g = str;
    }

    public final void a(String str, String str2, Map<String, String> map) throws JSONException {
        com.twca.mid.core.c cVarA;
        if (this.h) {
            return;
        }
        if (j.c(str)) {
            String str3 = map.get("signature");
            if (this.i == null) {
                this.i = new JSONArray();
            }
            this.i.put(str3);
            if (this.i.length() != this.f.length) {
                return;
            }
            JSONObject[] jSONObjectArr = {null};
            String str4 = this.g + "/VerifyClientPKCS7";
            HashMap map2 = new HashMap();
            String str5 = map.get("cn").split("-")[0];
            map2.put("MemberNo", str5);
            map2.put("PKCS7s", this.i.toString());
            map2.put("IdentifyType", "1");
            map2.put("IdentifyNo", j.a(str5 + this.i.toString() + "1"));
            cVarA = j.a(str4, new String[]{"ResultCode", "ReturnCode", "Token", "PKCS7CAResults"}, map2, jSONObjectArr);
            if (j.b(cVarA.f69a)) {
                this.j = jSONObjectArr[0].optString("Token");
            }
            if (j.b(cVarA.f69a)) {
                com.twca.mid.core.c cVarA2 = com.twca.mid.core.c.a(cVarA);
                String strConcat = "signature".concat("s");
                String lowerCase = "Token".toLowerCase();
                HashMap map3 = new HashMap();
                for (String str6 : this.k) {
                    map3.put(str6, map.get(str6));
                }
                map3.put(lowerCase, this.j);
                map3.put(strConcat, this.i);
                a(cVarA2, map3);
                return;
            }
        } else {
            this.h = true;
            this.i = null;
            com.twca.mid.core.c.a(str, str2);
            cVarA = com.twca.mid.core.c.SDK_COMBINED_ERRNO;
        }
        com.twca.mid.f.b(cVarA, "MIDSDK.VerifyClientPKCS7", this.g);
        a(cVarA, (Map<String, Object>) null);
    }

    public final void c() throws JSONException {
        String[] strArr = this.f;
        if (strArr == null || strArr.length == 0 || TextUtils.isEmpty(this.g)) {
            com.twca.mid.core.c cVar = com.twca.mid.core.c.PORTAL_INVALID_PARAM;
            a(cVar, (Map<String, Object>) null);
            com.twca.mid.f.b(cVar, "MIDSDK.VerifyClientPKCS7", this.g);
            return;
        }
        this.h = false;
        for (String str : this.f) {
            p.c.signPkcs7(str, PlaybackStateCompat.ACTION_PLAY_FROM_URI, new TwidCrypto.ResultHandler() { // from class: com.twca.mid.cert.n$$ExternalSyntheticLambda1
                @Override // com.twca.twid.client.TwidCrypto.ResultHandler
                public final void onResult(String str2, String str3, Map map) throws JSONException {
                    this.f$0.a(str2, str3, map);
                }
            });
        }
    }

    @Override // com.twca.mid.cert.p
    public final void a() throws InterruptedException {
        p.d.a(new Runnable() { // from class: com.twca.mid.cert.n$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                this.f$0.c();
            }
        });
    }
}
