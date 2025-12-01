package com.google.android.gms.internal.measurement;

import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzgo extends zzkc implements zzlk {
    private static final zzgo zza;
    private zzkj zze = zzbG();

    static {
        zzgo zzgoVar = new zzgo();
        zza = zzgoVar;
        zzkc.zzbM(zzgo.class, zzgoVar);
    }

    private zzgo() {
    }

    public static zzgo zzc() {
        return zza;
    }

    public final int zza() {
        return this.zze.size();
    }

    public final List zzd() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.measurement.zzkc
    protected final Object zzl(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzbL(zza, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zze", zzgq.class});
        }
        if (i2 == 3) {
            return new zzgo();
        }
        zzgm zzgmVar = null;
        if (i2 == 4) {
            return new zzgn(zzgmVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
