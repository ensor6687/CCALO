package com.google.android.gms.internal.vision;

import java.util.List;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
abstract class zzgp {
    private static final zzgp zzyn;
    private static final zzgp zzyo;

    static {
        zzgq zzgqVar = null;
        zzyn = new zzgr();
        zzyo = new zzgs();
    }

    private zzgp() {
    }

    static zzgp zzfv() {
        return zzyn;
    }

    static zzgp zzfw() {
        return zzyo;
    }

    abstract <L> List<L> zza(Object obj, long j);

    abstract <L> void zza(Object obj, Object obj2, long j);

    abstract void zzb(Object obj, long j);
}
