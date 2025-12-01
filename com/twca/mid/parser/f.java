package com.twca.mid.parser;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class f extends e<String> {
    /* JADX WARN: Type inference failed for: r1v4, types: [T, java.lang.String] */
    @Override // com.twca.mid.parser.e
    public final com.twca.mid.core.c a(String str) throws JSONException {
        StringBuilder sb;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("validation_data") && !jSONObject.isNull("validation_data")) {
                ?? string = jSONObject.getString("validation_data");
                if (string.length() != 0) {
                    this.f77a = string;
                    return com.twca.mid.core.c.SUCCESS;
                }
            }
        } catch (JSONException e) {
            e = e;
            sb = new StringBuilder("JSONException:");
            com.twca.mid.core.b.b("com.twca.mid.parser.f", sb.append(e.toString()).toString());
            return com.twca.mid.core.c.AAA_GET_TOKEN_ERR;
        } catch (Exception e2) {
            e = e2;
            sb = new StringBuilder("Exception:");
            com.twca.mid.core.b.b("com.twca.mid.parser.f", sb.append(e.toString()).toString());
            return com.twca.mid.core.c.AAA_GET_TOKEN_ERR;
        }
        return com.twca.mid.core.c.AAA_GET_TOKEN_ERR;
    }
}
