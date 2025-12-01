package com.google.zxing.common;

import com.google.zxing.Binarizer;
import com.google.zxing.LuminanceSource;
import com.google.zxing.NotFoundException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class HybridBinarizer extends GlobalHistogramBinarizer {
    private static final int BLOCK_SIZE = 8;
    private static final int BLOCK_SIZE_MASK = 7;
    private static final int BLOCK_SIZE_POWER = 3;
    private static final int MINIMUM_DIMENSION = 40;
    private static final int MIN_DYNAMIC_RANGE = 24;
    private BitMatrix matrix;

    private static int cap(int i, int i2, int i3) {
        return i < i2 ? i2 : i > i3 ? i3 : i;
    }

    public HybridBinarizer(LuminanceSource luminanceSource) {
        super(luminanceSource);
    }

    @Override // com.google.zxing.common.GlobalHistogramBinarizer, com.google.zxing.Binarizer
    public BitMatrix getBlackMatrix() throws NotFoundException {
        BitMatrix bitMatrix = this.matrix;
        if (bitMatrix != null) {
            return bitMatrix;
        }
        LuminanceSource luminanceSource = getLuminanceSource();
        int width = luminanceSource.getWidth();
        int height = luminanceSource.getHeight();
        if (width >= 40 && height >= 40) {
            byte[] matrix = luminanceSource.getMatrix();
            int i = width >> 3;
            if ((width & 7) != 0) {
                i++;
            }
            int i2 = height >> 3;
            if ((height & 7) != 0) {
                i2++;
            }
            int[][] iArrCalculateBlackPoints = calculateBlackPoints(matrix, i, i2, width, height);
            BitMatrix bitMatrix2 = new BitMatrix(width, height);
            calculateThresholdForBlock(matrix, i, i2, width, height, iArrCalculateBlackPoints, bitMatrix2);
            this.matrix = bitMatrix2;
        } else {
            this.matrix = super.getBlackMatrix();
        }
        return this.matrix;
    }

    @Override // com.google.zxing.common.GlobalHistogramBinarizer, com.google.zxing.Binarizer
    public Binarizer createBinarizer(LuminanceSource luminanceSource) {
        return new HybridBinarizer(luminanceSource);
    }

    private static void calculateThresholdForBlock(byte[] bArr, int i, int i2, int i3, int i4, int[][] iArr, BitMatrix bitMatrix) {
        for (int i5 = 0; i5 < i2; i5++) {
            int i6 = i5 << 3;
            int i7 = i4 - 8;
            if (i6 > i7) {
                i6 = i7;
            }
            for (int i8 = 0; i8 < i; i8++) {
                int i9 = i8 << 3;
                int i10 = i3 - 8;
                if (i9 <= i10) {
                    i10 = i9;
                }
                int iCap = cap(i8, 2, i - 3);
                int iCap2 = cap(i5, 2, i2 - 3);
                int i11 = 0;
                for (int i12 = -2; i12 <= 2; i12++) {
                    int[] iArr2 = iArr[iCap2 + i12];
                    i11 += iArr2[iCap - 2] + iArr2[iCap - 1] + iArr2[iCap] + iArr2[iCap + 1] + iArr2[iCap + 2];
                }
                thresholdBlock(bArr, i10, i6, i11 / 25, i3, bitMatrix);
            }
        }
    }

    private static void thresholdBlock(byte[] bArr, int i, int i2, int i3, int i4, BitMatrix bitMatrix) {
        int i5 = (i2 * i4) + i;
        int i6 = 0;
        while (i6 < 8) {
            for (int i7 = 0; i7 < 8; i7++) {
                if ((bArr[i5 + i7] & 255) <= i3) {
                    bitMatrix.set(i + i7, i2 + i6);
                }
            }
            i6++;
            i5 += i4;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0090 A[PHI: r13
  0x0090: PHI (r13v3 int) = (r13v2 int), (r13v5 int), (r13v5 int) binds: [B:32:0x0069, B:34:0x006d, B:35:0x006f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int[][] calculateBlackPoints(byte[] r16, int r17, int r18, int r19, int r20) {
        /*
            r0 = 2
            int[] r1 = new int[r0]
            r0 = 1
            r9 = r17
            r1[r0] = r9
            r2 = 0
            r8 = r18
            r1[r2] = r8
            java.lang.Class r0 = java.lang.Integer.TYPE
            java.lang.Object r7 = java.lang.reflect.Array.newInstance(r0, r1)
            int[][] r7 = (int[][]) r7
            r6 = r2
        L16:
            if (r6 >= r8) goto L96
            int r5 = r6 << 3
            r4 = 8
            int r0 = r20 + (-8)
            if (r5 <= r0) goto L21
            r5 = r0
        L21:
            r3 = r2
        L22:
            if (r3 >= r9) goto L92
            int r1 = r3 << 3
            int r0 = r19 + (-8)
            if (r1 <= r0) goto L2b
            r1 = r0
        L2b:
            int r15 = r5 * r19
            int r15 = r15 + r1
            r14 = 255(0xff, float:3.57E-43)
            r13 = r2
            r1 = r13
            r10 = r14
        L33:
            r11 = 24
            if (r2 >= r4) goto L66
            r12 = 0
        L38:
            if (r12 >= r4) goto L4a
            int r0 = r15 + r12
            r0 = r16[r0]
            r0 = r0 & r14
            int r13 = r13 + r0
            if (r0 >= r10) goto L43
            r10 = r0
        L43:
            if (r0 <= r1) goto L46
            r1 = r0
        L46:
            int r12 = r12 + 1
            r0 = 1
            goto L38
        L4a:
            int r0 = r1 - r10
            if (r0 <= r11) goto L60
        L4e:
            int r2 = r2 + 1
            int r15 = r15 + r19
            if (r2 >= r4) goto L60
            r11 = 0
        L55:
            if (r11 >= r4) goto L4e
            int r0 = r15 + r11
            r0 = r16[r0]
            r0 = r0 & r14
            int r13 = r13 + r0
            int r11 = r11 + 1
            goto L55
        L60:
            r0 = 1
            int r2 = r2 + r0
            int r15 = r15 + r19
            r0 = 2
            goto L33
        L66:
            int r13 = r13 >> 6
            int r1 = r1 - r10
            if (r1 > r11) goto L90
            int r13 = r10 / 2
            if (r6 <= 0) goto L90
            if (r3 <= 0) goto L90
            int r0 = r6 + (-1)
            r12 = r7[r0]
            r11 = r12[r3]
            r0 = r7[r6]
            int r2 = r3 + (-1)
            r1 = r0[r2]
            r0 = 2
            int r1 = r1 * r0
            int r11 = r11 + r1
            r0 = r12[r2]
            int r11 = r11 + r0
            int r0 = r11 / 4
            if (r10 >= r0) goto L88
            r13 = r0
        L88:
            r0 = r7[r6]
            r0[r3] = r13
            int r3 = r3 + 1
            r2 = 0
            goto L22
        L90:
            r0 = 2
            goto L88
        L92:
            int r6 = r6 + 1
            r2 = 0
            goto L16
        L96:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.HybridBinarizer.calculateBlackPoints(byte[], int, int, int, int):int[][]");
    }
}
