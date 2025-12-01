package com.twca.mid;

import com.google.android.gms.common.internal.ImagesContract;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class a {
    public final HashMap c = new HashMap();
    public HashMap d = null;

    /* renamed from: a, reason: collision with root package name */
    public int f59a = 0;
    public String b = "";

    public final com.twca.mid.core.c a(String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.getString(AppMeasurementSdk.ConditionalUserProperty.NAME);
            this.b = jSONObject.getString(ImagesContract.URL);
            this.f59a = jSONObject.getInt("type");
            JSONObject jSONObject2 = (JSONObject) jSONObject.get("param");
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                this.c.put(next, jSONObject2.getString(next));
            }
            if (jSONObject.has("options")) {
                this.d = new HashMap();
                JSONObject jSONObject3 = (JSONObject) jSONObject.get("options");
                Iterator<String> itKeys2 = jSONObject3.keys();
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    this.d.put(next2, jSONObject3.getString(next2));
                }
            }
            return com.twca.mid.core.c.SUCCESS;
        } catch (Exception e) {
            com.twca.mid.core.b.b("parse profile failed: " + e.toString());
            com.twca.mid.core.b.b("raw profile: " + str);
            return com.twca.mid.core.c.a(com.twca.mid.core.c.AAA_PARSE_PROFILE_ERR);
        }
    }

    public final Map<String, String> a() {
        return this.d;
    }

    public final HashMap b() {
        return this.c;
    }

    public final int c() {
        return this.f59a;
    }

    public final String d() {
        return this.b;
    }

    public final String toString() {
        return "ConnectSetup{params=" + this.c + ", protocolType=" + this.f59a + ", url='" + this.b + "'}";
    }
}
