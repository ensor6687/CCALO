package com.google.android.gms.internal.measurement;

import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzga extends zzkc implements zzlk {
    private static final zzga zza;
    private zzkj zze = zzbG();

    static {
        zzga zzgaVar = new zzga();
        zza = zzgaVar;
        zzkc.zzbM(zzga.class, zzgaVar);
    }

    private zzga() {
    }

    public static zzfz zza() {
        return (zzfz) zza.zzbA();
    }

    static /* synthetic */ void zze(zzga zzgaVar, zzgc zzgcVar) {
        zzgcVar.getClass();
        zzkj zzkjVar = zzgaVar.zze;
        if (!zzkjVar.zzc()) {
            zzgaVar.zze = zzkc.zzbH(zzkjVar);
        }
        zzgaVar.zze.add(zzgcVar);
    }

    public final zzgc zzc(int i) {
        return (zzgc) this.zze.get(0);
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
            return zzbL(zza, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zze", zzgc.class});
        }
        if (i2 == 3) {
            return new zzga();
        }
        zzfj zzfjVar = null;
        if (i2 == 4) {
            return new zzfz(zzfjVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
