package com.google.android.gms.internal.vision;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzhc {
    private static final zzha zzyz = zzgd();
    private static final zzha zzza = new zzhb();

    static zzha zzgb() {
        return zzyz;
    }

    static zzha zzgc() {
        return zzza;
    }

    private static zzha zzgd() {
        try {
            return (zzha) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
