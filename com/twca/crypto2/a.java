package com.twca.crypto2;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public abstract class a {
    public static boolean libraryFound = false;

    static {
        try {
            System.loadLibrary("MoblieCrypto");
            libraryFound = true;
        } catch (UnsatisfiedLinkError unused) {
        }
    }
}
