package org.spongycastle.jce.provider;

import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.Digest;
import org.spongycastle.crypto.PBEParametersGenerator;
import org.spongycastle.crypto.digests.MD5Digest;
import org.spongycastle.crypto.digests.RIPEMD160Digest;
import org.spongycastle.crypto.digests.SHA1Digest;
import org.spongycastle.crypto.params.KeyParameter;
import org.spongycastle.crypto.params.ParametersWithIV;

/* compiled from: BrokenPBE.java */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
class OldPKCS12ParametersGenerator extends PBEParametersGenerator {
    public static final int IV_MATERIAL = 2;
    public static final int KEY_MATERIAL = 1;
    public static final int MAC_MATERIAL = 3;
    private Digest digest;
    private int u;
    private int v;

    public OldPKCS12ParametersGenerator(Digest digest) {
        this.digest = digest;
        if (digest instanceof MD5Digest) {
            this.u = 16;
            this.v = 64;
        } else if (digest instanceof SHA1Digest) {
            this.u = 20;
            this.v = 64;
        } else {
            if (digest instanceof RIPEMD160Digest) {
                this.u = 20;
                this.v = 64;
                return;
            }
            throw new IllegalArgumentException("Digest " + digest.getAlgorithmName() + " unsupported");
        }
    }

    private void adjust(byte[] bArr, int i, byte[] bArr2) {
        int i2 = (bArr2[bArr2.length - 1] & 255) + (bArr[(bArr2.length + i) - 1] & 255) + 1;
        bArr[(bArr2.length + i) - 1] = (byte) i2;
        int i3 = i2 >>> 8;
        for (int length = bArr2.length - 2; length >= 0; length--) {
            int i4 = i + length;
            int i5 = i3 + (bArr2[length] & 255) + (bArr[i4] & 255);
            bArr[i4] = (byte) i5;
            i3 = i5 >>> 8;
        }
    }

    private byte[] generateDerivedKey(int i, int i2) {
        byte[] bArr;
        byte[] bArr2;
        int i3 = this.v;
        byte[] bArr3 = new byte[i3];
        byte[] bArr4 = new byte[i2];
        int i4 = 0;
        for (int i5 = 0; i5 != i3; i5++) {
            bArr3[i5] = (byte) i;
        }
        int i6 = 1;
        if (this.salt != null && this.salt.length != 0) {
            int i7 = this.v;
            int length = this.salt.length;
            int i8 = this.v;
            int i9 = i7 * (((length + i8) - 1) / i8);
            bArr = new byte[i9];
            for (int i10 = 0; i10 != i9; i10++) {
                bArr[i10] = this.salt[i10 % this.salt.length];
            }
        } else {
            bArr = new byte[0];
        }
        if (this.password != null && this.password.length != 0) {
            int i11 = this.v;
            int length2 = this.password.length;
            int i12 = this.v;
            int i13 = i11 * (((length2 + i12) - 1) / i12);
            bArr2 = new byte[i13];
            for (int i14 = 0; i14 != i13; i14++) {
                bArr2[i14] = this.password[i14 % this.password.length];
            }
        } else {
            bArr2 = new byte[0];
        }
        int length3 = bArr.length + bArr2.length;
        byte[] bArr5 = new byte[length3];
        System.arraycopy(bArr, 0, bArr5, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr5, bArr.length, bArr2.length);
        int i15 = this.v;
        byte[] bArr6 = new byte[i15];
        int i16 = this.u;
        int i17 = ((i2 + i16) - 1) / i16;
        int i18 = 1;
        while (i18 <= i17) {
            int i19 = this.u;
            byte[] bArr7 = new byte[i19];
            this.digest.update(bArr3, i4, i3);
            this.digest.update(bArr5, i4, length3);
            this.digest.doFinal(bArr7, i4);
            while (i6 != this.iterationCount) {
                this.digest.update(bArr7, i4, i19);
                this.digest.doFinal(bArr7, i4);
                i6++;
            }
            for (int i20 = i4; i20 != i15; i20++) {
                bArr6[i18] = bArr7[i20 % i19];
            }
            while (true) {
                int i21 = this.v;
                if (i4 == length3 / i21) {
                    break;
                }
                adjust(bArr5, i21 * i4, bArr6);
                i4++;
            }
            if (i18 == i17) {
                int i22 = i18 - 1;
                int i23 = this.u;
                int i24 = i22 * i23;
                int i25 = i2 - (i22 * i23);
                i4 = 0;
                System.arraycopy(bArr7, 0, bArr4, i24, i25);
            } else {
                i4 = 0;
                System.arraycopy(bArr7, 0, bArr4, (i18 - 1) * this.u, i19);
            }
            i18++;
            i6 = 1;
        }
        return bArr4;
    }

    @Override // org.spongycastle.crypto.PBEParametersGenerator
    public CipherParameters generateDerivedParameters(int i) {
        int i2 = i / 8;
        return new KeyParameter(generateDerivedKey(1, i2), 0, i2);
    }

    @Override // org.spongycastle.crypto.PBEParametersGenerator
    public CipherParameters generateDerivedParameters(int i, int i2) {
        int i3 = i / 8;
        int i4 = i2 / 8;
        byte[] bArrGenerateDerivedKey = generateDerivedKey(1, i3);
        return new ParametersWithIV(new KeyParameter(bArrGenerateDerivedKey, 0, i3), generateDerivedKey(2, i4), 0, i4);
    }

    @Override // org.spongycastle.crypto.PBEParametersGenerator
    public CipherParameters generateDerivedMacParameters(int i) {
        int i2 = i / 8;
        return new KeyParameter(generateDerivedKey(3, i2), 0, i2);
    }
}
