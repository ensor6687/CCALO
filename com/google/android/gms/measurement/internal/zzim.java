package com.google.android.gms.measurement.internal;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zznw;
import com.google.firebase.messaging.Constants;
import kotlinx.coroutines.DebugKt;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzim implements Runnable {
    final /* synthetic */ boolean zza;
    final /* synthetic */ Uri zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ String zzd;
    final /* synthetic */ zzio zze;

    zzim(zzio zzioVar, boolean z, Uri uri, String str, String str2) {
        this.zze = zzioVar;
        this.zza = z;
        this.zzb = uri;
        this.zzc = str;
        this.zzd = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundleZzs;
        zzio zzioVar = this.zze;
        boolean z = this.zza;
        Uri uri = this.zzb;
        String str = this.zzc;
        String str2 = this.zzd;
        zzioVar.zza.zzg();
        try {
            zzlt zzltVarZzv = zzioVar.zza.zzs.zzv();
            zznw.zzc();
            boolean zZzs = zzioVar.zza.zzs.zzf().zzs(null, zzen.zzav);
            zznw.zzc();
            boolean zZzs2 = zzioVar.zza.zzs.zzf().zzs(null, zzen.zzaw);
            if (TextUtils.isEmpty(str2)) {
                bundleZzs = null;
            } else {
                if (!str2.contains("gclid") && !str2.contains("utm_campaign") && !str2.contains("utm_source") && !str2.contains("utm_medium") && (!zZzs || (!str2.contains("utm_id") && !str2.contains("dclid")))) {
                    if (zZzs2 && str2.contains("srsltid")) {
                        zZzs2 = true;
                    } else {
                        zzltVarZzv.zzs.zzay().zzc().zza("Activity created with data 'referrer' without required params");
                        bundleZzs = null;
                    }
                }
                bundleZzs = zzltVarZzv.zzs(Uri.parse("https://google.com/search?".concat(String.valueOf(str2))), zZzs, zZzs2);
                if (bundleZzs != null) {
                    bundleZzs.putString("_cis", "referrer");
                }
            }
            if (z) {
                zzlt zzltVarZzv2 = zzioVar.zza.zzs.zzv();
                zznw.zzc();
                boolean zZzs3 = zzioVar.zza.zzs.zzf().zzs(null, zzen.zzav);
                zznw.zzc();
                Bundle bundleZzs2 = zzltVarZzv2.zzs(uri, zZzs3, zzioVar.zza.zzs.zzf().zzs(null, zzen.zzaw));
                if (bundleZzs2 != null) {
                    bundleZzs2.putString("_cis", "intent");
                    if (!bundleZzs2.containsKey("gclid") && bundleZzs != null && bundleZzs.containsKey("gclid")) {
                        bundleZzs2.putString("_cer", String.format("gclid=%s", bundleZzs.getString("gclid")));
                    }
                    zzioVar.zza.zzH(str, Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, bundleZzs2);
                    zzioVar.zza.zzb.zza(str, bundleZzs2);
                }
            }
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            zzioVar.zza.zzs.zzay().zzc().zzb("Activity created with referrer", str2);
            if (zzioVar.zza.zzs.zzf().zzs(null, zzen.zzZ)) {
                if (bundleZzs != null) {
                    zzioVar.zza.zzH(str, Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, bundleZzs);
                    zzioVar.zza.zzb.zza(str, bundleZzs);
                } else {
                    zzioVar.zza.zzs.zzay().zzc().zzb("Referrer does not contain valid parameters", str2);
                }
                zzioVar.zza.zzY(DebugKt.DEBUG_PROPERTY_VALUE_AUTO, "_ldl", null, true);
                return;
            }
            if (!str2.contains("gclid") || (!str2.contains("utm_campaign") && !str2.contains("utm_source") && !str2.contains("utm_medium") && !str2.contains("utm_term") && !str2.contains("utm_content"))) {
                zzioVar.zza.zzs.zzay().zzc().zza("Activity created with data 'referrer' without required params");
            } else {
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                zzioVar.zza.zzY(DebugKt.DEBUG_PROPERTY_VALUE_AUTO, "_ldl", str2, true);
            }
        } catch (RuntimeException e) {
            zzioVar.zza.zzs.zzay().zzd().zzb("Throwable caught in handleReferrerForOnActivityCreated", e);
        }
    }
}
