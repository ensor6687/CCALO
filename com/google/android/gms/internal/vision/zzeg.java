package com.google.android.gms.internal.vision;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzeg {
    private static final Class<?> zzrm = zzk("libcore.io.Memory");
    private static final boolean zzrn;

    static {
        zzrn = zzk("org.robolectric.Robolectric") != null;
    }

    static boolean zzck() {
        return (zzrm == null || zzrn) ? false : true;
    }

    static Class<?> zzcl() {
        return zzrm;
    }

    private static <T> Class<T> zzk(String str) {
        try {
            return (Class<T>) Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }
}
