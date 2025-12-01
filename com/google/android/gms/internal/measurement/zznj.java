package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zznj implements zzni {
    public static final zzhy zza;
    public static final zzhy zzb;

    static {
        zzhv zzhvVarZza = new zzhv(zzho.zza("com.google.android.gms.measurement")).zza();
        zza = zzhvVarZza.zzf("measurement.androidId.delete_feature", true);
        zzb = zzhvVarZza.zzf("measurement.log_androidId_enabled", false);
    }

    @Override // com.google.android.gms.internal.measurement.zzni
    public final boolean zza() {
        return ((Boolean) zza.zzb()).booleanValue();
    }
}
