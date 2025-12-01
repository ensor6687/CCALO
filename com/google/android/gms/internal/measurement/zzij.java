package com.google.android.gms.internal.measurement;

import java.io.Serializable;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzij {
    public static zzif zza(zzif zzifVar) {
        return ((zzifVar instanceof zzih) || (zzifVar instanceof zzig)) ? zzifVar : zzifVar instanceof Serializable ? new zzig(zzifVar) : new zzih(zzifVar);
    }

    public static zzif zzb(Object obj) {
        return new zzii(obj);
    }
}
