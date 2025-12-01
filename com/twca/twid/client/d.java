package com.twca.twid.client;

import org.json.JSONObject;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public boolean f133a;
    public Integer b;
    public boolean c;
    public String d;
    public String e;
    public boolean f;
    public String g;
    public boolean h;
    public boolean i;

    public static d a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        d dVar = new d();
        dVar.f133a = jSONObject.optBoolean("isDeviceBinding", false);
        Integer numValueOf = Integer.valueOf(jSONObject.optInt("errLimit", -1));
        dVar.b = numValueOf;
        if (numValueOf.intValue() < 0) {
            dVar.b = null;
        }
        dVar.c = jSONObject.optBoolean("isEraseKey", false);
        dVar.d = jSONObject.optString("csrCn", null);
        dVar.e = jSONObject.optString("certName", null);
        dVar.f = jSONObject.optBoolean("isHardware", false);
        dVar.g = jSONObject.optString("keyLabel", null);
        dVar.h = jSONObject.optBoolean("isUseOldKey", false);
        dVar.i = jSONObject.optBoolean("isBio", false);
        return dVar;
    }
}
