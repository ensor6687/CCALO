package org.bouncycastle.math.ec.rfc8032;

import com.google.common.base.Ascii;
import com.nimbusds.jose.jwk.gen.OctetSequenceKeyGenerator;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import org.bouncycastle.crypto.digests.SHAKEDigest;
import org.bouncycastle.math.ec.rfc7748.X448Field;
import org.bouncycastle.math.raw.Nat;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Strings;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public abstract class Ed448 {
    private static final int C_d = -39081;
    private static final int L4_0 = 43969588;
    private static final int L4_1 = 30366549;
    private static final int L4_2 = 163752818;
    private static final int L4_3 = 258169998;
    private static final int L4_4 = 96434764;
    private static final int L4_5 = 227822194;
    private static final int L4_6 = 149865618;
    private static final int L4_7 = 550336261;
    private static final int L_0 = 78101261;
    private static final int L_1 = 141809365;
    private static final int L_2 = 175155932;
    private static final int L_3 = 64542499;
    private static final int L_4 = 158326419;
    private static final int L_5 = 191173276;
    private static final int L_6 = 104575268;
    private static final int L_7 = 137584065;
    private static final long M26L = 67108863;
    private static final long M28L = 268435455;
    private static final long M32L = 4294967295L;
    private static final int POINT_BYTES = 57;
    private static final int PRECOMP_BLOCKS = 5;
    private static final int PRECOMP_MASK = 15;
    private static final int PRECOMP_POINTS = 16;
    private static final int PRECOMP_SPACING = 18;
    private static final int PRECOMP_TEETH = 5;
    public static final int PUBLIC_KEY_SIZE = 57;
    private static final int SCALAR_BYTES = 57;
    private static final int SCALAR_INTS = 14;
    public static final int SECRET_KEY_SIZE = 57;
    public static final int SIGNATURE_SIZE = 114;
    private static final int WNAF_WIDTH_BASE = 7;
    private static final byte[] DOM4_PREFIX = Strings.toByteArray("SigEd448");
    private static final int[] P = {-1, -1, -1, -1, -1, -1, -1, -2, -1, -1, -1, -1, -1, -1};
    private static final int[] L = {-1420278541, 595116690, -1916432555, 560775794, -1361693040, -1001465015, 2093622249, -1, -1, -1, -1, -1, -1, LockFreeTaskQueueCore.MAX_CAPACITY_MASK};
    private static final int[] B_x = {118276190, 40534716, 9670182, 135141552, 85017403, 259173222, 68333082, 171784774, 174973732, 15824510, 73756743, 57518561, 94773951, 248652241, 107736333, 82941708};
    private static final int[] B_y = {36764180, 8885695, 130592152, 20104429, 163904957, 30304195, 121295871, 5901357, 125344798, 171541512, 175338348, 209069246, 3626697, 38307682, 24032956, 110359655};
    private static PointExt[] precompBaseTable = null;
    private static int[] precompBase = null;

    public static class PointExt {
        int[] x;
        int[] y;
        int[] z;

        private PointExt() {
            this.x = X448Field.create();
            this.y = X448Field.create();
            this.z = X448Field.create();
        }
    }

    public static class PointPrecomp {
        int[] x;
        int[] y;

        private PointPrecomp() {
            this.x = X448Field.create();
            this.y = X448Field.create();
        }
    }

    private static byte[] calculateS(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        int[] iArr = new int[28];
        decodeScalar(bArr, 0, iArr);
        int[] iArr2 = new int[14];
        decodeScalar(bArr2, 0, iArr2);
        int[] iArr3 = new int[14];
        decodeScalar(bArr3, 0, iArr3);
        Nat.mulAddTo(14, iArr2, iArr3, iArr);
        byte[] bArr4 = new byte[SIGNATURE_SIZE];
        for (int i = 0; i < 28; i++) {
            encode32(iArr[i], bArr4, i * 4);
        }
        return reduceScalar(bArr4);
    }

    private static boolean checkContextVar(byte[] bArr) {
        return bArr != null && bArr.length < 256;
    }

    private static boolean checkPointVar(byte[] bArr) {
        if ((bArr[56] & 127) != 0) {
            return false;
        }
        decode32(bArr, 0, new int[14], 0, 14);
        return !Nat.gte(14, r1, P);
    }

    private static boolean checkScalarVar(byte[] bArr) {
        if (bArr[56] != 0) {
            return false;
        }
        decodeScalar(bArr, 0, new int[14]);
        return !Nat.gte(14, r1, L);
    }

    private static int decode16(byte[] bArr, int i) {
        return ((bArr[i + 1] & 255) << 8) | (bArr[i] & 255);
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
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i, i + 57);
        if (!checkPointVar(bArrCopyOfRange)) {
            return false;
        }
        byte b = bArrCopyOfRange[56];
        int i2 = (b & 128) >>> 7;
        bArrCopyOfRange[56] = (byte) (b & 127);
        X448Field.decode(bArrCopyOfRange, 0, pointExt.y);
        int[] iArrCreate = X448Field.create();
        int[] iArrCreate2 = X448Field.create();
        X448Field.sqr(pointExt.y, iArrCreate);
        X448Field.mul(iArrCreate, 39081, iArrCreate2);
        X448Field.negate(iArrCreate, iArrCreate);
        X448Field.addOne(iArrCreate);
        X448Field.addOne(iArrCreate2);
        if (!X448Field.sqrtRatioVar(iArrCreate, iArrCreate2, pointExt.x)) {
            return false;
        }
        X448Field.normalize(pointExt.x);
        if (i2 == 1 && X448Field.isZeroVar(pointExt.x)) {
            return false;
        }
        if (z ^ (i2 != (pointExt.x[0] & 1))) {
            X448Field.negate(pointExt.x, pointExt.x);
        }
        pointExtendXY(pointExt);
        return true;
    }

    private static void decodeScalar(byte[] bArr, int i, int[] iArr) {
        decode32(bArr, i, iArr, 0, 14);
    }

    private static void dom4(SHAKEDigest sHAKEDigest, byte b, byte[] bArr) {
        byte[] bArr2 = DOM4_PREFIX;
        sHAKEDigest.update(bArr2, 0, bArr2.length);
        sHAKEDigest.update(b);
        sHAKEDigest.update((byte) bArr.length);
        sHAKEDigest.update(bArr, 0, bArr.length);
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
        int[] iArrCreate = X448Field.create();
        int[] iArrCreate2 = X448Field.create();
        X448Field.inv(pointExt.z, iArrCreate2);
        X448Field.mul(pointExt.x, iArrCreate2, iArrCreate);
        X448Field.mul(pointExt.y, iArrCreate2, iArrCreate2);
        X448Field.normalize(iArrCreate);
        X448Field.normalize(iArrCreate2);
        X448Field.encode(iArrCreate2, bArr, i);
        bArr[i + 56] = (byte) ((iArrCreate[0] & 1) << 7);
    }

    public static void generatePublicKey(byte[] bArr, int i, byte[] bArr2, int i2) {
        SHAKEDigest sHAKEDigest = new SHAKEDigest(256);
        byte[] bArr3 = new byte[SIGNATURE_SIZE];
        sHAKEDigest.update(bArr, i, 57);
        sHAKEDigest.doFinal(bArr3, 0, SIGNATURE_SIZE);
        byte[] bArr4 = new byte[57];
        pruneScalar(bArr3, 0, bArr4);
        scalarMultBaseEncodedVar(bArr4, bArr2, i2);
    }

    private static byte[] getWNAF(int[] iArr, int i) {
        int[] iArr2 = new int[28];
        int i2 = 0;
        int i3 = 14;
        int i4 = 28;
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
        byte[] bArr = new byte[448];
        int i7 = 1 << i;
        int i8 = i7 - 1;
        int i9 = i7 >>> 1;
        int i10 = 0;
        int i11 = 0;
        while (i2 < 28) {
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

    private static void implSignVar(SHAKEDigest sHAKEDigest, byte[] bArr, byte[] bArr2, byte[] bArr3, int i, byte[] bArr4, byte[] bArr5, int i2, int i3, byte[] bArr6, int i4) {
        dom4(sHAKEDigest, (byte) 0, bArr4);
        sHAKEDigest.update(bArr, 57, 57);
        sHAKEDigest.update(bArr5, i2, i3);
        sHAKEDigest.doFinal(bArr, 0, bArr.length);
        byte[] bArrReduceScalar = reduceScalar(bArr);
        byte[] bArr7 = new byte[57];
        scalarMultBaseEncodedVar(bArrReduceScalar, bArr7, 0);
        dom4(sHAKEDigest, (byte) 0, bArr4);
        sHAKEDigest.update(bArr7, 0, 57);
        sHAKEDigest.update(bArr3, i, 57);
        sHAKEDigest.update(bArr5, i2, i3);
        sHAKEDigest.doFinal(bArr, 0, bArr.length);
        byte[] bArrCalculateS = calculateS(bArrReduceScalar, reduceScalar(bArr), bArr2);
        System.arraycopy(bArr7, 0, bArr6, i4, 57);
        System.arraycopy(bArrCalculateS, 0, bArr6, i4 + 57, 57);
    }

    private static void pointAddPrecomp(PointPrecomp pointPrecomp, PointExt pointExt) {
        int[] iArrCreate = X448Field.create();
        int[] iArrCreate2 = X448Field.create();
        int[] iArrCreate3 = X448Field.create();
        int[] iArrCreate4 = X448Field.create();
        int[] iArrCreate5 = X448Field.create();
        int[] iArrCreate6 = X448Field.create();
        int[] iArrCreate7 = X448Field.create();
        X448Field.sqr(pointExt.z, iArrCreate);
        X448Field.mul(pointPrecomp.x, pointExt.x, iArrCreate2);
        X448Field.mul(pointPrecomp.y, pointExt.y, iArrCreate3);
        X448Field.mul(iArrCreate2, iArrCreate3, iArrCreate4);
        X448Field.mul(iArrCreate4, 39081, iArrCreate4);
        X448Field.add(iArrCreate, iArrCreate4, iArrCreate5);
        X448Field.sub(iArrCreate, iArrCreate4, iArrCreate6);
        X448Field.add(pointPrecomp.x, pointPrecomp.y, iArrCreate);
        X448Field.add(pointExt.x, pointExt.y, iArrCreate4);
        X448Field.mul(iArrCreate, iArrCreate4, iArrCreate7);
        X448Field.add(iArrCreate3, iArrCreate2, iArrCreate);
        X448Field.sub(iArrCreate3, iArrCreate2, iArrCreate4);
        X448Field.carry(iArrCreate);
        X448Field.sub(iArrCreate7, iArrCreate, iArrCreate7);
        X448Field.mul(iArrCreate7, pointExt.z, iArrCreate7);
        X448Field.mul(iArrCreate4, pointExt.z, iArrCreate4);
        X448Field.mul(iArrCreate5, iArrCreate7, pointExt.x);
        X448Field.mul(iArrCreate4, iArrCreate6, pointExt.y);
        X448Field.mul(iArrCreate5, iArrCreate6, pointExt.z);
    }

    private static void pointAddVar(boolean z, PointExt pointExt, PointExt pointExt2) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        int[] iArrCreate = X448Field.create();
        int[] iArrCreate2 = X448Field.create();
        int[] iArrCreate3 = X448Field.create();
        int[] iArrCreate4 = X448Field.create();
        int[] iArrCreate5 = X448Field.create();
        int[] iArrCreate6 = X448Field.create();
        int[] iArrCreate7 = X448Field.create();
        int[] iArrCreate8 = X448Field.create();
        if (z) {
            X448Field.sub(pointExt.y, pointExt.x, iArrCreate8);
            iArr2 = iArrCreate2;
            iArr = iArrCreate5;
            iArr4 = iArrCreate6;
            iArr3 = iArrCreate7;
        } else {
            X448Field.add(pointExt.y, pointExt.x, iArrCreate8);
            iArr = iArrCreate2;
            iArr2 = iArrCreate5;
            iArr3 = iArrCreate6;
            iArr4 = iArrCreate7;
        }
        X448Field.mul(pointExt.z, pointExt2.z, iArrCreate);
        X448Field.sqr(iArrCreate, iArrCreate2);
        X448Field.mul(pointExt.x, pointExt2.x, iArrCreate3);
        X448Field.mul(pointExt.y, pointExt2.y, iArrCreate4);
        X448Field.mul(iArrCreate3, iArrCreate4, iArrCreate5);
        X448Field.mul(iArrCreate5, 39081, iArrCreate5);
        X448Field.add(iArrCreate2, iArrCreate5, iArr3);
        X448Field.sub(iArrCreate2, iArrCreate5, iArr4);
        X448Field.add(pointExt2.x, pointExt2.y, iArrCreate5);
        X448Field.mul(iArrCreate8, iArrCreate5, iArrCreate8);
        X448Field.add(iArrCreate4, iArrCreate3, iArr);
        X448Field.sub(iArrCreate4, iArrCreate3, iArr2);
        X448Field.carry(iArr);
        X448Field.sub(iArrCreate8, iArrCreate2, iArrCreate8);
        X448Field.mul(iArrCreate8, iArrCreate, iArrCreate8);
        X448Field.mul(iArrCreate5, iArrCreate, iArrCreate5);
        X448Field.mul(iArrCreate6, iArrCreate8, pointExt2.x);
        X448Field.mul(iArrCreate5, iArrCreate7, pointExt2.y);
        X448Field.mul(iArrCreate6, iArrCreate7, pointExt2.z);
    }

    private static PointExt pointCopy(PointExt pointExt) {
        PointExt pointExt2 = new PointExt();
        X448Field.copy(pointExt.x, 0, pointExt2.x, 0);
        X448Field.copy(pointExt.y, 0, pointExt2.y, 0);
        X448Field.copy(pointExt.z, 0, pointExt2.z, 0);
        return pointExt2;
    }

    private static void pointDouble(PointExt pointExt) {
        int[] iArrCreate = X448Field.create();
        int[] iArrCreate2 = X448Field.create();
        int[] iArrCreate3 = X448Field.create();
        int[] iArrCreate4 = X448Field.create();
        int[] iArrCreate5 = X448Field.create();
        int[] iArrCreate6 = X448Field.create();
        X448Field.add(pointExt.x, pointExt.y, iArrCreate);
        X448Field.sqr(iArrCreate, iArrCreate);
        X448Field.sqr(pointExt.x, iArrCreate2);
        X448Field.sqr(pointExt.y, iArrCreate3);
        X448Field.add(iArrCreate2, iArrCreate3, iArrCreate4);
        X448Field.carry(iArrCreate4);
        X448Field.sqr(pointExt.z, iArrCreate5);
        X448Field.add(iArrCreate5, iArrCreate5, iArrCreate5);
        X448Field.carry(iArrCreate5);
        X448Field.sub(iArrCreate4, iArrCreate5, iArrCreate6);
        X448Field.sub(iArrCreate, iArrCreate4, iArrCreate);
        X448Field.sub(iArrCreate2, iArrCreate3, iArrCreate2);
        X448Field.mul(iArrCreate, iArrCreate6, pointExt.x);
        X448Field.mul(iArrCreate4, iArrCreate2, pointExt.y);
        X448Field.mul(iArrCreate4, iArrCreate6, pointExt.z);
    }

    private static void pointExtendXY(PointExt pointExt) {
        X448Field.one(pointExt.z);
    }

    private static void pointLookup(int i, int i2, PointPrecomp pointPrecomp) {
        int i3 = i * 512;
        for (int i4 = 0; i4 < 16; i4++) {
            int i5 = ((i4 ^ i2) - 1) >> 31;
            Nat.cmov(16, i5, precompBase, i3, pointPrecomp.x, 0);
            Nat.cmov(16, i5, precompBase, i3 + 16, pointPrecomp.y, 0);
            i3 += 32;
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
        X448Field.zero(pointExt.x);
        X448Field.one(pointExt.y);
        X448Field.one(pointExt.z);
    }

    public static synchronized void precompute() {
        if (precompBase != null) {
            return;
        }
        PointExt pointExt = new PointExt();
        X448Field.copy(B_x, 0, pointExt.x, 0);
        X448Field.copy(B_y, 0, pointExt.y, 0);
        pointExtendXY(pointExt);
        precompBaseTable = pointPrecompVar(pointExt, 32);
        precompBase = new int[2560];
        int i = 0;
        for (int i2 = 0; i2 < 5; i2++) {
            PointExt[] pointExtArr = new PointExt[5];
            PointExt pointExt2 = new PointExt();
            pointSetNeutral(pointExt2);
            int i3 = 0;
            while (true) {
                if (i3 >= 5) {
                    break;
                }
                pointAddVar(true, pointExt, pointExt2);
                pointDouble(pointExt);
                pointExtArr[i3] = pointCopy(pointExt);
                for (int i4 = 1; i4 < 18; i4++) {
                    pointDouble(pointExt);
                }
                i3++;
            }
            PointExt[] pointExtArr2 = new PointExt[16];
            pointExtArr2[0] = pointExt2;
            int i5 = 1;
            for (int i6 = 0; i6 < 4; i6++) {
                int i7 = 1 << i6;
                for (int i8 = 0; i8 < i7; i8++) {
                    PointExt pointExtPointCopy = pointCopy(pointExtArr2[i5 - i7]);
                    pointExtArr2[i5] = pointExtPointCopy;
                    i5++;
                    pointAddVar(false, pointExtArr[i6], pointExtPointCopy);
                }
            }
            for (int i9 = 0; i9 < 16; i9++) {
                PointExt pointExt3 = pointExtArr2[i9];
                X448Field.inv(pointExt3.z, pointExt3.z);
                X448Field.mul(pointExt3.x, pointExt3.z, pointExt3.x);
                X448Field.mul(pointExt3.y, pointExt3.z, pointExt3.y);
                X448Field.copy(pointExt3.x, 0, precompBase, i);
                X448Field.copy(pointExt3.y, 0, precompBase, i + 16);
                i += 32;
            }
        }
    }

    private static void pruneScalar(byte[] bArr, int i, byte[] bArr2) {
        System.arraycopy(bArr, i, bArr2, 0, 57);
        bArr2[0] = (byte) (bArr2[0] & 252);
        bArr2[55] = (byte) (bArr2[55] | 128);
        byte b = bArr2[56];
        bArr2[56] = (byte) 0;
    }

    private static byte[] reduceScalar(byte[] bArr) {
        long jDecode32 = decode32(bArr, 84);
        long j = jDecode32 & 4294967295L;
        long jDecode322 = decode32(bArr, 91);
        long jDecode323 = decode32(bArr, 98);
        long jDecode324 = decode32(bArr, 105);
        long jDecode16 = decode16(bArr, OctetSequenceKeyGenerator.MIN_KEY_SIZE_BITS) & 4294967295L;
        long jDecode24 = ((decode24(bArr, 109) << 4) & 4294967295L) + ((jDecode324 & 4294967295L) >>> 28);
        long j2 = jDecode324 & M28L;
        long jDecode242 = ((decode24(bArr, 102) << 4) & 4294967295L) + ((jDecode323 & 4294967295L) >>> 28);
        long j3 = jDecode323 & M28L;
        long jDecode325 = (decode32(bArr, 70) & 4294967295L) + (jDecode16 * 96434764) + (jDecode24 * 227822194) + (j2 * 149865618) + (jDecode242 * 550336261);
        long jDecode243 = ((decode24(bArr, 95) << 4) & 4294967295L) + ((jDecode322 & 4294967295L) >>> 28);
        long j4 = jDecode322 & M28L;
        long jDecode244 = ((decode24(bArr, 60) << 4) & 4294967295L) + (jDecode16 * 30366549) + (jDecode24 * 163752818) + (j2 * 258169998) + (jDecode242 * 96434764) + (j3 * 227822194) + (jDecode243 * 149865618) + (j4 * 550336261);
        long jDecode245 = ((decode24(bArr, 88) << 4) & 4294967295L) + (j >>> 28);
        long j5 = jDecode32 & M28L;
        long jDecode246 = ((decode24(bArr, 74) << 4) & 4294967295L) + (jDecode16 * 227822194) + (jDecode24 * 149865618) + (j2 * 550336261) + (jDecode325 >>> 28);
        long j6 = jDecode325 & M28L;
        long jDecode326 = (decode32(bArr, 77) & 4294967295L) + (jDecode16 * 149865618) + (jDecode24 * 550336261) + (jDecode246 >>> 28);
        long j7 = jDecode246 & M28L;
        long jDecode247 = ((decode24(bArr, 81) << 4) & 4294967295L) + (jDecode16 * 550336261) + (jDecode326 >>> 28);
        long j8 = jDecode326 & M28L;
        long j9 = j5 + (jDecode247 >>> 28);
        long j10 = jDecode247 & M28L;
        long jDecode248 = ((decode24(bArr, 46) << 4) & 4294967295L) + (jDecode242 * 43969588) + (j3 * 30366549) + (jDecode243 * 163752818) + (j4 * 258169998) + (jDecode245 * 96434764) + (j9 * 227822194) + (j10 * 149865618);
        long jDecode327 = (decode32(bArr, 49) & 4294967295L) + (j2 * 43969588) + (jDecode242 * 30366549) + (j3 * 163752818) + (jDecode243 * 258169998) + (j4 * 96434764) + (jDecode245 * 227822194) + (j9 * 149865618) + (j10 * 550336261);
        long jDecode328 = (decode32(bArr, 63) & 4294967295L) + (jDecode16 * 163752818) + (jDecode24 * 258169998) + (j2 * 96434764) + (jDecode242 * 227822194) + (j3 * 149865618) + (jDecode243 * 550336261) + (jDecode244 >>> 28);
        long j11 = jDecode244 & M28L;
        long jDecode249 = ((decode24(bArr, 67) << 4) & 4294967295L) + (jDecode16 * 258169998) + (jDecode24 * 96434764) + (j2 * 227822194) + (jDecode242 * 149865618) + (j3 * 550336261) + (jDecode328 >>> 28);
        long j12 = jDecode328 & M28L;
        long j13 = j6 + (jDecode249 >>> 28);
        long j14 = jDecode249 & M28L;
        long j15 = j7 + (j13 >>> 28);
        long j16 = j13 & M28L;
        long jDecode2410 = ((decode24(bArr, 53) << 4) & 4294967295L) + (jDecode24 * 43969588) + (j2 * 30366549) + (jDecode242 * 163752818) + (j3 * 258169998) + (jDecode243 * 96434764) + (j4 * 227822194) + (jDecode245 * 149865618) + (j9 * 550336261) + (jDecode327 >>> 28);
        long j17 = jDecode327 & M28L;
        long jDecode329 = (decode32(bArr, 56) & 4294967295L) + (jDecode16 * 43969588) + (jDecode24 * 30366549) + (j2 * 163752818) + (jDecode242 * 258169998) + (j3 * 96434764) + (jDecode243 * 227822194) + (j4 * 149865618) + (jDecode245 * 550336261) + (jDecode2410 >>> 28);
        long j18 = jDecode2410 & M28L;
        long j19 = j11 + (jDecode329 >>> 28);
        long j20 = jDecode329 & M28L;
        long j21 = j12 + (j19 >>> 28);
        long j22 = j19 & M28L;
        long j23 = jDecode2410 & M26L;
        long j24 = (j20 * 4) + (j18 >>> 26) + 1;
        long jDecode3210 = (decode32(bArr, 0) & 4294967295L) + (78101261 * j24);
        long jDecode2411 = ((decode24(bArr, 4) << 4) & 4294967295L) + (43969588 * j22) + (141809365 * j24) + (jDecode3210 >>> 28);
        long j25 = jDecode3210 & M28L;
        long jDecode3211 = (decode32(bArr, 7) & 4294967295L) + (j21 * 43969588) + (30366549 * j22) + (175155932 * j24) + (jDecode2411 >>> 28);
        long j26 = jDecode2411 & M28L;
        long jDecode2412 = ((decode24(bArr, 11) << 4) & 4294967295L) + (j14 * 43969588) + (j21 * 30366549) + (163752818 * j22) + (64542499 * j24) + (jDecode3211 >>> 28);
        long j27 = jDecode3211 & M28L;
        long jDecode3212 = (decode32(bArr, 14) & 4294967295L) + (j16 * 43969588) + (j14 * 30366549) + (j21 * 163752818) + (258169998 * j22) + (158326419 * j24) + (jDecode2412 >>> 28);
        long j28 = jDecode2412 & M28L;
        long jDecode2413 = ((decode24(bArr, 18) << 4) & 4294967295L) + (j15 * 43969588) + (j16 * 30366549) + (j14 * 163752818) + (j21 * 258169998) + (96434764 * j22) + (191173276 * j24) + (jDecode3212 >>> 28);
        long j29 = jDecode3212 & M28L;
        long jDecode3213 = (decode32(bArr, 21) & 4294967295L) + (j8 * 43969588) + (j15 * 30366549) + (j16 * 163752818) + (j14 * 258169998) + (j21 * 96434764) + (227822194 * j22) + (104575268 * j24) + (jDecode2413 >>> 28);
        long j30 = jDecode2413 & M28L;
        long jDecode2414 = ((decode24(bArr, 25) << 4) & 4294967295L) + (j10 * 43969588) + (j8 * 30366549) + (j15 * 163752818) + (j16 * 258169998) + (j14 * 96434764) + (j21 * 227822194) + (149865618 * j22) + (j24 * 137584065) + (jDecode3213 >>> 28);
        long j31 = jDecode3213 & M28L;
        long jDecode3214 = (decode32(bArr, 28) & 4294967295L) + (j9 * 43969588) + (j10 * 30366549) + (j8 * 163752818) + (j15 * 258169998) + (j16 * 96434764) + (j14 * 227822194) + (j21 * 149865618) + (j22 * 550336261) + (jDecode2414 >>> 28);
        long j32 = jDecode2414 & M28L;
        long jDecode2415 = ((decode24(bArr, 32) << 4) & 4294967295L) + (jDecode245 * 43969588) + (j9 * 30366549) + (j10 * 163752818) + (j8 * 258169998) + (j15 * 96434764) + (j16 * 227822194) + (j14 * 149865618) + (j21 * 550336261) + (jDecode3214 >>> 28);
        long j33 = jDecode3214 & M28L;
        long jDecode3215 = (decode32(bArr, 35) & 4294967295L) + (j4 * 43969588) + (jDecode245 * 30366549) + (j9 * 163752818) + (j10 * 258169998) + (j8 * 96434764) + (j15 * 227822194) + (j16 * 149865618) + (j14 * 550336261) + (jDecode2415 >>> 28);
        long j34 = jDecode2415 & M28L;
        long jDecode2416 = ((decode24(bArr, 39) << 4) & 4294967295L) + (jDecode243 * 43969588) + (j4 * 30366549) + (jDecode245 * 163752818) + (j9 * 258169998) + (j10 * 96434764) + (j8 * 227822194) + (j15 * 149865618) + (j16 * 550336261) + (jDecode3215 >>> 28);
        long j35 = jDecode3215 & M28L;
        long jDecode3216 = (decode32(bArr, 42) & 4294967295L) + (j3 * 43969588) + (jDecode243 * 30366549) + (j4 * 163752818) + (jDecode245 * 258169998) + (j9 * 96434764) + (j10 * 227822194) + (j8 * 149865618) + (j15 * 550336261) + (jDecode2416 >>> 28);
        long j36 = jDecode2416 & M28L;
        long j37 = jDecode248 + (j8 * 550336261) + (jDecode3216 >>> 28);
        long j38 = jDecode3216 & M28L;
        long j39 = j17 + (j37 >>> 28);
        long j40 = j37 & M28L;
        long j41 = j23 + (j39 >>> 28);
        long j42 = j39 & M28L;
        long j43 = j41 >>> 26;
        long j44 = j41 & M26L;
        long j45 = j43 - 1;
        long j46 = j25 - (j45 & 78101261);
        long j47 = (j26 - (j45 & 141809365)) + (j46 >> 28);
        long j48 = j46 & M28L;
        long j49 = (j27 - (j45 & 175155932)) + (j47 >> 28);
        long j50 = j47 & M28L;
        long j51 = (j28 - (j45 & 64542499)) + (j49 >> 28);
        long j52 = j49 & M28L;
        long j53 = (j29 - (j45 & 158326419)) + (j51 >> 28);
        long j54 = j51 & M28L;
        long j55 = (j30 - (j45 & 191173276)) + (j53 >> 28);
        long j56 = j53 & M28L;
        long j57 = (j31 - (j45 & 104575268)) + (j55 >> 28);
        long j58 = j55 & M28L;
        long j59 = (j32 - (j45 & 137584065)) + (j57 >> 28);
        long j60 = j57 & M28L;
        long j61 = j33 + (j59 >> 28);
        long j62 = j59 & M28L;
        long j63 = j34 + (j61 >> 28);
        long j64 = j61 & M28L;
        long j65 = j35 + (j63 >> 28);
        long j66 = j63 & M28L;
        long j67 = j36 + (j65 >> 28);
        long j68 = j65 & M28L;
        long j69 = j38 + (j67 >> 28);
        long j70 = j67 & M28L;
        long j71 = j40 + (j69 >> 28);
        long j72 = j69 & M28L;
        long j73 = j42 + (j71 >> 28);
        long j74 = j71 & M28L;
        long j75 = j44 + (j73 >> 28);
        long j76 = j73 & M28L;
        byte[] bArr2 = new byte[57];
        encode56((j50 << 28) | j48, bArr2, 0);
        encode56((j54 << 28) | j52, bArr2, 7);
        encode56(j56 | (j58 << 28), bArr2, 14);
        encode56(j60 | (j62 << 28), bArr2, 21);
        encode56(j64 | (j66 << 28), bArr2, 28);
        encode56(j68 | (j70 << 28), bArr2, 35);
        encode56(j72 | (j74 << 28), bArr2, 42);
        encode56((j75 << 28) | j76, bArr2, 49);
        return bArr2;
    }

    private static void scalarMultBase(byte[] bArr, PointExt pointExt) {
        precompute();
        pointSetNeutral(pointExt);
        int[] iArr = new int[15];
        decodeScalar(bArr, 0, iArr);
        iArr[14] = Nat.cadd(14, (~iArr[0]) & 1, iArr, L, iArr) + 4;
        Nat.shiftDownBit(15, iArr, 0);
        PointPrecomp pointPrecomp = new PointPrecomp();
        int i = 17;
        while (true) {
            int i2 = i;
            for (int i3 = 0; i3 < 5; i3++) {
                int i4 = 0;
                for (int i5 = 0; i5 < 5; i5++) {
                    i4 |= ((iArr[i2 >>> 5] >>> (i2 & 31)) & 1) << i5;
                    i2 += 18;
                }
                int i6 = (i4 >>> 4) & 1;
                pointLookup(i3, ((-i6) ^ i4) & 15, pointPrecomp);
                X448Field.cnegate(i6, pointPrecomp.x);
                pointAddPrecomp(pointPrecomp, pointExt);
            }
            i--;
            if (i < 0) {
                return;
            } else {
                pointDouble(pointExt);
            }
        }
    }

    private static void scalarMultBaseEncodedVar(byte[] bArr, byte[] bArr2, int i) {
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
        int i = 447;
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

    public static void sign(byte[] bArr, int i, byte[] bArr2, int i2, byte[] bArr3, byte[] bArr4, int i3, int i4, byte[] bArr5, int i5) {
        if (!checkContextVar(bArr3)) {
            throw new IllegalArgumentException("ctx");
        }
        SHAKEDigest sHAKEDigest = new SHAKEDigest(256);
        byte[] bArr6 = new byte[SIGNATURE_SIZE];
        sHAKEDigest.update(bArr, i, 57);
        sHAKEDigest.doFinal(bArr6, 0, SIGNATURE_SIZE);
        byte[] bArr7 = new byte[57];
        pruneScalar(bArr6, 0, bArr7);
        implSignVar(sHAKEDigest, bArr6, bArr7, bArr2, i2, bArr3, bArr4, i3, i4, bArr5, i5);
    }

    public static void sign(byte[] bArr, int i, byte[] bArr2, byte[] bArr3, int i2, int i3, byte[] bArr4, int i4) {
        if (!checkContextVar(bArr2)) {
            throw new IllegalArgumentException("ctx");
        }
        SHAKEDigest sHAKEDigest = new SHAKEDigest(256);
        byte[] bArr5 = new byte[SIGNATURE_SIZE];
        sHAKEDigest.update(bArr, i, 57);
        sHAKEDigest.doFinal(bArr5, 0, SIGNATURE_SIZE);
        byte[] bArr6 = new byte[57];
        pruneScalar(bArr5, 0, bArr6);
        byte[] bArr7 = new byte[57];
        scalarMultBaseEncodedVar(bArr6, bArr7, 0);
        implSignVar(sHAKEDigest, bArr5, bArr6, bArr7, 0, bArr2, bArr3, i2, i3, bArr4, i4);
    }

    public static boolean verify(byte[] bArr, int i, byte[] bArr2, int i2, byte[] bArr3, byte[] bArr4, int i3, int i4) {
        if (!checkContextVar(bArr3)) {
            throw new IllegalArgumentException("ctx");
        }
        int i5 = i + 57;
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i, i5);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, i5, i + SIGNATURE_SIZE);
        if (!checkPointVar(bArrCopyOfRange) || !checkScalarVar(bArrCopyOfRange2)) {
            return false;
        }
        PointExt pointExt = new PointExt();
        if (!decodePointVar(bArr2, i2, true, pointExt)) {
            return false;
        }
        SHAKEDigest sHAKEDigest = new SHAKEDigest(256);
        byte[] bArr5 = new byte[SIGNATURE_SIZE];
        dom4(sHAKEDigest, (byte) 0, bArr3);
        sHAKEDigest.update(bArrCopyOfRange, 0, 57);
        sHAKEDigest.update(bArr2, i2, 57);
        sHAKEDigest.update(bArr4, i3, i4);
        sHAKEDigest.doFinal(bArr5, 0, SIGNATURE_SIZE);
        byte[] bArrReduceScalar = reduceScalar(bArr5);
        int[] iArr = new int[14];
        decodeScalar(bArrCopyOfRange2, 0, iArr);
        int[] iArr2 = new int[14];
        decodeScalar(bArrReduceScalar, 0, iArr2);
        PointExt pointExt2 = new PointExt();
        scalarMultStraussVar(iArr, iArr2, pointExt, pointExt2);
        byte[] bArr6 = new byte[57];
        encodePoint(pointExt2, bArr6, 0);
        return Arrays.areEqual(bArr6, bArrCopyOfRange);
    }
}
