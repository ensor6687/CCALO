package qe;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;

/* renamed from: qe.vK, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class C0446vK {
    public final long KU;
    public final long PU;
    public final long QU;
    public final int UU;
    public final long VU;
    public final int bU;
    public final int gU;
    public final int kU;
    public final long vU;
    public final long xU;

    public C0446vK(C0514zZ c0514zZ) throws IOException {
        this.kU = c0514zZ.Eb();
        this.gU = c0514zZ.Eb();
        this.VU = c0514zZ.Ub();
        this.KU = c0514zZ.Ub();
        this.QU = c0514zZ.Ub();
        this.xU = c0514zZ.Ub();
        this.bU = c0514zZ.Eb();
        this.UU = c0514zZ.Eb();
        this.PU = c0514zZ.Ub();
        this.vU = c0514zZ.Ub();
    }

    public static InterfaceC0314gV UU(X509TrustManager x509TrustManager) throws NoSuchMethodException, SecurityException {
        try {
            Class<?> cls = x509TrustManager.getClass();
            int iUU = GZ.UU();
            short s = (short) ((iUU | 521) & ((~iUU) | (~521)));
            int iUU2 = GZ.UU();
            short s2 = (short) (((~830) & iUU2) | ((~iUU2) & 830));
            int[] iArr = new int["R0M\u001b\u001fR1gz\u001dgrI\u0007&L\u0016}\u00048O\u0017<!%OXHXtE\u000f t\u0005".length()];
            Xr xr = new Xr("R0M\u001b\u001fR1gz\u001dgrI\u0007&L\u0016}\u00048O\u0017<!%OXHXtE\u000f t\u0005");
            int i = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                iArr[i] = abstractC0283bUUU.kj(((i * s2) ^ s) + abstractC0283bUUU.bj(iHm));
                i++;
            }
            Method declaredMethod = cls.getDeclaredMethod(new String(iArr, 0, i), X509Certificate.class);
            declaredMethod.setAccessible(true);
            return new C0266Xw(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    public static void bU() throws Throwable {
        int iUU = C0478xe.UU();
        int i = ((~(-1711900014)) & 1749888773) | ((~1749888773) & (-1711900014));
        int i2 = ((~i) & iUU) | ((~iUU) & i);
        int iUU2 = C0478xe.UU();
        Object[] objArr = new Object[0];
        int iUU3 = Xe.UU() ^ 430332275;
        int iUU4 = C0478xe.UU();
        Method declaredMethod = Class.forName(C0520zr.VU("5a\\\u000e\\", (short) (((~i2) & iUU2) | ((~iUU2) & i2)))).getDeclaredMethod(ServiceConnectionC0361kT.gU("iSBNKM", (short) (((~iUU3) & iUU4) | ((~iUU4) & iUU3))), new Class[0]);
        try {
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(null, objArr);
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    public static String kU(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = ((bArr.length * 8) + 5) / 6;
        int i = 3;
        while (i != 0) {
            int i2 = length ^ i;
            i = (length & i) << 1;
            length = i2;
        }
        int i3 = (length / 4) * 4;
        StringBuilder sb = new StringBuilder(i3);
        int i4 = 0;
        while (true) {
            int iUU = C0414qb.UU(bArr, i4);
            if (iUU < 0) {
                break;
            }
            sb.append((char) Vr.UU[iUU]);
            int i5 = 6;
            while (i5 != 0) {
                int i6 = i4 ^ i5;
                i5 = (i4 & i5) << 1;
                i4 = i6;
            }
        }
        int length2 = sb.length();
        while (length2 < i3) {
            sb.append('=');
            int i7 = 1;
            while (i7 != 0) {
                int i8 = length2 ^ i7;
                i7 = (length2 & i7) << 1;
                length2 = i8;
            }
        }
        return sb.toString();
    }
}
