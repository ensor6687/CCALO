package com.google.android.gms.internal.vision;

import com.google.android.gms.internal.vision.zzfy;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzgu implements zzhx {
    private static final zzhe zzyt = new zzgv();
    private final zzhe zzys;

    public zzgu() {
        this(new zzgw(zzfx.zzex(), zzfx()));
    }

    private zzgu(zzhe zzheVar) {
        this.zzys = (zzhe) zzga.zza(zzheVar, "messageInfoFactory");
    }

    private static boolean zza(zzhd zzhdVar) {
        return zzhdVar.zzge() == zzfy.zzg.zzxf;
    }

    private static zzhe zzfx() {
        try {
            return (zzhe) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return zzyt;
        }
    }

    @Override // com.google.android.gms.internal.vision.zzhx
    public final <T> zzhw<T> zze(Class<T> cls) {
        zzhy.zzg(cls);
        zzhd zzhdVarZzc = this.zzys.zzc(cls);
        return zzhdVarZzc.zzgf() ? zzfy.class.isAssignableFrom(cls) ? zzhl.zza(zzhy.zzgr(), zzfo.zzen(), zzhdVarZzc.zzgg()) : zzhl.zza(zzhy.zzgp(), zzfo.zzeo(), zzhdVarZzc.zzgg()) : zzfy.class.isAssignableFrom(cls) ? zza(zzhdVarZzc) ? zzhj.zza(cls, zzhdVarZzc, zzhp.zzgj(), zzgp.zzfw(), zzhy.zzgr(), zzfo.zzen(), zzhc.zzgc()) : zzhj.zza(cls, zzhdVarZzc, zzhp.zzgj(), zzgp.zzfw(), zzhy.zzgr(), (zzfl<?>) null, zzhc.zzgc()) : zza(zzhdVarZzc) ? zzhj.zza(cls, zzhdVarZzc, zzhp.zzgi(), zzgp.zzfv(), zzhy.zzgp(), zzfo.zzeo(), zzhc.zzgb()) : zzhj.zza(cls, zzhdVarZzc, zzhp.zzgi(), zzgp.zzfv(), zzhy.zzgq(), (zzfl<?>) null, zzhc.zzgb());
    }
}
