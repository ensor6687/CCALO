package org.spongycastle.pqc.crypto.gmss.util;

import org.spongycastle.crypto.Digest;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class WinternitzOTSVerify {
    private Digest messDigestOTS;
    private int w;

    public int getLog(int i) {
        int i2 = 1;
        int i3 = 2;
        while (i3 < i) {
            i3 <<= 1;
            i2++;
        }
        return i2;
    }

    public WinternitzOTSVerify(Digest digest, int i) {
        this.w = i;
        this.messDigestOTS = digest;
    }

    public int getSignatureLength() {
        int digestSize = this.messDigestOTS.getDigestSize();
        int i = this.w;
        int i2 = ((digestSize << 3) + (i - 1)) / i;
        int log = getLog((i2 << i) + 1);
        return digestSize * (i2 + (((log + r1) - 1) / this.w));
    }

    public byte[] Verify(byte[] bArr, byte[] bArr2) {
        int digestSize = this.messDigestOTS.getDigestSize();
        byte[] bArr3 = new byte[digestSize];
        int i = 0;
        this.messDigestOTS.update(bArr, 0, bArr.length);
        int digestSize2 = this.messDigestOTS.getDigestSize();
        byte[] bArr4 = new byte[digestSize2];
        this.messDigestOTS.doFinal(bArr4, 0);
        int i2 = digestSize << 3;
        int i3 = this.w;
        int i4 = ((i3 - 1) + i2) / i3;
        int log = getLog((i4 << i3) + 1);
        int i5 = this.w;
        int i6 = ((((log + i5) - 1) / i5) + i4) * digestSize;
        if (i6 != bArr2.length) {
            return null;
        }
        byte[] bArr5 = new byte[i6];
        int i7 = 8;
        if (8 % i5 == 0) {
            int i8 = 8 / i5;
            int i9 = (1 << i5) - 1;
            byte[] bArr6 = new byte[digestSize];
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            while (i10 < digestSize2) {
                while (i < i8) {
                    int i13 = bArr4[i10] & i9;
                    i11 += i13;
                    int i14 = i12 * digestSize;
                    System.arraycopy(bArr2, i14, bArr6, 0, digestSize);
                    while (i13 < i9) {
                        this.messDigestOTS.update(bArr6, 0, bArr6.length);
                        bArr6 = new byte[this.messDigestOTS.getDigestSize()];
                        this.messDigestOTS.doFinal(bArr6, 0);
                        i13++;
                    }
                    System.arraycopy(bArr6, 0, bArr5, i14, digestSize);
                    bArr4[i10] = (byte) (bArr4[i10] >>> this.w);
                    i12++;
                    i++;
                }
                i10++;
                i = 0;
            }
            int i15 = (i4 << this.w) - i11;
            int i16 = 0;
            while (i16 < log) {
                int i17 = i12 * digestSize;
                System.arraycopy(bArr2, i17, bArr6, 0, digestSize);
                for (int i18 = i15 & i9; i18 < i9; i18++) {
                    this.messDigestOTS.update(bArr6, 0, bArr6.length);
                    bArr6 = new byte[this.messDigestOTS.getDigestSize()];
                    this.messDigestOTS.doFinal(bArr6, 0);
                }
                System.arraycopy(bArr6, 0, bArr5, i17, digestSize);
                int i19 = this.w;
                i15 >>>= i19;
                i12++;
                i16 += i19;
            }
        } else if (i5 < 8) {
            int i20 = digestSize / i5;
            int i21 = (1 << i5) - 1;
            byte[] bArr7 = new byte[digestSize];
            int i22 = 0;
            int i23 = 0;
            int i24 = 0;
            int i25 = 0;
            while (i22 < i20) {
                long j = 0;
                for (int i26 = 0; i26 < this.w; i26++) {
                    j ^= (bArr4[i23] & 255) << (i26 << 3);
                    i23++;
                }
                int i27 = 0;
                while (i27 < i7) {
                    int i28 = (int) (j & i21);
                    i24 += i28;
                    int i29 = i25 * digestSize;
                    System.arraycopy(bArr2, i29, bArr7, 0, digestSize);
                    while (i28 < i21) {
                        this.messDigestOTS.update(bArr7, 0, bArr7.length);
                        bArr7 = new byte[this.messDigestOTS.getDigestSize()];
                        this.messDigestOTS.doFinal(bArr7, 0);
                        i28++;
                    }
                    System.arraycopy(bArr7, 0, bArr5, i29, digestSize);
                    j >>>= this.w;
                    i25++;
                    i27++;
                    i7 = 8;
                }
                i22++;
                i7 = 8;
            }
            int i30 = digestSize % this.w;
            long j2 = 0;
            for (int i31 = 0; i31 < i30; i31++) {
                j2 ^= (bArr4[i23] & 255) << (i31 << 3);
                i23++;
            }
            int i32 = i30 << 3;
            int i33 = 0;
            while (i33 < i32) {
                int i34 = (int) (j2 & i21);
                i24 += i34;
                int i35 = i25 * digestSize;
                System.arraycopy(bArr2, i35, bArr7, 0, digestSize);
                while (i34 < i21) {
                    this.messDigestOTS.update(bArr7, 0, bArr7.length);
                    bArr7 = new byte[this.messDigestOTS.getDigestSize()];
                    this.messDigestOTS.doFinal(bArr7, 0);
                    i34++;
                }
                System.arraycopy(bArr7, 0, bArr5, i35, digestSize);
                int i36 = this.w;
                j2 >>>= i36;
                i25++;
                i33 += i36;
            }
            int i37 = (i4 << this.w) - i24;
            int i38 = 0;
            while (i38 < log) {
                int i39 = i25 * digestSize;
                System.arraycopy(bArr2, i39, bArr7, 0, digestSize);
                for (int i40 = i37 & i21; i40 < i21; i40++) {
                    this.messDigestOTS.update(bArr7, 0, bArr7.length);
                    bArr7 = new byte[this.messDigestOTS.getDigestSize()];
                    this.messDigestOTS.doFinal(bArr7, 0);
                }
                System.arraycopy(bArr7, 0, bArr5, i39, digestSize);
                int i41 = this.w;
                i37 >>>= i41;
                i25++;
                i38 += i41;
            }
        } else if (i5 < 57) {
            int i42 = i2 - i5;
            int i43 = (1 << i5) - 1;
            byte[] bArr8 = new byte[digestSize];
            int i44 = 0;
            int i45 = 0;
            int i46 = 0;
            while (i45 <= i42) {
                int i47 = i45 % 8;
                i45 += this.w;
                int i48 = 0;
                long j3 = 0;
                for (int i49 = i45 >>> 3; i49 < ((i45 + 7) >>> 3); i49++) {
                    j3 ^= (bArr4[i49] & 255) << (i48 << 3);
                    i48++;
                }
                long j4 = i43;
                long j5 = (j3 >>> i47) & j4;
                i46 = (int) (i46 + j5);
                int i50 = i44 * digestSize;
                System.arraycopy(bArr2, i50, bArr8, 0, digestSize);
                while (j5 < j4) {
                    this.messDigestOTS.update(bArr8, 0, bArr8.length);
                    bArr8 = new byte[this.messDigestOTS.getDigestSize()];
                    this.messDigestOTS.doFinal(bArr8, 0);
                    j5++;
                }
                System.arraycopy(bArr8, 0, bArr5, i50, digestSize);
                i44++;
            }
            int i51 = i45 >>> 3;
            if (i51 < digestSize) {
                int i52 = i45 % 8;
                int i53 = 0;
                long j6 = 0;
                while (i51 < digestSize) {
                    j6 ^= (bArr4[i51] & 255) << (i53 << 3);
                    i53++;
                    i51++;
                }
                long j7 = i43;
                long j8 = (j6 >>> i52) & j7;
                i46 = (int) (i46 + j8);
                int i54 = i44 * digestSize;
                System.arraycopy(bArr2, i54, bArr8, 0, digestSize);
                while (j8 < j7) {
                    this.messDigestOTS.update(bArr8, 0, bArr8.length);
                    bArr8 = new byte[this.messDigestOTS.getDigestSize()];
                    this.messDigestOTS.doFinal(bArr8, 0);
                    j8++;
                }
                System.arraycopy(bArr8, 0, bArr5, i54, digestSize);
                i44++;
            }
            int i55 = (i4 << this.w) - i46;
            int i56 = 0;
            while (i56 < log) {
                int i57 = i44 * digestSize;
                System.arraycopy(bArr2, i57, bArr8, 0, digestSize);
                for (long j9 = i55 & i43; j9 < i43; j9++) {
                    this.messDigestOTS.update(bArr8, 0, bArr8.length);
                    bArr8 = new byte[this.messDigestOTS.getDigestSize()];
                    this.messDigestOTS.doFinal(bArr8, 0);
                }
                System.arraycopy(bArr8, 0, bArr5, i57, digestSize);
                int i58 = this.w;
                i55 >>>= i58;
                i44++;
                i56 += i58;
            }
        }
        byte[] bArr9 = new byte[digestSize];
        this.messDigestOTS.update(bArr5, 0, i6);
        byte[] bArr10 = new byte[this.messDigestOTS.getDigestSize()];
        this.messDigestOTS.doFinal(bArr10, 0);
        return bArr10;
    }
}
