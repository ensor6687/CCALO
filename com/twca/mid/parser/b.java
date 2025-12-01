package com.twca.mid.parser;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class b extends e<String> {
    /* JADX WARN: Type inference failed for: r0v16, types: [T, java.lang.String] */
    @Override // com.twca.mid.parser.e
    public final com.twca.mid.core.c a(String str) throws JSONException {
        StringBuilder sb;
        JSONObject jSONObject;
        String string;
        String string2;
        try {
            jSONObject = new JSONObject(str);
            string = jSONObject.getString("error_code");
            string2 = jSONObject.getString("error_message");
        } catch (JSONException e) {
            e = e;
            sb = new StringBuilder("JSONException:");
            com.twca.mid.core.b.b("com.twca.mid.parser.b", sb.append(e.toString()).toString());
            return com.twca.mid.core.c.AAA_GET_TOKEN_ERR;
        } catch (Exception e2) {
            e = e2;
            sb = new StringBuilder("Exception:");
            com.twca.mid.core.b.b("com.twca.mid.parser.b", sb.append(e.toString()).toString());
            return com.twca.mid.core.c.AAA_GET_TOKEN_ERR;
        }
        if ("00".equals(string)) {
            this.f77a = jSONObject.getString("ip");
            return com.twca.mid.core.c.SUCCESS;
        }
        com.twca.mid.core.b.a("error code: " + string + ", error message: " + string2);
        return com.twca.mid.core.c.AAA_GET_TOKEN_ERR;
    }
}
