package com.twca.mid.parser;

import com.adobe.phonegap.push.PushConstants;
import com.twca.mid.cert.j;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class h extends e<String> {
    public String b;
    public String c;
    public String d;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.twca.mid.parser.e
    public final com.twca.mid.core.c a(String str) {
        com.twca.mid.core.c cVar;
        try {
            this.f77a = str;
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.isNull("msisdn")) {
                this.b = jSONObject.getString("msisdn");
            }
            if (!jSONObject.isNull("reqSeq")) {
                this.c = jSONObject.getString("reqSeq");
            }
            this.d = jSONObject.optString("code");
            com.twca.mid.core.b.a("TwidParser", jSONObject.toString());
            com.twca.mid.core.c cVar2 = com.twca.mid.core.c.SUCCESS;
            if (cVar2.a().equals(this.d)) {
                return cVar2;
            }
            String strOptString = jSONObject.optString("fullcode");
            if (strOptString.trim().isEmpty()) {
                strOptString = this.d;
            }
            if (strOptString.trim().isEmpty()) {
                strOptString = "1133003";
            }
            String str2 = this.d.trim().isEmpty() ? "3003" : this.d;
            this.d = str2;
            if (j.e != 1) {
                strOptString = str2;
            }
            this.d = strOptString;
            String strOptString2 = jSONObject.optString(PushConstants.MESSAGE);
            String str3 = this.d;
            if (j.e != 1) {
                cVar = com.twca.mid.core.c.SDK_COMBINED_ERRNO;
                str3 = "M" + str3;
            } else {
                cVar = com.twca.mid.core.c.SDK_COMBINED_ERRNO;
            }
            cVar.f69a = str3;
            com.twca.mid.core.c cVar3 = com.twca.mid.core.c.SDK_COMBINED_ERRNO;
            cVar3.b = new String(strOptString2);
            return cVar3;
        } catch (JSONException e) {
            com.twca.mid.core.b.b("parser failed: " + e.toString());
            return com.twca.mid.core.c.a(com.twca.mid.core.c.MID_PARSE_RESPONSE_ERR);
        }
    }
}
