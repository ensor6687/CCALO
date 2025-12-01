package qe;

import org.apache.cordova.CordovaWebView;

/* renamed from: qe.xT, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class RunnableC0471xT implements Runnable {
    public final /* synthetic */ float UU;
    public final /* synthetic */ C0489yT bU;

    public RunnableC0471xT(C0489yT c0489yT, float f) {
        this.bU = c0489yT;
        this.UU = f;
    }

    public static void KU(int i) {
        if (i > UX.bU) {
            C0256Tk.bU = i;
        } else {
            C0262Vx.UU = UX.bU;
        }
    }

    public static void bU(float f) {
        if (f > 0.0f) {
            float f2 = C0332iK.UU + f;
            int iUU = C0478xe.UU();
            C0332iK.UU = f2 % Float.intBitsToFloat(((~1287972551) & iUU) | ((~iUU) & 1287972551));
        }
    }

    private Object zXz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 4235:
                CordovaWebView cordovaWebView = this.bU.UU.webView;
                short sUU = (short) (ZK.UU() ^ 27397);
                int iUU = ZK.UU();
                short s = (short) ((iUU | 26866) & ((~iUU) | (~26866)));
                int[] iArr = new int["|t\u000bv\nz\u000b\u0003\u000b\u0010V\u0015\b\u000e\u0005\u0011\u001aQ\u0015\u0012\u001c\u000f\u0012\u0018\u001eY \u001e\u0014\u0015\u0014\u001a\u0005\u0019\u0018%\u001e&\".$++k1%$',:*\u000b=-7>rr?;B4\u0013x~s".length()];
                Xr xr = new Xr("|t\u000bv\nz\u000b\u0003\u000b\u0010V\u0015\b\u000e\u0005\u0011\u001aQ\u0015\u0012\u001c\u000f\u0012\u0018\u001eY \u001e\u0014\u0015\u0014\u001a\u0005\u0019\u0018%\u001e&\".$++k1%$',:*\u000b=-7>rr?;B4\u0013x~s");
                int i2 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    short s2 = sUU;
                    int i3 = i2;
                    while (i3 != 0) {
                        int i4 = s2 ^ i3;
                        i3 = (s2 & i3) << 1;
                        s2 = i4 == true ? 1 : 0;
                    }
                    iArr[i2] = abstractC0283bUUU.kj((iBj - s2) - s);
                    int i5 = 1;
                    while (i5 != 0) {
                        int i6 = i2 ^ i5;
                        i5 = (i2 & i5) << 1;
                        i2 = i6;
                    }
                }
                cordovaWebView.loadUrl(new String(iArr, 0, i2) + this.UU + QS.PU("X", (short) (Xe.UU() ^ (-4516))));
                break;
        }
        return null;
    }

    public Object mnz(int i, Object... objArr) {
        return zXz(i, objArr);
    }

    @Override // java.lang.Runnable
    public void run() {
        zXz(189635, new Object[0]);
    }
}
