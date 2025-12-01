package com.ibm.tw.gbs.ixtein.plugin;

import org.json.JSONObject;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final String f24a;
    public final JSONObject b;
    public final String c;

    public l(String str, JSONObject jSONObject, String str2) {
        if (str == null) {
            throw new RuntimeException("action cannot be null");
        }
        this.f24a = str;
        this.b = jSONObject;
        this.c = str2;
    }
}
