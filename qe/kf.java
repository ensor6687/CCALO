package qe;

import android.os.SystemClock;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class kf extends Thread {
    public static double UU = 0.0d;

    public static void vU() {
        int iUU = KK.UU();
        String strXU = Lq.xU(".`NuT&I`\u0012\u0018\u0012t\u001d\u001e\u0002\u001aWatge#<Ho'!\u0013$Jt\u0010?", (short) (C0478xe.UU() ^ ((iUU | (-377020917)) & ((~iUU) | (~(-377020917))))));
        int i = (((~532718814) & 1579047878) | ((~1579047878) & 532718814)) ^ (-1105121815);
        int i2 = 1252773775 ^ 60270735;
        int i3 = ((~(-1228694111)) & i2) | ((~i2) & (-1228694111));
        int iUU2 = qd.UU();
        short s = (short) ((iUU2 | i) & ((~iUU2) | (~i)));
        int iUU3 = qd.UU();
        Kq.kU(strXU, LX.pU("\u0010\u000f\u0014\u0007g)\u0011W\u0012\u000b\u0018", s, (short) ((iUU3 | i3) & ((~iUU3) | (~i3)))));
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        while (true) {
            SystemClock.sleep(1L);
            new Ke(this).start();
        }
    }
}
