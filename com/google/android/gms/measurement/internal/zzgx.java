package com.google.android.gms.measurement.internal;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.adobe.phonegap.push.PushConstants;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzps;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlinx.coroutines.DebugKt;

/* compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzgx implements Callable {
    final /* synthetic */ zzaw zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzhc zzc;

    zzgx(zzhc zzhcVar, zzaw zzawVar, String str) {
        this.zzc = zzhcVar;
        this.zza = zzawVar;
        this.zzb = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v37, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v39, types: [byte[], java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v40 */
    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        zzlq zzlqVar;
        String str;
        Object objZzy;
        long j;
        zzas zzasVarZzc;
        byte[] bArr;
        zzll zzllVar;
        this.zzc.zza.zzA();
        zziu zziuVarZzr = this.zzc.zza.zzr();
        zzaw zzawVar = this.zza;
        String str2 = this.zzb;
        zziuVarZzr.zzg();
        zzgk.zzO();
        Preconditions.checkNotNull(zzawVar);
        Preconditions.checkNotEmpty(str2);
        if (!zziuVarZzr.zzs.zzf().zzs(str2, zzen.zzT)) {
            zziuVarZzr.zzs.zzay().zzc().zzb("Generating ScionPayload disabled. packageName", str2);
            return new byte[0];
        }
        if (!"_iap".equals(zzawVar.zza) && !"_iapx".equals(zzawVar.zza)) {
            zziuVarZzr.zzs.zzay().zzc().zzc("Generating a payload for this event is not available. package_name, event_name", str2, zzawVar.zza);
            return null;
        }
        com.google.android.gms.internal.measurement.zzfz zzfzVarZza = com.google.android.gms.internal.measurement.zzga.zza();
        zziuVarZzr.zzf.zzi().zzw();
        try {
            zzh zzhVarZzj = zziuVarZzr.zzf.zzi().zzj(str2);
            if (zzhVarZzj == null) {
                zziuVarZzr.zzs.zzay().zzc().zzb("Log and bundle not available. package_name", str2);
                bArr = new byte[0];
                zzllVar = zziuVarZzr.zzf;
            } else {
                if (zzhVarZzj.zzaj()) {
                    com.google.android.gms.internal.measurement.zzgb zzgbVarZzu = com.google.android.gms.internal.measurement.zzgc.zzu();
                    zzgbVarZzu.zzae(1);
                    zzgbVarZzu.zzaa(PushConstants.ANDROID);
                    if (!TextUtils.isEmpty(zzhVarZzj.zzt())) {
                        zzgbVarZzu.zzE(zzhVarZzj.zzt());
                    }
                    if (!TextUtils.isEmpty(zzhVarZzj.zzv())) {
                        zzgbVarZzu.zzG((String) Preconditions.checkNotNull(zzhVarZzj.zzv()));
                    }
                    if (!TextUtils.isEmpty(zzhVarZzj.zzw())) {
                        zzgbVarZzu.zzH((String) Preconditions.checkNotNull(zzhVarZzj.zzw()));
                    }
                    if (zzhVarZzj.zzb() != -2147483648L) {
                        zzgbVarZzu.zzI((int) zzhVarZzj.zzb());
                    }
                    zzgbVarZzu.zzW(zzhVarZzj.zzm());
                    zzgbVarZzu.zzQ(zzhVarZzj.zzk());
                    String strZzy = zzhVarZzj.zzy();
                    String strZzr = zzhVarZzj.zzr();
                    if (!TextUtils.isEmpty(strZzy)) {
                        zzgbVarZzu.zzV(strZzy);
                    } else if (!TextUtils.isEmpty(strZzr)) {
                        zzgbVarZzu.zzC(strZzr);
                    }
                    zzai zzaiVarZzh = zziuVarZzr.zzf.zzh(str2);
                    zzgbVarZzu.zzN(zzhVarZzj.zzj());
                    if (zziuVarZzr.zzs.zzJ() && zziuVarZzr.zzs.zzf().zzt(zzgbVarZzu.zzaq()) && zzaiVarZzh.zzi(zzah.AD_STORAGE) && !TextUtils.isEmpty(null)) {
                        zzgbVarZzu.zzP(null);
                    }
                    zzgbVarZzu.zzM(zzaiVarZzh.zzh());
                    if (zzaiVarZzh.zzi(zzah.AD_STORAGE)) {
                        Pair pairZzd = zziuVarZzr.zzf.zzs().zzd(zzhVarZzj.zzt(), zzaiVarZzh);
                        if (zzhVarZzj.zzai() && !TextUtils.isEmpty((CharSequence) pairZzd.first)) {
                            try {
                                zzgbVarZzu.zzaf(zziu.zza((String) pairZzd.first, Long.toString(zzawVar.zzd)));
                                if (pairZzd.second != null) {
                                    zzgbVarZzu.zzY(((Boolean) pairZzd.second).booleanValue());
                                }
                            } catch (SecurityException e) {
                                zziuVarZzr.zzs.zzay().zzc().zzb("Resettable device id encryption failed", e.getMessage());
                                bArr = new byte[0];
                                zzllVar = zziuVarZzr.zzf;
                            }
                        }
                    }
                    zziuVarZzr.zzs.zzg().zzu();
                    zzgbVarZzu.zzO(Build.MODEL);
                    zziuVarZzr.zzs.zzg().zzu();
                    zzgbVarZzu.zzZ(Build.VERSION.RELEASE);
                    zzgbVarZzu.zzak((int) zziuVarZzr.zzs.zzg().zzb());
                    zzgbVarZzu.zzao(zziuVarZzr.zzs.zzg().zzc());
                    try {
                        if (zzaiVarZzh.zzi(zzah.ANALYTICS_STORAGE) && zzhVarZzj.zzu() != null) {
                            zzgbVarZzu.zzF(zziu.zza((String) Preconditions.checkNotNull(zzhVarZzj.zzu()), Long.toString(zzawVar.zzd)));
                        }
                        if (!TextUtils.isEmpty(zzhVarZzj.zzx())) {
                            zzgbVarZzu.zzU((String) Preconditions.checkNotNull(zzhVarZzj.zzx()));
                        }
                        String strZzt = zzhVarZzj.zzt();
                        List listZzu = zziuVarZzr.zzf.zzi().zzu(strZzt);
                        Iterator it2 = listZzu.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                zzlqVar = null;
                                break;
                            }
                            zzlqVar = (zzlq) it2.next();
                            if ("_lte".equals(zzlqVar.zzc)) {
                                break;
                            }
                        }
                        if (zzlqVar == null || zzlqVar.zze == null) {
                            zzlq zzlqVar2 = new zzlq(strZzt, DebugKt.DEBUG_PROPERTY_VALUE_AUTO, "_lte", zziuVarZzr.zzs.zzav().currentTimeMillis(), 0L);
                            listZzu.add(zzlqVar2);
                            zziuVarZzr.zzf.zzi().zzL(zzlqVar2);
                        }
                        zzln zzlnVarZzu = zziuVarZzr.zzf.zzu();
                        zzlnVarZzu.zzs.zzay().zzj().zza("Checking account type status for ad personalization signals");
                        if (zzlnVarZzu.zzs.zzg().zze()) {
                            String strZzt2 = zzhVarZzj.zzt();
                            Preconditions.checkNotNull(strZzt2);
                            if (zzhVarZzj.zzai() && zzlnVarZzu.zzf.zzo().zzn(strZzt2)) {
                                zzlnVarZzu.zzs.zzay().zzc().zza("Turning off ad personalization due to account type");
                                Iterator it3 = listZzu.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        break;
                                    }
                                    if ("_npa".equals(((zzlq) it3.next()).zzc)) {
                                        it3.remove();
                                        break;
                                    }
                                }
                                listZzu.add(new zzlq(strZzt2, DebugKt.DEBUG_PROPERTY_VALUE_AUTO, "_npa", zzlnVarZzu.zzs.zzav().currentTimeMillis(), 1L));
                            }
                        }
                        com.google.android.gms.internal.measurement.zzgl[] zzglVarArr = new com.google.android.gms.internal.measurement.zzgl[listZzu.size()];
                        for (int i = 0; i < listZzu.size(); i++) {
                            com.google.android.gms.internal.measurement.zzgk zzgkVarZzd = com.google.android.gms.internal.measurement.zzgl.zzd();
                            zzgkVarZzd.zzf(((zzlq) listZzu.get(i)).zzc);
                            zzgkVarZzd.zzg(((zzlq) listZzu.get(i)).zzd);
                            zziuVarZzr.zzf.zzu().zzu(zzgkVarZzd, ((zzlq) listZzu.get(i)).zze);
                            zzglVarArr[i] = (com.google.android.gms.internal.measurement.zzgl) zzgkVarZzd.zzaE();
                        }
                        zzgbVarZzu.zzj(Arrays.asList(zzglVarArr));
                        zzfb zzfbVarZzb = zzfb.zzb(zzawVar);
                        zziuVarZzr.zzs.zzv().zzL(zzfbVarZzb.zzd, zziuVarZzr.zzf.zzi().zzi(str2));
                        zziuVarZzr.zzs.zzv().zzM(zzfbVarZzb, zziuVarZzr.zzs.zzf().zzd(str2));
                        Bundle bundle = zzfbVarZzb.zzd;
                        bundle.putLong("_c", 1L);
                        zziuVarZzr.zzs.zzay().zzc().zza("Marking in-app purchase as real-time");
                        bundle.putLong("_r", 1L);
                        bundle.putString("_o", zzawVar.zzc);
                        if (zziuVarZzr.zzs.zzv().zzae(zzgbVarZzu.zzaq())) {
                            zziuVarZzr.zzs.zzv().zzO(bundle, "_dbg", 1L);
                            zziuVarZzr.zzs.zzv().zzO(bundle, "_r", 1L);
                        }
                        zzas zzasVarZzn = zziuVarZzr.zzf.zzi().zzn(str2, zzawVar.zza);
                        if (zzasVarZzn == null) {
                            str = str2;
                            objZzy = 0;
                            zzasVarZzc = new zzas(str2, zzawVar.zza, 0L, 0L, 0L, zzawVar.zzd, 0L, null, null, null, null);
                            j = 0;
                        } else {
                            str = str2;
                            objZzy = 0;
                            j = zzasVarZzn.zzf;
                            zzasVarZzc = zzasVarZzn.zzc(zzawVar.zzd);
                        }
                        zziuVarZzr.zzf.zzi().zzE(zzasVarZzc);
                        zzar zzarVar = new zzar(zziuVarZzr.zzs, zzawVar.zzc, str, zzawVar.zza, zzawVar.zzd, j, bundle);
                        com.google.android.gms.internal.measurement.zzfr zzfrVarZze = com.google.android.gms.internal.measurement.zzfs.zze();
                        zzfrVarZze.zzm(zzarVar.zzd);
                        zzfrVarZze.zzi(zzarVar.zzb);
                        zzfrVarZze.zzl(zzarVar.zze);
                        zzat zzatVar = new zzat(zzarVar.zzf);
                        while (zzatVar.hasNext()) {
                            String next = zzatVar.next();
                            com.google.android.gms.internal.measurement.zzfv zzfvVarZze = com.google.android.gms.internal.measurement.zzfw.zze();
                            zzfvVarZze.zzj(next);
                            Object objZzf = zzarVar.zzf.zzf(next);
                            if (objZzf != null) {
                                zziuVarZzr.zzf.zzu().zzt(zzfvVarZze, objZzf);
                                zzfrVarZze.zze(zzfvVarZze);
                            }
                        }
                        zzgbVarZzu.zzk(zzfrVarZze);
                        com.google.android.gms.internal.measurement.zzgd zzgdVarZza = com.google.android.gms.internal.measurement.zzgf.zza();
                        com.google.android.gms.internal.measurement.zzft zzftVarZza = com.google.android.gms.internal.measurement.zzfu.zza();
                        zzftVarZza.zza(zzasVarZzc.zzc);
                        zzftVarZza.zzb(zzawVar.zza);
                        zzgdVarZza.zza(zzftVarZza);
                        zzgbVarZzu.zzab(zzgdVarZza);
                        zzgbVarZzu.zzf(zziuVarZzr.zzf.zzf().zza(zzhVarZzj.zzt(), Collections.emptyList(), zzgbVarZzu.zzat(), Long.valueOf(zzfrVarZze.zzc()), Long.valueOf(zzfrVarZze.zzc())));
                        if (zzfrVarZze.zzq()) {
                            zzgbVarZzu.zzaj(zzfrVarZze.zzc());
                            zzgbVarZzu.zzR(zzfrVarZze.zzc());
                        }
                        long jZzn = zzhVarZzj.zzn();
                        if (jZzn != 0) {
                            zzgbVarZzu.zzac(jZzn);
                        }
                        long jZzp = zzhVarZzj.zzp();
                        if (jZzp != 0) {
                            zzgbVarZzu.zzad(jZzp);
                        } else if (jZzn != 0) {
                            zzgbVarZzu.zzad(jZzn);
                        }
                        String strZzB = zzhVarZzj.zzB();
                        zzps.zzc();
                        if (zziuVarZzr.zzs.zzf().zzs(objZzy, zzen.zzaH) && strZzB != null) {
                            zzgbVarZzu.zzai(strZzB);
                        }
                        zzhVarZzj.zzE();
                        zzgbVarZzu.zzJ((int) zzhVarZzj.zzo());
                        zziuVarZzr.zzs.zzf().zzh();
                        zzgbVarZzu.zzam(64000L);
                        zzgbVarZzu.zzal(zziuVarZzr.zzs.zzav().currentTimeMillis());
                        zzgbVarZzu.zzah(Boolean.TRUE.booleanValue());
                        zzfzVarZza.zza(zzgbVarZzu);
                        zzhVarZzj.zzac(zzgbVarZzu.zzd());
                        zzhVarZzj.zzaa(zzgbVarZzu.zzc());
                        zziuVarZzr.zzf.zzi().zzD(zzhVarZzj);
                        zziuVarZzr.zzf.zzi().zzC();
                        zziuVarZzr.zzf.zzi().zzx();
                        try {
                            objZzy = zziuVarZzr.zzf.zzu().zzy(((com.google.android.gms.internal.measurement.zzga) zzfzVarZza.zzaE()).zzby());
                            return objZzy;
                        } catch (IOException e2) {
                            zziuVarZzr.zzs.zzay().zzd().zzc("Data loss. Failed to bundle and serialize. appId", zzfa.zzn(str), e2);
                            return objZzy;
                        }
                    } catch (SecurityException e3) {
                        zziuVarZzr.zzs.zzay().zzc().zzb("app instance id encryption failed", e3.getMessage());
                        byte[] bArr2 = new byte[0];
                        zziuVarZzr.zzf.zzi().zzx();
                        return bArr2;
                    }
                }
                zziuVarZzr.zzs.zzay().zzc().zzb("Log and bundle disabled. package_name", str2);
                bArr = new byte[0];
                zzllVar = zziuVarZzr.zzf;
            }
            zzllVar.zzi().zzx();
            return bArr;
        } catch (Throwable th) {
            zziuVarZzr.zzf.zzi().zzx();
            throw th;
        }
    }
}
