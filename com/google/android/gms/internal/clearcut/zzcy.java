package com.google.android.gms.internal.clearcut;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
abstract class zzcy {
    private static final zzcy zzlt;
    private static final zzcy zzlu;

    static {
        zzcz zzczVar = null;
        zzlt = new zzda();
        zzlu = new zzdb();
    }

    private zzcy() {
    }

    static zzcy zzbv() {
        return zzlt;
    }

    static zzcy zzbw() {
        return zzlu;
    }

    abstract void zza(Object obj, long j);

    abstract <L> void zza(Object obj, Object obj2, long j);
}
