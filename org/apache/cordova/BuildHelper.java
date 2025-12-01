package org.apache.cordova;

import android.content.Context;
import qe.AbstractC0283bU;
import qe.Bf;
import qe.C0290cX;
import qe.C0333iU;
import qe.C0368kv;
import qe.C0470xS;
import qe.C0495yd;
import qe.GZ;
import qe.KK;
import qe.LK;
import qe.Xr;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class BuildHelper {
    private static String TAG = "";

    static {
        String str = TAG;
        short sUU = (short) (Bf.UU() ^ (-3154));
        int iUU = Bf.UU();
        TAG = C0290cX.uU("h\u001b\u000e\u0010\u0007i\u0006\f\u000f\u0003\u000f", sUU, (short) (((~(-16801)) & iUU) | ((~iUU) & (-16801))));
    }

    public static Object getBuildConfigValue(Context context, String str) {
        try {
            StringBuilder sbAppend = new StringBuilder().append(context.getClass().getPackage().getName());
            int iUU = Bf.UU();
            return Class.forName(sbAppend.append(C0470xS.bU("/DxmqjJwwpts", (short) ((iUU | (-8457)) & ((~iUU) | (~(-8457)))))).toString()).getField(str).get(null);
        } catch (ClassNotFoundException e) {
            String str2 = TAG;
            short sUU = (short) (GZ.UU() ^ 30452);
            int iUU2 = GZ.UU();
            LOG.d(str2, C0368kv.BU(" :.0;5pFBs<;KwMB@{\u001fSHLE%RRKON\u0014\tS^\faVXc\u0011Th]aj\u0017obnc\u001c>LS?", sUU, (short) (((~22566) & iUU2) | ((~iUU2) & 22566))));
            e.printStackTrace();
            return null;
        } catch (IllegalAccessException e2) {
            String str3 = TAG;
            int iUU3 = KK.UU();
            short s = (short) ((iUU3 | (-18391)) & ((~iUU3) | (~(-18391))));
            int[] iArr = new int["?ad\\aZh\u001b?`cdut$H~hmw~r{yH-\\t\u00078\b3\u0007\b\u0002\u0006\u000f9};\u0012\u0012\u0002\u0003\u000eA\u0019\u0016\b\t\u000eU".length()];
            Xr xr = new Xr("?ad\\aZh\u001b?`cdut$H~hmw~r{yH-\\t\u00078\b3\u0007\b\u0002\u0006\u000f9};\u0012\u0012\u0002\u0003\u000eA\u0019\u0016\b\t\u000eU");
            short s2 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                iArr[s2] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (s ^ s2));
                int i = 1;
                while (i != 0) {
                    int i2 = s2 ^ i;
                    i = (s2 & i) << 1;
                    s2 = i2 == true ? 1 : 0;
                }
            }
            LOG.d(str3, new String(iArr, 0, s2));
            e2.printStackTrace();
            return null;
        } catch (NoSuchFieldException unused) {
            String str4 = TAG;
            StringBuilder sbAppend2 = new StringBuilder().append(str);
            int iUU4 = Bf.UU();
            short s3 = (short) (((~(-18091)) & iUU4) | ((~iUU4) & (-18091)));
            int iUU5 = Bf.UU();
            LOG.d(str4, sbAppend2.append(LK.qU("\u0003p\u000f\u001e\t^\u0006EbCn}#t\u0014\"\u0004/y)wYkt2\u0018$TaQ(E\u001dnE;K!=\u001a.]!Fj8", s3, (short) (((~(-24862)) & iUU5) | ((~iUU5) & (-24862))))).toString());
            return null;
        } catch (NullPointerException e3) {
            String str5 = TAG;
            int iUU6 = C0333iU.UU();
            short s4 = (short) (((~29366) & iUU6) | ((~iUU6) & 29366));
            int iUU7 = C0333iU.UU();
            short s5 = (short) ((iUU7 | 5139) & ((~iUU7) | (~5139)));
            int[] iArr2 = new int["\u00034sED\u007fMRtE\ntG&,\u0002t/~t\n\u001af\u0004i\u001e0_Kxh\b\u0006\"W\u000fpU\u000bFY\u007f:-M\f:.T/".length()];
            Xr xr2 = new Xr("\u00034sED\u007fMRtE\ntG&,\u0002t/~t\n\u001af\u0004i\u001e0_Kxh\b\u0006\"W\u000fpU\u000bFY\u007f:-M\f:.T/");
            short s6 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj = abstractC0283bUUU2.bj(iHm2);
                short s7 = C0495yd.UU[s6 % C0495yd.UU.length];
                short s8 = s4;
                int i3 = s4;
                while (i3 != 0) {
                    int i4 = s8 ^ i3;
                    i3 = (s8 & i3) << 1;
                    s8 = i4 == true ? 1 : 0;
                }
                int i5 = s6 * s5;
                while (i5 != 0) {
                    int i6 = s8 ^ i5;
                    i5 = (s8 & i5) << 1;
                    s8 = i6 == true ? 1 : 0;
                }
                iArr2[s6] = abstractC0283bUUU2.kj((((~s8) & s7) | ((~s7) & s8)) + iBj);
                int i7 = 1;
                while (i7 != 0) {
                    int i8 = s6 ^ i7;
                    i7 = (s6 & i7) << 1;
                    s6 = i8 == true ? 1 : 0;
                }
            }
            LOG.d(str5, new String(iArr2, 0, s6));
            e3.printStackTrace();
            return null;
        }
    }
}
