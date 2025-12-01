package org.spongycastle.crypto.engines;

import org.spongycastle.crypto.BlockCipher;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.DataLengthException;
import org.spongycastle.crypto.OutputLengthException;
import org.spongycastle.crypto.params.KeyParameter;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class IDEAEngine implements BlockCipher {
    private static final int BASE = 65537;
    protected static final int BLOCK_SIZE = 8;
    private static final int MASK = 65535;
    private int[] workingKey = null;

    private int mul(int i, int i2) {
        int i3;
        if (i == 0) {
            i3 = BASE - i2;
        } else if (i2 == 0) {
            i3 = BASE - i;
        } else {
            int i4 = i * i2;
            int i5 = i4 & 65535;
            int i6 = i4 >>> 16;
            i3 = (i5 - i6) + (i5 < i6 ? 1 : 0);
        }
        return i3 & 65535;
    }

    int addInv(int i) {
        return (0 - i) & 65535;
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public int getBlockSize() {
        return 8;
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public void reset() {
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public void init(boolean z, CipherParameters cipherParameters) {
        if (cipherParameters instanceof KeyParameter) {
            this.workingKey = generateWorkingKey(z, ((KeyParameter) cipherParameters).getKey());
            return;
        }
        throw new IllegalArgumentException("invalid parameter passed to IDEA init - " + cipherParameters.getClass().getName());
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        return "IDEA";
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public int processBlock(byte[] bArr, int i, byte[] bArr2, int i2) {
        int[] iArr = this.workingKey;
        if (iArr == null) {
            throw new IllegalStateException("IDEA engine not initialised");
        }
        if (i + 8 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        }
        if (i2 + 8 > bArr2.length) {
            throw new OutputLengthException("output buffer too short");
        }
        ideaFunc(iArr, bArr, i, bArr2, i2);
        return 8;
    }

    private int bytesToWord(byte[] bArr, int i) {
        return ((bArr[i] << 8) & 65280) + (bArr[i + 1] & 255);
    }

    private void wordToBytes(int i, byte[] bArr, int i2) {
        bArr[i2] = (byte) (i >>> 8);
        bArr[i2 + 1] = (byte) i;
    }

    private void ideaFunc(int[] iArr, byte[] bArr, int i, byte[] bArr2, int i2) {
        int iBytesToWord = bytesToWord(bArr, i);
        int iBytesToWord2 = bytesToWord(bArr, i + 2);
        int iBytesToWord3 = bytesToWord(bArr, i + 4);
        int iBytesToWord4 = bytesToWord(bArr, i + 6);
        int i3 = 0;
        int i4 = 0;
        while (i3 < 8) {
            int iMul = mul(iBytesToWord, iArr[i4]);
            int i5 = (iBytesToWord2 + iArr[i4 + 1]) & 65535;
            int i6 = (iBytesToWord3 + iArr[i4 + 2]) & 65535;
            int iMul2 = mul(iBytesToWord4, iArr[i4 + 3]);
            int i7 = i4 + 5;
            int iMul3 = mul(i6 ^ iMul, iArr[i4 + 4]);
            i4 += 6;
            int iMul4 = mul(((i5 ^ iMul2) + iMul3) & 65535, iArr[i7]);
            int i8 = 65535 & (iMul3 + iMul4);
            iBytesToWord = iMul ^ iMul4;
            iBytesToWord4 = iMul2 ^ i8;
            int i9 = i6 ^ iMul4;
            i3++;
            iBytesToWord3 = i5 ^ i8;
            iBytesToWord2 = i9;
        }
        wordToBytes(mul(iBytesToWord, iArr[i4]), bArr2, i2);
        wordToBytes(iBytesToWord3 + iArr[i4 + 1], bArr2, i2 + 2);
        wordToBytes(iBytesToWord2 + iArr[i4 + 2], bArr2, i2 + 4);
        wordToBytes(mul(iBytesToWord4, iArr[i4 + 3]), bArr2, i2 + 6);
    }

    private int[] expandKey(byte[] bArr) {
        int i;
        int[] iArr = new int[52];
        int i2 = 0;
        if (bArr.length < 16) {
            byte[] bArr2 = new byte[16];
            System.arraycopy(bArr, 0, bArr2, 16 - bArr.length, bArr.length);
            bArr = bArr2;
        }
        while (true) {
            if (i2 >= 8) {
                break;
            }
            iArr[i2] = bytesToWord(bArr, i2 * 2);
            i2++;
        }
        for (i = 8; i < 52; i++) {
            int i3 = i & 7;
            if (i3 < 6) {
                iArr[i] = (((iArr[i - 7] & 127) << 9) | (iArr[i - 6] >> 7)) & 65535;
            } else if (i3 == 6) {
                iArr[i] = (((iArr[i - 7] & 127) << 9) | (iArr[i - 14] >> 7)) & 65535;
            } else {
                iArr[i] = (((iArr[i - 15] & 127) << 9) | (iArr[i - 14] >> 7)) & 65535;
            }
        }
        return iArr;
    }

    private int mulInv(int i) {
        if (i < 2) {
            return i;
        }
        int i2 = BASE / i;
        int i3 = BASE % i;
        int i4 = 1;
        while (i3 != 1) {
            int i5 = i / i3;
            i %= i3;
            i4 = (i4 + (i5 * i2)) & 65535;
            if (i == 1) {
                return i4;
            }
            int i6 = i3 / i;
            i3 %= i;
            i2 = (i2 + (i6 * i4)) & 65535;
        }
        return (1 - i2) & 65535;
    }

    private int[] invertKey(int[] iArr) {
        int[] iArr2 = new int[52];
        int iMulInv = mulInv(iArr[0]);
        int iAddInv = addInv(iArr[1]);
        int iAddInv2 = addInv(iArr[2]);
        iArr2[51] = mulInv(iArr[3]);
        iArr2[50] = iAddInv2;
        iArr2[49] = iAddInv;
        int i = 48;
        iArr2[48] = iMulInv;
        int i2 = 4;
        for (int i3 = 1; i3 < 8; i3++) {
            int i4 = iArr[i2];
            iArr2[i - 1] = iArr[i2 + 1];
            iArr2[i - 2] = i4;
            int iMulInv2 = mulInv(iArr[i2 + 2]);
            int iAddInv3 = addInv(iArr[i2 + 3]);
            int i5 = i2 + 5;
            int iAddInv4 = addInv(iArr[i2 + 4]);
            i2 += 6;
            iArr2[i - 3] = mulInv(iArr[i5]);
            iArr2[i - 4] = iAddInv3;
            iArr2[i - 5] = iAddInv4;
            i -= 6;
            iArr2[i] = iMulInv2;
        }
        int i6 = iArr[i2];
        iArr2[i - 1] = iArr[i2 + 1];
        iArr2[i - 2] = i6;
        int iMulInv3 = mulInv(iArr[i2 + 2]);
        int iAddInv5 = addInv(iArr[i2 + 3]);
        int iAddInv6 = addInv(iArr[i2 + 4]);
        iArr2[i - 3] = mulInv(iArr[i2 + 5]);
        iArr2[i - 4] = iAddInv6;
        iArr2[i - 5] = iAddInv5;
        iArr2[i - 6] = iMulInv3;
        return iArr2;
    }

    private int[] generateWorkingKey(boolean z, byte[] bArr) {
        if (z) {
            return expandKey(bArr);
        }
        return invertKey(expandKey(bArr));
    }
}
