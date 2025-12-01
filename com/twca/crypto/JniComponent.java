package com.twca.crypto;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
abstract class JniComponent {
    public static boolean libraryFound = false;

    JniComponent() {
    }

    static {
        try {
            System.loadLibrary("twcajniV10161U20250414");
            libraryFound = true;
        } catch (UnsatisfiedLinkError unused) {
        }
    }
}
