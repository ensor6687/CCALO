package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzkq {
    final /* synthetic */ zzku zza;
    private zzkp zzb;

    zzkq(zzku zzkuVar) {
        this.zza = zzkuVar;
    }

    final void zza(long j) {
        this.zzb = new zzkp(this, this.zza.zzs.zzav().currentTimeMillis(), j);
        this.zza.zzd.postDelayed(this.zzb, 2000L);
    }

    final void zzb() {
        this.zza.zzg();
        zzkp zzkpVar = this.zzb;
        if (zzkpVar != null) {
            this.zza.zzd.removeCallbacks(zzkpVar);
        }
        this.zza.zzs.zzm().zzl.zza(false);
    }
}
