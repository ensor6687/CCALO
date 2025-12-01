package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.os.Bundle;
import com.adobe.phonegap.push.PushConstants;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlinx.coroutines.DebugKt;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzje extends zzf {
    protected zziw zza;
    private volatile zziw zzb;
    private volatile zziw zzc;
    private final Map zzd;
    private Activity zze;
    private volatile boolean zzf;
    private volatile zziw zzg;
    private zziw zzh;
    private boolean zzi;
    private final Object zzj;
    private zziw zzk;
    private String zzl;

    public zzje(zzgk zzgkVar) {
        super(zzgkVar);
        this.zzj = new Object();
        this.zzd = new ConcurrentHashMap();
    }

    private final void zzA(Activity activity, zziw zziwVar, boolean z) throws IllegalStateException {
        zziw zziwVar2;
        zziw zziwVar3 = this.zzb == null ? this.zzc : this.zzb;
        if (zziwVar.zzb == null) {
            zziwVar2 = new zziw(zziwVar.zza, activity != null ? zzl(activity.getClass(), "Activity") : null, zziwVar.zzc, zziwVar.zze, zziwVar.zzf);
        } else {
            zziwVar2 = zziwVar;
        }
        this.zzc = this.zzb;
        this.zzb = zziwVar2;
        this.zzs.zzaz().zzp(new zziz(this, zziwVar2, zziwVar3, this.zzs.zzav().elapsedRealtime(), z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzB(zziw zziwVar, zziw zziwVar2, long j, boolean z, Bundle bundle) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        zzg();
        boolean z2 = false;
        boolean z3 = (zziwVar2 != null && zziwVar2.zzc == zziwVar.zzc && zzix.zza(zziwVar2.zzb, zziwVar.zzb) && zzix.zza(zziwVar2.zza, zziwVar.zza)) ? false : true;
        if (z && this.zza != null) {
            z2 = true;
        }
        if (z3) {
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            zzlt.zzK(zziwVar, bundle2, true);
            if (zziwVar2 != null) {
                String str = zziwVar2.zza;
                if (str != null) {
                    bundle2.putString("_pn", str);
                }
                String str2 = zziwVar2.zzb;
                if (str2 != null) {
                    bundle2.putString("_pc", str2);
                }
                bundle2.putLong("_pi", zziwVar2.zzc);
            }
            if (z2) {
                zzks zzksVar = this.zzs.zzu().zzb;
                long j2 = j - zzksVar.zzb;
                zzksVar.zzb = j;
                if (j2 > 0) {
                    this.zzs.zzv().zzI(bundle2, j2);
                }
            }
            if (!this.zzs.zzf().zzu()) {
                bundle2.putLong("_mst", 1L);
            }
            String str3 = true != zziwVar.zze ? DebugKt.DEBUG_PROPERTY_VALUE_AUTO : "app";
            long jCurrentTimeMillis = this.zzs.zzav().currentTimeMillis();
            if (zziwVar.zze) {
                long j3 = zziwVar.zzf;
                if (j3 != 0) {
                    jCurrentTimeMillis = j3;
                }
            }
            this.zzs.zzq().zzI(str3, "_vs", jCurrentTimeMillis, bundle2);
        }
        if (z2) {
            zzC(this.zza, true, j);
        }
        this.zza = zziwVar;
        if (zziwVar.zze) {
            this.zzh = zziwVar;
        }
        this.zzs.zzt().zzG(zziwVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzC(zziw zziwVar, boolean z, long j) {
        this.zzs.zzd().zzf(this.zzs.zzav().elapsedRealtime());
        if (!this.zzs.zzu().zzb.zzd(zziwVar != null && zziwVar.zzd, z, j) || zziwVar == null) {
            return;
        }
        zziwVar.zzd = false;
    }

    static /* bridge */ /* synthetic */ void zzp(zzje zzjeVar, Bundle bundle, zziw zziwVar, zziw zziwVar2, long j) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        bundle.remove(FirebaseAnalytics.Param.SCREEN_NAME);
        bundle.remove(FirebaseAnalytics.Param.SCREEN_CLASS);
        zzjeVar.zzB(zziwVar, zziwVar2, j, true, zzjeVar.zzs.zzv().zzy(null, FirebaseAnalytics.Event.SCREEN_VIEW, bundle, null, false));
    }

    private final zziw zzz(Activity activity) {
        Preconditions.checkNotNull(activity);
        zziw zziwVar = (zziw) this.zzd.get(activity);
        if (zziwVar == null) {
            zziwVar = new zziw(null, zzl(activity.getClass(), "Activity"), this.zzs.zzv().zzq());
            this.zzd.put(activity, zziwVar);
        }
        return this.zzg != null ? this.zzg : zziwVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzf
    protected final boolean zzf() {
        return false;
    }

    public final zziw zzi() {
        return this.zzb;
    }

    public final zziw zzj(boolean z) {
        zza();
        zzg();
        if (!z) {
            return this.zza;
        }
        zziw zziwVar = this.zza;
        return zziwVar != null ? zziwVar : this.zzh;
    }

    final String zzl(Class cls, String str) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            return "Activity";
        }
        String[] strArrSplit = canonicalName.split("\\.");
        int length = strArrSplit.length;
        String str2 = length > 0 ? strArrSplit[length - 1] : "";
        int length2 = str2.length();
        this.zzs.zzf();
        if (length2 <= 100) {
            return str2;
        }
        this.zzs.zzf();
        return str2.substring(0, 100);
    }

    public final void zzr(Activity activity, Bundle bundle) {
        Bundle bundle2;
        if (!this.zzs.zzf().zzu() || bundle == null || (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) == null) {
            return;
        }
        this.zzd.put(activity, new zziw(bundle2.getString(AppMeasurementSdk.ConditionalUserProperty.NAME), bundle2.getString("referrer_name"), bundle2.getLong(PushConstants.CHANNEL_ID)));
    }

    public final void zzs(Activity activity) {
        synchronized (this.zzj) {
            if (activity == this.zze) {
                this.zze = null;
            }
        }
        if (this.zzs.zzf().zzu()) {
            this.zzd.remove(activity);
        }
    }

    public final void zzt(Activity activity) throws IllegalStateException {
        synchronized (this.zzj) {
            this.zzi = false;
            this.zzf = true;
        }
        long jElapsedRealtime = this.zzs.zzav().elapsedRealtime();
        if (!this.zzs.zzf().zzu()) {
            this.zzb = null;
            this.zzs.zzaz().zzp(new zzjb(this, jElapsedRealtime));
        } else {
            zziw zziwVarZzz = zzz(activity);
            this.zzc = this.zzb;
            this.zzb = null;
            this.zzs.zzaz().zzp(new zzjc(this, zziwVarZzz, jElapsedRealtime));
        }
    }

    public final void zzu(Activity activity) throws IllegalStateException {
        synchronized (this.zzj) {
            this.zzi = true;
            if (activity != this.zze) {
                synchronized (this.zzj) {
                    this.zze = activity;
                    this.zzf = false;
                }
                if (this.zzs.zzf().zzu()) {
                    this.zzg = null;
                    this.zzs.zzaz().zzp(new zzjd(this));
                }
            }
        }
        if (!this.zzs.zzf().zzu()) {
            this.zzb = this.zzg;
            this.zzs.zzaz().zzp(new zzja(this));
        } else {
            zzA(activity, zzz(activity), false);
            zzd zzdVarZzd = this.zzs.zzd();
            zzdVarZzd.zzs.zzaz().zzp(new zzc(zzdVarZzd, zzdVarZzd.zzs.zzav().elapsedRealtime()));
        }
    }

    public final void zzv(Activity activity, Bundle bundle) {
        zziw zziwVar;
        if (!this.zzs.zzf().zzu() || bundle == null || (zziwVar = (zziw) this.zzd.get(activity)) == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putLong(PushConstants.CHANNEL_ID, zziwVar.zzc);
        bundle2.putString(AppMeasurementSdk.ConditionalUserProperty.NAME, zziwVar.zza);
        bundle2.putString("referrer_name", zziwVar.zzb);
        bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0077, code lost:
    
        if (r5.length() <= 100) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008a, code lost:
    
        if (r6.length() <= 100) goto L30;
     */
    @java.lang.Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zzw(android.app.Activity r4, java.lang.String r5, java.lang.String r6) throws java.lang.IllegalStateException {
        /*
            r3 = this;
            com.google.android.gms.measurement.internal.zzgk r0 = r3.zzs
            com.google.android.gms.measurement.internal.zzag r0 = r0.zzf()
            boolean r0 = r0.zzu()
            if (r0 != 0) goto L1c
            com.google.android.gms.measurement.internal.zzgk r0 = r3.zzs
            com.google.android.gms.measurement.internal.zzfa r0 = r0.zzay()
            com.google.android.gms.measurement.internal.zzey r1 = r0.zzl()
            java.lang.String r0 = "setCurrentScreen cannot be called while screen reporting is disabled."
            r1.zza(r0)
            return
        L1c:
            com.google.android.gms.measurement.internal.zziw r2 = r3.zzb
            if (r2 != 0) goto L30
            com.google.android.gms.measurement.internal.zzgk r0 = r3.zzs
            com.google.android.gms.measurement.internal.zzfa r0 = r0.zzay()
            com.google.android.gms.measurement.internal.zzey r1 = r0.zzl()
            java.lang.String r0 = "setCurrentScreen cannot be called while no activity active"
            r1.zza(r0)
            return
        L30:
            java.util.Map r0 = r3.zzd
            java.lang.Object r0 = r0.get(r4)
            if (r0 != 0) goto L48
            com.google.android.gms.measurement.internal.zzgk r0 = r3.zzs
            com.google.android.gms.measurement.internal.zzfa r0 = r0.zzay()
            com.google.android.gms.measurement.internal.zzey r1 = r0.zzl()
            java.lang.String r0 = "setCurrentScreen must be called with an activity in the activity lifecycle"
            r1.zza(r0)
            return
        L48:
            if (r6 != 0) goto L54
            java.lang.Class r1 = r4.getClass()
            java.lang.String r0 = "Activity"
            java.lang.String r6 = r3.zzl(r1, r0)
        L54:
            java.lang.String r0 = r2.zzb
            boolean r1 = com.google.android.gms.measurement.internal.zzix.zza(r0, r6)
            java.lang.String r0 = r2.zza
            boolean r0 = com.google.android.gms.measurement.internal.zzix.zza(r0, r5)
            if (r1 == 0) goto L64
            if (r0 != 0) goto Lea
        L64:
            r1 = 100
            if (r5 == 0) goto L79
            int r0 = r5.length()
            if (r0 <= 0) goto Ld2
            com.google.android.gms.measurement.internal.zzgk r0 = r3.zzs
            r0.zzf()
            int r0 = r5.length()
            if (r0 > r1) goto Ld2
        L79:
            if (r6 == 0) goto L8c
            int r0 = r6.length()
            if (r0 <= 0) goto Lba
            com.google.android.gms.measurement.internal.zzgk r0 = r3.zzs
            r0.zzf()
            int r0 = r6.length()
            if (r0 > r1) goto Lba
        L8c:
            com.google.android.gms.measurement.internal.zzgk r0 = r3.zzs
            com.google.android.gms.measurement.internal.zzfa r0 = r0.zzay()
            com.google.android.gms.measurement.internal.zzey r2 = r0.zzj()
            if (r5 != 0) goto Lb8
            java.lang.String r1 = "null"
        L9a:
            java.lang.String r0 = "Setting current screen to name, class"
            r2.zzc(r0, r1, r6)
            com.google.android.gms.measurement.internal.zziw r2 = new com.google.android.gms.measurement.internal.zziw
            com.google.android.gms.measurement.internal.zzgk r0 = r3.zzs
            com.google.android.gms.measurement.internal.zzlt r0 = r0.zzv()
            long r0 = r0.zzq()
            r2.<init>(r5, r6, r0)
            java.util.Map r0 = r3.zzd
            r0.put(r4, r2)
            r0 = 1
            r3.zzA(r4, r2, r0)
            return
        Lb8:
            r1 = r5
            goto L9a
        Lba:
            com.google.android.gms.measurement.internal.zzgk r0 = r3.zzs
            com.google.android.gms.measurement.internal.zzfa r0 = r0.zzay()
            com.google.android.gms.measurement.internal.zzey r2 = r0.zzl()
            int r0 = r6.length()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "Invalid class name length in setCurrentScreen. Length"
            r2.zzb(r0, r1)
            return
        Ld2:
            com.google.android.gms.measurement.internal.zzgk r0 = r3.zzs
            com.google.android.gms.measurement.internal.zzfa r0 = r0.zzay()
            com.google.android.gms.measurement.internal.zzey r2 = r0.zzl()
            int r0 = r5.length()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "Invalid screen name length in setCurrentScreen. Length"
            r2.zzb(r0, r1)
            return
        Lea:
            com.google.android.gms.measurement.internal.zzgk r0 = r3.zzs
            com.google.android.gms.measurement.internal.zzfa r0 = r0.zzay()
            com.google.android.gms.measurement.internal.zzey r1 = r0.zzl()
            java.lang.String r0 = "setCurrentScreen cannot be called with the same class and name"
            r1.zza(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzje.zzw(android.app.Activity, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0035, code lost:
    
        if (r2 > 100) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0067, code lost:
    
        if (r2 > 100) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zzx(android.os.Bundle r18, long r19) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzje.zzx(android.os.Bundle, long):void");
    }

    public final void zzy(String str, zziw zziwVar) {
        zzg();
        synchronized (this) {
            String str2 = this.zzl;
            if (str2 == null || str2.equals(str) || zziwVar != null) {
                this.zzl = str;
                this.zzk = zziwVar;
            }
        }
    }
}
