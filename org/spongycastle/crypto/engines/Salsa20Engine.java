package org.spongycastle.crypto.engines;

import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.DataLengthException;
import org.spongycastle.crypto.MaxBytesExceededException;
import org.spongycastle.crypto.OutputLengthException;
import org.spongycastle.crypto.SkippingStreamCipher;
import org.spongycastle.crypto.params.KeyParameter;
import org.spongycastle.crypto.params.ParametersWithIV;
import org.spongycastle.util.Pack;
import org.spongycastle.util.Strings;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class Salsa20Engine implements SkippingStreamCipher {
    public static final int DEFAULT_ROUNDS = 20;
    private static final int STATE_SIZE = 16;
    private static final int[] TAU_SIGMA = Pack.littleEndianToInt(Strings.toByteArray("expand 16-byte kexpand 32-byte k"), 0, 8);
    protected static final byte[] sigma = Strings.toByteArray("expand 32-byte k");
    protected static final byte[] tau = Strings.toByteArray("expand 16-byte k");
    private int cW0;
    private int cW1;
    private int cW2;
    protected int[] engineState;
    private int index;
    private boolean initialised;
    private byte[] keyStream;
    protected int rounds;
    protected int[] x;

    protected static int rotl(int i, int i2) {
        return (i >>> (-i2)) | (i << i2);
    }

    protected int getNonceSize() {
        return 8;
    }

    protected void packTauOrSigma(int i, int[] iArr, int i2) {
        int i3 = (i - 16) / 4;
        int[] iArr2 = TAU_SIGMA;
        iArr[i2] = iArr2[i3];
        iArr[i2 + 1] = iArr2[i3 + 1];
        iArr[i2 + 2] = iArr2[i3 + 2];
        iArr[i2 + 3] = iArr2[i3 + 3];
    }

    public Salsa20Engine() {
        this(20);
    }

    public Salsa20Engine(int i) {
        this.index = 0;
        this.engineState = new int[16];
        this.x = new int[16];
        this.keyStream = new byte[64];
        this.initialised = false;
        if (i <= 0 || (i & 1) != 0) {
            throw new IllegalArgumentException("'rounds' must be a positive, even number");
        }
        this.rounds = i;
    }

    @Override // org.spongycastle.crypto.StreamCipher
    public void init(boolean z, CipherParameters cipherParameters) {
        if (!(cipherParameters instanceof ParametersWithIV)) {
            throw new IllegalArgumentException(getAlgorithmName() + " Init parameters must include an IV");
        }
        ParametersWithIV parametersWithIV = (ParametersWithIV) cipherParameters;
        byte[] iv = parametersWithIV.getIV();
        if (iv == null || iv.length != getNonceSize()) {
            throw new IllegalArgumentException(getAlgorithmName() + " requires exactly " + getNonceSize() + " bytes of IV");
        }
        CipherParameters parameters = parametersWithIV.getParameters();
        if (parameters == null) {
            if (!this.initialised) {
                throw new IllegalStateException(getAlgorithmName() + " KeyParameter can not be null for first initialisation");
            }
            setKey(null, iv);
        } else if (parameters instanceof KeyParameter) {
            setKey(((KeyParameter) parameters).getKey(), iv);
        } else {
            throw new IllegalArgumentException(getAlgorithmName() + " Init parameters must contain a KeyParameter (or null for re-init)");
        }
        reset();
        this.initialised = true;
    }

    @Override // org.spongycastle.crypto.StreamCipher
    public String getAlgorithmName() {
        return this.rounds != 20 ? "Salsa20/" + this.rounds : "Salsa20";
    }

    @Override // org.spongycastle.crypto.StreamCipher
    public byte returnByte(byte b) {
        if (limitExceeded()) {
            throw new MaxBytesExceededException("2^70 byte limit per IV; Change IV");
        }
        byte[] bArr = this.keyStream;
        int i = this.index;
        byte b2 = (byte) (b ^ bArr[i]);
        int i2 = (i + 1) & 63;
        this.index = i2;
        if (i2 == 0) {
            advanceCounter();
            generateKeyStream(this.keyStream);
        }
        return b2;
    }

    protected void advanceCounter(long j) {
        int i = (int) (j >>> 32);
        int i2 = (int) j;
        if (i > 0) {
            int[] iArr = this.engineState;
            iArr[9] = iArr[9] + i;
        }
        int[] iArr2 = this.engineState;
        int i3 = iArr2[8];
        int i4 = i2 + i3;
        iArr2[8] = i4;
        if (i3 == 0 || i4 >= i3) {
            return;
        }
        iArr2[9] = iArr2[9] + 1;
    }

    protected void advanceCounter() {
        int[] iArr = this.engineState;
        int i = iArr[8] + 1;
        iArr[8] = i;
        if (i == 0) {
            iArr[9] = iArr[9] + 1;
        }
    }

    protected void retreatCounter(long j) {
        int i = (int) (j >>> 32);
        int i2 = (int) j;
        if (i != 0) {
            int[] iArr = this.engineState;
            int i3 = iArr[9];
            if ((i3 & 4294967295L) >= (i & 4294967295L)) {
                iArr[9] = i3 - i;
            } else {
                throw new IllegalStateException("attempt to reduce counter past zero.");
            }
        }
        int[] iArr2 = this.engineState;
        int i4 = iArr2[8];
        if ((i4 & 4294967295L) >= (4294967295L & i2)) {
            iArr2[8] = i4 - i2;
            return;
        }
        int i5 = iArr2[9];
        if (i5 != 0) {
            iArr2[9] = i5 - 1;
            iArr2[8] = i4 - i2;
            return;
        }
        throw new IllegalStateException("attempt to reduce counter past zero.");
    }

    protected void retreatCounter() {
        int[] iArr = this.engineState;
        int i = iArr[8];
        if (i != 0 || iArr[9] != 0) {
            int i2 = i - 1;
            iArr[8] = i2;
            if (i2 == -1) {
                iArr[9] = iArr[9] - 1;
                return;
            }
            return;
        }
        throw new IllegalStateException("attempt to reduce counter past zero.");
    }

    @Override // org.spongycastle.crypto.StreamCipher
    public int processBytes(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        if (!this.initialised) {
            throw new IllegalStateException(getAlgorithmName() + " not initialised");
        }
        if (i + i2 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        }
        if (i3 + i2 > bArr2.length) {
            throw new OutputLengthException("output buffer too short");
        }
        if (limitExceeded(i2)) {
            throw new MaxBytesExceededException("2^70 byte limit per IV would be exceeded; Change IV");
        }
        for (int i4 = 0; i4 < i2; i4++) {
            byte[] bArr3 = this.keyStream;
            int i5 = this.index;
            bArr2[i4 + i3] = (byte) (bArr3[i5] ^ bArr[i4 + i]);
            int i6 = (i5 + 1) & 63;
            this.index = i6;
            if (i6 == 0) {
                advanceCounter();
                generateKeyStream(this.keyStream);
            }
        }
        return i2;
    }

    @Override // org.spongycastle.crypto.SkippingCipher
    public long skip(long j) {
        long j2;
        if (j >= 0) {
            if (j >= 64) {
                long j3 = j / 64;
                advanceCounter(j3);
                j2 = j - (j3 * 64);
            } else {
                j2 = j;
            }
            int i = this.index;
            int i2 = (((int) j2) + i) & 63;
            this.index = i2;
            if (i2 < i) {
                advanceCounter();
            }
        } else {
            long j4 = -j;
            if (j4 >= 64) {
                long j5 = j4 / 64;
                retreatCounter(j5);
                j4 -= j5 * 64;
            }
            for (long j6 = 0; j6 < j4; j6++) {
                if (this.index == 0) {
                    retreatCounter();
                }
                this.index = (this.index - 1) & 63;
            }
        }
        generateKeyStream(this.keyStream);
        return j;
    }

    @Override // org.spongycastle.crypto.SkippingCipher
    public long seekTo(long j) {
        reset();
        return skip(j);
    }

    @Override // org.spongycastle.crypto.SkippingCipher
    public long getPosition() {
        return (getCounter() * 64) + this.index;
    }

    @Override // org.spongycastle.crypto.StreamCipher
    public void reset() {
        this.index = 0;
        resetLimitCounter();
        resetCounter();
        generateKeyStream(this.keyStream);
    }

    protected long getCounter() {
        int[] iArr = this.engineState;
        return (iArr[9] << 32) | (iArr[8] & 4294967295L);
    }

    protected void resetCounter() {
        int[] iArr = this.engineState;
        iArr[9] = 0;
        iArr[8] = 0;
    }

    protected void setKey(byte[] bArr, byte[] bArr2) {
        if (bArr != null) {
            if (bArr.length != 16 && bArr.length != 32) {
                throw new IllegalArgumentException(getAlgorithmName() + " requires 128 bit or 256 bit key");
            }
            int length = (bArr.length - 16) / 4;
            int[] iArr = this.engineState;
            int[] iArr2 = TAU_SIGMA;
            iArr[0] = iArr2[length];
            iArr[5] = iArr2[length + 1];
            iArr[10] = iArr2[length + 2];
            iArr[15] = iArr2[length + 3];
            Pack.littleEndianToInt(bArr, 0, iArr, 1, 4);
            Pack.littleEndianToInt(bArr, bArr.length - 16, this.engineState, 11, 4);
        }
        Pack.littleEndianToInt(bArr2, 0, this.engineState, 6, 2);
    }

    protected void generateKeyStream(byte[] bArr) {
        salsaCore(this.rounds, this.engineState, this.x);
        Pack.intToLittleEndian(this.x, bArr, 0);
    }

    public static void salsaCore(int i, int[] iArr, int[] iArr2) {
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
        int i2 = iArr[0];
        int iRotl = iArr[1];
        int iRotl2 = iArr[2];
        int iRotl3 = iArr[3];
        int iRotl4 = iArr[4];
        int iRotl5 = iArr[5];
        int iRotl6 = iArr[6];
        int i3 = 7;
        int iRotl7 = iArr[7];
        int i4 = iArr[8];
        int i5 = 9;
        int iRotl8 = iArr[9];
        int iRotl9 = iArr[10];
        int iRotl10 = iArr[11];
        int iRotl11 = iArr[12];
        int i6 = 13;
        int iRotl12 = iArr[13];
        int iRotl13 = iArr[14];
        int iRotl14 = iArr[15];
        while (i > 0) {
            int iRotl15 = rotl(i2 + iRotl11, i3) ^ iRotl4;
            int iRotl16 = i4 ^ rotl(iRotl15 + i2, i5);
            int iRotl17 = iRotl11 ^ rotl(iRotl16 + iRotl15, i6);
            int iRotl18 = rotl(iRotl17 + iRotl16, 18) ^ i2;
            int iRotl19 = iRotl8 ^ rotl(iRotl5 + iRotl, i3);
            int iRotl20 = iRotl12 ^ rotl(iRotl19 + iRotl5, i5);
            int iRotl21 = iRotl ^ rotl(iRotl20 + iRotl19, i6);
            int iRotl22 = rotl(iRotl21 + iRotl20, 18) ^ iRotl5;
            int iRotl23 = iRotl13 ^ rotl(iRotl9 + iRotl6, 7);
            int iRotl24 = iRotl2 ^ rotl(iRotl23 + iRotl9, 9);
            int iRotl25 = iRotl6 ^ rotl(iRotl24 + iRotl23, 13);
            int iRotl26 = iRotl9 ^ rotl(iRotl25 + iRotl24, 18);
            int iRotl27 = iRotl3 ^ rotl(iRotl14 + iRotl10, 7);
            int iRotl28 = iRotl7 ^ rotl(iRotl27 + iRotl14, 9);
            int iRotl29 = iRotl10 ^ rotl(iRotl28 + iRotl27, 13);
            int iRotl30 = iRotl14 ^ rotl(iRotl29 + iRotl28, 18);
            iRotl = iRotl21 ^ rotl(iRotl18 + iRotl27, 7);
            iRotl2 = iRotl24 ^ rotl(iRotl + iRotl18, 9);
            iRotl3 = iRotl27 ^ rotl(iRotl2 + iRotl, 13);
            int iRotl31 = iRotl18 ^ rotl(iRotl3 + iRotl2, 18);
            iRotl6 = iRotl25 ^ rotl(iRotl22 + iRotl15, 7);
            iRotl7 = iRotl28 ^ rotl(iRotl6 + iRotl22, 9);
            iRotl4 = rotl(iRotl7 + iRotl6, 13) ^ iRotl15;
            iRotl5 = iRotl22 ^ rotl(iRotl4 + iRotl7, 18);
            iRotl10 = iRotl29 ^ rotl(iRotl26 + iRotl19, 7);
            int iRotl32 = rotl(iRotl10 + iRotl26, 9) ^ iRotl16;
            iRotl8 = iRotl19 ^ rotl(iRotl32 + iRotl10, 13);
            iRotl9 = iRotl26 ^ rotl(iRotl8 + iRotl32, 18);
            iRotl11 = iRotl17 ^ rotl(iRotl30 + iRotl23, 7);
            iRotl12 = iRotl20 ^ rotl(iRotl11 + iRotl30, 9);
            iRotl13 = iRotl23 ^ rotl(iRotl12 + iRotl11, 13);
            iRotl14 = iRotl30 ^ rotl(iRotl13 + iRotl12, 18);
            i -= 2;
            i4 = iRotl32;
            i2 = iRotl31;
            c = 0;
            i6 = 13;
            i5 = 9;
            i3 = 7;
        }
        iArr2[c] = i2 + iArr[c];
        iArr2[1] = iRotl + iArr[1];
        iArr2[2] = iRotl2 + iArr[2];
        iArr2[3] = iRotl3 + iArr[3];
        iArr2[4] = iRotl4 + iArr[4];
        iArr2[5] = iRotl5 + iArr[5];
        iArr2[6] = iRotl6 + iArr[6];
        iArr2[7] = iRotl7 + iArr[7];
        iArr2[8] = i4 + iArr[8];
        iArr2[9] = iRotl8 + iArr[9];
        iArr2[10] = iRotl9 + iArr[10];
        iArr2[11] = iRotl10 + iArr[11];
        iArr2[12] = iRotl11 + iArr[12];
        iArr2[13] = iRotl12 + iArr[13];
        iArr2[14] = iRotl13 + iArr[14];
        iArr2[15] = iRotl14 + iArr[15];
    }

    private void resetLimitCounter() {
        this.cW0 = 0;
        this.cW1 = 0;
        this.cW2 = 0;
    }

    private boolean limitExceeded() {
        int i = this.cW0 + 1;
        this.cW0 = i;
        if (i == 0) {
            int i2 = this.cW1 + 1;
            this.cW1 = i2;
            if (i2 == 0) {
                int i3 = this.cW2 + 1;
                this.cW2 = i3;
                return (i3 & 32) != 0;
            }
        }
        return false;
    }

    private boolean limitExceeded(int i) {
        int i2 = this.cW0 + i;
        this.cW0 = i2;
        if (i2 >= i || i2 < 0) {
            return false;
        }
        int i3 = this.cW1 + 1;
        this.cW1 = i3;
        if (i3 != 0) {
            return false;
        }
        int i4 = this.cW2 + 1;
        this.cW2 = i4;
        return (i4 & 32) != 0;
    }
}
