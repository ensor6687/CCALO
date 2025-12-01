package org.bouncycastle.math.ec.rfc8032;

import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import org.bouncycastle.crypto.digests.SHA512Digest;
import org.bouncycastle.math.ec.rfc7748.X25519Field;
import org.bouncycastle.math.raw.Interleave;
import org.bouncycastle.math.raw.Nat;
import org.bouncycastle.math.raw.Nat256;
import org.bouncycastle.util.Arrays;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public abstract class Ed25519 {
    private static final int L0 = -50998291;
    private static final int L1 = 19280294;
    private static final int L2 = 127719000;
    private static final int L3 = -6428113;
    private static final int L4 = 5343;
    private static final long M28L = 268435455;
    private static final long M32L = 4294967295L;
    private static final int POINT_BYTES = 32;
    private static final int PRECOMP_BLOCKS = 8;
    private static final int PRECOMP_MASK = 7;
    private static final int PRECOMP_POINTS = 8;
    private static final int PRECOMP_SPACING = 8;
    private static final int PRECOMP_TEETH = 4;
    public static final int PUBLIC_KEY_SIZE = 32;
    private static final int SCALAR_BYTES = 32;
    private static final int SCALAR_INTS = 8;
    public static final int SECRET_KEY_SIZE = 32;
    public static final int SIGNATURE_SIZE = 64;
    private static final int WNAF_WIDTH_BASE = 7;
    private static final int[] P = {-19, -1, -1, -1, -1, -1, -1, Integer.MAX_VALUE};
    private static final int[] L = {1559614445, 1477600026, -1560830762, 350157278, 0, 0, 0, SQLiteDatabase.CREATE_IF_NECESSARY};
    private static final int[] B_x = {52811034, 25909283, 8072341, 50637101, 13785486, 30858332, 20483199, 20966410, 43936626, 4379245};
    private static final int[] B_y = {40265304, 26843545, 6710886, 53687091, 13421772, 40265318, 26843545, 6710886, 53687091, 13421772};
    private static final int[] C_d = {56195235, 47411844, 25868126, 40503822, 57364, 58321048, 30416477, 31930572, 57760639, 10749657};
    private static final int[] C_d2 = {45281625, 27714825, 18181821, 13898781, 114729, 49533232, 60832955, 30306712, 48412415, 4722099};
    private static final int[] C_d4 = {23454386, 55429651, 2809210, 27797563, 229458, 31957600, 54557047, 27058993, 29715967, 9444199};
    private static PointExt[] precompBaseTable = null;
    private static int[] precompBase = null;

    public static class PointExt {
        int[] t;
        int[] x;
        int[] y;
        int[] z;

        private PointExt() {
            this.x = X25519Field.create();
            this.y = X25519Field.create();
            this.z = X25519Field.create();
            this.t = X25519Field.create();
        }
    }

    public static class PointPrecomp {
        int[] xyd;
        int[] ymx_h;
        int[] ypx_h;

        private PointPrecomp() {
            this.ypx_h = X25519Field.create();
            this.ymx_h = X25519Field.create();
            this.xyd = X25519Field.create();
        }
    }

    private static byte[] calculateS(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        int[] iArr = new int[16];
        decodeScalar(bArr, 0, iArr);
        int[] iArr2 = new int[8];
        decodeScalar(bArr2, 0, iArr2);
        int[] iArr3 = new int[8];
        decodeScalar(bArr3, 0, iArr3);
        Nat256.mulAddTo(iArr2, iArr3, iArr);
        byte[] bArr4 = new byte[64];
        for (int i = 0; i < 16; i++) {
            encode32(iArr[i], bArr4, i * 4);
        }
        return reduceScalar(bArr4);
    }

    private static boolean checkPointVar(byte[] bArr) {
        int[] iArr = new int[8];
        decode32(bArr, 0, iArr, 0, 8);
        iArr[7] = iArr[7] & Integer.MAX_VALUE;
        return !Nat256.gte(iArr, P);
    }

    private static boolean checkScalarVar(byte[] bArr) {
        decodeScalar(bArr, 0, new int[8]);
        return !Nat256.gte(r1, L);
    }

    private static int decode24(byte[] bArr, int i) {
        return ((bArr[i + 2] & 255) << 16) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8);
    }

    private static int decode32(byte[] bArr, int i) {
        return (bArr[i + 3] << Ascii.CAN) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    private static void decode32(byte[] bArr, int i, int[] iArr, int i2, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            iArr[i2 + i4] = decode32(bArr, (i4 * 4) + i);
        }
    }

    private static boolean decodePointVar(byte[] bArr, int i, boolean z, PointExt pointExt) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i, i + 32);
        if (!checkPointVar(bArrCopyOfRange)) {
            return false;
        }
        byte b = bArrCopyOfRange[31];
        int i2 = (b & 128) >>> 7;
        bArrCopyOfRange[31] = (byte) (b & 127);
        X25519Field.decode(bArrCopyOfRange, 0, pointExt.y);
        int[] iArrCreate = X25519Field.create();
        int[] iArrCreate2 = X25519Field.create();
        X25519Field.sqr(pointExt.y, iArrCreate);
        X25519Field.mul(C_d, iArrCreate, iArrCreate2);
        X25519Field.subOne(iArrCreate);
        X25519Field.addOne(iArrCreate2);
        if (!X25519Field.sqrtRatioVar(iArrCreate, iArrCreate2, pointExt.x)) {
            return false;
        }
        X25519Field.normalize(pointExt.x);
        if (i2 == 1 && X25519Field.isZeroVar(pointExt.x)) {
            return false;
        }
        if (z ^ (i2 != (pointExt.x[0] & 1))) {
            X25519Field.negate(pointExt.x, pointExt.x);
        }
        pointExtendXY(pointExt);
        return true;
    }

    private static void decodeScalar(byte[] bArr, int i, int[] iArr) {
        decode32(bArr, i, iArr, 0, 8);
    }

    private static void encode24(int i, byte[] bArr, int i2) {
        bArr[i2] = (byte) i;
        bArr[i2 + 1] = (byte) (i >>> 8);
        bArr[i2 + 2] = (byte) (i >>> 16);
    }

    private static void encode32(int i, byte[] bArr, int i2) {
        bArr[i2] = (byte) i;
        bArr[i2 + 1] = (byte) (i >>> 8);
        bArr[i2 + 2] = (byte) (i >>> 16);
        bArr[i2 + 3] = (byte) (i >>> 24);
    }

    private static void encode56(long j, byte[] bArr, int i) {
        encode32((int) j, bArr, i);
        encode24((int) (j >>> 32), bArr, i + 4);
    }

    private static void encodePoint(PointExt pointExt, byte[] bArr, int i) {
        int[] iArrCreate = X25519Field.create();
        int[] iArrCreate2 = X25519Field.create();
        X25519Field.inv(pointExt.z, iArrCreate2);
        X25519Field.mul(pointExt.x, iArrCreate2, iArrCreate);
        X25519Field.mul(pointExt.y, iArrCreate2, iArrCreate2);
        X25519Field.normalize(iArrCreate);
        X25519Field.normalize(iArrCreate2);
        X25519Field.encode(iArrCreate2, bArr, i);
        int i2 = i + 31;
        bArr[i2] = (byte) (bArr[i2] | ((iArrCreate[0] & 1) << 7));
    }

    public static void generatePublicKey(byte[] bArr, int i, byte[] bArr2, int i2) {
        SHA512Digest sHA512Digest = new SHA512Digest();
        byte[] bArr3 = new byte[sHA512Digest.getDigestSize()];
        sHA512Digest.update(bArr, i, 32);
        sHA512Digest.doFinal(bArr3, 0);
        byte[] bArr4 = new byte[32];
        pruneScalar(bArr3, 0, bArr4);
        scalarMultBaseEncoded(bArr4, bArr2, i2);
    }

    private static byte[] getWNAF(int[] iArr, int i) {
        int[] iArr2 = new int[16];
        int i2 = 0;
        int i3 = 8;
        int i4 = 16;
        int i5 = 0;
        while (true) {
            i3--;
            if (i3 < 0) {
                break;
            }
            int i6 = iArr[i3];
            iArr2[i4 - 1] = (i5 << 16) | (i6 >>> 16);
            i4 -= 2;
            iArr2[i4] = i6;
            i5 = i6;
        }
        byte[] bArr = new byte[256];
        int i7 = 1 << i;
        int i8 = i7 - 1;
        int i9 = i7 >>> 1;
        int i10 = 0;
        int i11 = 0;
        while (i2 < 16) {
            int i12 = iArr2[i2];
            while (i10 < 16) {
                int i13 = i12 >>> i10;
                if ((i13 & 1) == i11) {
                    i10++;
                } else {
                    int i14 = (i13 & i8) + i11;
                    int i15 = i14 & i9;
                    int i16 = i14 - (i15 << 1);
                    i11 = i15 >>> (i - 1);
                    bArr[(i2 << 4) + i10] = (byte) i16;
                    i10 += i;
                }
            }
            i2++;
            i10 -= 16;
        }
        return bArr;
    }

    private static void implSign(SHA512Digest sHA512Digest, byte[] bArr, byte[] bArr2, byte[] bArr3, int i, byte[] bArr4, int i2, int i3, byte[] bArr5, int i4) {
        sHA512Digest.update(bArr, 32, 32);
        sHA512Digest.update(bArr4, i2, i3);
        sHA512Digest.doFinal(bArr, 0);
        byte[] bArrReduceScalar = reduceScalar(bArr);
        byte[] bArr6 = new byte[32];
        scalarMultBaseEncoded(bArrReduceScalar, bArr6, 0);
        sHA512Digest.update(bArr6, 0, 32);
        sHA512Digest.update(bArr3, 0, 32);
        sHA512Digest.update(bArr4, i2, i3);
        sHA512Digest.doFinal(bArr, 0);
        byte[] bArrCalculateS = calculateS(bArrReduceScalar, reduceScalar(bArr), bArr2);
        System.arraycopy(bArr6, 0, bArr5, i4, 32);
        System.arraycopy(bArrCalculateS, 0, bArr5, i4 + 32, 32);
    }

    private static void pointAddPrecomp(PointPrecomp pointPrecomp, PointExt pointExt) {
        int[] iArrCreate = X25519Field.create();
        int[] iArrCreate2 = X25519Field.create();
        int[] iArrCreate3 = X25519Field.create();
        int[] iArrCreate4 = X25519Field.create();
        int[] iArrCreate5 = X25519Field.create();
        int[] iArrCreate6 = X25519Field.create();
        int[] iArrCreate7 = X25519Field.create();
        X25519Field.apm(pointExt.y, pointExt.x, iArrCreate2, iArrCreate);
        X25519Field.mul(iArrCreate, pointPrecomp.ymx_h, iArrCreate);
        X25519Field.mul(iArrCreate2, pointPrecomp.ypx_h, iArrCreate2);
        X25519Field.mul(pointExt.t, pointPrecomp.xyd, iArrCreate3);
        X25519Field.apm(iArrCreate2, iArrCreate, iArrCreate7, iArrCreate4);
        X25519Field.apm(pointExt.z, iArrCreate3, iArrCreate6, iArrCreate5);
        X25519Field.carry(iArrCreate6);
        X25519Field.mul(iArrCreate4, iArrCreate5, pointExt.x);
        X25519Field.mul(iArrCreate6, iArrCreate7, pointExt.y);
        X25519Field.mul(iArrCreate5, iArrCreate6, pointExt.z);
        X25519Field.mul(iArrCreate4, iArrCreate7, pointExt.t);
    }

    private static void pointAddVar(boolean z, PointExt pointExt, PointExt pointExt2) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        int[] iArrCreate = X25519Field.create();
        int[] iArrCreate2 = X25519Field.create();
        int[] iArrCreate3 = X25519Field.create();
        int[] iArrCreate4 = X25519Field.create();
        int[] iArrCreate5 = X25519Field.create();
        int[] iArrCreate6 = X25519Field.create();
        int[] iArrCreate7 = X25519Field.create();
        int[] iArrCreate8 = X25519Field.create();
        if (z) {
            iArr2 = iArrCreate3;
            iArr = iArrCreate4;
            iArr4 = iArrCreate6;
            iArr3 = iArrCreate7;
        } else {
            iArr = iArrCreate3;
            iArr2 = iArrCreate4;
            iArr3 = iArrCreate6;
            iArr4 = iArrCreate7;
        }
        X25519Field.apm(pointExt2.y, pointExt2.x, iArrCreate2, iArrCreate);
        X25519Field.apm(pointExt.y, pointExt.x, iArr2, iArr);
        X25519Field.mul(iArrCreate, iArrCreate3, iArrCreate);
        X25519Field.mul(iArrCreate2, iArrCreate4, iArrCreate2);
        X25519Field.mul(pointExt2.t, pointExt.t, iArrCreate3);
        X25519Field.mul(iArrCreate3, C_d2, iArrCreate3);
        X25519Field.mul(pointExt2.z, pointExt.z, iArrCreate4);
        X25519Field.add(iArrCreate4, iArrCreate4, iArrCreate4);
        X25519Field.apm(iArrCreate2, iArrCreate, iArrCreate8, iArrCreate5);
        X25519Field.apm(iArrCreate4, iArrCreate3, iArr4, iArr3);
        X25519Field.carry(iArr4);
        X25519Field.mul(iArrCreate5, iArrCreate6, pointExt2.x);
        X25519Field.mul(iArrCreate7, iArrCreate8, pointExt2.y);
        X25519Field.mul(iArrCreate6, iArrCreate7, pointExt2.z);
        X25519Field.mul(iArrCreate5, iArrCreate8, pointExt2.t);
    }

    private static PointExt pointCopy(PointExt pointExt) {
        PointExt pointExt2 = new PointExt();
        X25519Field.copy(pointExt.x, 0, pointExt2.x, 0);
        X25519Field.copy(pointExt.y, 0, pointExt2.y, 0);
        X25519Field.copy(pointExt.z, 0, pointExt2.z, 0);
        X25519Field.copy(pointExt.t, 0, pointExt2.t, 0);
        return pointExt2;
    }

    private static void pointDouble(PointExt pointExt) {
        int[] iArrCreate = X25519Field.create();
        int[] iArrCreate2 = X25519Field.create();
        int[] iArrCreate3 = X25519Field.create();
        int[] iArrCreate4 = X25519Field.create();
        int[] iArrCreate5 = X25519Field.create();
        int[] iArrCreate6 = X25519Field.create();
        int[] iArrCreate7 = X25519Field.create();
        X25519Field.sqr(pointExt.x, iArrCreate);
        X25519Field.sqr(pointExt.y, iArrCreate2);
        X25519Field.sqr(pointExt.z, iArrCreate3);
        X25519Field.add(iArrCreate3, iArrCreate3, iArrCreate3);
        X25519Field.apm(iArrCreate, iArrCreate2, iArrCreate7, iArrCreate6);
        X25519Field.add(pointExt.x, pointExt.y, iArrCreate4);
        X25519Field.sqr(iArrCreate4, iArrCreate4);
        X25519Field.sub(iArrCreate7, iArrCreate4, iArrCreate4);
        X25519Field.add(iArrCreate3, iArrCreate6, iArrCreate5);
        X25519Field.carry(iArrCreate5);
        X25519Field.mul(iArrCreate4, iArrCreate5, pointExt.x);
        X25519Field.mul(iArrCreate6, iArrCreate7, pointExt.y);
        X25519Field.mul(iArrCreate5, iArrCreate6, pointExt.z);
        X25519Field.mul(iArrCreate4, iArrCreate7, pointExt.t);
    }

    private static void pointExtendXY(PointExt pointExt) {
        X25519Field.one(pointExt.z);
        X25519Field.mul(pointExt.x, pointExt.y, pointExt.t);
    }

    private static void pointLookup(int i, int i2, PointPrecomp pointPrecomp) {
        int i3 = i * 240;
        for (int i4 = 0; i4 < 8; i4++) {
            int i5 = ((i4 ^ i2) - 1) >> 31;
            Nat.cmov(10, i5, precompBase, i3, pointPrecomp.ypx_h, 0);
            Nat.cmov(10, i5, precompBase, i3 + 10, pointPrecomp.ymx_h, 0);
            Nat.cmov(10, i5, precompBase, i3 + 20, pointPrecomp.xyd, 0);
            i3 += 30;
        }
    }

    private static PointExt[] pointPrecompVar(PointExt pointExt, int i) {
        PointExt pointExtPointCopy = pointCopy(pointExt);
        pointDouble(pointExtPointCopy);
        PointExt[] pointExtArr = new PointExt[i];
        pointExtArr[0] = pointCopy(pointExt);
        for (int i2 = 1; i2 < i; i2++) {
            PointExt pointExtPointCopy2 = pointCopy(pointExtArr[i2 - 1]);
            pointExtArr[i2] = pointExtPointCopy2;
            pointAddVar(false, pointExtPointCopy, pointExtPointCopy2);
        }
        return pointExtArr;
    }

    private static void pointSetNeutral(PointExt pointExt) {
        X25519Field.zero(pointExt.x);
        X25519Field.one(pointExt.y);
        X25519Field.one(pointExt.z);
        X25519Field.zero(pointExt.t);
    }

    public static synchronized void precompute() {
        if (precompBase != null) {
            return;
        }
        PointExt pointExt = new PointExt();
        X25519Field.copy(B_x, 0, pointExt.x, 0);
        X25519Field.copy(B_y, 0, pointExt.y, 0);
        pointExtendXY(pointExt);
        precompBaseTable = pointPrecompVar(pointExt, 32);
        precompBase = new int[1920];
        int i = 0;
        for (int i2 = 0; i2 < 8; i2++) {
            PointExt[] pointExtArr = new PointExt[4];
            PointExt pointExt2 = new PointExt();
            pointSetNeutral(pointExt2);
            int i3 = 0;
            while (true) {
                if (i3 >= 4) {
                    break;
                }
                pointAddVar(true, pointExt, pointExt2);
                pointDouble(pointExt);
                pointExtArr[i3] = pointCopy(pointExt);
                for (int i4 = 1; i4 < 8; i4++) {
                    pointDouble(pointExt);
                }
                i3++;
            }
            PointExt[] pointExtArr2 = new PointExt[8];
            pointExtArr2[0] = pointExt2;
            int i5 = 1;
            for (int i6 = 0; i6 < 3; i6++) {
                int i7 = 1 << i6;
                for (int i8 = 0; i8 < i7; i8++) {
                    PointExt pointExtPointCopy = pointCopy(pointExtArr2[i5 - i7]);
                    pointExtArr2[i5] = pointExtPointCopy;
                    i5++;
                    pointAddVar(false, pointExtArr[i6], pointExtPointCopy);
                }
            }
            for (int i9 = 0; i9 < 8; i9++) {
                PointExt pointExt3 = pointExtArr2[i9];
                int[] iArrCreate = X25519Field.create();
                int[] iArrCreate2 = X25519Field.create();
                X25519Field.add(pointExt3.z, pointExt3.z, iArrCreate);
                X25519Field.inv(iArrCreate, iArrCreate2);
                X25519Field.mul(pointExt3.x, iArrCreate2, iArrCreate);
                X25519Field.mul(pointExt3.y, iArrCreate2, iArrCreate2);
                PointPrecomp pointPrecomp = new PointPrecomp();
                X25519Field.apm(iArrCreate2, iArrCreate, pointPrecomp.ypx_h, pointPrecomp.ymx_h);
                X25519Field.mul(iArrCreate, iArrCreate2, pointPrecomp.xyd);
                X25519Field.mul(pointPrecomp.xyd, C_d4, pointPrecomp.xyd);
                X25519Field.normalize(pointPrecomp.ypx_h);
                X25519Field.normalize(pointPrecomp.ymx_h);
                X25519Field.copy(pointPrecomp.ypx_h, 0, precompBase, i);
                X25519Field.copy(pointPrecomp.ymx_h, 0, precompBase, i + 10);
                X25519Field.copy(pointPrecomp.xyd, 0, precompBase, i + 20);
                i += 30;
            }
        }
    }

    private static void pruneScalar(byte[] bArr, int i, byte[] bArr2) {
        System.arraycopy(bArr, i, bArr2, 0, 32);
        bArr2[0] = (byte) (bArr2[0] & 248);
        byte b = (byte) (bArr2[31] & 127);
        bArr2[31] = b;
        bArr2[31] = (byte) (b | SignedBytes.MAX_POWER_OF_TWO);
    }

    private static byte[] reduceScalar(byte[] bArr) {
        long jDecode32 = decode32(bArr, 49);
        long jDecode322 = decode32(bArr, 56);
        long j = bArr[63] & 255;
        long jDecode24 = ((decode24(bArr, 60) << 4) & 4294967295L) + ((jDecode322 & 4294967295L) >> 28);
        long j2 = jDecode322 & M28L;
        long jDecode323 = ((decode32(bArr, 42) & 4294967295L) - (j * (-6428113))) - (jDecode24 * 5343);
        long jDecode242 = ((((decode24(bArr, 39) << 4) & 4294967295L) - (j * 127719000)) - (jDecode24 * (-6428113))) - (j2 * 5343);
        long jDecode243 = ((decode24(bArr, 53) << 4) & 4294967295L) + ((jDecode32 & 4294967295L) >> 28);
        long j3 = jDecode32 & M28L;
        long jDecode324 = ((((decode32(bArr, 35) & 4294967295L) - (j * 19280294)) - (jDecode24 * 127719000)) - (j2 * (-6428113))) - (jDecode243 * 5343);
        long jDecode244 = ((((((decode24(bArr, 32) << 4) & 4294967295L) - (j * (-50998291))) - (jDecode24 * 19280294)) - (j2 * 127719000)) - (jDecode243 * (-6428113))) - (j3 * 5343);
        long jDecode245 = (((decode24(bArr, 46) << 4) & 4294967295L) - (j * 5343)) + (jDecode323 >> 28);
        long j4 = (jDecode323 & M28L) + (jDecode242 >> 28);
        long jDecode325 = ((((decode32(bArr, 21) & 4294967295L) - (jDecode243 * (-50998291))) - (j3 * 19280294)) - (jDecode245 * 127719000)) - (j4 * (-6428113));
        long jDecode246 = ((((((decode24(bArr, 25) << 4) & 4294967295L) - (j2 * (-50998291))) - (jDecode243 * 19280294)) - (j3 * 127719000)) - (jDecode245 * (-6428113))) - (j4 * 5343);
        long j5 = (jDecode242 & M28L) + (jDecode324 >> 28);
        long j6 = (jDecode324 & M28L) + (jDecode244 >> 28);
        long j7 = jDecode244 & M28L;
        long jDecode326 = ((((((decode32(bArr, 28) & 4294967295L) - (jDecode24 * (-50998291))) - (j2 * 19280294)) - (jDecode243 * 127719000)) - (j3 * (-6428113))) - (jDecode245 * 5343)) + (jDecode246 >> 28);
        long j8 = jDecode246 & M28L;
        long j9 = j7 + (jDecode326 >> 28);
        long j10 = jDecode326 & M28L;
        long j11 = j10 >>> 27;
        long j12 = j9 + j11;
        long jDecode327 = (decode32(bArr, 0) & 4294967295L) - (j12 * (-50998291));
        long jDecode247 = ((((decode24(bArr, 4) << 4) & 4294967295L) - (j6 * (-50998291))) - (j12 * 19280294)) + (jDecode327 >> 28);
        long j13 = jDecode327 & M28L;
        long jDecode328 = ((((decode32(bArr, 7) & 4294967295L) - (j5 * (-50998291))) - (j6 * 19280294)) - (j12 * 127719000)) + (jDecode247 >> 28);
        long j14 = jDecode247 & M28L;
        long jDecode248 = ((((((decode24(bArr, 11) << 4) & 4294967295L) - (j4 * (-50998291))) - (j5 * 19280294)) - (j6 * 127719000)) - (j12 * (-6428113))) + (jDecode328 >> 28);
        long j15 = jDecode328 & M28L;
        long jDecode329 = ((((((decode32(bArr, 14) & 4294967295L) - (jDecode245 * (-50998291))) - (j4 * 19280294)) - (j5 * 127719000)) - (j6 * (-6428113))) - (j12 * 5343)) + (jDecode248 >> 28);
        long j16 = jDecode248 & M28L;
        long jDecode249 = (((((((decode24(bArr, 18) << 4) & 4294967295L) - (j3 * (-50998291))) - (jDecode245 * 19280294)) - (j4 * 127719000)) - (j5 * (-6428113))) - (j6 * 5343)) + (jDecode329 >> 28);
        long j17 = jDecode329 & M28L;
        long j18 = (jDecode325 - (j5 * 5343)) + (jDecode249 >> 28);
        long j19 = jDecode249 & M28L;
        long j20 = j8 + (j18 >> 28);
        long j21 = j18 & M28L;
        long j22 = j10 + (j20 >> 28);
        long j23 = j20 & M28L;
        long j24 = j22 >> 28;
        long j25 = j22 & M28L;
        long j26 = j24 - j11;
        long j27 = j13 + (j26 & (-50998291));
        long j28 = j14 + (j26 & 19280294) + (j27 >> 28);
        long j29 = j27 & M28L;
        long j30 = j15 + (j26 & 127719000) + (j28 >> 28);
        long j31 = j28 & M28L;
        long j32 = j16 + (j26 & (-6428113)) + (j30 >> 28);
        long j33 = j30 & M28L;
        long j34 = j17 + (j26 & 5343) + (j32 >> 28);
        long j35 = j32 & M28L;
        long j36 = j19 + (j34 >> 28);
        long j37 = j34 & M28L;
        long j38 = j21 + (j36 >> 28);
        long j39 = j36 & M28L;
        long j40 = j23 + (j38 >> 28);
        long j41 = j38 & M28L;
        long j42 = j25 + (j40 >> 28);
        long j43 = j40 & M28L;
        byte[] bArr2 = new byte[32];
        encode56(j29 | (j31 << 28), bArr2, 0);
        encode56((j35 << 28) | j33, bArr2, 7);
        encode56(j37 | (j39 << 28), bArr2, 14);
        encode56(j41 | (j43 << 28), bArr2, 21);
        encode32((int) j42, bArr2, 28);
        return bArr2;
    }

    private static void scalarMultBase(byte[] bArr, PointExt pointExt) {
        precompute();
        pointSetNeutral(pointExt);
        int[] iArr = new int[8];
        decodeScalar(bArr, 0, iArr);
        Nat.cadd(8, (~iArr[0]) & 1, iArr, L, iArr);
        Nat.shiftDownBit(8, iArr, 1);
        for (int i = 0; i < 8; i++) {
            iArr[i] = Interleave.shuffle2(iArr[i]);
        }
        PointPrecomp pointPrecomp = new PointPrecomp();
        int i2 = 28;
        while (true) {
            for (int i3 = 0; i3 < 8; i3++) {
                int i4 = iArr[i3] >>> i2;
                int i5 = (i4 >>> 3) & 1;
                pointLookup(i3, (i4 ^ (-i5)) & 7, pointPrecomp);
                X25519Field.cswap(i5, pointPrecomp.ypx_h, pointPrecomp.ymx_h);
                X25519Field.cnegate(i5, pointPrecomp.xyd);
                pointAddPrecomp(pointPrecomp, pointExt);
            }
            i2 -= 4;
            if (i2 < 0) {
                return;
            } else {
                pointDouble(pointExt);
            }
        }
    }

    private static void scalarMultBaseEncoded(byte[] bArr, byte[] bArr2, int i) {
        PointExt pointExt = new PointExt();
        scalarMultBase(bArr, pointExt);
        encodePoint(pointExt, bArr2, i);
    }

    private static void scalarMultStraussVar(int[] iArr, int[] iArr2, PointExt pointExt, PointExt pointExt2) {
        precompute();
        byte[] wnaf = getWNAF(iArr, 7);
        byte[] wnaf2 = getWNAF(iArr2, 5);
        PointExt[] pointExtArrPointPrecompVar = pointPrecompVar(pointExt, 8);
        pointSetNeutral(pointExt2);
        int i = 255;
        while (i > 0 && (wnaf[i] | wnaf2[i]) == 0) {
            i--;
        }
        while (true) {
            byte b = wnaf[i];
            if (b != 0) {
                int i2 = b >> Ascii.US;
                pointAddVar(i2 != 0, precompBaseTable[(b ^ i2) >>> 1], pointExt2);
            }
            byte b2 = wnaf2[i];
            if (b2 != 0) {
                int i3 = b2 >> Ascii.US;
                pointAddVar(i3 != 0, pointExtArrPointPrecompVar[(b2 ^ i3) >>> 1], pointExt2);
            }
            i--;
            if (i < 0) {
                return;
            } else {
                pointDouble(pointExt2);
            }
        }
    }

    public static void sign(byte[] bArr, int i, byte[] bArr2, int i2, int i3, byte[] bArr3, int i4) {
        SHA512Digest sHA512Digest = new SHA512Digest();
        byte[] bArr4 = new byte[sHA512Digest.getDigestSize()];
        sHA512Digest.update(bArr, i, 32);
        sHA512Digest.doFinal(bArr4, 0);
        byte[] bArr5 = new byte[32];
        pruneScalar(bArr4, 0, bArr5);
        byte[] bArr6 = new byte[32];
        scalarMultBaseEncoded(bArr5, bArr6, 0);
        implSign(sHA512Digest, bArr4, bArr5, bArr6, 0, bArr2, i2, i3, bArr3, i4);
    }

    public static void sign(byte[] bArr, int i, byte[] bArr2, int i2, byte[] bArr3, int i3, int i4, byte[] bArr4, int i5) {
        SHA512Digest sHA512Digest = new SHA512Digest();
        byte[] bArr5 = new byte[sHA512Digest.getDigestSize()];
        sHA512Digest.update(bArr, i, 32);
        sHA512Digest.doFinal(bArr5, 0);
        byte[] bArr6 = new byte[32];
        pruneScalar(bArr5, 0, bArr6);
        implSign(sHA512Digest, bArr5, bArr6, bArr2, i2, bArr3, i3, i4, bArr4, i5);
    }

    public static boolean verify(byte[] bArr, int i, byte[] bArr2, int i2, byte[] bArr3, int i3, int i4) {
        int i5 = i + 32;
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i, i5);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, i5, i + 64);
        if (!checkPointVar(bArrCopyOfRange) || !checkScalarVar(bArrCopyOfRange2)) {
            return false;
        }
        PointExt pointExt = new PointExt();
        if (!decodePointVar(bArr2, i2, true, pointExt)) {
            return false;
        }
        SHA512Digest sHA512Digest = new SHA512Digest();
        byte[] bArr4 = new byte[sHA512Digest.getDigestSize()];
        sHA512Digest.update(bArrCopyOfRange, 0, 32);
        sHA512Digest.update(bArr2, i2, 32);
        sHA512Digest.update(bArr3, i3, i4);
        sHA512Digest.doFinal(bArr4, 0);
        byte[] bArrReduceScalar = reduceScalar(bArr4);
        int[] iArr = new int[8];
        decodeScalar(bArrCopyOfRange2, 0, iArr);
        int[] iArr2 = new int[8];
        decodeScalar(bArrReduceScalar, 0, iArr2);
        PointExt pointExt2 = new PointExt();
        scalarMultStraussVar(iArr, iArr2, pointExt, pointExt2);
        byte[] bArr5 = new byte[32];
        encodePoint(pointExt2, bArr5, 0);
        return Arrays.areEqual(bArr5, bArrCopyOfRange);
    }
}
