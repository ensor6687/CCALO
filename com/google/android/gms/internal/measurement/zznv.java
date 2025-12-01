package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zznv implements zznu {
    public static final zzhy zza;
    public static final zzhy zzb;
    public static final zzhy zzc;
    public static final zzhy zzd;

    static {
        zzhv zzhvVarZza = new zzhv(zzho.zza("com.google.android.gms.measurement")).zza();
        zza = zzhvVarZza.zzf("measurement.client.consent_state_v1", true);
        zzb = zzhvVarZza.zzf("measurement.client.3p_consent_state_v1", true);
        zzc = zzhvVarZza.zzf("measurement.service.consent_state_v1_W36", true);
        zzd = zzhvVarZza.zzd("measurement.service.storage_consent_support_version", 203600L);
    }

    @Override // com.google.android.gms.internal.measurement.zznu
    public final long zza() {
        return ((Long) zzd.zzb()).longValue();
    }
}
