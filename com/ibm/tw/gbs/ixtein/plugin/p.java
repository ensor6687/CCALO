package com.ibm.tw.gbs.ixtein.plugin;

import android.app.Activity;
import android.widget.Toast;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class p implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f28a;
    public final /* synthetic */ String b;

    public p(Activity activity, String str) {
        this.f28a = activity;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Toast.makeText(this.f28a, this.b, 0).show();
    }
}
