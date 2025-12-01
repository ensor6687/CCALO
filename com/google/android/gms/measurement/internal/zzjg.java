package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzjg implements Runnable {
    final /* synthetic */ zzq zza;
    final /* synthetic */ boolean zzb;
    final /* synthetic */ zzlo zzc;
    final /* synthetic */ zzke zzd;

    zzjg(zzke zzkeVar, zzq zzqVar, boolean z, zzlo zzloVar) {
        this.zzd = zzkeVar;
        this.zza = zzqVar;
        this.zzb = z;
        this.zzc = zzloVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzke zzkeVar = this.zzd;
        zzeq zzeqVar = zzkeVar.zzb;
        if (zzeqVar == null) {
            zzkeVar.zzs.zzay().zzd().zza("Discarding data. Failed to set user property");
            return;
        }
        Preconditions.checkNotNull(this.zza);
        this.zzd.zzD(zzeqVar, this.zzb ? null : this.zzc, this.zza);
        this.zzd.zzQ();
    }
}
