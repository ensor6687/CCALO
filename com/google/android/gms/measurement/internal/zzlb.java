package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzlb implements Runnable {
    final /* synthetic */ zzlm zza;
    final /* synthetic */ zzll zzb;

    zzlb(zzll zzllVar, zzlm zzlmVar) {
        this.zzb = zzllVar;
        this.zza = zzlmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzll.zzy(this.zzb, this.zza);
        this.zzb.zzR();
    }
}
