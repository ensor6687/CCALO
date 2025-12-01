package com.google.zxing.oned.rss;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class RSSUtils {
    private RSSUtils() {
    }

    public static int getRSSvalue(int[] iArr, int i, boolean z) {
        int length = iArr.length;
        int i2 = 0;
        for (int i3 : iArr) {
            i2 += i3;
        }
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            int i7 = length - 1;
            if (i4 >= i7) {
                return i5;
            }
            int i8 = 1;
            int i9 = 1 << i4;
            i6 |= i9;
            while (i8 < iArr[i4]) {
                int i10 = i2 - i8;
                int i11 = length - i4;
                int i12 = i11 - 2;
                int iCombins = combins(i10 - 1, i12);
                if (z && i6 == 0) {
                    int i13 = i11 - 1;
                    if (i10 - i13 >= i13) {
                        iCombins -= combins(i10 - i11, i12);
                    }
                }
                if (i11 - 1 > 1) {
                    int iCombins2 = 0;
                    for (int i14 = i10 - i12; i14 > i; i14--) {
                        iCombins2 += combins((i10 - i14) - 1, i11 - 3);
                    }
                    iCombins -= iCombins2 * (i7 - i4);
                } else if (i10 > i) {
                    iCombins--;
                }
                i5 += iCombins;
                i8++;
                i6 &= ~i9;
            }
            i2 -= i8;
            i4++;
        }
    }

    private static int combins(int i, int i2) {
        int i3 = i - i2;
        if (i3 > i2) {
            i3 = i2;
            i2 = i3;
        }
        int i4 = 1;
        int i5 = 1;
        while (i > i2) {
            i4 *= i;
            if (i5 <= i3) {
                i4 /= i5;
                i5++;
            }
            i--;
        }
        while (i5 <= i3) {
            i4 /= i5;
            i5++;
        }
        return i4;
    }
}
