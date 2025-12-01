package com.google.android.gms.measurement.internal;

import java.lang.reflect.InvocationTargetException;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zziz implements Runnable {
    final /* synthetic */ zziw zza;
    final /* synthetic */ zziw zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ boolean zzd;
    final /* synthetic */ zzje zze;

    zziz(zzje zzjeVar, zziw zziwVar, zziw zziwVar2, long j, boolean z) {
        this.zze = zzjeVar;
        this.zza = zziwVar;
        this.zzb = zziwVar2;
        this.zzc = j;
        this.zzd = z;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        this.zze.zzB(this.zza, this.zzb, this.zzc, this.zzd, null);
    }
}
