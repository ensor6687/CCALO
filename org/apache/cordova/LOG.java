package org.apache.cordova;

import qe.AbstractC0283bU;
import qe.Bf;
import qe.C0290cX;
import qe.C0300eb;
import qe.C0333iU;
import qe.C0470xS;
import qe.C0478xe;
import qe.C0495yd;
import qe.C0520zr;
import qe.GZ;
import qe.LX;
import qe.ServiceConnectionC0361kT;
import qe.TL;
import qe.Xr;
import qe.ZK;
import qe.qd;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class LOG {
    public static final int DEBUG = 3;
    public static final int ERROR = 6;
    public static final int INFO = 4;
    public static int LOGLEVEL = 6;
    public static final int VERBOSE = 2;
    public static final int WARN = 5;

    public static void d(String str, String str2) {
        int i = LOGLEVEL;
    }

    public static void d(String str, String str2, Throwable th) {
        int i = LOGLEVEL;
    }

    public static void d(String str, String str2, Object... objArr) {
        if (3 >= LOGLEVEL) {
            String.format(str2, objArr);
        }
    }

    public static void e(String str, String str2) {
        int i = LOGLEVEL;
    }

    public static void e(String str, String str2, Throwable th) {
        int i = LOGLEVEL;
    }

    public static void e(String str, String str2, Object... objArr) {
        if (6 >= LOGLEVEL) {
            String.format(str2, objArr);
        }
    }

    public static void i(String str, String str2) {
        int i = LOGLEVEL;
    }

    public static void i(String str, String str2, Throwable th) {
        int i = LOGLEVEL;
    }

    public static void i(String str, String str2, Object... objArr) {
        if (4 >= LOGLEVEL) {
            String.format(str2, objArr);
        }
    }

    public static boolean isLoggable(int i) {
        return i >= LOGLEVEL;
    }

    public static void setLogLevel(int i) {
        LOGLEVEL = i;
        short sUU = (short) (GZ.UU() ^ 10212);
        int[] iArr = new int["+)&PC\u001bqD@.)EM\u001ed\u001dahU ^L".length()];
        Xr xr = new Xr("+)&PC\u001bqD@.)EM\u001ed\u001dahU ^L");
        int i2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s = C0495yd.UU[i2 % C0495yd.UU.length];
            int i3 = (sUU & sUU) + (sUU | sUU) + i2;
            int i4 = (s | i3) & ((~s) | (~i3));
            iArr[i2] = abstractC0283bUUU.kj((i4 & iBj) + (i4 | iBj));
            i2++;
        }
        String str = new String(iArr, 0, i2) + i;
        LX.pU("Hb\u000e7A\u000fzT\u0018g", (short) (ZK.UU() ^ 4281), (short) (ZK.UU() ^ 26454));
    }

    public static void setLogLevel(String str) {
        int iUU = C0333iU.UU();
        if (C0470xS.UU("fVdUch[", (short) ((iUU | 4527) & ((~iUU) | (~4527)))).equals(str)) {
            LOGLEVEL = 2;
        } else {
            int iUU2 = C0333iU.UU();
            short s = (short) (((~9480) & iUU2) | ((~iUU2) & 9480));
            int iUU3 = C0333iU.UU();
            if (ServiceConnectionC0361kT.XU("*,*>1", s, (short) (((~22285) & iUU3) | ((~iUU3) & 22285))).equals(str)) {
                LOGLEVEL = 3;
            } else {
                short sUU = (short) (GZ.UU() ^ 5529);
                int iUU4 = GZ.UU();
                if (TL.JU("6 \u0013^", sUU, (short) ((iUU4 | 11557) & ((~iUU4) | (~11557)))).equals(str)) {
                    LOGLEVEL = 4;
                } else if (C0520zr.VU("1j\u001a.", (short) (Bf.UU() ^ (-3255))).equals(str)) {
                    LOGLEVEL = 5;
                } else {
                    int iUU5 = GZ.UU();
                    if (ServiceConnectionC0361kT.gU("kwvrt", (short) ((iUU5 | 21969) & ((~iUU5) | (~21969)))).equals(str)) {
                        LOGLEVEL = 6;
                    }
                }
            }
        }
        short sUU2 = (short) (qd.UU() ^ (-10427));
        int[] iArr = new int["0TLXPQUM\u0005PRI\u0001LDTBHzNHw".length()];
        Xr xr = new Xr("0TLXPQUM\u0005PRI\u0001LDTBHzNHw");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i2 = (sUU2 & sUU2) + (sUU2 | sUU2) + i;
            iArr[i] = abstractC0283bUUU.kj((i2 & iBj) + (i2 | iBj));
            i++;
        }
        StringBuilder sbAppend = new StringBuilder(new String(iArr, 0, i)).append(str);
        int iUU6 = GZ.UU();
        StringBuilder sbAppend2 = sbAppend.append(C0300eb.QU("[", (short) (((~31851) & iUU6) | ((~iUU6) & 31851)))).append(LOGLEVEL);
        int iUU7 = C0478xe.UU();
        short s2 = (short) (((~(-21517)) & iUU7) | ((~iUU7) & (-21517)));
        int iUU8 = C0478xe.UU();
        sbAppend2.append(C0290cX.uU("_", s2, (short) (((~(-5331)) & iUU8) | ((~iUU8) & (-5331))))).toString();
        int iUU9 = qd.UU();
        short s3 = (short) ((iUU9 | (-11922)) & ((~iUU9) | (~(-11922))));
        int[] iArr2 = new int["T\u0002\u0006x\u0005\rxd\t\u0002".length()];
        Xr xr2 = new Xr("T\u0002\u0006x\u0005\rxd\t\u0002");
        int i3 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            short s4 = s3;
            int i4 = s3;
            while (i4 != 0) {
                int i5 = s4 ^ i4;
                i4 = (s4 & i4) << 1;
                s4 = i5 == true ? 1 : 0;
            }
            int i6 = s3;
            while (i6 != 0) {
                int i7 = s4 ^ i6;
                i6 = (s4 & i6) << 1;
                s4 = i7 == true ? 1 : 0;
            }
            int i8 = i3;
            while (i8 != 0) {
                int i9 = s4 ^ i8;
                i8 = (s4 & i8) << 1;
                s4 = i9 == true ? 1 : 0;
            }
            iArr2[i3] = abstractC0283bUUU2.kj(iBj2 - s4);
            i3 = (i3 & 1) + (i3 | 1);
        }
        new String(iArr2, 0, i3);
    }

    public static void v(String str, String str2) {
        int i = LOGLEVEL;
    }

    public static void v(String str, String str2, Throwable th) {
        int i = LOGLEVEL;
    }

    public static void v(String str, String str2, Object... objArr) {
        if (2 >= LOGLEVEL) {
            String.format(str2, objArr);
        }
    }

    public static void w(String str, String str2) {
        int i = LOGLEVEL;
    }

    public static void w(String str, String str2, Throwable th) {
        int i = LOGLEVEL;
    }

    public static void w(String str, String str2, Object... objArr) {
        if (5 >= LOGLEVEL) {
            String.format(str2, objArr);
        }
    }

    public static void w(String str, Throwable th) {
        int i = LOGLEVEL;
    }
}
