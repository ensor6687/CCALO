package com.google.android.gms.internal.vision;

import com.google.android.gms.internal.vision.zzfr;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzfp<FieldDescriptorType extends zzfr<FieldDescriptorType>> {
    private static final zzfp zztp = new zzfp(true);
    private boolean zztn;
    private boolean zzto = false;
    private final zzhz<FieldDescriptorType, Object> zztm = zzhz.zzbo(16);

    private zzfp() {
    }

    private zzfp(boolean z) {
        zzci();
    }

    static int zza(zzjd zzjdVar, int i, Object obj) {
        int iZzav = zzfe.zzav(i);
        if (zzjdVar == zzjd.zzacd) {
            zzga.zzf((zzhf) obj);
            iZzav <<= 1;
        }
        return iZzav + zzb(zzjdVar, obj);
    }

    static void zza(zzfe zzfeVar, zzjd zzjdVar, int i, Object obj) throws IOException {
        if (zzjdVar == zzjd.zzacd) {
            zzhf zzhfVar = (zzhf) obj;
            zzga.zzf(zzhfVar);
            zzfeVar.zzd(i, 3);
            zzhfVar.zzb(zzfeVar);
            zzfeVar.zzd(i, 4);
        }
        zzfeVar.zzd(i, zzjdVar.zzhp());
        switch (zzfq.zzrr[zzjdVar.ordinal()]) {
            case 1:
                zzfeVar.zza(((Double) obj).doubleValue());
                break;
            case 2:
                zzfeVar.zzf(((Float) obj).floatValue());
                break;
            case 3:
                zzfeVar.zze(((Long) obj).longValue());
                break;
            case 4:
                zzfeVar.zze(((Long) obj).longValue());
                break;
            case 5:
                zzfeVar.zzar(((Integer) obj).intValue());
                break;
            case 6:
                zzfeVar.zzg(((Long) obj).longValue());
                break;
            case 7:
                zzfeVar.zzau(((Integer) obj).intValue());
                break;
            case 8:
                zzfeVar.zzh(((Boolean) obj).booleanValue());
                break;
            case 9:
                ((zzhf) obj).zzb(zzfeVar);
                break;
            case 10:
                zzfeVar.zzb((zzhf) obj);
                break;
            case 11:
                if (!(obj instanceof zzeo)) {
                    zzfeVar.zzm((String) obj);
                    break;
                } else {
                    zzfeVar.zza((zzeo) obj);
                    break;
                }
            case 12:
                if (!(obj instanceof zzeo)) {
                    byte[] bArr = (byte[]) obj;
                    zzfeVar.zzf(bArr, 0, bArr.length);
                    break;
                } else {
                    zzfeVar.zza((zzeo) obj);
                    break;
                }
            case 13:
                zzfeVar.zzas(((Integer) obj).intValue());
                break;
            case 14:
                zzfeVar.zzau(((Integer) obj).intValue());
                break;
            case 15:
                zzfeVar.zzg(((Long) obj).longValue());
                break;
            case 16:
                zzfeVar.zzat(((Integer) obj).intValue());
                break;
            case 17:
                zzfeVar.zzf(((Long) obj).longValue());
                break;
            case 18:
                if (!(obj instanceof zzgb)) {
                    zzfeVar.zzar(((Integer) obj).intValue());
                    break;
                } else {
                    zzfeVar.zzar(((zzgb) obj).zzr());
                    break;
                }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0011. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void zza(com.google.android.gms.internal.vision.zzjd r2, java.lang.Object r3) {
        /*
            com.google.android.gms.internal.vision.zzga.checkNotNull(r3)
            int[] r1 = com.google.android.gms.internal.vision.zzfq.zztq
            com.google.android.gms.internal.vision.zzji r0 = r2.zzho()
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r2 = 1
            r1 = 0
            switch(r0) {
                case 1: goto L17;
                case 2: goto L1a;
                case 3: goto L1d;
                case 4: goto L20;
                case 5: goto L23;
                case 6: goto L26;
                case 7: goto L29;
                case 8: goto L32;
                case 9: goto L3b;
                default: goto L14;
            }
        L14:
            if (r1 == 0) goto L47
            return
        L17:
            boolean r2 = r3 instanceof java.lang.Integer
            goto L43
        L1a:
            boolean r2 = r3 instanceof java.lang.Long
            goto L43
        L1d:
            boolean r2 = r3 instanceof java.lang.Float
            goto L43
        L20:
            boolean r2 = r3 instanceof java.lang.Double
            goto L43
        L23:
            boolean r2 = r3 instanceof java.lang.Boolean
            goto L43
        L26:
            boolean r2 = r3 instanceof java.lang.String
            goto L43
        L29:
            boolean r0 = r3 instanceof com.google.android.gms.internal.vision.zzeo
            if (r0 != 0) goto L43
            boolean r0 = r3 instanceof byte[]
            if (r0 == 0) goto L45
            goto L43
        L32:
            boolean r0 = r3 instanceof java.lang.Integer
            if (r0 != 0) goto L43
            boolean r0 = r3 instanceof com.google.android.gms.internal.vision.zzgb
            if (r0 == 0) goto L45
            goto L43
        L3b:
            boolean r0 = r3 instanceof com.google.android.gms.internal.vision.zzhf
            if (r0 != 0) goto L43
            boolean r0 = r3 instanceof com.google.android.gms.internal.vision.zzgi
            if (r0 == 0) goto L45
        L43:
            r1 = r2
            goto L14
        L45:
            r2 = r1
            goto L43
        L47:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Wrong object type used with protocol message reflection."
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.vision.zzfp.zza(com.google.android.gms.internal.vision.zzjd, java.lang.Object):void");
    }

    private static int zzb(zzjd zzjdVar, Object obj) {
        switch (zzfq.zzrr[zzjdVar.ordinal()]) {
            case 1:
                return zzfe.zzb(((Double) obj).doubleValue());
            case 2:
                return zzfe.zzg(((Float) obj).floatValue());
            case 3:
                return zzfe.zzh(((Long) obj).longValue());
            case 4:
                return zzfe.zzi(((Long) obj).longValue());
            case 5:
                return zzfe.zzaw(((Integer) obj).intValue());
            case 6:
                return zzfe.zzk(((Long) obj).longValue());
            case 7:
                return zzfe.zzaz(((Integer) obj).intValue());
            case 8:
                return zzfe.zzi(((Boolean) obj).booleanValue());
            case 9:
                return zzfe.zzd((zzhf) obj);
            case 10:
                return obj instanceof zzgi ? zzfe.zza((zzgi) obj) : zzfe.zzc((zzhf) obj);
            case 11:
                return obj instanceof zzeo ? zzfe.zzb((zzeo) obj) : zzfe.zzn((String) obj);
            case 12:
                return obj instanceof zzeo ? zzfe.zzb((zzeo) obj) : zzfe.zzh((byte[]) obj);
            case 13:
                return zzfe.zzax(((Integer) obj).intValue());
            case 14:
                return zzfe.zzba(((Integer) obj).intValue());
            case 15:
                return zzfe.zzl(((Long) obj).longValue());
            case 16:
                return zzfe.zzay(((Integer) obj).intValue());
            case 17:
                return zzfe.zzj(((Long) obj).longValue());
            case 18:
                return obj instanceof zzgb ? zzfe.zzbb(((zzgb) obj).zzr()) : zzfe.zzbb(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    private static boolean zzb(Map.Entry<FieldDescriptorType, Object> entry) {
        FieldDescriptorType key = entry.getKey();
        if (key.zzet() == zzji.MESSAGE) {
            if (key.zzeu()) {
                Iterator it2 = ((List) entry.getValue()).iterator();
                while (it2.hasNext()) {
                    if (!((zzhf) it2.next()).isInitialized()) {
                        return false;
                    }
                }
            } else {
                Object value = entry.getValue();
                if (!(value instanceof zzhf)) {
                    if (value instanceof zzgi) {
                        return true;
                    }
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
                if (!((zzhf) value).isInitialized()) {
                    return false;
                }
            }
        }
        return true;
    }

    private static int zzc(zzfr<?> zzfrVar, Object obj) {
        zzjd zzjdVarZzes = zzfrVar.zzes();
        int iZzr = zzfrVar.zzr();
        if (!zzfrVar.zzeu()) {
            return zza(zzjdVarZzes, iZzr, obj);
        }
        int iZza = 0;
        if (zzfrVar.zzev()) {
            Iterator it2 = ((List) obj).iterator();
            while (it2.hasNext()) {
                iZza += zzb(zzjdVarZzes, it2.next());
            }
            return zzfe.zzav(iZzr) + iZza + zzfe.zzbd(iZza);
        }
        Iterator it3 = ((List) obj).iterator();
        while (it3.hasNext()) {
            iZza += zza(zzjdVarZzes, iZzr, it3.next());
        }
        return iZza;
    }

    private final void zzc(Map.Entry<FieldDescriptorType, Object> entry) {
        FieldDescriptorType key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof zzgi) {
            value = zzgi.zzfr();
        }
        if (key.zzeu()) {
            Object objZza = zza((zzfp<FieldDescriptorType>) key);
            if (objZza == null) {
                objZza = new ArrayList();
            }
            Iterator it2 = ((List) value).iterator();
            while (it2.hasNext()) {
                ((List) objZza).add(zzf(it2.next()));
            }
            this.zztm.zza((zzhz<FieldDescriptorType, Object>) key, (FieldDescriptorType) objZza);
            return;
        }
        if (key.zzet() != zzji.MESSAGE) {
            this.zztm.zza((zzhz<FieldDescriptorType, Object>) key, (FieldDescriptorType) zzf(value));
            return;
        }
        Object objZza2 = zza((zzfp<FieldDescriptorType>) key);
        if (objZza2 == null) {
            this.zztm.zza((zzhz<FieldDescriptorType, Object>) key, (FieldDescriptorType) zzf(value));
        } else {
            this.zztm.zza((zzhz<FieldDescriptorType, Object>) key, (FieldDescriptorType) (objZza2 instanceof zzhm ? key.zza((zzhm) objZza2, (zzhm) value) : key.zza(((zzhf) objZza2).zzez(), (zzhf) value).zzfg()));
        }
    }

    private static int zzd(Map.Entry<FieldDescriptorType, Object> entry) {
        FieldDescriptorType key = entry.getKey();
        Object value = entry.getValue();
        return (key.zzet() != zzji.MESSAGE || key.zzeu() || key.zzev()) ? zzc(key, value) : value instanceof zzgi ? zzfe.zzb(entry.getKey().zzr(), (zzgi) value) : zzfe.zzd(entry.getKey().zzr(), (zzhf) value);
    }

    public static <T extends zzfr<T>> zzfp<T> zzep() {
        return zztp;
    }

    private static Object zzf(Object obj) {
        if (obj instanceof zzhm) {
            return ((zzhm) obj).zzgh();
        }
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        zzfp zzfpVar = new zzfp();
        for (int i = 0; i < this.zztm.zzgu(); i++) {
            Map.Entry<K, Object> entryZzbp = this.zztm.zzbp(i);
            zzfpVar.zza((zzfp) entryZzbp.getKey(), entryZzbp.getValue());
        }
        Iterator it2 = this.zztm.zzgv().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            zzfpVar.zza((zzfp) entry.getKey(), entry.getValue());
        }
        zzfpVar.zzto = this.zzto;
        return zzfpVar;
    }

    final Iterator<Map.Entry<FieldDescriptorType, Object>> descendingIterator() {
        return this.zzto ? new zzgl(this.zztm.zzgw().iterator()) : this.zztm.zzgw().iterator();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzfp) {
            return this.zztm.equals(((zzfp) obj).zztm);
        }
        return false;
    }

    public final int hashCode() {
        return this.zztm.hashCode();
    }

    final boolean isEmpty() {
        return this.zztm.isEmpty();
    }

    public final boolean isImmutable() {
        return this.zztn;
    }

    public final boolean isInitialized() {
        for (int i = 0; i < this.zztm.zzgu(); i++) {
            if (!zzb(this.zztm.zzbp(i))) {
                return false;
            }
        }
        Iterator it2 = this.zztm.zzgv().iterator();
        while (it2.hasNext()) {
            if (!zzb((Map.Entry) it2.next())) {
                return false;
            }
        }
        return true;
    }

    public final Iterator<Map.Entry<FieldDescriptorType, Object>> iterator() {
        return this.zzto ? new zzgl(this.zztm.entrySet().iterator()) : this.zztm.entrySet().iterator();
    }

    public final Object zza(FieldDescriptorType fielddescriptortype) {
        Object obj = this.zztm.get(fielddescriptortype);
        return obj instanceof zzgi ? zzgi.zzfr() : obj;
    }

    public final void zza(zzfp<FieldDescriptorType> zzfpVar) {
        for (int i = 0; i < zzfpVar.zztm.zzgu(); i++) {
            zzc(zzfpVar.zztm.zzbp(i));
        }
        Iterator it2 = zzfpVar.zztm.zzgv().iterator();
        while (it2.hasNext()) {
            zzc((Map.Entry) it2.next());
        }
    }

    public final void zza(FieldDescriptorType fielddescriptortype, Object obj) {
        if (!fielddescriptortype.zzeu()) {
            zza(fielddescriptortype.zzes(), obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                zza(fielddescriptortype.zzes(), obj2);
            }
            obj = arrayList;
        }
        if (obj instanceof zzgi) {
            this.zzto = true;
        }
        this.zztm.zza((zzhz<FieldDescriptorType, Object>) fielddescriptortype, (FieldDescriptorType) obj);
    }

    public final void zzb(FieldDescriptorType fielddescriptortype, Object obj) {
        List arrayList;
        if (!fielddescriptortype.zzeu()) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        zza(fielddescriptortype.zzes(), obj);
        Object objZza = zza((zzfp<FieldDescriptorType>) fielddescriptortype);
        if (objZza == null) {
            arrayList = new ArrayList();
            this.zztm.zza((zzhz<FieldDescriptorType, Object>) fielddescriptortype, (FieldDescriptorType) arrayList);
        } else {
            arrayList = (List) objZza;
        }
        arrayList.add(obj);
    }

    public final void zzci() {
        if (this.zztn) {
            return;
        }
        this.zztm.zzci();
        this.zztn = true;
    }

    public final int zzeq() {
        int iZzc = 0;
        for (int i = 0; i < this.zztm.zzgu(); i++) {
            Map.Entry<K, Object> entryZzbp = this.zztm.zzbp(i);
            iZzc += zzc((zzfr) entryZzbp.getKey(), entryZzbp.getValue());
        }
        Iterator it2 = this.zztm.zzgv().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            iZzc += zzc((zzfr) entry.getKey(), entry.getValue());
        }
        return iZzc;
    }

    public final int zzer() {
        int iZzd = 0;
        for (int i = 0; i < this.zztm.zzgu(); i++) {
            iZzd += zzd(this.zztm.zzbp(i));
        }
        Iterator it2 = this.zztm.zzgv().iterator();
        while (it2.hasNext()) {
            iZzd += zzd((Map.Entry) it2.next());
        }
        return iZzd;
    }
}
