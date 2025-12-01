package com.twca;

import android.util.Log;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class TWCANamingMembers {

    /* renamed from: a, reason: collision with root package name */
    public boolean f36a = false;

    public final void a() {
        if (this.f36a) {
            return;
        }
        try {
            System.loadLibrary("namingmenbers");
            this.f36a = true;
        } catch (Exception e) {
            Log.d("TWCA", "load Exception," + e.getMessage());
        }
    }

    public native byte[] doC1(byte[] bArr);

    public native byte[] doC2(byte[] bArr);

    public native String getM2();

    public native String getM3();

    public native String getM4();

    public native byte[] getM6(int i);
}
