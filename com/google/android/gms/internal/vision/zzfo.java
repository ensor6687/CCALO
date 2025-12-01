package com.google.android.gms.internal.vision;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
final class zzfo {
    private static final zzfl<?> zztk = new zzfm();
    private static final zzfl<?> zztl = zzem();

    private static zzfl<?> zzem() {
        try {
            return (zzfl) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    static zzfl<?> zzen() {
        return zztk;
    }

    static zzfl<?> zzeo() {
        zzfl<?> zzflVar = zztl;
        if (zzflVar != null) {
            return zzflVar;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }
}
