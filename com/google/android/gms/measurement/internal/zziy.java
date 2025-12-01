package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.lang.reflect.InvocationTargetException;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zziy implements Runnable {
    final /* synthetic */ Bundle zza;
    final /* synthetic */ zziw zzb;
    final /* synthetic */ zziw zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ zzje zze;

    zziy(zzje zzjeVar, Bundle bundle, zziw zziwVar, zziw zziwVar2, long j) {
        this.zze = zzjeVar;
        this.zza = bundle;
        this.zzb = zziwVar;
        this.zzc = zziwVar2;
        this.zzd = j;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        zzje.zzp(this.zze, this.zza, this.zzb, this.zzc, this.zzd);
    }
}
