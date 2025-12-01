package com.google.android.gms.measurement.internal;

import android.content.ComponentName;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
final class zzjz implements Runnable {
    final /* synthetic */ ComponentName zza;
    final /* synthetic */ zzkd zzb;

    zzjz(zzkd zzkdVar, ComponentName componentName) {
        this.zzb = zzkdVar;
        this.zza = componentName;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzke.zzo(this.zzb.zza, this.zza);
    }
}
