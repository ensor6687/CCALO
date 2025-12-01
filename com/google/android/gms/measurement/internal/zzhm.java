package com.google.android.gms.measurement.internal;

import android.util.Log;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzhm implements zzeu {
    final /* synthetic */ zzgk zza;

    zzhm(zzhn zzhnVar, zzgk zzgkVar) {
        this.zza = zzgkVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzeu
    public final boolean zza() {
        return this.zza.zzL() && Log.isLoggable(this.zza.zzay().zzq(), 3);
    }
}
