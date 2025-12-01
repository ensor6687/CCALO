package qe;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class GZ {
    private static long UU = 7483832157514401345L;
    private static volatile boolean gU = false;
    private static long bU = 1;
    private static final Object kU = new Object();

    public static int UU() {
        if (!gU) {
            synchronized (kU) {
                if (!gU) {
                    try {
                        Integer.parseInt("nonint");
                        bU = 1L;
                    } catch (Exception e) {
                        for (long j = 862; j < 872; j = (j & 1) + (j | 1)) {
                            bU = kU();
                        }
                        gU = true;
                    }
                }
            }
        }
        return (int) bU;
    }

    public static long bU() {
        if (!gU) {
            synchronized (kU) {
                if (!gU) {
                    try {
                        Integer.parseInt("nonint");
                        bU = 1L;
                    } catch (Exception e) {
                        for (long j = 864; j < 874; j = (j & 1) + (j | 1)) {
                            bU = kU();
                        }
                        gU = true;
                    }
                }
            }
        }
        return bU;
    }

    private static long kU() {
        UU -= 7046029254386353131L;
        long j = UU;
        long j2 = j >> 30;
        long j3 = (((~j) & j2) | ((~j2) & j)) * (-4658895280553007687L);
        long j4 = ((j3 >> 27) ^ j3) * (-7723592293110705685L);
        if (GZ.class.isAnonymousClass()) {
            long j5 = j4 >> 25;
            return ((~j4) & j5) | ((~j5) & j4);
        }
        long j6 = j4 >> 31;
        return (j6 | j4) & ((~j6) | (~j4));
    }
}
