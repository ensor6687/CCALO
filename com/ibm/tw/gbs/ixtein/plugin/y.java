package com.ibm.tw.gbs.ixtein.plugin;

import android.app.Activity;
import android.os.FileObserver;
import android.util.Log;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class y extends FileObserver {

    /* renamed from: a, reason: collision with root package name */
    public final Activity f34a;
    public final /* synthetic */ z b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(z zVar, String str, Activity activity) {
        super(str, 256);
        this.b = zVar;
        this.f34a = activity;
        Log.i("ScreenShotListenManager", "ScreenShotFileObserver: ".concat(str));
    }

    @Override // android.os.FileObserver
    public final void onEvent(int i, String str) {
        try {
            Log.i("ScreenShotListenManager", "onEvent: " + i + " : " + str);
            if (i != 256 || str == null) {
                return;
            }
            Log.i("ScreenShotListenManager", "ScreenShotFileObserver: Create New File:".concat(str));
            this.f34a.runOnUiThread(new w(this));
        } catch (Exception e) {
            e.printStackTrace();
            this.f34a.runOnUiThread(new x(this));
        }
    }
}
