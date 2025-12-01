package com.google.android.gms.measurement.internal;

import android.util.Pair;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.internal.measurement.zzne;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzkg extends zzkz {
    public final zzfl zza;
    public final zzfl zzb;
    public final zzfl zzc;
    public final zzfl zzd;
    public final zzfl zze;
    private final Map zzg;
    private String zzh;
    private boolean zzi;
    private long zzj;

    zzkg(zzll zzllVar) {
        super(zzllVar);
        this.zzg = new HashMap();
        zzfp zzfpVarZzm = this.zzs.zzm();
        zzfpVarZzm.getClass();
        this.zza = new zzfl(zzfpVarZzm, "last_delete_stale", 0L);
        zzfp zzfpVarZzm2 = this.zzs.zzm();
        zzfpVarZzm2.getClass();
        this.zzb = new zzfl(zzfpVarZzm2, "backoff", 0L);
        zzfp zzfpVarZzm3 = this.zzs.zzm();
        zzfpVarZzm3.getClass();
        this.zzc = new zzfl(zzfpVarZzm3, "last_upload", 0L);
        zzfp zzfpVarZzm4 = this.zzs.zzm();
        zzfpVarZzm4.getClass();
        this.zzd = new zzfl(zzfpVarZzm4, "last_upload_attempt", 0L);
        zzfp zzfpVarZzm5 = this.zzs.zzm();
        zzfpVarZzm5.getClass();
        this.zze = new zzfl(zzfpVarZzm5, "midnight_offset", 0L);
    }

    @Deprecated
    final Pair zza(String str) {
        AdvertisingIdClient.Info advertisingIdInfo;
        zzkf zzkfVar;
        AdvertisingIdClient.Info advertisingIdInfo2;
        zzg();
        long jElapsedRealtime = this.zzs.zzav().elapsedRealtime();
        zzne.zzc();
        if (this.zzs.zzf().zzs(null, zzen.zzar)) {
            zzkf zzkfVar2 = (zzkf) this.zzg.get(str);
            if (zzkfVar2 != null && jElapsedRealtime < zzkfVar2.zzc) {
                return new Pair(zzkfVar2.zza, Boolean.valueOf(zzkfVar2.zzb));
            }
            AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(true);
            long jZzi = jElapsedRealtime + this.zzs.zzf().zzi(str, zzen.zza);
            try {
                advertisingIdInfo2 = AdvertisingIdClient.getAdvertisingIdInfo(this.zzs.zzau());
            } catch (Exception e) {
                this.zzs.zzay().zzc().zzb("Unable to get advertising id", e);
                zzkfVar = new zzkf("", false, jZzi);
            }
            if (advertisingIdInfo2 == null) {
                return new Pair("", false);
            }
            String id = advertisingIdInfo2.getId();
            zzkfVar = id != null ? new zzkf(id, advertisingIdInfo2.isLimitAdTrackingEnabled(), jZzi) : new zzkf("", advertisingIdInfo2.isLimitAdTrackingEnabled(), jZzi);
            this.zzg.put(str, zzkfVar);
            AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(false);
            return new Pair(zzkfVar.zza, Boolean.valueOf(zzkfVar.zzb));
        }
        String str2 = this.zzh;
        if (str2 != null && jElapsedRealtime < this.zzj) {
            return new Pair(str2, Boolean.valueOf(this.zzi));
        }
        this.zzj = jElapsedRealtime + this.zzs.zzf().zzi(str, zzen.zza);
        AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(true);
        try {
            advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(this.zzs.zzau());
        } catch (Exception e2) {
            this.zzs.zzay().zzc().zzb("Unable to get advertising id", e2);
            this.zzh = "";
        }
        if (advertisingIdInfo == null) {
            return new Pair("", false);
        }
        this.zzh = "";
        String id2 = advertisingIdInfo.getId();
        if (id2 != null) {
            this.zzh = id2;
        }
        this.zzi = advertisingIdInfo.isLimitAdTrackingEnabled();
        AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(false);
        return new Pair(this.zzh, Boolean.valueOf(this.zzi));
    }

    @Override // com.google.android.gms.measurement.internal.zzkz
    protected final boolean zzb() {
        return false;
    }

    final Pair zzd(String str, zzai zzaiVar) {
        return zzaiVar.zzi(zzah.AD_STORAGE) ? zza(str) : new Pair("", false);
    }

    @Deprecated
    final String zzf(String str) throws NoSuchAlgorithmException {
        zzg();
        String str2 = (String) zza(str).first;
        MessageDigest messageDigestZzF = zzlt.zzF();
        if (messageDigestZzF == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, messageDigestZzF.digest(str2.getBytes())));
    }
}
