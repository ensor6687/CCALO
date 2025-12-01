package com.ibm.tw.gbs.ixtein.plugin;

import android.app.Activity;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class B implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f20a;

    public B(Activity activity) {
        this.f20a = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f20a.getWindow().clearFlags(8192);
    }
}
