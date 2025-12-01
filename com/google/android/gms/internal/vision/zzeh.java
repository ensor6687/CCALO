package com.google.android.gms.internal.vision;

import com.google.common.base.Ascii;
import java.io.IOException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzeh {
    static int zza(int i, byte[] bArr, int i2, int i3, zzei zzeiVar) throws zzgf {
        if ((i >>> 3) == 0) {
            throw zzgf.zzfk();
        }
        int i4 = i & 7;
        if (i4 == 0) {
            return zzb(bArr, i2, zzeiVar);
        }
        if (i4 == 1) {
            return i2 + 8;
        }
        if (i4 == 2) {
            return zza(bArr, i2, zzeiVar) + zzeiVar.zzro;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                return i2 + 4;
            }
            throw zzgf.zzfk();
        }
        int i5 = (i & (-8)) | 4;
        int i6 = 0;
        while (i2 < i3) {
            i2 = zza(bArr, i2, zzeiVar);
            i6 = zzeiVar.zzro;
            if (i6 == i5) {
                break;
            }
            i2 = zza(i6, bArr, i2, i3, zzeiVar);
        }
        if (i2 > i3 || i6 != i5) {
            throw zzgf.zzfo();
        }
        return i2;
    }

    static int zza(int i, byte[] bArr, int i2, int i3, zzge<?> zzgeVar, zzei zzeiVar) {
        zzfz zzfzVar = (zzfz) zzgeVar;
        int iZza = zza(bArr, i2, zzeiVar);
        zzfzVar.zzbg(zzeiVar.zzro);
        while (iZza < i3) {
            int iZza2 = zza(bArr, iZza, zzeiVar);
            if (i != zzeiVar.zzro) {
                break;
            }
            iZza = zza(bArr, iZza2, zzeiVar);
            zzfzVar.zzbg(zzeiVar.zzro);
        }
        return iZza;
    }

    static int zza(int i, byte[] bArr, int i2, int i3, zzip zzipVar, zzei zzeiVar) throws zzgf {
        int iZza = i2;
        if ((i >>> 3) == 0) {
            throw zzgf.zzfk();
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iZzb = zzb(bArr, iZza, zzeiVar);
            zzipVar.zzb(i, Long.valueOf(zzeiVar.zzrp));
            return iZzb;
        }
        if (i4 == 1) {
            zzipVar.zzb(i, Long.valueOf(zzb(bArr, iZza)));
            return iZza + 8;
        }
        if (i4 == 2) {
            int iZza2 = zza(bArr, iZza, zzeiVar);
            int i5 = zzeiVar.zzro;
            if (i5 < 0) {
                throw zzgf.zzfi();
            }
            if (i5 > bArr.length - iZza2) {
                throw zzgf.zzfh();
            }
            if (i5 == 0) {
                zzipVar.zzb(i, zzeo.zzrx);
            } else {
                zzipVar.zzb(i, zzeo.zzb(bArr, iZza2, i5));
            }
            return iZza2 + i5;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw zzgf.zzfk();
            }
            zzipVar.zzb(i, Integer.valueOf(zza(bArr, iZza)));
            return iZza + 4;
        }
        zzip zzipVarZzhf = zzip.zzhf();
        int i6 = (i & (-8)) | 4;
        int i7 = 0;
        while (iZza < i3) {
            iZza = zza(bArr, iZza, zzeiVar);
            i7 = zzeiVar.zzro;
            if (i7 == i6) {
                break;
            }
            iZza = zza(i7, bArr, iZza, i3, zzipVarZzhf, zzeiVar);
        }
        if (iZza > i3 || i7 != i6) {
            throw zzgf.zzfo();
        }
        zzipVar.zzb(i, zzipVarZzhf);
        return iZza;
    }

    static int zza(int i, byte[] bArr, int i2, zzei zzeiVar) {
        int i3 = i & 127;
        int i4 = i2 + 1;
        byte b = bArr[i2];
        if (b >= 0) {
            zzeiVar.zzro = i3 | (b << 7);
            return i4;
        }
        int i5 = i3 | ((b & 127) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i4];
        if (b2 >= 0) {
            zzeiVar.zzro = i5 | (b2 << Ascii.SO);
            return i6;
        }
        int i7 = i5 | ((b2 & 127) << 14);
        int i8 = i2 + 3;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            zzeiVar.zzro = i7 | (b3 << Ascii.NAK);
            return i8;
        }
        int i9 = i7 | ((b3 & 127) << 21);
        int i10 = i2 + 4;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            zzeiVar.zzro = i9 | (b4 << Ascii.FS);
            return i10;
        }
        int i11 = i9 | ((b4 & 127) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                zzeiVar.zzro = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    static int zza(byte[] bArr, int i) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    static int zza(byte[] bArr, int i, zzei zzeiVar) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return zza(b, bArr, i2, zzeiVar);
        }
        zzeiVar.zzro = b;
        return i2;
    }

    static int zza(byte[] bArr, int i, zzge<?> zzgeVar, zzei zzeiVar) throws IOException {
        zzfz zzfzVar = (zzfz) zzgeVar;
        int iZza = zza(bArr, i, zzeiVar);
        int i2 = zzeiVar.zzro + iZza;
        while (iZza < i2) {
            iZza = zza(bArr, iZza, zzeiVar);
            zzfzVar.zzbg(zzeiVar.zzro);
        }
        if (iZza == i2) {
            return iZza;
        }
        throw zzgf.zzfh();
    }

    static int zzb(byte[] bArr, int i, zzei zzeiVar) {
        int i2 = i + 1;
        long j = bArr[i];
        if (j >= 0) {
            zzeiVar.zzrp = j;
            return i2;
        }
        int i3 = i + 2;
        byte b = bArr[i2];
        long j2 = (j & 127) | ((b & 127) << 7);
        int i4 = 7;
        while (b < 0) {
            b = bArr[i3];
            i4 += 7;
            j2 |= (b & 127) << i4;
            i3++;
        }
        zzeiVar.zzrp = j2;
        return i3;
    }

    static long zzb(byte[] bArr, int i) {
        return ((bArr[i + 7] & 255) << 56) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
    }

    static double zzc(byte[] bArr, int i) {
        return Double.longBitsToDouble(zzb(bArr, i));
    }

    static int zzc(byte[] bArr, int i, zzei zzeiVar) throws zzgf {
        int iZza = zza(bArr, i, zzeiVar);
        int i2 = zzeiVar.zzro;
        if (i2 < 0) {
            throw zzgf.zzfi();
        }
        if (i2 == 0) {
            zzeiVar.zzrq = "";
            return iZza;
        }
        zzeiVar.zzrq = new String(bArr, iZza, i2, zzga.UTF_8);
        return iZza + i2;
    }

    static float zzd(byte[] bArr, int i) {
        return Float.intBitsToFloat(zza(bArr, i));
    }

    static int zzd(byte[] bArr, int i, zzei zzeiVar) throws zzgf {
        int iZza = zza(bArr, i, zzeiVar);
        int i2 = zzeiVar.zzro;
        if (i2 < 0) {
            throw zzgf.zzfi();
        }
        if (i2 == 0) {
            zzeiVar.zzrq = "";
            return iZza;
        }
        zzeiVar.zzrq = zziw.zzi(bArr, iZza, i2);
        return iZza + i2;
    }

    static int zze(byte[] bArr, int i, zzei zzeiVar) throws zzgf {
        int iZza = zza(bArr, i, zzeiVar);
        int i2 = zzeiVar.zzro;
        if (i2 < 0) {
            throw zzgf.zzfi();
        }
        if (i2 > bArr.length - iZza) {
            throw zzgf.zzfh();
        }
        if (i2 == 0) {
            zzeiVar.zzrq = zzeo.zzrx;
            return iZza;
        }
        zzeiVar.zzrq = zzeo.zzb(bArr, iZza, i2);
        return iZza + i2;
    }
}
