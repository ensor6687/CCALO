package com.google.android.gms.internal.vision;

import com.google.common.base.Ascii;
import java.io.IOException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzfb extends zzez {
    private final byte[] buffer;
    private int limit;
    private int pos;
    private final boolean zzsk;
    private int zzsl;
    private int zzsm;
    private int zzsn;
    private int zzso;

    private zzfb(byte[] bArr, int i, int i2, boolean z) {
        super();
        this.zzso = Integer.MAX_VALUE;
        this.buffer = bArr;
        this.limit = i2 + i;
        this.pos = i;
        this.zzsm = i;
        this.zzsk = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x006c A[PHI: r1
  0x006c: PHI (r1v7 int) = (r1v6 int), (r1v8 int) binds: [B:26:0x0050, B:30:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final int zzdt() throws java.io.IOException {
        /*
            r7 = this;
            int r5 = r7.pos
            int r1 = r7.limit
            if (r1 == r5) goto L70
            byte[] r4 = r7.buffer
            int r3 = r5 + 1
            r2 = r4[r5]
            if (r2 < 0) goto L11
            r7.pos = r3
            return r2
        L11:
            int r1 = r1 - r3
            r0 = 9
            if (r1 < r0) goto L70
            int r1 = r5 + 2
            r0 = r4[r3]
            int r6 = r0 << 7
            r6 = r6 ^ r2
            if (r6 >= 0) goto L24
            r0 = r6 ^ (-128(0xffffffffffffff80, float:NaN))
        L21:
            r7.pos = r1
            return r0
        L24:
            int r3 = r5 + 3
            r0 = r4[r1]
            int r2 = r0 << 14
            r2 = r2 ^ r6
            if (r2 < 0) goto L31
            r0 = r2 ^ 16256(0x3f80, float:2.278E-41)
        L2f:
            r1 = r3
            goto L21
        L31:
            int r1 = r5 + 4
            r0 = r4[r3]
            int r0 = r0 << 21
            r2 = r2 ^ r0
            if (r2 >= 0) goto L3f
            r0 = -2080896(0xffffffffffe03f80, float:NaN)
            r0 = r0 ^ r2
        L3e:
            goto L21
        L3f:
            int r3 = r5 + 5
            r1 = r4[r1]
            int r0 = r1 << 28
            r2 = r2 ^ r0
            r0 = 266354560(0xfe03f80, float:2.2112565E-29)
            r2 = r2 ^ r0
            if (r1 >= 0) goto L6e
            int r1 = r5 + 6
            r0 = r4[r3]
            if (r0 >= 0) goto L6c
            int r3 = r5 + 7
            r0 = r4[r1]
            if (r0 >= 0) goto L6e
            int r1 = r5 + 8
            r0 = r4[r3]
            if (r0 >= 0) goto L6c
            int r3 = r5 + 9
            r0 = r4[r1]
            if (r0 >= 0) goto L6e
            int r1 = r5 + 10
            r0 = r4[r3]
            if (r0 < 0) goto L70
            r0 = r2
            goto L21
        L6c:
            r0 = r2
            goto L3e
        L6e:
            r0 = r2
            goto L2f
        L70:
            long r1 = r7.zzdr()
            int r0 = (int) r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.vision.zzfb.zzdt():int");
    }

    private final long zzdu() throws IOException {
        long j;
        long j2;
        long j3;
        int i = this.pos;
        int i2 = this.limit;
        if (i2 != i) {
            byte[] bArr = this.buffer;
            int i3 = i + 1;
            byte b = bArr[i];
            if (b >= 0) {
                this.pos = i3;
                return b;
            }
            if (i2 - i3 >= 9) {
                int i4 = i + 2;
                int i5 = (bArr[i3] << 7) ^ b;
                if (i5 < 0) {
                    j = i5 ^ (-128);
                } else {
                    int i6 = i + 3;
                    int i7 = (bArr[i4] << Ascii.SO) ^ i5;
                    if (i7 >= 0) {
                        j = i7 ^ 16256;
                        i4 = i6;
                    } else {
                        int i8 = i + 4;
                        int i9 = i7 ^ (bArr[i6] << Ascii.NAK);
                        if (i9 < 0) {
                            j = (-2080896) ^ i9;
                            i4 = i8;
                        } else {
                            i4 = i + 5;
                            long j4 = i9 ^ (bArr[i8] << 28);
                            if (j4 >= 0) {
                                j3 = 266354560;
                            } else {
                                int i10 = i + 6;
                                long j5 = j4 ^ (bArr[i4] << 35);
                                if (j5 < 0) {
                                    j2 = -34093383808L;
                                } else {
                                    i4 = i + 7;
                                    j4 = j5 ^ (bArr[i10] << 42);
                                    if (j4 >= 0) {
                                        j3 = 4363953127296L;
                                    } else {
                                        i10 = i + 8;
                                        j5 = j4 ^ (bArr[i4] << 49);
                                        if (j5 < 0) {
                                            j2 = -558586000294016L;
                                        } else {
                                            i4 = i + 9;
                                            j = (j5 ^ (bArr[i10] << 56)) ^ 71499008037633920L;
                                            if (j < 0) {
                                                int i11 = i + 10;
                                                if (bArr[i4] >= 0) {
                                                    i4 = i11;
                                                }
                                            }
                                        }
                                    }
                                }
                                j = j5 ^ j2;
                                i4 = i10;
                            }
                            j = j4 ^ j3;
                        }
                    }
                }
                this.pos = i4;
                return j;
            }
        }
        return zzdr();
    }

    private final int zzdv() throws IOException {
        int i = this.pos;
        if (this.limit - i < 4) {
            throw zzgf.zzfh();
        }
        byte[] bArr = this.buffer;
        this.pos = i + 4;
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    private final long zzdw() throws IOException {
        int i = this.pos;
        if (this.limit - i < 8) {
            throw zzgf.zzfh();
        }
        byte[] bArr = this.buffer;
        this.pos = i + 8;
        return ((bArr[i + 7] & 255) << 56) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
    }

    private final void zzdx() {
        int i = this.limit + this.zzsl;
        this.limit = i;
        int i2 = i - this.zzsm;
        int i3 = this.zzso;
        if (i2 <= i3) {
            this.zzsl = 0;
            return;
        }
        int i4 = i2 - i3;
        this.zzsl = i4;
        this.limit = i - i4;
    }

    private final byte zzdy() throws IOException {
        int i = this.pos;
        if (i == this.limit) {
            throw zzgf.zzfh();
        }
        byte[] bArr = this.buffer;
        this.pos = i + 1;
        return bArr[i];
    }

    @Override // com.google.android.gms.internal.vision.zzez
    public final double readDouble() throws IOException {
        return Double.longBitsToDouble(zzdw());
    }

    @Override // com.google.android.gms.internal.vision.zzez
    public final float readFloat() throws IOException {
        return Float.intBitsToFloat(zzdv());
    }

    @Override // com.google.android.gms.internal.vision.zzez
    public final String readString() throws IOException {
        int iZzdt = zzdt();
        if (iZzdt > 0 && iZzdt <= this.limit - this.pos) {
            String str = new String(this.buffer, this.pos, iZzdt, zzga.UTF_8);
            this.pos += iZzdt;
            return str;
        }
        if (iZzdt == 0) {
            return "";
        }
        if (iZzdt < 0) {
            throw zzgf.zzfi();
        }
        throw zzgf.zzfh();
    }

    @Override // com.google.android.gms.internal.vision.zzez
    public final <T extends zzhf> T zza(zzhq<T> zzhqVar, zzfk zzfkVar) throws IOException {
        int iZzdt = zzdt();
        if (this.zzsf >= this.zzsg) {
            throw zzgf.zzfn();
        }
        int iZzan = zzan(iZzdt);
        this.zzsf++;
        T tZza = zzhqVar.zza(this, zzfkVar);
        zzak(0);
        this.zzsf--;
        zzao(iZzan);
        return tZza;
    }

    @Override // com.google.android.gms.internal.vision.zzez
    public final void zzak(int i) throws zzgf {
        if (this.zzsn != i) {
            throw zzgf.zzfl();
        }
    }

    @Override // com.google.android.gms.internal.vision.zzez
    public final boolean zzal(int i) throws IOException {
        int iZzdq;
        int i2 = i & 7;
        int i3 = 0;
        if (i2 == 0) {
            if (this.limit - this.pos < 10) {
                while (i3 < 10) {
                    if (zzdy() < 0) {
                        i3++;
                    }
                }
                throw zzgf.zzfj();
            }
            while (i3 < 10) {
                byte[] bArr = this.buffer;
                int i4 = this.pos;
                this.pos = i4 + 1;
                if (bArr[i4] < 0) {
                    i3++;
                }
            }
            throw zzgf.zzfj();
            return true;
        }
        if (i2 == 1) {
            zzap(8);
            return true;
        }
        if (i2 == 2) {
            zzap(zzdt());
            return true;
        }
        if (i2 != 3) {
            if (i2 == 4) {
                return false;
            }
            if (i2 != 5) {
                throw zzgf.zzfm();
            }
            zzap(4);
            return true;
        }
        do {
            iZzdq = zzdq();
            if (iZzdq == 0) {
                break;
            }
        } while (zzal(iZzdq));
        zzak(((i >>> 3) << 3) | 4);
        return true;
    }

    @Override // com.google.android.gms.internal.vision.zzez
    public final int zzan(int i) throws zzgf {
        if (i < 0) {
            throw zzgf.zzfi();
        }
        int iZzds = i + zzds();
        int i2 = this.zzso;
        if (iZzds > i2) {
            throw zzgf.zzfh();
        }
        this.zzso = iZzds;
        zzdx();
        return i2;
    }

    @Override // com.google.android.gms.internal.vision.zzez
    public final void zzao(int i) {
        this.zzso = i;
        zzdx();
    }

    @Override // com.google.android.gms.internal.vision.zzez
    public final void zzap(int i) throws IOException {
        if (i >= 0) {
            int i2 = this.limit;
            int i3 = this.pos;
            if (i <= i2 - i3) {
                this.pos = i3 + i;
                return;
            }
        }
        if (i >= 0) {
            throw zzgf.zzfh();
        }
        throw zzgf.zzfi();
    }

    @Override // com.google.android.gms.internal.vision.zzez
    public final boolean zzcm() throws IOException {
        return this.pos == this.limit;
    }

    @Override // com.google.android.gms.internal.vision.zzez
    public final long zzcp() throws IOException {
        return zzdu();
    }

    @Override // com.google.android.gms.internal.vision.zzez
    public final long zzcq() throws IOException {
        return zzdu();
    }

    @Override // com.google.android.gms.internal.vision.zzez
    public final int zzcr() throws IOException {
        return zzdt();
    }

    @Override // com.google.android.gms.internal.vision.zzez
    public final long zzcs() throws IOException {
        return zzdw();
    }

    @Override // com.google.android.gms.internal.vision.zzez
    public final int zzct() throws IOException {
        return zzdv();
    }

    @Override // com.google.android.gms.internal.vision.zzez
    public final boolean zzcu() throws IOException {
        return zzdu() != 0;
    }

    @Override // com.google.android.gms.internal.vision.zzez
    public final String zzcv() throws IOException {
        int iZzdt = zzdt();
        if (iZzdt > 0) {
            int i = this.limit;
            int i2 = this.pos;
            if (iZzdt <= i - i2) {
                String strZzi = zziw.zzi(this.buffer, i2, iZzdt);
                this.pos += iZzdt;
                return strZzi;
            }
        }
        if (iZzdt == 0) {
            return "";
        }
        if (iZzdt <= 0) {
            throw zzgf.zzfi();
        }
        throw zzgf.zzfh();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
    @Override // com.google.android.gms.internal.vision.zzez
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.gms.internal.vision.zzeo zzcw() throws java.io.IOException {
        /*
            r3 = this;
            int r2 = r3.zzdt()
            if (r2 <= 0) goto L19
            int r0 = r3.limit
            int r1 = r3.pos
            int r0 = r0 - r1
            if (r2 > r0) goto L19
            byte[] r0 = r3.buffer
            com.google.android.gms.internal.vision.zzeo r1 = com.google.android.gms.internal.vision.zzeo.zzb(r0, r1, r2)
            int r0 = r3.pos
            int r0 = r0 + r2
            r3.pos = r0
            return r1
        L19:
            if (r2 != 0) goto L1e
            com.google.android.gms.internal.vision.zzeo r0 = com.google.android.gms.internal.vision.zzeo.zzrx
            return r0
        L1e:
            if (r2 <= 0) goto L35
            int r0 = r3.limit
            int r1 = r3.pos
            int r0 = r0 - r1
            if (r2 > r0) goto L35
            int r2 = r2 + r1
            r3.pos = r2
            byte[] r0 = r3.buffer
            byte[] r0 = java.util.Arrays.copyOfRange(r0, r1, r2)
        L30:
            com.google.android.gms.internal.vision.zzeo r0 = com.google.android.gms.internal.vision.zzeo.zze(r0)
            return r0
        L35:
            if (r2 > 0) goto L41
            if (r2 != 0) goto L3c
            byte[] r0 = com.google.android.gms.internal.vision.zzga.zzxn
            goto L30
        L3c:
            com.google.android.gms.internal.vision.zzgf r0 = com.google.android.gms.internal.vision.zzgf.zzfi()
            throw r0
        L41:
            com.google.android.gms.internal.vision.zzgf r0 = com.google.android.gms.internal.vision.zzgf.zzfh()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.vision.zzfb.zzcw():com.google.android.gms.internal.vision.zzeo");
    }

    @Override // com.google.android.gms.internal.vision.zzez
    public final int zzcx() throws IOException {
        return zzdt();
    }

    @Override // com.google.android.gms.internal.vision.zzez
    public final int zzcy() throws IOException {
        return zzdt();
    }

    @Override // com.google.android.gms.internal.vision.zzez
    public final int zzcz() throws IOException {
        return zzdv();
    }

    @Override // com.google.android.gms.internal.vision.zzez
    public final long zzda() throws IOException {
        return zzdw();
    }

    @Override // com.google.android.gms.internal.vision.zzez
    public final int zzdb() throws IOException {
        return zzaq(zzdt());
    }

    @Override // com.google.android.gms.internal.vision.zzez
    public final long zzdc() throws IOException {
        return zzd(zzdu());
    }

    @Override // com.google.android.gms.internal.vision.zzez
    public final int zzdq() throws IOException {
        if (zzcm()) {
            this.zzsn = 0;
            return 0;
        }
        int iZzdt = zzdt();
        this.zzsn = iZzdt;
        if ((iZzdt >>> 3) != 0) {
            return iZzdt;
        }
        throw zzgf.zzfk();
    }

    @Override // com.google.android.gms.internal.vision.zzez
    final long zzdr() throws IOException {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            j |= (r2 & 127) << i;
            if ((zzdy() & 128) == 0) {
                return j;
            }
        }
        throw zzgf.zzfj();
    }

    @Override // com.google.android.gms.internal.vision.zzez
    public final int zzds() {
        return this.pos - this.zzsm;
    }
}
