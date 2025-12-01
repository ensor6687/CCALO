package com.google.android.gms.internal.vision;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.internal.vision.zzfy;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import sun.misc.Unsafe;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzhj<T> implements zzhw<T> {
    private static final int[] zzzb = new int[0];
    private static final Unsafe zzzc = zziu.zzhj();
    private final int[] zzzd;
    private final Object[] zzze;
    private final int zzzf;
    private final int zzzg;
    private final zzhf zzzh;
    private final boolean zzzi;
    private final boolean zzzj;
    private final boolean zzzk;
    private final boolean zzzl;
    private final int[] zzzm;
    private final int zzzn;
    private final int zzzo;
    private final zzhn zzzp;
    private final zzgp zzzq;
    private final zzio<?, ?> zzzr;
    private final zzfl<?> zzzs;
    private final zzha zzzt;

    private zzhj(int[] iArr, Object[] objArr, int i, int i2, zzhf zzhfVar, boolean z, boolean z2, int[] iArr2, int i3, int i4, zzhn zzhnVar, zzgp zzgpVar, zzio<?, ?> zzioVar, zzfl<?> zzflVar, zzha zzhaVar) {
        this.zzzd = iArr;
        this.zzze = objArr;
        this.zzzf = i;
        this.zzzg = i2;
        this.zzzj = zzhfVar instanceof zzfy;
        this.zzzk = z;
        this.zzzi = zzflVar != null && zzflVar.zze(zzhfVar);
        this.zzzl = false;
        this.zzzm = iArr2;
        this.zzzn = i3;
        this.zzzo = i4;
        this.zzzp = zzhnVar;
        this.zzzq = zzgpVar;
        this.zzzr = zzioVar;
        this.zzzs = zzflVar;
        this.zzzh = zzhfVar;
        this.zzzt = zzhaVar;
    }

    private static int zza(int i, byte[] bArr, int i2, int i3, Object obj, zzei zzeiVar) throws IOException {
        return zzeh.zza(i, bArr, i2, i3, zzq(obj), zzeiVar);
    }

    private static int zza(zzhw<?> zzhwVar, int i, byte[] bArr, int i2, int i3, zzge<?> zzgeVar, zzei zzeiVar) throws IOException {
        int iZza = zza((zzhw) zzhwVar, bArr, i2, i3, zzeiVar);
        zzgeVar.add(zzeiVar.zzrq);
        while (iZza < i3) {
            int iZza2 = zzeh.zza(bArr, iZza, zzeiVar);
            if (i != zzeiVar.zzro) {
                break;
            }
            iZza = zza((zzhw) zzhwVar, bArr, iZza2, i3, zzeiVar);
            zzgeVar.add(zzeiVar.zzrq);
        }
        return iZza;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static int zza(zzhw zzhwVar, byte[] bArr, int i, int i2, int i3, zzei zzeiVar) throws IOException {
        zzhj zzhjVar = (zzhj) zzhwVar;
        Object objNewInstance = zzhjVar.newInstance();
        int iZza = zzhjVar.zza((zzhj) objNewInstance, bArr, i, i2, i3, zzeiVar);
        zzhjVar.zze(objNewInstance);
        zzeiVar.zzrq = objNewInstance;
        return iZza;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static int zza(zzhw zzhwVar, byte[] bArr, int i, int i2, zzei zzeiVar) throws IOException {
        int iZza = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iZza = zzeh.zza(i3, bArr, iZza, zzeiVar);
            i3 = zzeiVar.zzro;
        }
        if (i3 < 0 || i3 > i2 - iZza) {
            throw zzgf.zzfh();
        }
        Object objNewInstance = zzhwVar.newInstance();
        int i4 = i3 + iZza;
        zzhwVar.zza(objNewInstance, bArr, iZza, i4, zzeiVar);
        zzhwVar.zze(objNewInstance);
        zzeiVar.zzrq = objNewInstance;
        return i4;
    }

    private static <UT, UB> int zza(zzio<UT, UB> zzioVar, T t) {
        return zzioVar.zzp(zzioVar.zzt(t));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private final int zza(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, zzei zzeiVar) throws IOException {
        int iZza = i;
        Unsafe unsafe = zzzc;
        long j2 = this.zzzd[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                if (i5 == 1) {
                    unsafe.putObject(t, j, Double.valueOf(zzeh.zzc(bArr, iZza)));
                    iZza += 8;
                    unsafe.putInt(t, j2, i4);
                }
                return iZza;
            case 52:
                if (i5 == 5) {
                    unsafe.putObject(t, j, Float.valueOf(zzeh.zzd(bArr, iZza)));
                    iZza += 4;
                    unsafe.putInt(t, j2, i4);
                }
                return iZza;
            case 53:
            case 54:
                if (i5 == 0) {
                    iZza = zzeh.zzb(bArr, iZza, zzeiVar);
                    unsafe.putObject(t, j, Long.valueOf(zzeiVar.zzrp));
                    unsafe.putInt(t, j2, i4);
                }
                return iZza;
            case 55:
            case 62:
                if (i5 == 0) {
                    iZza = zzeh.zza(bArr, iZza, zzeiVar);
                    unsafe.putObject(t, j, Integer.valueOf(zzeiVar.zzro));
                    unsafe.putInt(t, j2, i4);
                }
                return iZza;
            case 56:
            case 65:
                if (i5 == 1) {
                    unsafe.putObject(t, j, Long.valueOf(zzeh.zzb(bArr, iZza)));
                    iZza += 8;
                    unsafe.putInt(t, j2, i4);
                }
                return iZza;
            case 57:
            case 64:
                if (i5 == 5) {
                    unsafe.putObject(t, j, Integer.valueOf(zzeh.zza(bArr, iZza)));
                    iZza += 4;
                    unsafe.putInt(t, j2, i4);
                }
                return iZza;
            case 58:
                if (i5 == 0) {
                    iZza = zzeh.zzb(bArr, iZza, zzeiVar);
                    unsafe.putObject(t, j, Boolean.valueOf(zzeiVar.zzrp != 0));
                    unsafe.putInt(t, j2, i4);
                }
                return iZza;
            case 59:
                if (i5 == 2) {
                    iZza = zzeh.zza(bArr, iZza, zzeiVar);
                    int i9 = zzeiVar.zzro;
                    if (i9 == 0) {
                        unsafe.putObject(t, j, "");
                    } else {
                        if ((i6 & 536870912) != 0 && !zziw.zzg(bArr, iZza, iZza + i9)) {
                            throw zzgf.zzfp();
                        }
                        unsafe.putObject(t, j, new String(bArr, iZza, i9, zzga.UTF_8));
                        iZza += i9;
                    }
                    unsafe.putInt(t, j2, i4);
                }
                return iZza;
            case 60:
                if (i5 == 2) {
                    iZza = zza(zzbh(i8), bArr, iZza, i2, zzeiVar);
                    Object object = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                    if (object == null) {
                        unsafe.putObject(t, j, zzeiVar.zzrq);
                    } else {
                        unsafe.putObject(t, j, zzga.zza(object, zzeiVar.zzrq));
                    }
                    unsafe.putInt(t, j2, i4);
                }
                return iZza;
            case 61:
                if (i5 == 2) {
                    iZza = zzeh.zze(bArr, iZza, zzeiVar);
                    unsafe.putObject(t, j, zzeiVar.zzrq);
                    unsafe.putInt(t, j2, i4);
                }
                return iZza;
            case 63:
                if (i5 == 0) {
                    iZza = zzeh.zza(bArr, iZza, zzeiVar);
                    int i10 = zzeiVar.zzro;
                    zzgd zzgdVarZzbj = zzbj(i8);
                    if (zzgdVarZzbj == null || zzgdVarZzbj.zzh(i10)) {
                        unsafe.putObject(t, j, Integer.valueOf(i10));
                        unsafe.putInt(t, j2, i4);
                    } else {
                        zzq(t).zzb(i3, Long.valueOf(i10));
                    }
                }
                return iZza;
            case 66:
                if (i5 == 0) {
                    iZza = zzeh.zza(bArr, iZza, zzeiVar);
                    unsafe.putObject(t, j, Integer.valueOf(zzez.zzaq(zzeiVar.zzro)));
                    unsafe.putInt(t, j2, i4);
                }
                return iZza;
            case 67:
                if (i5 == 0) {
                    iZza = zzeh.zzb(bArr, iZza, zzeiVar);
                    unsafe.putObject(t, j, Long.valueOf(zzez.zzd(zzeiVar.zzrp)));
                    unsafe.putInt(t, j2, i4);
                }
                return iZza;
            case 68:
                if (i5 == 3) {
                    iZza = zza(zzbh(i8), bArr, iZza, i2, (i3 & (-8)) | 4, zzeiVar);
                    Object object2 = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                    if (object2 == null) {
                        unsafe.putObject(t, j, zzeiVar.zzrq);
                    } else {
                        unsafe.putObject(t, j, zzga.zza(object2, zzeiVar.zzrq));
                    }
                    unsafe.putInt(t, j2, i4);
                }
                return iZza;
            default:
                return iZza;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int zza(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, zzei zzeiVar) throws IOException {
        int iZza;
        int iZza2 = i;
        Unsafe unsafe = zzzc;
        zzge zzgeVarZzah = (zzge) unsafe.getObject(t, j2);
        if (!zzgeVarZzah.zzch()) {
            int size = zzgeVarZzah.size();
            zzgeVarZzah = zzgeVarZzah.zzah(size == 0 ? 10 : size << 1);
            unsafe.putObject(t, j2, zzgeVarZzah);
        }
        switch (i7) {
            case 18:
            case 35:
                if (i5 == 2) {
                    zzfh zzfhVar = (zzfh) zzgeVarZzah;
                    int iZza3 = zzeh.zza(bArr, iZza2, zzeiVar);
                    int i8 = zzeiVar.zzro + iZza3;
                    while (iZza3 < i8) {
                        zzfhVar.zzc(zzeh.zzc(bArr, iZza3));
                        iZza3 += 8;
                    }
                    if (iZza3 == i8) {
                        return iZza3;
                    }
                    throw zzgf.zzfh();
                }
                if (i5 == 1) {
                    zzfh zzfhVar2 = (zzfh) zzgeVarZzah;
                    zzfhVar2.zzc(zzeh.zzc(bArr, iZza2));
                    while (true) {
                        int i9 = iZza2 + 8;
                        if (i9 >= i2) {
                            return i9;
                        }
                        iZza2 = zzeh.zza(bArr, i9, zzeiVar);
                        if (i3 != zzeiVar.zzro) {
                            return i9;
                        }
                        zzfhVar2.zzc(zzeh.zzc(bArr, iZza2));
                    }
                }
                break;
            case 19:
            case 36:
                if (i5 == 2) {
                    zzfv zzfvVar = (zzfv) zzgeVarZzah;
                    int iZza4 = zzeh.zza(bArr, iZza2, zzeiVar);
                    int i10 = zzeiVar.zzro + iZza4;
                    while (iZza4 < i10) {
                        zzfvVar.zzh(zzeh.zzd(bArr, iZza4));
                        iZza4 += 4;
                    }
                    if (iZza4 == i10) {
                        return iZza4;
                    }
                    throw zzgf.zzfh();
                }
                if (i5 == 5) {
                    zzfv zzfvVar2 = (zzfv) zzgeVarZzah;
                    zzfvVar2.zzh(zzeh.zzd(bArr, iZza2));
                    while (true) {
                        int i11 = iZza2 + 4;
                        if (i11 >= i2) {
                            return i11;
                        }
                        iZza2 = zzeh.zza(bArr, i11, zzeiVar);
                        if (i3 != zzeiVar.zzro) {
                            return i11;
                        }
                        zzfvVar2.zzh(zzeh.zzd(bArr, iZza2));
                    }
                }
                break;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i5 == 2) {
                    zzgt zzgtVar = (zzgt) zzgeVarZzah;
                    int iZza5 = zzeh.zza(bArr, iZza2, zzeiVar);
                    int i12 = zzeiVar.zzro + iZza5;
                    while (iZza5 < i12) {
                        iZza5 = zzeh.zzb(bArr, iZza5, zzeiVar);
                        zzgtVar.zzp(zzeiVar.zzrp);
                    }
                    if (iZza5 == i12) {
                        return iZza5;
                    }
                    throw zzgf.zzfh();
                }
                if (i5 == 0) {
                    zzgt zzgtVar2 = (zzgt) zzgeVarZzah;
                    int iZzb = zzeh.zzb(bArr, iZza2, zzeiVar);
                    zzgtVar2.zzp(zzeiVar.zzrp);
                    while (iZzb < i2) {
                        int iZza6 = zzeh.zza(bArr, iZzb, zzeiVar);
                        if (i3 != zzeiVar.zzro) {
                            return iZzb;
                        }
                        iZzb = zzeh.zzb(bArr, iZza6, zzeiVar);
                        zzgtVar2.zzp(zzeiVar.zzrp);
                    }
                    return iZzb;
                }
                break;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 == 2) {
                    return zzeh.zza(bArr, iZza2, (zzge<?>) zzgeVarZzah, zzeiVar);
                }
                if (i5 == 0) {
                    return zzeh.zza(i3, bArr, iZza2, i2, (zzge<?>) zzgeVarZzah, zzeiVar);
                }
                break;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 == 2) {
                    zzgt zzgtVar3 = (zzgt) zzgeVarZzah;
                    int iZza7 = zzeh.zza(bArr, iZza2, zzeiVar);
                    int i13 = zzeiVar.zzro + iZza7;
                    while (iZza7 < i13) {
                        zzgtVar3.zzp(zzeh.zzb(bArr, iZza7));
                        iZza7 += 8;
                    }
                    if (iZza7 == i13) {
                        return iZza7;
                    }
                    throw zzgf.zzfh();
                }
                if (i5 == 1) {
                    zzgt zzgtVar4 = (zzgt) zzgeVarZzah;
                    zzgtVar4.zzp(zzeh.zzb(bArr, iZza2));
                    while (true) {
                        int i14 = iZza2 + 8;
                        if (i14 >= i2) {
                            return i14;
                        }
                        iZza2 = zzeh.zza(bArr, i14, zzeiVar);
                        if (i3 != zzeiVar.zzro) {
                            return i14;
                        }
                        zzgtVar4.zzp(zzeh.zzb(bArr, iZza2));
                    }
                }
                break;
            case 24:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
            case 41:
            case 45:
                if (i5 == 2) {
                    zzfz zzfzVar = (zzfz) zzgeVarZzah;
                    int iZza8 = zzeh.zza(bArr, iZza2, zzeiVar);
                    int i15 = zzeiVar.zzro + iZza8;
                    while (iZza8 < i15) {
                        zzfzVar.zzbg(zzeh.zza(bArr, iZza8));
                        iZza8 += 4;
                    }
                    if (iZza8 == i15) {
                        return iZza8;
                    }
                    throw zzgf.zzfh();
                }
                if (i5 == 5) {
                    zzfz zzfzVar2 = (zzfz) zzgeVarZzah;
                    zzfzVar2.zzbg(zzeh.zza(bArr, iZza2));
                    while (true) {
                        int i16 = iZza2 + 4;
                        if (i16 >= i2) {
                            return i16;
                        }
                        iZza2 = zzeh.zza(bArr, i16, zzeiVar);
                        if (i3 != zzeiVar.zzro) {
                            return i16;
                        }
                        zzfzVar2.zzbg(zzeh.zza(bArr, iZza2));
                    }
                }
                break;
            case 25:
            case 42:
                if (i5 != 2) {
                    if (i5 == 0) {
                        zzem zzemVar = (zzem) zzgeVarZzah;
                        iZza2 = zzeh.zzb(bArr, iZza2, zzeiVar);
                        zzemVar.addBoolean(zzeiVar.zzrp != 0);
                        while (iZza2 < i2) {
                            int iZza9 = zzeh.zza(bArr, iZza2, zzeiVar);
                            if (i3 != zzeiVar.zzro) {
                                break;
                            } else {
                                iZza2 = zzeh.zzb(bArr, iZza9, zzeiVar);
                                zzemVar.addBoolean(zzeiVar.zzrp != 0);
                            }
                        }
                        break;
                    }
                } else {
                    zzem zzemVar2 = (zzem) zzgeVarZzah;
                    int iZza10 = zzeh.zza(bArr, iZza2, zzeiVar);
                    int i17 = zzeiVar.zzro + iZza10;
                    while (iZza10 < i17) {
                        iZza10 = zzeh.zzb(bArr, iZza10, zzeiVar);
                        zzemVar2.addBoolean(zzeiVar.zzrp != 0);
                    }
                    if (iZza10 == i17) {
                        return iZza10;
                    }
                    throw zzgf.zzfh();
                }
                break;
            case 26:
                if (i5 == 2) {
                    if ((j & 536870912) == 0) {
                        int iZza11 = zzeh.zza(bArr, iZza2, zzeiVar);
                        int i18 = zzeiVar.zzro;
                        if (i18 < 0) {
                            throw zzgf.zzfi();
                        }
                        if (i18 == 0) {
                            zzgeVarZzah.add("");
                        } else {
                            zzgeVarZzah.add(new String(bArr, iZza11, i18, zzga.UTF_8));
                            iZza11 += i18;
                        }
                        while (iZza11 < i2) {
                            int iZza12 = zzeh.zza(bArr, iZza11, zzeiVar);
                            if (i3 != zzeiVar.zzro) {
                                return iZza11;
                            }
                            iZza11 = zzeh.zza(bArr, iZza12, zzeiVar);
                            int i19 = zzeiVar.zzro;
                            if (i19 < 0) {
                                throw zzgf.zzfi();
                            }
                            if (i19 == 0) {
                                zzgeVarZzah.add("");
                            } else {
                                zzgeVarZzah.add(new String(bArr, iZza11, i19, zzga.UTF_8));
                                iZza11 += i19;
                            }
                        }
                        return iZza11;
                    }
                    int iZza13 = zzeh.zza(bArr, iZza2, zzeiVar);
                    int i20 = zzeiVar.zzro;
                    if (i20 < 0) {
                        throw zzgf.zzfi();
                    }
                    if (i20 == 0) {
                        zzgeVarZzah.add("");
                    } else {
                        int i21 = iZza13 + i20;
                        if (!zziw.zzg(bArr, iZza13, i21)) {
                            throw zzgf.zzfp();
                        }
                        zzgeVarZzah.add(new String(bArr, iZza13, i20, zzga.UTF_8));
                        iZza13 = i21;
                    }
                    while (iZza13 < i2) {
                        int iZza14 = zzeh.zza(bArr, iZza13, zzeiVar);
                        if (i3 != zzeiVar.zzro) {
                            return iZza13;
                        }
                        iZza13 = zzeh.zza(bArr, iZza14, zzeiVar);
                        int i22 = zzeiVar.zzro;
                        if (i22 < 0) {
                            throw zzgf.zzfi();
                        }
                        if (i22 == 0) {
                            zzgeVarZzah.add("");
                        } else {
                            int i23 = iZza13 + i22;
                            if (!zziw.zzg(bArr, iZza13, i23)) {
                                throw zzgf.zzfp();
                            }
                            zzgeVarZzah.add(new String(bArr, iZza13, i22, zzga.UTF_8));
                            iZza13 = i23;
                        }
                    }
                    return iZza13;
                }
                break;
            case 27:
                if (i5 == 2) {
                    return zza((zzhw<?>) zzbh(i6), i3, bArr, iZza2, i2, (zzge<?>) zzgeVarZzah, zzeiVar);
                }
                break;
            case 28:
                if (i5 == 2) {
                    int iZza15 = zzeh.zza(bArr, iZza2, zzeiVar);
                    int i24 = zzeiVar.zzro;
                    if (i24 < 0) {
                        throw zzgf.zzfi();
                    }
                    if (i24 > bArr.length - iZza15) {
                        throw zzgf.zzfh();
                    }
                    if (i24 == 0) {
                        zzgeVarZzah.add(zzeo.zzrx);
                    } else {
                        zzgeVarZzah.add(zzeo.zzb(bArr, iZza15, i24));
                        iZza15 += i24;
                    }
                    while (iZza15 < i2) {
                        int iZza16 = zzeh.zza(bArr, iZza15, zzeiVar);
                        if (i3 != zzeiVar.zzro) {
                            return iZza15;
                        }
                        iZza15 = zzeh.zza(bArr, iZza16, zzeiVar);
                        int i25 = zzeiVar.zzro;
                        if (i25 < 0) {
                            throw zzgf.zzfi();
                        }
                        if (i25 > bArr.length - iZza15) {
                            throw zzgf.zzfh();
                        }
                        if (i25 == 0) {
                            zzgeVarZzah.add(zzeo.zzrx);
                        } else {
                            zzgeVarZzah.add(zzeo.zzb(bArr, iZza15, i25));
                            iZza15 += i25;
                        }
                    }
                    return iZza15;
                }
                break;
            case 30:
            case 44:
                if (i5 == 2) {
                    iZza = zzeh.zza(bArr, iZza2, (zzge<?>) zzgeVarZzah, zzeiVar);
                } else if (i5 == 0) {
                    iZza = zzeh.zza(i3, bArr, iZza2, i2, (zzge<?>) zzgeVarZzah, zzeiVar);
                }
                zzfy zzfyVar = (zzfy) t;
                zzip zzipVar = zzfyVar.zzwj;
                if (zzipVar == zzip.zzhe()) {
                    zzipVar = null;
                }
                zzip zzipVar2 = (zzip) zzhy.zza(i4, (List<Integer>) zzgeVarZzah, zzbj(i6), zzipVar, (zzio<UT, zzip>) this.zzzr);
                if (zzipVar2 == null) {
                    return iZza;
                }
                zzfyVar.zzwj = zzipVar2;
                return iZza;
            case 33:
            case 47:
                if (i5 == 2) {
                    zzfz zzfzVar3 = (zzfz) zzgeVarZzah;
                    int iZza17 = zzeh.zza(bArr, iZza2, zzeiVar);
                    int i26 = zzeiVar.zzro + iZza17;
                    while (iZza17 < i26) {
                        iZza17 = zzeh.zza(bArr, iZza17, zzeiVar);
                        zzfzVar3.zzbg(zzez.zzaq(zzeiVar.zzro));
                    }
                    if (iZza17 == i26) {
                        return iZza17;
                    }
                    throw zzgf.zzfh();
                }
                if (i5 == 0) {
                    zzfz zzfzVar4 = (zzfz) zzgeVarZzah;
                    int iZza18 = zzeh.zza(bArr, iZza2, zzeiVar);
                    zzfzVar4.zzbg(zzez.zzaq(zzeiVar.zzro));
                    while (iZza18 < i2) {
                        int iZza19 = zzeh.zza(bArr, iZza18, zzeiVar);
                        if (i3 != zzeiVar.zzro) {
                            return iZza18;
                        }
                        iZza18 = zzeh.zza(bArr, iZza19, zzeiVar);
                        zzfzVar4.zzbg(zzez.zzaq(zzeiVar.zzro));
                    }
                    return iZza18;
                }
                break;
            case 34:
            case 48:
                if (i5 == 2) {
                    zzgt zzgtVar5 = (zzgt) zzgeVarZzah;
                    int iZza20 = zzeh.zza(bArr, iZza2, zzeiVar);
                    int i27 = zzeiVar.zzro + iZza20;
                    while (iZza20 < i27) {
                        iZza20 = zzeh.zzb(bArr, iZza20, zzeiVar);
                        zzgtVar5.zzp(zzez.zzd(zzeiVar.zzrp));
                    }
                    if (iZza20 == i27) {
                        return iZza20;
                    }
                    throw zzgf.zzfh();
                }
                if (i5 == 0) {
                    zzgt zzgtVar6 = (zzgt) zzgeVarZzah;
                    int iZzb2 = zzeh.zzb(bArr, iZza2, zzeiVar);
                    zzgtVar6.zzp(zzez.zzd(zzeiVar.zzrp));
                    while (iZzb2 < i2) {
                        int iZza21 = zzeh.zza(bArr, iZzb2, zzeiVar);
                        if (i3 != zzeiVar.zzro) {
                            return iZzb2;
                        }
                        iZzb2 = zzeh.zzb(bArr, iZza21, zzeiVar);
                        zzgtVar6.zzp(zzez.zzd(zzeiVar.zzrp));
                    }
                    return iZzb2;
                }
                break;
            case 49:
                if (i5 == 3) {
                    zzhw zzhwVarZzbh = zzbh(i6);
                    int i28 = (i3 & (-8)) | 4;
                    iZza2 = zza(zzhwVarZzbh, bArr, iZza2, i2, i28, zzeiVar);
                    zzgeVarZzah.add(zzeiVar.zzrq);
                    while (iZza2 < i2) {
                        int iZza22 = zzeh.zza(bArr, iZza2, zzeiVar);
                        if (i3 != zzeiVar.zzro) {
                            break;
                        } else {
                            iZza2 = zza(zzhwVarZzbh, bArr, iZza22, i2, i28, zzeiVar);
                            zzgeVarZzah.add(zzeiVar.zzrq);
                        }
                    }
                    break;
                }
                break;
        }
        return iZza2;
    }

    private final <K, V> int zza(T t, byte[] bArr, int i, int i2, int i3, long j, zzei zzeiVar) throws IOException {
        Unsafe unsafe = zzzc;
        Object objZzbi = zzbi(i3);
        Object object = unsafe.getObject(t, j);
        if (this.zzzt.zzl(object)) {
            Object objZzn = this.zzzt.zzn(objZzbi);
            this.zzzt.zzb(objZzn, object);
            unsafe.putObject(t, j, objZzn);
            object = objZzn;
        }
        zzgy<?, ?> zzgyVarZzo = this.zzzt.zzo(objZzbi);
        Map<?, ?> mapZzj = this.zzzt.zzj(object);
        int iZza = zzeh.zza(bArr, i, zzeiVar);
        int i4 = zzeiVar.zzro;
        if (i4 < 0 || i4 > i2 - iZza) {
            throw zzgf.zzfh();
        }
        int i5 = i4 + iZza;
        K k = zzgyVarZzo.zzyw;
        V v = zzgyVarZzo.zzgq;
        while (iZza < i5) {
            int iZza2 = iZza + 1;
            int i6 = bArr[iZza];
            if (i6 < 0) {
                iZza2 = zzeh.zza(i6, bArr, iZza2, zzeiVar);
                i6 = zzeiVar.zzro;
            }
            int i7 = i6 >>> 3;
            int i8 = i6 & 7;
            if (i7 != 1) {
                if (i7 == 2 && i8 == zzgyVarZzo.zzyx.zzhp()) {
                    iZza = zza(bArr, iZza2, i2, zzgyVarZzo.zzyx, zzgyVarZzo.zzgq.getClass(), zzeiVar);
                    v = zzeiVar.zzrq;
                } else {
                    iZza = zzeh.zza(i6, bArr, iZza2, i2, zzeiVar);
                }
            } else if (i8 == zzgyVarZzo.zzyv.zzhp()) {
                iZza = zza(bArr, iZza2, i2, zzgyVarZzo.zzyv, (Class<?>) null, zzeiVar);
                k = (K) zzeiVar.zzrq;
            } else {
                iZza = zzeh.zza(i6, bArr, iZza2, i2, zzeiVar);
            }
        }
        if (iZza != i5) {
            throw zzgf.zzfo();
        }
        mapZzj.put(k, v);
        return i5;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:27:0x00a9. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02f7 A[LOOP:1: B:129:0x02f3->B:131:0x02f7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0315  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final int zza(T r47, byte[] r48, int r49, int r50, int r51, com.google.android.gms.internal.vision.zzei r52) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 846
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.vision.zzhj.zza(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.vision.zzei):int");
    }

    private static int zza(byte[] bArr, int i, int i2, zzjd zzjdVar, Class<?> cls, zzei zzeiVar) throws IOException {
        switch (zzhk.zzrr[zzjdVar.ordinal()]) {
            case 1:
                int iZzb = zzeh.zzb(bArr, i, zzeiVar);
                zzeiVar.zzrq = Boolean.valueOf(zzeiVar.zzrp != 0);
                return iZzb;
            case 2:
                return zzeh.zze(bArr, i, zzeiVar);
            case 3:
                zzeiVar.zzrq = Double.valueOf(zzeh.zzc(bArr, i));
                return i + 8;
            case 4:
            case 5:
                zzeiVar.zzrq = Integer.valueOf(zzeh.zza(bArr, i));
                return i + 4;
            case 6:
            case 7:
                zzeiVar.zzrq = Long.valueOf(zzeh.zzb(bArr, i));
                return i + 8;
            case 8:
                zzeiVar.zzrq = Float.valueOf(zzeh.zzd(bArr, i));
                return i + 4;
            case 9:
            case 10:
            case 11:
                int iZza = zzeh.zza(bArr, i, zzeiVar);
                zzeiVar.zzrq = Integer.valueOf(zzeiVar.zzro);
                return iZza;
            case 12:
            case 13:
                int iZzb2 = zzeh.zzb(bArr, i, zzeiVar);
                zzeiVar.zzrq = Long.valueOf(zzeiVar.zzrp);
                return iZzb2;
            case 14:
                return zza((zzhw) zzhs.zzgl().zzf(cls), bArr, i, i2, zzeiVar);
            case 15:
                int iZza2 = zzeh.zza(bArr, i, zzeiVar);
                zzeiVar.zzrq = Integer.valueOf(zzez.zzaq(zzeiVar.zzro));
                return iZza2;
            case 16:
                int iZzb3 = zzeh.zzb(bArr, i, zzeiVar);
                zzeiVar.zzrq = Long.valueOf(zzez.zzd(zzeiVar.zzrp));
                return iZzb3;
            case 17:
                return zzeh.zzd(bArr, i, zzeiVar);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    static <T> zzhj<T> zza(Class<T> cls, zzhd zzhdVar, zzhn zzhnVar, zzgp zzgpVar, zzio<?, ?> zzioVar, zzfl<?> zzflVar, zzha zzhaVar) {
        int i;
        int iCharAt;
        int iCharAt2;
        int iCharAt3;
        int iCharAt4;
        int iCharAt5;
        int[] iArr;
        int i2;
        int i3;
        char cCharAt;
        int i4;
        char cCharAt2;
        int i5;
        char cCharAt3;
        int i6;
        char cCharAt4;
        int i7;
        char cCharAt5;
        int i8;
        char cCharAt6;
        int i9;
        char cCharAt7;
        int i10;
        char cCharAt8;
        int i11;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i12;
        Field fieldZza;
        int i13;
        char cCharAt9;
        int i14;
        Field fieldZza2;
        Field fieldZza3;
        int i15;
        char cCharAt10;
        int i16;
        char cCharAt11;
        int i17;
        char cCharAt12;
        int i18;
        char cCharAt13;
        char cCharAt14;
        if (!(zzhdVar instanceof zzhu)) {
            ((zzij) zzhdVar).zzge();
            throw new NoSuchMethodError();
        }
        zzhu zzhuVar = (zzhu) zzhdVar;
        int iCharAt6 = 0;
        boolean z = zzhuVar.zzge() == zzfy.zzg.zzxg;
        String strZzgn = zzhuVar.zzgn();
        int length = strZzgn.length();
        int iCharAt7 = strZzgn.charAt(0);
        if (iCharAt7 >= 55296) {
            int i19 = iCharAt7 & 8191;
            int i20 = 1;
            int i21 = 13;
            while (true) {
                i = i20 + 1;
                cCharAt14 = strZzgn.charAt(i20);
                if (cCharAt14 < 55296) {
                    break;
                }
                i19 |= (cCharAt14 & 8191) << i21;
                i21 += 13;
                i20 = i;
            }
            iCharAt7 = i19 | (cCharAt14 << i21);
        } else {
            i = 1;
        }
        int i22 = i + 1;
        int iCharAt8 = strZzgn.charAt(i);
        if (iCharAt8 >= 55296) {
            int i23 = iCharAt8 & 8191;
            int i24 = 13;
            while (true) {
                i18 = i22 + 1;
                cCharAt13 = strZzgn.charAt(i22);
                if (cCharAt13 < 55296) {
                    break;
                }
                i23 |= (cCharAt13 & 8191) << i24;
                i24 += 13;
                i22 = i18;
            }
            iCharAt8 = i23 | (cCharAt13 << i24);
            i22 = i18;
        }
        if (iCharAt8 == 0) {
            iArr = zzzb;
            iCharAt4 = 0;
            iCharAt = 0;
            i2 = 0;
            iCharAt3 = 0;
            iCharAt5 = 0;
            iCharAt2 = 0;
        } else {
            int i25 = i22 + 1;
            iCharAt6 = strZzgn.charAt(i22);
            if (iCharAt6 >= 55296) {
                int i26 = iCharAt6 & 8191;
                int i27 = 13;
                while (true) {
                    i10 = i25 + 1;
                    cCharAt8 = strZzgn.charAt(i25);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i26 |= (cCharAt8 & 8191) << i27;
                    i27 += 13;
                    i25 = i10;
                }
                iCharAt6 = i26 | (cCharAt8 << i27);
                i25 = i10;
            }
            int i28 = i25 + 1;
            int iCharAt9 = strZzgn.charAt(i25);
            if (iCharAt9 >= 55296) {
                int i29 = iCharAt9 & 8191;
                int i30 = 13;
                while (true) {
                    i9 = i28 + 1;
                    cCharAt7 = strZzgn.charAt(i28);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i29 |= (cCharAt7 & 8191) << i30;
                    i30 += 13;
                    i28 = i9;
                }
                iCharAt9 = i29 | (cCharAt7 << i30);
                i28 = i9;
            }
            int i31 = i28 + 1;
            iCharAt = strZzgn.charAt(i28);
            if (iCharAt >= 55296) {
                int i32 = iCharAt & 8191;
                int i33 = 13;
                while (true) {
                    i8 = i31 + 1;
                    cCharAt6 = strZzgn.charAt(i31);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i32 |= (cCharAt6 & 8191) << i33;
                    i33 += 13;
                    i31 = i8;
                }
                iCharAt = i32 | (cCharAt6 << i33);
                i31 = i8;
            }
            int i34 = i31 + 1;
            iCharAt2 = strZzgn.charAt(i31);
            if (iCharAt2 >= 55296) {
                int i35 = iCharAt2 & 8191;
                int i36 = 13;
                while (true) {
                    i7 = i34 + 1;
                    cCharAt5 = strZzgn.charAt(i34);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i35 |= (cCharAt5 & 8191) << i36;
                    i36 += 13;
                    i34 = i7;
                }
                iCharAt2 = i35 | (cCharAt5 << i36);
                i34 = i7;
            }
            int i37 = i34 + 1;
            iCharAt3 = strZzgn.charAt(i34);
            if (iCharAt3 >= 55296) {
                int i38 = iCharAt3 & 8191;
                int i39 = 13;
                while (true) {
                    i6 = i37 + 1;
                    cCharAt4 = strZzgn.charAt(i37);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i38 |= (cCharAt4 & 8191) << i39;
                    i39 += 13;
                    i37 = i6;
                }
                iCharAt3 = i38 | (cCharAt4 << i39);
                i37 = i6;
            }
            int i40 = i37 + 1;
            iCharAt4 = strZzgn.charAt(i37);
            if (iCharAt4 >= 55296) {
                int i41 = iCharAt4 & 8191;
                int i42 = 13;
                while (true) {
                    i5 = i40 + 1;
                    cCharAt3 = strZzgn.charAt(i40);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i41 |= (cCharAt3 & 8191) << i42;
                    i42 += 13;
                    i40 = i5;
                }
                iCharAt4 = i41 | (cCharAt3 << i42);
                i40 = i5;
            }
            int i43 = i40 + 1;
            int iCharAt10 = strZzgn.charAt(i40);
            if (iCharAt10 >= 55296) {
                int i44 = iCharAt10 & 8191;
                int i45 = 13;
                while (true) {
                    i4 = i43 + 1;
                    cCharAt2 = strZzgn.charAt(i43);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i44 |= (cCharAt2 & 8191) << i45;
                    i45 += 13;
                    i43 = i4;
                }
                iCharAt10 = i44 | (cCharAt2 << i45);
                i43 = i4;
            }
            i22 = i43 + 1;
            iCharAt5 = strZzgn.charAt(i43);
            if (iCharAt5 >= 55296) {
                int i46 = iCharAt5 & 8191;
                int i47 = 13;
                while (true) {
                    i3 = i22 + 1;
                    cCharAt = strZzgn.charAt(i22);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i46 |= (cCharAt & 8191) << i47;
                    i47 += 13;
                    i22 = i3;
                }
                iCharAt5 = i46 | (cCharAt << i47);
                i22 = i3;
            }
            iArr = new int[iCharAt5 + iCharAt4 + iCharAt10];
            i2 = (iCharAt6 << 1) + iCharAt9;
        }
        Unsafe unsafe = zzzc;
        Object[] objArrZzgo = zzhuVar.zzgo();
        Class<?> cls2 = zzhuVar.zzgg().getClass();
        int[] iArr2 = new int[iCharAt3 * 3];
        Object[] objArr = new Object[iCharAt3 << 1];
        int i48 = iCharAt5 + iCharAt4;
        int i49 = iCharAt5;
        int i50 = i48;
        int i51 = 0;
        int i52 = 0;
        while (i22 < length) {
            int i53 = i22 + 1;
            int iCharAt11 = strZzgn.charAt(i22);
            if (iCharAt11 >= 55296) {
                int i54 = iCharAt11 & 8191;
                int i55 = 13;
                while (true) {
                    i17 = i53 + 1;
                    cCharAt12 = strZzgn.charAt(i53);
                    if (cCharAt12 < 55296) {
                        break;
                    }
                    i54 |= (cCharAt12 & 8191) << i55;
                    i55 += 13;
                    i53 = i17;
                }
                iCharAt11 = i54 | (cCharAt12 << i55);
                i53 = i17;
            }
            i22 = i53 + 1;
            int iCharAt12 = strZzgn.charAt(i53);
            if (iCharAt12 >= 55296) {
                int i56 = iCharAt12 & 8191;
                int i57 = 13;
                while (true) {
                    i16 = i22 + 1;
                    cCharAt11 = strZzgn.charAt(i22);
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i56 |= (cCharAt11 & 8191) << i57;
                    i57 += 13;
                    i22 = i16;
                }
                iCharAt12 = i56 | (cCharAt11 << i57);
                i22 = i16;
            }
            int i58 = iCharAt12 & 255;
            if ((iCharAt12 & 1024) != 0) {
                iArr[i51] = i52;
                i51++;
            }
            if (i58 >= 51) {
                int i59 = i22 + 1;
                int iCharAt13 = strZzgn.charAt(i22);
                char c = 55296;
                if (iCharAt13 >= 55296) {
                    int i60 = iCharAt13 & 8191;
                    int i61 = 13;
                    while (true) {
                        i15 = i59 + 1;
                        cCharAt10 = strZzgn.charAt(i59);
                        if (cCharAt10 < c) {
                            break;
                        }
                        i60 |= (cCharAt10 & 8191) << i61;
                        i61 += 13;
                        i59 = i15;
                        c = 55296;
                    }
                    iCharAt13 = i60 | (cCharAt10 << i61);
                    i59 = i15;
                }
                int i62 = i58 - 51;
                if (i62 == 9 || i62 == 17) {
                    objArr[((i52 / 3) << 1) + 1] = objArrZzgo[i2];
                    i2++;
                } else if (i62 == 12 && (iCharAt7 & 1) == 1) {
                    objArr[((i52 / 3) << 1) + 1] = objArrZzgo[i2];
                    i2++;
                }
                int i63 = iCharAt13 << 1;
                Object obj = objArrZzgo[i63];
                if (obj instanceof Field) {
                    fieldZza2 = (Field) obj;
                } else {
                    fieldZza2 = zza(cls2, (String) obj);
                    objArrZzgo[i63] = fieldZza2;
                }
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZza2);
                int i64 = i63 + 1;
                Object obj2 = objArrZzgo[i64];
                if (obj2 instanceof Field) {
                    fieldZza3 = (Field) obj2;
                } else {
                    fieldZza3 = zza(cls2, (String) obj2);
                    objArrZzgo[i64] = fieldZza3;
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZza3);
                i11 = i2;
                i22 = i59;
                i12 = 0;
            } else {
                i11 = i2 + 1;
                Field fieldZza4 = zza(cls2, (String) objArrZzgo[i2]);
                if (i58 == 9 || i58 == 17) {
                    objArr[((i52 / 3) << 1) + 1] = fieldZza4.getType();
                } else {
                    if (i58 == 27 || i58 == 49) {
                        i14 = i2 + 2;
                        objArr[((i52 / 3) << 1) + 1] = objArrZzgo[i11];
                    } else if (i58 == 12 || i58 == 30 || i58 == 44) {
                        if ((iCharAt7 & 1) == 1) {
                            i14 = i2 + 2;
                            objArr[((i52 / 3) << 1) + 1] = objArrZzgo[i11];
                        }
                    } else if (i58 == 50) {
                        int i65 = i49 + 1;
                        iArr[i49] = i52;
                        int i66 = (i52 / 3) << 1;
                        int i67 = i2 + 2;
                        objArr[i66] = objArrZzgo[i11];
                        if ((iCharAt12 & 2048) != 0) {
                            i11 = i2 + 3;
                            objArr[i66 + 1] = objArrZzgo[i67];
                            i49 = i65;
                        } else {
                            i49 = i65;
                            i11 = i67;
                        }
                    }
                    i11 = i14;
                }
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZza4);
                if ((iCharAt7 & 1) != 1 || i58 > 17) {
                    iObjectFieldOffset2 = 0;
                    i12 = 0;
                    if (i58 >= 18 && i58 <= 49) {
                        iArr[i50] = iObjectFieldOffset;
                        i50++;
                    }
                } else {
                    int i68 = i22 + 1;
                    int iCharAt14 = strZzgn.charAt(i22);
                    if (iCharAt14 >= 55296) {
                        int i69 = iCharAt14 & 8191;
                        int i70 = 13;
                        while (true) {
                            i13 = i68 + 1;
                            cCharAt9 = strZzgn.charAt(i68);
                            if (cCharAt9 < 55296) {
                                break;
                            }
                            i69 |= (cCharAt9 & 8191) << i70;
                            i70 += 13;
                            i68 = i13;
                        }
                        iCharAt14 = i69 | (cCharAt9 << i70);
                        i68 = i13;
                    }
                    int i71 = (iCharAt6 << 1) + (iCharAt14 / 32);
                    Object obj3 = objArrZzgo[i71];
                    if (obj3 instanceof Field) {
                        fieldZza = (Field) obj3;
                    } else {
                        fieldZza = zza(cls2, (String) obj3);
                        objArrZzgo[i71] = fieldZza;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZza);
                    i12 = iCharAt14 % 32;
                    i22 = i68;
                    if (i58 >= 18) {
                        iArr[i50] = iObjectFieldOffset;
                        i50++;
                    }
                }
            }
            int i72 = i52 + 1;
            iArr2[i52] = iCharAt11;
            int i73 = i52 + 2;
            iArr2[i72] = iObjectFieldOffset | ((iCharAt12 & 256) != 0 ? SQLiteDatabase.CREATE_IF_NECESSARY : 0) | ((iCharAt12 & 512) != 0 ? 536870912 : 0) | (i58 << 20);
            i52 += 3;
            iArr2[i73] = (i12 << 20) | iObjectFieldOffset2;
            i2 = i11;
        }
        return new zzhj<>(iArr2, objArr, iCharAt, iCharAt2, zzhuVar.zzgg(), z, false, iArr, iCharAt5, i48, zzhnVar, zzgpVar, zzioVar, zzflVar, zzhaVar);
    }

    private final <K, V, UT, UB> UB zza(int i, int i2, Map<K, V> map, zzgd zzgdVar, UB ub, zzio<UT, UB> zzioVar) {
        zzgy<?, ?> zzgyVarZzo = this.zzzt.zzo(zzbi(i));
        Iterator<Map.Entry<K, V>> it2 = map.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry<K, V> next = it2.next();
            if (!zzgdVar.zzh(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = zzioVar.zzhd();
                }
                zzev zzevVarZzaj = zzeo.zzaj(zzgx.zza(zzgyVarZzo, next.getKey(), next.getValue()));
                try {
                    zzgx.zza(zzevVarZzaj.zzdp(), zzgyVarZzo, next.getKey(), next.getValue());
                    zzioVar.zza((zzio<UT, UB>) ub, i2, zzevVarZzaj.zzdo());
                    it2.remove();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return ub;
    }

    private final <UT, UB> UB zza(Object obj, int i, UB ub, zzio<UT, UB> zzioVar) {
        zzgd zzgdVarZzbj;
        int i2 = this.zzzd[i];
        Object objZzp = zziu.zzp(obj, zzbk(i) & 1048575);
        return (objZzp == null || (zzgdVarZzbj = zzbj(i)) == null) ? ub : (UB) zza(i, i2, this.zzzt.zzj(objZzp), zzgdVarZzbj, (zzgd) ub, (zzio<UT, zzgd>) zzioVar);
    }

    private static Field zza(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            throw new RuntimeException(new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(name).length() + String.valueOf(string).length()).append("Field ").append(str).append(" for ").append(name).append(" not found. Known fields are ").append(string).toString());
        }
    }

    private static void zza(int i, Object obj, zzjj zzjjVar) throws IOException {
        if (obj instanceof String) {
            zzjjVar.zza(i, (String) obj);
        } else {
            zzjjVar.zza(i, (zzeo) obj);
        }
    }

    private static <UT, UB> void zza(zzio<UT, UB> zzioVar, T t, zzjj zzjjVar) throws IOException {
        zzioVar.zza((zzio<UT, UB>) zzioVar.zzt(t), zzjjVar);
    }

    private final <K, V> void zza(zzjj zzjjVar, int i, Object obj, int i2) throws IOException {
        if (obj != null) {
            zzjjVar.zza(i, this.zzzt.zzo(zzbi(i2)), this.zzzt.zzk(obj));
        }
    }

    private final void zza(Object obj, int i, zzhv zzhvVar) throws IOException {
        if (zzbm(i)) {
            zziu.zza(obj, i & 1048575, zzhvVar.zzcv());
        } else if (this.zzzj) {
            zziu.zza(obj, i & 1048575, zzhvVar.readString());
        } else {
            zziu.zza(obj, i & 1048575, zzhvVar.zzcw());
        }
    }

    private final void zza(T t, T t2, int i) {
        long jZzbk = zzbk(i) & 1048575;
        if (zza((zzhj<T>) t2, i)) {
            Object objZzp = zziu.zzp(t, jZzbk);
            Object objZzp2 = zziu.zzp(t2, jZzbk);
            if (objZzp != null && objZzp2 != null) {
                zziu.zza(t, jZzbk, zzga.zza(objZzp, objZzp2));
                zzb((zzhj<T>) t, i);
            } else if (objZzp2 != null) {
                zziu.zza(t, jZzbk, objZzp2);
                zzb((zzhj<T>) t, i);
            }
        }
    }

    private final boolean zza(T t, int i) {
        if (!this.zzzk) {
            int iZzbl = zzbl(i);
            return (zziu.zzk(t, (long) (iZzbl & 1048575)) & (1 << (iZzbl >>> 20))) != 0;
        }
        int iZzbk = zzbk(i);
        long j = iZzbk & 1048575;
        switch ((iZzbk & 267386880) >>> 20) {
            case 0:
                return zziu.zzo(t, j) != 0.0d;
            case 1:
                return zziu.zzn(t, j) != 0.0f;
            case 2:
                return zziu.zzl(t, j) != 0;
            case 3:
                return zziu.zzl(t, j) != 0;
            case 4:
                return zziu.zzk(t, j) != 0;
            case 5:
                return zziu.zzl(t, j) != 0;
            case 6:
                return zziu.zzk(t, j) != 0;
            case 7:
                return zziu.zzm(t, j);
            case 8:
                Object objZzp = zziu.zzp(t, j);
                if (objZzp instanceof String) {
                    return !((String) objZzp).isEmpty();
                }
                if (objZzp instanceof zzeo) {
                    return !zzeo.zzrx.equals(objZzp);
                }
                throw new IllegalArgumentException();
            case 9:
                return zziu.zzp(t, j) != null;
            case 10:
                return !zzeo.zzrx.equals(zziu.zzp(t, j));
            case 11:
                return zziu.zzk(t, j) != 0;
            case 12:
                return zziu.zzk(t, j) != 0;
            case 13:
                return zziu.zzk(t, j) != 0;
            case 14:
                return zziu.zzl(t, j) != 0;
            case 15:
                return zziu.zzk(t, j) != 0;
            case 16:
                return zziu.zzl(t, j) != 0;
            case 17:
                return zziu.zzp(t, j) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zza(T t, int i, int i2) {
        return zziu.zzk(t, (long) (zzbl(i2) & 1048575)) == i;
    }

    private final boolean zza(T t, int i, int i2, int i3) {
        return this.zzzk ? zza((zzhj<T>) t, i) : (i2 & i3) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean zza(Object obj, int i, zzhw zzhwVar) {
        return zzhwVar.zzr(zziu.zzp(obj, i & 1048575));
    }

    private final void zzb(T t, int i) {
        if (this.zzzk) {
            return;
        }
        int iZzbl = zzbl(i);
        int i2 = 1 << (iZzbl >>> 20);
        long j = iZzbl & 1048575;
        zziu.zzb(t, j, zziu.zzk(t, j) | i2);
    }

    private final void zzb(T t, int i, int i2) {
        zziu.zzb(t, zzbl(i2) & 1048575, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:172:0x049c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void zzb(T r19, com.google.android.gms.internal.vision.zzjj r20) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1356
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.vision.zzhj.zzb(java.lang.Object, com.google.android.gms.internal.vision.zzjj):void");
    }

    private final void zzb(T t, T t2, int i) {
        int iZzbk = zzbk(i);
        int i2 = this.zzzd[i];
        long j = iZzbk & 1048575;
        if (zza((zzhj<T>) t2, i2, i)) {
            Object objZzp = zziu.zzp(t, j);
            Object objZzp2 = zziu.zzp(t2, j);
            if (objZzp != null && objZzp2 != null) {
                zziu.zza(t, j, zzga.zza(objZzp, objZzp2));
                zzb((zzhj<T>) t, i2, i);
            } else if (objZzp2 != null) {
                zziu.zza(t, j, objZzp2);
                zzb((zzhj<T>) t, i2, i);
            }
        }
    }

    private final zzhw zzbh(int i) {
        int i2 = (i / 3) << 1;
        zzhw zzhwVar = (zzhw) this.zzze[i2];
        if (zzhwVar != null) {
            return zzhwVar;
        }
        zzhw<T> zzhwVarZzf = zzhs.zzgl().zzf((Class) this.zzze[i2 + 1]);
        this.zzze[i2] = zzhwVarZzf;
        return zzhwVarZzf;
    }

    private final Object zzbi(int i) {
        return this.zzze[(i / 3) << 1];
    }

    private final zzgd zzbj(int i) {
        return (zzgd) this.zzze[((i / 3) << 1) + 1];
    }

    private final int zzbk(int i) {
        return this.zzzd[i + 1];
    }

    private final int zzbl(int i) {
        return this.zzzd[i + 2];
    }

    private static boolean zzbm(int i) {
        return (i & 536870912) != 0;
    }

    private final int zzbn(int i) {
        if (i < this.zzzf || i > this.zzzg) {
            return -1;
        }
        return zzs(i, 0);
    }

    private final boolean zzc(T t, T t2, int i) {
        return zza((zzhj<T>) t, i) == zza((zzhj<T>) t2, i);
    }

    private static <E> List<E> zze(Object obj, long j) {
        return (List) zziu.zzp(obj, j);
    }

    private static <T> double zzf(T t, long j) {
        return ((Double) zziu.zzp(t, j)).doubleValue();
    }

    private static <T> float zzg(T t, long j) {
        return ((Float) zziu.zzp(t, j)).floatValue();
    }

    private static <T> int zzh(T t, long j) {
        return ((Integer) zziu.zzp(t, j)).intValue();
    }

    private static <T> long zzi(T t, long j) {
        return ((Long) zziu.zzp(t, j)).longValue();
    }

    private static <T> boolean zzj(T t, long j) {
        return ((Boolean) zziu.zzp(t, j)).booleanValue();
    }

    private static zzip zzq(Object obj) {
        zzfy zzfyVar = (zzfy) obj;
        zzip zzipVar = zzfyVar.zzwj;
        if (zzipVar != zzip.zzhe()) {
            return zzipVar;
        }
        zzip zzipVarZzhf = zzip.zzhf();
        zzfyVar.zzwj = zzipVarZzhf;
        return zzipVarZzhf;
    }

    private final int zzr(int i, int i2) {
        if (i < this.zzzf || i > this.zzzg) {
            return -1;
        }
        return zzs(i, i2);
    }

    private final int zzs(int i, int i2) {
        int length = (this.zzzd.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = this.zzzd[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x01c6  */
    @Override // com.google.android.gms.internal.vision.zzhw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(T r10, T r11) {
        /*
            Method dump skipped, instructions count: 640
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.vision.zzhj.equals(java.lang.Object, java.lang.Object):boolean");
    }

    @Override // com.google.android.gms.internal.vision.zzhw
    public final int hashCode(T t) {
        int i;
        int iHashCode;
        int length = this.zzzd.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int iZzbk = zzbk(i3);
            int i4 = this.zzzd[i3];
            long j = 1048575 & iZzbk;
            int iHashCode2 = 37;
            switch ((iZzbk & 267386880) >>> 20) {
                case 0:
                    i = i2 * 53;
                    iHashCode = zzga.zzo(Double.doubleToLongBits(zziu.zzo(t, j)));
                    i2 = i + iHashCode;
                    break;
                case 1:
                    i = i2 * 53;
                    iHashCode = Float.floatToIntBits(zziu.zzn(t, j));
                    i2 = i + iHashCode;
                    break;
                case 2:
                    i = i2 * 53;
                    iHashCode = zzga.zzo(zziu.zzl(t, j));
                    i2 = i + iHashCode;
                    break;
                case 3:
                    i = i2 * 53;
                    iHashCode = zzga.zzo(zziu.zzl(t, j));
                    i2 = i + iHashCode;
                    break;
                case 4:
                    i = i2 * 53;
                    iHashCode = zziu.zzk(t, j);
                    i2 = i + iHashCode;
                    break;
                case 5:
                    i = i2 * 53;
                    iHashCode = zzga.zzo(zziu.zzl(t, j));
                    i2 = i + iHashCode;
                    break;
                case 6:
                    i = i2 * 53;
                    iHashCode = zziu.zzk(t, j);
                    i2 = i + iHashCode;
                    break;
                case 7:
                    i = i2 * 53;
                    iHashCode = zzga.zzj(zziu.zzm(t, j));
                    i2 = i + iHashCode;
                    break;
                case 8:
                    i = i2 * 53;
                    iHashCode = ((String) zziu.zzp(t, j)).hashCode();
                    i2 = i + iHashCode;
                    break;
                case 9:
                    Object objZzp = zziu.zzp(t, j);
                    if (objZzp != null) {
                        iHashCode2 = objZzp.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode2;
                    break;
                case 10:
                    i = i2 * 53;
                    iHashCode = zziu.zzp(t, j).hashCode();
                    i2 = i + iHashCode;
                    break;
                case 11:
                    i = i2 * 53;
                    iHashCode = zziu.zzk(t, j);
                    i2 = i + iHashCode;
                    break;
                case 12:
                    i = i2 * 53;
                    iHashCode = zziu.zzk(t, j);
                    i2 = i + iHashCode;
                    break;
                case 13:
                    i = i2 * 53;
                    iHashCode = zziu.zzk(t, j);
                    i2 = i + iHashCode;
                    break;
                case 14:
                    i = i2 * 53;
                    iHashCode = zzga.zzo(zziu.zzl(t, j));
                    i2 = i + iHashCode;
                    break;
                case 15:
                    i = i2 * 53;
                    iHashCode = zziu.zzk(t, j);
                    i2 = i + iHashCode;
                    break;
                case 16:
                    i = i2 * 53;
                    iHashCode = zzga.zzo(zziu.zzl(t, j));
                    i2 = i + iHashCode;
                    break;
                case 17:
                    Object objZzp2 = zziu.zzp(t, j);
                    if (objZzp2 != null) {
                        iHashCode2 = objZzp2.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode2;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i = i2 * 53;
                    iHashCode = zziu.zzp(t, j).hashCode();
                    i2 = i + iHashCode;
                    break;
                case 50:
                    i = i2 * 53;
                    iHashCode = zziu.zzp(t, j).hashCode();
                    i2 = i + iHashCode;
                    break;
                case 51:
                    if (zza((zzhj<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iHashCode = zzga.zzo(Double.doubleToLongBits(zzf(t, j)));
                        i2 = i + iHashCode;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zza((zzhj<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iHashCode = Float.floatToIntBits(zzg(t, j));
                        i2 = i + iHashCode;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zza((zzhj<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iHashCode = zzga.zzo(zzi(t, j));
                        i2 = i + iHashCode;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zza((zzhj<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iHashCode = zzga.zzo(zzi(t, j));
                        i2 = i + iHashCode;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zza((zzhj<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iHashCode = zzh(t, j);
                        i2 = i + iHashCode;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zza((zzhj<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iHashCode = zzga.zzo(zzi(t, j));
                        i2 = i + iHashCode;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zza((zzhj<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iHashCode = zzh(t, j);
                        i2 = i + iHashCode;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zza((zzhj<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iHashCode = zzga.zzj(zzj(t, j));
                        i2 = i + iHashCode;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (zza((zzhj<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iHashCode = ((String) zziu.zzp(t, j)).hashCode();
                        i2 = i + iHashCode;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (zza((zzhj<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iHashCode = zziu.zzp(t, j).hashCode();
                        i2 = i + iHashCode;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zza((zzhj<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iHashCode = zziu.zzp(t, j).hashCode();
                        i2 = i + iHashCode;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zza((zzhj<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iHashCode = zzh(t, j);
                        i2 = i + iHashCode;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zza((zzhj<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iHashCode = zzh(t, j);
                        i2 = i + iHashCode;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zza((zzhj<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iHashCode = zzh(t, j);
                        i2 = i + iHashCode;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zza((zzhj<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iHashCode = zzga.zzo(zzi(t, j));
                        i2 = i + iHashCode;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zza((zzhj<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iHashCode = zzh(t, j);
                        i2 = i + iHashCode;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zza((zzhj<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iHashCode = zzga.zzo(zzi(t, j));
                        i2 = i + iHashCode;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zza((zzhj<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iHashCode = zziu.zzp(t, j).hashCode();
                        i2 = i + iHashCode;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int iHashCode3 = (i2 * 53) + this.zzzr.zzt(t).hashCode();
        return this.zzzi ? (iHashCode3 * 53) + this.zzzs.zzc(t).hashCode() : iHashCode3;
    }

    @Override // com.google.android.gms.internal.vision.zzhw
    public final T newInstance() {
        return (T) this.zzzp.newInstance(this.zzzh);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:162:0x059b A[LOOP:5: B:160:0x0597->B:162:0x059b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x05a8  */
    @Override // com.google.android.gms.internal.vision.zzhw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zza(T r20, com.google.android.gms.internal.vision.zzhv r21, com.google.android.gms.internal.vision.zzfk r22) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1594
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.vision.zzhj.zza(java.lang.Object, com.google.android.gms.internal.vision.zzhv, com.google.android.gms.internal.vision.zzfk):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x050a  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0a1d  */
    @Override // com.google.android.gms.internal.vision.zzhw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zza(T r13, com.google.android.gms.internal.vision.zzjj r14) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 2910
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.vision.zzhj.zza(java.lang.Object, com.google.android.gms.internal.vision.zzjj):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x01bb, code lost:
    
        if (r12 == r0) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01bd, code lost:
    
        r10 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01db, code lost:
    
        if (r12 == r10) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01fc, code lost:
    
        if (r12 == r10) goto L81;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:20:0x0062. Please report as an issue. */
    @Override // com.google.android.gms.internal.vision.zzhw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zza(T r34, byte[] r35, int r36, int r37, com.google.android.gms.internal.vision.zzei r38) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 582
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.vision.zzhj.zza(java.lang.Object, byte[], int, int, com.google.android.gms.internal.vision.zzei):void");
    }

    @Override // com.google.android.gms.internal.vision.zzhw
    public final void zzc(T t, T t2) {
        t2.getClass();
        for (int i = 0; i < this.zzzd.length; i += 3) {
            int iZzbk = zzbk(i);
            long j = 1048575 & iZzbk;
            int i2 = this.zzzd[i];
            switch ((iZzbk & 267386880) >>> 20) {
                case 0:
                    if (zza((zzhj<T>) t2, i)) {
                        zziu.zza(t, j, zziu.zzo(t2, j));
                        zzb((zzhj<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zza((zzhj<T>) t2, i)) {
                        zziu.zza((Object) t, j, zziu.zzn(t2, j));
                        zzb((zzhj<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zza((zzhj<T>) t2, i)) {
                        zziu.zza((Object) t, j, zziu.zzl(t2, j));
                        zzb((zzhj<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zza((zzhj<T>) t2, i)) {
                        zziu.zza((Object) t, j, zziu.zzl(t2, j));
                        zzb((zzhj<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zza((zzhj<T>) t2, i)) {
                        zziu.zzb(t, j, zziu.zzk(t2, j));
                        zzb((zzhj<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zza((zzhj<T>) t2, i)) {
                        zziu.zza((Object) t, j, zziu.zzl(t2, j));
                        zzb((zzhj<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zza((zzhj<T>) t2, i)) {
                        zziu.zzb(t, j, zziu.zzk(t2, j));
                        zzb((zzhj<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zza((zzhj<T>) t2, i)) {
                        zziu.zza(t, j, zziu.zzm(t2, j));
                        zzb((zzhj<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (zza((zzhj<T>) t2, i)) {
                        zziu.zza(t, j, zziu.zzp(t2, j));
                        zzb((zzhj<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    zza(t, t2, i);
                    break;
                case 10:
                    if (zza((zzhj<T>) t2, i)) {
                        zziu.zza(t, j, zziu.zzp(t2, j));
                        zzb((zzhj<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (zza((zzhj<T>) t2, i)) {
                        zziu.zzb(t, j, zziu.zzk(t2, j));
                        zzb((zzhj<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (zza((zzhj<T>) t2, i)) {
                        zziu.zzb(t, j, zziu.zzk(t2, j));
                        zzb((zzhj<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zza((zzhj<T>) t2, i)) {
                        zziu.zzb(t, j, zziu.zzk(t2, j));
                        zzb((zzhj<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zza((zzhj<T>) t2, i)) {
                        zziu.zza((Object) t, j, zziu.zzl(t2, j));
                        zzb((zzhj<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zza((zzhj<T>) t2, i)) {
                        zziu.zzb(t, j, zziu.zzk(t2, j));
                        zzb((zzhj<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zza((zzhj<T>) t2, i)) {
                        zziu.zza((Object) t, j, zziu.zzl(t2, j));
                        zzb((zzhj<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 17:
                    zza(t, t2, i);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.zzzq.zza(t, t2, j);
                    break;
                case 50:
                    zzhy.zza(this.zzzt, t, t2, j);
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (zza((zzhj<T>) t2, i2, i)) {
                        zziu.zza(t, j, zziu.zzp(t2, j));
                        zzb((zzhj<T>) t, i2, i);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    zzb(t, t2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zza((zzhj<T>) t2, i2, i)) {
                        zziu.zza(t, j, zziu.zzp(t2, j));
                        zzb((zzhj<T>) t, i2, i);
                        break;
                    } else {
                        break;
                    }
                case 68:
                    zzb(t, t2, i);
                    break;
            }
        }
        if (this.zzzk) {
            return;
        }
        zzhy.zza(this.zzzr, t, t2);
        if (this.zzzi) {
            zzhy.zza(this.zzzs, t, t2);
        }
    }

    @Override // com.google.android.gms.internal.vision.zzhw
    public final void zze(T t) {
        int i;
        int i2 = this.zzzn;
        while (true) {
            i = this.zzzo;
            if (i2 >= i) {
                break;
            }
            long jZzbk = zzbk(this.zzzm[i2]) & 1048575;
            Object objZzp = zziu.zzp(t, jZzbk);
            if (objZzp != null) {
                zziu.zza(t, jZzbk, this.zzzt.zzm(objZzp));
            }
            i2++;
        }
        int length = this.zzzm.length;
        while (i < length) {
            this.zzzq.zzb(t, this.zzzm[i]);
            i++;
        }
        this.zzzr.zze(t);
        if (this.zzzi) {
            this.zzzs.zze(t);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0531 A[PHI: r16
  0x0531: PHI (r16v15 int) = 
  (r16v1 int)
  (r16v1 int)
  (r16v1 int)
  (r16v1 int)
  (r16v1 int)
  (r16v1 int)
  (r16v1 int)
  (r16v1 int)
  (r16v1 int)
  (r16v1 int)
  (r16v1 int)
  (r16v1 int)
  (r16v1 int)
  (r16v1 int)
  (r16v1 int)
  (r16v1 int)
  (r16v1 int)
  (r16v1 int)
  (r16v1 int)
  (r16v1 int)
  (r16v1 int)
  (r16v1 int)
  (r16v1 int)
  (r16v1 int)
  (r16v1 int)
  (r16v1 int)
  (r16v1 int)
  (r16v1 int)
  (r16v1 int)
  (r16v1 int)
  (r16v1 int)
  (r16v1 int)
  (r16v1 int)
  (r16v1 int)
  (r16v1 int)
  (r16v1 int)
  (r16v1 int)
  (r16v5 int)
  (r16v1 int)
  (r16v1 int)
  (r16v1 int)
  (r16v1 int)
  (r16v1 int)
  (r16v1 int)
  (r16v6 int)
  (r16v1 int)
  (r16v1 int)
 binds: [B:245:0x052e, B:470:0x09fd, B:467:0x09ee, B:464:0x09df, B:461:0x09d2, B:457:0x09c3, B:454:0x09b4, B:451:0x09a5, B:448:0x0994, B:445:0x0981, B:439:0x0963, B:436:0x0957, B:433:0x094b, B:430:0x093d, B:427:0x092d, B:424:0x091d, B:421:0x090d, B:418:0x0900, B:415:0x08f2, B:406:0x08b8, B:400:0x089b, B:394:0x087e, B:388:0x0861, B:382:0x0844, B:376:0x0826, B:370:0x0808, B:364:0x07ea, B:358:0x07cc, B:352:0x07ae, B:346:0x0790, B:340:0x0772, B:334:0x0754, B:328:0x0736, B:307:0x0640, B:304:0x0632, B:301:0x0624, B:298:0x0618, B:459:0x09ca, B:295:0x060d, B:292:0x05ff, B:289:0x05f1, B:286:0x05e1, B:283:0x05cf, B:277:0x05b3, B:472:0x0a0d, B:274:0x05a9, B:271:0x059d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.gms.internal.vision.zzhw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int zzp(T r18) {
        /*
            Method dump skipped, instructions count: 2918
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.vision.zzhj.zzp(java.lang.Object):int");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c0  */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [com.google.android.gms.internal.vision.zzhw] */
    /* JADX WARN: Type inference failed for: r5v3, types: [com.google.android.gms.internal.vision.zzhw] */
    @Override // com.google.android.gms.internal.vision.zzhw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean zzr(T r13) {
        /*
            Method dump skipped, instructions count: 269
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.vision.zzhj.zzr(java.lang.Object):boolean");
    }
}
