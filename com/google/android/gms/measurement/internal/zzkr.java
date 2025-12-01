package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzkr extends zzap {
    final /* synthetic */ zzks zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzkr(zzks zzksVar, zzhf zzhfVar) {
        super(zzhfVar);
        this.zza = zzksVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzap
    public final void zzc() {
        zzks zzksVar = this.zza;
        zzksVar.zzc.zzg();
        zzksVar.zzd(false, false, zzksVar.zzc.zzs.zzav().elapsedRealtime());
        zzksVar.zzc.zzs.zzd().zzf(zzksVar.zzc.zzs.zzav().elapsedRealtime());
    }
}
