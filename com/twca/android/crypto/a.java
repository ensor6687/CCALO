package com.twca.android.crypto;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class a extends Exception {
    public a(Exception exc) {
        super(exc);
    }

    public a(String str) {
        super(str);
    }

    public a(String str, int i) {
        super(str + ": " + Integer.toHexString(i));
    }

    public a(String str, Exception exc) {
        super(str, exc);
    }
}
