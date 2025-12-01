package qe;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class Xe {
    private static long bU = 228148987475214899L;
    private static long kU = 5146927047395906575L;
    private static long xU = 5582927537046910392L;
    private static long XU = 3159266314175059782L;
    private static long uU = 6351024575693641937L;
    private static long BU = 4913291716196339463L;
    private static long GU = 5995996358563834010L;
    private static long qU = 1272011148342920904L;
    private static long pU = 2253166936224405132L;
    private static long JU = 839733219016764802L;
    private static long gU = 2407428946511586596L;
    private static long KU = 3561953693794658392L;
    private static long PU = 2931276853504806957L;
    private static long vU = 6384720775298444904L;
    private static long VU = 8310736664968133399L;
    private static long QU = 8181434982847593460L;
    private static volatile boolean iU = false;
    private static long jU = 16;
    private static int UU = 0;
    private static final Object IU = new Object();

    private static void KU(int i, long j) {
        switch (i) {
            case 0:
                bU = j;
                break;
            case 1:
                kU = j;
                break;
            case 2:
                xU = j;
                break;
            case 3:
                XU = j;
                break;
            case 4:
                uU = j;
                break;
            case 5:
                BU = j;
                break;
            case 6:
                GU = j;
                break;
            case 7:
                qU = j;
                break;
            case 8:
                pU = j;
                break;
            case 9:
                JU = j;
                break;
            case 10:
                gU = j;
                break;
            case 11:
                KU = j;
                break;
            case 12:
                PU = j;
                break;
            case 13:
                vU = j;
                break;
            case 14:
                VU = j;
                break;
            case 15:
                QU = j;
                break;
        }
    }

    public static int UU() {
        if (!iU) {
            synchronized (IU) {
                if (!iU) {
                    try {
                        Float.parseFloat("");
                        jU = 1L;
                    } catch (Exception e) {
                        long j = 42;
                        while (j < 52) {
                            jU = kU();
                            long j2 = 1;
                            while (j2 != 0) {
                                long j3 = j ^ j2;
                                j2 = (j & j2) << 1;
                                j = j3;
                            }
                        }
                    }
                    iU = true;
                }
            }
        }
        return (int) jU;
    }

    public static long bU() {
        if (!iU) {
            synchronized (IU) {
                if (!iU) {
                    try {
                        Float.parseFloat("");
                        jU = 1L;
                    } catch (Exception e) {
                        long j = 33;
                        while (j < 43) {
                            jU = kU();
                            long j2 = 1;
                            while (j2 != 0) {
                                long j3 = j ^ j2;
                                j2 = (j & j2) << 1;
                                j = j3;
                            }
                        }
                    }
                    iU = true;
                }
            }
        }
        return jU;
    }

    private static long gU(int i) {
        switch (i) {
            case 0:
                return bU;
            case 1:
                return kU;
            case 2:
                return xU;
            case 3:
                return XU;
            case 4:
                return uU;
            case 5:
                return BU;
            case 6:
                return GU;
            case 7:
                return qU;
            case 8:
                return pU;
            case 9:
                return JU;
            case 10:
                return gU;
            case 11:
                return KU;
            case 12:
                return PU;
            case 13:
                return vU;
            case 14:
                return VU;
            case 15:
                return QU;
            default:
                return 0L;
        }
    }

    private static long kU() {
        long jGU = gU(UU);
        int i = UU + 1;
        int i2 = (i + 15) - (i | 15);
        UU = i2;
        long jGU2 = gU(i2);
        long j = jGU2 ^ (jGU2 << 31);
        int i3 = UU;
        long j2 = ((~jGU) & j) | ((~j) & jGU);
        long j3 = j >> 11;
        KU(i3, ((j2 | j3) & ((~j2) | (~j3))) ^ (jGU >> 30));
        String strValueOf = String.valueOf(jGU);
        if (IU.getClass() == Xe.class) {
            return 59835399333L;
        }
        try {
            return strValueOf.getBytes(" ").length * 9513571251110L;
        } catch (Exception e) {
            return gU(UU) * 1181783497276652981L;
        }
    }
}
