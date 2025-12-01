package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
final class zzkm implements Runnable {
    final /* synthetic */ long zza;
    final /* synthetic */ zzku zzb;

    zzkm(zzku zzkuVar, long j) {
        this.zzb = zzkuVar;
        this.zza = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzku.zzl(this.zzb, this.zza);
    }
}
