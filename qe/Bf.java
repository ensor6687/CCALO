package qe;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class Bf {
    private static long UU = 7631498515874435891L;
    private static long bU = 4920336000975477112L;
    private static volatile boolean KU = false;
    private static long kU = 2;
    private static final Object gU = new Object();

    public static int UU() {
        if (!KU) {
            synchronized (gU) {
                if (!KU) {
                    try {
                        Integer.valueOf("3.txzt").intValue();
                        kU = 1L;
                    } catch (Exception e) {
                        long j = 311;
                        while (j < 321) {
                            kU = gU();
                            long j2 = 1;
                            while (j2 != 0) {
                                long j3 = j ^ j2;
                                j2 = (j & j2) << 1;
                                j = j3;
                            }
                        }
                        KU = true;
                    }
                }
            }
        }
        return (int) kU;
    }

    private static int bU() {
        long j = UU;
        long j2 = bU;
        UU = (6364136223846793005L * j) + ((j2 + 1) - (j2 & 1));
        long j3 = j >>> 18;
        int i = (int) ((((~j) & j3) | ((~j3) & j)) >>> 27);
        int i2 = (int) (j >>> 59);
        if (Bf.class.getMethods().length < 4) {
            i2 = (int) (i2 | 94937813634376546L);
        }
        if (i2 == 0) {
            return i;
        }
        return (-1) - (((-1) - (i >>> i2)) & ((-1) - (i << ((-i2) & 31))));
    }

    private static long gU() {
        long jBU = bU() << 32;
        long jBU2 = bU() & 4294967295L;
        return (jBU + jBU2) - (jBU & jBU2);
    }

    public static long kU() {
        if (!KU) {
            synchronized (gU) {
                if (!KU) {
                    try {
                        Integer.valueOf("3.txzt").intValue();
                        kU = 1L;
                    } catch (Exception e) {
                        for (long j = 112; j < 122; j++) {
                            kU = gU();
                        }
                        KU = true;
                    }
                }
            }
        }
        return kU;
    }
}
