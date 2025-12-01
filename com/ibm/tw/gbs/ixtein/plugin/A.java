package com.ibm.tw.gbs.ixtein.plugin;

import android.app.Activity;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class A implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f19a;

    public A(Activity activity) {
        this.f19a = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f19a.getWindow().addFlags(8192);
    }
}
