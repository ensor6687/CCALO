package com.google.android.gms.internal.vision;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzhp {
    private static final zzhn zzzu = zzgk();
    private static final zzhn zzzv = new zzho();

    static zzhn zzgi() {
        return zzzu;
    }

    static zzhn zzgj() {
        return zzzv;
    }

    private static zzhn zzgk() {
        try {
            return (zzhn) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
