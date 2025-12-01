package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzjc implements Runnable {
    final /* synthetic */ zziw zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ zzje zzc;

    zzjc(zzje zzjeVar, zziw zziwVar, long j) {
        this.zzc = zzjeVar;
        this.zza = zziwVar;
        this.zzb = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzc.zzC(this.zza, false, this.zzb);
        zzje zzjeVar = this.zzc;
        zzjeVar.zza = null;
        zzjeVar.zzs.zzt().zzG(null);
    }
}
