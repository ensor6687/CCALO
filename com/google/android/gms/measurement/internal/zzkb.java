package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
final class zzkb implements Runnable {
    final /* synthetic */ zzkd zza;

    zzkb(zzkd zzkdVar) {
        this.zza = zzkdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzke zzkeVar = this.zza.zza;
        Context contextZzau = zzkeVar.zzs.zzau();
        this.zza.zza.zzs.zzaw();
        zzke.zzo(zzkeVar, new ComponentName(contextZzau, "com.google.android.gms.measurement.AppMeasurementService"));
    }
}
