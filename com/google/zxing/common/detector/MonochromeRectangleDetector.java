package com.google.zxing.common.detector;

import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class MonochromeRectangleDetector {
    private static final int MAX_MODULES = 32;
    private final BitMatrix image;

    public MonochromeRectangleDetector(BitMatrix bitMatrix) {
        this.image = bitMatrix;
    }

    public ResultPoint[] detect() throws NotFoundException {
        int height = this.image.getHeight();
        int width = this.image.getWidth();
        int i = height / 2;
        int i2 = width / 2;
        int iMax = Math.max(1, height / 256);
        int iMax2 = Math.max(1, width / 256);
        int i3 = -iMax;
        int i4 = i2 / 2;
        int y = ((int) findCornerFromCenter(i2, 0, 0, width, i, i3, 0, height, i4).getY()) - 1;
        int i5 = i / 2;
        ResultPoint resultPointFindCornerFromCenter = findCornerFromCenter(i2, -iMax2, 0, width, i, 0, y, height, i5);
        int x = ((int) resultPointFindCornerFromCenter.getX()) - 1;
        ResultPoint resultPointFindCornerFromCenter2 = findCornerFromCenter(i2, iMax2, x, width, i, 0, y, height, i5);
        int x2 = ((int) resultPointFindCornerFromCenter2.getX()) + 1;
        ResultPoint resultPointFindCornerFromCenter3 = findCornerFromCenter(i2, 0, x, x2, i, iMax, y, height, i4);
        return new ResultPoint[]{findCornerFromCenter(i2, 0, x, x2, i, i3, y, ((int) resultPointFindCornerFromCenter3.getY()) + 1, i2 / 4), resultPointFindCornerFromCenter, resultPointFindCornerFromCenter2, resultPointFindCornerFromCenter3};
    }

    private ResultPoint findCornerFromCenter(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) throws NotFoundException {
        int[] iArrBlackWhiteRange;
        int[] iArr = null;
        int i10 = i;
        int i11 = i5;
        while (i11 < i8 && i11 >= i7 && i10 < i4 && i10 >= i3) {
            if (i2 == 0) {
                iArrBlackWhiteRange = blackWhiteRange(i11, i9, i3, i4, true);
            } else {
                iArrBlackWhiteRange = blackWhiteRange(i10, i9, i7, i8, false);
            }
            if (iArrBlackWhiteRange == null) {
                if (iArr == null) {
                    throw NotFoundException.getNotFoundInstance();
                }
                if (i2 == 0) {
                    int i12 = i11 - i6;
                    if (iArr[0] < i) {
                        if (iArr[1] > i) {
                            return new ResultPoint(i6 > 0 ? iArr[0] : iArr[1], i12);
                        }
                        return new ResultPoint(iArr[0], i12);
                    }
                    return new ResultPoint(iArr[1], i12);
                }
                int i13 = i10 - i2;
                if (iArr[0] < i5) {
                    if (iArr[1] > i5) {
                        return new ResultPoint(i13, i2 < 0 ? iArr[0] : iArr[1]);
                    }
                    return new ResultPoint(i13, iArr[0]);
                }
                return new ResultPoint(i13, iArr[1]);
            }
            i11 += i6;
            i10 += i2;
            iArr = iArrBlackWhiteRange;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x002a A[EDGE_INSN: B:67:0x002a->B:19:0x002a BREAK  A[LOOP:1: B:13:0x001c->B:70:0x001c], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0056 A[EDGE_INSN: B:83:0x0056->B:39:0x0056 BREAK  A[LOOP:3: B:33:0x0049->B:88:0x0049], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int[] blackWhiteRange(int r7, int r8, int r9, int r10, boolean r11) {
        /*
            r6 = this;
            int r2 = r9 + r10
            r4 = 2
            int r2 = r2 / r4
            r3 = r2
        L5:
            if (r3 < r9) goto L30
            com.google.zxing.common.BitMatrix r0 = r6.image
            if (r11 == 0) goto L14
            boolean r0 = r0.get(r3, r7)
            if (r0 == 0) goto L1b
        L11:
            int r3 = r3 + (-1)
            goto L5
        L14:
            boolean r0 = r0.get(r7, r3)
            if (r0 == 0) goto L1b
            goto L11
        L1b:
            r1 = r3
        L1c:
            int r1 = r1 + (-1)
            if (r1 < r9) goto L2a
            com.google.zxing.common.BitMatrix r0 = r6.image
            if (r11 == 0) goto L73
            boolean r0 = r0.get(r1, r7)
            if (r0 == 0) goto L1c
        L2a:
            int r0 = r3 - r1
            if (r1 < r9) goto L30
            if (r0 <= r8) goto L7a
        L30:
            r5 = 1
            int r3 = r3 + r5
        L32:
            if (r2 >= r10) goto L5c
            com.google.zxing.common.BitMatrix r0 = r6.image
            if (r11 == 0) goto L41
            boolean r0 = r0.get(r2, r7)
            if (r0 == 0) goto L48
        L3e:
            int r2 = r2 + 1
            goto L32
        L41:
            boolean r0 = r0.get(r7, r2)
            if (r0 == 0) goto L48
            goto L3e
        L48:
            r1 = r2
        L49:
            int r1 = r1 + r5
            if (r1 >= r10) goto L56
            com.google.zxing.common.BitMatrix r0 = r6.image
            if (r11 == 0) goto L6a
            boolean r0 = r0.get(r1, r7)
            if (r0 == 0) goto L49
        L56:
            int r0 = r1 - r2
            if (r1 >= r10) goto L5c
            if (r0 <= r8) goto L71
        L5c:
            int r2 = r2 + (-1)
            if (r2 <= r3) goto L68
            int[] r1 = new int[r4]
            r0 = 0
            r1[r0] = r3
            r1[r5] = r2
        L67:
            return r1
        L68:
            r1 = 0
            goto L67
        L6a:
            boolean r0 = r0.get(r7, r1)
            if (r0 == 0) goto L49
            goto L56
        L71:
            r2 = r1
            goto L32
        L73:
            boolean r0 = r0.get(r7, r1)
            if (r0 == 0) goto L1c
            goto L2a
        L7a:
            r3 = r1
            goto L5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.detector.MonochromeRectangleDetector.blackWhiteRange(int, int, int, int, boolean):int[]");
    }
}
