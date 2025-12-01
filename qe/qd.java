package qe;

import java.security.SecureRandom;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class qd {
    private static long bU = 1980548971733901991L;
    private static long kU = 665441777603363039L;
    private static long gU = 4670347475323090447L;
    private static long KU = 8470240466365376417L;
    private static volatile boolean xU = false;
    private static long PU = 4;
    private static final Object QU = new Object();
    private static int[] VU = {(int) bU, (int) kU, (int) gU, (int) KU};
    private static int[] vU = new int[4];
    private static int UU = 4;

    private static long KU() {
        long jBU = bU() << 32;
        long jBU2 = (-1) - (((-1) - bU()) | ((-1) - 4294967295L));
        return (jBU + jBU2) - (jBU & jBU2);
    }

    private static void PU(int[] iArr) {
        int[] iArr2 = {1323038458, 1788940415};
        int[] iArr3 = {-845247145, -766435501};
        for (int i = 1; i <= 10; i = (i & 1) + (i | 1)) {
            int[] iArr4 = {iArr2[0] * i, iArr2[1] * i};
            int iKU = kU(iArr[1], iArr3[0]);
            int i2 = iArr4[0];
            int[] iArr5 = {iArr[1] * iArr3[0], ((~i) & i) | ((~i) & i), iArr[3] * iArr3[1], (((~i2) & iKU) | ((~iKU) & i2)) ^ iArr[0]};
            int iKU2 = kU(iArr[3], iArr3[1]);
            int i3 = iArr4[1];
            int i4 = (iKU2 | i3) & ((~iKU2) | (~i3));
            int i5 = iArr[2];
            System.arraycopy(iArr5, 0, iArr, 0, 4);
        }
    }

    public static int UU() {
        if (!xU) {
            synchronized (QU) {
                if (!xU) {
                    try {
                        String str = " ".split(" ")[12];
                        PU = new SecureRandom().nextInt();
                    } catch (Exception e) {
                        long j = 423;
                        while (j < 433) {
                            PU = KU();
                            long j2 = 1;
                            while (j2 != 0) {
                                long j3 = j ^ j2;
                                j2 = (j & j2) << 1;
                                j = j3;
                            }
                        }
                        xU = true;
                    }
                }
            }
        }
        return (int) PU;
    }

    private static int bU() {
        if (UU > 3) {
            UU = 0;
            System.arraycopy(VU, 0, vU, 0, 4);
            int[] iArr = VU;
            iArr[3] = iArr[3] + 1;
            if (VU[3] == 0) {
                int[] iArr2 = VU;
                iArr2[2] = iArr2[2] + 1;
                if (VU[2] == 0) {
                    int[] iArr3 = VU;
                    int i = iArr3[1];
                    int i2 = 1;
                    while (i2 != 0) {
                        int i3 = i ^ i2;
                        i2 = (i & i2) << 1;
                        i = i3;
                    }
                    iArr3[1] = i;
                    if (VU[1] == 0) {
                        int[] iArr4 = VU;
                        iArr4[0] = iArr4[0] + 1;
                    }
                }
            }
            PU(vU);
        }
        if (qd.class.toString().equals("C0129_&2.")) {
            return vU[UU];
        }
        int[] iArr5 = vU;
        int i4 = UU;
        int i5 = 1;
        int i6 = i4;
        while (i5 != 0) {
            int i7 = i6 ^ i5;
            i5 = (i6 & i5) << 1;
            i6 = i7;
        }
        UU = i6;
        return iArr5[i4];
    }

    public static long gU() {
        if (!xU) {
            synchronized (QU) {
                if (!xU) {
                    try {
                        String str = " ".split(" ")[12];
                        PU = new SecureRandom().nextLong();
                    } catch (Exception e) {
                        long j = 946;
                        while (j < 956) {
                            PU = KU();
                            long j2 = 1;
                            while (j2 != 0) {
                                long j3 = j ^ j2;
                                j2 = (j & j2) << 1;
                                j = j3;
                            }
                        }
                        xU = true;
                    }
                }
            }
        }
        return PU;
    }

    private static int kU(int i, int i2) {
        return (int) ((i * i2) >> 32);
    }
}
