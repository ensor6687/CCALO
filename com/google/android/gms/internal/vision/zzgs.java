package com.google.android.gms.internal.vision;

import java.util.List;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzgs extends zzgp {
    private zzgs() {
        super();
    }

    private static <E> zzge<E> zzd(Object obj, long j) {
        return (zzge) zziu.zzp(obj, j);
    }

    @Override // com.google.android.gms.internal.vision.zzgp
    final <L> List<L> zza(Object obj, long j) {
        zzge zzgeVarZzd = zzd(obj, j);
        if (zzgeVarZzd.zzch()) {
            return zzgeVarZzd;
        }
        int size = zzgeVarZzd.size();
        zzge zzgeVarZzah = zzgeVarZzd.zzah(size == 0 ? 10 : size << 1);
        zziu.zza(obj, j, zzgeVarZzah);
        return zzgeVarZzah;
    }

    @Override // com.google.android.gms.internal.vision.zzgp
    final <E> void zza(Object obj, Object obj2, long j) {
        zzge zzgeVarZzd = zzd(obj, j);
        zzge zzgeVarZzd2 = zzd(obj2, j);
        int size = zzgeVarZzd.size();
        int size2 = zzgeVarZzd2.size();
        if (size > 0 && size2 > 0) {
            if (!zzgeVarZzd.zzch()) {
                zzgeVarZzd = zzgeVarZzd.zzah(size2 + size);
            }
            zzgeVarZzd.addAll(zzgeVarZzd2);
        }
        if (size > 0) {
            zzgeVarZzd2 = zzgeVarZzd;
        }
        zziu.zza(obj, j, zzgeVarZzd2);
    }

    @Override // com.google.android.gms.internal.vision.zzgp
    final void zzb(Object obj, long j) {
        zzd(obj, j).zzci();
    }
}
