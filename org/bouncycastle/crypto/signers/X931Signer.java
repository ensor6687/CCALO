package org.bouncycastle.crypto.signers;

import java.math.BigInteger;
import org.bouncycastle.crypto.AsymmetricBlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.Signer;
import org.bouncycastle.crypto.params.RSAKeyParameters;
import org.bouncycastle.util.BigIntegers;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class X931Signer implements Signer {
    public static final int TRAILER_IMPLICIT = 188;
    public static final int TRAILER_RIPEMD128 = 13004;
    public static final int TRAILER_RIPEMD160 = 12748;
    public static final int TRAILER_SHA1 = 13260;
    public static final int TRAILER_SHA224 = 14540;
    public static final int TRAILER_SHA256 = 13516;
    public static final int TRAILER_SHA384 = 14028;
    public static final int TRAILER_SHA512 = 13772;
    public static final int TRAILER_WHIRLPOOL = 14284;
    private byte[] block;
    private AsymmetricBlockCipher cipher;
    private Digest digest;
    private RSAKeyParameters kParam;
    private int keyBits;
    private int trailer;

    public X931Signer(AsymmetricBlockCipher asymmetricBlockCipher, Digest digest) {
        this(asymmetricBlockCipher, digest, false);
    }

    public X931Signer(AsymmetricBlockCipher asymmetricBlockCipher, Digest digest, boolean z) {
        int iIntValue;
        this.cipher = asymmetricBlockCipher;
        this.digest = digest;
        if (z) {
            iIntValue = 188;
        } else {
            Integer trailer = ISOTrailers.getTrailer(digest);
            if (trailer == null) {
                throw new IllegalArgumentException("no valid trailer for digest: " + digest.getAlgorithmName());
            }
            iIntValue = trailer.intValue();
        }
        this.trailer = iIntValue;
    }

    private void clearBlock(byte[] bArr) {
        for (int i = 0; i != bArr.length; i++) {
            bArr[i] = 0;
        }
    }

    private void createSignatureBlock(int i) {
        int length;
        int digestSize = this.digest.getDigestSize();
        if (i == 188) {
            byte[] bArr = this.block;
            length = (bArr.length - digestSize) - 1;
            this.digest.doFinal(bArr, length);
            this.block[r2.length - 1] = -68;
        } else {
            byte[] bArr2 = this.block;
            length = (bArr2.length - digestSize) - 2;
            this.digest.doFinal(bArr2, length);
            byte[] bArr3 = this.block;
            bArr3[bArr3.length - 2] = (byte) (i >>> 8);
            bArr3[bArr3.length - 1] = (byte) i;
        }
        this.block[0] = 107;
        for (int i2 = length - 2; i2 != 0; i2--) {
            this.block[i2] = -69;
        }
        this.block[length - 1] = -70;
    }

    @Override // org.bouncycastle.crypto.Signer
    public byte[] generateSignature() throws CryptoException {
        createSignatureBlock(this.trailer);
        AsymmetricBlockCipher asymmetricBlockCipher = this.cipher;
        byte[] bArr = this.block;
        BigInteger bigInteger = new BigInteger(1, asymmetricBlockCipher.processBlock(bArr, 0, bArr.length));
        clearBlock(this.block);
        return BigIntegers.asUnsignedByteArray((this.kParam.getModulus().bitLength() + 7) / 8, bigInteger.min(this.kParam.getModulus().subtract(bigInteger)));
    }

    @Override // org.bouncycastle.crypto.Signer
    public void init(boolean z, CipherParameters cipherParameters) {
        RSAKeyParameters rSAKeyParameters = (RSAKeyParameters) cipherParameters;
        this.kParam = rSAKeyParameters;
        this.cipher.init(z, rSAKeyParameters);
        int iBitLength = this.kParam.getModulus().bitLength();
        this.keyBits = iBitLength;
        this.block = new byte[(iBitLength + 7) / 8];
        reset();
    }

    @Override // org.bouncycastle.crypto.Signer
    public void reset() {
        this.digest.reset();
    }

    @Override // org.bouncycastle.crypto.Signer
    public void update(byte b) {
        this.digest.update(b);
    }

    @Override // org.bouncycastle.crypto.Signer
    public void update(byte[] bArr, int i, int i2) {
        this.digest.update(bArr, i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001c A[PHI: r3
  0x001c: PHI (r3v2 java.math.BigInteger) = (r3v0 java.math.BigInteger), (r3v1 java.math.BigInteger) binds: [B:5:0x001a, B:13:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // org.bouncycastle.crypto.Signer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean verifySignature(byte[] r5) {
        /*
            r4 = this;
            r2 = 0
            org.bouncycastle.crypto.AsymmetricBlockCipher r1 = r4.cipher     // Catch: java.lang.Exception -> L4b
            int r0 = r5.length     // Catch: java.lang.Exception -> L4b
            byte[] r0 = r1.processBlock(r5, r2, r0)     // Catch: java.lang.Exception -> L4b
            r4.block = r0     // Catch: java.lang.Exception -> L4b
            java.math.BigInteger r3 = new java.math.BigInteger
            r1 = 1
            byte[] r0 = r4.block
            r3.<init>(r1, r0)
            int r0 = r3.intValue()
            r0 = r0 & 15
            r1 = 12
            if (r0 != r1) goto L4c
        L1c:
            int r0 = r4.trailer
            r4.createSignatureBlock(r0)
            byte[] r0 = r4.block
            int r0 = r0.length
            byte[] r3 = org.bouncycastle.util.BigIntegers.asUnsignedByteArray(r0, r3)
            byte[] r0 = r4.block
            boolean r2 = org.bouncycastle.util.Arrays.constantTimeAreEqual(r0, r3)
            int r1 = r4.trailer
            r0 = 15052(0x3acc, float:2.1092E-41)
            if (r1 != r0) goto L43
            if (r2 != 0) goto L43
            byte[] r2 = r4.block
            int r0 = r2.length
            int r1 = r0 + (-2)
            r0 = 64
            r2[r1] = r0
            boolean r2 = org.bouncycastle.util.Arrays.constantTimeAreEqual(r2, r3)
        L43:
            byte[] r0 = r4.block
            r4.clearBlock(r0)
            r4.clearBlock(r3)
        L4b:
            return r2
        L4c:
            org.bouncycastle.crypto.params.RSAKeyParameters r0 = r4.kParam
            java.math.BigInteger r0 = r0.getModulus()
            java.math.BigInteger r3 = r0.subtract(r3)
            int r0 = r3.intValue()
            r0 = r0 & 15
            if (r0 != r1) goto L4b
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.signers.X931Signer.verifySignature(byte[]):boolean");
    }
}
