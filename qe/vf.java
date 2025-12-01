package qe;

import android.os.Build;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class vf {
    public static int UU(String str, int i, int i2) {
        int i3;
        try {
            i3 = Integer.parseInt((String) C0508zP.cxz(211178, str, Integer.valueOf(i), Integer.valueOf(i2), "", false, false, false, true));
        } catch (NumberFormatException unused) {
        }
        if (i3 <= 0 || i3 > 65535) {
            return -1;
        }
        return i3;
    }

    public static int bU(int i, yb ybVar, int i2, int i3, int[] iArr) throws Throwable {
        HashSet hashSet = new HashSet();
        if (Build.VERSION.SDK_INT < (661642813 ^ 661642784)) {
            int i4 = ((~(-2074250114)) & 2074264683) | ((~2074264683) & (-2074250114));
            int iUU = GZ.UU();
            int i5 = (iUU | (-768022881)) & ((~iUU) | (~(-768022881)));
            short sUU = (short) (qd.UU() ^ i4);
            int iUU2 = qd.UU();
            C0305fN.gU(hashSet, TL.JU("eu\"iHb\fMW@PjB", sUU, (short) ((iUU2 | i5) & ((~iUU2) | (~i5)))), i2);
            C0305fN.gU(hashSet, C0520zr.VU("*5Ev#9X \bV\u0016+\tL", (short) (C0333iU.UU() ^ (C0478xe.UU() ^ 239396774))), i2);
        }
        C0440ud.kU(hashSet, i2);
        if (iArr != null) {
            Iterator it2 = hashSet.iterator();
            while (it2.hasNext()) {
                Integer num = (Integer) it2.next();
                int length = iArr.length;
                int i6 = 0;
                while (true) {
                    if (i6 < length) {
                        if (num.intValue() == iArr[i6]) {
                            it2.remove();
                            break;
                        }
                        i6++;
                    }
                }
            }
        }
        int iUU3 = C0224Hx.UU(i3, i2, C0224Hx.UU(i3, i2, i, ybVar, false), ybVar, true);
        Iterator it3 = hashSet.iterator();
        while (it3.hasNext()) {
            iUU3 = C0224Hx.UU(((Integer) it3.next()).intValue(), i2, iUU3, ybVar, true);
        }
        return (iUU3 + 2) - (iUU3 & 2);
    }
}
