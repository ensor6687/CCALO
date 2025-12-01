package com.google.android.gms.internal.measurement;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;

/* compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzlm<T> implements zzlu<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzmv.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzlj zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int[] zzj;
    private final int zzk;
    private final int zzl;
    private final zzkx zzm;
    private final zzml zzn;
    private final zzjp zzo;
    private final zzlo zzp;
    private final zzle zzq;

    private zzlm(int[] iArr, Object[] objArr, int i, int i2, zzlj zzljVar, boolean z, boolean z2, int[] iArr2, int i3, int i4, zzlo zzloVar, zzkx zzkxVar, zzml zzmlVar, zzjp zzjpVar, zzle zzleVar, byte[] bArr) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i;
        this.zzf = i2;
        this.zzi = z;
        boolean z3 = false;
        if (zzjpVar != null && zzjpVar.zzc(zzljVar)) {
            z3 = true;
        }
        this.zzh = z3;
        this.zzj = iArr2;
        this.zzk = i3;
        this.zzl = i4;
        this.zzp = zzloVar;
        this.zzm = zzkxVar;
        this.zzn = zzmlVar;
        this.zzo = zzjpVar;
        this.zzg = zzljVar;
        this.zzq = zzleVar;
    }

    private static int zzA(int i) {
        return (i >>> 20) & 255;
    }

    private final int zzB(int i) {
        return this.zzc[i + 1];
    }

    private static long zzC(Object obj, long j) {
        return ((Long) zzmv.zzf(obj, j)).longValue();
    }

    private final zzkg zzD(int i) {
        int i2 = i / 3;
        return (zzkg) this.zzd[i2 + i2 + 1];
    }

    private final zzlu zzE(int i) {
        int i2 = i / 3;
        int i3 = i2 + i2;
        zzlu zzluVar = (zzlu) this.zzd[i3];
        if (zzluVar != null) {
            return zzluVar;
        }
        zzlu zzluVarZzb = zzlr.zza().zzb((Class) this.zzd[i3 + 1]);
        this.zzd[i3] = zzluVarZzb;
        return zzluVarZzb;
    }

    private final Object zzF(int i) {
        int i2 = i / 3;
        return this.zzd[i2 + i2];
    }

    private static Field zzG(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    private final void zzH(Object obj, Object obj2, int i) {
        long jZzB = zzB(i) & 1048575;
        if (zzO(obj2, i)) {
            Object objZzf = zzmv.zzf(obj, jZzB);
            Object objZzf2 = zzmv.zzf(obj2, jZzB);
            if (objZzf != null && objZzf2 != null) {
                zzmv.zzs(obj, jZzB, zzkk.zzg(objZzf, objZzf2));
                zzJ(obj, i);
            } else if (objZzf2 != null) {
                zzmv.zzs(obj, jZzB, objZzf2);
                zzJ(obj, i);
            }
        }
    }

    private final void zzI(Object obj, Object obj2, int i) {
        int iZzB = zzB(i);
        int i2 = this.zzc[i];
        long j = iZzB & 1048575;
        if (zzR(obj2, i2, i)) {
            Object objZzf = zzR(obj, i2, i) ? zzmv.zzf(obj, j) : null;
            Object objZzf2 = zzmv.zzf(obj2, j);
            if (objZzf != null && objZzf2 != null) {
                zzmv.zzs(obj, j, zzkk.zzg(objZzf, objZzf2));
                zzK(obj, i2, i);
            } else if (objZzf2 != null) {
                zzmv.zzs(obj, j, objZzf2);
                zzK(obj, i2, i);
            }
        }
    }

    private final void zzJ(Object obj, int i) {
        int iZzy = zzy(i);
        long j = 1048575 & iZzy;
        if (j == 1048575) {
            return;
        }
        zzmv.zzq(obj, j, (1 << (iZzy >>> 20)) | zzmv.zzc(obj, j));
    }

    private final void zzK(Object obj, int i, int i2) {
        zzmv.zzq(obj, zzy(i2) & 1048575, i);
    }

    private final void zzL(Object obj, zznd zzndVar) throws IOException {
        int i;
        if (this.zzh) {
            this.zzo.zza(obj);
            throw null;
        }
        int length = this.zzc.length;
        Unsafe unsafe = zzb;
        int i2 = 1048575;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (i4 < length) {
            int iZzB = zzB(i4);
            int[] iArr = this.zzc;
            int i6 = iArr[i4];
            int iZzA = zzA(iZzB);
            if (iZzA <= 17) {
                int i7 = iArr[i4 + 2];
                int i8 = i7 & i2;
                if (i8 != i3) {
                    i5 = unsafe.getInt(obj, i8);
                    i3 = i8;
                }
                i = 1 << (i7 >>> 20);
            } else {
                i = 0;
            }
            long j = iZzB & i2;
            switch (iZzA) {
                case 0:
                    if ((i5 & i) != 0) {
                        zzndVar.zzf(i6, zzmv.zza(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                case 1:
                    if ((i5 & i) != 0) {
                        zzndVar.zzo(i6, zzmv.zzb(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                case 2:
                    if ((i5 & i) != 0) {
                        zzndVar.zzt(i6, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                case 3:
                    if ((i5 & i) != 0) {
                        zzndVar.zzJ(i6, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                case 4:
                    if ((i5 & i) != 0) {
                        zzndVar.zzr(i6, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                case 5:
                    if ((i5 & i) != 0) {
                        zzndVar.zzm(i6, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                case 6:
                    if ((i5 & i) != 0) {
                        zzndVar.zzk(i6, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                case 7:
                    if ((i5 & i) != 0) {
                        zzndVar.zzb(i6, zzmv.zzw(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                case 8:
                    if ((i5 & i) != 0) {
                        zzT(i6, unsafe.getObject(obj, j), zzndVar);
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                case 9:
                    if ((i5 & i) != 0) {
                        zzndVar.zzv(i6, unsafe.getObject(obj, j), zzE(i4));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                case 10:
                    if ((i5 & i) != 0) {
                        zzndVar.zzd(i6, (zzjb) unsafe.getObject(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                case 11:
                    if ((i5 & i) != 0) {
                        zzndVar.zzH(i6, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                case 12:
                    if ((i5 & i) != 0) {
                        zzndVar.zzi(i6, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                case 13:
                    if ((i5 & i) != 0) {
                        zzndVar.zzw(i6, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                case 14:
                    if ((i5 & i) != 0) {
                        zzndVar.zzy(i6, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                case 15:
                    if ((i5 & i) != 0) {
                        zzndVar.zzA(i6, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                case 16:
                    if ((i5 & i) != 0) {
                        zzndVar.zzC(i6, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                case 17:
                    if ((i5 & i) != 0) {
                        zzndVar.zzq(i6, unsafe.getObject(obj, j), zzE(i4));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                case 18:
                    zzlw.zzJ(this.zzc[i4], (List) unsafe.getObject(obj, j), zzndVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                case 19:
                    zzlw.zzN(this.zzc[i4], (List) unsafe.getObject(obj, j), zzndVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                case 20:
                    zzlw.zzQ(this.zzc[i4], (List) unsafe.getObject(obj, j), zzndVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                case 21:
                    zzlw.zzY(this.zzc[i4], (List) unsafe.getObject(obj, j), zzndVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                case 22:
                    zzlw.zzP(this.zzc[i4], (List) unsafe.getObject(obj, j), zzndVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                case 23:
                    zzlw.zzM(this.zzc[i4], (List) unsafe.getObject(obj, j), zzndVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                case 24:
                    zzlw.zzL(this.zzc[i4], (List) unsafe.getObject(obj, j), zzndVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                case 25:
                    zzlw.zzH(this.zzc[i4], (List) unsafe.getObject(obj, j), zzndVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                case 26:
                    zzlw.zzW(this.zzc[i4], (List) unsafe.getObject(obj, j), zzndVar);
                    break;
                case 27:
                    zzlw.zzR(this.zzc[i4], (List) unsafe.getObject(obj, j), zzndVar, zzE(i4));
                    break;
                case 28:
                    zzlw.zzI(this.zzc[i4], (List) unsafe.getObject(obj, j), zzndVar);
                    break;
                case 29:
                    zzlw.zzX(this.zzc[i4], (List) unsafe.getObject(obj, j), zzndVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                case 30:
                    zzlw.zzK(this.zzc[i4], (List) unsafe.getObject(obj, j), zzndVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                    zzlw.zzS(this.zzc[i4], (List) unsafe.getObject(obj, j), zzndVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                case 32:
                    zzlw.zzT(this.zzc[i4], (List) unsafe.getObject(obj, j), zzndVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                case 33:
                    zzlw.zzU(this.zzc[i4], (List) unsafe.getObject(obj, j), zzndVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                case 34:
                    zzlw.zzV(this.zzc[i4], (List) unsafe.getObject(obj, j), zzndVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                case 35:
                    zzlw.zzJ(this.zzc[i4], (List) unsafe.getObject(obj, j), zzndVar, true);
                    break;
                case 36:
                    zzlw.zzN(this.zzc[i4], (List) unsafe.getObject(obj, j), zzndVar, true);
                    break;
                case 37:
                    zzlw.zzQ(this.zzc[i4], (List) unsafe.getObject(obj, j), zzndVar, true);
                    break;
                case 38:
                    zzlw.zzY(this.zzc[i4], (List) unsafe.getObject(obj, j), zzndVar, true);
                    break;
                case 39:
                    zzlw.zzP(this.zzc[i4], (List) unsafe.getObject(obj, j), zzndVar, true);
                    break;
                case 40:
                    zzlw.zzM(this.zzc[i4], (List) unsafe.getObject(obj, j), zzndVar, true);
                    break;
                case 41:
                    zzlw.zzL(this.zzc[i4], (List) unsafe.getObject(obj, j), zzndVar, true);
                    break;
                case 42:
                    zzlw.zzH(this.zzc[i4], (List) unsafe.getObject(obj, j), zzndVar, true);
                    break;
                case 43:
                    zzlw.zzX(this.zzc[i4], (List) unsafe.getObject(obj, j), zzndVar, true);
                    break;
                case 44:
                    zzlw.zzK(this.zzc[i4], (List) unsafe.getObject(obj, j), zzndVar, true);
                    break;
                case 45:
                    zzlw.zzS(this.zzc[i4], (List) unsafe.getObject(obj, j), zzndVar, true);
                    break;
                case 46:
                    zzlw.zzT(this.zzc[i4], (List) unsafe.getObject(obj, j), zzndVar, true);
                    break;
                case 47:
                    zzlw.zzU(this.zzc[i4], (List) unsafe.getObject(obj, j), zzndVar, true);
                    break;
                case 48:
                    zzlw.zzV(this.zzc[i4], (List) unsafe.getObject(obj, j), zzndVar, true);
                    break;
                case 49:
                    zzlw.zzO(this.zzc[i4], (List) unsafe.getObject(obj, j), zzndVar, zzE(i4));
                    break;
                case 50:
                    zzM(zzndVar, i6, unsafe.getObject(obj, j), i4);
                    break;
                case 51:
                    if (zzR(obj, i6, i4)) {
                        zzndVar.zzf(i6, zzn(obj, j));
                        break;
                    }
                    break;
                case 52:
                    if (zzR(obj, i6, i4)) {
                        zzndVar.zzo(i6, zzo(obj, j));
                        break;
                    }
                    break;
                case 53:
                    if (zzR(obj, i6, i4)) {
                        zzndVar.zzt(i6, zzC(obj, j));
                        break;
                    }
                    break;
                case 54:
                    if (zzR(obj, i6, i4)) {
                        zzndVar.zzJ(i6, zzC(obj, j));
                        break;
                    }
                    break;
                case 55:
                    if (zzR(obj, i6, i4)) {
                        zzndVar.zzr(i6, zzr(obj, j));
                        break;
                    }
                    break;
                case 56:
                    if (zzR(obj, i6, i4)) {
                        zzndVar.zzm(i6, zzC(obj, j));
                        break;
                    }
                    break;
                case 57:
                    if (zzR(obj, i6, i4)) {
                        zzndVar.zzk(i6, zzr(obj, j));
                        break;
                    }
                    break;
                case 58:
                    if (zzR(obj, i6, i4)) {
                        zzndVar.zzb(i6, zzS(obj, j));
                        break;
                    }
                    break;
                case 59:
                    if (zzR(obj, i6, i4)) {
                        zzT(i6, unsafe.getObject(obj, j), zzndVar);
                        break;
                    }
                    break;
                case 60:
                    if (zzR(obj, i6, i4)) {
                        zzndVar.zzv(i6, unsafe.getObject(obj, j), zzE(i4));
                        break;
                    }
                    break;
                case 61:
                    if (zzR(obj, i6, i4)) {
                        zzndVar.zzd(i6, (zzjb) unsafe.getObject(obj, j));
                        break;
                    }
                    break;
                case 62:
                    if (zzR(obj, i6, i4)) {
                        zzndVar.zzH(i6, zzr(obj, j));
                        break;
                    }
                    break;
                case 63:
                    if (zzR(obj, i6, i4)) {
                        zzndVar.zzi(i6, zzr(obj, j));
                        break;
                    }
                    break;
                case 64:
                    if (zzR(obj, i6, i4)) {
                        zzndVar.zzw(i6, zzr(obj, j));
                        break;
                    }
                    break;
                case 65:
                    if (zzR(obj, i6, i4)) {
                        zzndVar.zzy(i6, zzC(obj, j));
                        break;
                    }
                    break;
                case 66:
                    if (zzR(obj, i6, i4)) {
                        zzndVar.zzA(i6, zzr(obj, j));
                        break;
                    }
                    break;
                case 67:
                    if (zzR(obj, i6, i4)) {
                        zzndVar.zzC(i6, zzC(obj, j));
                        break;
                    }
                    break;
                case 68:
                    if (zzR(obj, i6, i4)) {
                        zzndVar.zzq(i6, unsafe.getObject(obj, j), zzE(i4));
                        break;
                    }
                    break;
            }
            i4 += 3;
            i2 = 1048575;
        }
        zzml zzmlVar = this.zzn;
        zzmlVar.zzi(zzmlVar.zzc(obj), zzndVar);
    }

    private final void zzM(zznd zzndVar, int i, Object obj, int i2) throws IOException {
        if (obj == null) {
            return;
        }
        throw null;
    }

    private final boolean zzN(Object obj, Object obj2, int i) {
        return zzO(obj, i) == zzO(obj2, i);
    }

    private final boolean zzO(Object obj, int i) {
        int iZzy = zzy(i);
        long j = iZzy & 1048575;
        if (j != 1048575) {
            return (zzmv.zzc(obj, j) & (1 << (iZzy >>> 20))) != 0;
        }
        int iZzB = zzB(i);
        long j2 = iZzB & 1048575;
        switch (zzA(iZzB)) {
            case 0:
                return Double.doubleToRawLongBits(zzmv.zza(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzmv.zzb(obj, j2)) != 0;
            case 2:
                return zzmv.zzd(obj, j2) != 0;
            case 3:
                return zzmv.zzd(obj, j2) != 0;
            case 4:
                return zzmv.zzc(obj, j2) != 0;
            case 5:
                return zzmv.zzd(obj, j2) != 0;
            case 6:
                return zzmv.zzc(obj, j2) != 0;
            case 7:
                return zzmv.zzw(obj, j2);
            case 8:
                Object objZzf = zzmv.zzf(obj, j2);
                if (objZzf instanceof String) {
                    return !((String) objZzf).isEmpty();
                }
                if (objZzf instanceof zzjb) {
                    return !zzjb.zzb.equals(objZzf);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzmv.zzf(obj, j2) != null;
            case 10:
                return !zzjb.zzb.equals(zzmv.zzf(obj, j2));
            case 11:
                return zzmv.zzc(obj, j2) != 0;
            case 12:
                return zzmv.zzc(obj, j2) != 0;
            case 13:
                return zzmv.zzc(obj, j2) != 0;
            case 14:
                return zzmv.zzd(obj, j2) != 0;
            case 15:
                return zzmv.zzc(obj, j2) != 0;
            case 16:
                return zzmv.zzd(obj, j2) != 0;
            case 17:
                return zzmv.zzf(obj, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zzP(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? zzO(obj, i) : (i3 & i4) != 0;
    }

    private static boolean zzQ(Object obj, int i, zzlu zzluVar) {
        return zzluVar.zzk(zzmv.zzf(obj, i & 1048575));
    }

    private final boolean zzR(Object obj, int i, int i2) {
        return zzmv.zzc(obj, (long) (zzy(i2) & 1048575)) == i;
    }

    private static boolean zzS(Object obj, long j) {
        return ((Boolean) zzmv.zzf(obj, j)).booleanValue();
    }

    private static final void zzT(int i, Object obj, zznd zzndVar) throws IOException {
        if (obj instanceof String) {
            zzndVar.zzF(i, (String) obj);
        } else {
            zzndVar.zzd(i, (zzjb) obj);
        }
    }

    static zzmm zzd(Object obj) {
        zzkc zzkcVar = (zzkc) obj;
        zzmm zzmmVar = zzkcVar.zzc;
        if (zzmmVar != zzmm.zzc()) {
            return zzmmVar;
        }
        zzmm zzmmVarZze = zzmm.zze();
        zzkcVar.zzc = zzmmVarZze;
        return zzmmVarZze;
    }

    static zzlm zzl(Class cls, zzlg zzlgVar, zzlo zzloVar, zzkx zzkxVar, zzml zzmlVar, zzjp zzjpVar, zzle zzleVar) {
        if (zzlgVar instanceof zzlt) {
            return zzm((zzlt) zzlgVar, zzloVar, zzkxVar, zzmlVar, zzjpVar, zzleVar);
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x024a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static com.google.android.gms.internal.measurement.zzlm zzm(com.google.android.gms.internal.measurement.zzlt r43, com.google.android.gms.internal.measurement.zzlo r44, com.google.android.gms.internal.measurement.zzkx r45, com.google.android.gms.internal.measurement.zzml r46, com.google.android.gms.internal.measurement.zzjp r47, com.google.android.gms.internal.measurement.zzle r48) {
        /*
            Method dump skipped, instructions count: 911
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzlm.zzm(com.google.android.gms.internal.measurement.zzlt, com.google.android.gms.internal.measurement.zzlo, com.google.android.gms.internal.measurement.zzkx, com.google.android.gms.internal.measurement.zzml, com.google.android.gms.internal.measurement.zzjp, com.google.android.gms.internal.measurement.zzle):com.google.android.gms.internal.measurement.zzlm");
    }

    private static double zzn(Object obj, long j) {
        return ((Double) zzmv.zzf(obj, j)).doubleValue();
    }

    private static float zzo(Object obj, long j) {
        return ((Float) zzmv.zzf(obj, j)).floatValue();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private final int zzp(Object obj) {
        int i;
        int iZzu;
        int iZzA;
        int iZzA2;
        int iZzA3;
        int iZzA4;
        int iZzA5;
        int iZzd;
        int iZzA6;
        int i2;
        int iZzA7;
        int iZzB;
        int iZzz;
        int iZzA8;
        int iZzs;
        int iZza;
        int iZzA9;
        int iZzA10;
        int iZzA11;
        int iZzA12;
        int iZzA13;
        int iZzd2;
        int iZzA14;
        int i3;
        int iZzA15;
        int iZzB2;
        Unsafe unsafe = zzb;
        int i4 = 1048575;
        int i5 = 1048575;
        int i6 = 0;
        int iZzA16 = 0;
        int i7 = 0;
        while (i6 < this.zzc.length) {
            int iZzB3 = zzB(i6);
            int[] iArr = this.zzc;
            int i8 = iArr[i6];
            int iZzA17 = zzA(iZzB3);
            if (iZzA17 <= 17) {
                int i9 = iArr[i6 + 2];
                int i10 = i9 & i4;
                i = 1 << (i9 >>> 20);
                if (i10 != i5) {
                    i7 = unsafe.getInt(obj, i10);
                    i5 = i10;
                }
            } else {
                i = 0;
            }
            long j = iZzB3 & i4;
            switch (iZzA17) {
                case 0:
                    if ((i7 & i) == 0) {
                        break;
                    } else {
                        iZzA11 = zzjj.zzA(i8 << 3);
                        iZza = iZzA11 + 8;
                        iZzA16 += iZza;
                        break;
                    }
                case 1:
                    if ((i7 & i) == 0) {
                        break;
                    } else {
                        iZzA12 = zzjj.zzA(i8 << 3);
                        iZza = iZzA12 + 4;
                        iZzA16 += iZza;
                        break;
                    }
                case 2:
                    if ((i7 & i) == 0) {
                        break;
                    } else {
                        long j2 = unsafe.getLong(obj, j);
                        iZzA15 = zzjj.zzA(i8 << 3);
                        iZzB2 = zzjj.zzB(j2);
                        iZzA16 += iZzA15 + iZzB2;
                        break;
                    }
                case 3:
                    if ((i7 & i) == 0) {
                        break;
                    } else {
                        long j3 = unsafe.getLong(obj, j);
                        iZzA15 = zzjj.zzA(i8 << 3);
                        iZzB2 = zzjj.zzB(j3);
                        iZzA16 += iZzA15 + iZzB2;
                        break;
                    }
                case 4:
                    if ((i7 & i) == 0) {
                        break;
                    } else {
                        int i11 = unsafe.getInt(obj, j);
                        iZzA9 = zzjj.zzA(i8 << 3);
                        iZzA10 = zzjj.zzv(i11);
                        i3 = iZzA9 + iZzA10;
                        iZzA16 += i3;
                        break;
                    }
                case 5:
                    if ((i7 & i) == 0) {
                        break;
                    } else {
                        iZzA11 = zzjj.zzA(i8 << 3);
                        iZza = iZzA11 + 8;
                        iZzA16 += iZza;
                        break;
                    }
                case 6:
                    if ((i7 & i) == 0) {
                        break;
                    } else {
                        iZzA12 = zzjj.zzA(i8 << 3);
                        iZza = iZzA12 + 4;
                        iZzA16 += iZza;
                        break;
                    }
                case 7:
                    if ((i7 & i) == 0) {
                        break;
                    } else {
                        iZza = zzjj.zzA(i8 << 3) + 1;
                        iZzA16 += iZza;
                        break;
                    }
                case 8:
                    if ((i7 & i) == 0) {
                        break;
                    } else {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof zzjb) {
                            iZzA13 = zzjj.zzA(i8 << 3);
                            iZzd2 = ((zzjb) object).zzd();
                            iZzA14 = zzjj.zzA(iZzd2);
                            i3 = iZzA13 + iZzA14 + iZzd2;
                            iZzA16 += i3;
                            break;
                        } else {
                            iZzA9 = zzjj.zzA(i8 << 3);
                            iZzA10 = zzjj.zzy((String) object);
                            i3 = iZzA9 + iZzA10;
                            iZzA16 += i3;
                        }
                    }
                case 9:
                    if ((i7 & i) == 0) {
                        break;
                    } else {
                        iZza = zzlw.zzo(i8, unsafe.getObject(obj, j), zzE(i6));
                        iZzA16 += iZza;
                        break;
                    }
                case 10:
                    if ((i7 & i) == 0) {
                        break;
                    } else {
                        zzjb zzjbVar = (zzjb) unsafe.getObject(obj, j);
                        iZzA13 = zzjj.zzA(i8 << 3);
                        iZzd2 = zzjbVar.zzd();
                        iZzA14 = zzjj.zzA(iZzd2);
                        i3 = iZzA13 + iZzA14 + iZzd2;
                        iZzA16 += i3;
                        break;
                    }
                case 11:
                    if ((i7 & i) == 0) {
                        break;
                    } else {
                        int i12 = unsafe.getInt(obj, j);
                        iZzA9 = zzjj.zzA(i8 << 3);
                        iZzA10 = zzjj.zzA(i12);
                        i3 = iZzA9 + iZzA10;
                        iZzA16 += i3;
                        break;
                    }
                case 12:
                    if ((i7 & i) == 0) {
                        break;
                    } else {
                        int i13 = unsafe.getInt(obj, j);
                        iZzA9 = zzjj.zzA(i8 << 3);
                        iZzA10 = zzjj.zzv(i13);
                        i3 = iZzA9 + iZzA10;
                        iZzA16 += i3;
                        break;
                    }
                case 13:
                    if ((i7 & i) == 0) {
                        break;
                    } else {
                        iZzA12 = zzjj.zzA(i8 << 3);
                        iZza = iZzA12 + 4;
                        iZzA16 += iZza;
                        break;
                    }
                case 14:
                    if ((i7 & i) == 0) {
                        break;
                    } else {
                        iZzA11 = zzjj.zzA(i8 << 3);
                        iZza = iZzA11 + 8;
                        iZzA16 += iZza;
                        break;
                    }
                case 15:
                    if ((i7 & i) == 0) {
                        break;
                    } else {
                        int i14 = unsafe.getInt(obj, j);
                        iZzA9 = zzjj.zzA(i8 << 3);
                        iZzA10 = zzjj.zzA((i14 >> 31) ^ (i14 + i14));
                        i3 = iZzA9 + iZzA10;
                        iZzA16 += i3;
                        break;
                    }
                case 16:
                    if ((i & i7) == 0) {
                        break;
                    } else {
                        long j4 = unsafe.getLong(obj, j);
                        iZzA16 += zzjj.zzA(i8 << 3) + zzjj.zzB((j4 >> 63) ^ (j4 + j4));
                        break;
                    }
                case 17:
                    if ((i7 & i) == 0) {
                        break;
                    } else {
                        iZza = zzjj.zzu(i8, (zzlj) unsafe.getObject(obj, j), zzE(i6));
                        iZzA16 += iZza;
                        break;
                    }
                case 18:
                    iZza = zzlw.zzh(i8, (List) unsafe.getObject(obj, j), false);
                    iZzA16 += iZza;
                    break;
                case 19:
                    iZza = zzlw.zzf(i8, (List) unsafe.getObject(obj, j), false);
                    iZzA16 += iZza;
                    break;
                case 20:
                    iZza = zzlw.zzm(i8, (List) unsafe.getObject(obj, j), false);
                    iZzA16 += iZza;
                    break;
                case 21:
                    iZza = zzlw.zzx(i8, (List) unsafe.getObject(obj, j), false);
                    iZzA16 += iZza;
                    break;
                case 22:
                    iZza = zzlw.zzk(i8, (List) unsafe.getObject(obj, j), false);
                    iZzA16 += iZza;
                    break;
                case 23:
                    iZza = zzlw.zzh(i8, (List) unsafe.getObject(obj, j), false);
                    iZzA16 += iZza;
                    break;
                case 24:
                    iZza = zzlw.zzf(i8, (List) unsafe.getObject(obj, j), false);
                    iZzA16 += iZza;
                    break;
                case 25:
                    iZza = zzlw.zza(i8, (List) unsafe.getObject(obj, j), false);
                    iZzA16 += iZza;
                    break;
                case 26:
                    iZzu = zzlw.zzu(i8, (List) unsafe.getObject(obj, j));
                    iZzA16 += iZzu;
                    break;
                case 27:
                    iZzu = zzlw.zzp(i8, (List) unsafe.getObject(obj, j), zzE(i6));
                    iZzA16 += iZzu;
                    break;
                case 28:
                    iZzu = zzlw.zzc(i8, (List) unsafe.getObject(obj, j));
                    iZzA16 += iZzu;
                    break;
                case 29:
                    iZzu = zzlw.zzv(i8, (List) unsafe.getObject(obj, j), false);
                    iZzA16 += iZzu;
                    break;
                case 30:
                    iZzs = zzlw.zzd(i8, (List) unsafe.getObject(obj, j), false);
                    iZzA16 += iZzs;
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                    iZzs = zzlw.zzf(i8, (List) unsafe.getObject(obj, j), false);
                    iZzA16 += iZzs;
                    break;
                case 32:
                    iZzs = zzlw.zzh(i8, (List) unsafe.getObject(obj, j), false);
                    iZzA16 += iZzs;
                    break;
                case 33:
                    iZzs = zzlw.zzq(i8, (List) unsafe.getObject(obj, j), false);
                    iZzA16 += iZzs;
                    break;
                case 34:
                    iZzs = zzlw.zzs(i8, (List) unsafe.getObject(obj, j), false);
                    iZzA16 += iZzs;
                    break;
                case 35:
                    iZzA2 = zzlw.zzi((List) unsafe.getObject(obj, j));
                    if (iZzA2 > 0) {
                        iZzz = zzjj.zzz(i8);
                        iZzA8 = zzjj.zzA(iZzA2);
                        iZzA = iZzz + iZzA8;
                        i2 = iZzA + iZzA2;
                        iZzA16 += i2;
                    }
                    break;
                case 36:
                    iZzA2 = zzlw.zzg((List) unsafe.getObject(obj, j));
                    if (iZzA2 > 0) {
                        iZzz = zzjj.zzz(i8);
                        iZzA8 = zzjj.zzA(iZzA2);
                        iZzA = iZzz + iZzA8;
                        i2 = iZzA + iZzA2;
                        iZzA16 += i2;
                    }
                    break;
                case 37:
                    iZzA2 = zzlw.zzn((List) unsafe.getObject(obj, j));
                    if (iZzA2 > 0) {
                        iZzz = zzjj.zzz(i8);
                        iZzA8 = zzjj.zzA(iZzA2);
                        iZzA = iZzz + iZzA8;
                        i2 = iZzA + iZzA2;
                        iZzA16 += i2;
                    }
                    break;
                case 38:
                    iZzA2 = zzlw.zzy((List) unsafe.getObject(obj, j));
                    if (iZzA2 > 0) {
                        iZzz = zzjj.zzz(i8);
                        iZzA8 = zzjj.zzA(iZzA2);
                        iZzA = iZzz + iZzA8;
                        i2 = iZzA + iZzA2;
                        iZzA16 += i2;
                    }
                    break;
                case 39:
                    iZzA2 = zzlw.zzl((List) unsafe.getObject(obj, j));
                    if (iZzA2 > 0) {
                        iZzz = zzjj.zzz(i8);
                        iZzA8 = zzjj.zzA(iZzA2);
                        iZzA = iZzz + iZzA8;
                        i2 = iZzA + iZzA2;
                        iZzA16 += i2;
                    }
                    break;
                case 40:
                    iZzA2 = zzlw.zzi((List) unsafe.getObject(obj, j));
                    if (iZzA2 > 0) {
                        iZzz = zzjj.zzz(i8);
                        iZzA8 = zzjj.zzA(iZzA2);
                        iZzA = iZzz + iZzA8;
                        i2 = iZzA + iZzA2;
                        iZzA16 += i2;
                    }
                    break;
                case 41:
                    iZzA2 = zzlw.zzg((List) unsafe.getObject(obj, j));
                    if (iZzA2 > 0) {
                        iZzz = zzjj.zzz(i8);
                        iZzA8 = zzjj.zzA(iZzA2);
                        iZzA = iZzz + iZzA8;
                        i2 = iZzA + iZzA2;
                        iZzA16 += i2;
                    }
                    break;
                case 42:
                    iZzA2 = zzlw.zzb((List) unsafe.getObject(obj, j));
                    if (iZzA2 > 0) {
                        iZzz = zzjj.zzz(i8);
                        iZzA8 = zzjj.zzA(iZzA2);
                        iZzA = iZzz + iZzA8;
                        i2 = iZzA + iZzA2;
                        iZzA16 += i2;
                    }
                    break;
                case 43:
                    iZzA2 = zzlw.zzw((List) unsafe.getObject(obj, j));
                    if (iZzA2 > 0) {
                        iZzz = zzjj.zzz(i8);
                        iZzA8 = zzjj.zzA(iZzA2);
                        iZzA = iZzz + iZzA8;
                        i2 = iZzA + iZzA2;
                        iZzA16 += i2;
                    }
                    break;
                case 44:
                    iZzA2 = zzlw.zze((List) unsafe.getObject(obj, j));
                    if (iZzA2 > 0) {
                        iZzz = zzjj.zzz(i8);
                        iZzA8 = zzjj.zzA(iZzA2);
                        iZzA = iZzz + iZzA8;
                        i2 = iZzA + iZzA2;
                        iZzA16 += i2;
                    }
                    break;
                case 45:
                    iZzA2 = zzlw.zzg((List) unsafe.getObject(obj, j));
                    if (iZzA2 > 0) {
                        iZzz = zzjj.zzz(i8);
                        iZzA8 = zzjj.zzA(iZzA2);
                        iZzA = iZzz + iZzA8;
                        i2 = iZzA + iZzA2;
                        iZzA16 += i2;
                    }
                    break;
                case 46:
                    iZzA2 = zzlw.zzi((List) unsafe.getObject(obj, j));
                    if (iZzA2 > 0) {
                        iZzz = zzjj.zzz(i8);
                        iZzA8 = zzjj.zzA(iZzA2);
                        iZzA = iZzz + iZzA8;
                        i2 = iZzA + iZzA2;
                        iZzA16 += i2;
                    }
                    break;
                case 47:
                    iZzA2 = zzlw.zzr((List) unsafe.getObject(obj, j));
                    if (iZzA2 > 0) {
                        iZzz = zzjj.zzz(i8);
                        iZzA8 = zzjj.zzA(iZzA2);
                        iZzA = iZzz + iZzA8;
                        i2 = iZzA + iZzA2;
                        iZzA16 += i2;
                    }
                    break;
                case 48:
                    iZzA2 = zzlw.zzt((List) unsafe.getObject(obj, j));
                    if (iZzA2 > 0) {
                        iZzz = zzjj.zzz(i8);
                        iZzA8 = zzjj.zzA(iZzA2);
                        iZzA = iZzz + iZzA8;
                        i2 = iZzA + iZzA2;
                        iZzA16 += i2;
                    }
                    break;
                case 49:
                    iZzu = zzlw.zzj(i8, (List) unsafe.getObject(obj, j), zzE(i6));
                    iZzA16 += iZzu;
                    break;
                case 50:
                    zzle.zza(i8, unsafe.getObject(obj, j), zzF(i6));
                    break;
                case 51:
                    if (zzR(obj, i8, i6)) {
                        iZzA3 = zzjj.zzA(i8 << 3);
                        iZzu = iZzA3 + 8;
                        iZzA16 += iZzu;
                    }
                    break;
                case 52:
                    if (zzR(obj, i8, i6)) {
                        iZzA4 = zzjj.zzA(i8 << 3);
                        iZzu = iZzA4 + 4;
                        iZzA16 += iZzu;
                    }
                    break;
                case 53:
                    if (zzR(obj, i8, i6)) {
                        long jZzC = zzC(obj, j);
                        iZzA7 = zzjj.zzA(i8 << 3);
                        iZzB = zzjj.zzB(jZzC);
                        iZzA16 += iZzA7 + iZzB;
                    }
                    break;
                case 54:
                    if (zzR(obj, i8, i6)) {
                        long jZzC2 = zzC(obj, j);
                        iZzA7 = zzjj.zzA(i8 << 3);
                        iZzB = zzjj.zzB(jZzC2);
                        iZzA16 += iZzA7 + iZzB;
                    }
                    break;
                case 55:
                    if (zzR(obj, i8, i6)) {
                        int iZzr = zzr(obj, j);
                        iZzA = zzjj.zzA(i8 << 3);
                        iZzA2 = zzjj.zzv(iZzr);
                        i2 = iZzA + iZzA2;
                        iZzA16 += i2;
                    }
                    break;
                case 56:
                    if (zzR(obj, i8, i6)) {
                        iZzA3 = zzjj.zzA(i8 << 3);
                        iZzu = iZzA3 + 8;
                        iZzA16 += iZzu;
                    }
                    break;
                case 57:
                    if (zzR(obj, i8, i6)) {
                        iZzA4 = zzjj.zzA(i8 << 3);
                        iZzu = iZzA4 + 4;
                        iZzA16 += iZzu;
                    }
                    break;
                case 58:
                    if (zzR(obj, i8, i6)) {
                        iZzu = zzjj.zzA(i8 << 3) + 1;
                        iZzA16 += iZzu;
                    }
                    break;
                case 59:
                    if (zzR(obj, i8, i6)) {
                        Object object2 = unsafe.getObject(obj, j);
                        if (object2 instanceof zzjb) {
                            iZzA5 = zzjj.zzA(i8 << 3);
                            iZzd = ((zzjb) object2).zzd();
                            iZzA6 = zzjj.zzA(iZzd);
                            i2 = iZzA5 + iZzA6 + iZzd;
                            iZzA16 += i2;
                        } else {
                            iZzA = zzjj.zzA(i8 << 3);
                            iZzA2 = zzjj.zzy((String) object2);
                            i2 = iZzA + iZzA2;
                            iZzA16 += i2;
                        }
                    }
                    break;
                case 60:
                    if (zzR(obj, i8, i6)) {
                        iZzu = zzlw.zzo(i8, unsafe.getObject(obj, j), zzE(i6));
                        iZzA16 += iZzu;
                    }
                    break;
                case 61:
                    if (zzR(obj, i8, i6)) {
                        zzjb zzjbVar2 = (zzjb) unsafe.getObject(obj, j);
                        iZzA5 = zzjj.zzA(i8 << 3);
                        iZzd = zzjbVar2.zzd();
                        iZzA6 = zzjj.zzA(iZzd);
                        i2 = iZzA5 + iZzA6 + iZzd;
                        iZzA16 += i2;
                    }
                    break;
                case 62:
                    if (zzR(obj, i8, i6)) {
                        int iZzr2 = zzr(obj, j);
                        iZzA = zzjj.zzA(i8 << 3);
                        iZzA2 = zzjj.zzA(iZzr2);
                        i2 = iZzA + iZzA2;
                        iZzA16 += i2;
                    }
                    break;
                case 63:
                    if (zzR(obj, i8, i6)) {
                        int iZzr3 = zzr(obj, j);
                        iZzA = zzjj.zzA(i8 << 3);
                        iZzA2 = zzjj.zzv(iZzr3);
                        i2 = iZzA + iZzA2;
                        iZzA16 += i2;
                    }
                    break;
                case 64:
                    if (zzR(obj, i8, i6)) {
                        iZzA4 = zzjj.zzA(i8 << 3);
                        iZzu = iZzA4 + 4;
                        iZzA16 += iZzu;
                    }
                    break;
                case 65:
                    if (zzR(obj, i8, i6)) {
                        iZzA3 = zzjj.zzA(i8 << 3);
                        iZzu = iZzA3 + 8;
                        iZzA16 += iZzu;
                    }
                    break;
                case 66:
                    if (zzR(obj, i8, i6)) {
                        int iZzr4 = zzr(obj, j);
                        iZzA = zzjj.zzA(i8 << 3);
                        iZzA2 = zzjj.zzA((iZzr4 >> 31) ^ (iZzr4 + iZzr4));
                        i2 = iZzA + iZzA2;
                        iZzA16 += i2;
                    }
                    break;
                case 67:
                    if (zzR(obj, i8, i6)) {
                        long jZzC3 = zzC(obj, j);
                        iZzA16 += zzjj.zzA(i8 << 3) + zzjj.zzB((jZzC3 >> 63) ^ (jZzC3 + jZzC3));
                    }
                    break;
                case 68:
                    if (zzR(obj, i8, i6)) {
                        iZzu = zzjj.zzu(i8, (zzlj) unsafe.getObject(obj, j), zzE(i6));
                        iZzA16 += iZzu;
                    }
                    break;
            }
            i6 += 3;
            i4 = 1048575;
        }
        zzml zzmlVar = this.zzn;
        int iZza2 = iZzA16 + zzmlVar.zza(zzmlVar.zzc(obj));
        if (!this.zzh) {
            return iZza2;
        }
        this.zzo.zza(obj);
        throw null;
    }

    private final int zzq(Object obj) {
        int iZzu;
        int iZzA;
        int iZzB;
        int iZzA2;
        int iZzA3;
        int iZzA4;
        int iZzd;
        int iZzA5;
        int iZzA6;
        int iZzA7;
        int iZzB2;
        int iZzz;
        int iZzA8;
        int i;
        Unsafe unsafe = zzb;
        int i2 = 0;
        for (int i3 = 0; i3 < this.zzc.length; i3 += 3) {
            int iZzB3 = zzB(i3);
            int iZzA9 = zzA(iZzB3);
            int i4 = this.zzc[i3];
            long j = iZzB3 & 1048575;
            if (iZzA9 >= zzju.DOUBLE_LIST_PACKED.zza() && iZzA9 <= zzju.SINT64_LIST_PACKED.zza()) {
                int i5 = this.zzc[i3 + 2];
            }
            switch (iZzA9) {
                case 0:
                    if (zzO(obj, i3)) {
                        iZzA2 = zzjj.zzA(i4 << 3);
                        iZzu = iZzA2 + 8;
                        i2 += iZzu;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzO(obj, i3)) {
                        iZzA3 = zzjj.zzA(i4 << 3);
                        iZzu = iZzA3 + 4;
                        i2 += iZzu;
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zzO(obj, i3)) {
                        long jZzd = zzmv.zzd(obj, j);
                        iZzA7 = zzjj.zzA(i4 << 3);
                        iZzB2 = zzjj.zzB(jZzd);
                        i2 += iZzA7 + iZzB2;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zzO(obj, i3)) {
                        long jZzd2 = zzmv.zzd(obj, j);
                        iZzA7 = zzjj.zzA(i4 << 3);
                        iZzB2 = zzjj.zzB(jZzd2);
                        i2 += iZzA7 + iZzB2;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zzO(obj, i3)) {
                        int iZzc = zzmv.zzc(obj, j);
                        iZzA = zzjj.zzA(i4 << 3);
                        iZzB = zzjj.zzv(iZzc);
                        i = iZzA + iZzB;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zzO(obj, i3)) {
                        iZzA2 = zzjj.zzA(i4 << 3);
                        iZzu = iZzA2 + 8;
                        i2 += iZzu;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zzO(obj, i3)) {
                        iZzA3 = zzjj.zzA(i4 << 3);
                        iZzu = iZzA3 + 4;
                        i2 += iZzu;
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zzO(obj, i3)) {
                        iZzA6 = zzjj.zzA(i4 << 3);
                        iZzu = iZzA6 + 1;
                        i2 += iZzu;
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (!zzO(obj, i3)) {
                        break;
                    } else {
                        Object objZzf = zzmv.zzf(obj, j);
                        if (objZzf instanceof zzjb) {
                            iZzA4 = zzjj.zzA(i4 << 3);
                            iZzd = ((zzjb) objZzf).zzd();
                            iZzA5 = zzjj.zzA(iZzd);
                            i = iZzA4 + iZzA5 + iZzd;
                            i2 += i;
                            break;
                        } else {
                            iZzA = zzjj.zzA(i4 << 3);
                            iZzB = zzjj.zzy((String) objZzf);
                            i = iZzA + iZzB;
                            i2 += i;
                        }
                    }
                case 9:
                    if (zzO(obj, i3)) {
                        iZzu = zzlw.zzo(i4, zzmv.zzf(obj, j), zzE(i3));
                        i2 += iZzu;
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (zzO(obj, i3)) {
                        zzjb zzjbVar = (zzjb) zzmv.zzf(obj, j);
                        iZzA4 = zzjj.zzA(i4 << 3);
                        iZzd = zzjbVar.zzd();
                        iZzA5 = zzjj.zzA(iZzd);
                        i = iZzA4 + iZzA5 + iZzd;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (zzO(obj, i3)) {
                        int iZzc2 = zzmv.zzc(obj, j);
                        iZzA = zzjj.zzA(i4 << 3);
                        iZzB = zzjj.zzA(iZzc2);
                        i = iZzA + iZzB;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (zzO(obj, i3)) {
                        int iZzc3 = zzmv.zzc(obj, j);
                        iZzA = zzjj.zzA(i4 << 3);
                        iZzB = zzjj.zzv(iZzc3);
                        i = iZzA + iZzB;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zzO(obj, i3)) {
                        iZzA3 = zzjj.zzA(i4 << 3);
                        iZzu = iZzA3 + 4;
                        i2 += iZzu;
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zzO(obj, i3)) {
                        iZzA2 = zzjj.zzA(i4 << 3);
                        iZzu = iZzA2 + 8;
                        i2 += iZzu;
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zzO(obj, i3)) {
                        int iZzc4 = zzmv.zzc(obj, j);
                        iZzA = zzjj.zzA(i4 << 3);
                        iZzB = zzjj.zzA((iZzc4 >> 31) ^ (iZzc4 + iZzc4));
                        i = iZzA + iZzB;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzO(obj, i3)) {
                        long jZzd3 = zzmv.zzd(obj, j);
                        iZzA = zzjj.zzA(i4 << 3);
                        iZzB = zzjj.zzB((jZzd3 >> 63) ^ (jZzd3 + jZzd3));
                        i = iZzA + iZzB;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (zzO(obj, i3)) {
                        iZzu = zzjj.zzu(i4, (zzlj) zzmv.zzf(obj, j), zzE(i3));
                        i2 += iZzu;
                        break;
                    } else {
                        break;
                    }
                case 18:
                    iZzu = zzlw.zzh(i4, (List) zzmv.zzf(obj, j), false);
                    i2 += iZzu;
                    break;
                case 19:
                    iZzu = zzlw.zzf(i4, (List) zzmv.zzf(obj, j), false);
                    i2 += iZzu;
                    break;
                case 20:
                    iZzu = zzlw.zzm(i4, (List) zzmv.zzf(obj, j), false);
                    i2 += iZzu;
                    break;
                case 21:
                    iZzu = zzlw.zzx(i4, (List) zzmv.zzf(obj, j), false);
                    i2 += iZzu;
                    break;
                case 22:
                    iZzu = zzlw.zzk(i4, (List) zzmv.zzf(obj, j), false);
                    i2 += iZzu;
                    break;
                case 23:
                    iZzu = zzlw.zzh(i4, (List) zzmv.zzf(obj, j), false);
                    i2 += iZzu;
                    break;
                case 24:
                    iZzu = zzlw.zzf(i4, (List) zzmv.zzf(obj, j), false);
                    i2 += iZzu;
                    break;
                case 25:
                    iZzu = zzlw.zza(i4, (List) zzmv.zzf(obj, j), false);
                    i2 += iZzu;
                    break;
                case 26:
                    iZzu = zzlw.zzu(i4, (List) zzmv.zzf(obj, j));
                    i2 += iZzu;
                    break;
                case 27:
                    iZzu = zzlw.zzp(i4, (List) zzmv.zzf(obj, j), zzE(i3));
                    i2 += iZzu;
                    break;
                case 28:
                    iZzu = zzlw.zzc(i4, (List) zzmv.zzf(obj, j));
                    i2 += iZzu;
                    break;
                case 29:
                    iZzu = zzlw.zzv(i4, (List) zzmv.zzf(obj, j), false);
                    i2 += iZzu;
                    break;
                case 30:
                    iZzu = zzlw.zzd(i4, (List) zzmv.zzf(obj, j), false);
                    i2 += iZzu;
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                    iZzu = zzlw.zzf(i4, (List) zzmv.zzf(obj, j), false);
                    i2 += iZzu;
                    break;
                case 32:
                    iZzu = zzlw.zzh(i4, (List) zzmv.zzf(obj, j), false);
                    i2 += iZzu;
                    break;
                case 33:
                    iZzu = zzlw.zzq(i4, (List) zzmv.zzf(obj, j), false);
                    i2 += iZzu;
                    break;
                case 34:
                    iZzu = zzlw.zzs(i4, (List) zzmv.zzf(obj, j), false);
                    i2 += iZzu;
                    break;
                case 35:
                    iZzB = zzlw.zzi((List) unsafe.getObject(obj, j));
                    if (iZzB > 0) {
                        iZzz = zzjj.zzz(i4);
                        iZzA8 = zzjj.zzA(iZzB);
                        iZzA = iZzz + iZzA8;
                        i = iZzA + iZzB;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 36:
                    iZzB = zzlw.zzg((List) unsafe.getObject(obj, j));
                    if (iZzB > 0) {
                        iZzz = zzjj.zzz(i4);
                        iZzA8 = zzjj.zzA(iZzB);
                        iZzA = iZzz + iZzA8;
                        i = iZzA + iZzB;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 37:
                    iZzB = zzlw.zzn((List) unsafe.getObject(obj, j));
                    if (iZzB > 0) {
                        iZzz = zzjj.zzz(i4);
                        iZzA8 = zzjj.zzA(iZzB);
                        iZzA = iZzz + iZzA8;
                        i = iZzA + iZzB;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 38:
                    iZzB = zzlw.zzy((List) unsafe.getObject(obj, j));
                    if (iZzB > 0) {
                        iZzz = zzjj.zzz(i4);
                        iZzA8 = zzjj.zzA(iZzB);
                        iZzA = iZzz + iZzA8;
                        i = iZzA + iZzB;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 39:
                    iZzB = zzlw.zzl((List) unsafe.getObject(obj, j));
                    if (iZzB > 0) {
                        iZzz = zzjj.zzz(i4);
                        iZzA8 = zzjj.zzA(iZzB);
                        iZzA = iZzz + iZzA8;
                        i = iZzA + iZzB;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 40:
                    iZzB = zzlw.zzi((List) unsafe.getObject(obj, j));
                    if (iZzB > 0) {
                        iZzz = zzjj.zzz(i4);
                        iZzA8 = zzjj.zzA(iZzB);
                        iZzA = iZzz + iZzA8;
                        i = iZzA + iZzB;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 41:
                    iZzB = zzlw.zzg((List) unsafe.getObject(obj, j));
                    if (iZzB > 0) {
                        iZzz = zzjj.zzz(i4);
                        iZzA8 = zzjj.zzA(iZzB);
                        iZzA = iZzz + iZzA8;
                        i = iZzA + iZzB;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 42:
                    iZzB = zzlw.zzb((List) unsafe.getObject(obj, j));
                    if (iZzB > 0) {
                        iZzz = zzjj.zzz(i4);
                        iZzA8 = zzjj.zzA(iZzB);
                        iZzA = iZzz + iZzA8;
                        i = iZzA + iZzB;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 43:
                    iZzB = zzlw.zzw((List) unsafe.getObject(obj, j));
                    if (iZzB > 0) {
                        iZzz = zzjj.zzz(i4);
                        iZzA8 = zzjj.zzA(iZzB);
                        iZzA = iZzz + iZzA8;
                        i = iZzA + iZzB;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 44:
                    iZzB = zzlw.zze((List) unsafe.getObject(obj, j));
                    if (iZzB > 0) {
                        iZzz = zzjj.zzz(i4);
                        iZzA8 = zzjj.zzA(iZzB);
                        iZzA = iZzz + iZzA8;
                        i = iZzA + iZzB;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 45:
                    iZzB = zzlw.zzg((List) unsafe.getObject(obj, j));
                    if (iZzB > 0) {
                        iZzz = zzjj.zzz(i4);
                        iZzA8 = zzjj.zzA(iZzB);
                        iZzA = iZzz + iZzA8;
                        i = iZzA + iZzB;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 46:
                    iZzB = zzlw.zzi((List) unsafe.getObject(obj, j));
                    if (iZzB > 0) {
                        iZzz = zzjj.zzz(i4);
                        iZzA8 = zzjj.zzA(iZzB);
                        iZzA = iZzz + iZzA8;
                        i = iZzA + iZzB;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 47:
                    iZzB = zzlw.zzr((List) unsafe.getObject(obj, j));
                    if (iZzB > 0) {
                        iZzz = zzjj.zzz(i4);
                        iZzA8 = zzjj.zzA(iZzB);
                        iZzA = iZzz + iZzA8;
                        i = iZzA + iZzB;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 48:
                    iZzB = zzlw.zzt((List) unsafe.getObject(obj, j));
                    if (iZzB > 0) {
                        iZzz = zzjj.zzz(i4);
                        iZzA8 = zzjj.zzA(iZzB);
                        iZzA = iZzz + iZzA8;
                        i = iZzA + iZzB;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 49:
                    iZzu = zzlw.zzj(i4, (List) zzmv.zzf(obj, j), zzE(i3));
                    i2 += iZzu;
                    break;
                case 50:
                    zzle.zza(i4, zzmv.zzf(obj, j), zzF(i3));
                    break;
                case 51:
                    if (zzR(obj, i4, i3)) {
                        iZzA2 = zzjj.zzA(i4 << 3);
                        iZzu = iZzA2 + 8;
                        i2 += iZzu;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzR(obj, i4, i3)) {
                        iZzA3 = zzjj.zzA(i4 << 3);
                        iZzu = iZzA3 + 4;
                        i2 += iZzu;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzR(obj, i4, i3)) {
                        long jZzC = zzC(obj, j);
                        iZzA7 = zzjj.zzA(i4 << 3);
                        iZzB2 = zzjj.zzB(jZzC);
                        i2 += iZzA7 + iZzB2;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzR(obj, i4, i3)) {
                        long jZzC2 = zzC(obj, j);
                        iZzA7 = zzjj.zzA(i4 << 3);
                        iZzB2 = zzjj.zzB(jZzC2);
                        i2 += iZzA7 + iZzB2;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzR(obj, i4, i3)) {
                        int iZzr = zzr(obj, j);
                        iZzA = zzjj.zzA(i4 << 3);
                        iZzB = zzjj.zzv(iZzr);
                        i = iZzA + iZzB;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzR(obj, i4, i3)) {
                        iZzA2 = zzjj.zzA(i4 << 3);
                        iZzu = iZzA2 + 8;
                        i2 += iZzu;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzR(obj, i4, i3)) {
                        iZzA3 = zzjj.zzA(i4 << 3);
                        iZzu = iZzA3 + 4;
                        i2 += iZzu;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzR(obj, i4, i3)) {
                        iZzA6 = zzjj.zzA(i4 << 3);
                        iZzu = iZzA6 + 1;
                        i2 += iZzu;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (!zzR(obj, i4, i3)) {
                        break;
                    } else {
                        Object objZzf2 = zzmv.zzf(obj, j);
                        if (objZzf2 instanceof zzjb) {
                            iZzA4 = zzjj.zzA(i4 << 3);
                            iZzd = ((zzjb) objZzf2).zzd();
                            iZzA5 = zzjj.zzA(iZzd);
                            i = iZzA4 + iZzA5 + iZzd;
                            i2 += i;
                            break;
                        } else {
                            iZzA = zzjj.zzA(i4 << 3);
                            iZzB = zzjj.zzy((String) objZzf2);
                            i = iZzA + iZzB;
                            i2 += i;
                        }
                    }
                case 60:
                    if (zzR(obj, i4, i3)) {
                        iZzu = zzlw.zzo(i4, zzmv.zzf(obj, j), zzE(i3));
                        i2 += iZzu;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzR(obj, i4, i3)) {
                        zzjb zzjbVar2 = (zzjb) zzmv.zzf(obj, j);
                        iZzA4 = zzjj.zzA(i4 << 3);
                        iZzd = zzjbVar2.zzd();
                        iZzA5 = zzjj.zzA(iZzd);
                        i = iZzA4 + iZzA5 + iZzd;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzR(obj, i4, i3)) {
                        int iZzr2 = zzr(obj, j);
                        iZzA = zzjj.zzA(i4 << 3);
                        iZzB = zzjj.zzA(iZzr2);
                        i = iZzA + iZzB;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzR(obj, i4, i3)) {
                        int iZzr3 = zzr(obj, j);
                        iZzA = zzjj.zzA(i4 << 3);
                        iZzB = zzjj.zzv(iZzr3);
                        i = iZzA + iZzB;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzR(obj, i4, i3)) {
                        iZzA3 = zzjj.zzA(i4 << 3);
                        iZzu = iZzA3 + 4;
                        i2 += iZzu;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzR(obj, i4, i3)) {
                        iZzA2 = zzjj.zzA(i4 << 3);
                        iZzu = iZzA2 + 8;
                        i2 += iZzu;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzR(obj, i4, i3)) {
                        int iZzr4 = zzr(obj, j);
                        iZzA = zzjj.zzA(i4 << 3);
                        iZzB = zzjj.zzA((iZzr4 >> 31) ^ (iZzr4 + iZzr4));
                        i = iZzA + iZzB;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzR(obj, i4, i3)) {
                        long jZzC3 = zzC(obj, j);
                        iZzA = zzjj.zzA(i4 << 3);
                        iZzB = zzjj.zzB((jZzC3 >> 63) ^ (jZzC3 + jZzC3));
                        i = iZzA + iZzB;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzR(obj, i4, i3)) {
                        iZzu = zzjj.zzu(i4, (zzlj) zzmv.zzf(obj, j), zzE(i3));
                        i2 += iZzu;
                        break;
                    } else {
                        break;
                    }
            }
        }
        zzml zzmlVar = this.zzn;
        return i2 + zzmlVar.zza(zzmlVar.zzc(obj));
    }

    private static int zzr(Object obj, long j) {
        return ((Integer) zzmv.zzf(obj, j)).intValue();
    }

    private final int zzs(Object obj, byte[] bArr, int i, int i2, int i3, long j, zzio zzioVar) throws IOException {
        Unsafe unsafe = zzb;
        Object objZzF = zzF(i3);
        Object object = unsafe.getObject(obj, j);
        if (!((zzld) object).zze()) {
            zzld zzldVarZzb = zzld.zza().zzb();
            zzle.zzb(zzldVarZzb, object);
            unsafe.putObject(obj, j, zzldVarZzb);
        }
        throw null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private final int zzt(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, zzio zzioVar) throws IOException {
        int iZzc = i;
        Unsafe unsafe = zzb;
        long j2 = this.zzc[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                if (i5 == 1) {
                    unsafe.putObject(obj, j, Double.valueOf(Double.longBitsToDouble(zzip.zzn(bArr, iZzc))));
                    unsafe.putInt(obj, j2, i4);
                    return iZzc + 8;
                }
                return iZzc;
            case 52:
                if (i5 == 5) {
                    unsafe.putObject(obj, j, Float.valueOf(Float.intBitsToFloat(zzip.zzb(bArr, iZzc))));
                    unsafe.putInt(obj, j2, i4);
                    return iZzc + 4;
                }
                return iZzc;
            case 53:
            case 54:
                if (i5 == 0) {
                    int iZzm = zzip.zzm(bArr, iZzc, zzioVar);
                    unsafe.putObject(obj, j, Long.valueOf(zzioVar.zzb));
                    unsafe.putInt(obj, j2, i4);
                    return iZzm;
                }
                return iZzc;
            case 55:
            case 62:
                if (i5 == 0) {
                    int iZzj = zzip.zzj(bArr, iZzc, zzioVar);
                    unsafe.putObject(obj, j, Integer.valueOf(zzioVar.zza));
                    unsafe.putInt(obj, j2, i4);
                    return iZzj;
                }
                return iZzc;
            case 56:
            case 65:
                if (i5 == 1) {
                    unsafe.putObject(obj, j, Long.valueOf(zzip.zzn(bArr, iZzc)));
                    unsafe.putInt(obj, j2, i4);
                    return iZzc + 8;
                }
                return iZzc;
            case 57:
            case 64:
                if (i5 == 5) {
                    unsafe.putObject(obj, j, Integer.valueOf(zzip.zzb(bArr, iZzc)));
                    unsafe.putInt(obj, j2, i4);
                    return iZzc + 4;
                }
                return iZzc;
            case 58:
                if (i5 == 0) {
                    int iZzm2 = zzip.zzm(bArr, iZzc, zzioVar);
                    unsafe.putObject(obj, j, Boolean.valueOf(zzioVar.zzb != 0));
                    unsafe.putInt(obj, j2, i4);
                    return iZzm2;
                }
                return iZzc;
            case 59:
                if (i5 == 2) {
                    iZzc = zzip.zzj(bArr, iZzc, zzioVar);
                    int i9 = zzioVar.zza;
                    if (i9 == 0) {
                        unsafe.putObject(obj, j, "");
                    } else {
                        if ((i6 & 536870912) != 0 && !zzna.zzf(bArr, iZzc, iZzc + i9)) {
                            throw zzkm.zzc();
                        }
                        unsafe.putObject(obj, j, new String(bArr, iZzc, i9, zzkk.zzb));
                        iZzc += i9;
                    }
                    unsafe.putInt(obj, j2, i4);
                }
                return iZzc;
            case 60:
                if (i5 == 2) {
                    iZzc = zzip.zzd(zzE(i8), bArr, iZzc, i2, zzioVar);
                    Object object = unsafe.getInt(obj, j2) == i4 ? unsafe.getObject(obj, j) : null;
                    if (object == null) {
                        unsafe.putObject(obj, j, zzioVar.zzc);
                    } else {
                        unsafe.putObject(obj, j, zzkk.zzg(object, zzioVar.zzc));
                    }
                    unsafe.putInt(obj, j2, i4);
                }
                return iZzc;
            case 61:
                if (i5 == 2) {
                    int iZza = zzip.zza(bArr, iZzc, zzioVar);
                    unsafe.putObject(obj, j, zzioVar.zzc);
                    unsafe.putInt(obj, j2, i4);
                    return iZza;
                }
                return iZzc;
            case 63:
                if (i5 == 0) {
                    iZzc = zzip.zzj(bArr, iZzc, zzioVar);
                    int i10 = zzioVar.zza;
                    zzkg zzkgVarZzD = zzD(i8);
                    if (zzkgVarZzD == null || zzkgVarZzD.zza(i10)) {
                        unsafe.putObject(obj, j, Integer.valueOf(i10));
                        unsafe.putInt(obj, j2, i4);
                    } else {
                        zzd(obj).zzh(i3, Long.valueOf(i10));
                    }
                }
                return iZzc;
            case 66:
                if (i5 == 0) {
                    int iZzj2 = zzip.zzj(bArr, iZzc, zzioVar);
                    unsafe.putObject(obj, j, Integer.valueOf(zzjf.zzb(zzioVar.zza)));
                    unsafe.putInt(obj, j2, i4);
                    return iZzj2;
                }
                return iZzc;
            case 67:
                if (i5 == 0) {
                    int iZzm3 = zzip.zzm(bArr, iZzc, zzioVar);
                    unsafe.putObject(obj, j, Long.valueOf(zzjf.zzc(zzioVar.zzb)));
                    unsafe.putInt(obj, j2, i4);
                    return iZzm3;
                }
                return iZzc;
            case 68:
                if (i5 == 3) {
                    iZzc = zzip.zzc(zzE(i8), bArr, iZzc, i2, (i3 & (-8)) | 4, zzioVar);
                    Object object2 = unsafe.getInt(obj, j2) == i4 ? unsafe.getObject(obj, j) : null;
                    if (object2 == null) {
                        unsafe.putObject(obj, j, zzioVar.zzc);
                    } else {
                        unsafe.putObject(obj, j, zzkk.zzg(object2, zzioVar.zzc));
                    }
                    unsafe.putInt(obj, j2, i4);
                }
                return iZzc;
            default:
                return iZzc;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:25:0x00a5. Please report as an issue. */
    private final int zzu(Object obj, byte[] bArr, int i, int i2, zzio zzioVar) throws IOException {
        int iZzi = i;
        zzlm<T> zzlmVar = this;
        Unsafe unsafe = zzb;
        int i3 = 1048575;
        int i4 = -1;
        int i5 = -1;
        int i6 = 1048575;
        int iZzx = 0;
        int i7 = 0;
        while (iZzi < i2) {
            int iZzk = iZzi + 1;
            int i8 = bArr[iZzi];
            if (i8 < 0) {
                iZzk = zzip.zzk(i8, bArr, iZzk, zzioVar);
                i8 = zzioVar.zza;
            }
            int i9 = i8 >>> 3;
            int i10 = i8 & 7;
            iZzx = i9 > i5 ? zzlmVar.zzx(i9, iZzx / 3) : zzlmVar.zzw(i9);
            if (iZzx == i4) {
                iZzx = 0;
            } else {
                int[] iArr = zzlmVar.zzc;
                int i11 = iArr[iZzx + 1];
                int iZzA = zzA(i11);
                long j = i11 & i3;
                if (iZzA <= 17) {
                    int i12 = iArr[iZzx + 2];
                    int i13 = 1 << (i12 >>> 20);
                    i3 = 1048575;
                    int i14 = i12 & 1048575;
                    if (i14 != i6) {
                        if (i6 != 1048575) {
                            unsafe.putInt(obj, i6, i7);
                        }
                        if (i14 != 1048575) {
                            i7 = unsafe.getInt(obj, i14);
                        }
                        i6 = i14;
                    }
                    switch (iZzA) {
                        case 0:
                            if (i10 != 1) {
                                i4 = -1;
                                break;
                            } else {
                                zzmv.zzo(obj, j, Double.longBitsToDouble(zzip.zzn(bArr, iZzk)));
                                iZzi = iZzk + 8;
                                i7 |= i13;
                                i5 = i9;
                                i4 = -1;
                                break;
                            }
                        case 1:
                            if (i10 != 5) {
                                i4 = -1;
                                break;
                            } else {
                                zzmv.zzp(obj, j, Float.intBitsToFloat(zzip.zzb(bArr, iZzk)));
                                iZzi = iZzk + 4;
                                i7 |= i13;
                                i5 = i9;
                                i4 = -1;
                                break;
                            }
                        case 2:
                        case 3:
                            if (i10 != 0) {
                                i4 = -1;
                                break;
                            } else {
                                iZzi = zzip.zzm(bArr, iZzk, zzioVar);
                                unsafe.putLong(obj, j, zzioVar.zzb);
                                i7 |= i13;
                                i5 = i9;
                                i4 = -1;
                                break;
                            }
                        case 4:
                        case 11:
                            if (i10 != 0) {
                                i4 = -1;
                                break;
                            } else {
                                iZzi = zzip.zzj(bArr, iZzk, zzioVar);
                                unsafe.putInt(obj, j, zzioVar.zza);
                                i7 |= i13;
                                i5 = i9;
                                i4 = -1;
                                break;
                            }
                        case 5:
                        case 14:
                            if (i10 != 1) {
                                i4 = -1;
                                break;
                            } else {
                                unsafe.putLong(obj, j, zzip.zzn(bArr, iZzk));
                                iZzi = iZzk + 8;
                                i7 |= i13;
                                i5 = i9;
                                i4 = -1;
                                break;
                            }
                        case 6:
                        case 13:
                            if (i10 != 5) {
                                i4 = -1;
                                break;
                            } else {
                                unsafe.putInt(obj, j, zzip.zzb(bArr, iZzk));
                                iZzi = iZzk + 4;
                                i7 |= i13;
                                i5 = i9;
                                i4 = -1;
                                break;
                            }
                        case 7:
                            if (i10 != 0) {
                                i4 = -1;
                                break;
                            } else {
                                iZzi = zzip.zzm(bArr, iZzk, zzioVar);
                                zzmv.zzm(obj, j, zzioVar.zzb != 0);
                                i7 |= i13;
                                i5 = i9;
                                i4 = -1;
                                break;
                            }
                        case 8:
                            if (i10 != 2) {
                                i4 = -1;
                                break;
                            } else {
                                iZzi = (536870912 & i11) == 0 ? zzip.zzg(bArr, iZzk, zzioVar) : zzip.zzh(bArr, iZzk, zzioVar);
                                unsafe.putObject(obj, j, zzioVar.zzc);
                                i7 |= i13;
                                i5 = i9;
                                i4 = -1;
                                break;
                            }
                        case 9:
                            if (i10 != 2) {
                                i4 = -1;
                                break;
                            } else {
                                iZzi = zzip.zzd(zzlmVar.zzE(iZzx), bArr, iZzk, i2, zzioVar);
                                Object object = unsafe.getObject(obj, j);
                                if (object == null) {
                                    unsafe.putObject(obj, j, zzioVar.zzc);
                                } else {
                                    unsafe.putObject(obj, j, zzkk.zzg(object, zzioVar.zzc));
                                }
                                i7 |= i13;
                                i5 = i9;
                                i4 = -1;
                                break;
                            }
                        case 10:
                            if (i10 != 2) {
                                i4 = -1;
                                break;
                            } else {
                                iZzi = zzip.zza(bArr, iZzk, zzioVar);
                                unsafe.putObject(obj, j, zzioVar.zzc);
                                i7 |= i13;
                                i5 = i9;
                                i4 = -1;
                                break;
                            }
                        case 12:
                            if (i10 != 0) {
                                i4 = -1;
                                break;
                            } else {
                                iZzi = zzip.zzj(bArr, iZzk, zzioVar);
                                unsafe.putInt(obj, j, zzioVar.zza);
                                i7 |= i13;
                                i5 = i9;
                                i4 = -1;
                                break;
                            }
                        case 15:
                            if (i10 != 0) {
                                i4 = -1;
                                break;
                            } else {
                                iZzi = zzip.zzj(bArr, iZzk, zzioVar);
                                unsafe.putInt(obj, j, zzjf.zzb(zzioVar.zza));
                                i7 |= i13;
                                i5 = i9;
                                i4 = -1;
                                break;
                            }
                        case 16:
                            if (i10 != 0) {
                                i4 = -1;
                                break;
                            } else {
                                iZzi = zzip.zzm(bArr, iZzk, zzioVar);
                                unsafe.putLong(obj, j, zzjf.zzc(zzioVar.zzb));
                                i7 |= i13;
                                i5 = i9;
                                i4 = -1;
                                break;
                            }
                        default:
                            i4 = -1;
                            break;
                    }
                } else {
                    i3 = 1048575;
                    if (iZzA == 27) {
                        if (i10 == 2) {
                            zzkj zzkjVarZzd = (zzkj) unsafe.getObject(obj, j);
                            if (!zzkjVarZzd.zzc()) {
                                int size = zzkjVarZzd.size();
                                zzkjVarZzd = zzkjVarZzd.zzd(size == 0 ? 10 : size + size);
                                unsafe.putObject(obj, j, zzkjVarZzd);
                            }
                            iZzi = zzip.zze(zzlmVar.zzE(iZzx), i8, bArr, iZzk, i2, zzkjVarZzd, zzioVar);
                            i5 = i9;
                            i4 = -1;
                        } else {
                            i4 = -1;
                        }
                    } else if (iZzA <= 49) {
                        i4 = -1;
                        iZzi = zzv(obj, bArr, iZzk, i2, i8, i9, i10, iZzx, i11, iZzA, j, zzioVar);
                        if (iZzi != iZzk) {
                            i5 = i9;
                            i3 = 1048575;
                            zzlmVar = this;
                        } else {
                            iZzk = iZzi;
                        }
                    } else {
                        i4 = -1;
                        if (iZzA != 50) {
                            iZzi = zzt(obj, bArr, iZzk, i2, i8, i9, i10, i11, iZzA, j, iZzx, zzioVar);
                            if (iZzi != iZzk) {
                                i5 = i9;
                                i3 = 1048575;
                                zzlmVar = this;
                            } else {
                                iZzk = iZzi;
                            }
                        } else if (i10 == 2) {
                            iZzi = zzs(obj, bArr, iZzk, i2, iZzx, j, zzioVar);
                            if (iZzi != iZzk) {
                                i5 = i9;
                                i3 = 1048575;
                                zzlmVar = this;
                            } else {
                                iZzk = iZzi;
                            }
                        }
                    }
                }
            }
            iZzi = zzip.zzi(i8, bArr, iZzk, i2, zzd(obj), zzioVar);
            zzlmVar = this;
            i5 = i9;
            i3 = 1048575;
        }
        if (i6 != i3) {
            unsafe.putInt(obj, i6, i7);
        }
        if (iZzi == i2) {
            return iZzi;
        }
        throw zzkm.zze();
    }

    private final int zzv(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, zzio zzioVar) throws IOException {
        int iZzl;
        int i8;
        int i9;
        int i10;
        int i11;
        int iZzj = i;
        Unsafe unsafe = zzb;
        zzkj zzkjVarZzd = (zzkj) unsafe.getObject(obj, j2);
        if (!zzkjVarZzd.zzc()) {
            int size = zzkjVarZzd.size();
            zzkjVarZzd = zzkjVarZzd.zzd(size == 0 ? 10 : size + size);
            unsafe.putObject(obj, j2, zzkjVarZzd);
        }
        switch (i7) {
            case 18:
            case 35:
                if (i5 == 2) {
                    zzjl zzjlVar = (zzjl) zzkjVarZzd;
                    int iZzj2 = zzip.zzj(bArr, iZzj, zzioVar);
                    int i12 = zzioVar.zza + iZzj2;
                    while (iZzj2 < i12) {
                        zzjlVar.zze(Double.longBitsToDouble(zzip.zzn(bArr, iZzj2)));
                        iZzj2 += 8;
                    }
                    if (iZzj2 == i12) {
                        return iZzj2;
                    }
                    throw zzkm.zzf();
                }
                if (i5 != 1) {
                    return iZzj;
                }
                zzjl zzjlVar2 = (zzjl) zzkjVarZzd;
                zzjlVar2.zze(Double.longBitsToDouble(zzip.zzn(bArr, iZzj)));
                while (true) {
                    i11 = iZzj + 8;
                    if (i11 < i2) {
                        iZzj = zzip.zzj(bArr, i11, zzioVar);
                        if (i3 == zzioVar.zza) {
                            zzjlVar2.zze(Double.longBitsToDouble(zzip.zzn(bArr, iZzj)));
                        }
                    }
                }
                return i11;
            case 19:
            case 36:
                if (i5 == 2) {
                    zzjv zzjvVar = (zzjv) zzkjVarZzd;
                    int iZzj3 = zzip.zzj(bArr, iZzj, zzioVar);
                    int i13 = zzioVar.zza + iZzj3;
                    while (iZzj3 < i13) {
                        zzjvVar.zze(Float.intBitsToFloat(zzip.zzb(bArr, iZzj3)));
                        iZzj3 += 4;
                    }
                    if (iZzj3 == i13) {
                        return iZzj3;
                    }
                    throw zzkm.zzf();
                }
                if (i5 != 5) {
                    return iZzj;
                }
                zzjv zzjvVar2 = (zzjv) zzkjVarZzd;
                zzjvVar2.zze(Float.intBitsToFloat(zzip.zzb(bArr, iZzj)));
                while (true) {
                    i10 = iZzj + 4;
                    if (i10 < i2) {
                        iZzj = zzip.zzj(bArr, i10, zzioVar);
                        if (i3 == zzioVar.zza) {
                            zzjvVar2.zze(Float.intBitsToFloat(zzip.zzb(bArr, iZzj)));
                        }
                    }
                }
                return i10;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i5 == 2) {
                    zzky zzkyVar = (zzky) zzkjVarZzd;
                    int iZzj4 = zzip.zzj(bArr, iZzj, zzioVar);
                    int i14 = zzioVar.zza + iZzj4;
                    while (iZzj4 < i14) {
                        iZzj4 = zzip.zzm(bArr, iZzj4, zzioVar);
                        zzkyVar.zzg(zzioVar.zzb);
                    }
                    if (iZzj4 == i14) {
                        return iZzj4;
                    }
                    throw zzkm.zzf();
                }
                if (i5 != 0) {
                    return iZzj;
                }
                zzky zzkyVar2 = (zzky) zzkjVarZzd;
                int iZzm = zzip.zzm(bArr, iZzj, zzioVar);
                zzkyVar2.zzg(zzioVar.zzb);
                while (iZzm < i2) {
                    int iZzj5 = zzip.zzj(bArr, iZzm, zzioVar);
                    if (i3 != zzioVar.zza) {
                        return iZzm;
                    }
                    iZzm = zzip.zzm(bArr, iZzj5, zzioVar);
                    zzkyVar2.zzg(zzioVar.zzb);
                }
                return iZzm;
            case 22:
            case 29:
            case 39:
            case 43:
                return i5 == 2 ? zzip.zzf(bArr, iZzj, zzkjVarZzd, zzioVar) : i5 != 0 ? iZzj : zzip.zzl(i3, bArr, iZzj, i2, zzkjVarZzd, zzioVar);
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 == 2) {
                    zzky zzkyVar3 = (zzky) zzkjVarZzd;
                    int iZzj6 = zzip.zzj(bArr, iZzj, zzioVar);
                    int i15 = zzioVar.zza + iZzj6;
                    while (iZzj6 < i15) {
                        zzkyVar3.zzg(zzip.zzn(bArr, iZzj6));
                        iZzj6 += 8;
                    }
                    if (iZzj6 == i15) {
                        return iZzj6;
                    }
                    throw zzkm.zzf();
                }
                if (i5 != 1) {
                    return iZzj;
                }
                zzky zzkyVar4 = (zzky) zzkjVarZzd;
                zzkyVar4.zzg(zzip.zzn(bArr, iZzj));
                while (true) {
                    i9 = iZzj + 8;
                    if (i9 < i2) {
                        iZzj = zzip.zzj(bArr, i9, zzioVar);
                        if (i3 == zzioVar.zza) {
                            zzkyVar4.zzg(zzip.zzn(bArr, iZzj));
                        }
                    }
                }
                return i9;
            case 24:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
            case 41:
            case 45:
                if (i5 == 2) {
                    zzkd zzkdVar = (zzkd) zzkjVarZzd;
                    int iZzj7 = zzip.zzj(bArr, iZzj, zzioVar);
                    int i16 = zzioVar.zza + iZzj7;
                    while (iZzj7 < i16) {
                        zzkdVar.zzh(zzip.zzb(bArr, iZzj7));
                        iZzj7 += 4;
                    }
                    if (iZzj7 == i16) {
                        return iZzj7;
                    }
                    throw zzkm.zzf();
                }
                if (i5 != 5) {
                    return iZzj;
                }
                zzkd zzkdVar2 = (zzkd) zzkjVarZzd;
                zzkdVar2.zzh(zzip.zzb(bArr, iZzj));
                while (true) {
                    i8 = iZzj + 4;
                    if (i8 < i2) {
                        iZzj = zzip.zzj(bArr, i8, zzioVar);
                        if (i3 == zzioVar.zza) {
                            zzkdVar2.zzh(zzip.zzb(bArr, iZzj));
                        }
                    }
                }
                return i8;
            case 25:
            case 42:
                if (i5 == 2) {
                    zziq zziqVar = (zziq) zzkjVarZzd;
                    int iZzj8 = zzip.zzj(bArr, iZzj, zzioVar);
                    int i17 = zzioVar.zza + iZzj8;
                    while (iZzj8 < i17) {
                        iZzj8 = zzip.zzm(bArr, iZzj8, zzioVar);
                        zziqVar.zze(zzioVar.zzb != 0);
                    }
                    if (iZzj8 == i17) {
                        return iZzj8;
                    }
                    throw zzkm.zzf();
                }
                if (i5 != 0) {
                    return iZzj;
                }
                zziq zziqVar2 = (zziq) zzkjVarZzd;
                int iZzm2 = zzip.zzm(bArr, iZzj, zzioVar);
                zziqVar2.zze(zzioVar.zzb != 0);
                while (iZzm2 < i2) {
                    int iZzj9 = zzip.zzj(bArr, iZzm2, zzioVar);
                    if (i3 != zzioVar.zza) {
                        return iZzm2;
                    }
                    iZzm2 = zzip.zzm(bArr, iZzj9, zzioVar);
                    zziqVar2.zze(zzioVar.zzb != 0);
                }
                return iZzm2;
            case 26:
                if (i5 != 2) {
                    return iZzj;
                }
                if ((j & 536870912) == 0) {
                    int iZzj10 = zzip.zzj(bArr, iZzj, zzioVar);
                    int i18 = zzioVar.zza;
                    if (i18 < 0) {
                        throw zzkm.zzd();
                    }
                    if (i18 == 0) {
                        zzkjVarZzd.add("");
                    } else {
                        zzkjVarZzd.add(new String(bArr, iZzj10, i18, zzkk.zzb));
                        iZzj10 += i18;
                    }
                    while (iZzj10 < i2) {
                        int iZzj11 = zzip.zzj(bArr, iZzj10, zzioVar);
                        if (i3 != zzioVar.zza) {
                            return iZzj10;
                        }
                        iZzj10 = zzip.zzj(bArr, iZzj11, zzioVar);
                        int i19 = zzioVar.zza;
                        if (i19 < 0) {
                            throw zzkm.zzd();
                        }
                        if (i19 == 0) {
                            zzkjVarZzd.add("");
                        } else {
                            zzkjVarZzd.add(new String(bArr, iZzj10, i19, zzkk.zzb));
                            iZzj10 += i19;
                        }
                    }
                    return iZzj10;
                }
                int iZzj12 = zzip.zzj(bArr, iZzj, zzioVar);
                int i20 = zzioVar.zza;
                if (i20 < 0) {
                    throw zzkm.zzd();
                }
                if (i20 == 0) {
                    zzkjVarZzd.add("");
                } else {
                    int i21 = iZzj12 + i20;
                    if (!zzna.zzf(bArr, iZzj12, i21)) {
                        throw zzkm.zzc();
                    }
                    zzkjVarZzd.add(new String(bArr, iZzj12, i20, zzkk.zzb));
                    iZzj12 = i21;
                }
                while (iZzj12 < i2) {
                    int iZzj13 = zzip.zzj(bArr, iZzj12, zzioVar);
                    if (i3 != zzioVar.zza) {
                        return iZzj12;
                    }
                    iZzj12 = zzip.zzj(bArr, iZzj13, zzioVar);
                    int i22 = zzioVar.zza;
                    if (i22 < 0) {
                        throw zzkm.zzd();
                    }
                    if (i22 == 0) {
                        zzkjVarZzd.add("");
                    } else {
                        int i23 = iZzj12 + i22;
                        if (!zzna.zzf(bArr, iZzj12, i23)) {
                            throw zzkm.zzc();
                        }
                        zzkjVarZzd.add(new String(bArr, iZzj12, i22, zzkk.zzb));
                        iZzj12 = i23;
                    }
                }
                return iZzj12;
            case 27:
                return i5 != 2 ? iZzj : zzip.zze(zzE(i6), i3, bArr, iZzj, i2, zzkjVarZzd, zzioVar);
            case 28:
                if (i5 != 2) {
                    return iZzj;
                }
                int iZzj14 = zzip.zzj(bArr, iZzj, zzioVar);
                int i24 = zzioVar.zza;
                if (i24 < 0) {
                    throw zzkm.zzd();
                }
                if (i24 > bArr.length - iZzj14) {
                    throw zzkm.zzf();
                }
                if (i24 == 0) {
                    zzkjVarZzd.add(zzjb.zzb);
                } else {
                    zzkjVarZzd.add(zzjb.zzl(bArr, iZzj14, i24));
                    iZzj14 += i24;
                }
                while (iZzj14 < i2) {
                    int iZzj15 = zzip.zzj(bArr, iZzj14, zzioVar);
                    if (i3 != zzioVar.zza) {
                        return iZzj14;
                    }
                    iZzj14 = zzip.zzj(bArr, iZzj15, zzioVar);
                    int i25 = zzioVar.zza;
                    if (i25 < 0) {
                        throw zzkm.zzd();
                    }
                    if (i25 > bArr.length - iZzj14) {
                        throw zzkm.zzf();
                    }
                    if (i25 == 0) {
                        zzkjVarZzd.add(zzjb.zzb);
                    } else {
                        zzkjVarZzd.add(zzjb.zzl(bArr, iZzj14, i25));
                        iZzj14 += i25;
                    }
                }
                return iZzj14;
            case 30:
            case 44:
                if (i5 == 2) {
                    iZzl = zzip.zzf(bArr, iZzj, zzkjVarZzd, zzioVar);
                } else {
                    if (i5 != 0) {
                        return iZzj;
                    }
                    iZzl = zzip.zzl(i3, bArr, iZzj, i2, zzkjVarZzd, zzioVar);
                }
                zzkc zzkcVar = (zzkc) obj;
                zzmm zzmmVar = zzkcVar.zzc;
                if (zzmmVar == zzmm.zzc()) {
                    zzmmVar = null;
                }
                Object objZzC = zzlw.zzC(i4, zzkjVarZzd, zzD(i6), zzmmVar, this.zzn);
                if (objZzC == null) {
                    return iZzl;
                }
                zzkcVar.zzc = (zzmm) objZzC;
                return iZzl;
            case 33:
            case 47:
                if (i5 == 2) {
                    zzkd zzkdVar3 = (zzkd) zzkjVarZzd;
                    int iZzj16 = zzip.zzj(bArr, iZzj, zzioVar);
                    int i26 = zzioVar.zza + iZzj16;
                    while (iZzj16 < i26) {
                        iZzj16 = zzip.zzj(bArr, iZzj16, zzioVar);
                        zzkdVar3.zzh(zzjf.zzb(zzioVar.zza));
                    }
                    if (iZzj16 == i26) {
                        return iZzj16;
                    }
                    throw zzkm.zzf();
                }
                if (i5 != 0) {
                    return iZzj;
                }
                zzkd zzkdVar4 = (zzkd) zzkjVarZzd;
                int iZzj17 = zzip.zzj(bArr, iZzj, zzioVar);
                zzkdVar4.zzh(zzjf.zzb(zzioVar.zza));
                while (iZzj17 < i2) {
                    int iZzj18 = zzip.zzj(bArr, iZzj17, zzioVar);
                    if (i3 != zzioVar.zza) {
                        return iZzj17;
                    }
                    iZzj17 = zzip.zzj(bArr, iZzj18, zzioVar);
                    zzkdVar4.zzh(zzjf.zzb(zzioVar.zza));
                }
                return iZzj17;
            case 34:
            case 48:
                if (i5 == 2) {
                    zzky zzkyVar5 = (zzky) zzkjVarZzd;
                    int iZzj19 = zzip.zzj(bArr, iZzj, zzioVar);
                    int i27 = zzioVar.zza + iZzj19;
                    while (iZzj19 < i27) {
                        iZzj19 = zzip.zzm(bArr, iZzj19, zzioVar);
                        zzkyVar5.zzg(zzjf.zzc(zzioVar.zzb));
                    }
                    if (iZzj19 == i27) {
                        return iZzj19;
                    }
                    throw zzkm.zzf();
                }
                if (i5 != 0) {
                    return iZzj;
                }
                zzky zzkyVar6 = (zzky) zzkjVarZzd;
                int iZzm3 = zzip.zzm(bArr, iZzj, zzioVar);
                zzkyVar6.zzg(zzjf.zzc(zzioVar.zzb));
                while (iZzm3 < i2) {
                    int iZzj20 = zzip.zzj(bArr, iZzm3, zzioVar);
                    if (i3 != zzioVar.zza) {
                        return iZzm3;
                    }
                    iZzm3 = zzip.zzm(bArr, iZzj20, zzioVar);
                    zzkyVar6.zzg(zzjf.zzc(zzioVar.zzb));
                }
                return iZzm3;
            default:
                if (i5 != 3) {
                    return iZzj;
                }
                zzlu zzluVarZzE = zzE(i6);
                int i28 = (i3 & (-8)) | 4;
                int iZzc = zzip.zzc(zzluVarZzE, bArr, iZzj, i2, i28, zzioVar);
                zzkjVarZzd.add(zzioVar.zzc);
                while (iZzc < i2) {
                    int iZzj21 = zzip.zzj(bArr, iZzc, zzioVar);
                    if (i3 != zzioVar.zza) {
                        return iZzc;
                    }
                    iZzc = zzip.zzc(zzluVarZzE, bArr, iZzj21, i2, i28, zzioVar);
                    zzkjVarZzd.add(zzioVar.zzc);
                }
                return iZzc;
        }
    }

    private final int zzw(int i) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zzz(i, 0);
    }

    private final int zzx(int i, int i2) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zzz(i, i2);
    }

    private final int zzy(int i) {
        return this.zzc[i + 2];
    }

    private final int zzz(int i, int i2) {
        int length = (this.zzc.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = this.zzc[i4];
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

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final int zza(Object obj) {
        return this.zzi ? zzq(obj) : zzp(obj);
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final int zzb(Object obj) {
        int i;
        int iHashCode;
        int length = this.zzc.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int iZzB = zzB(i3);
            int i4 = this.zzc[i3];
            long j = 1048575 & iZzB;
            int iZzA = zzA(iZzB);
            int iHashCode2 = 37;
            switch (iZzA) {
                case 0:
                    i = i2 * 53;
                    iHashCode = zzkk.zzc(Double.doubleToLongBits(zzmv.zza(obj, j)));
                    i2 = i + iHashCode;
                    break;
                case 1:
                    i = i2 * 53;
                    iHashCode = Float.floatToIntBits(zzmv.zzb(obj, j));
                    i2 = i + iHashCode;
                    break;
                case 2:
                    i = i2 * 53;
                    iHashCode = zzkk.zzc(zzmv.zzd(obj, j));
                    i2 = i + iHashCode;
                    break;
                case 3:
                    i = i2 * 53;
                    iHashCode = zzkk.zzc(zzmv.zzd(obj, j));
                    i2 = i + iHashCode;
                    break;
                case 4:
                    i = i2 * 53;
                    iHashCode = zzmv.zzc(obj, j);
                    i2 = i + iHashCode;
                    break;
                case 5:
                    i = i2 * 53;
                    iHashCode = zzkk.zzc(zzmv.zzd(obj, j));
                    i2 = i + iHashCode;
                    break;
                case 6:
                    i = i2 * 53;
                    iHashCode = zzmv.zzc(obj, j);
                    i2 = i + iHashCode;
                    break;
                case 7:
                    i = i2 * 53;
                    iHashCode = zzkk.zza(zzmv.zzw(obj, j));
                    i2 = i + iHashCode;
                    break;
                case 8:
                    i = i2 * 53;
                    iHashCode = ((String) zzmv.zzf(obj, j)).hashCode();
                    i2 = i + iHashCode;
                    break;
                case 9:
                    Object objZzf = zzmv.zzf(obj, j);
                    if (objZzf != null) {
                        iHashCode2 = objZzf.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode2;
                    break;
                case 10:
                    i = i2 * 53;
                    iHashCode = zzmv.zzf(obj, j).hashCode();
                    i2 = i + iHashCode;
                    break;
                case 11:
                    i = i2 * 53;
                    iHashCode = zzmv.zzc(obj, j);
                    i2 = i + iHashCode;
                    break;
                case 12:
                    i = i2 * 53;
                    iHashCode = zzmv.zzc(obj, j);
                    i2 = i + iHashCode;
                    break;
                case 13:
                    i = i2 * 53;
                    iHashCode = zzmv.zzc(obj, j);
                    i2 = i + iHashCode;
                    break;
                case 14:
                    i = i2 * 53;
                    iHashCode = zzkk.zzc(zzmv.zzd(obj, j));
                    i2 = i + iHashCode;
                    break;
                case 15:
                    i = i2 * 53;
                    iHashCode = zzmv.zzc(obj, j);
                    i2 = i + iHashCode;
                    break;
                case 16:
                    i = i2 * 53;
                    iHashCode = zzkk.zzc(zzmv.zzd(obj, j));
                    i2 = i + iHashCode;
                    break;
                case 17:
                    Object objZzf2 = zzmv.zzf(obj, j);
                    if (objZzf2 != null) {
                        iHashCode2 = objZzf2.hashCode();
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
                    iHashCode = zzmv.zzf(obj, j).hashCode();
                    i2 = i + iHashCode;
                    break;
                case 50:
                    i = i2 * 53;
                    iHashCode = zzmv.zzf(obj, j).hashCode();
                    i2 = i + iHashCode;
                    break;
                case 51:
                    if (zzR(obj, i4, i3)) {
                        i = i2 * 53;
                        iHashCode = zzkk.zzc(Double.doubleToLongBits(zzn(obj, j)));
                        i2 = i + iHashCode;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzR(obj, i4, i3)) {
                        i = i2 * 53;
                        iHashCode = Float.floatToIntBits(zzo(obj, j));
                        i2 = i + iHashCode;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzR(obj, i4, i3)) {
                        i = i2 * 53;
                        iHashCode = zzkk.zzc(zzC(obj, j));
                        i2 = i + iHashCode;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzR(obj, i4, i3)) {
                        i = i2 * 53;
                        iHashCode = zzkk.zzc(zzC(obj, j));
                        i2 = i + iHashCode;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzR(obj, i4, i3)) {
                        i = i2 * 53;
                        iHashCode = zzr(obj, j);
                        i2 = i + iHashCode;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzR(obj, i4, i3)) {
                        i = i2 * 53;
                        iHashCode = zzkk.zzc(zzC(obj, j));
                        i2 = i + iHashCode;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzR(obj, i4, i3)) {
                        i = i2 * 53;
                        iHashCode = zzr(obj, j);
                        i2 = i + iHashCode;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzR(obj, i4, i3)) {
                        i = i2 * 53;
                        iHashCode = zzkk.zza(zzS(obj, j));
                        i2 = i + iHashCode;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (zzR(obj, i4, i3)) {
                        i = i2 * 53;
                        iHashCode = ((String) zzmv.zzf(obj, j)).hashCode();
                        i2 = i + iHashCode;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (zzR(obj, i4, i3)) {
                        i = i2 * 53;
                        iHashCode = zzmv.zzf(obj, j).hashCode();
                        i2 = i + iHashCode;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzR(obj, i4, i3)) {
                        i = i2 * 53;
                        iHashCode = zzmv.zzf(obj, j).hashCode();
                        i2 = i + iHashCode;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzR(obj, i4, i3)) {
                        i = i2 * 53;
                        iHashCode = zzr(obj, j);
                        i2 = i + iHashCode;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzR(obj, i4, i3)) {
                        i = i2 * 53;
                        iHashCode = zzr(obj, j);
                        i2 = i + iHashCode;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzR(obj, i4, i3)) {
                        i = i2 * 53;
                        iHashCode = zzr(obj, j);
                        i2 = i + iHashCode;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzR(obj, i4, i3)) {
                        i = i2 * 53;
                        iHashCode = zzkk.zzc(zzC(obj, j));
                        i2 = i + iHashCode;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzR(obj, i4, i3)) {
                        i = i2 * 53;
                        iHashCode = zzr(obj, j);
                        i2 = i + iHashCode;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzR(obj, i4, i3)) {
                        i = i2 * 53;
                        iHashCode = zzkk.zzc(zzC(obj, j));
                        i2 = i + iHashCode;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzR(obj, i4, i3)) {
                        i = i2 * 53;
                        iHashCode = zzmv.zzf(obj, j).hashCode();
                        i2 = i + iHashCode;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int iHashCode3 = (i2 * 53) + this.zzn.zzc(obj).hashCode();
        if (!this.zzh) {
            return iHashCode3;
        }
        this.zzo.zza(obj);
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:155:0x0382, code lost:
    
        r1 = (com.google.android.gms.internal.measurement.zzld) r1;
        r0 = (com.google.android.gms.internal.measurement.zzlc) r4.zzF(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x038a, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x038b, code lost:
    
        if (r12 != 0) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x038f, code lost:
    
        if (r3 != r43) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0391, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x0394, code lost:
    
        if (r3 > r43) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0396, code lost:
    
        if (r14 != r12) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x039d, code lost:
    
        throw com.google.android.gms.internal.measurement.zzkm.zze();
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x03a2, code lost:
    
        throw com.google.android.gms.internal.measurement.zzkm.zze();
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004d, code lost:
    
        if (r2 == 1048575) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004f, code lost:
    
        r9.putInt(r7, r2, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        r6 = r4.zzk;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0057, code lost:
    
        if (r6 >= r4.zzl) goto L235;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0059, code lost:
    
        r2 = r4.zzj[r6];
        r0 = r4.zzc[r2];
        r1 = com.google.android.gms.internal.measurement.zzmv.zzf(r7, r4.zzB(r2) & 1048575);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006b, code lost:
    
        if (r1 != null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006d, code lost:
    
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0074, code lost:
    
        if (r4.zzD(r2) != null) goto L236;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final int zzc(java.lang.Object r40, byte[] r41, int r42, int r43, int r44, com.google.android.gms.internal.measurement.zzio r45) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 972
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzlm.zzc(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.measurement.zzio):int");
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final Object zze() {
        return ((zzkc) this.zzg).zzl(4, null, null);
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final void zzf(Object obj) {
        int i;
        int i2 = this.zzk;
        while (true) {
            i = this.zzl;
            if (i2 >= i) {
                break;
            }
            long jZzB = zzB(this.zzj[i2]) & 1048575;
            Object objZzf = zzmv.zzf(obj, jZzB);
            if (objZzf != null) {
                ((zzld) objZzf).zzc();
                zzmv.zzs(obj, jZzB, objZzf);
            }
            i2++;
        }
        int length = this.zzj.length;
        while (i < length) {
            this.zzm.zza(obj, this.zzj[i]);
            i++;
        }
        this.zzn.zzg(obj);
        if (this.zzh) {
            this.zzo.zzb(obj);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final void zzh(Object obj, byte[] bArr, int i, int i2, zzio zzioVar) throws IOException {
        if (this.zzi) {
            zzu(obj, bArr, i, i2, zzioVar);
        } else {
            zzc(obj, bArr, i, i2, 0, zzioVar);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final void zzi(Object obj, zznd zzndVar) throws IOException {
        if (!this.zzi) {
            zzL(obj, zzndVar);
            return;
        }
        if (this.zzh) {
            this.zzo.zza(obj);
            throw null;
        }
        int length = this.zzc.length;
        for (int i = 0; i < length; i += 3) {
            int iZzB = zzB(i);
            int i2 = this.zzc[i];
            switch (zzA(iZzB)) {
                case 0:
                    if (zzO(obj, i)) {
                        zzndVar.zzf(i2, zzmv.zza(obj, iZzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzO(obj, i)) {
                        zzndVar.zzo(i2, zzmv.zzb(obj, iZzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zzO(obj, i)) {
                        zzndVar.zzt(i2, zzmv.zzd(obj, iZzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zzO(obj, i)) {
                        zzndVar.zzJ(i2, zzmv.zzd(obj, iZzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zzO(obj, i)) {
                        zzndVar.zzr(i2, zzmv.zzc(obj, iZzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zzO(obj, i)) {
                        zzndVar.zzm(i2, zzmv.zzd(obj, iZzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zzO(obj, i)) {
                        zzndVar.zzk(i2, zzmv.zzc(obj, iZzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zzO(obj, i)) {
                        zzndVar.zzb(i2, zzmv.zzw(obj, iZzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (zzO(obj, i)) {
                        zzT(i2, zzmv.zzf(obj, iZzB & 1048575), zzndVar);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    if (zzO(obj, i)) {
                        zzndVar.zzv(i2, zzmv.zzf(obj, iZzB & 1048575), zzE(i));
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (zzO(obj, i)) {
                        zzndVar.zzd(i2, (zzjb) zzmv.zzf(obj, iZzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (zzO(obj, i)) {
                        zzndVar.zzH(i2, zzmv.zzc(obj, iZzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (zzO(obj, i)) {
                        zzndVar.zzi(i2, zzmv.zzc(obj, iZzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zzO(obj, i)) {
                        zzndVar.zzw(i2, zzmv.zzc(obj, iZzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zzO(obj, i)) {
                        zzndVar.zzy(i2, zzmv.zzd(obj, iZzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zzO(obj, i)) {
                        zzndVar.zzA(i2, zzmv.zzc(obj, iZzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzO(obj, i)) {
                        zzndVar.zzC(i2, zzmv.zzd(obj, iZzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (zzO(obj, i)) {
                        zzndVar.zzq(i2, zzmv.zzf(obj, iZzB & 1048575), zzE(i));
                        break;
                    } else {
                        break;
                    }
                case 18:
                    zzlw.zzJ(i2, (List) zzmv.zzf(obj, iZzB & 1048575), zzndVar, false);
                    break;
                case 19:
                    zzlw.zzN(i2, (List) zzmv.zzf(obj, iZzB & 1048575), zzndVar, false);
                    break;
                case 20:
                    zzlw.zzQ(i2, (List) zzmv.zzf(obj, iZzB & 1048575), zzndVar, false);
                    break;
                case 21:
                    zzlw.zzY(i2, (List) zzmv.zzf(obj, iZzB & 1048575), zzndVar, false);
                    break;
                case 22:
                    zzlw.zzP(i2, (List) zzmv.zzf(obj, iZzB & 1048575), zzndVar, false);
                    break;
                case 23:
                    zzlw.zzM(i2, (List) zzmv.zzf(obj, iZzB & 1048575), zzndVar, false);
                    break;
                case 24:
                    zzlw.zzL(i2, (List) zzmv.zzf(obj, iZzB & 1048575), zzndVar, false);
                    break;
                case 25:
                    zzlw.zzH(i2, (List) zzmv.zzf(obj, iZzB & 1048575), zzndVar, false);
                    break;
                case 26:
                    zzlw.zzW(i2, (List) zzmv.zzf(obj, iZzB & 1048575), zzndVar);
                    break;
                case 27:
                    zzlw.zzR(i2, (List) zzmv.zzf(obj, iZzB & 1048575), zzndVar, zzE(i));
                    break;
                case 28:
                    zzlw.zzI(i2, (List) zzmv.zzf(obj, iZzB & 1048575), zzndVar);
                    break;
                case 29:
                    zzlw.zzX(i2, (List) zzmv.zzf(obj, iZzB & 1048575), zzndVar, false);
                    break;
                case 30:
                    zzlw.zzK(i2, (List) zzmv.zzf(obj, iZzB & 1048575), zzndVar, false);
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                    zzlw.zzS(i2, (List) zzmv.zzf(obj, iZzB & 1048575), zzndVar, false);
                    break;
                case 32:
                    zzlw.zzT(i2, (List) zzmv.zzf(obj, iZzB & 1048575), zzndVar, false);
                    break;
                case 33:
                    zzlw.zzU(i2, (List) zzmv.zzf(obj, iZzB & 1048575), zzndVar, false);
                    break;
                case 34:
                    zzlw.zzV(i2, (List) zzmv.zzf(obj, iZzB & 1048575), zzndVar, false);
                    break;
                case 35:
                    zzlw.zzJ(i2, (List) zzmv.zzf(obj, iZzB & 1048575), zzndVar, true);
                    break;
                case 36:
                    zzlw.zzN(i2, (List) zzmv.zzf(obj, iZzB & 1048575), zzndVar, true);
                    break;
                case 37:
                    zzlw.zzQ(i2, (List) zzmv.zzf(obj, iZzB & 1048575), zzndVar, true);
                    break;
                case 38:
                    zzlw.zzY(i2, (List) zzmv.zzf(obj, iZzB & 1048575), zzndVar, true);
                    break;
                case 39:
                    zzlw.zzP(i2, (List) zzmv.zzf(obj, iZzB & 1048575), zzndVar, true);
                    break;
                case 40:
                    zzlw.zzM(i2, (List) zzmv.zzf(obj, iZzB & 1048575), zzndVar, true);
                    break;
                case 41:
                    zzlw.zzL(i2, (List) zzmv.zzf(obj, iZzB & 1048575), zzndVar, true);
                    break;
                case 42:
                    zzlw.zzH(i2, (List) zzmv.zzf(obj, iZzB & 1048575), zzndVar, true);
                    break;
                case 43:
                    zzlw.zzX(i2, (List) zzmv.zzf(obj, iZzB & 1048575), zzndVar, true);
                    break;
                case 44:
                    zzlw.zzK(i2, (List) zzmv.zzf(obj, iZzB & 1048575), zzndVar, true);
                    break;
                case 45:
                    zzlw.zzS(i2, (List) zzmv.zzf(obj, iZzB & 1048575), zzndVar, true);
                    break;
                case 46:
                    zzlw.zzT(i2, (List) zzmv.zzf(obj, iZzB & 1048575), zzndVar, true);
                    break;
                case 47:
                    zzlw.zzU(i2, (List) zzmv.zzf(obj, iZzB & 1048575), zzndVar, true);
                    break;
                case 48:
                    zzlw.zzV(i2, (List) zzmv.zzf(obj, iZzB & 1048575), zzndVar, true);
                    break;
                case 49:
                    zzlw.zzO(i2, (List) zzmv.zzf(obj, iZzB & 1048575), zzndVar, zzE(i));
                    break;
                case 50:
                    zzM(zzndVar, i2, zzmv.zzf(obj, iZzB & 1048575), i);
                    break;
                case 51:
                    if (zzR(obj, i2, i)) {
                        zzndVar.zzf(i2, zzn(obj, iZzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzR(obj, i2, i)) {
                        zzndVar.zzo(i2, zzo(obj, iZzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzR(obj, i2, i)) {
                        zzndVar.zzt(i2, zzC(obj, iZzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzR(obj, i2, i)) {
                        zzndVar.zzJ(i2, zzC(obj, iZzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzR(obj, i2, i)) {
                        zzndVar.zzr(i2, zzr(obj, iZzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzR(obj, i2, i)) {
                        zzndVar.zzm(i2, zzC(obj, iZzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzR(obj, i2, i)) {
                        zzndVar.zzk(i2, zzr(obj, iZzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzR(obj, i2, i)) {
                        zzndVar.zzb(i2, zzS(obj, iZzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (zzR(obj, i2, i)) {
                        zzT(i2, zzmv.zzf(obj, iZzB & 1048575), zzndVar);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (zzR(obj, i2, i)) {
                        zzndVar.zzv(i2, zzmv.zzf(obj, iZzB & 1048575), zzE(i));
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzR(obj, i2, i)) {
                        zzndVar.zzd(i2, (zzjb) zzmv.zzf(obj, iZzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzR(obj, i2, i)) {
                        zzndVar.zzH(i2, zzr(obj, iZzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzR(obj, i2, i)) {
                        zzndVar.zzi(i2, zzr(obj, iZzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzR(obj, i2, i)) {
                        zzndVar.zzw(i2, zzr(obj, iZzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzR(obj, i2, i)) {
                        zzndVar.zzy(i2, zzC(obj, iZzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzR(obj, i2, i)) {
                        zzndVar.zzA(i2, zzr(obj, iZzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzR(obj, i2, i)) {
                        zzndVar.zzC(i2, zzC(obj, iZzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzR(obj, i2, i)) {
                        zzndVar.zzq(i2, zzmv.zzf(obj, iZzB & 1048575), zzE(i));
                        break;
                    } else {
                        break;
                    }
            }
        }
        zzml zzmlVar = this.zzn;
        zzmlVar.zzi(zzmlVar.zzc(obj), zzndVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final boolean zzj(Object obj, Object obj2) {
        boolean zZzZ;
        int length = this.zzc.length;
        for (int i = 0; i < length; i += 3) {
            int iZzB = zzB(i);
            long j = iZzB & 1048575;
            switch (zzA(iZzB)) {
                case 0:
                    if (!zzN(obj, obj2, i) || Double.doubleToLongBits(zzmv.zza(obj, j)) != Double.doubleToLongBits(zzmv.zza(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                case 1:
                    if (!zzN(obj, obj2, i) || Float.floatToIntBits(zzmv.zzb(obj, j)) != Float.floatToIntBits(zzmv.zzb(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                case 2:
                    if (!zzN(obj, obj2, i) || zzmv.zzd(obj, j) != zzmv.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 3:
                    if (!zzN(obj, obj2, i) || zzmv.zzd(obj, j) != zzmv.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 4:
                    if (!zzN(obj, obj2, i) || zzmv.zzc(obj, j) != zzmv.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 5:
                    if (!zzN(obj, obj2, i) || zzmv.zzd(obj, j) != zzmv.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 6:
                    if (!zzN(obj, obj2, i) || zzmv.zzc(obj, j) != zzmv.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 7:
                    if (!zzN(obj, obj2, i) || zzmv.zzw(obj, j) != zzmv.zzw(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 8:
                    if (!zzN(obj, obj2, i) || !zzlw.zzZ(zzmv.zzf(obj, j), zzmv.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                case 9:
                    if (!zzN(obj, obj2, i) || !zzlw.zzZ(zzmv.zzf(obj, j), zzmv.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                case 10:
                    if (!zzN(obj, obj2, i) || !zzlw.zzZ(zzmv.zzf(obj, j), zzmv.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                case 11:
                    if (!zzN(obj, obj2, i) || zzmv.zzc(obj, j) != zzmv.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 12:
                    if (!zzN(obj, obj2, i) || zzmv.zzc(obj, j) != zzmv.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 13:
                    if (!zzN(obj, obj2, i) || zzmv.zzc(obj, j) != zzmv.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 14:
                    if (!zzN(obj, obj2, i) || zzmv.zzd(obj, j) != zzmv.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 15:
                    if (!zzN(obj, obj2, i) || zzmv.zzc(obj, j) != zzmv.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 16:
                    if (!zzN(obj, obj2, i) || zzmv.zzd(obj, j) != zzmv.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 17:
                    if (!zzN(obj, obj2, i) || !zzlw.zzZ(zzmv.zzf(obj, j), zzmv.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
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
                    zZzZ = zzlw.zzZ(zzmv.zzf(obj, j), zzmv.zzf(obj2, j));
                    break;
                case 50:
                    zZzZ = zzlw.zzZ(zzmv.zzf(obj, j), zzmv.zzf(obj2, j));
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
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long jZzy = zzy(i) & 1048575;
                    if (zzmv.zzc(obj, jZzy) != zzmv.zzc(obj2, jZzy) || !zzlw.zzZ(zzmv.zzf(obj, j), zzmv.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                default:
            }
            if (!zZzZ) {
                return false;
            }
        }
        if (!this.zzn.zzc(obj).equals(this.zzn.zzc(obj2))) {
            return false;
        }
        if (!this.zzh) {
            return true;
        }
        this.zzo.zza(obj);
        this.zzo.zza(obj2);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0087  */
    @Override // com.google.android.gms.internal.measurement.zzlu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean zzk(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 216
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzlm.zzk(java.lang.Object):boolean");
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final void zzg(Object obj, Object obj2) {
        obj2.getClass();
        for (int i = 0; i < this.zzc.length; i += 3) {
            int iZzB = zzB(i);
            long j = 1048575 & iZzB;
            int i2 = this.zzc[i];
            switch (zzA(iZzB)) {
                case 0:
                    if (zzO(obj2, i)) {
                        zzmv.zzo(obj, j, zzmv.zza(obj2, j));
                        zzJ(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzO(obj2, i)) {
                        zzmv.zzp(obj, j, zzmv.zzb(obj2, j));
                        zzJ(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zzO(obj2, i)) {
                        zzmv.zzr(obj, j, zzmv.zzd(obj2, j));
                        zzJ(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zzO(obj2, i)) {
                        zzmv.zzr(obj, j, zzmv.zzd(obj2, j));
                        zzJ(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zzO(obj2, i)) {
                        zzmv.zzq(obj, j, zzmv.zzc(obj2, j));
                        zzJ(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zzO(obj2, i)) {
                        zzmv.zzr(obj, j, zzmv.zzd(obj2, j));
                        zzJ(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zzO(obj2, i)) {
                        zzmv.zzq(obj, j, zzmv.zzc(obj2, j));
                        zzJ(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zzO(obj2, i)) {
                        zzmv.zzm(obj, j, zzmv.zzw(obj2, j));
                        zzJ(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (zzO(obj2, i)) {
                        zzmv.zzs(obj, j, zzmv.zzf(obj2, j));
                        zzJ(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    zzH(obj, obj2, i);
                    break;
                case 10:
                    if (zzO(obj2, i)) {
                        zzmv.zzs(obj, j, zzmv.zzf(obj2, j));
                        zzJ(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (zzO(obj2, i)) {
                        zzmv.zzq(obj, j, zzmv.zzc(obj2, j));
                        zzJ(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (zzO(obj2, i)) {
                        zzmv.zzq(obj, j, zzmv.zzc(obj2, j));
                        zzJ(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zzO(obj2, i)) {
                        zzmv.zzq(obj, j, zzmv.zzc(obj2, j));
                        zzJ(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zzO(obj2, i)) {
                        zzmv.zzr(obj, j, zzmv.zzd(obj2, j));
                        zzJ(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zzO(obj2, i)) {
                        zzmv.zzq(obj, j, zzmv.zzc(obj2, j));
                        zzJ(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzO(obj2, i)) {
                        zzmv.zzr(obj, j, zzmv.zzd(obj2, j));
                        zzJ(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 17:
                    zzH(obj, obj2, i);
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
                    this.zzm.zzb(obj, obj2, j);
                    break;
                case 50:
                    zzlw.zzaa(this.zzq, obj, obj2, j);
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
                    if (zzR(obj2, i2, i)) {
                        zzmv.zzs(obj, j, zzmv.zzf(obj2, j));
                        zzK(obj, i2, i);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    zzI(obj, obj2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzR(obj2, i2, i)) {
                        zzmv.zzs(obj, j, zzmv.zzf(obj2, j));
                        zzK(obj, i2, i);
                        break;
                    } else {
                        break;
                    }
                case 68:
                    zzI(obj, obj2, i);
                    break;
            }
        }
        zzlw.zzF(this.zzn, obj, obj2);
        if (this.zzh) {
            zzlw.zzE(this.zzo, obj, obj2);
        }
    }
}
