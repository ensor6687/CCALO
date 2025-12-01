package qe;

import android.os.SystemClock;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class Ke extends Thread {
    final /* synthetic */ kf UU;

    Ke(kf kfVar) {
        this.UU = kfVar;
    }

    public static boolean UU(C0514zZ c0514zZ) {
        int i = (2108226649 | 1843801040) & ((~2108226649) | (~1843801040));
        int i2 = (i | 273602445) & ((~i) | (~273602445));
        byte[] bArr = new byte[i2];
        if (c0514zZ.read(bArr) != i2) {
            return false;
        }
        byte b = bArr[0];
        int iUU = Xe.UU();
        if (b != (((~(-430314978)) & iUU) | ((~iUU) & (-430314978)))) {
            return false;
        }
        byte b2 = bArr[1];
        int i3 = ((~307326197) & 110010980) | ((~110010980) & 307326197);
        if (b2 != (((~350211796) & i3) | ((~i3) & 350211796))) {
            return false;
        }
        byte b3 = bArr[(823905007 | 823905005) & ((~823905007) | (~823905005))];
        int iUU2 = qd.UU();
        if (b3 != ((iUU2 | 609673137) & ((~iUU2) | (~609673137)))) {
            return false;
        }
        byte b4 = bArr[qd.UU() ^ ((1644689439 | 1179723745) & ((~1644689439) | (~1179723745)))];
        int iUU3 = GZ.UU();
        int i4 = ((~1539254044) & 1987607857) | ((~1987607857) & 1539254044);
        return b4 == ((iUU3 | i4) & ((~iUU3) | (~i4)));
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        while (true) {
            SystemClock.sleep(1793120300703789684L ^ 1793120300703789468L);
        }
    }
}
