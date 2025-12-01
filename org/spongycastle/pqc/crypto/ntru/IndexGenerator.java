package org.spongycastle.pqc.crypto.ntru;

import org.spongycastle.crypto.Digest;
import org.spongycastle.util.Arrays;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class IndexGenerator {
    private int N;
    private BitString buf;
    private int c;
    private int hLen;
    private Digest hashAlg;
    private boolean initialized;
    private int minCallsR;
    private byte[] seed;
    private int totLen = 0;
    private int remLen = 0;
    private int counter = 0;

    IndexGenerator(byte[] bArr, NTRUEncryptionParameters nTRUEncryptionParameters) {
        this.seed = bArr;
        this.N = nTRUEncryptionParameters.N;
        this.c = nTRUEncryptionParameters.c;
        this.minCallsR = nTRUEncryptionParameters.minCallsR;
        Digest digest = nTRUEncryptionParameters.hashAlg;
        this.hashAlg = digest;
        this.hLen = digest.getDigestSize();
        this.initialized = false;
    }

    int nextIndex() {
        int leadingAsInt;
        int i;
        int i2;
        int i3;
        int i4;
        if (!this.initialized) {
            this.buf = new BitString();
            byte[] bArr = new byte[this.hashAlg.getDigestSize()];
            while (true) {
                int i5 = this.counter;
                i4 = this.minCallsR;
                if (i5 >= i4) {
                    break;
                }
                appendHash(this.buf, bArr);
                this.counter++;
            }
            int i6 = i4 * 8 * this.hLen;
            this.totLen = i6;
            this.remLen = i6;
            this.initialized = true;
        }
        do {
            this.totLen += this.c;
            BitString trailing = this.buf.getTrailing(this.remLen);
            int i7 = this.remLen;
            int i8 = this.c;
            if (i7 < i8) {
                int i9 = i8 - i7;
                int i10 = this.counter;
                int i11 = this.hLen;
                int i12 = i10 + (((i9 + i11) - 1) / i11);
                byte[] bArr2 = new byte[this.hashAlg.getDigestSize()];
                while (this.counter < i12) {
                    appendHash(trailing, bArr2);
                    this.counter++;
                    int i13 = this.hLen;
                    if (i9 > i13 * 8) {
                        i9 -= i13 * 8;
                    }
                }
                this.remLen = (this.hLen * 8) - i9;
                BitString bitString = new BitString();
                this.buf = bitString;
                bitString.appendBits(bArr2);
            } else {
                this.remLen = i7 - i8;
            }
            leadingAsInt = trailing.getLeadingAsInt(this.c);
            int i14 = this.c;
            i = 1 << i14;
            i2 = 1 << i14;
            i3 = this.N;
        } while (leadingAsInt >= i - (i2 % i3));
        return leadingAsInt % i3;
    }

    private void appendHash(BitString bitString, byte[] bArr) {
        Digest digest = this.hashAlg;
        byte[] bArr2 = this.seed;
        digest.update(bArr2, 0, bArr2.length);
        putInt(this.hashAlg, this.counter);
        this.hashAlg.doFinal(bArr, 0);
        bitString.appendBits(bArr);
    }

    private void putInt(Digest digest, int i) {
        digest.update((byte) (i >> 24));
        digest.update((byte) (i >> 16));
        digest.update((byte) (i >> 8));
        digest.update((byte) i);
    }

    public static class BitString {
        byte[] bytes = new byte[4];
        int lastByteBits;
        int numBytes;

        void appendBits(byte[] bArr) {
            for (int i = 0; i != bArr.length; i++) {
                appendBits(bArr[i]);
            }
        }

        public void appendBits(byte b) {
            int i = this.numBytes;
            byte[] bArr = this.bytes;
            if (i == bArr.length) {
                this.bytes = IndexGenerator.copyOf(bArr, bArr.length * 2);
            }
            int i2 = this.numBytes;
            if (i2 == 0) {
                this.numBytes = 1;
                this.bytes[0] = b;
                this.lastByteBits = 8;
                return;
            }
            int i3 = this.lastByteBits;
            if (i3 == 8) {
                byte[] bArr2 = this.bytes;
                this.numBytes = i2 + 1;
                bArr2[i2] = b;
                return;
            }
            byte[] bArr3 = this.bytes;
            int i4 = i2 - 1;
            int i5 = b & 255;
            bArr3[i4] = (byte) ((i5 << i3) | bArr3[i4]);
            this.numBytes = i2 + 1;
            bArr3[i2] = (byte) (i5 >> (8 - i3));
        }

        public BitString getTrailing(int i) {
            int i2;
            BitString bitString = new BitString();
            int i3 = (i + 7) / 8;
            bitString.numBytes = i3;
            bitString.bytes = new byte[i3];
            int i4 = 0;
            while (true) {
                i2 = bitString.numBytes;
                if (i4 >= i2) {
                    break;
                }
                bitString.bytes[i4] = this.bytes[i4];
                i4++;
            }
            int i5 = i % 8;
            bitString.lastByteBits = i5;
            if (i5 == 0) {
                bitString.lastByteBits = 8;
            } else {
                int i6 = 32 - i5;
                byte[] bArr = bitString.bytes;
                bArr[i2 - 1] = (byte) ((bArr[i2 - 1] << i6) >>> i6);
            }
            return bitString;
        }

        public int getLeadingAsInt(int i) {
            int i2 = (((this.numBytes - 1) * 8) + this.lastByteBits) - i;
            int i3 = i2 / 8;
            int i4 = i2 % 8;
            int i5 = (this.bytes[i3] & 255) >>> i4;
            int i6 = 8 - i4;
            while (true) {
                i3++;
                if (i3 >= this.numBytes) {
                    return i5;
                }
                i5 |= (this.bytes[i3] & 255) << i6;
                i6 += 8;
            }
        }

        public byte[] getBytes() {
            return Arrays.clone(this.bytes);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] copyOf(byte[] bArr, int i) {
        byte[] bArr2 = new byte[i];
        if (i >= bArr.length) {
            i = bArr.length;
        }
        System.arraycopy(bArr, 0, bArr2, 0, i);
        return bArr2;
    }
}
