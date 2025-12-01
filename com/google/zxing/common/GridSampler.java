package com.google.zxing.common;

import com.google.zxing.NotFoundException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public abstract class GridSampler {
    private static GridSampler gridSampler = new DefaultGridSampler();

    public abstract BitMatrix sampleGrid(BitMatrix bitMatrix, int i, int i2, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16) throws NotFoundException;

    public abstract BitMatrix sampleGrid(BitMatrix bitMatrix, int i, int i2, PerspectiveTransform perspectiveTransform) throws NotFoundException;

    public static void setGridSampler(GridSampler gridSampler2) {
        gridSampler = gridSampler2;
    }

    public static GridSampler getInstance() {
        return gridSampler;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected static void checkAndNudgePoints(com.google.zxing.common.BitMatrix r10, float[] r11) throws com.google.zxing.NotFoundException {
        /*
            int r6 = r10.getWidth()
            int r5 = r10.getHeight()
            r10 = 1
            r9 = 0
            r3 = r10
            r4 = r9
        Lc:
            int r0 = r11.length
            r8 = 0
            r7 = -1
            if (r4 >= r0) goto L47
            if (r3 == 0) goto L47
            r0 = r11[r4]
            int r3 = (int) r0
            int r2 = r4 + 1
            r0 = r11[r2]
            int r1 = (int) r0
            if (r3 < r7) goto L42
            if (r3 > r6) goto L42
            if (r1 < r7) goto L42
            if (r1 > r5) goto L42
            if (r3 != r7) goto L38
            r11[r4] = r8
        L27:
            r3 = r10
        L28:
            if (r1 != r7) goto L30
            r11[r2] = r8
        L2c:
            r3 = r10
        L2d:
            int r4 = r4 + 2
            goto Lc
        L30:
            if (r1 != r5) goto L2d
            int r0 = r5 + (-1)
            float r0 = (float) r0
            r11[r2] = r0
            goto L2c
        L38:
            if (r3 != r6) goto L40
            int r0 = r6 + (-1)
            float r0 = (float) r0
            r11[r4] = r0
            goto L27
        L40:
            r3 = r9
            goto L28
        L42:
            com.google.zxing.NotFoundException r0 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r0
        L47:
            int r0 = r11.length
            int r4 = r0 + (-2)
            r0 = r10
        L4b:
            if (r4 < 0) goto L83
            if (r0 == 0) goto L83
            r0 = r11[r4]
            int r3 = (int) r0
            int r2 = r4 + 1
            r0 = r11[r2]
            int r1 = (int) r0
            if (r3 < r7) goto L7e
            if (r3 > r6) goto L7e
            if (r1 < r7) goto L7e
            if (r1 > r5) goto L7e
            if (r3 != r7) goto L74
            r11[r4] = r8
        L63:
            r0 = r10
        L64:
            if (r1 != r7) goto L6c
            r11[r2] = r8
        L68:
            r0 = r10
        L69:
            int r4 = r4 + (-2)
            goto L4b
        L6c:
            if (r1 != r5) goto L69
            int r0 = r5 + (-1)
            float r0 = (float) r0
            r11[r2] = r0
            goto L68
        L74:
            if (r3 != r6) goto L7c
            int r0 = r6 + (-1)
            float r0 = (float) r0
            r11[r4] = r0
            goto L63
        L7c:
            r0 = r9
            goto L64
        L7e:
            com.google.zxing.NotFoundException r0 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r0
        L83:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.GridSampler.checkAndNudgePoints(com.google.zxing.common.BitMatrix, float[]):void");
    }
}
