package qe;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class ZK {
    private static long UU = 3181867587735824187L;
    private static long bU = 3705631397328907754L;
    private static volatile boolean KU = false;
    private static long kU = 2;
    private static final Object gU = new Object();

    public static int UU() {
        if (!KU) {
            synchronized (gU) {
                if (!KU) {
                    try {
                        int i = new int[4][8];
                        kU = (int) Math.random();
                    } catch (Exception e) {
                        for (long j = 0; j < 10; j = (j & 1) + (j | 1)) {
                            kU = kU();
                        }
                        KU = true;
                    }
                }
            }
        }
        return (int) kU;
    }

    public static long bU() {
        if (!KU) {
            synchronized (gU) {
                if (!KU) {
                    try {
                        int i = new int[4][8];
                        kU = (long) Math.random();
                    } catch (Exception e) {
                        for (long j = 0; j < 10; j = (j & 1) + (j | 1)) {
                            kU = kU();
                        }
                        KU = true;
                    }
                }
            }
        }
        return kU;
    }

    private static long gU(long j, int i) {
        return (j << i) | (j >> (64 - i));
    }

    private static long kU() {
        long j = UU;
        long j2 = bU;
        long j3 = j + j2;
        long j4 = ((~j) & j2) | ((~j2) & j);
        long jGU = gU(j, 55);
        long j5 = ((~j4) & jGU) | ((~jGU) & j4);
        long j6 = j4 << 14;
        UU = (j5 | j6) & ((~j5) | (~j6));
        bU = gU(j4, 36);
        return ZK.class.isInterface() ? ((~j4) & j) | ((~j) & j4) : j3;
    }
}
