package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzkw extends zzap {
    final /* synthetic */ zzkx zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzkw(zzkx zzkxVar, zzhf zzhfVar) {
        super(zzhfVar);
        this.zza = zzkxVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzap
    public final void zzc() {
        this.zza.zza();
        this.zza.zzs.zzay().zzj().zza("Starting upload from DelayedRunnable");
        this.zza.zzf.zzW();
    }
}
