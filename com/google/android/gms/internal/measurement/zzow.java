package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzow implements zzov {
    public static final zzhy zza;
    public static final zzhy zzb;
    public static final zzhy zzc;
    public static final zzhy zzd;

    static {
        zzhv zzhvVarZza = new zzhv(zzho.zza("com.google.android.gms.measurement")).zza();
        zza = zzhvVarZza.zzd("measurement.id.lifecycle.app_in_background_parameter", 0L);
        zzb = zzhvVarZza.zzf("measurement.lifecycle.app_backgrounded_tracking", true);
        zzc = zzhvVarZza.zzf("measurement.lifecycle.app_in_background_parameter", false);
        zzd = zzhvVarZza.zzd("measurement.id.lifecycle.app_backgrounded_tracking", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.zzov
    public final boolean zza() {
        return ((Boolean) zzc.zzb()).booleanValue();
    }
}
