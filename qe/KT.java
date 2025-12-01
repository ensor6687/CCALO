package qe;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import org.apache.cordova.CordovaWebView;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class KT implements Runnable {
    public final /* synthetic */ C0489yT UU;

    public KT(C0489yT c0489yT) {
        this.UU = c0489yT;
    }

    private Object Hpz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 4235:
                CordovaWebView cordovaWebView = this.UU.UU.webView;
                int iUU = C0333iU.UU();
                cordovaWebView.loadUrl(C0470xS.bU("OG]I\\M]U]b)gZ`Wcl$gdnadjp,rpfgflWkjwpxt\u0001v}}>\u0004wvy~\r|]\u0010\u007f\n\u0011EE\u0002\u0006\t\f\u0012KQFNOR", (short) (((~3795) & iUU) | ((~iUU) & 3795))));
                break;
        }
        return null;
    }

    public static void UU() throws Throwable {
        int iUU = qd.UU() ^ (((~(-1425845122)) & 1890206872) | ((~1890206872) & (-1425845122)));
        int iUU2 = qd.UU();
        short s = (short) ((iUU2 | iUU) & ((~iUU2) | (~iUU)));
        int[] iArr = new int["\n~Hh\b".length()];
        Xr xr = new Xr("\n~Hh\b");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s3 = s;
            int i = s;
            while (i != 0) {
                int i2 = s3 ^ i;
                i = (s3 & i) << 1;
                s3 = i2 == true ? 1 : 0;
            }
            int i3 = s;
            while (i3 != 0) {
                int i4 = s3 ^ i3;
                i3 = (s3 & i3) << 1;
                s3 = i4 == true ? 1 : 0;
            }
            iArr[s2] = abstractC0283bUUU.kj(iBj - ((s3 & s2) + (s3 | s2)));
            int i5 = 1;
            while (i5 != 0) {
                int i6 = s2 ^ i5;
                i5 = (s2 & i5) << 1;
                s2 = i6 == true ? 1 : 0;
            }
        }
        Object[] objArr = new Object[0];
        int i7 = ((~(-1099978369)) & 1099983785) | ((~1099983785) & (-1099978369));
        int iUU3 = Bf.UU() ^ (-1185710338);
        short sUU = (short) (qd.UU() ^ i7);
        int iUU4 = qd.UU();
        Method declaredMethod = Class.forName(new String(iArr, 0, s2)).getDeclaredMethod(C0388nq.GU("7)", sUU, (short) (((~iUU3) & iUU4) | ((~iUU4) & iUU3))), new Class[0]);
        try {
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(null, objArr);
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    public static List bU(C0354jx c0354jx, int i, AbstractC0454vq abstractC0454vq) {
        return (List) kpz(329603, c0354jx, Integer.valueOf(i), abstractC0454vq);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0095 A[PHI: r8
  0x0095: PHI (r8v6 qe.jx) = (r8v5 qe.jx), (r8v3 qe.jx) binds: [B:16:0x007f, B:19:0x0092] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object kpz(int r8, java.lang.Object... r9) {
        /*
            Method dump skipped, instructions count: 236
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qe.KT.kpz(int, java.lang.Object[]):java.lang.Object");
    }

    public Object mnz(int i, Object... objArr) {
        return Hpz(i, objArr);
    }

    @Override // java.lang.Runnable
    public void run() {
        Hpz(395635, new Object[0]);
    }
}
