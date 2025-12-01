package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzoq implements zzop {
    public static final zzhy zza;
    public static final zzhy zzb;
    public static final zzhy zzc;

    static {
        zzhv zzhvVarZza = new zzhv(zzho.zza("com.google.android.gms.measurement")).zza();
        zza = zzhvVarZza.zzf("measurement.client.sessions.check_on_reset_and_enable2", true);
        zzb = zzhvVarZza.zzf("measurement.client.sessions.check_on_startup", true);
        zzc = zzhvVarZza.zzf("measurement.client.sessions.start_session_before_view_screen", true);
    }

    @Override // com.google.android.gms.internal.measurement.zzop
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zzop
    public final boolean zzb() {
        return ((Boolean) zza.zzb()).booleanValue();
    }
}
