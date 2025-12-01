package qe;

/* renamed from: qe.xe, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class C0478xe {
    private static long bU = 1868343560109015987L;
    private static volatile boolean PU = false;
    private static long kU = 1;
    private static final Object KU = new Object();
    private static long[] gU = new long[312];
    private static int UU = 313;

    public static int UU() {
        if (!PU) {
            synchronized (KU) {
                if (!PU) {
                    try {
                        int i = 1 / 0;
                        kU = (int) Math.random();
                    } catch (Exception e) {
                        long j = 144;
                        while (j < 154) {
                            kU = kU();
                            long j2 = 1;
                            while (j2 != 0) {
                                long j3 = j ^ j2;
                                j2 = (j & j2) << 1;
                                j = j3;
                            }
                        }
                        PU = true;
                    }
                }
            }
        }
        return (int) kU;
    }

    public static long bU() {
        if (!PU) {
            synchronized (KU) {
                if (!PU) {
                    try {
                        int i = 1 / 0;
                        kU = (long) Math.random();
                    } catch (Exception e) {
                        long j = 562;
                        while (j < 572) {
                            kU = kU();
                            long j2 = 1;
                            while (j2 != 0) {
                                long j3 = j ^ j2;
                                j2 = (j & j2) << 1;
                                j = j3;
                            }
                        }
                        PU = true;
                    }
                }
            }
        }
        return kU;
    }

    private static long kU() {
        long j;
        long[] jArr = {0, -5403634167711393303L};
        int i = 312;
        if (UU >= 312) {
            int i2 = 1;
            if (UU == 313) {
                gU[0] = bU;
                UU = 1;
                while (UU < i) {
                    long[] jArr2 = gU;
                    int i3 = UU;
                    long j2 = gU[UU - i2];
                    long[] jArr3 = gU;
                    int i4 = UU;
                    long j3 = jArr3[(i4 & (-1)) + (i4 | (-1))] >> 62;
                    jArr2[i3] = (((j2 | j3) & ((~j2) | (~j3))) * 6364136223846793005L) + UU;
                    int i5 = UU;
                    UU = (i5 & 1) + (i5 | 1);
                    i = 312;
                    i2 = 1;
                }
            }
            int i6 = 0;
            while (true) {
                j = 2147483647L;
                if (i6 >= 156) {
                    break;
                }
                long j4 = (-1) - (((-1) - gU[i6]) | ((-1) - (-2147483648L)));
                long j5 = gU[1 + i6];
                long j6 = (-1) - (((-1) - ((j5 + 2147483647L) - (j5 | 2147483647L))) & ((-1) - j4));
                gU[i6] = jArr[(int) (j6 & 1)] ^ (gU[156 + i6] ^ (j6 >> 1));
                int i7 = 1;
                while (i7 != 0) {
                    int i8 = i6 ^ i7;
                    i7 = (i6 & i7) << 1;
                    i6 = i8;
                }
            }
            while (i6 < 311) {
                long j7 = (-1) - (((-1) - ((-1) - (((-1) - gU[i6]) | ((-1) - (-2147483648L))))) & ((-1) - ((-1) - (((-1) - gU[(i6 & 1) + (1 | i6)]) | ((-1) - j)))));
                long[] jArr4 = gU;
                long[] jArr5 = gU;
                int i9 = -156;
                int i10 = i6;
                while (i9 != 0) {
                    int i11 = i10 ^ i9;
                    i9 = (i10 & i9) << 1;
                    i10 = i11;
                }
                long j8 = jArr5[i10] ^ (j7 >> 1);
                long j9 = jArr[(int) ((j7 + 1) - (j7 | 1))];
                jArr4[i6] = (j8 | j9) & ((~j8) | (~j9));
                i6++;
                j = 2147483647L;
            }
            long j10 = (-1) - (((-1) - (gU[311] & (-2147483648L))) & ((-1) - ((-1) - (((-1) - gU[0]) | ((-1) - 2147483647L)))));
            long[] jArr6 = gU;
            long j11 = gU[155];
            long j12 = j10 >> 1;
            long j13 = (j11 | j12) & ((~j11) | (~j12));
            long j14 = jArr[(int) ((1 + j10) - (1 | j10))];
            jArr6[311] = ((~j14) & j13) | ((~j13) & j14);
            UU = 0;
        }
        long[] jArr7 = gU;
        int i12 = UU;
        int i13 = 1;
        int i14 = i12;
        while (i13 != 0) {
            int i15 = i14 ^ i13;
            i13 = (i14 & i13) << 1;
            i14 = i15;
        }
        UU = i14;
        long j15 = jArr7[i12];
        long j16 = (j15 >> 29) & 6148914691236517205L;
        long j17 = (j16 | j15) & ((~j16) | (~j15));
        long j18 = (j17 << 17) & 8202884508482404352L;
        long j19 = (j17 | j18) & ((~j17) | (~j18));
        long j20 = (-1) - (((-1) - (j19 << 37)) | ((-1) - (-2270628950310912L)));
        long j21 = (j19 | j20) & ((~j19) | (~j20));
        long j22 = j21 >> 43;
        long j23 = (j21 | j22) & ((~j21) | (~j22));
        if (!C0478xe.class.isInstance(KU.getClass())) {
            return j23;
        }
        long j24 = j23 >> 8;
        return (j24 | j23) & ((~j24) | (~j23));
    }
}
