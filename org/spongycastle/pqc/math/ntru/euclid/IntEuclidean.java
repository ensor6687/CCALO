package org.spongycastle.pqc.math.ntru.euclid;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class IntEuclidean {
    public int gcd;
    public int x;
    public int y;

    private IntEuclidean() {
    }

    public static IntEuclidean calculate(int i, int i2) {
        int i3 = 0;
        int i4 = 1;
        int i5 = 1;
        int i6 = 0;
        while (i2 != 0) {
            int i7 = i / i2;
            int i8 = i % i2;
            int i9 = i5 - (i7 * i6);
            i = i2;
            i2 = i8;
            int i10 = i4;
            i4 = i3 - (i7 * i4);
            i3 = i10;
            i5 = i6;
            i6 = i9;
        }
        IntEuclidean intEuclidean = new IntEuclidean();
        intEuclidean.x = i5;
        intEuclidean.y = i3;
        intEuclidean.gcd = i;
        return intEuclidean;
    }
}
