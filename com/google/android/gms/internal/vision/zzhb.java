package com.google.android.gms.internal.vision;

import java.util.Iterator;
import java.util.Map;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzhb implements zzha {
    zzhb() {
    }

    @Override // com.google.android.gms.internal.vision.zzha
    public final int zzb(int i, Object obj, Object obj2) {
        zzgz zzgzVar = (zzgz) obj;
        if (zzgzVar.isEmpty()) {
            return 0;
        }
        Iterator it2 = zzgzVar.entrySet().iterator();
        if (!it2.hasNext()) {
            return 0;
        }
        Map.Entry entry = (Map.Entry) it2.next();
        entry.getKey();
        entry.getValue();
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.gms.internal.vision.zzha
    public final Object zzb(Object obj, Object obj2) {
        zzgz zzgzVarZzfz = (zzgz) obj;
        zzgz zzgzVar = (zzgz) obj2;
        if (!zzgzVar.isEmpty()) {
            if (!zzgzVarZzfz.isMutable()) {
                zzgzVarZzfz = zzgzVarZzfz.zzfz();
            }
            zzgzVarZzfz.zza(zzgzVar);
        }
        return zzgzVarZzfz;
    }

    @Override // com.google.android.gms.internal.vision.zzha
    public final Map<?, ?> zzj(Object obj) {
        return (zzgz) obj;
    }

    @Override // com.google.android.gms.internal.vision.zzha
    public final Map<?, ?> zzk(Object obj) {
        return (zzgz) obj;
    }

    @Override // com.google.android.gms.internal.vision.zzha
    public final boolean zzl(Object obj) {
        return !((zzgz) obj).isMutable();
    }

    @Override // com.google.android.gms.internal.vision.zzha
    public final Object zzm(Object obj) {
        ((zzgz) obj).zzci();
        return obj;
    }

    @Override // com.google.android.gms.internal.vision.zzha
    public final Object zzn(Object obj) {
        return zzgz.zzfy().zzfz();
    }

    @Override // com.google.android.gms.internal.vision.zzha
    public final zzgy<?, ?> zzo(Object obj) {
        throw new NoSuchMethodError();
    }
}
