package com.google.android.gms.internal.measurement;

import java.io.Serializable;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public abstract class zzid implements Serializable {
    zzid() {
    }

    public static zzid zzc() {
        return zzib.zza;
    }

    public static zzid zzd(Object obj) {
        return new zzie(obj);
    }

    public abstract Object zza();

    public abstract boolean zzb();
}
