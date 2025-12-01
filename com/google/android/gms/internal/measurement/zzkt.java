package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzkt extends zzkx {
    private static final Class zza = Collections.unmodifiableList(Collections.emptyList()).getClass();

    private zzkt() {
        super(null);
    }

    /* synthetic */ zzkt(zzks zzksVar) {
        super(null);
    }

    @Override // com.google.android.gms.internal.measurement.zzkx
    final void zza(Object obj, long j) {
        Object objUnmodifiableList;
        List list = (List) zzmv.zzf(obj, j);
        if (list instanceof zzkr) {
            objUnmodifiableList = ((zzkr) list).zze();
        } else {
            if (zza.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof zzlq) && (list instanceof zzkj)) {
                zzkj zzkjVar = (zzkj) list;
                if (zzkjVar.zzc()) {
                    zzkjVar.zzb();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        zzmv.zzs(obj, j, objUnmodifiableList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.zzkx
    final void zzb(Object obj, Object obj2, long j) {
        zzkq zzkqVar;
        List list = (List) zzmv.zzf(obj2, j);
        int size = list.size();
        List listZzd = (List) zzmv.zzf(obj, j);
        if (listZzd.isEmpty()) {
            listZzd = listZzd instanceof zzkr ? new zzkq(size) : ((listZzd instanceof zzlq) && (listZzd instanceof zzkj)) ? ((zzkj) listZzd).zzd(size) : new ArrayList(size);
            zzmv.zzs(obj, j, listZzd);
        } else {
            if (zza.isAssignableFrom(listZzd.getClass())) {
                ArrayList arrayList = new ArrayList(listZzd.size() + size);
                arrayList.addAll(listZzd);
                zzmv.zzs(obj, j, arrayList);
                zzkqVar = arrayList;
            } else if (listZzd instanceof zzmq) {
                zzkq zzkqVar2 = new zzkq(listZzd.size() + size);
                zzkqVar2.addAll(zzkqVar2.size(), (zzmq) listZzd);
                zzmv.zzs(obj, j, zzkqVar2);
                zzkqVar = zzkqVar2;
            } else if ((listZzd instanceof zzlq) && (listZzd instanceof zzkj)) {
                zzkj zzkjVar = (zzkj) listZzd;
                if (!zzkjVar.zzc()) {
                    listZzd = zzkjVar.zzd(listZzd.size() + size);
                    zzmv.zzs(obj, j, listZzd);
                }
            }
            listZzd = zzkqVar;
        }
        int size2 = listZzd.size();
        int size3 = list.size();
        if (size2 > 0 && size3 > 0) {
            listZzd.addAll(list);
        }
        if (size2 > 0) {
            list = listZzd;
        }
        zzmv.zzs(obj, j, list);
    }
}
