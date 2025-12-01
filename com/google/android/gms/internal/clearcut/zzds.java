package com.google.android.gms.internal.clearcut;

import com.google.android.gms.internal.clearcut.zzcg;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import sun.misc.Unsafe;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzds<T> implements zzef<T> {
    private static final Unsafe zzmh = zzfd.zzef();
    private final int[] zzmi;
    private final Object[] zzmj;
    private final int zzmk;
    private final int zzml;
    private final int zzmm;
    private final zzdo zzmn;
    private final boolean zzmo;
    private final boolean zzmp;
    private final boolean zzmq;
    private final boolean zzmr;
    private final int[] zzms;
    private final int[] zzmt;
    private final int[] zzmu;
    private final zzdw zzmv;
    private final zzcy zzmw;
    private final zzex<?, ?> zzmx;
    private final zzbu<?> zzmy;
    private final zzdj zzmz;

    private zzds(int[] iArr, Object[] objArr, int i, int i2, int i3, zzdo zzdoVar, boolean z, boolean z2, int[] iArr2, int[] iArr3, int[] iArr4, zzdw zzdwVar, zzcy zzcyVar, zzex<?, ?> zzexVar, zzbu<?> zzbuVar, zzdj zzdjVar) {
        this.zzmi = iArr;
        this.zzmj = objArr;
        this.zzmk = i;
        this.zzml = i2;
        this.zzmm = i3;
        this.zzmp = zzdoVar instanceof zzcg;
        this.zzmq = z;
        this.zzmo = zzbuVar != null && zzbuVar.zze(zzdoVar);
        this.zzmr = false;
        this.zzms = iArr2;
        this.zzmt = iArr3;
        this.zzmu = iArr4;
        this.zzmv = zzdwVar;
        this.zzmw = zzcyVar;
        this.zzmx = zzexVar;
        this.zzmy = zzbuVar;
        this.zzmn = zzdoVar;
        this.zzmz = zzdjVar;
    }

    private static int zza(int i, byte[] bArr, int i2, int i3, Object obj, zzay zzayVar) throws IOException {
        return zzax.zza(i, bArr, i2, i3, zzn(obj), zzayVar);
    }

    private static int zza(zzef<?> zzefVar, int i, byte[] bArr, int i2, int i3, zzcn<?> zzcnVar, zzay zzayVar) throws IOException {
        int iZza = zza((zzef) zzefVar, bArr, i2, i3, zzayVar);
        while (true) {
            zzcnVar.add(zzayVar.zzff);
            if (iZza >= i3) {
                break;
            }
            int iZza2 = zzax.zza(bArr, iZza, zzayVar);
            if (i != zzayVar.zzfd) {
                break;
            }
            iZza = zza((zzef) zzefVar, bArr, iZza2, i3, zzayVar);
        }
        return iZza;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static int zza(zzef zzefVar, byte[] bArr, int i, int i2, int i3, zzay zzayVar) throws IOException {
        zzds zzdsVar = (zzds) zzefVar;
        Object objNewInstance = zzdsVar.newInstance();
        int iZza = zzdsVar.zza((zzds) objNewInstance, bArr, i, i2, i3, zzayVar);
        zzdsVar.zzc(objNewInstance);
        zzayVar.zzff = objNewInstance;
        return iZza;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static int zza(zzef zzefVar, byte[] bArr, int i, int i2, zzay zzayVar) throws IOException {
        int iZza = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iZza = zzax.zza(i3, bArr, iZza, zzayVar);
            i3 = zzayVar.zzfd;
        }
        if (i3 < 0 || i3 > i2 - iZza) {
            throw zzco.zzbl();
        }
        Object objNewInstance = zzefVar.newInstance();
        int i4 = i3 + iZza;
        zzefVar.zza(objNewInstance, bArr, iZza, i4, zzayVar);
        zzefVar.zzc(objNewInstance);
        zzayVar.zzff = objNewInstance;
        return i4;
    }

    private static <UT, UB> int zza(zzex<UT, UB> zzexVar, T t) {
        return zzexVar.zzm(zzexVar.zzq(t));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private final int zza(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, zzay zzayVar) throws IOException {
        Object objZza;
        long jZza;
        int iZzm;
        int i9;
        Object objValueOf;
        Object objValueOf2;
        int iZza = i;
        Unsafe unsafe = zzmh;
        long j2 = this.zzmi[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                if (i5 == 1) {
                    objValueOf2 = Double.valueOf(zzax.zze(bArr, iZza));
                    unsafe.putObject(t, j, objValueOf2);
                    iZza += 8;
                    unsafe.putInt(t, j2, i4);
                }
                return iZza;
            case 52:
                if (i5 == 5) {
                    objValueOf = Float.valueOf(zzax.zzf(bArr, iZza));
                    unsafe.putObject(t, j, objValueOf);
                    iZza += 4;
                    unsafe.putInt(t, j2, i4);
                }
                return iZza;
            case 53:
            case 54:
                if (i5 == 0) {
                    iZza = zzax.zzb(bArr, iZza, zzayVar);
                    jZza = zzayVar.zzfe;
                    objZza = Long.valueOf(jZza);
                    unsafe.putObject(t, j, objZza);
                    unsafe.putInt(t, j2, i4);
                }
                return iZza;
            case 55:
            case 62:
                if (i5 == 0) {
                    iZza = zzax.zza(bArr, iZza, zzayVar);
                    iZzm = zzayVar.zzfd;
                    objZza = Integer.valueOf(iZzm);
                    unsafe.putObject(t, j, objZza);
                    unsafe.putInt(t, j2, i4);
                }
                return iZza;
            case 56:
            case 65:
                if (i5 == 1) {
                    objValueOf2 = Long.valueOf(zzax.zzd(bArr, iZza));
                    unsafe.putObject(t, j, objValueOf2);
                    iZza += 8;
                    unsafe.putInt(t, j2, i4);
                }
                return iZza;
            case 57:
            case 64:
                if (i5 == 5) {
                    objValueOf = Integer.valueOf(zzax.zzc(bArr, iZza));
                    unsafe.putObject(t, j, objValueOf);
                    iZza += 4;
                    unsafe.putInt(t, j2, i4);
                }
                return iZza;
            case 58:
                if (i5 == 0) {
                    iZza = zzax.zzb(bArr, iZza, zzayVar);
                    objZza = Boolean.valueOf(zzayVar.zzfe != 0);
                    unsafe.putObject(t, j, objZza);
                    unsafe.putInt(t, j2, i4);
                }
                return iZza;
            case 59:
                if (i5 == 2) {
                    iZza = zzax.zza(bArr, iZza, zzayVar);
                    i9 = zzayVar.zzfd;
                    if (i9 == 0) {
                        objZza = "";
                        unsafe.putObject(t, j, objZza);
                        unsafe.putInt(t, j2, i4);
                    } else {
                        if ((i6 & 536870912) != 0 && !zzff.zze(bArr, iZza, iZza + i9)) {
                            throw zzco.zzbp();
                        }
                        unsafe.putObject(t, j, new String(bArr, iZza, i9, zzci.UTF_8));
                        iZza += i9;
                        unsafe.putInt(t, j2, i4);
                    }
                }
                return iZza;
            case 60:
                if (i5 == 2) {
                    iZza = zza(zzad(i8), bArr, iZza, i2, zzayVar);
                    Object object = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                    objZza = zzayVar.zzff;
                    if (object != null) {
                        objZza = zzci.zza(object, objZza);
                    }
                    unsafe.putObject(t, j, objZza);
                    unsafe.putInt(t, j2, i4);
                }
                return iZza;
            case 61:
                if (i5 == 2) {
                    iZza = zzax.zza(bArr, iZza, zzayVar);
                    i9 = zzayVar.zzfd;
                    if (i9 == 0) {
                        objZza = zzbb.zzfi;
                        unsafe.putObject(t, j, objZza);
                        unsafe.putInt(t, j2, i4);
                    } else {
                        unsafe.putObject(t, j, zzbb.zzb(bArr, iZza, i9));
                        iZza += i9;
                        unsafe.putInt(t, j2, i4);
                    }
                }
                return iZza;
            case 63:
                if (i5 == 0) {
                    iZza = zzax.zza(bArr, iZza, zzayVar);
                    int i10 = zzayVar.zzfd;
                    zzck<?> zzckVarZzaf = zzaf(i8);
                    if (zzckVarZzaf == null || zzckVarZzaf.zzb(i10) != null) {
                        unsafe.putObject(t, j, Integer.valueOf(i10));
                        unsafe.putInt(t, j2, i4);
                    } else {
                        zzn(t).zzb(i3, Long.valueOf(i10));
                    }
                }
                return iZza;
            case 66:
                if (i5 == 0) {
                    iZza = zzax.zza(bArr, iZza, zzayVar);
                    iZzm = zzbk.zzm(zzayVar.zzfd);
                    objZza = Integer.valueOf(iZzm);
                    unsafe.putObject(t, j, objZza);
                    unsafe.putInt(t, j2, i4);
                }
                return iZza;
            case 67:
                if (i5 == 0) {
                    iZza = zzax.zzb(bArr, iZza, zzayVar);
                    jZza = zzbk.zza(zzayVar.zzfe);
                    objZza = Long.valueOf(jZza);
                    unsafe.putObject(t, j, objZza);
                    unsafe.putInt(t, j2, i4);
                }
                return iZza;
            case 68:
                if (i5 == 3) {
                    iZza = zza(zzad(i8), bArr, iZza, i2, (i3 & (-8)) | 4, zzayVar);
                    Object object2 = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                    objZza = zzayVar.zzff;
                    if (object2 != null) {
                        objZza = zzci.zza(object2, objZza);
                    }
                    unsafe.putObject(t, j, objZza);
                    unsafe.putInt(t, j2, i4);
                }
                return iZza;
            default:
                return iZza;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01a3, code lost:
    
        r11 = com.google.android.gms.internal.clearcut.zzax.zzb(r17, r1, r29);
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01ab, code lost:
    
        if (r29.zzfe == 0) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01ae, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0245, code lost:
    
        if (r1 == 0) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0247, code lost:
    
        r13.add(com.google.android.gms.internal.clearcut.zzbb.zzfi);
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x024c, code lost:
    
        if (r3 >= r19) goto L251;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x024e, code lost:
    
        r1 = com.google.android.gms.internal.clearcut.zzax.zza(r17, r3, r29);
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0254, code lost:
    
        if (r20 != r29.zzfd) goto L252;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0256, code lost:
    
        r3 = com.google.android.gms.internal.clearcut.zzax.zza(r17, r1, r29);
        r1 = r29.zzfd;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x025c, code lost:
    
        if (r1 != 0) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x025f, code lost:
    
        r13.add(com.google.android.gms.internal.clearcut.zzbb.zzb(r17, r3, r1));
        r3 = r3 + r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x0196, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x024c, code lost:
    
        r13.add(com.google.android.gms.internal.clearcut.zzbb.zzb(r17, r3, r1));
        r3 = r3 + r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:?, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:?, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0193, code lost:
    
        if (r29.zzfe != 0) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0195, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0196, code lost:
    
        r13.addBoolean(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0199, code lost:
    
        if (r11 >= r19) goto L237;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x019b, code lost:
    
        r1 = com.google.android.gms.internal.clearcut.zzax.zza(r17, r11, r29);
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01a1, code lost:
    
        if (r20 != r29.zzfd) goto L238;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01fc  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:101:0x01ab -> B:95:0x0195). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:114:0x01d8 -> B:109:0x01c5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:126:0x020a -> B:121:0x01f7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:145:0x025c -> B:140:0x0247). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final int zza(T r16, byte[] r17, int r18, int r19, int r20, int r21, int r22, int r23, long r24, int r26, long r27, com.google.android.gms.internal.clearcut.zzay r29) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 942
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.clearcut.zzds.zza(java.lang.Object, byte[], int, int, int, int, int, int, long, int, long, com.google.android.gms.internal.clearcut.zzay):int");
    }

    private final <K, V> int zza(T t, byte[] bArr, int i, int i2, int i3, int i4, long j, zzay zzayVar) throws IOException {
        Unsafe unsafe = zzmh;
        Object objZzae = zzae(i3);
        Object object = unsafe.getObject(t, j);
        if (this.zzmz.zzi(object)) {
            Object objZzk = this.zzmz.zzk(objZzae);
            this.zzmz.zzb(objZzk, object);
            unsafe.putObject(t, j, objZzk);
            object = objZzk;
        }
        zzdh<?, ?> zzdhVarZzl = this.zzmz.zzl(objZzae);
        Map<?, ?> mapZzg = this.zzmz.zzg(object);
        int iZza = zzax.zza(bArr, i, zzayVar);
        int i5 = zzayVar.zzfd;
        if (i5 < 0 || i5 > i2 - iZza) {
            throw zzco.zzbl();
        }
        int i6 = i5 + iZza;
        K k = zzdhVarZzl.zzmc;
        V v = zzdhVarZzl.zzdu;
        while (iZza < i6) {
            int iZza2 = iZza + 1;
            int i7 = bArr[iZza];
            if (i7 < 0) {
                iZza2 = zzax.zza(i7, bArr, iZza2, zzayVar);
                i7 = zzayVar.zzfd;
            }
            int i8 = i7 >>> 3;
            int i9 = i7 & 7;
            if (i8 != 1) {
                if (i8 == 2 && i9 == zzdhVarZzl.zzmd.zzel()) {
                    iZza = zza(bArr, iZza2, i2, zzdhVarZzl.zzmd, zzdhVarZzl.zzdu.getClass(), zzayVar);
                    v = zzayVar.zzff;
                } else {
                    iZza = zzax.zza(i7, bArr, iZza2, i2, zzayVar);
                }
            } else if (i9 == zzdhVarZzl.zzmb.zzel()) {
                iZza = zza(bArr, iZza2, i2, zzdhVarZzl.zzmb, (Class<?>) null, zzayVar);
                k = (K) zzayVar.zzff;
            } else {
                iZza = zzax.zza(i7, bArr, iZza2, i2, zzayVar);
            }
        }
        if (iZza != i6) {
            throw zzco.zzbo();
        }
        mapZzg.put(k, v);
        return i6;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:19:0x008a. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0093 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final int zza(T r49, byte[] r50, int r51, int r52, int r53, com.google.android.gms.internal.clearcut.zzay r54) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 864
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.clearcut.zzds.zza(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.clearcut.zzay):int");
    }

    private static int zza(byte[] bArr, int i, int i2, zzfl zzflVar, Class<?> cls, zzay zzayVar) throws IOException {
        int iZzb;
        long jZza;
        int iZzm;
        Object objValueOf;
        Object objValueOf2;
        Object objValueOf3;
        switch (zzdt.zzgq[zzflVar.ordinal()]) {
            case 1:
                iZzb = zzax.zzb(bArr, i, zzayVar);
                objValueOf = Boolean.valueOf(zzayVar.zzfe != 0);
                zzayVar.zzff = objValueOf;
                return iZzb;
            case 2:
                return zzax.zze(bArr, i, zzayVar);
            case 3:
                objValueOf3 = Double.valueOf(zzax.zze(bArr, i));
                zzayVar.zzff = objValueOf3;
                return i + 8;
            case 4:
            case 5:
                objValueOf2 = Integer.valueOf(zzax.zzc(bArr, i));
                zzayVar.zzff = objValueOf2;
                return i + 4;
            case 6:
            case 7:
                objValueOf3 = Long.valueOf(zzax.zzd(bArr, i));
                zzayVar.zzff = objValueOf3;
                return i + 8;
            case 8:
                objValueOf2 = Float.valueOf(zzax.zzf(bArr, i));
                zzayVar.zzff = objValueOf2;
                return i + 4;
            case 9:
            case 10:
            case 11:
                iZzb = zzax.zza(bArr, i, zzayVar);
                iZzm = zzayVar.zzfd;
                objValueOf = Integer.valueOf(iZzm);
                zzayVar.zzff = objValueOf;
                return iZzb;
            case 12:
            case 13:
                iZzb = zzax.zzb(bArr, i, zzayVar);
                jZza = zzayVar.zzfe;
                objValueOf = Long.valueOf(jZza);
                zzayVar.zzff = objValueOf;
                return iZzb;
            case 14:
                return zza((zzef) zzea.zzcm().zze(cls), bArr, i, i2, zzayVar);
            case 15:
                iZzb = zzax.zza(bArr, i, zzayVar);
                iZzm = zzbk.zzm(zzayVar.zzfd);
                objValueOf = Integer.valueOf(iZzm);
                zzayVar.zzff = objValueOf;
                return iZzb;
            case 16:
                iZzb = zzax.zzb(bArr, i, zzayVar);
                jZza = zzbk.zza(zzayVar.zzfe);
                objValueOf = Long.valueOf(jZza);
                zzayVar.zzff = objValueOf;
                return iZzb;
            case 17:
                return zzax.zzd(bArr, i, zzayVar);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    static <T> zzds<T> zza(Class<T> cls, zzdm zzdmVar, zzdw zzdwVar, zzcy zzcyVar, zzex<?, ?> zzexVar, zzbu<?> zzbuVar, zzdj zzdjVar) {
        int iZzcp;
        int iZzcq;
        int iZzcu;
        int iZza;
        int iZza2;
        int iZzdg;
        if (!(zzdmVar instanceof zzec)) {
            ((zzes) zzdmVar).zzcf();
            throw new NoSuchMethodError();
        }
        zzec zzecVar = (zzec) zzdmVar;
        boolean z = zzecVar.zzcf() == zzcg.zzg.zzkm;
        if (zzecVar.getFieldCount() == 0) {
            iZzcu = 0;
            iZzcp = 0;
            iZzcq = 0;
        } else {
            iZzcp = zzecVar.zzcp();
            iZzcq = zzecVar.zzcq();
            iZzcu = zzecVar.zzcu();
        }
        int[] iArr = new int[iZzcu << 2];
        Object[] objArr = new Object[iZzcu << 1];
        int[] iArr2 = zzecVar.zzcr() > 0 ? new int[zzecVar.zzcr()] : null;
        int[] iArr3 = zzecVar.zzcs() > 0 ? new int[zzecVar.zzcs()] : null;
        zzed zzedVarZzco = zzecVar.zzco();
        if (zzedVarZzco.next()) {
            int iZzcx = zzedVarZzco.zzcx();
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (iZzcx >= zzecVar.zzcv() || i >= ((iZzcx - iZzcp) << 2)) {
                    if (zzedVarZzco.zzda()) {
                        iZza = (int) zzfd.zza(zzedVarZzco.zzdb());
                        iZza2 = (int) zzfd.zza(zzedVarZzco.zzdc());
                        iZzdg = 0;
                    } else {
                        iZza = (int) zzfd.zza(zzedVarZzco.zzdd());
                        if (zzedVarZzco.zzde()) {
                            iZza2 = (int) zzfd.zza(zzedVarZzco.zzdf());
                            iZzdg = zzedVarZzco.zzdg();
                        } else {
                            iZza2 = 0;
                            iZzdg = 0;
                        }
                    }
                    iArr[i] = zzedVarZzco.zzcx();
                    int i4 = i + 1;
                    iArr[i4] = (zzedVarZzco.zzdi() ? 536870912 : 0) | (zzedVarZzco.zzdh() ? SQLiteDatabase.CREATE_IF_NECESSARY : 0) | (zzedVarZzco.zzcy() << 20) | iZza;
                    iArr[i + 2] = iZza2 | (iZzdg << 20);
                    if (zzedVarZzco.zzdl() != null) {
                        int i5 = (i / 4) << 1;
                        objArr[i5] = zzedVarZzco.zzdl();
                        if (zzedVarZzco.zzdj() != null) {
                            objArr[i5 + 1] = zzedVarZzco.zzdj();
                        } else if (zzedVarZzco.zzdk() != null) {
                            objArr[i5 + 1] = zzedVarZzco.zzdk();
                        }
                    } else if (zzedVarZzco.zzdj() != null) {
                        objArr[((i / 4) << 1) + 1] = zzedVarZzco.zzdj();
                    } else if (zzedVarZzco.zzdk() != null) {
                        objArr[((i / 4) << 1) + 1] = zzedVarZzco.zzdk();
                    }
                    int iZzcy = zzedVarZzco.zzcy();
                    if (iZzcy == zzcb.MAP.ordinal()) {
                        iArr2[i2] = i;
                        i2++;
                    } else if (iZzcy >= 18 && iZzcy <= 49) {
                        iArr3[i3] = iArr[i4] & 1048575;
                        i3++;
                    }
                    if (!zzedVarZzco.next()) {
                        break;
                    }
                    iZzcx = zzedVarZzco.zzcx();
                } else {
                    for (int i6 = 0; i6 < 4; i6++) {
                        iArr[i + i6] = -1;
                    }
                }
                i += 4;
            }
        }
        return new zzds<>(iArr, objArr, iZzcp, iZzcq, zzecVar.zzcv(), zzecVar.zzch(), z, false, zzecVar.zzct(), iArr2, iArr3, zzdwVar, zzcyVar, zzexVar, zzbuVar, zzdjVar);
    }

    private final <K, V, UT, UB> UB zza(int i, int i2, Map<K, V> map, zzck<?> zzckVar, UB ub, zzex<UT, UB> zzexVar) {
        zzdh<?, ?> zzdhVarZzl = this.zzmz.zzl(zzae(i));
        Iterator<Map.Entry<K, V>> it2 = map.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry<K, V> next = it2.next();
            if (zzckVar.zzb(((Integer) next.getValue()).intValue()) == null) {
                if (ub == null) {
                    ub = zzexVar.zzdz();
                }
                zzbg zzbgVarZzk = zzbb.zzk(zzdg.zza(zzdhVarZzl, next.getKey(), next.getValue()));
                try {
                    zzdg.zza(zzbgVarZzk.zzae(), zzdhVarZzl, next.getKey(), next.getValue());
                    zzexVar.zza((zzex<UT, UB>) ub, i2, zzbgVarZzk.zzad());
                    it2.remove();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return ub;
    }

    private static void zza(int i, Object obj, zzfr zzfrVar) throws IOException {
        if (obj instanceof String) {
            zzfrVar.zza(i, (String) obj);
        } else {
            zzfrVar.zza(i, (zzbb) obj);
        }
    }

    private static <UT, UB> void zza(zzex<UT, UB> zzexVar, T t, zzfr zzfrVar) throws IOException {
        zzexVar.zza(zzexVar.zzq(t), zzfrVar);
    }

    private final <K, V> void zza(zzfr zzfrVar, int i, Object obj, int i2) throws IOException {
        if (obj != null) {
            zzfrVar.zza(i, this.zzmz.zzl(zzae(i2)), this.zzmz.zzh(obj));
        }
    }

    private final void zza(T t, T t2, int i) {
        long jZzag = zzag(i) & 1048575;
        if (zza((zzds<T>) t2, i)) {
            Object objZzo = zzfd.zzo(t, jZzag);
            Object objZzo2 = zzfd.zzo(t2, jZzag);
            if (objZzo != null && objZzo2 != null) {
                zzfd.zza(t, jZzag, zzci.zza(objZzo, objZzo2));
                zzb((zzds<T>) t, i);
            } else if (objZzo2 != null) {
                zzfd.zza(t, jZzag, objZzo2);
                zzb((zzds<T>) t, i);
            }
        }
    }

    private final boolean zza(T t, int i) {
        if (!this.zzmq) {
            int iZzah = zzah(i);
            return (zzfd.zzj(t, (long) (iZzah & 1048575)) & (1 << (iZzah >>> 20))) != 0;
        }
        int iZzag = zzag(i);
        long j = iZzag & 1048575;
        switch ((iZzag & 267386880) >>> 20) {
            case 0:
                return zzfd.zzn(t, j) != 0.0d;
            case 1:
                return zzfd.zzm(t, j) != 0.0f;
            case 2:
                return zzfd.zzk(t, j) != 0;
            case 3:
                return zzfd.zzk(t, j) != 0;
            case 4:
                return zzfd.zzj(t, j) != 0;
            case 5:
                return zzfd.zzk(t, j) != 0;
            case 6:
                return zzfd.zzj(t, j) != 0;
            case 7:
                return zzfd.zzl(t, j);
            case 8:
                Object objZzo = zzfd.zzo(t, j);
                if (objZzo instanceof String) {
                    return !((String) objZzo).isEmpty();
                }
                if (objZzo instanceof zzbb) {
                    return !zzbb.zzfi.equals(objZzo);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzfd.zzo(t, j) != null;
            case 10:
                return !zzbb.zzfi.equals(zzfd.zzo(t, j));
            case 11:
                return zzfd.zzj(t, j) != 0;
            case 12:
                return zzfd.zzj(t, j) != 0;
            case 13:
                return zzfd.zzj(t, j) != 0;
            case 14:
                return zzfd.zzk(t, j) != 0;
            case 15:
                return zzfd.zzj(t, j) != 0;
            case 16:
                return zzfd.zzk(t, j) != 0;
            case 17:
                return zzfd.zzo(t, j) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zza(T t, int i, int i2) {
        return zzfd.zzj(t, (long) (zzah(i2) & 1048575)) == i;
    }

    private final boolean zza(T t, int i, int i2, int i3) {
        return this.zzmq ? zza((zzds<T>) t, i) : (i2 & i3) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean zza(Object obj, int i, zzef zzefVar) {
        return zzefVar.zzo(zzfd.zzo(obj, i & 1048575));
    }

    private final zzef zzad(int i) {
        int i2 = (i / 4) << 1;
        zzef zzefVar = (zzef) this.zzmj[i2];
        if (zzefVar != null) {
            return zzefVar;
        }
        zzef<T> zzefVarZze = zzea.zzcm().zze((Class) this.zzmj[i2 + 1]);
        this.zzmj[i2] = zzefVarZze;
        return zzefVarZze;
    }

    private final Object zzae(int i) {
        return this.zzmj[(i / 4) << 1];
    }

    private final zzck<?> zzaf(int i) {
        return (zzck) this.zzmj[((i / 4) << 1) + 1];
    }

    private final int zzag(int i) {
        return this.zzmi[i + 1];
    }

    private final int zzah(int i) {
        return this.zzmi[i + 2];
    }

    private final int zzai(int i) {
        int i2 = this.zzmk;
        if (i >= i2) {
            int i3 = this.zzmm;
            if (i < i3) {
                int i4 = (i - i2) << 2;
                if (this.zzmi[i4] == i) {
                    return i4;
                }
                return -1;
            }
            if (i <= this.zzml) {
                int i5 = i3 - i2;
                int length = (this.zzmi.length / 4) - 1;
                while (i5 <= length) {
                    int i6 = (length + i5) >>> 1;
                    int i7 = i6 << 2;
                    int i8 = this.zzmi[i7];
                    if (i == i8) {
                        return i7;
                    }
                    if (i < i8) {
                        length = i6 - 1;
                    } else {
                        i5 = i6 + 1;
                    }
                }
            }
        }
        return -1;
    }

    private final void zzb(T t, int i) {
        if (this.zzmq) {
            return;
        }
        int iZzah = zzah(i);
        int i2 = 1 << (iZzah >>> 20);
        long j = iZzah & 1048575;
        zzfd.zza((Object) t, j, zzfd.zzj(t, j) | i2);
    }

    private final void zzb(T t, int i, int i2) {
        zzfd.zza((Object) t, zzah(i2) & 1048575, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:172:0x049c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void zzb(T r19, com.google.android.gms.internal.clearcut.zzfr r20) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1356
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.clearcut.zzds.zzb(java.lang.Object, com.google.android.gms.internal.clearcut.zzfr):void");
    }

    private final void zzb(T t, T t2, int i) {
        int iZzag = zzag(i);
        int i2 = this.zzmi[i];
        long j = iZzag & 1048575;
        if (zza((zzds<T>) t2, i2, i)) {
            Object objZzo = zzfd.zzo(t, j);
            Object objZzo2 = zzfd.zzo(t2, j);
            if (objZzo != null && objZzo2 != null) {
                zzfd.zza(t, j, zzci.zza(objZzo, objZzo2));
                zzb((zzds<T>) t, i2, i);
            } else if (objZzo2 != null) {
                zzfd.zza(t, j, objZzo2);
                zzb((zzds<T>) t, i2, i);
            }
        }
    }

    private final boolean zzc(T t, T t2, int i) {
        return zza((zzds<T>) t, i) == zza((zzds<T>) t2, i);
    }

    private static <E> List<E> zzd(Object obj, long j) {
        return (List) zzfd.zzo(obj, j);
    }

    private static <T> double zze(T t, long j) {
        return ((Double) zzfd.zzo(t, j)).doubleValue();
    }

    private static <T> float zzf(T t, long j) {
        return ((Float) zzfd.zzo(t, j)).floatValue();
    }

    private static <T> int zzg(T t, long j) {
        return ((Integer) zzfd.zzo(t, j)).intValue();
    }

    private static <T> long zzh(T t, long j) {
        return ((Long) zzfd.zzo(t, j)).longValue();
    }

    private static <T> boolean zzi(T t, long j) {
        return ((Boolean) zzfd.zzo(t, j)).booleanValue();
    }

    private static zzey zzn(Object obj) {
        zzcg zzcgVar = (zzcg) obj;
        zzey zzeyVar = zzcgVar.zzjp;
        if (zzeyVar != zzey.zzea()) {
            return zzeyVar;
        }
        zzey zzeyVarZzeb = zzey.zzeb();
        zzcgVar.zzjp = zzeyVarZzeb;
        return zzeyVarZzeb;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01a7  */
    @Override // com.google.android.gms.internal.clearcut.zzef
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(T r10, T r11) {
        /*
            Method dump skipped, instructions count: 610
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.clearcut.zzds.equals(java.lang.Object, java.lang.Object):boolean");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0053 A[PHI: r0
  0x0053: PHI (r0v42 java.lang.Object) = (r0v41 java.lang.Object), (r0v43 java.lang.Object) binds: [B:16:0x0051, B:13:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.gms.internal.clearcut.zzef
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode(T r9) {
        /*
            Method dump skipped, instructions count: 470
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.clearcut.zzds.hashCode(java.lang.Object):int");
    }

    @Override // com.google.android.gms.internal.clearcut.zzef
    public final T newInstance() {
        return (T) this.zzmv.newInstance(this.zzmn);
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x08cd  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x08de  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x08f3  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x096c  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x097b  */
    @Override // com.google.android.gms.internal.clearcut.zzef
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zza(T r13, com.google.android.gms.internal.clearcut.zzfr r14) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 2748
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.clearcut.zzds.zza(java.lang.Object, com.google.android.gms.internal.clearcut.zzfr):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x016b, code lost:
    
        if (r9 == r8) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x016d, code lost:
    
        r10 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x018b, code lost:
    
        if (r9 == r10) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01ac, code lost:
    
        if (r9 == r10) goto L74;
     */
    @Override // com.google.android.gms.internal.clearcut.zzef
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zza(T r32, byte[] r33, int r34, int r35, com.google.android.gms.internal.clearcut.zzay r36) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 498
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.clearcut.zzds.zza(java.lang.Object, byte[], int, int, com.google.android.gms.internal.clearcut.zzay):void");
    }

    @Override // com.google.android.gms.internal.clearcut.zzef
    public final void zzc(T t) {
        int[] iArr = this.zzmt;
        if (iArr != null) {
            for (int i : iArr) {
                long jZzag = zzag(i) & 1048575;
                Object objZzo = zzfd.zzo(t, jZzag);
                if (objZzo != null) {
                    zzfd.zza(t, jZzag, this.zzmz.zzj(objZzo));
                }
            }
        }
        int[] iArr2 = this.zzmu;
        if (iArr2 != null) {
            for (int i2 : iArr2) {
                this.zzmw.zza(t, i2);
            }
        }
        this.zzmx.zzc(t);
        if (this.zzmo) {
            this.zzmy.zzc(t);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x00e5  */
    @Override // com.google.android.gms.internal.clearcut.zzef
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zzc(T r7, T r8) {
        /*
            Method dump skipped, instructions count: 402
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.clearcut.zzds.zzc(java.lang.Object, java.lang.Object):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x0469, code lost:
    
        if ((r14 & r13) != 0) goto L408;
     */
    /* JADX WARN: Code restructure failed: missing block: B:271:0x047d, code lost:
    
        if ((r14 & r13) != 0) goto L417;
     */
    /* JADX WARN: Code restructure failed: missing block: B:274:0x0483, code lost:
    
        if ((r14 & r13) != 0) goto L420;
     */
    /* JADX WARN: Code restructure failed: missing block: B:283:0x049d, code lost:
    
        if ((r14 & r13) != 0) goto L432;
     */
    /* JADX WARN: Code restructure failed: missing block: B:286:0x04a3, code lost:
    
        if ((r14 & r13) != 0) goto L436;
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x04bd, code lost:
    
        if ((r14 & r13) != 0) goto L447;
     */
    /* JADX WARN: Code restructure failed: missing block: B:407:0x06ff, code lost:
    
        if (zza((com.google.android.gms.internal.clearcut.zzds<T>) r18, r4, r6) != false) goto L408;
     */
    /* JADX WARN: Code restructure failed: missing block: B:408:0x0701, code lost:
    
        r0 = com.google.android.gms.internal.clearcut.zzbn.zzc(r4, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:416:0x0722, code lost:
    
        if (zza((com.google.android.gms.internal.clearcut.zzds<T>) r18, r4, r6) != false) goto L417;
     */
    /* JADX WARN: Code restructure failed: missing block: B:417:0x0724, code lost:
    
        r0 = com.google.android.gms.internal.clearcut.zzeh.zzc(r4, r5.getObject(r18, r2), zzad(r6));
     */
    /* JADX WARN: Code restructure failed: missing block: B:419:0x0735, code lost:
    
        if (zza((com.google.android.gms.internal.clearcut.zzds<T>) r18, r4, r6) != false) goto L420;
     */
    /* JADX WARN: Code restructure failed: missing block: B:420:0x0737, code lost:
    
        r1 = r5.getObject(r18, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:431:0x0764, code lost:
    
        if (zza((com.google.android.gms.internal.clearcut.zzds<T>) r18, r4, r6) != false) goto L432;
     */
    /* JADX WARN: Code restructure failed: missing block: B:432:0x0766, code lost:
    
        r1 = com.google.android.gms.internal.clearcut.zzbn.zzk(r4, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:435:0x0772, code lost:
    
        if (zza((com.google.android.gms.internal.clearcut.zzds<T>) r18, r4, r6) != false) goto L436;
     */
    /* JADX WARN: Code restructure failed: missing block: B:436:0x0774, code lost:
    
        r0 = com.google.android.gms.internal.clearcut.zzbn.zzh(r4, 0L);
     */
    /* JADX WARN: Code restructure failed: missing block: B:446:0x079d, code lost:
    
        if (zza((com.google.android.gms.internal.clearcut.zzds<T>) r18, r4, r6) != false) goto L447;
     */
    /* JADX WARN: Code restructure failed: missing block: B:447:0x079f, code lost:
    
        r0 = com.google.android.gms.internal.clearcut.zzbn.zzc(r4, (com.google.android.gms.internal.clearcut.zzdo) r5.getObject(r18, r2), zzad(r6));
     */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0277 A[PHI: r12
  0x0277: PHI (r12v28 int) = 
  (r12v15 int)
  (r12v16 int)
  (r12v17 int)
  (r12v18 int)
  (r12v19 int)
  (r12v20 int)
  (r12v21 int)
  (r12v22 int)
  (r12v23 int)
  (r12v24 int)
  (r12v25 int)
  (r12v26 int)
  (r12v27 int)
  (r12v30 int)
 binds: [B:151:0x0275, B:146:0x0264, B:141:0x0253, B:136:0x0242, B:131:0x0231, B:126:0x0220, B:121:0x020f, B:116:0x01fe, B:111:0x01ec, B:106:0x01da, B:101:0x01c8, B:96:0x01b6, B:91:0x01a4, B:86:0x0192] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0322 A[PHI: r1
  0x0322: PHI (r1v83 java.lang.Object) = (r1v46 java.lang.Object), (r1v86 java.lang.Object) binds: [B:186:0x031f, B:41:0x00a2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0347 A[PHI: r1
  0x0347: PHI (r1v80 java.lang.Object) = (r1v46 java.lang.Object), (r1v77 java.lang.Object), (r1v86 java.lang.Object) binds: [B:186:0x031f, B:194:0x0343, B:41:0x00a2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:235:0x03f5 A[PHI: r15
  0x03f5: PHI (r15v15 int) = 
  (r15v1 int)
  (r15v1 int)
  (r15v1 int)
  (r15v1 int)
  (r15v1 int)
  (r15v1 int)
  (r15v1 int)
  (r15v1 int)
  (r15v1 int)
  (r15v1 int)
  (r15v1 int)
  (r15v1 int)
  (r15v1 int)
  (r15v1 int)
  (r15v1 int)
  (r15v1 int)
  (r15v1 int)
  (r15v1 int)
  (r15v1 int)
  (r15v1 int)
  (r15v1 int)
  (r15v1 int)
  (r15v1 int)
  (r15v1 int)
  (r15v1 int)
  (r15v1 int)
  (r15v1 int)
  (r15v1 int)
  (r15v1 int)
  (r15v1 int)
  (r15v1 int)
  (r15v1 int)
  (r15v1 int)
  (r15v1 int)
  (r15v1 int)
  (r15v1 int)
  (r15v1 int)
  (r15v5 int)
  (r15v1 int)
  (r15v1 int)
  (r15v1 int)
  (r15v1 int)
  (r15v1 int)
  (r15v1 int)
  (r15v6 int)
  (r15v1 int)
  (r15v1 int)
 binds: [B:234:0x03f2, B:446:0x079d, B:442:0x078e, B:438:0x077f, B:435:0x0772, B:431:0x0764, B:427:0x0755, B:423:0x0746, B:419:0x0735, B:416:0x0722, B:410:0x070b, B:407:0x06ff, B:404:0x06f3, B:401:0x06e5, B:398:0x06d5, B:395:0x06c5, B:392:0x06b5, B:389:0x06a8, B:386:0x069a, B:378:0x0660, B:373:0x064f, B:368:0x063e, B:363:0x062d, B:358:0x061c, B:353:0x060b, B:348:0x05fa, B:343:0x05e9, B:338:0x05d7, B:333:0x05c5, B:328:0x05b3, B:323:0x05a1, B:318:0x058f, B:313:0x057d, B:295:0x04bd, B:292:0x04b3, B:289:0x04a9, B:286:0x04a3, B:433:0x076b, B:283:0x049d, B:280:0x0493, B:277:0x0489, B:274:0x0483, B:271:0x047d, B:266:0x046f, B:448:0x07ad, B:263:0x0469, B:260:0x045e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:381:0x0666 A[PHI: r2
  0x0666: PHI (r2v17 int) = 
  (r2v4 int)
  (r2v5 int)
  (r2v6 int)
  (r2v7 int)
  (r2v8 int)
  (r2v9 int)
  (r2v10 int)
  (r2v11 int)
  (r2v12 int)
  (r2v13 int)
  (r2v14 int)
  (r2v15 int)
  (r2v16 int)
  (r2v19 int)
 binds: [B:380:0x0664, B:375:0x0653, B:370:0x0642, B:365:0x0631, B:360:0x0620, B:355:0x060f, B:350:0x05fe, B:345:0x05ed, B:340:0x05db, B:335:0x05c9, B:330:0x05b7, B:325:0x05a5, B:320:0x0593, B:315:0x0581] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:414:0x0716 A[PHI: r1
  0x0716: PHI (r1v41 java.lang.Object) = (r1v2 java.lang.Object), (r1v43 java.lang.Object) binds: [B:412:0x0713, B:268:0x0477] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:421:0x073b A[PHI: r1
  0x073b: PHI (r1v39 java.lang.Object) = (r1v2 java.lang.Object), (r1v37 java.lang.Object), (r1v43 java.lang.Object) binds: [B:412:0x0713, B:420:0x0737, B:268:0x0477] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.gms.internal.clearcut.zzef
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int zzm(T r18) {
        /*
            Method dump skipped, instructions count: 2308
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.clearcut.zzds.zzm(java.lang.Object):int");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ca  */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [com.google.android.gms.internal.clearcut.zzef] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.google.android.gms.internal.clearcut.zzef] */
    @Override // com.google.android.gms.internal.clearcut.zzef
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean zzo(T r17) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.clearcut.zzds.zzo(java.lang.Object):boolean");
    }
}
