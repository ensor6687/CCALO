package com.google.android.gms.internal.measurement;

import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzgq extends zzkc implements zzlk {
    private static final zzgq zza;
    private int zze;
    private String zzf = "";
    private zzkj zzg = zzbG();

    static {
        zzgq zzgqVar = new zzgq();
        zza = zzgqVar;
        zzkc.zzbM(zzgq.class, zzgqVar);
    }

    private zzgq() {
    }

    public final String zzb() {
        return this.zzf;
    }

    public final List zzc() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.measurement.zzkc
    protected final Object zzl(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzbL(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b", new Object[]{"zze", "zzf", "zzg", zzgx.class});
        }
        if (i2 == 3) {
            return new zzgq();
        }
        zzgm zzgmVar = null;
        if (i2 == 4) {
            return new zzgp(zzgmVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
