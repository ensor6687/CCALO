package com.google.android.gms.measurement.internal;

import android.app.job.JobParameters;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.google.android.gms.common.internal.Preconditions;

/* compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzkl {
    private final Context zza;

    public zzkl(Context context) {
        Preconditions.checkNotNull(context);
        this.zza = context;
    }

    private final zzfa zzk() {
        return zzgk.zzp(this.zza, null, null).zzay();
    }

    public final int zza(final Intent intent, int i, final int i2) throws IllegalStateException {
        zzgk zzgkVarZzp = zzgk.zzp(this.zza, null, null);
        final zzfa zzfaVarZzay = zzgkVarZzp.zzay();
        if (intent == null) {
            zzfaVarZzay.zzk().zza("AppMeasurementService started with null intent");
            return 2;
        }
        String action = intent.getAction();
        zzgkVarZzp.zzaw();
        zzfaVarZzay.zzj().zzc("Local AppMeasurementService called. startId, action", Integer.valueOf(i2), action);
        if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
            zzh(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzki
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzc(i2, zzfaVarZzay, intent);
                }
            });
        }
        return 2;
    }

    public final IBinder zzb(Intent intent) {
        if (intent == null) {
            zzk().zzd().zza("onBind called with null intent");
            return null;
        }
        String action = intent.getAction();
        if ("com.google.android.gms.measurement.START".equals(action)) {
            return new zzhc(zzll.zzt(this.zza), null);
        }
        zzk().zzk().zzb("onBind received unknown action", action);
        return null;
    }

    final /* synthetic */ void zzc(int i, zzfa zzfaVar, Intent intent) {
        if (((zzkk) this.zza).zzc(i)) {
            zzfaVar.zzj().zzb("Local AppMeasurementService processed last upload request. StartId", Integer.valueOf(i));
            zzk().zzj().zza("Completed wakeful intent.");
            ((zzkk) this.zza).zza(intent);
        }
    }

    final /* synthetic */ void zzd(zzfa zzfaVar, JobParameters jobParameters) {
        zzfaVar.zzj().zza("AppMeasurementJobService processed last upload request.");
        ((zzkk) this.zza).zzb(jobParameters, false);
    }

    public final void zze() {
        zzgk zzgkVarZzp = zzgk.zzp(this.zza, null, null);
        zzfa zzfaVarZzay = zzgkVarZzp.zzay();
        zzgkVarZzp.zzaw();
        zzfaVarZzay.zzj().zza("Local AppMeasurementService is starting up");
    }

    public final void zzf() {
        zzgk zzgkVarZzp = zzgk.zzp(this.zza, null, null);
        zzfa zzfaVarZzay = zzgkVarZzp.zzay();
        zzgkVarZzp.zzaw();
        zzfaVarZzay.zzj().zza("Local AppMeasurementService is shutting down");
    }

    public final void zzg(Intent intent) {
        if (intent == null) {
            zzk().zzd().zza("onRebind called with null intent");
        } else {
            zzk().zzj().zzb("onRebind called. action", intent.getAction());
        }
    }

    public final void zzh(Runnable runnable) throws IllegalStateException {
        zzll zzllVarZzt = zzll.zzt(this.zza);
        zzllVarZzt.zzaz().zzp(new zzkj(this, zzllVarZzt, runnable));
    }

    public final boolean zzi(final JobParameters jobParameters) throws IllegalStateException {
        zzgk zzgkVarZzp = zzgk.zzp(this.zza, null, null);
        final zzfa zzfaVarZzay = zzgkVarZzp.zzay();
        String string = jobParameters.getExtras().getString("action");
        zzgkVarZzp.zzaw();
        zzfaVarZzay.zzj().zzb("Local AppMeasurementJobService called. action", string);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(string)) {
            return true;
        }
        zzh(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzkh
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzd(zzfaVarZzay, jobParameters);
            }
        });
        return true;
    }

    public final boolean zzj(Intent intent) {
        if (intent == null) {
            zzk().zzd().zza("onUnbind called with null intent");
            return true;
        }
        zzk().zzj().zzb("onUnbind called for intent. action", intent.getAction());
        return true;
    }
}
