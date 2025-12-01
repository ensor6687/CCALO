package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzax {
    final Map zza = new HashMap();
    final zzbj zzb = new zzbj();

    public zzax() {
        zzb(new zzav());
        zzb(new zzay());
        zzb(new zzaz());
        zzb(new zzbc());
        zzb(new zzbh());
        zzb(new zzbi());
        zzb(new zzbk());
    }

    public final zzap zza(zzg zzgVar, zzap zzapVar) {
        zzh.zzc(zzgVar);
        if (!(zzapVar instanceof zzaq)) {
            return zzapVar;
        }
        zzaq zzaqVar = (zzaq) zzapVar;
        ArrayList arrayListZzc = zzaqVar.zzc();
        String strZzb = zzaqVar.zzb();
        return (this.zza.containsKey(strZzb) ? (zzaw) this.zza.get(strZzb) : this.zzb).zza(strZzb, zzgVar, arrayListZzc);
    }

    final void zzb(zzaw zzawVar) {
        Iterator it2 = zzawVar.zza.iterator();
        while (it2.hasNext()) {
            this.zza.put(((zzbl) it2.next()).zzb().toString(), zzawVar);
        }
    }
}
