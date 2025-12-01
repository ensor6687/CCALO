package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
final class zzjo extends zzap {
    final /* synthetic */ zzke zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzjo(zzke zzkeVar, zzhf zzhfVar) {
        super(zzhfVar);
        this.zza = zzkeVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzap
    public final void zzc() {
        zzke zzkeVar = this.zza;
        zzkeVar.zzg();
        if (zzkeVar.zzL()) {
            zzkeVar.zzs.zzay().zzj().zza("Inactivity, disconnecting from the service");
            zzkeVar.zzs();
        }
    }
}
