package com.google.android.gms.internal.vision;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzgr extends zzgp {
    private static final Class<?> zzyp = Collections.unmodifiableList(Collections.emptyList()).getClass();

    private zzgr() {
        super();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <L> List<L> zza(Object obj, long j, int i) {
        zzgn zzgnVar;
        List<L> listZzc = zzc(obj, j);
        if (listZzc.isEmpty()) {
            List<L> zzgnVar2 = listZzc instanceof zzgo ? new zzgn(i) : ((listZzc instanceof zzhr) && (listZzc instanceof zzge)) ? ((zzge) listZzc).zzah(i) : new ArrayList<>(i);
            zziu.zza(obj, j, zzgnVar2);
            return zzgnVar2;
        }
        if (zzyp.isAssignableFrom(listZzc.getClass())) {
            ArrayList arrayList = new ArrayList(listZzc.size() + i);
            arrayList.addAll(listZzc);
            zziu.zza(obj, j, arrayList);
            zzgnVar = arrayList;
        } else {
            if (!(listZzc instanceof zzir)) {
                if (!(listZzc instanceof zzhr) || !(listZzc instanceof zzge)) {
                    return listZzc;
                }
                zzge zzgeVar = (zzge) listZzc;
                if (zzgeVar.zzch()) {
                    return listZzc;
                }
                zzge zzgeVarZzah = zzgeVar.zzah(listZzc.size() + i);
                zziu.zza(obj, j, zzgeVarZzah);
                return zzgeVarZzah;
            }
            zzgn zzgnVar3 = new zzgn(listZzc.size() + i);
            zzgnVar3.addAll((zzir) listZzc);
            zziu.zza(obj, j, zzgnVar3);
            zzgnVar = zzgnVar3;
        }
        return zzgnVar;
    }

    private static <E> List<E> zzc(Object obj, long j) {
        return (List) zziu.zzp(obj, j);
    }

    @Override // com.google.android.gms.internal.vision.zzgp
    final <L> List<L> zza(Object obj, long j) {
        return zza(obj, j, 10);
    }

    @Override // com.google.android.gms.internal.vision.zzgp
    final <E> void zza(Object obj, Object obj2, long j) {
        List listZzc = zzc(obj2, j);
        List listZza = zza(obj, j, listZzc.size());
        int size = listZza.size();
        int size2 = listZzc.size();
        if (size > 0 && size2 > 0) {
            listZza.addAll(listZzc);
        }
        if (size > 0) {
            listZzc = listZza;
        }
        zziu.zza(obj, j, listZzc);
    }

    @Override // com.google.android.gms.internal.vision.zzgp
    final void zzb(Object obj, long j) {
        Object objUnmodifiableList;
        List list = (List) zziu.zzp(obj, j);
        if (list instanceof zzgo) {
            objUnmodifiableList = ((zzgo) list).zzfu();
        } else {
            if (zzyp.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof zzhr) && (list instanceof zzge)) {
                zzge zzgeVar = (zzge) list;
                if (zzgeVar.zzch()) {
                    zzgeVar.zzci();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        zziu.zza(obj, j, objUnmodifiableList);
    }
}
