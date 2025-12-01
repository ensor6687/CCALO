package com.google.android.gms.internal.vision;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzeb {
    public static int zzx(int i) {
        if (i <= 0 || i > 14) {
            throw new IllegalArgumentException(new StringBuilder(45).append(i).append(" is not a valid enum BarcodeFormat").toString());
        }
        return i;
    }
}
