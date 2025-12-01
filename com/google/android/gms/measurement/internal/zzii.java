package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzii implements Runnable {
    final /* synthetic */ Boolean zza;
    final /* synthetic */ zzip zzb;

    zzii(zzip zzipVar, Boolean bool) {
        this.zzb = zzipVar;
        this.zza = bool;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalStateException {
        this.zzb.zzad(this.zza, true);
    }
}
