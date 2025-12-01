package com.twca.twid.client;

import android.text.TextUtils;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class f implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f135a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e = "";
    public final /* synthetic */ TwidBrowserClient f;

    public f(TwidBrowserClient twidBrowserClient, String str, String str2, String str3, String str4) {
        this.f = twidBrowserClient;
        this.f135a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            String str = this.b + "('" + this.c + "','" + this.d + "','" + this.e + "'," + (!TextUtils.isEmpty(this.f135a) ? "JSON.stringify(" + this.f135a + ")" : "''") + ")";
            TwidBrowserClient.u.debug("js callback: {}", str);
            this.f.j.evaluateJavascript(str, null);
        } catch (Exception e) {
            TwidBrowserClient.u.warn("js callback error: ", (Throwable) e);
            StringBuilder sbAppend = new StringBuilder().append(this.b).append("('");
            e0 e0Var = e0.OK;
            this.f.j.evaluateJavascript(sbAppend.append(String.valueOf(5001)).append("','CallBack error,").append(e.getMessage()).append("','','')").toString(), null);
        }
    }
}
