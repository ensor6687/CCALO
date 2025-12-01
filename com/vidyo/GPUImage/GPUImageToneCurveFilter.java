package com.vidyo.GPUImage;

import android.graphics.Point;
import android.graphics.PointF;
import android.opengl.GLES20;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class GPUImageToneCurveFilter extends GPUImageFilter {
    public static final String TONE_CURVE_FRAGMENT_SHADER = " varying highp vec2 textureCoordinate;\n uniform sampler2D inputImageTexture;\n uniform sampler2D toneCurveTexture;\n\n void main()\n {\n     lowp vec4 textureColor = texture2D(inputImageTexture, textureCoordinate);\n     lowp float redCurveValue = texture2D(toneCurveTexture, vec2(textureColor.r, 0.0)).r;\n     lowp float greenCurveValue = texture2D(toneCurveTexture, vec2(textureColor.g, 0.0)).g;\n     lowp float blueCurveValue = texture2D(toneCurveTexture, vec2(textureColor.b, 0.0)).b;\n\n     gl_FragColor = vec4(redCurveValue, greenCurveValue, blueCurveValue, textureColor.a);\n }";
    private PointF[] mBlueControlPoints;
    private ArrayList<Float> mBlueCurve;
    private PointF[] mGreenControlPoints;
    private ArrayList<Float> mGreenCurve;
    private PointF[] mRedControlPoints;
    private ArrayList<Float> mRedCurve;
    private PointF[] mRgbCompositeControlPoints;
    private ArrayList<Float> mRgbCompositeCurve;
    private int[] mToneCurveTexture;
    private int mToneCurveTextureUniformLocation;

    public GPUImageToneCurveFilter() {
        super(GPUImageFilter.NO_FILTER_VERTEX_SHADER, TONE_CURVE_FRAGMENT_SHADER);
        this.mToneCurveTexture = new int[]{-1};
        PointF[] pointFArr = {new PointF(0.0f, 0.0f), new PointF(0.5f, 0.5f), new PointF(1.0f, 1.0f)};
        this.mRgbCompositeControlPoints = pointFArr;
        this.mRedControlPoints = pointFArr;
        this.mGreenControlPoints = pointFArr;
        this.mBlueControlPoints = pointFArr;
    }

    @Override // com.vidyo.GPUImage.GPUImageFilter
    public void onInit() {
        super.onInit();
        this.mToneCurveTextureUniformLocation = GLES20.glGetUniformLocation(getProgram(), "toneCurveTexture");
        GLES20.glActiveTexture(33987);
        GLES20.glGenTextures(1, this.mToneCurveTexture, 0);
        GLES20.glBindTexture(3553, this.mToneCurveTexture[0]);
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glTexParameteri(3553, 10240, 9729);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
    }

    @Override // com.vidyo.GPUImage.GPUImageFilter
    public void onInitialized() {
        super.onInitialized();
        setRgbCompositeControlPoints(this.mRgbCompositeControlPoints);
        setRedControlPoints(this.mRedControlPoints);
        setGreenControlPoints(this.mGreenControlPoints);
        setBlueControlPoints(this.mBlueControlPoints);
    }

    @Override // com.vidyo.GPUImage.GPUImageFilter
    protected void onDrawArraysPre() {
        if (this.mToneCurveTexture[0] != -1) {
            GLES20.glActiveTexture(33987);
            GLES20.glBindTexture(3553, this.mToneCurveTexture[0]);
            GLES20.glUniform1i(this.mToneCurveTextureUniformLocation, 3);
        }
    }

    public void setFromCurveFileInputStream(InputStream inputStream) throws IOException {
        try {
            readShort(inputStream);
            short s = readShort(inputStream);
            ArrayList arrayList = new ArrayList(s);
            for (int i = 0; i < s; i++) {
                int i2 = readShort(inputStream);
                PointF[] pointFArr = new PointF[i2];
                for (int i3 = 0; i3 < i2; i3++) {
                    pointFArr[i3] = new PointF(readShort(inputStream) * 0.003921569f, readShort(inputStream) * 0.003921569f);
                }
                arrayList.add(pointFArr);
            }
            inputStream.close();
            this.mRgbCompositeControlPoints = (PointF[]) arrayList.get(0);
            this.mRedControlPoints = (PointF[]) arrayList.get(1);
            this.mGreenControlPoints = (PointF[]) arrayList.get(2);
            this.mBlueControlPoints = (PointF[]) arrayList.get(3);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private short readShort(InputStream inputStream) throws IOException {
        return (short) (inputStream.read() | (inputStream.read() << 8));
    }

    public void setRgbCompositeControlPoints(PointF[] pointFArr) {
        this.mRgbCompositeControlPoints = pointFArr;
        this.mRgbCompositeCurve = createSplineCurve(pointFArr);
        updateToneCurveTexture();
    }

    public void setRedControlPoints(PointF[] pointFArr) {
        this.mRedControlPoints = pointFArr;
        this.mRedCurve = createSplineCurve(pointFArr);
        updateToneCurveTexture();
    }

    public void setGreenControlPoints(PointF[] pointFArr) {
        this.mGreenControlPoints = pointFArr;
        this.mGreenCurve = createSplineCurve(pointFArr);
        updateToneCurveTexture();
    }

    public void setBlueControlPoints(PointF[] pointFArr) {
        this.mBlueControlPoints = pointFArr;
        this.mBlueCurve = createSplineCurve(pointFArr);
        updateToneCurveTexture();
    }

    private void updateToneCurveTexture() {
        runOnDraw(new Runnable() { // from class: com.vidyo.GPUImage.GPUImageToneCurveFilter.1
            @Override // java.lang.Runnable
            public void run() {
                GLES20.glActiveTexture(33987);
                GLES20.glBindTexture(3553, GPUImageToneCurveFilter.this.mToneCurveTexture[0]);
                if (GPUImageToneCurveFilter.this.mRedCurve.size() < 256 || GPUImageToneCurveFilter.this.mGreenCurve.size() < 256 || GPUImageToneCurveFilter.this.mBlueCurve.size() < 256 || GPUImageToneCurveFilter.this.mRgbCompositeCurve.size() < 256) {
                    return;
                }
                byte[] bArr = new byte[1024];
                for (int i = 0; i < 256; i++) {
                    int i2 = i * 4;
                    float f = i;
                    bArr[i2 + 2] = (byte) (((int) Math.min(Math.max(((Float) GPUImageToneCurveFilter.this.mBlueCurve.get(i)).floatValue() + f + ((Float) GPUImageToneCurveFilter.this.mRgbCompositeCurve.get(i)).floatValue(), 0.0f), 255.0f)) & 255);
                    bArr[i2 + 1] = (byte) (((int) Math.min(Math.max(((Float) GPUImageToneCurveFilter.this.mGreenCurve.get(i)).floatValue() + f + ((Float) GPUImageToneCurveFilter.this.mRgbCompositeCurve.get(i)).floatValue(), 0.0f), 255.0f)) & 255);
                    bArr[i2] = (byte) (((int) Math.min(Math.max(f + ((Float) GPUImageToneCurveFilter.this.mRedCurve.get(i)).floatValue() + ((Float) GPUImageToneCurveFilter.this.mRgbCompositeCurve.get(i)).floatValue(), 0.0f), 255.0f)) & 255);
                    bArr[i2 + 3] = -1;
                }
                GLES20.glTexImage2D(3553, 0, 6408, 256, 1, 0, 6408, 5121, ByteBuffer.wrap(bArr));
            }
        });
    }

    private ArrayList<Float> createSplineCurve(PointF[] pointFArr) {
        if (pointFArr != null && pointFArr.length > 0) {
            PointF[] pointFArr2 = (PointF[]) pointFArr.clone();
            Arrays.sort(pointFArr2, new Comparator<PointF>() { // from class: com.vidyo.GPUImage.GPUImageToneCurveFilter.2
                @Override // java.util.Comparator
                public int compare(PointF pointF, PointF pointF2) {
                    if (pointF.x < pointF2.x) {
                        return -1;
                    }
                    return pointF.x > pointF2.x ? 1 : 0;
                }
            });
            Point[] pointArr = new Point[pointFArr2.length];
            for (int i = 0; i < pointFArr.length; i++) {
                PointF pointF = pointFArr2[i];
                pointArr[i] = new Point((int) (pointF.x * 255.0f), (int) (pointF.y * 255.0f));
            }
            ArrayList<Point> arrayListCreateSplineCurve2 = createSplineCurve2(pointArr);
            Point point = arrayListCreateSplineCurve2.get(0);
            if (point.x > 0) {
                for (int i2 = point.x; i2 >= 0; i2--) {
                    arrayListCreateSplineCurve2.add(0, new Point(i2, 0));
                }
            }
            Point point2 = arrayListCreateSplineCurve2.get(arrayListCreateSplineCurve2.size() - 1);
            if (point2.x < 255) {
                int i3 = point2.x;
                while (true) {
                    i3++;
                    if (i3 > 255) {
                        break;
                    }
                    arrayListCreateSplineCurve2.add(new Point(i3, 255));
                }
            }
            ArrayList<Float> arrayList = new ArrayList<>(arrayListCreateSplineCurve2.size());
            Iterator<Point> it2 = arrayListCreateSplineCurve2.iterator();
            while (it2.hasNext()) {
                Point next = it2.next();
                Point point3 = new Point(next.x, next.x);
                float fSqrt = (float) Math.sqrt(Math.pow(point3.x - next.x, 2.0d) + Math.pow(point3.y - next.y, 2.0d));
                if (point3.y > next.y) {
                    fSqrt = -fSqrt;
                }
                arrayList.add(Float.valueOf(fSqrt));
            }
            return arrayList;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0083 A[PHI: r4
  0x0083: PHI (r4v7 double) = (r4v4 double), (r4v5 double) binds: [B:16:0x0081, B:20:0x0099] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.util.ArrayList<android.graphics.Point> createSplineCurve2(android.graphics.Point[] r22) {
        /*
            r21 = this;
            r14 = r22
            r0 = r21
            java.util.ArrayList r3 = r0.createSecondDerivative(r14)
            int r13 = r3.size()
            r0 = 1
            if (r13 >= r0) goto L11
            r0 = 0
            return r0
        L11:
            double[] r15 = new double[r13]
            r12 = 0
            r2 = r12
        L15:
            if (r2 >= r13) goto L26
            java.lang.Object r0 = r3.get(r2)
            java.lang.Double r0 = (java.lang.Double) r0
            double r0 = r0.doubleValue()
            r15[r2] = r0
            int r2 = r2 + 1
            goto L15
        L26:
            java.util.ArrayList r11 = new java.util.ArrayList
            int r0 = r13 + 1
            r11.<init>(r0)
        L2d:
            int r0 = r13 + (-1)
            if (r12 >= r0) goto L9f
            r10 = r14[r12]
            int r20 = r12 + 1
            r9 = r14[r20]
            int r8 = r10.x
        L39:
            int r0 = r9.x
            if (r8 >= r0) goto L9c
            int r0 = r10.x
            int r0 = r8 - r0
            double r6 = (double) r0
            int r1 = r9.x
            int r0 = r10.x
            int r1 = r1 - r0
            double r0 = (double) r1
            double r6 = r6 / r0
            r16 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r16 = r16 - r6
            int r1 = r9.x
            int r0 = r10.x
            int r1 = r1 - r0
            double r4 = (double) r1
            int r0 = r10.y
            double r2 = (double) r0
            double r2 = r2 * r16
            int r0 = r9.y
            double r0 = (double) r0
            double r0 = r0 * r6
            double r2 = r2 + r0
            double r4 = r4 * r4
            r0 = 4618441417868443648(0x4018000000000000, double:6.0)
            double r4 = r4 / r0
            double r18 = r16 * r16
            double r18 = r18 * r16
            double r18 = r18 - r16
            r0 = r15[r12]
            double r18 = r18 * r0
            double r16 = r6 * r6
            double r16 = r16 * r6
            double r16 = r16 - r6
            r0 = r15[r20]
            double r16 = r16 * r0
            double r18 = r18 + r16
            double r4 = r4 * r18
            double r2 = r2 + r4
            r4 = 4643176031446892544(0x406fe00000000000, double:255.0)
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 <= 0) goto L95
        L83:
            r2 = r4
        L84:
            android.graphics.Point r4 = new android.graphics.Point
            long r0 = java.lang.Math.round(r2)
            int r2 = (int) r0
            r4.<init>(r8, r2)
            r11.add(r4)
            int r8 = r8 + 1
            r0 = 1
            goto L39
        L95:
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 >= 0) goto L84
            goto L83
        L9c:
            r12 = r20
            goto L2d
        L9f:
            int r1 = r11.size()
            r0 = 255(0xff, float:3.57E-43)
            if (r1 != r0) goto Laf
            int r1 = r14.length
            r0 = 1
            int r1 = r1 - r0
            r0 = r14[r1]
            r11.add(r0)
        Laf:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vidyo.GPUImage.GPUImageToneCurveFilter.createSplineCurve2(android.graphics.Point[]):java.util.ArrayList");
    }

    private ArrayList<Double> createSecondDerivative(Point[] pointArr) {
        int i;
        int length = pointArr.length;
        if (length <= 1) {
            return null;
        }
        char c = 0;
        double[][] dArr = (double[][]) Array.newInstance((Class<?>) Double.TYPE, length, 3);
        double[] dArr2 = new double[length];
        double[] dArr3 = dArr[0];
        dArr3[1] = 1.0d;
        double d = 0.0d;
        dArr3[0] = 0.0d;
        dArr3[2] = 0.0d;
        int i2 = 1;
        while (true) {
            i = length - 1;
            if (i2 >= i) {
                break;
            }
            Point point = pointArr[i2 - 1];
            Point point2 = pointArr[i2];
            int i3 = i2 + 1;
            Point point3 = pointArr[i3];
            dArr[i2][c] = (point2.x - point.x) / 6.0d;
            dArr[i2][1] = (point3.x - point.x) / 3.0d;
            dArr[i2][2] = (point3.x - point2.x) / 6.0d;
            dArr2[i2] = ((point3.y - point2.y) / (point3.x - point2.x)) - ((point2.y - point.y) / (point2.x - point.x));
            i2 = i3;
            c = 0;
            d = 0.0d;
        }
        dArr2[c] = d;
        dArr2[i] = d;
        double[] dArr4 = dArr[i];
        dArr4[1] = 1.0d;
        dArr4[c] = d;
        dArr4[2] = d;
        int i4 = 1;
        while (i4 < length) {
            double[] dArr5 = dArr[i4];
            double d2 = dArr5[c];
            int i5 = i4 - 1;
            double[] dArr6 = dArr[i5];
            double d3 = d2 / dArr6[1];
            dArr5[1] = dArr5[1] - (dArr6[2] * d3);
            dArr5[c] = 0.0d;
            dArr2[i4] = dArr2[i4] - (d3 * dArr2[i5]);
            i4++;
            c = 0;
        }
        for (int i6 = length - 2; i6 >= 0; i6--) {
            double[] dArr7 = dArr[i6];
            double d4 = dArr7[2];
            int i7 = i6 + 1;
            double[] dArr8 = dArr[i7];
            double d5 = d4 / dArr8[1];
            dArr7[1] = dArr7[1] - (dArr8[0] * d5);
            dArr7[2] = 0.0d;
            dArr2[i6] = dArr2[i6] - (d5 * dArr2[i7]);
        }
        ArrayList<Double> arrayList = new ArrayList<>(length);
        for (int i8 = 0; i8 < length; i8++) {
            arrayList.add(Double.valueOf(dArr2[i8] / dArr[i8][1]));
        }
        return arrayList;
    }
}
