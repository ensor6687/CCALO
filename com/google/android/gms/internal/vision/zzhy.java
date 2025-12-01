package com.google.android.gms.internal.vision;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzhy {
    private static final Class<?> zzaaa = zzgs();
    private static final zzio<?, ?> zzaab = zzk(false);
    private static final zzio<?, ?> zzaac = zzk(true);
    private static final zzio<?, ?> zzaad = new zziq();

    static <UT, UB> UB zza(int i, int i2, UB ub, zzio<UT, UB> zzioVar) {
        if (ub == null) {
            ub = zzioVar.zzhd();
        }
        zzioVar.zza((zzio<UT, UB>) ub, i, i2);
        return ub;
    }

    static <UT, UB> UB zza(int i, List<Integer> list, zzgc<?> zzgcVar, UB ub, zzio<UT, UB> zzioVar) {
        if (zzgcVar == null) {
            return ub;
        }
        int size = list.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            int iIntValue = list.get(i3).intValue();
            if (zzgcVar.zzf(iIntValue) != null) {
                if (i3 != i2) {
                    list.set(i2, Integer.valueOf(iIntValue));
                }
                i2++;
            } else {
                ub = (UB) zza(i, iIntValue, ub, zzioVar);
            }
        }
        if (i2 != size) {
            list.subList(i2, size).clear();
        }
        return ub;
    }

    static <UT, UB> UB zza(int i, List<Integer> list, zzgd zzgdVar, UB ub, zzio<UT, UB> zzioVar) {
        if (zzgdVar == null) {
            return ub;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                int iIntValue = list.get(i3).intValue();
                if (zzgdVar.zzh(iIntValue)) {
                    if (i3 != i2) {
                        list.set(i2, Integer.valueOf(iIntValue));
                    }
                    i2++;
                } else {
                    ub = (UB) zza(i, iIntValue, ub, zzioVar);
                }
            }
            if (i2 != size) {
                list.subList(i2, size).clear();
            }
        } else {
            Iterator<Integer> it2 = list.iterator();
            while (it2.hasNext()) {
                int iIntValue2 = it2.next().intValue();
                if (!zzgdVar.zzh(iIntValue2)) {
                    ub = (UB) zza(i, iIntValue2, ub, zzioVar);
                    it2.remove();
                }
            }
        }
        return ub;
    }

    public static void zza(int i, List<String> list, zzjj zzjjVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjjVar.zza(i, list);
    }

    public static void zza(int i, List<?> list, zzjj zzjjVar, zzhw zzhwVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjjVar.zza(i, list, zzhwVar);
    }

    public static void zza(int i, List<Double> list, zzjj zzjjVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjjVar.zzg(i, list, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static <T, FT extends zzfr<FT>> void zza(zzfl<FT> zzflVar, T t, T t2) {
        zzfp<T> zzfpVarZzc = zzflVar.zzc(t2);
        if (zzfpVarZzc.isEmpty()) {
            return;
        }
        zzflVar.zzd(t).zza(zzfpVarZzc);
    }

    static <T> void zza(zzha zzhaVar, T t, T t2, long j) {
        zziu.zza(t, j, zzhaVar.zzb(zziu.zzp(t, j), zziu.zzp(t2, j)));
    }

    static <T, UT, UB> void zza(zzio<UT, UB> zzioVar, T t, T t2) {
        zzioVar.zze(t, zzioVar.zzg(zzioVar.zzt(t), zzioVar.zzt(t2)));
    }

    public static void zzb(int i, List<zzeo> list, zzjj zzjjVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjjVar.zzb(i, list);
    }

    public static void zzb(int i, List<?> list, zzjj zzjjVar, zzhw zzhwVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjjVar.zzb(i, list, zzhwVar);
    }

    public static void zzb(int i, List<Float> list, zzjj zzjjVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjjVar.zzf(i, list, z);
    }

    static int zzc(int i, Object obj, zzhw zzhwVar) {
        return obj instanceof zzgm ? zzfe.zza(i, (zzgm) obj) : zzfe.zzb(i, (zzhf) obj, zzhwVar);
    }

    static int zzc(int i, List<?> list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int iZzav = zzfe.zzav(i) * size;
        if (list instanceof zzgo) {
            zzgo zzgoVar = (zzgo) list;
            while (i2 < size) {
                Object raw = zzgoVar.getRaw(i2);
                iZzav += raw instanceof zzeo ? zzfe.zzb((zzeo) raw) : zzfe.zzn((String) raw);
                i2++;
            }
        } else {
            while (i2 < size) {
                Object obj = list.get(i2);
                iZzav += obj instanceof zzeo ? zzfe.zzb((zzeo) obj) : zzfe.zzn((String) obj);
                i2++;
            }
        }
        return iZzav;
    }

    static int zzc(int i, List<?> list, zzhw zzhwVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzav = zzfe.zzav(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            iZzav += obj instanceof zzgm ? zzfe.zza((zzgm) obj) : zzfe.zzb((zzhf) obj, zzhwVar);
        }
        return iZzav;
    }

    public static void zzc(int i, List<Long> list, zzjj zzjjVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjjVar.zzc(i, list, z);
    }

    static int zzd(int i, List<zzeo> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzav = size * zzfe.zzav(i);
        for (int i2 = 0; i2 < list.size(); i2++) {
            iZzav += zzfe.zzb(list.get(i2));
        }
        return iZzav;
    }

    static int zzd(int i, List<zzhf> list, zzhw zzhwVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzc = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iZzc += zzfe.zzc(i, list.get(i2), zzhwVar);
        }
        return iZzc;
    }

    public static void zzd(int i, List<Long> list, zzjj zzjjVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjjVar.zzd(i, list, z);
    }

    static boolean zzd(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void zze(int i, List<Long> list, zzjj zzjjVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjjVar.zzn(i, list, z);
    }

    public static void zzf(int i, List<Long> list, zzjj zzjjVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjjVar.zze(i, list, z);
    }

    public static void zzg(int i, List<Long> list, zzjj zzjjVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjjVar.zzl(i, list, z);
    }

    public static void zzg(Class<?> cls) {
        Class<?> cls2;
        if (!zzfy.class.isAssignableFrom(cls) && (cls2 = zzaaa) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    public static zzio<?, ?> zzgp() {
        return zzaab;
    }

    public static zzio<?, ?> zzgq() {
        return zzaac;
    }

    public static zzio<?, ?> zzgr() {
        return zzaad;
    }

    private static Class<?> zzgs() {
        try {
            return Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class<?> zzgt() {
        try {
            return Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void zzh(int i, List<Integer> list, zzjj zzjjVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjjVar.zza(i, list, z);
    }

    public static void zzi(int i, List<Integer> list, zzjj zzjjVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjjVar.zzj(i, list, z);
    }

    public static void zzj(int i, List<Integer> list, zzjj zzjjVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjjVar.zzm(i, list, z);
    }

    private static zzio<?, ?> zzk(boolean z) {
        try {
            Class<?> clsZzgt = zzgt();
            if (clsZzgt == null) {
                return null;
            }
            return (zzio) clsZzgt.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void zzk(int i, List<Integer> list, zzjj zzjjVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjjVar.zzb(i, list, z);
    }

    public static void zzl(int i, List<Integer> list, zzjj zzjjVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjjVar.zzk(i, list, z);
    }

    public static void zzm(int i, List<Integer> list, zzjj zzjjVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjjVar.zzh(i, list, z);
    }

    public static void zzn(int i, List<Boolean> list, zzjj zzjjVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjjVar.zzi(i, list, z);
    }

    static int zzo(int i, List<Long> list, boolean z) {
        if (list.size() == 0) {
            return 0;
        }
        return zzq(list) + (list.size() * zzfe.zzav(i));
    }

    static int zzp(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzr(list) + (size * zzfe.zzav(i));
    }

    static int zzq(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzs(list) + (size * zzfe.zzav(i));
    }

    static int zzq(List<Long> list) {
        int iZzh;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgt) {
            zzgt zzgtVar = (zzgt) list;
            iZzh = 0;
            while (i < size) {
                iZzh += zzfe.zzh(zzgtVar.getLong(i));
                i++;
            }
        } else {
            iZzh = 0;
            while (i < size) {
                iZzh += zzfe.zzh(list.get(i).longValue());
                i++;
            }
        }
        return iZzh;
    }

    static int zzr(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzt(list) + (size * zzfe.zzav(i));
    }

    static int zzr(List<Long> list) {
        int iZzi;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgt) {
            zzgt zzgtVar = (zzgt) list;
            iZzi = 0;
            while (i < size) {
                iZzi += zzfe.zzi(zzgtVar.getLong(i));
                i++;
            }
        } else {
            iZzi = 0;
            while (i < size) {
                iZzi += zzfe.zzi(list.get(i).longValue());
                i++;
            }
        }
        return iZzi;
    }

    static int zzs(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzu(list) + (size * zzfe.zzav(i));
    }

    static int zzs(List<Long> list) {
        int iZzj;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgt) {
            zzgt zzgtVar = (zzgt) list;
            iZzj = 0;
            while (i < size) {
                iZzj += zzfe.zzj(zzgtVar.getLong(i));
                i++;
            }
        } else {
            iZzj = 0;
            while (i < size) {
                iZzj += zzfe.zzj(list.get(i).longValue());
                i++;
            }
        }
        return iZzj;
    }

    static int zzt(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzv(list) + (size * zzfe.zzav(i));
    }

    static int zzt(List<Integer> list) {
        int iZzbb;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzfz) {
            zzfz zzfzVar = (zzfz) list;
            iZzbb = 0;
            while (i < size) {
                iZzbb += zzfe.zzbb(zzfzVar.getInt(i));
                i++;
            }
        } else {
            iZzbb = 0;
            while (i < size) {
                iZzbb += zzfe.zzbb(list.get(i).intValue());
                i++;
            }
        }
        return iZzbb;
    }

    static int zzu(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzw(list) + (size * zzfe.zzav(i));
    }

    static int zzu(List<Integer> list) {
        int iZzaw;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzfz) {
            zzfz zzfzVar = (zzfz) list;
            iZzaw = 0;
            while (i < size) {
                iZzaw += zzfe.zzaw(zzfzVar.getInt(i));
                i++;
            }
        } else {
            iZzaw = 0;
            while (i < size) {
                iZzaw += zzfe.zzaw(list.get(i).intValue());
                i++;
            }
        }
        return iZzaw;
    }

    static int zzv(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzfe.zzl(i, 0);
    }

    static int zzv(List<Integer> list) {
        int iZzax;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzfz) {
            zzfz zzfzVar = (zzfz) list;
            iZzax = 0;
            while (i < size) {
                iZzax += zzfe.zzax(zzfzVar.getInt(i));
                i++;
            }
        } else {
            iZzax = 0;
            while (i < size) {
                iZzax += zzfe.zzax(list.get(i).intValue());
                i++;
            }
        }
        return iZzax;
    }

    static int zzw(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzfe.zzg(i, 0L);
    }

    static int zzw(List<Integer> list) {
        int iZzay;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzfz) {
            zzfz zzfzVar = (zzfz) list;
            iZzay = 0;
            while (i < size) {
                iZzay += zzfe.zzay(zzfzVar.getInt(i));
                i++;
            }
        } else {
            iZzay = 0;
            while (i < size) {
                iZzay += zzfe.zzay(list.get(i).intValue());
                i++;
            }
        }
        return iZzay;
    }

    static int zzx(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzfe.zzc(i, true);
    }

    static int zzx(List<?> list) {
        return list.size() << 2;
    }

    static int zzy(List<?> list) {
        return list.size() << 3;
    }

    static int zzz(List<?> list) {
        return list.size();
    }
}
