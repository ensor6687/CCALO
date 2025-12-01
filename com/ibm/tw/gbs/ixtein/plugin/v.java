package com.ibm.tw.gbs.ixtein.plugin;

import android.app.Activity;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.util.Log;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class v extends ContentObserver {

    /* renamed from: a, reason: collision with root package name */
    public final Uri f31a;
    public final Activity b;
    public final /* synthetic */ z c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(z zVar, Uri uri, Handler handler, Activity activity) {
        super(handler);
        this.c = zVar;
        this.f31a = uri;
        this.b = activity;
        Log.i("ScreenShotListenManager", "MediaContentObserver: " + uri);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        super.onChange(z);
        try {
            this.c.a(this.f31a);
        } catch (Exception e) {
            e.printStackTrace();
            this.b.runOnUiThread(new u(this));
        }
    }
}
