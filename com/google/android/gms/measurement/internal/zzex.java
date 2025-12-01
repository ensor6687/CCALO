package com.google.android.gms.measurement.internal;

import android.util.Log;
import androidx.exifinterface.media.ExifInterface;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
final class zzex implements Runnable {
    final /* synthetic */ int zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ Object zzc;
    final /* synthetic */ Object zzd;
    final /* synthetic */ Object zze;
    final /* synthetic */ zzfa zzf;

    zzex(zzfa zzfaVar, int i, String str, Object obj, Object obj2, Object obj3) {
        this.zzf = zzfaVar;
        this.zza = i;
        this.zzb = str;
        this.zzc = obj;
        this.zzd = obj2;
        this.zze = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzfp zzfpVarZzm = this.zzf.zzs.zzm();
        if (!zzfpVarZzm.zzx()) {
            Log.println(6, this.zzf.zzq(), "Persisted config not initialized. Not logging error/warn");
            return;
        }
        zzfa zzfaVar = this.zzf;
        if (zzfaVar.zza == 0) {
            if (zzfaVar.zzs.zzf().zzy()) {
                zzfa zzfaVar2 = this.zzf;
                zzfaVar2.zzs.zzaw();
                zzfaVar2.zza = 'C';
            } else {
                zzfa zzfaVar3 = this.zzf;
                zzfaVar3.zzs.zzaw();
                zzfaVar3.zza = 'c';
            }
        }
        zzfa zzfaVar4 = this.zzf;
        if (zzfaVar4.zzb < 0) {
            zzfaVar4.zzs.zzf().zzh();
            zzfaVar4.zzb = 64000L;
        }
        char cCharAt = "01VDIWEA?".charAt(this.zza);
        zzfa zzfaVar5 = this.zzf;
        String strSubstring = ExifInterface.GPS_MEASUREMENT_2D + cCharAt + zzfaVar5.zza + zzfaVar5.zzb + ":" + zzfa.zzo(true, this.zzb, this.zzc, this.zzd, this.zze);
        if (strSubstring.length() > 1024) {
            strSubstring = this.zzb.substring(0, 1024);
        }
        zzfn zzfnVar = zzfpVarZzm.zzb;
        if (zzfnVar != null) {
            zzfnVar.zzb(strSubstring, 1L);
        }
    }
}
