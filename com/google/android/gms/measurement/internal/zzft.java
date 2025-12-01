package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.common.internal.Preconditions;

/* compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzft {
    private final zza zza;

    /* compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
    public interface zza {
        void doStartService(Context context, Intent intent);
    }

    public zzft(zza zzaVar) {
        Preconditions.checkNotNull(zzaVar);
        this.zza = zzaVar;
    }

    public final void zza(Context context, Intent intent) {
        zzgk zzgkVarZzp = zzgk.zzp(context, null, null);
        zzfa zzfaVarZzay = zzgkVarZzp.zzay();
        if (intent == null) {
            zzfaVarZzay.zzk().zza("Receiver called with null intent");
            return;
        }
        zzgkVarZzp.zzaw();
        String action = intent.getAction();
        zzfaVarZzay.zzj().zzb("Local receiver got", action);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(action)) {
            if ("com.android.vending.INSTALL_REFERRER".equals(action)) {
                zzfaVarZzay.zzk().zza("Install Referrer Broadcasts are deprecated");
            }
        } else {
            Intent className = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementService");
            className.setAction("com.google.android.gms.measurement.UPLOAD");
            zzfaVarZzay.zzj().zza("Starting wakeful intent.");
            this.zza.doStartService(context, className);
        }
    }
}
