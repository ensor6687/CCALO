package qe;

import org.apache.cordova.CordovaWebView;

/* renamed from: qe.zT, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class RunnableC0510zT implements Runnable {
    public final /* synthetic */ C0489yT UU;

    public RunnableC0510zT(C0489yT c0489yT) {
        this.UU = c0489yT;
    }

    public static boolean kU() {
        int i = (1266432694 | 414964905) & ((~1266432694) | (~414964905));
        int i2 = ((~(-1405595945)) & i) | ((~i) & (-1405595945));
        int iUU = Xe.UU() ^ 430330050;
        int iUU2 = KK.UU();
        String strKU = VL.KU(XW.jU("D87\f}\u007f}k*V\be607B\u0003", (short) ((iUU2 | i2) & ((~iUU2) | (~i2))), (short) (KK.UU() ^ iUU)));
        int i3 = (1064890175 | (-1064877411)) & ((~1064890175) | (~(-1064877411)));
        int iUU3 = Xe.UU();
        return strKU.contains(uq.vU("\u0003\u0001?2?@I@\u000b", (short) (((~i3) & iUU3) | ((~iUU3) & i3))));
    }

    private Object pxz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 4235:
                CordovaWebView cordovaWebView = this.UU.UU.webView;
                int iUU = qd.UU();
                short s = (short) (((~(-22511)) & iUU) | ((~iUU) & (-22511)));
                int iUU2 = qd.UU();
                short s2 = (short) ((iUU2 | (-23871)) & ((~iUU2) | (~(-23871))));
                int[] iArr = new int["HG(>\u001c72tG\u0017(1\u000f?\u00017\u000b-[#wtB\u0013\u0004*;c$o9\n\u001f\u001eg_#U{R\u0013%ozj\tR<\f\u0005\u001fJG\u0002V\b\u0007q\u001cp2\u007fP\u0010\u0003n<".length()];
                Xr xr = new Xr("HG(>\u001c72tG\u0017(1\u000f?\u00017\u000b-[#wtB\u0013\u0004*;c$o9\n\u001f\u001eg_#U{R\u0013%ozj\tR<\f\u0005\u001fJG\u0002V\b\u0007q\u001cp2\u007fP\u0010\u0003n<");
                int i2 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    int i3 = i2 * s2;
                    iArr[i2] = abstractC0283bUUU.kj(iBj - (((~s) & i3) | ((~i3) & s)));
                    i2++;
                }
                cordovaWebView.loadUrl(new String(iArr, 0, i2));
                break;
        }
        return null;
    }

    public static Object wxz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 2:
                String[] strArr = (String[]) objArr[0];
                String str = (String) objArr[1];
                int length = strArr.length;
                int i2 = (length & (-2)) + (length | (-2));
                while (i2 >= 0) {
                    if (str.equalsIgnoreCase(strArr[i2])) {
                        int i3 = 1;
                        while (i3 != 0) {
                            int i4 = i2 ^ i3;
                            i3 = (i2 & i3) << 1;
                            i2 = i4;
                        }
                        return strArr[i2];
                    }
                    i2 = (i2 & (-2)) + (i2 | (-2));
                }
                return null;
            default:
                return null;
        }
    }

    public Object mnz(int i, Object... objArr) {
        return pxz(i, objArr);
    }

    @Override // java.lang.Runnable
    public void run() {
        pxz(405935, new Object[0]);
    }
}
