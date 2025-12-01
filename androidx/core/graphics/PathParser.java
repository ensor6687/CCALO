package androidx.core.graphics;

import android.graphics.Path;
import android.util.Log;
import com.google.zxing.pdf417.PDF417Common;
import java.util.ArrayList;
import net.zetetic.database.DatabaseUtils;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class PathParser {
    private static final String LOGTAG = "PathParser";

    static float[] copyOfRange(float[] fArr, int i, int i2) {
        if (i > i2) {
            throw new IllegalArgumentException();
        }
        int length = fArr.length;
        if (i < 0 || i > length) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int i3 = i2 - i;
        float[] fArr2 = new float[i3];
        System.arraycopy(fArr, i, fArr2, 0, Math.min(i3, length - i));
        return fArr2;
    }

    public static Path createPathFromPathData(String str) {
        Path path = new Path();
        try {
            PathDataNode.nodesToPath(createNodesFromPathData(str), path);
            return path;
        } catch (RuntimeException e) {
            throw new RuntimeException("Error in parsing " + str, e);
        }
    }

    public static PathDataNode[] createNodesFromPathData(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = 1;
        while (i2 < str.length()) {
            int iNextStart = nextStart(str, i2);
            String strTrim = str.substring(i, iNextStart).trim();
            if (!strTrim.isEmpty()) {
                addNode(arrayList, strTrim.charAt(0), getFloats(strTrim));
            }
            i2 = iNextStart + 1;
            i = iNextStart;
        }
        if (i2 - i == 1 && i < str.length()) {
            addNode(arrayList, str.charAt(i), new float[0]);
        }
        return (PathDataNode[]) arrayList.toArray(new PathDataNode[0]);
    }

    public static PathDataNode[] deepCopyNodes(PathDataNode[] pathDataNodeArr) {
        PathDataNode[] pathDataNodeArr2 = new PathDataNode[pathDataNodeArr.length];
        for (int i = 0; i < pathDataNodeArr.length; i++) {
            pathDataNodeArr2[i] = new PathDataNode(pathDataNodeArr[i]);
        }
        return pathDataNodeArr2;
    }

    public static boolean canMorph(PathDataNode[] pathDataNodeArr, PathDataNode[] pathDataNodeArr2) {
        if (pathDataNodeArr == null || pathDataNodeArr2 == null || pathDataNodeArr.length != pathDataNodeArr2.length) {
            return false;
        }
        for (int i = 0; i < pathDataNodeArr.length; i++) {
            if (pathDataNodeArr[i].mType != pathDataNodeArr2[i].mType || pathDataNodeArr[i].mParams.length != pathDataNodeArr2[i].mParams.length) {
                return false;
            }
        }
        return true;
    }

    public static void updateNodes(PathDataNode[] pathDataNodeArr, PathDataNode[] pathDataNodeArr2) {
        for (int i = 0; i < pathDataNodeArr2.length; i++) {
            pathDataNodeArr[i].mType = pathDataNodeArr2[i].mType;
            for (int i2 = 0; i2 < pathDataNodeArr2[i].mParams.length; i2++) {
                pathDataNodeArr[i].mParams[i2] = pathDataNodeArr2[i].mParams[i2];
            }
        }
    }

    private static int nextStart(String str, int i) {
        while (i < str.length()) {
            char cCharAt = str.charAt(i);
            if (((cCharAt - 'A') * (cCharAt - 'Z') <= 0 || (cCharAt - 'a') * (cCharAt - 'z') <= 0) && cCharAt != 'e' && cCharAt != 'E') {
                return i;
            }
            i++;
        }
        return i;
    }

    private static void addNode(ArrayList<PathDataNode> arrayList, char c, float[] fArr) {
        arrayList.add(new PathDataNode(c, fArr));
    }

    public static class ExtractFloatResult {
        int mEndPosition;
        boolean mEndWithNegOrDot;

        ExtractFloatResult() {
        }
    }

    private static float[] getFloats(String str) {
        if (str.charAt(0) == 'z' || str.charAt(0) == 'Z') {
            return new float[0];
        }
        try {
            float[] fArr = new float[str.length()];
            ExtractFloatResult extractFloatResult = new ExtractFloatResult();
            int length = str.length();
            int i = 1;
            int i2 = 0;
            while (i < length) {
                extract(str, i, extractFloatResult);
                int i3 = extractFloatResult.mEndPosition;
                if (i < i3) {
                    fArr[i2] = Float.parseFloat(str.substring(i, i3));
                    i2++;
                }
                i = extractFloatResult.mEndWithNegOrDot ? i3 : i3 + 1;
            }
            return copyOfRange(fArr, 0, i2);
        } catch (NumberFormatException e) {
            throw new RuntimeException("error in parsing \"" + str + "\"", e);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0027 A[LOOP:0: B:3:0x0007->B:16:0x0027, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0024 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void extract(java.lang.String r8, int r9, androidx.core.graphics.PathParser.ExtractFloatResult r10) {
        /*
            r7 = 0
            r10.mEndWithNegOrDot = r7
            r6 = r9
            r5 = r7
            r4 = r5
            r3 = r4
        L7:
            int r0 = r8.length()
            if (r6 >= r0) goto L24
            char r2 = r8.charAt(r6)
            r0 = 32
            r1 = 1
            if (r2 == r0) goto L3a
            r0 = 69
            if (r2 == r0) goto L36
            r0 = 101(0x65, float:1.42E-43)
            if (r2 == r0) goto L36
            switch(r2) {
                case 44: goto L3a;
                case 45: goto L2a;
                case 46: goto L31;
                default: goto L21;
            }
        L21:
            r5 = r7
        L22:
            if (r3 == 0) goto L27
        L24:
            r10.mEndPosition = r6
            return
        L27:
            int r6 = r6 + 1
            goto L7
        L2a:
            if (r6 == r9) goto L21
            if (r5 != 0) goto L21
            r10.mEndWithNegOrDot = r1
            goto L3a
        L31:
            if (r4 != 0) goto L38
            r5 = r7
            r4 = r1
            goto L22
        L36:
            r5 = r1
            goto L22
        L38:
            r10.mEndWithNegOrDot = r1
        L3a:
            r5 = r7
            r3 = r1
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.PathParser.extract(java.lang.String, int, androidx.core.graphics.PathParser$ExtractFloatResult):void");
    }

    public static void interpolatePathDataNodes(PathDataNode[] pathDataNodeArr, float f, PathDataNode[] pathDataNodeArr2, PathDataNode[] pathDataNodeArr3) {
        if (!interpolatePathDataNodes(pathDataNodeArr, pathDataNodeArr2, pathDataNodeArr3, f)) {
            throw new IllegalArgumentException("Can't interpolate between two incompatible pathData");
        }
    }

    @Deprecated
    public static boolean interpolatePathDataNodes(PathDataNode[] pathDataNodeArr, PathDataNode[] pathDataNodeArr2, PathDataNode[] pathDataNodeArr3, float f) {
        if (pathDataNodeArr.length != pathDataNodeArr2.length || pathDataNodeArr2.length != pathDataNodeArr3.length) {
            throw new IllegalArgumentException("The nodes to be interpolated and resulting nodes must have the same length");
        }
        if (!canMorph(pathDataNodeArr2, pathDataNodeArr3)) {
            return false;
        }
        for (int i = 0; i < pathDataNodeArr.length; i++) {
            pathDataNodeArr[i].interpolatePathDataNode(pathDataNodeArr2[i], pathDataNodeArr3[i], f);
        }
        return true;
    }

    public static void nodesToPath(PathDataNode[] pathDataNodeArr, Path path) {
        float[] fArr = new float[6];
        char c = 'm';
        for (PathDataNode pathDataNode : pathDataNodeArr) {
            PathDataNode.addCommand(path, fArr, c, pathDataNode.mType, pathDataNode.mParams);
            c = pathDataNode.mType;
        }
    }

    public static class PathDataNode {
        public final float[] mParams;
        public char mType;

        public char getType() {
            return this.mType;
        }

        public float[] getParams() {
            return this.mParams;
        }

        PathDataNode(char c, float[] fArr) {
            this.mType = c;
            this.mParams = fArr;
        }

        PathDataNode(PathDataNode pathDataNode) {
            this.mType = pathDataNode.mType;
            float[] fArr = pathDataNode.mParams;
            this.mParams = PathParser.copyOfRange(fArr, 0, fArr.length);
        }

        @Deprecated
        public static void nodesToPath(PathDataNode[] pathDataNodeArr, Path path) {
            PathParser.nodesToPath(pathDataNodeArr, path);
        }

        public void interpolatePathDataNode(PathDataNode pathDataNode, PathDataNode pathDataNode2, float f) {
            this.mType = pathDataNode.mType;
            int i = 0;
            while (true) {
                float[] fArr = pathDataNode.mParams;
                if (i >= fArr.length) {
                    return;
                }
                this.mParams[i] = (fArr[i] * (1.0f - f)) + (pathDataNode2.mParams[i] * f);
                i++;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void addCommand(Path path, float[] fArr, char c, char c2, float[] fArr2) {
            float f;
            float f2;
            float f3;
            float f4;
            float f5;
            float f6;
            char c3 = c;
            char c4 = c2;
            char c5 = 0;
            float f7 = fArr[0];
            float f8 = fArr[1];
            int i = 2;
            float f9 = fArr[2];
            float f10 = fArr[3];
            float f11 = fArr[4];
            float f12 = fArr[5];
            switch (c4) {
                case 'A':
                case 'a':
                    i = 7;
                    break;
                case 'C':
                case DatabaseUtils.STATEMENT_OTHER /* 99 */:
                    i = 6;
                    break;
                case 'H':
                case 'V':
                case 'h':
                case 'v':
                    i = 1;
                    break;
                case 'Q':
                case 'S':
                case 'q':
                case 's':
                    i = 4;
                    break;
                case PDF417Common.MAX_ROWS_IN_BARCODE /* 90 */:
                case 'z':
                    path.close();
                    path.moveTo(f11, f12);
                    f7 = f11;
                    f9 = f7;
                    f8 = f12;
                    f10 = f8;
                    break;
            }
            int i2 = 0;
            while (i2 < fArr2.length) {
                if (c4 == 'A') {
                    int i3 = i2 + 5;
                    int i4 = i2 + 6;
                    drawArc(path, f7, f8, fArr2[i3], fArr2[i4], fArr2[i2], fArr2[i2 + 1], fArr2[i2 + 2], fArr2[i2 + 3] != 0.0f, fArr2[i2 + 4] != 0.0f);
                    f7 = fArr2[i3];
                    f8 = fArr2[i4];
                } else {
                    if (c4 == 'C') {
                        int i5 = i2 + 2;
                        int i6 = i2 + 3;
                        int i7 = i2 + 4;
                        int i8 = i2 + 5;
                        path.cubicTo(fArr2[i2], fArr2[i2 + 1], fArr2[i5], fArr2[i6], fArr2[i7], fArr2[i8]);
                        f7 = fArr2[i7];
                        f8 = fArr2[i8];
                        f9 = fArr2[i5];
                        f10 = fArr2[i6];
                    } else if (c4 == 'H') {
                        path.lineTo(fArr2[i2], f8);
                        f7 = fArr2[i2];
                    } else if (c4 == 'Q') {
                        int i9 = i2 + 1;
                        int i10 = i2 + 2;
                        int i11 = i2 + 3;
                        path.quadTo(fArr2[i2], fArr2[i9], fArr2[i10], fArr2[i11]);
                        f9 = fArr2[i2];
                        f10 = fArr2[i9];
                        f7 = fArr2[i10];
                        f8 = fArr2[i11];
                    } else if (c4 == 'V') {
                        path.lineTo(f7, fArr2[i2]);
                        f8 = fArr2[i2];
                    } else if (c4 != 'a') {
                        if (c4 == 'c') {
                            int i12 = i2 + 2;
                            int i13 = i2 + 3;
                            int i14 = i2 + 4;
                            int i15 = i2 + 5;
                            path.rCubicTo(fArr2[i2], fArr2[i2 + 1], fArr2[i12], fArr2[i13], fArr2[i14], fArr2[i15]);
                            f9 = fArr2[i12] + f7;
                            f10 = fArr2[i13] + f8;
                            f7 += fArr2[i14];
                            f = fArr2[i15];
                        } else if (c4 == 'h') {
                            path.rLineTo(fArr2[i2], 0.0f);
                            f7 += fArr2[i2];
                        } else if (c4 != 'q') {
                            if (c4 == 'v') {
                                path.rLineTo(0.0f, fArr2[i2]);
                                f2 = fArr2[i2];
                            } else if (c4 == 'L') {
                                int i16 = i2 + 1;
                                path.lineTo(fArr2[i2], fArr2[i16]);
                                f7 = fArr2[i2];
                                f8 = fArr2[i16];
                            } else if (c4 == 'M') {
                                f7 = fArr2[i2];
                                f8 = fArr2[i2 + 1];
                                if (i2 > 0) {
                                    path.lineTo(f7, f8);
                                } else {
                                    path.moveTo(f7, f8);
                                    f12 = f8;
                                    f11 = f7;
                                }
                            } else if (c4 == 'S') {
                                if (c3 == 'c' || c3 == 's' || c3 == 'C' || c3 == 'S') {
                                    f7 = (f7 * 2.0f) - f9;
                                    f8 = (f8 * 2.0f) - f10;
                                }
                                int i17 = i2 + 1;
                                int i18 = i2 + 2;
                                int i19 = i2 + 3;
                                path.cubicTo(f7, f8, fArr2[i2], fArr2[i17], fArr2[i18], fArr2[i19]);
                                f9 = fArr2[i2];
                                f10 = fArr2[i17];
                                f7 = fArr2[i18];
                                f8 = fArr2[i19];
                            } else if (c4 == 'T') {
                                if (c3 == 'q' || c3 == 't' || c3 == 'Q' || c3 == 'T') {
                                    f7 = (f7 * 2.0f) - f9;
                                    f8 = (f8 * 2.0f) - f10;
                                }
                                int i20 = i2 + 1;
                                path.quadTo(f7, f8, fArr2[i2], fArr2[i20]);
                                float f13 = fArr2[i2];
                                float f14 = fArr2[i20];
                                f10 = f8;
                                f9 = f7;
                                f7 = f13;
                                f8 = f14;
                            } else if (c4 == 'l') {
                                int i21 = i2 + 1;
                                path.rLineTo(fArr2[i2], fArr2[i21]);
                                f7 += fArr2[i2];
                                f2 = fArr2[i21];
                            } else if (c4 == 'm') {
                                float f15 = fArr2[i2];
                                f7 += f15;
                                float f16 = fArr2[i2 + 1];
                                f8 += f16;
                                if (i2 > 0) {
                                    path.rLineTo(f15, f16);
                                } else {
                                    path.rMoveTo(f15, f16);
                                    f12 = f8;
                                    f11 = f7;
                                }
                            } else if (c4 == 's') {
                                if (c3 == 'c' || c3 == 's' || c3 == 'C' || c3 == 'S') {
                                    f3 = f7 - f9;
                                    f4 = f8 - f10;
                                } else {
                                    f3 = 0.0f;
                                    f4 = 0.0f;
                                }
                                int i22 = i2 + 1;
                                int i23 = i2 + 2;
                                int i24 = i2 + 3;
                                path.rCubicTo(f3, f4, fArr2[i2], fArr2[i22], fArr2[i23], fArr2[i24]);
                                f9 = fArr2[i2] + f7;
                                f10 = fArr2[i22] + f8;
                                f7 += fArr2[i23];
                                f = fArr2[i24];
                            } else if (c4 == 't') {
                                if (c3 == 'q' || c3 == 't' || c3 == 'Q' || c3 == 'T') {
                                    f5 = f7 - f9;
                                    f6 = f8 - f10;
                                } else {
                                    f6 = 0.0f;
                                    f5 = 0.0f;
                                }
                                int i25 = i2 + 1;
                                path.rQuadTo(f5, f6, fArr2[i2], fArr2[i25]);
                                f9 = f5 + f7;
                                f10 = f6 + f8;
                                f7 += fArr2[i2];
                                f8 += fArr2[i25];
                            }
                            f8 += f2;
                        } else {
                            int i26 = i2 + 1;
                            int i27 = i2 + 2;
                            int i28 = i2 + 3;
                            path.rQuadTo(fArr2[i2], fArr2[i26], fArr2[i27], fArr2[i28]);
                            f9 = fArr2[i2] + f7;
                            f10 = fArr2[i26] + f8;
                            f7 += fArr2[i27];
                            f = fArr2[i28];
                        }
                        f8 += f;
                    } else {
                        int i29 = i2 + 5;
                        float f17 = fArr2[i29] + f7;
                        int i30 = i2 + 6;
                        float f18 = fArr2[i30] + f8;
                        float f19 = f8;
                        drawArc(path, f7, f19, f17, f18, fArr2[i2], fArr2[i2 + 1], fArr2[i2 + 2], fArr2[i2 + 3] != 0.0f, fArr2[i2 + 4] != 0.0f);
                        f7 = fArr2[i29] + f7;
                        f8 = f19 + fArr2[i30];
                    }
                    i2 += i;
                    c3 = c2;
                    c4 = c3;
                    c5 = 0;
                }
                f10 = f8;
                f9 = f7;
                i2 += i;
                c3 = c2;
                c4 = c3;
                c5 = 0;
            }
            fArr[c5] = f7;
            fArr[1] = f8;
            fArr[2] = f9;
            fArr[3] = f10;
            fArr[4] = f11;
            fArr[5] = f12;
        }

        private static void drawArc(Path path, float f, float f2, float f3, float f4, float f5, float f6, float f7, boolean z, boolean z2) {
            double d;
            double d2;
            double radians = Math.toRadians(f7);
            double dCos = Math.cos(radians);
            double dSin = Math.sin(radians);
            double d3 = f;
            double d4 = f2;
            double d5 = f5;
            double d6 = ((d3 * dCos) + (d4 * dSin)) / d5;
            double d7 = f6;
            double d8 = (((-f) * dSin) + (d4 * dCos)) / d7;
            double d9 = f4;
            double d10 = ((f3 * dCos) + (d9 * dSin)) / d5;
            double d11 = (((-f3) * dSin) + (d9 * dCos)) / d7;
            double d12 = d6 - d10;
            double d13 = d8 - d11;
            double d14 = (d6 + d10) / 2.0d;
            double d15 = (d8 + d11) / 2.0d;
            double d16 = (d12 * d12) + (d13 * d13);
            if (d16 == 0.0d) {
                Log.w(PathParser.LOGTAG, " Points are coincident");
                return;
            }
            double d17 = (1.0d / d16) - 0.25d;
            if (d17 < 0.0d) {
                Log.w(PathParser.LOGTAG, "Points are too far apart " + d16);
                float fSqrt = (float) (Math.sqrt(d16) / 1.99999d);
                drawArc(path, f, f2, f3, f4, f5 * fSqrt, f6 * fSqrt, f7, z, z2);
                return;
            }
            double dSqrt = Math.sqrt(d17);
            double d18 = d12 * dSqrt;
            double d19 = dSqrt * d13;
            if (z == z2) {
                d = d14 - d19;
                d2 = d15 + d18;
            } else {
                d = d14 + d19;
                d2 = d15 - d18;
            }
            double dAtan2 = Math.atan2(d8 - d2, d6 - d);
            double dAtan22 = Math.atan2(d11 - d2, d10 - d) - dAtan2;
            if (z2 != (dAtan22 >= 0.0d)) {
                dAtan22 = dAtan22 > 0.0d ? dAtan22 - 6.283185307179586d : dAtan22 + 6.283185307179586d;
            }
            double d20 = d * d5;
            double d21 = d2 * d7;
            arcToBezier(path, (d20 * dCos) - (d21 * dSin), (d20 * dSin) + (d21 * dCos), d5, d7, d3, d4, radians, dAtan2, dAtan22);
        }

        private static void arcToBezier(Path path, double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9) {
            double d10 = d6;
            double d11 = d5;
            int iCeil = (int) Math.ceil(Math.abs((d9 * 4.0d) / 3.141592653589793d));
            double dCos = Math.cos(d7);
            double dSin = Math.sin(d7);
            double dCos2 = Math.cos(d8);
            double dSin2 = Math.sin(d8);
            double d12 = -d3;
            double d13 = d12 * dCos;
            double d14 = d4 * dSin;
            double d15 = (d13 * dSin2) - (d14 * dCos2);
            double d16 = d12 * dSin;
            double d17 = d4 * dCos;
            double d18 = (dSin2 * d16) + (dCos2 * d17);
            double d19 = d9 / iCeil;
            int i = 0;
            while (i < iCeil) {
                double d20 = d8 + d19;
                double dSin3 = Math.sin(d20);
                double dCos3 = Math.cos(d20);
                double d21 = (d + ((d3 * dCos) * dCos3)) - (d14 * dSin3);
                double d22 = d2 + (d3 * dSin * dCos3) + (d17 * dSin3);
                double d23 = (d13 * dSin3) - (d14 * dCos3);
                double d24 = (dSin3 * d16) + (dCos3 * d17);
                double d25 = d20 - d8;
                double dTan = Math.tan(d25 / 2.0d);
                double dSin4 = (Math.sin(d25) * (Math.sqrt(((dTan * 3.0d) * dTan) + 4.0d) - 1.0d)) / 3.0d;
                path.rLineTo(0.0f, 0.0f);
                path.cubicTo((float) (d11 + (d15 * dSin4)), (float) (d10 + (d18 * dSin4)), (float) (d21 - (dSin4 * d23)), (float) (d22 - (dSin4 * d24)), (float) d21, (float) d22);
                i++;
                d11 = d21;
                d8 = d20;
                d18 = d24;
                d15 = d23;
                d10 = d22;
            }
        }
    }

    private PathParser() {
    }
}
