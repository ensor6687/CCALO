package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzot implements zzos {
    public static final zzhy zza;
    public static final zzhy zzb;
    public static final zzhy zzc;
    public static final zzhy zzd;

    static {
        zzhv zzhvVarZza = new zzhv(zzho.zza("com.google.android.gms.measurement")).zza();
        zza = zzhvVarZza.zzf("measurement.sdk.collection.enable_extend_user_property_size", true);
        zzb = zzhvVarZza.zzf("measurement.sdk.collection.last_deep_link_referrer2", true);
        zzc = zzhvVarZza.zzf("measurement.sdk.collection.last_deep_link_referrer_campaign2", false);
        zzd = zzhvVarZza.zzd("measurement.id.sdk.collection.last_deep_link_referrer2", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.zzos
    public final boolean zza() {
        return ((Boolean) zzc.zzb()).booleanValue();
    }
}
