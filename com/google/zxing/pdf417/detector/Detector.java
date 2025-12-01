package com.google.zxing.pdf417.detector;

import com.google.zxing.BinaryBitmap;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class Detector {
    private static final int BARCODE_MIN_HEIGHT = 10;
    private static final float MAX_AVG_VARIANCE = 0.42f;
    private static final float MAX_INDIVIDUAL_VARIANCE = 0.8f;
    private static final int MAX_PATTERN_DRIFT = 5;
    private static final int MAX_PIXEL_DRIFT = 3;
    private static final int ROW_STEP = 5;
    private static final int SKIPPED_ROW_COUNT_MAX = 25;
    private static final int[] INDEXES_START_PATTERN = {0, 4, 1, 5};
    private static final int[] INDEXES_STOP_PATTERN = {6, 2, 7, 3};
    private static final int[] START_PATTERN = {8, 1, 1, 1, 1, 1, 1, 3};
    private static final int[] STOP_PATTERN = {7, 1, 1, 3, 1, 1, 1, 2, 1};

    private Detector() {
    }

    public static PDF417DetectorResult detect(BinaryBitmap binaryBitmap, Map<DecodeHintType, ?> map, boolean z) throws NotFoundException {
        BitMatrix blackMatrix = binaryBitmap.getBlackMatrix();
        List<ResultPoint[]> listDetect = detect(z, blackMatrix);
        if (listDetect.isEmpty()) {
            blackMatrix = blackMatrix.m361clone();
            blackMatrix.rotate180();
            listDetect = detect(z, blackMatrix);
        }
        return new PDF417DetectorResult(blackMatrix, listDetect);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001d, code lost:
    
        if (r7 != 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0020, code lost:
    
        r4 = r3.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0028, code lost:
    
        if (r4.hasNext() == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002a, code lost:
    
        r2 = (com.google.zxing.ResultPoint[]) r4.next();
        r0 = r2[1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
    
        if (r0 == null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0034, code lost:
    
        r1 = (int) java.lang.Math.max(r1, r0.getY());
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003e, code lost:
    
        r0 = r2[3];
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0040, code lost:
    
        if (r0 == null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0042, code lost:
    
        r1 = java.lang.Math.max(r1, (int) r0.getY());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.util.List<com.google.zxing.ResultPoint[]> detect(boolean r9, com.google.zxing.common.BitMatrix r10) {
        /*
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r8 = 0
            r1 = r8
            r2 = r1
        L8:
            r7 = r2
        L9:
            int r0 = r10.getHeight()
            if (r1 >= r0) goto L1f
            com.google.zxing.ResultPoint[] r4 = findVertices(r10, r1, r2)
            r0 = r4[r8]
            r6 = 1
            if (r0 != 0) goto L50
            r5 = 3
            r0 = r4[r5]
            if (r0 != 0) goto L50
            if (r7 != 0) goto L20
        L1f:
            return r3
        L20:
            java.util.Iterator r4 = r3.iterator()
        L24:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L4c
            java.lang.Object r2 = r4.next()
            com.google.zxing.ResultPoint[] r2 = (com.google.zxing.ResultPoint[]) r2
            r0 = r2[r6]
            if (r0 == 0) goto L3e
            float r1 = (float) r1
            float r0 = r0.getY()
            float r0 = java.lang.Math.max(r1, r0)
            int r1 = (int) r0
        L3e:
            r0 = r2[r5]
            if (r0 == 0) goto L24
            float r0 = r0.getY()
            int r0 = (int) r0
            int r1 = java.lang.Math.max(r1, r0)
            goto L24
        L4c:
            int r1 = r1 + 5
            r2 = r8
            goto L8
        L50:
            r3.add(r4)
            if (r9 != 0) goto L56
            goto L1f
        L56:
            r1 = 2
            r0 = r4[r1]
            if (r0 == 0) goto L69
            float r0 = r0.getX()
            int r2 = (int) r0
            r0 = r4[r1]
            float r0 = r0.getY()
        L66:
            int r1 = (int) r0
            r7 = r6
            goto L9
        L69:
            r1 = 4
            r0 = r4[r1]
            float r0 = r0.getX()
            int r2 = (int) r0
            r0 = r4[r1]
            float r0 = r0.getY()
            goto L66
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.detector.Detector.detect(boolean, com.google.zxing.common.BitMatrix):java.util.List");
    }

    private static ResultPoint[] findVertices(BitMatrix bitMatrix, int i, int i2) {
        int y = i;
        int x = i2;
        int height = bitMatrix.getHeight();
        int width = bitMatrix.getWidth();
        ResultPoint[] resultPointArr = new ResultPoint[8];
        copyToResult(resultPointArr, findRowsWithPattern(bitMatrix, height, width, y, x, START_PATTERN), INDEXES_START_PATTERN);
        ResultPoint resultPoint = resultPointArr[4];
        if (resultPoint != null) {
            x = (int) resultPoint.getX();
            y = (int) resultPointArr[4].getY();
        }
        copyToResult(resultPointArr, findRowsWithPattern(bitMatrix, height, width, y, x, STOP_PATTERN), INDEXES_STOP_PATTERN);
        return resultPointArr;
    }

    private static void copyToResult(ResultPoint[] resultPointArr, ResultPoint[] resultPointArr2, int[] iArr) {
        for (int i = 0; i < iArr.length; i++) {
            resultPointArr[iArr[i]] = resultPointArr2[i];
        }
    }

    private static ResultPoint[] findRowsWithPattern(BitMatrix bitMatrix, int i, int i2, int i3, int i4, int[] iArr) {
        int i5;
        int i6;
        BitMatrix bitMatrix2;
        boolean z;
        int i7;
        int i8 = i3;
        ResultPoint[] resultPointArr = new ResultPoint[4];
        int[] iArr2 = new int[iArr.length];
        while (true) {
            i6 = i2;
            bitMatrix2 = bitMatrix;
            if (i8 >= i) {
                z = false;
                break;
            }
            int i9 = i4;
            int[] iArrFindGuardPattern = findGuardPattern(bitMatrix2, i9, i8, i6, false, iArr, iArr2);
            if (iArrFindGuardPattern != null) {
                while (i8 > 0) {
                    int i10 = i8 - 1;
                    bitMatrix2 = bitMatrix2;
                    i9 = i9;
                    i6 = i6;
                    int[] iArrFindGuardPattern2 = findGuardPattern(bitMatrix2, i9, i10, i6, false, iArr, iArr2);
                    if (iArrFindGuardPattern2 == null) {
                        break;
                    }
                    iArrFindGuardPattern = iArrFindGuardPattern2;
                    i8 = i10;
                }
                float f = i8;
                resultPointArr[0] = new ResultPoint(iArrFindGuardPattern[0], f);
                resultPointArr[1] = new ResultPoint(iArrFindGuardPattern[1], f);
                z = true;
            } else {
                i8 += 5;
            }
        }
        int i11 = i8 + 1;
        if (z) {
            int[] iArr3 = {(int) resultPointArr[0].getX(), (int) resultPointArr[1].getX()};
            int i12 = 0;
            while (true) {
                if (i11 >= i) {
                    i7 = i11;
                    break;
                }
                i7 = i11;
                bitMatrix2 = bitMatrix2;
                i6 = i6;
                int[] iArrFindGuardPattern3 = findGuardPattern(bitMatrix2, iArr3[0], i11, i6, false, iArr, iArr2);
                if (iArrFindGuardPattern3 != null && Math.abs(iArr3[0] - iArrFindGuardPattern3[0]) < 5 && Math.abs(iArr3[1] - iArrFindGuardPattern3[1]) < 5) {
                    iArr3 = iArrFindGuardPattern3;
                    i12 = 0;
                } else {
                    if (i12 > 25) {
                        break;
                    }
                    i12++;
                }
                i11 = i7 + 1;
            }
            i11 = i7 - (i12 + 1);
            float f2 = i11;
            resultPointArr[2] = new ResultPoint(iArr3[0], f2);
            resultPointArr[3] = new ResultPoint(iArr3[1], f2);
        }
        if (i11 - i8 < 10) {
            for (i5 = 0; i5 < 4; i5++) {
                resultPointArr[i5] = null;
            }
        }
        return resultPointArr;
    }

    private static int[] findGuardPattern(BitMatrix bitMatrix, int i, int i2, int i3, boolean z, int[] iArr, int[] iArr2) {
        Arrays.fill(iArr2, 0, iArr2.length, 0);
        int length = iArr.length;
        int i4 = 0;
        while (bitMatrix.get(i, i2) && i > 0) {
            int i5 = i4 + 1;
            if (i4 >= 3) {
                break;
            }
            i--;
            i4 = i5;
        }
        int i6 = 0;
        int i7 = i;
        while (i < i3) {
            if (bitMatrix.get(i, i2) ^ z) {
                iArr2[i6] = iArr2[i6] + 1;
            } else {
                int i8 = length - 1;
                if (i6 != i8) {
                    i6++;
                } else {
                    if (patternMatchVariance(iArr2, iArr, MAX_INDIVIDUAL_VARIANCE) < MAX_AVG_VARIANCE) {
                        return new int[]{i7, i};
                    }
                    i7 += iArr2[0] + iArr2[1];
                    int i9 = length - 2;
                    System.arraycopy(iArr2, 2, iArr2, 0, i9);
                    iArr2[i9] = 0;
                    iArr2[i8] = 0;
                    i6--;
                }
                iArr2[i6] = 1;
                z = !z;
            }
            i++;
        }
        if (i6 != length - 1 || patternMatchVariance(iArr2, iArr, MAX_INDIVIDUAL_VARIANCE) >= MAX_AVG_VARIANCE) {
            return null;
        }
        return new int[]{i7, i - 1};
    }

    private static float patternMatchVariance(int[] iArr, int[] iArr2, float f) {
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            i += iArr[i3];
            i2 += iArr2[i3];
        }
        if (i < i2) {
            return Float.POSITIVE_INFINITY;
        }
        float f2 = i;
        float f3 = f2 / i2;
        float f4 = f * f3;
        float f5 = 0.0f;
        for (int i4 = 0; i4 < length; i4++) {
            float f6 = iArr2[i4] * f3;
            float f7 = iArr[i4];
            float f8 = f7 > f6 ? f7 - f6 : f6 - f7;
            if (f8 > f4) {
                return Float.POSITIVE_INFINITY;
            }
            f5 += f8;
        }
        return f5 / f2;
    }
}
