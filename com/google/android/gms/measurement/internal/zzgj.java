package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzgj implements Runnable {
    final /* synthetic */ zzhn zza;
    final /* synthetic */ zzgk zzb;

    zzgj(zzgk zzgkVar, zzhn zzhnVar) {
        this.zzb = zzgkVar;
        this.zza = zzhnVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws ClassNotFoundException {
        zzgk.zzA(this.zzb, this.zza);
        this.zzb.zzH(this.zza.zzg);
    }
}
