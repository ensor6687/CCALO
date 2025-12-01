package qe;

import java.security.SecureRandom;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class KK {
    private static long UU = 8520052176292021319L;
    private static long bU = 7438178390329411371L;
    private static volatile boolean KU = false;
    private static long kU = 2;
    private static final Object gU = new Object();

    public static int UU() {
        if (!KU) {
            synchronized (gU) {
                if (!KU) {
                    try {
                        int i = new int[]{1, 3, 45, 5}[7] - 1;
                        kU = new SecureRandom().nextInt();
                    } catch (Exception e) {
                        for (long j = 55524; j < 55534; j = (j & 1) + (j | 1)) {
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
                        int i = new int[]{1, 3, 45, 5}[7] - 1;
                        kU = new SecureRandom().nextLong();
                    } catch (Exception e) {
                        for (long j = 8654; j < 8664; j = (j & 1) + (j | 1)) {
                            kU = kU();
                        }
                        KU = true;
                    }
                }
            }
        }
        return kU;
    }

    private static long kU() {
        long j = UU;
        long j2 = bU;
        long j3 = (j2 & j) + (j2 | j);
        UU = j2;
        long j4 = j ^ (j << 23);
        long j5 = j4 ^ j2;
        long j6 = j4 >> 18;
        long j7 = ((~j6) & j5) | ((~j5) & j6);
        long j8 = j2 >> 5;
        bU = (j7 | j8) & ((~j7) | (~j8));
        return KK.class.getDeclaringClass() == gU.getClass() ? j4 << ((int) j2) : j3;
    }
}
