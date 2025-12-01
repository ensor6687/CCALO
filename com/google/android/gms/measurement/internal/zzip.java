package com.google.android.gms.measurement.internal;

import android.app.Application;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzof;
import com.google.android.gms.internal.measurement.zzoo;
import com.google.android.gms.internal.measurement.zzps;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.nimbusds.jose.jwk.source.JWKSourceBuilder;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlinx.coroutines.DebugKt;
import org.altbeacon.beacon.service.RangedBeacon;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzip extends zzf {
    protected zzio zza;
    final zzs zzb;
    protected boolean zzc;
    private zzhk zzd;
    private final Set zze;
    private boolean zzf;
    private final AtomicReference zzg;
    private final Object zzh;
    private zzai zzi;
    private int zzj;
    private final AtomicLong zzk;
    private long zzl;
    private int zzm;
    private final zzls zzn;

    protected zzip(zzgk zzgkVar) {
        super(zzgkVar);
        this.zze = new CopyOnWriteArraySet();
        this.zzh = new Object();
        this.zzc = true;
        this.zzn = new zzid(this);
        this.zzg = new AtomicReference();
        this.zzi = new zzai(null, null);
        this.zzj = 100;
        this.zzl = -1L;
        this.zzm = 100;
        this.zzk = new AtomicLong(0L);
        this.zzb = new zzs(zzgkVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzac, reason: merged with bridge method [inline-methods] */
    public final void zzC(Bundle bundle, long j) {
        if (TextUtils.isEmpty(this.zzs.zzh().zzm())) {
            zzS(bundle, 0, j);
        } else {
            this.zzs.zzay().zzl().zza("Using developer consent only; google app id found");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzad(Boolean bool, boolean z) throws IllegalStateException {
        zzg();
        zza();
        this.zzs.zzay().zzc().zzb("Setting app measurement enabled (FE)", bool);
        this.zzs.zzm().zzh(bool);
        if (z) {
            zzfp zzfpVarZzm = this.zzs.zzm();
            zzgk zzgkVar = zzfpVarZzm.zzs;
            zzfpVarZzm.zzg();
            SharedPreferences.Editor editorEdit = zzfpVarZzm.zza().edit();
            if (bool != null) {
                editorEdit.putBoolean("measurement_enabled_from_api", bool.booleanValue());
            } else {
                editorEdit.remove("measurement_enabled_from_api");
            }
            editorEdit.apply();
        }
        if (this.zzs.zzK() || !(bool == null || bool.booleanValue())) {
            zzae();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzae() throws IllegalStateException {
        zzg();
        String strZza = this.zzs.zzm().zzh.zza();
        if (strZza != null) {
            if ("unset".equals(strZza)) {
                zzaa("app", "_npa", null, this.zzs.zzav().currentTimeMillis());
            } else {
                zzaa("app", "_npa", Long.valueOf(true != "true".equals(strZza) ? 0L : 1L), this.zzs.zzav().currentTimeMillis());
            }
        }
        if (!this.zzs.zzJ() || !this.zzc) {
            this.zzs.zzay().zzc().zza("Updating Scion state (FE)");
            this.zzs.zzt().zzI();
            return;
        }
        this.zzs.zzay().zzc().zza("Recording app launch after enabling measurement for the first time (FE)");
        zzz();
        zzoo.zzc();
        if (this.zzs.zzf().zzs(null, zzen.zzae)) {
            this.zzs.zzu().zza.zza();
        }
        this.zzs.zzaz().zzp(new zzhs(this));
    }

    static /* bridge */ /* synthetic */ void zzv(zzip zzipVar, zzai zzaiVar, zzai zzaiVar2) {
        boolean z;
        zzah[] zzahVarArr = {zzah.ANALYTICS_STORAGE, zzah.AD_STORAGE};
        int i = 0;
        while (true) {
            if (i >= 2) {
                z = false;
                break;
            }
            zzah zzahVar = zzahVarArr[i];
            if (!zzaiVar2.zzi(zzahVar) && zzaiVar.zzi(zzahVar)) {
                z = true;
                break;
            }
            i++;
        }
        boolean zZzl = zzaiVar.zzl(zzaiVar2, zzah.ANALYTICS_STORAGE, zzah.AD_STORAGE);
        if (z || zZzl) {
            zzipVar.zzs.zzh().zzo();
        }
    }

    static /* synthetic */ void zzw(zzip zzipVar, zzai zzaiVar, int i, long j, boolean z, boolean z2) {
        zzipVar.zzg();
        zzipVar.zza();
        if (j <= zzipVar.zzl && zzai.zzj(zzipVar.zzm, i)) {
            zzipVar.zzs.zzay().zzi().zzb("Dropped out-of-date consent setting, proposed settings", zzaiVar);
            return;
        }
        zzfp zzfpVarZzm = zzipVar.zzs.zzm();
        zzgk zzgkVar = zzfpVarZzm.zzs;
        zzfpVarZzm.zzg();
        if (!zzfpVarZzm.zzl(i)) {
            zzipVar.zzs.zzay().zzi().zzb("Lower precedence consent source ignored, proposed source", Integer.valueOf(i));
            return;
        }
        SharedPreferences.Editor editorEdit = zzfpVarZzm.zza().edit();
        editorEdit.putString("consent_settings", zzaiVar.zzh());
        editorEdit.putInt("consent_source", i);
        editorEdit.apply();
        zzipVar.zzl = j;
        zzipVar.zzm = i;
        zzipVar.zzs.zzt().zzF(z);
        if (z2) {
            zzipVar.zzs.zzt().zzu(new AtomicReference());
        }
    }

    public final void zzA(String str, String str2, Bundle bundle) throws IllegalStateException {
        long jCurrentTimeMillis = this.zzs.zzav().currentTimeMillis();
        Preconditions.checkNotEmpty(str);
        Bundle bundle2 = new Bundle();
        bundle2.putString(AppMeasurementSdk.ConditionalUserProperty.NAME, str);
        bundle2.putLong(AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP, jCurrentTimeMillis);
        if (str2 != null) {
            bundle2.putString(AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_NAME, str2);
            bundle2.putBundle(AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_PARAMS, bundle);
        }
        this.zzs.zzaz().zzp(new zzhz(this, bundle2));
    }

    public final void zzB() {
        if (!(this.zzs.zzau().getApplicationContext() instanceof Application) || this.zza == null) {
            return;
        }
        ((Application) this.zzs.zzau().getApplicationContext()).unregisterActivityLifecycleCallbacks(this.zza);
    }

    final /* synthetic */ void zzD(Bundle bundle) {
        if (bundle == null) {
            this.zzs.zzm().zzr.zzb(new Bundle());
            return;
        }
        Bundle bundleZza = this.zzs.zzm().zzr.zza();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            if (obj != null && !(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Double)) {
                if (this.zzs.zzv().zzaf(obj)) {
                    this.zzs.zzv().zzN(this.zzn, null, 27, null, null, 0);
                }
                this.zzs.zzay().zzl().zzc("Invalid default event parameter type. Name, value", str, obj);
            } else if (zzlt.zzah(str)) {
                this.zzs.zzay().zzl().zzb("Invalid default event parameter name. Name", str);
            } else if (obj == null) {
                bundleZza.remove(str);
            } else {
                zzlt zzltVarZzv = this.zzs.zzv();
                this.zzs.zzf();
                if (zzltVarZzv.zzaa("param", str, 100, obj)) {
                    this.zzs.zzv().zzO(bundleZza, str, obj);
                }
            }
        }
        this.zzs.zzv();
        int iZzc = this.zzs.zzf().zzc();
        if (bundleZza.size() > iZzc) {
            int i = 0;
            for (String str2 : new TreeSet(bundleZza.keySet())) {
                i++;
                if (i > iZzc) {
                    bundleZza.remove(str2);
                }
            }
            this.zzs.zzv().zzN(this.zzn, null, 26, null, null, 0);
            this.zzs.zzay().zzl().zza("Too many default event parameters set. Discarding beyond event parameter limit");
        }
        this.zzs.zzm().zzr.zzb(bundleZza);
        this.zzs.zzt().zzH(bundleZza);
    }

    public final void zzE(String str, String str2, Bundle bundle) throws IllegalStateException {
        zzF(str, str2, bundle, true, true, this.zzs.zzav().currentTimeMillis());
    }

    public final void zzF(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) throws IllegalStateException {
        Bundle bundle2 = bundle;
        String str3 = str;
        if (str3 == null) {
            str3 = "app";
        }
        if (bundle2 == null) {
            bundle2 = new Bundle();
        }
        if (str2 == FirebaseAnalytics.Event.SCREEN_VIEW || (str2 != null && str2.equals(FirebaseAnalytics.Event.SCREEN_VIEW))) {
            this.zzs.zzs().zzx(bundle2, j);
            return;
        }
        boolean z3 = true;
        if (z2 && this.zzd != null && !zzlt.zzah(str2)) {
            z3 = false;
        }
        zzN(str3, str2, j, bundle2, z2, z3, z, null);
    }

    public final void zzG(String str, String str2, Bundle bundle, String str3) throws IllegalStateException {
        zzgk.zzO();
        zzN(DebugKt.DEBUG_PROPERTY_VALUE_AUTO, str2, this.zzs.zzav().currentTimeMillis(), bundle, false, true, true, str3);
    }

    final void zzH(String str, String str2, Bundle bundle) {
        zzg();
        zzI(str, str2, this.zzs.zzav().currentTimeMillis(), bundle);
    }

    final void zzI(String str, String str2, long j, Bundle bundle) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        zzg();
        boolean z = true;
        if (this.zzd != null && !zzlt.zzah(str2)) {
            z = false;
        }
        zzJ(str, str2, j, bundle, true, z, true, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected final void zzJ(java.lang.String r27, java.lang.String r28, long r29, android.os.Bundle r31, boolean r32, boolean r33, boolean r34, java.lang.String r35) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 1298
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzip.zzJ(java.lang.String, java.lang.String, long, android.os.Bundle, boolean, boolean, boolean, java.lang.String):void");
    }

    public final void zzK(zzhl zzhlVar) {
        zza();
        Preconditions.checkNotNull(zzhlVar);
        if (this.zze.add(zzhlVar)) {
            return;
        }
        this.zzs.zzay().zzk().zza("OnEventListener already registered");
    }

    public final void zzL(long j) throws IllegalStateException {
        this.zzg.set(null);
        this.zzs.zzaz().zzp(new zzhx(this, j));
    }

    final void zzM(long j, boolean z) {
        zzg();
        zza();
        this.zzs.zzay().zzc().zza("Resetting analytics data (FE)");
        zzku zzkuVarZzu = this.zzs.zzu();
        zzkuVarZzu.zzg();
        zzkt zzktVar = zzkuVarZzu.zza;
        zzkuVarZzu.zzb.zza();
        zzps.zzc();
        if (this.zzs.zzf().zzs(null, zzen.zzaI)) {
            this.zzs.zzh().zzo();
        }
        boolean zZzJ = this.zzs.zzJ();
        zzfp zzfpVarZzm = this.zzs.zzm();
        zzfpVarZzm.zzc.zzb(j);
        if (!TextUtils.isEmpty(zzfpVarZzm.zzs.zzm().zzo.zza())) {
            zzfpVarZzm.zzo.zzb(null);
        }
        zzoo.zzc();
        if (zzfpVarZzm.zzs.zzf().zzs(null, zzen.zzae)) {
            zzfpVarZzm.zzj.zzb(0L);
        }
        if (!zzfpVarZzm.zzs.zzf().zzv()) {
            zzfpVarZzm.zzi(!zZzJ);
        }
        zzfpVarZzm.zzp.zzb(null);
        zzfpVarZzm.zzq.zzb(0L);
        zzfpVarZzm.zzr.zzb(null);
        if (z) {
            this.zzs.zzt().zzC();
        }
        zzoo.zzc();
        if (this.zzs.zzf().zzs(null, zzen.zzae)) {
            this.zzs.zzu().zza.zza();
        }
        this.zzc = !zZzJ;
    }

    protected final void zzN(String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) throws IllegalStateException {
        Bundle bundle2 = new Bundle(bundle);
        for (String str4 : bundle2.keySet()) {
            Object obj = bundle2.get(str4);
            if (obj instanceof Bundle) {
                bundle2.putBundle(str4, new Bundle((Bundle) obj));
            } else {
                int i = 0;
                if (obj instanceof Parcelable[]) {
                    Parcelable[] parcelableArr = (Parcelable[]) obj;
                    while (i < parcelableArr.length) {
                        Parcelable parcelable = parcelableArr[i];
                        if (parcelable instanceof Bundle) {
                            parcelableArr[i] = new Bundle((Bundle) parcelable);
                        }
                        i++;
                    }
                } else if (obj instanceof List) {
                    List list = (List) obj;
                    while (i < list.size()) {
                        Object obj2 = list.get(i);
                        if (obj2 instanceof Bundle) {
                            list.set(i, new Bundle((Bundle) obj2));
                        }
                        i++;
                    }
                }
            }
        }
        this.zzs.zzaz().zzp(new zzhu(this, str, str2, j, bundle2, z, z2, z3, str3));
    }

    final void zzO(String str, String str2, long j, Object obj) throws IllegalStateException {
        this.zzs.zzaz().zzp(new zzhv(this, str, str2, obj, j));
    }

    final void zzP(String str) {
        this.zzg.set(str);
    }

    public final void zzQ(Bundle bundle) throws IllegalStateException {
        zzR(bundle, this.zzs.zzav().currentTimeMillis());
    }

    public final void zzR(Bundle bundle, long j) throws IllegalStateException {
        Preconditions.checkNotNull(bundle);
        Bundle bundle2 = new Bundle(bundle);
        if (!TextUtils.isEmpty(bundle2.getString("app_id"))) {
            this.zzs.zzay().zzk().zza("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove("app_id");
        Preconditions.checkNotNull(bundle2);
        zzhg.zza(bundle2, "app_id", String.class, null);
        zzhg.zza(bundle2, "origin", String.class, null);
        zzhg.zza(bundle2, AppMeasurementSdk.ConditionalUserProperty.NAME, String.class, null);
        zzhg.zza(bundle2, "value", Object.class, null);
        zzhg.zza(bundle2, AppMeasurementSdk.ConditionalUserProperty.TRIGGER_EVENT_NAME, String.class, null);
        zzhg.zza(bundle2, AppMeasurementSdk.ConditionalUserProperty.TRIGGER_TIMEOUT, Long.class, 0L);
        zzhg.zza(bundle2, AppMeasurementSdk.ConditionalUserProperty.TIMED_OUT_EVENT_NAME, String.class, null);
        zzhg.zza(bundle2, AppMeasurementSdk.ConditionalUserProperty.TIMED_OUT_EVENT_PARAMS, Bundle.class, null);
        zzhg.zza(bundle2, AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_EVENT_NAME, String.class, null);
        zzhg.zza(bundle2, AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_EVENT_PARAMS, Bundle.class, null);
        zzhg.zza(bundle2, AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE, Long.class, 0L);
        zzhg.zza(bundle2, AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_NAME, String.class, null);
        zzhg.zza(bundle2, AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_PARAMS, Bundle.class, null);
        Preconditions.checkNotEmpty(bundle2.getString(AppMeasurementSdk.ConditionalUserProperty.NAME));
        Preconditions.checkNotEmpty(bundle2.getString("origin"));
        Preconditions.checkNotNull(bundle2.get("value"));
        bundle2.putLong(AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP, j);
        String string = bundle2.getString(AppMeasurementSdk.ConditionalUserProperty.NAME);
        Object obj = bundle2.get("value");
        if (this.zzs.zzv().zzl(string) != 0) {
            this.zzs.zzay().zzd().zzb("Invalid conditional user property name", this.zzs.zzj().zzf(string));
            return;
        }
        if (this.zzs.zzv().zzd(string, obj) != 0) {
            this.zzs.zzay().zzd().zzc("Invalid conditional user property value", this.zzs.zzj().zzf(string), obj);
            return;
        }
        Object objZzB = this.zzs.zzv().zzB(string, obj);
        if (objZzB == null) {
            this.zzs.zzay().zzd().zzc("Unable to normalize conditional user property value", this.zzs.zzj().zzf(string), obj);
            return;
        }
        zzhg.zzb(bundle2, objZzB);
        long j2 = bundle2.getLong(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_TIMEOUT);
        if (!TextUtils.isEmpty(bundle2.getString(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_EVENT_NAME))) {
            this.zzs.zzf();
            if (j2 > 15552000000L || j2 < 1) {
                this.zzs.zzay().zzd().zzc("Invalid conditional user property timeout", this.zzs.zzj().zzf(string), Long.valueOf(j2));
                return;
            }
        }
        long j3 = bundle2.getLong(AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE);
        this.zzs.zzf();
        if (j3 > 15552000000L || j3 < 1) {
            this.zzs.zzay().zzd().zzc("Invalid conditional user property time to live", this.zzs.zzj().zzf(string), Long.valueOf(j3));
        } else {
            this.zzs.zzaz().zzp(new zzhy(this, bundle2));
        }
    }

    public final void zzS(Bundle bundle, int i, long j) {
        zza();
        String strZzg = zzai.zzg(bundle);
        if (strZzg != null) {
            this.zzs.zzay().zzl().zzb("Ignoring invalid consent setting", strZzg);
            this.zzs.zzay().zzl().zza("Valid consent values are 'granted', 'denied'");
        }
        zzT(zzai.zza(bundle), i, j);
    }

    public final void zzT(zzai zzaiVar, int i, long j) {
        zzai zzaiVar2;
        boolean z;
        boolean zZzk;
        boolean z2;
        zzai zzaiVarZzd = zzaiVar;
        zza();
        if (i != -10 && zzaiVarZzd.zze() == null && zzaiVarZzd.zzf() == null) {
            this.zzs.zzay().zzl().zza("Discarding empty consent settings");
            return;
        }
        synchronized (this.zzh) {
            zzaiVar2 = this.zzi;
            z = false;
            if (zzai.zzj(i, this.zzj)) {
                zZzk = zzaiVarZzd.zzk(this.zzi);
                if (zzaiVarZzd.zzi(zzah.ANALYTICS_STORAGE) && !this.zzi.zzi(zzah.ANALYTICS_STORAGE)) {
                    z = true;
                }
                zzaiVarZzd = zzaiVarZzd.zzd(this.zzi);
                this.zzi = zzaiVarZzd;
                this.zzj = i;
                z2 = z;
                z = true;
            } else {
                zZzk = false;
                z2 = false;
            }
        }
        if (!z) {
            this.zzs.zzay().zzi().zzb("Ignoring lower-priority consent settings, proposed settings", zzaiVarZzd);
            return;
        }
        long andIncrement = this.zzk.getAndIncrement();
        if (zZzk) {
            this.zzg.set(null);
            this.zzs.zzaz().zzq(new zzij(this, zzaiVarZzd, j, i, andIncrement, z2, zzaiVar2));
            return;
        }
        zzik zzikVar = new zzik(this, zzaiVarZzd, i, andIncrement, z2, zzaiVar2);
        if (i == 30 || i == -10) {
            this.zzs.zzaz().zzq(zzikVar);
        } else {
            this.zzs.zzaz().zzp(zzikVar);
        }
    }

    public final void zzU(final Bundle bundle, final long j) throws IllegalStateException {
        zzof.zzc();
        if (this.zzs.zzf().zzs(null, zzen.zzal)) {
            this.zzs.zzaz().zzq(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzho
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzC(bundle, j);
                }
            });
        } else {
            zzC(bundle, j);
        }
    }

    public final void zzV(zzhk zzhkVar) {
        zzhk zzhkVar2;
        zzg();
        zza();
        if (zzhkVar != null && zzhkVar != (zzhkVar2 = this.zzd)) {
            Preconditions.checkState(zzhkVar2 == null, "EventInterceptor already set.");
        }
        this.zzd = zzhkVar;
    }

    public final void zzW(Boolean bool) throws IllegalStateException {
        zza();
        this.zzs.zzaz().zzp(new zzii(this, bool));
    }

    final void zzX(zzai zzaiVar) {
        zzg();
        boolean z = (zzaiVar.zzi(zzah.ANALYTICS_STORAGE) && zzaiVar.zzi(zzah.AD_STORAGE)) || this.zzs.zzt().zzM();
        if (z != this.zzs.zzK()) {
            this.zzs.zzG(z);
            zzfp zzfpVarZzm = this.zzs.zzm();
            zzgk zzgkVar = zzfpVarZzm.zzs;
            zzfpVarZzm.zzg();
            Boolean boolValueOf = zzfpVarZzm.zza().contains("measurement_enabled_from_api") ? Boolean.valueOf(zzfpVarZzm.zza().getBoolean("measurement_enabled_from_api", true)) : null;
            if (!z || boolValueOf == null || boolValueOf.booleanValue()) {
                zzad(Boolean.valueOf(z), false);
            }
        }
    }

    public final void zzY(String str, String str2, Object obj, boolean z) throws IllegalStateException {
        zzZ(DebugKt.DEBUG_PROPERTY_VALUE_AUTO, "_ldl", obj, true, this.zzs.zzav().currentTimeMillis());
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final void zzaa(java.lang.String r13, java.lang.String r14, java.lang.Object r15, long r16) {
        /*
            r12 = this;
            r10 = r15
            r11 = r13
            com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r11)
            com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r14)
            r12.zzg()
            r12.zza()
            java.lang.String r0 = "allow_personalized_ads"
            boolean r0 = r0.equals(r14)
            if (r0 == 0) goto L7b
            boolean r0 = r10 instanceof java.lang.String
            java.lang.String r7 = "_npa"
            if (r0 == 0) goto L6b
            r1 = r10
            java.lang.String r1 = (java.lang.String) r1
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L6b
            java.util.Locale r0 = java.util.Locale.ENGLISH
            java.lang.String r0 = r1.toLowerCase(r0)
            java.lang.String r6 = "false"
            boolean r1 = r6.equals(r0)
            r4 = 1
            r0 = 1
            if (r0 == r1) goto L69
            r0 = 0
        L38:
            java.lang.Long r10 = java.lang.Long.valueOf(r0)
            com.google.android.gms.measurement.internal.zzgk r0 = r12.zzs
            com.google.android.gms.measurement.internal.zzfp r0 = r0.zzm()
            com.google.android.gms.measurement.internal.zzfo r3 = r0.zzh
            long r1 = r10.longValue()
            int r0 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r0 != 0) goto L4e
            java.lang.String r6 = "true"
        L4e:
            r3.zzb(r6)
        L51:
            com.google.android.gms.measurement.internal.zzgk r0 = r12.zzs
            boolean r0 = r0.zzJ()
            if (r0 != 0) goto L7d
            com.google.android.gms.measurement.internal.zzgk r0 = r12.zzs
            com.google.android.gms.measurement.internal.zzfa r0 = r0.zzay()
            com.google.android.gms.measurement.internal.zzey r1 = r0.zzj()
            java.lang.String r0 = "User property not set since app measurement is disabled"
            r1.zza(r0)
            return
        L69:
            r0 = r4
            goto L38
        L6b:
            if (r10 != 0) goto L7b
            com.google.android.gms.measurement.internal.zzgk r0 = r12.zzs
            com.google.android.gms.measurement.internal.zzfp r0 = r0.zzm()
            com.google.android.gms.measurement.internal.zzfo r1 = r0.zzh
            java.lang.String r0 = "unset"
            r1.zzb(r0)
            goto L51
        L7b:
            r7 = r14
            goto L51
        L7d:
            com.google.android.gms.measurement.internal.zzgk r0 = r12.zzs
            boolean r0 = r0.zzM()
            if (r0 != 0) goto L86
            return
        L86:
            com.google.android.gms.measurement.internal.zzlo r6 = new com.google.android.gms.measurement.internal.zzlo
            r8 = r16
            r6.<init>(r7, r8, r10, r11)
            com.google.android.gms.measurement.internal.zzgk r0 = r12.zzs
            com.google.android.gms.measurement.internal.zzke r0 = r0.zzt()
            r0.zzK(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzip.zzaa(java.lang.String, java.lang.String, java.lang.Object, long):void");
    }

    public final void zzab(zzhl zzhlVar) {
        zza();
        Preconditions.checkNotNull(zzhlVar);
        if (this.zze.remove(zzhlVar)) {
            return;
        }
        this.zzs.zzay().zzk().zza("OnEventListener had not been registered");
    }

    @Override // com.google.android.gms.measurement.internal.zzf
    protected final boolean zzf() {
        return false;
    }

    public final int zzh(String str) {
        Preconditions.checkNotEmpty(str);
        this.zzs.zzf();
        return 25;
    }

    public final Boolean zzi() {
        AtomicReference atomicReference = new AtomicReference();
        return (Boolean) this.zzs.zzaz().zzd(atomicReference, JWKSourceBuilder.DEFAULT_CACHE_REFRESH_TIMEOUT, "boolean test flag value", new zzib(this, atomicReference));
    }

    public final Double zzj() {
        AtomicReference atomicReference = new AtomicReference();
        return (Double) this.zzs.zzaz().zzd(atomicReference, JWKSourceBuilder.DEFAULT_CACHE_REFRESH_TIMEOUT, "double test flag value", new zzih(this, atomicReference));
    }

    public final Integer zzl() {
        AtomicReference atomicReference = new AtomicReference();
        return (Integer) this.zzs.zzaz().zzd(atomicReference, JWKSourceBuilder.DEFAULT_CACHE_REFRESH_TIMEOUT, "int test flag value", new zzig(this, atomicReference));
    }

    public final Long zzm() {
        AtomicReference atomicReference = new AtomicReference();
        return (Long) this.zzs.zzaz().zzd(atomicReference, JWKSourceBuilder.DEFAULT_CACHE_REFRESH_TIMEOUT, "long test flag value", new zzif(this, atomicReference));
    }

    public final String zzo() {
        return (String) this.zzg.get();
    }

    public final String zzp() {
        zziw zziwVarZzi = this.zzs.zzs().zzi();
        if (zziwVarZzi != null) {
            return zziwVarZzi.zzb;
        }
        return null;
    }

    public final String zzq() {
        zziw zziwVarZzi = this.zzs.zzs().zzi();
        if (zziwVarZzi != null) {
            return zziwVarZzi.zza;
        }
        return null;
    }

    public final String zzr() {
        AtomicReference atomicReference = new AtomicReference();
        return (String) this.zzs.zzaz().zzd(atomicReference, JWKSourceBuilder.DEFAULT_CACHE_REFRESH_TIMEOUT, "String test flag value", new zzie(this, atomicReference));
    }

    public final ArrayList zzs(String str, String str2) {
        if (this.zzs.zzaz().zzs()) {
            this.zzs.zzay().zzd().zza("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList(0);
        }
        this.zzs.zzaw();
        if (zzab.zza()) {
            this.zzs.zzay().zzd().zza("Cannot get conditional user properties from main thread");
            return new ArrayList(0);
        }
        AtomicReference atomicReference = new AtomicReference();
        this.zzs.zzaz().zzd(atomicReference, RangedBeacon.DEFAULT_MAX_TRACKING_AGE, "get conditional user properties", new zzia(this, atomicReference, null, str, str2));
        List list = (List) atomicReference.get();
        if (list != null) {
            return zzlt.zzH(list);
        }
        this.zzs.zzay().zzd().zzb("Timed out waiting for get conditional user properties", null);
        return new ArrayList();
    }

    public final List zzt(boolean z) {
        zza();
        this.zzs.zzay().zzj().zza("Getting user properties (FE)");
        if (this.zzs.zzaz().zzs()) {
            this.zzs.zzay().zzd().zza("Cannot get all user properties from analytics worker thread");
            return Collections.emptyList();
        }
        this.zzs.zzaw();
        if (zzab.zza()) {
            this.zzs.zzay().zzd().zza("Cannot get all user properties from main thread");
            return Collections.emptyList();
        }
        AtomicReference atomicReference = new AtomicReference();
        this.zzs.zzaz().zzd(atomicReference, RangedBeacon.DEFAULT_MAX_TRACKING_AGE, "get user properties", new zzhw(this, atomicReference, z));
        List list = (List) atomicReference.get();
        if (list != null) {
            return list;
        }
        this.zzs.zzay().zzd().zzb("Timed out waiting for get user properties, includeInternal", Boolean.valueOf(z));
        return Collections.emptyList();
    }

    public final Map zzu(String str, String str2, boolean z) {
        if (this.zzs.zzaz().zzs()) {
            this.zzs.zzay().zzd().zza("Cannot get user properties from analytics worker thread");
            return Collections.emptyMap();
        }
        this.zzs.zzaw();
        if (zzab.zza()) {
            this.zzs.zzay().zzd().zza("Cannot get user properties from main thread");
            return Collections.emptyMap();
        }
        AtomicReference atomicReference = new AtomicReference();
        this.zzs.zzaz().zzd(atomicReference, RangedBeacon.DEFAULT_MAX_TRACKING_AGE, "get user properties", new zzic(this, atomicReference, null, str, str2, z));
        List<zzlo> list = (List) atomicReference.get();
        if (list == null) {
            this.zzs.zzay().zzd().zzb("Timed out waiting for handle get user properties, includeInternal", Boolean.valueOf(z));
            return Collections.emptyMap();
        }
        ArrayMap arrayMap = new ArrayMap(list.size());
        for (zzlo zzloVar : list) {
            Object objZza = zzloVar.zza();
            if (objZza != null) {
                arrayMap.put(zzloVar.zzb, objZza);
            }
        }
        return arrayMap;
    }

    public final void zzz() {
        zzg();
        zza();
        if (this.zzs.zzM()) {
            if (this.zzs.zzf().zzs(null, zzen.zzY)) {
                zzag zzagVarZzf = this.zzs.zzf();
                zzagVarZzf.zzs.zzaw();
                Boolean boolZzk = zzagVarZzf.zzk("google_analytics_deferred_deep_link_enabled");
                if (boolZzk != null && boolZzk.booleanValue()) {
                    this.zzs.zzay().zzc().zza("Deferred Deep Link feature enabled.");
                    this.zzs.zzaz().zzp(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzhr
                        @Override // java.lang.Runnable
                        public final void run() throws IllegalStateException {
                            zzip zzipVar = this.zza;
                            zzipVar.zzg();
                            if (zzipVar.zzs.zzm().zzm.zzb()) {
                                zzipVar.zzs.zzay().zzc().zza("Deferred Deep Link already retrieved. Not fetching again.");
                                return;
                            }
                            long jZza = zzipVar.zzs.zzm().zzn.zza();
                            zzipVar.zzs.zzm().zzn.zzb(1 + jZza);
                            zzipVar.zzs.zzf();
                            if (jZza < 5) {
                                zzipVar.zzs.zzE();
                            } else {
                                zzipVar.zzs.zzay().zzk().zza("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
                                zzipVar.zzs.zzm().zzm.zza(true);
                            }
                        }
                    });
                }
            }
            this.zzs.zzt().zzq();
            this.zzc = false;
            zzfp zzfpVarZzm = this.zzs.zzm();
            zzfpVarZzm.zzg();
            String string = zzfpVarZzm.zza().getString("previous_os_version", null);
            zzfpVarZzm.zzs.zzg().zzu();
            String str = Build.VERSION.RELEASE;
            if (!TextUtils.isEmpty(str) && !str.equals(string)) {
                SharedPreferences.Editor editorEdit = zzfpVarZzm.zza().edit();
                editorEdit.putString("previous_os_version", str);
                editorEdit.apply();
            }
            if (TextUtils.isEmpty(string)) {
                return;
            }
            this.zzs.zzg().zzu();
            if (string.equals(Build.VERSION.RELEASE)) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_po", string);
            zzH(DebugKt.DEBUG_PROPERTY_VALUE_AUTO, "_ou", bundle);
        }
    }

    public final void zzZ(String str, String str2, Object obj, boolean z, long j) throws IllegalStateException {
        int iZzl;
        String str3 = str;
        if (str3 == null) {
            str3 = "app";
        }
        if (z) {
            iZzl = this.zzs.zzv().zzl(str2);
        } else {
            zzlt zzltVarZzv = this.zzs.zzv();
            iZzl = 6;
            if (zzltVarZzv.zzac("user property", str2)) {
                if (zzltVarZzv.zzZ("user property", zzhj.zza, null, str2)) {
                    zzltVarZzv.zzs.zzf();
                    if (zzltVarZzv.zzY("user property", 24, str2)) {
                        iZzl = 0;
                    }
                } else {
                    iZzl = 15;
                }
            }
        }
        if (iZzl != 0) {
            zzlt zzltVarZzv2 = this.zzs.zzv();
            this.zzs.zzf();
            this.zzs.zzv().zzN(this.zzn, null, iZzl, "_ev", zzltVarZzv2.zzD(str2, 24, true), str2 != null ? str2.length() : 0);
        } else {
            if (obj == null) {
                zzO(str3, str2, j, null);
                return;
            }
            int iZzd = this.zzs.zzv().zzd(str2, obj);
            if (iZzd != 0) {
                zzlt zzltVarZzv3 = this.zzs.zzv();
                this.zzs.zzf();
                this.zzs.zzv().zzN(this.zzn, null, iZzd, "_ev", zzltVarZzv3.zzD(str2, 24, true), ((obj instanceof String) || (obj instanceof CharSequence)) ? obj.toString().length() : 0);
            } else {
                Object objZzB = this.zzs.zzv().zzB(str2, obj);
                if (objZzB != null) {
                    zzO(str3, str2, j, objZzB);
                }
            }
        }
    }
}
