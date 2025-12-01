package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.lang.reflect.InvocationTargetException;
import kotlinx.coroutines.DebugKt;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzkp implements Runnable {
    final long zza;
    final long zzb;
    final /* synthetic */ zzkq zzc;

    zzkp(zzkq zzkqVar, long j, long j2) {
        this.zzc = zzkqVar;
        this.zza = j;
        this.zzb = j2;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalStateException {
        this.zzc.zza.zzs.zzaz().zzp(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzko
            @Override // java.lang.Runnable
            public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                zzkp zzkpVar = this.zza;
                zzkq zzkqVar = zzkpVar.zzc;
                long j = zzkpVar.zza;
                long j2 = zzkpVar.zzb;
                zzkqVar.zza.zzg();
                zzkqVar.zza.zzs.zzay().zzc().zza("Application going to the background");
                zzkqVar.zza.zzs.zzm().zzl.zza(true);
                Bundle bundle = new Bundle();
                if (!zzkqVar.zza.zzs.zzf().zzu()) {
                    zzkqVar.zza.zzb.zzb(j2);
                    zzkqVar.zza.zzb.zzd(false, false, j2);
                }
                zzkqVar.zza.zzs.zzq().zzI(DebugKt.DEBUG_PROPERTY_VALUE_AUTO, "_ab", j, bundle);
            }
        });
    }
}
