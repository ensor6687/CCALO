package com.google.android.gms.internal.vision;

import java.io.IOException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
abstract class zzio<T, B> {
    zzio() {
    }

    abstract void zza(B b, int i, long j);

    abstract void zza(B b, int i, zzeo zzeoVar);

    abstract void zza(B b, int i, T t);

    abstract void zza(T t, zzjj zzjjVar) throws IOException;

    abstract boolean zza(zzhv zzhvVar);

    final boolean zza(B b, zzhv zzhvVar) throws IOException {
        int tag = zzhvVar.getTag();
        int i = tag >>> 3;
        int i2 = tag & 7;
        if (i2 == 0) {
            zza((zzio<T, B>) b, i, zzhvVar.zzcq());
            return true;
        }
        if (i2 == 1) {
            zzb(b, i, zzhvVar.zzcs());
            return true;
        }
        if (i2 == 2) {
            zza((zzio<T, B>) b, i, zzhvVar.zzcw());
            return true;
        }
        if (i2 != 3) {
            if (i2 == 4) {
                return false;
            }
            if (i2 != 5) {
                throw zzgf.zzfm();
            }
            zzc(b, i, zzhvVar.zzct());
            return true;
        }
        B bZzhd = zzhd();
        int i3 = 4 | (i << 3);
        while (zzhvVar.zzcn() != Integer.MAX_VALUE && zza((zzio<T, B>) bZzhd, zzhvVar)) {
        }
        if (i3 != zzhvVar.getTag()) {
            throw zzgf.zzfl();
        }
        zza((zzio<T, B>) b, i, (int) zzm(bZzhd));
        return true;
    }

    abstract void zzb(B b, int i, long j);

    abstract void zzc(B b, int i, int i2);

    abstract void zzc(T t, zzjj zzjjVar) throws IOException;

    abstract void zze(Object obj);

    abstract void zze(Object obj, T t);

    abstract void zzf(Object obj, B b);

    abstract T zzg(T t, T t2);

    abstract B zzhd();

    abstract T zzm(B b);

    abstract int zzp(T t);

    abstract T zzt(Object obj);

    abstract B zzu(Object obj);

    abstract int zzv(T t);
}
