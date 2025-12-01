package com.google.android.gms.measurement.internal;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.measurement.zzoc;
import java.net.URL;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.checkerframework.dataflow.qual.Pure;
import org.checkerframework.dataflow.qual.SideEffectFree;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzgk implements zzhf {
    private static volatile zzgk zzd = null;
    private zzer zzA;
    private Boolean zzC;
    private long zzD;
    private volatile Boolean zzE;
    private volatile boolean zzF;
    private int zzG;
    protected Boolean zza;
    protected Boolean zzb;
    final long zzc;
    private final Context zze;
    private final String zzf;
    private final String zzg;
    private final String zzh;
    private final boolean zzi;
    private final zzab zzj;
    private final zzag zzk;
    private final zzfp zzl;
    private final zzfa zzm;
    private final zzgh zzn;
    private final zzku zzo;
    private final zzlt zzp;
    private final zzev zzq;
    private final Clock zzr;
    private final zzje zzs;
    private final zzip zzt;
    private final zzd zzu;
    private final zzit zzv;
    private final String zzw;
    private zzet zzx;
    private zzke zzy;
    private zzaq zzz;
    private boolean zzB = false;
    private final AtomicInteger zzH = new AtomicInteger(0);

    zzgk(zzhn zzhnVar) throws IllegalStateException {
        Bundle bundle;
        Preconditions.checkNotNull(zzhnVar);
        Context context = zzhnVar.zza;
        zzab zzabVar = new zzab(context);
        this.zzj = zzabVar;
        zzek.zza = zzabVar;
        this.zze = context;
        this.zzf = zzhnVar.zzb;
        this.zzg = zzhnVar.zzc;
        this.zzh = zzhnVar.zzd;
        this.zzi = zzhnVar.zzh;
        this.zzE = zzhnVar.zze;
        this.zzw = zzhnVar.zzj;
        this.zzF = true;
        com.google.android.gms.internal.measurement.zzcl zzclVar = zzhnVar.zzg;
        if (zzclVar != null && (bundle = zzclVar.zzg) != null) {
            Object obj = bundle.get("measurementEnabled");
            if (obj instanceof Boolean) {
                this.zza = (Boolean) obj;
            }
            Object obj2 = zzclVar.zzg.get("measurementDeactivated");
            if (obj2 instanceof Boolean) {
                this.zzb = (Boolean) obj2;
            }
        }
        com.google.android.gms.internal.measurement.zzhy.zze(context);
        Clock defaultClock = DefaultClock.getInstance();
        this.zzr = defaultClock;
        Long l = zzhnVar.zzi;
        this.zzc = l != null ? l.longValue() : defaultClock.currentTimeMillis();
        this.zzk = new zzag(this);
        zzfp zzfpVar = new zzfp(this);
        zzfpVar.zzv();
        this.zzl = zzfpVar;
        zzfa zzfaVar = new zzfa(this);
        zzfaVar.zzv();
        this.zzm = zzfaVar;
        zzlt zzltVar = new zzlt(this);
        zzltVar.zzv();
        this.zzp = zzltVar;
        this.zzq = new zzev(new zzhm(zzhnVar, this));
        this.zzu = new zzd(this);
        zzje zzjeVar = new zzje(this);
        zzjeVar.zzb();
        this.zzs = zzjeVar;
        zzip zzipVar = new zzip(this);
        zzipVar.zzb();
        this.zzt = zzipVar;
        zzku zzkuVar = new zzku(this);
        zzkuVar.zzb();
        this.zzo = zzkuVar;
        zzit zzitVar = new zzit(this);
        zzitVar.zzv();
        this.zzv = zzitVar;
        zzgh zzghVar = new zzgh(this);
        zzghVar.zzv();
        this.zzn = zzghVar;
        com.google.android.gms.internal.measurement.zzcl zzclVar2 = zzhnVar.zzg;
        boolean z = zzclVar2 == null || zzclVar2.zzb == 0;
        if (context.getApplicationContext() instanceof Application) {
            zzip zzipVarZzq = zzq();
            if (zzipVarZzq.zzs.zze.getApplicationContext() instanceof Application) {
                Application application = (Application) zzipVarZzq.zzs.zze.getApplicationContext();
                if (zzipVarZzq.zza == null) {
                    zzipVarZzq.zza = new zzio(zzipVarZzq, null);
                }
                if (z) {
                    application.unregisterActivityLifecycleCallbacks(zzipVarZzq.zza);
                    application.registerActivityLifecycleCallbacks(zzipVarZzq.zza);
                    zzipVarZzq.zzs.zzay().zzj().zza("Registered activity lifecycle callback");
                }
            }
        } else {
            zzay().zzk().zza("Application context is not an Application");
        }
        zzghVar.zzp(new zzgj(this, zzhnVar));
    }

    static /* bridge */ /* synthetic */ void zzA(zzgk zzgkVar, zzhn zzhnVar) {
        zzgkVar.zzaz().zzg();
        zzgkVar.zzk.zzn();
        zzaq zzaqVar = new zzaq(zzgkVar);
        zzaqVar.zzv();
        zzgkVar.zzz = zzaqVar;
        zzer zzerVar = new zzer(zzgkVar, zzhnVar.zzf);
        zzerVar.zzb();
        zzgkVar.zzA = zzerVar;
        zzet zzetVar = new zzet(zzgkVar);
        zzetVar.zzb();
        zzgkVar.zzx = zzetVar;
        zzke zzkeVar = new zzke(zzgkVar);
        zzkeVar.zzb();
        zzgkVar.zzy = zzkeVar;
        zzgkVar.zzp.zzw();
        zzgkVar.zzl.zzw();
        zzgkVar.zzA.zzc();
        zzey zzeyVarZzi = zzgkVar.zzay().zzi();
        zzgkVar.zzk.zzh();
        zzeyVarZzi.zzb("App measurement initialized, version", 64000L);
        zzgkVar.zzay().zzi().zza("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
        String strZzl = zzerVar.zzl();
        if (TextUtils.isEmpty(zzgkVar.zzf)) {
            if (zzgkVar.zzv().zzae(strZzl)) {
                zzgkVar.zzay().zzi().zza("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
            } else {
                zzgkVar.zzay().zzi().zza("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(String.valueOf(strZzl)));
            }
        }
        zzgkVar.zzay().zzc().zza("Debug-level message logging enabled");
        if (zzgkVar.zzG != zzgkVar.zzH.get()) {
            zzgkVar.zzay().zzd().zzc("Not all components initialized", Integer.valueOf(zzgkVar.zzG), Integer.valueOf(zzgkVar.zzH.get()));
        }
        zzgkVar.zzB = true;
    }

    static final void zzO() {
        throw new IllegalStateException("Unexpected call on client side");
    }

    private static final void zzP(zzhd zzhdVar) {
        if (zzhdVar == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    private static final void zzQ(zzf zzfVar) {
        if (zzfVar == null) {
            throw new IllegalStateException("Component not created");
        }
        if (!zzfVar.zze()) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(String.valueOf(zzfVar.getClass()))));
        }
    }

    private static final void zzR(zzhe zzheVar) {
        if (zzheVar == null) {
            throw new IllegalStateException("Component not created");
        }
        if (!zzheVar.zzx()) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(String.valueOf(zzheVar.getClass()))));
        }
    }

    public static zzgk zzp(Context context, com.google.android.gms.internal.measurement.zzcl zzclVar, Long l) {
        Bundle bundle;
        if (zzclVar != null && (zzclVar.zze == null || zzclVar.zzf == null)) {
            zzclVar = new com.google.android.gms.internal.measurement.zzcl(zzclVar.zza, zzclVar.zzb, zzclVar.zzc, zzclVar.zzd, null, null, zzclVar.zzg, null);
        }
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(context.getApplicationContext());
        if (zzd == null) {
            synchronized (zzgk.class) {
                if (zzd == null) {
                    zzd = new zzgk(new zzhn(context, zzclVar, l));
                }
            }
        } else if (zzclVar != null && (bundle = zzclVar.zzg) != null && bundle.containsKey("dataCollectionDefaultEnabled")) {
            Preconditions.checkNotNull(zzd);
            zzd.zzE = Boolean.valueOf(zzclVar.zzg.getBoolean("dataCollectionDefaultEnabled"));
        }
        Preconditions.checkNotNull(zzd);
        return zzd;
    }

    final void zzB() {
        this.zzH.incrementAndGet();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final /* synthetic */ void zzC(java.lang.String r13, int r14, java.lang.Throwable r15, byte[] r16, java.util.Map r17) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzgk.zzC(java.lang.String, int, java.lang.Throwable, byte[], java.util.Map):void");
    }

    final void zzD() {
        this.zzG++;
    }

    public final void zzE() throws IllegalStateException {
        zzaz().zzg();
        zzR(zzr());
        String strZzl = zzh().zzl();
        Pair pairZzb = zzm().zzb(strZzl);
        if (!this.zzk.zzr() || ((Boolean) pairZzb.second).booleanValue() || TextUtils.isEmpty((CharSequence) pairZzb.first)) {
            zzay().zzc().zza("ADID unavailable to retrieve Deferred Deep Link. Skipping");
            return;
        }
        zzit zzitVarZzr = zzr();
        zzitVarZzr.zzu();
        ConnectivityManager connectivityManager = (ConnectivityManager) zzitVarZzr.zzs.zze.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = null;
        if (connectivityManager != null) {
            try {
                activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            } catch (SecurityException unused) {
            }
        }
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            zzay().zzk().zza("Network is not available for Deferred Deep Link request. Skipping");
            return;
        }
        zzlt zzltVarZzv = zzv();
        zzh().zzs.zzk.zzh();
        URL urlZzE = zzltVarZzv.zzE(64000L, strZzl, (String) pairZzb.first, (-1) + zzm().zzn.zza());
        if (urlZzE != null) {
            zzit zzitVarZzr2 = zzr();
            zzgi zzgiVar = new zzgi(this);
            zzitVarZzr2.zzg();
            zzitVarZzr2.zzu();
            Preconditions.checkNotNull(urlZzE);
            Preconditions.checkNotNull(zzgiVar);
            zzitVarZzr2.zzs.zzaz().zzo(new zzis(zzitVarZzr2, strZzl, urlZzE, null, null, zzgiVar, null));
        }
    }

    final void zzF(boolean z) {
        this.zzE = Boolean.valueOf(z);
    }

    public final void zzG(boolean z) {
        zzaz().zzg();
        this.zzF = z;
    }

    protected final void zzH(com.google.android.gms.internal.measurement.zzcl zzclVar) throws ClassNotFoundException {
        zzai zzaiVar;
        zzaz().zzg();
        zzai zzaiVarZzc = zzm().zzc();
        zzfp zzfpVarZzm = zzm();
        zzgk zzgkVar = zzfpVarZzm.zzs;
        zzfpVarZzm.zzg();
        int i = 100;
        int i2 = zzfpVarZzm.zza().getInt("consent_source", 100);
        zzag zzagVar = this.zzk;
        zzgk zzgkVar2 = zzagVar.zzs;
        Boolean boolZzk = zzagVar.zzk("google_analytics_default_allow_ad_storage");
        zzag zzagVar2 = this.zzk;
        zzgk zzgkVar3 = zzagVar2.zzs;
        Boolean boolZzk2 = zzagVar2.zzk("google_analytics_default_allow_analytics_storage");
        if (!(boolZzk == null && boolZzk2 == null) && zzm().zzl(-10)) {
            zzaiVar = new zzai(boolZzk, boolZzk2);
            i = -10;
        } else {
            if (!TextUtils.isEmpty(zzh().zzm()) && (i2 == 0 || i2 == 30 || i2 == 10 || i2 == 30 || i2 == 30 || i2 == 40)) {
                zzq().zzT(zzai.zza, -10, this.zzc);
            } else if (TextUtils.isEmpty(zzh().zzm()) && zzclVar != null && zzclVar.zzg != null && zzm().zzl(30)) {
                zzaiVar = zzai.zza(zzclVar.zzg);
                if (!zzaiVar.equals(zzai.zza)) {
                    i = 30;
                }
            }
            zzaiVar = null;
        }
        if (zzaiVar != null) {
            zzq().zzT(zzaiVar, i, this.zzc);
            zzaiVarZzc = zzaiVar;
        }
        zzq().zzX(zzaiVarZzc);
        if (zzm().zzc.zza() == 0) {
            zzay().zzj().zzb("Persisting first open", Long.valueOf(this.zzc));
            zzm().zzc.zzb(this.zzc);
        }
        zzq().zzb.zzc();
        if (zzM()) {
            if (!TextUtils.isEmpty(zzh().zzm()) || !TextUtils.isEmpty(zzh().zzk())) {
                zzlt zzltVarZzv = zzv();
                String strZzm = zzh().zzm();
                zzfp zzfpVarZzm2 = zzm();
                zzfpVarZzm2.zzg();
                String string = zzfpVarZzm2.zza().getString("gmp_app_id", null);
                String strZzk = zzh().zzk();
                zzfp zzfpVarZzm3 = zzm();
                zzfpVarZzm3.zzg();
                if (zzltVarZzv.zzam(strZzm, string, strZzk, zzfpVarZzm3.zza().getString("admob_app_id", null))) {
                    zzay().zzi().zza("Rechecking which service to use due to a GMP App Id change");
                    zzfp zzfpVarZzm4 = zzm();
                    zzfpVarZzm4.zzg();
                    Boolean boolZzd = zzfpVarZzm4.zzd();
                    SharedPreferences.Editor editorEdit = zzfpVarZzm4.zza().edit();
                    editorEdit.clear();
                    editorEdit.apply();
                    if (boolZzd != null) {
                        zzfpVarZzm4.zzh(boolZzd);
                    }
                    zzi().zzj();
                    this.zzy.zzs();
                    this.zzy.zzr();
                    zzm().zzc.zzb(this.zzc);
                    zzm().zze.zzb(null);
                }
                zzfp zzfpVarZzm5 = zzm();
                String strZzm2 = zzh().zzm();
                zzfpVarZzm5.zzg();
                SharedPreferences.Editor editorEdit2 = zzfpVarZzm5.zza().edit();
                editorEdit2.putString("gmp_app_id", strZzm2);
                editorEdit2.apply();
                zzfp zzfpVarZzm6 = zzm();
                String strZzk2 = zzh().zzk();
                zzfpVarZzm6.zzg();
                SharedPreferences.Editor editorEdit3 = zzfpVarZzm6.zza().edit();
                editorEdit3.putString("admob_app_id", strZzk2);
                editorEdit3.apply();
            }
            if (!zzm().zzc().zzi(zzah.ANALYTICS_STORAGE)) {
                zzm().zze.zzb(null);
            }
            zzq().zzP(zzm().zze.zza());
            zzoc.zzc();
            if (this.zzk.zzs(null, zzen.zzad)) {
                try {
                    zzv().zzs.zze.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                } catch (ClassNotFoundException unused) {
                    if (!TextUtils.isEmpty(zzm().zzo.zza())) {
                        zzay().zzk().zza("Remote config removed with active feature rollouts");
                        zzm().zzo.zzb(null);
                    }
                }
            }
            if (!TextUtils.isEmpty(zzh().zzm()) || !TextUtils.isEmpty(zzh().zzk())) {
                boolean zZzJ = zzJ();
                if (!zzm().zzj() && !this.zzk.zzv()) {
                    zzm().zzi(!zZzJ);
                }
                if (zZzJ) {
                    zzq().zzz();
                }
                zzu().zza.zza();
                zzt().zzu(new AtomicReference());
                zzt().zzH(zzm().zzr.zza());
            }
        } else if (zzJ()) {
            if (!zzv().zzad("android.permission.INTERNET")) {
                zzay().zzd().zza("App is missing INTERNET permission");
            }
            if (!zzv().zzad("android.permission.ACCESS_NETWORK_STATE")) {
                zzay().zzd().zza("App is missing ACCESS_NETWORK_STATE permission");
            }
            if (!Wrappers.packageManager(this.zze).isCallerInstantApp() && !this.zzk.zzx()) {
                if (!zzlt.zzaj(this.zze)) {
                    zzay().zzd().zza("AppMeasurementReceiver not registered/enabled");
                }
                if (!zzlt.zzak(this.zze, false)) {
                    zzay().zzd().zza("AppMeasurementService not registered/enabled");
                }
            }
            zzay().zzd().zza("Uploading is not possible. App measurement disabled");
        }
        zzm().zzi.zza(true);
    }

    public final boolean zzI() {
        return this.zzE != null && this.zzE.booleanValue();
    }

    public final boolean zzJ() {
        return zza() == 0;
    }

    public final boolean zzK() {
        zzaz().zzg();
        return this.zzF;
    }

    @Pure
    public final boolean zzL() {
        return TextUtils.isEmpty(this.zzf);
    }

    protected final boolean zzM() {
        if (!this.zzB) {
            throw new IllegalStateException("AppMeasurement is not initialized");
        }
        zzaz().zzg();
        Boolean bool = this.zzC;
        if (bool == null || this.zzD == 0 || (!bool.booleanValue() && Math.abs(this.zzr.elapsedRealtime() - this.zzD) > 1000)) {
            this.zzD = this.zzr.elapsedRealtime();
            boolean z = true;
            Boolean boolValueOf = Boolean.valueOf(zzv().zzad("android.permission.INTERNET") && zzv().zzad("android.permission.ACCESS_NETWORK_STATE") && (Wrappers.packageManager(this.zze).isCallerInstantApp() || this.zzk.zzx() || (zzlt.zzaj(this.zze) && zzlt.zzak(this.zze, false))));
            this.zzC = boolValueOf;
            if (boolValueOf.booleanValue()) {
                if (!zzv().zzX(zzh().zzm(), zzh().zzk()) && TextUtils.isEmpty(zzh().zzk())) {
                    z = false;
                }
                this.zzC = Boolean.valueOf(z);
            }
        }
        return this.zzC.booleanValue();
    }

    @Pure
    public final boolean zzN() {
        return this.zzi;
    }

    public final int zza() {
        zzaz().zzg();
        if (this.zzk.zzv()) {
            return 1;
        }
        Boolean bool = this.zzb;
        if (bool != null && bool.booleanValue()) {
            return 2;
        }
        zzaz().zzg();
        if (!this.zzF) {
            return 8;
        }
        Boolean boolZzd = zzm().zzd();
        if (boolZzd != null) {
            return boolZzd.booleanValue() ? 0 : 3;
        }
        zzag zzagVar = this.zzk;
        zzab zzabVar = zzagVar.zzs.zzj;
        Boolean boolZzk = zzagVar.zzk("firebase_analytics_collection_enabled");
        if (boolZzk != null) {
            return boolZzk.booleanValue() ? 0 : 4;
        }
        Boolean bool2 = this.zza;
        return bool2 != null ? bool2.booleanValue() ? 0 : 5 : (this.zzE == null || this.zzE.booleanValue()) ? 0 : 7;
    }

    @Override // com.google.android.gms.measurement.internal.zzhf
    @Pure
    public final Context zzau() {
        return this.zze;
    }

    @Override // com.google.android.gms.measurement.internal.zzhf
    @Pure
    public final Clock zzav() {
        return this.zzr;
    }

    @Override // com.google.android.gms.measurement.internal.zzhf
    @Pure
    public final zzab zzaw() {
        return this.zzj;
    }

    @Override // com.google.android.gms.measurement.internal.zzhf
    @Pure
    public final zzfa zzay() {
        zzR(this.zzm);
        return this.zzm;
    }

    @Override // com.google.android.gms.measurement.internal.zzhf
    @Pure
    public final zzgh zzaz() {
        zzR(this.zzn);
        return this.zzn;
    }

    @Pure
    public final zzd zzd() {
        zzd zzdVar = this.zzu;
        if (zzdVar != null) {
            return zzdVar;
        }
        throw new IllegalStateException("Component not created");
    }

    @Pure
    public final zzag zzf() {
        return this.zzk;
    }

    @Pure
    public final zzaq zzg() {
        zzR(this.zzz);
        return this.zzz;
    }

    @Pure
    public final zzer zzh() {
        zzQ(this.zzA);
        return this.zzA;
    }

    @Pure
    public final zzet zzi() {
        zzQ(this.zzx);
        return this.zzx;
    }

    @Pure
    public final zzev zzj() {
        return this.zzq;
    }

    public final zzfa zzl() {
        zzfa zzfaVar = this.zzm;
        if (zzfaVar == null || !zzfaVar.zzx()) {
            return null;
        }
        return zzfaVar;
    }

    @Pure
    public final zzfp zzm() {
        zzP(this.zzl);
        return this.zzl;
    }

    @SideEffectFree
    final zzgh zzo() {
        return this.zzn;
    }

    @Pure
    public final zzip zzq() {
        zzQ(this.zzt);
        return this.zzt;
    }

    @Pure
    public final zzit zzr() {
        zzR(this.zzv);
        return this.zzv;
    }

    @Pure
    public final zzje zzs() {
        zzQ(this.zzs);
        return this.zzs;
    }

    @Pure
    public final zzke zzt() {
        zzQ(this.zzy);
        return this.zzy;
    }

    @Pure
    public final zzku zzu() {
        zzQ(this.zzo);
        return this.zzo;
    }

    @Pure
    public final zzlt zzv() {
        zzP(this.zzp);
        return this.zzp;
    }

    @Pure
    public final String zzw() {
        return this.zzf;
    }

    @Pure
    public final String zzx() {
        return this.zzg;
    }

    @Pure
    public final String zzy() {
        return this.zzh;
    }

    @Pure
    public final String zzz() {
        return this.zzw;
    }
}
