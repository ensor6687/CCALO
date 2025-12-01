package com.google.android.gms.measurement.internal;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.auth.api.credentials.CredentialsApi;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.ProcessUtils;
import com.google.android.gms.common.wrappers.Wrappers;
import java.lang.reflect.InvocationTargetException;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzag extends zzhd {
    private Boolean zza;
    private zzaf zzb;
    private Boolean zzc;

    zzag(zzgk zzgkVar) {
        super(zzgkVar);
        this.zzb = new zzaf() { // from class: com.google.android.gms.measurement.internal.zzae
            @Override // com.google.android.gms.measurement.internal.zzaf
            public final String zza(String str, String str2) {
                return null;
            }
        };
    }

    public static final long zzA() {
        return ((Long) zzen.zzC.zza(null)).longValue();
    }

    private final String zzB(String str, String str2) {
        try {
            String str3 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, "");
            Preconditions.checkNotNull(str3);
            return str3;
        } catch (ClassNotFoundException e) {
            this.zzs.zzay().zzd().zzb("Could not find SystemProperties class", e);
            return "";
        } catch (IllegalAccessException e2) {
            this.zzs.zzay().zzd().zzb("Could not access SystemProperties.get()", e2);
            return "";
        } catch (NoSuchMethodException e3) {
            this.zzs.zzay().zzd().zzb("Could not find SystemProperties.get() method", e3);
            return "";
        } catch (InvocationTargetException e4) {
            this.zzs.zzay().zzd().zzb("SystemProperties.get() threw an exception", e4);
            return "";
        }
    }

    public static final long zzz() {
        return ((Long) zzen.zzc.zza(null)).longValue();
    }

    public final double zza(String str, zzem zzemVar) {
        if (str == null) {
            return ((Double) zzemVar.zza(null)).doubleValue();
        }
        String strZza = this.zzb.zza(str, zzemVar.zzb());
        if (TextUtils.isEmpty(strZza)) {
            return ((Double) zzemVar.zza(null)).doubleValue();
        }
        try {
            return ((Double) zzemVar.zza(Double.valueOf(Double.parseDouble(strZza)))).doubleValue();
        } catch (NumberFormatException unused) {
            return ((Double) zzemVar.zza(null)).doubleValue();
        }
    }

    final int zzb(String str) {
        return zzf(str, zzen.zzG, 500, CredentialsApi.CREDENTIAL_PICKER_REQUEST_CODE);
    }

    public final int zzc() {
        zzlt zzltVarZzv = this.zzs.zzv();
        Boolean boolZzj = zzltVarZzv.zzs.zzt().zzj();
        if (zzltVarZzv.zzm() < 201500) {
            return (boolZzj == null || boolZzj.booleanValue()) ? 25 : 100;
        }
        return 100;
    }

    public final int zzd(String str) {
        return zzf(str, zzen.zzH, 25, 100);
    }

    public final int zze(String str, zzem zzemVar) {
        if (str == null) {
            return ((Integer) zzemVar.zza(null)).intValue();
        }
        String strZza = this.zzb.zza(str, zzemVar.zzb());
        if (TextUtils.isEmpty(strZza)) {
            return ((Integer) zzemVar.zza(null)).intValue();
        }
        try {
            return ((Integer) zzemVar.zza(Integer.valueOf(Integer.parseInt(strZza)))).intValue();
        } catch (NumberFormatException unused) {
            return ((Integer) zzemVar.zza(null)).intValue();
        }
    }

    public final int zzf(String str, zzem zzemVar, int i, int i2) {
        return Math.max(Math.min(zze(str, zzemVar), i2), i);
    }

    public final long zzh() {
        this.zzs.zzaw();
        return 64000L;
    }

    public final long zzi(String str, zzem zzemVar) {
        if (str == null) {
            return ((Long) zzemVar.zza(null)).longValue();
        }
        String strZza = this.zzb.zza(str, zzemVar.zzb());
        if (TextUtils.isEmpty(strZza)) {
            return ((Long) zzemVar.zza(null)).longValue();
        }
        try {
            return ((Long) zzemVar.zza(Long.valueOf(Long.parseLong(strZza)))).longValue();
        } catch (NumberFormatException unused) {
            return ((Long) zzemVar.zza(null)).longValue();
        }
    }

    final Bundle zzj() {
        try {
            if (this.zzs.zzau().getPackageManager() == null) {
                this.zzs.zzay().zzd().zza("Failed to load metadata: PackageManager is null");
                return null;
            }
            ApplicationInfo applicationInfo = Wrappers.packageManager(this.zzs.zzau()).getApplicationInfo(this.zzs.zzau().getPackageName(), 128);
            if (applicationInfo != null) {
                return applicationInfo.metaData;
            }
            this.zzs.zzay().zzd().zza("Failed to load metadata: ApplicationInfo is null");
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            this.zzs.zzay().zzd().zzb("Failed to load metadata: Package name not found", e);
            return null;
        }
    }

    final Boolean zzk(String str) {
        Preconditions.checkNotEmpty(str);
        Bundle bundleZzj = zzj();
        if (bundleZzj == null) {
            this.zzs.zzay().zzd().zza("Failed to load metadata: Metadata bundle is null");
            return null;
        }
        if (bundleZzj.containsKey(str)) {
            return Boolean.valueOf(bundleZzj.getBoolean(str));
        }
        return null;
    }

    public final String zzl() {
        return zzB("debug.firebase.analytics.app", "");
    }

    public final String zzm() {
        return zzB("debug.deferred.deeplink", "");
    }

    final String zzn() {
        this.zzs.zzaw();
        return "FA";
    }

    public final String zzo(String str, zzem zzemVar) {
        return str == null ? (String) zzemVar.zza(null) : (String) zzemVar.zza(this.zzb.zza(str, zzemVar.zzb()));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final java.util.List zzp(java.lang.String r5) throws android.content.res.Resources.NotFoundException {
        /*
            r4 = this;
            java.lang.String r2 = "analytics.safelisted_events"
            com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r2)
            android.os.Bundle r1 = r4.zzj()
            r3 = 0
            if (r1 != 0) goto L1f
            com.google.android.gms.measurement.internal.zzgk r0 = r4.zzs
            com.google.android.gms.measurement.internal.zzfa r0 = r0.zzay()
            com.google.android.gms.measurement.internal.zzey r1 = r0.zzd()
            java.lang.String r0 = "Failed to load metadata: Metadata bundle is null"
            r1.zza(r0)
        L1b:
            r2 = r3
        L1c:
            if (r2 == 0) goto L59
            goto L2f
        L1f:
            boolean r0 = r1.containsKey(r2)
            if (r0 != 0) goto L26
            goto L1b
        L26:
            int r0 = r1.getInt(r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            goto L1c
        L2f:
            com.google.android.gms.measurement.internal.zzgk r0 = r4.zzs     // Catch: android.content.res.Resources.NotFoundException -> L49
            android.content.Context r0 = r0.zzau()     // Catch: android.content.res.Resources.NotFoundException -> L49
            android.content.res.Resources r1 = r0.getResources()     // Catch: android.content.res.Resources.NotFoundException -> L49
            int r0 = r2.intValue()     // Catch: android.content.res.Resources.NotFoundException -> L49
            java.lang.String[] r0 = r1.getStringArray(r0)     // Catch: android.content.res.Resources.NotFoundException -> L49
            if (r0 != 0) goto L44
            return r3
        L44:
            java.util.List r0 = java.util.Arrays.asList(r0)     // Catch: android.content.res.Resources.NotFoundException -> L49
            return r0
        L49:
            r2 = move-exception
            com.google.android.gms.measurement.internal.zzgk r0 = r4.zzs
            com.google.android.gms.measurement.internal.zzfa r0 = r0.zzay()
            com.google.android.gms.measurement.internal.zzey r1 = r0.zzd()
            java.lang.String r0 = "Failed to load string array from metadata: resource not found"
            r1.zzb(r0, r2)
        L59:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzag.zzp(java.lang.String):java.util.List");
    }

    final void zzq(zzaf zzafVar) {
        this.zzb = zzafVar;
    }

    public final boolean zzr() {
        Boolean boolZzk = zzk("google_analytics_adid_collection_enabled");
        return boolZzk == null || boolZzk.booleanValue();
    }

    public final boolean zzs(String str, zzem zzemVar) {
        if (str == null) {
            return ((Boolean) zzemVar.zza(null)).booleanValue();
        }
        String strZza = this.zzb.zza(str, zzemVar.zzb());
        return TextUtils.isEmpty(strZza) ? ((Boolean) zzemVar.zza(null)).booleanValue() : ((Boolean) zzemVar.zza(Boolean.valueOf("1".equals(strZza)))).booleanValue();
    }

    public final boolean zzt(String str) {
        return "1".equals(this.zzb.zza(str, "gaia_collection_enabled"));
    }

    public final boolean zzu() {
        Boolean boolZzk = zzk("google_analytics_automatic_screen_reporting_enabled");
        return boolZzk == null || boolZzk.booleanValue();
    }

    public final boolean zzv() {
        this.zzs.zzaw();
        Boolean boolZzk = zzk("firebase_analytics_collection_deactivated");
        return boolZzk != null && boolZzk.booleanValue();
    }

    public final boolean zzw(String str) {
        return "1".equals(this.zzb.zza(str, "measurement.event_sampling_enabled"));
    }

    final boolean zzx() {
        if (this.zza == null) {
            Boolean boolZzk = zzk("app_measurement_lite");
            this.zza = boolZzk;
            if (boolZzk == null) {
                this.zza = false;
            }
        }
        return this.zza.booleanValue() || !this.zzs.zzN();
    }

    @EnsuresNonNull({"this.isMainProcess"})
    public final boolean zzy() {
        if (this.zzc == null) {
            synchronized (this) {
                if (this.zzc == null) {
                    ApplicationInfo applicationInfo = this.zzs.zzau().getApplicationInfo();
                    String myProcessName = ProcessUtils.getMyProcessName();
                    if (applicationInfo != null) {
                        String str = applicationInfo.processName;
                        boolean z = false;
                        if (str != null && str.equals(myProcessName)) {
                            z = true;
                        }
                        this.zzc = Boolean.valueOf(z);
                    }
                    if (this.zzc == null) {
                        this.zzc = Boolean.TRUE;
                        this.zzs.zzay().zzd().zza("My process not in the list of running processes");
                    }
                }
            }
        }
        return this.zzc.booleanValue();
    }
}
