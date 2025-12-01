package org.spongycastle.crypto.engines;

import org.spongycastle.util.Pack;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class ChaChaEngine extends Salsa20Engine {
    public ChaChaEngine() {
    }

    public ChaChaEngine(int i) {
        super(i);
    }

    @Override // org.spongycastle.crypto.engines.Salsa20Engine, org.spongycastle.crypto.StreamCipher
    public String getAlgorithmName() {
        return "ChaCha" + this.rounds;
    }

    @Override // org.spongycastle.crypto.engines.Salsa20Engine
    protected void advanceCounter(long j) {
        int i = (int) (j >>> 32);
        int i2 = (int) j;
        if (i > 0) {
            int[] iArr = this.engineState;
            iArr[13] = iArr[13] + i;
        }
        int i3 = this.engineState[12];
        int[] iArr2 = this.engineState;
        iArr2[12] = iArr2[12] + i2;
        if (i3 == 0 || this.engineState[12] >= i3) {
            return;
        }
        int[] iArr3 = this.engineState;
        iArr3[13] = iArr3[13] + 1;
    }

    @Override // org.spongycastle.crypto.engines.Salsa20Engine
    protected void advanceCounter() {
        int[] iArr = this.engineState;
        int i = iArr[12] + 1;
        iArr[12] = i;
        if (i == 0) {
            int[] iArr2 = this.engineState;
            iArr2[13] = iArr2[13] + 1;
        }
    }

    @Override // org.spongycastle.crypto.engines.Salsa20Engine
    protected void retreatCounter(long j) {
        int i = (int) (j >>> 32);
        int i2 = (int) j;
        if (i != 0) {
            if ((this.engineState[13] & 4294967295L) >= (i & 4294967295L)) {
                int[] iArr = this.engineState;
                iArr[13] = iArr[13] - i;
            } else {
                throw new IllegalStateException("attempt to reduce counter past zero.");
            }
        }
        if ((this.engineState[12] & 4294967295L) >= (4294967295L & i2)) {
            int[] iArr2 = this.engineState;
            iArr2[12] = iArr2[12] - i2;
        } else {
            if (this.engineState[13] != 0) {
                this.engineState[13] = r1[13] - 1;
                int[] iArr3 = this.engineState;
                iArr3[12] = iArr3[12] - i2;
                return;
            }
            throw new IllegalStateException("attempt to reduce counter past zero.");
        }
    }

    @Override // org.spongycastle.crypto.engines.Salsa20Engine
    protected void retreatCounter() {
        if (this.engineState[12] == 0 && this.engineState[13] == 0) {
            throw new IllegalStateException("attempt to reduce counter past zero.");
        }
        int[] iArr = this.engineState;
        int i = iArr[12] - 1;
        iArr[12] = i;
        if (i == -1) {
            this.engineState[13] = r1[13] - 1;
        }
    }

    @Override // org.spongycastle.crypto.engines.Salsa20Engine
    protected long getCounter() {
        return (this.engineState[13] << 32) | (this.engineState[12] & 4294967295L);
    }

    @Override // org.spongycastle.crypto.engines.Salsa20Engine
    protected void resetCounter() {
        int[] iArr = this.engineState;
        this.engineState[13] = 0;
        iArr[12] = 0;
    }

    @Override // org.spongycastle.crypto.engines.Salsa20Engine
    protected void setKey(byte[] bArr, byte[] bArr2) {
        if (bArr != null) {
            if (bArr.length != 16 && bArr.length != 32) {
                throw new IllegalArgumentException(getAlgorithmName() + " requires 128 bit or 256 bit key");
            }
            packTauOrSigma(bArr.length, this.engineState, 0);
            Pack.littleEndianToInt(bArr, 0, this.engineState, 4, 4);
            Pack.littleEndianToInt(bArr, bArr.length - 16, this.engineState, 8, 4);
        }
        Pack.littleEndianToInt(bArr2, 0, this.engineState, 14, 2);
    }

    @Override // org.spongycastle.crypto.engines.Salsa20Engine
    protected void generateKeyStream(byte[] bArr) {
        chachaCore(this.rounds, this.engineState, this.x);
        Pack.intToLittleEndian(this.x, bArr, 0);
    }

    public static void chachaCore(int i, int[] iArr, int[] iArr2) {
        int i2 = 16;
        if (iArr.length != 16) {
            throw new IllegalArgumentException();
        }
        if (iArr2.length != 16) {
            throw new IllegalArgumentException();
        }
        if (i % 2 != 0) {
            throw new IllegalArgumentException("Number of rounds must be even");
        }
        char c = 0;
        int i3 = iArr[0];
        int i4 = iArr[1];
        int i5 = iArr[2];
        int i6 = iArr[3];
        int iRotl = iArr[4];
        int iRotl2 = iArr[5];
        int iRotl3 = iArr[6];
        int i7 = 7;
        int iRotl4 = iArr[7];
        int i8 = 8;
        int i9 = iArr[8];
        int i10 = iArr[9];
        int i11 = iArr[10];
        int i12 = iArr[11];
        int i13 = 12;
        int iRotl5 = iArr[12];
        int iRotl6 = iArr[13];
        int iRotl7 = iArr[14];
        int iRotl8 = iArr[15];
        while (i > 0) {
            int i14 = i3 + iRotl;
            int iRotl9 = rotl(iRotl5 ^ i14, i2);
            int i15 = i9 + iRotl9;
            int iRotl10 = rotl(iRotl ^ i15, i13);
            int i16 = i14 + iRotl10;
            int iRotl11 = rotl(iRotl9 ^ i16, i8);
            int i17 = i15 + iRotl11;
            int iRotl12 = rotl(iRotl10 ^ i17, i7);
            int i18 = i4 + iRotl2;
            int iRotl13 = rotl(iRotl6 ^ i18, i2);
            int i19 = i10 + iRotl13;
            int iRotl14 = rotl(iRotl2 ^ i19, i13);
            int i20 = i18 + iRotl14;
            int iRotl15 = rotl(iRotl13 ^ i20, i8);
            int i21 = i19 + iRotl15;
            int iRotl16 = rotl(iRotl14 ^ i21, i7);
            int i22 = i5 + iRotl3;
            int iRotl17 = rotl(iRotl7 ^ i22, i2);
            int i23 = i11 + iRotl17;
            int iRotl18 = rotl(iRotl3 ^ i23, i13);
            int i24 = i22 + iRotl18;
            int iRotl19 = rotl(iRotl17 ^ i24, i8);
            int i25 = i23 + iRotl19;
            int iRotl20 = rotl(iRotl18 ^ i25, i7);
            int i26 = i6 + iRotl4;
            int iRotl21 = rotl(iRotl8 ^ i26, 16);
            int i27 = i12 + iRotl21;
            int iRotl22 = rotl(iRotl4 ^ i27, i13);
            int i28 = i26 + iRotl22;
            int iRotl23 = rotl(iRotl21 ^ i28, 8);
            int i29 = i27 + iRotl23;
            int iRotl24 = rotl(iRotl22 ^ i29, 7);
            int i30 = i16 + iRotl16;
            int iRotl25 = rotl(iRotl23 ^ i30, 16);
            int i31 = i25 + iRotl25;
            int iRotl26 = rotl(iRotl16 ^ i31, 12);
            i3 = i30 + iRotl26;
            iRotl8 = rotl(iRotl25 ^ i3, 8);
            i11 = i31 + iRotl8;
            iRotl2 = rotl(iRotl26 ^ i11, 7);
            int i32 = i20 + iRotl20;
            int iRotl27 = rotl(iRotl11 ^ i32, 16);
            int i33 = i29 + iRotl27;
            int iRotl28 = rotl(iRotl20 ^ i33, 12);
            i4 = i32 + iRotl28;
            iRotl5 = rotl(iRotl27 ^ i4, 8);
            i12 = i33 + iRotl5;
            iRotl3 = rotl(iRotl28 ^ i12, 7);
            int i34 = i24 + iRotl24;
            int iRotl29 = rotl(iRotl15 ^ i34, 16);
            int i35 = i17 + iRotl29;
            int iRotl30 = rotl(iRotl24 ^ i35, 12);
            i5 = i34 + iRotl30;
            iRotl6 = rotl(iRotl29 ^ i5, 8);
            i9 = i35 + iRotl6;
            iRotl4 = rotl(iRotl30 ^ i9, 7);
            int i36 = i28 + iRotl12;
            i2 = 16;
            int iRotl31 = rotl(iRotl19 ^ i36, 16);
            int i37 = i21 + iRotl31;
            int iRotl32 = rotl(iRotl12 ^ i37, 12);
            i6 = i36 + iRotl32;
            iRotl7 = rotl(iRotl31 ^ i6, 8);
            i10 = i37 + iRotl7;
            iRotl = rotl(iRotl32 ^ i10, 7);
            i -= 2;
            c = 0;
            i13 = 12;
            i8 = 8;
            i7 = 7;
        }
        iArr2[c] = i3 + iArr[c];
        iArr2[1] = i4 + iArr[1];
        iArr2[2] = i5 + iArr[2];
        iArr2[3] = i6 + iArr[3];
        iArr2[4] = iRotl + iArr[4];
        iArr2[5] = iRotl2 + iArr[5];
        iArr2[6] = iRotl3 + iArr[6];
        iArr2[7] = iRotl4 + iArr[7];
        iArr2[8] = i9 + iArr[8];
        iArr2[9] = i10 + iArr[9];
        iArr2[10] = i11 + iArr[10];
        iArr2[11] = i12 + iArr[11];
        iArr2[12] = iRotl5 + iArr[12];
        iArr2[13] = iRotl6 + iArr[13];
        iArr2[14] = iRotl7 + iArr[14];
        iArr2[15] = iRotl8 + iArr[15];
    }
}
