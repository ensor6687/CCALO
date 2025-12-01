package com.chinatrust.mobilebank;

import android.app.Application;
import qe.C0350jg;
import qe.C0421qr;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class lz extends Application {
    public lz() {
        if (C0350jg.KU()) {
        }
    }

    @Override // android.app.Application
    public void onCreate() throws Throwable {
        if (C0350jg.KU()) {
            super.onCreate();
        } else {
            super.onCreate();
            C0421qr.bU(this);
        }
    }
}
