package qe;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class YL extends C0403pw {
    public final /* synthetic */ Socket QU;

    public YL(Socket socket) {
        this.QU = socket;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v45, types: [int] */
    private Object yGz(int i, Object... objArr) throws IOException {
        SocketTimeoutException socketTimeoutException = null;
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 14:
                IOException iOException = (IOException) objArr[0];
                int iUU2 = Bf.UU();
                short s = (short) (((~(-15736)) & iUU2) | ((~iUU2) & (-15736)));
                int[] iArr = new int["\u0005x{r{\u0001~".length()];
                Xr xr = new Xr("\u0005x{r{\u0001~");
                int i2 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    int i3 = s + s + i2;
                    while (iBj != 0) {
                        int i4 = i3 ^ iBj;
                        iBj = (i3 & iBj) << 1;
                        i3 = i4;
                    }
                    iArr[i2] = abstractC0283bUUU.kj(i3);
                    int i5 = 1;
                    while (i5 != 0) {
                        int i6 = i2 ^ i5;
                        i5 = (i2 & i5) << 1;
                        i2 = i6;
                    }
                }
                socketTimeoutException = new SocketTimeoutException(new String(iArr, 0, i2));
                if (iOException != null) {
                    socketTimeoutException.initCause(iOException);
                }
                return socketTimeoutException;
            case 15:
            case 16:
            default:
                return super.mnz(iUU, objArr);
            case 17:
                short sUU = (short) (Xe.UU() ^ (-32366));
                int[] iArr2 = new int["y\u0016\u001f#\u0015\u0015Q'\u001bL\u0011\u001b\u0017\u001c\u000fJ8.3,$`180\\1.\u001b$\u001f/s".length()];
                Xr xr2 = new Xr("y\u0016\u001f#\u0015\u0015Q'\u001bL\u0011\u001b\u0017\u001c\u000fJ8.3,$`180\\1.\u001b$\u001f/s");
                int i7 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    int iBj2 = abstractC0283bUUU2.bj(iHm2);
                    int i8 = ((~i7) & sUU) | ((~sUU) & i7);
                    while (iBj2 != 0) {
                        int i9 = i8 ^ iBj2;
                        iBj2 = (i8 & iBj2) << 1;
                        i8 = i9;
                    }
                    iArr2[i7] = abstractC0283bUUU2.kj(i8);
                    i7++;
                }
                String str = new String(iArr2, 0, i7);
                try {
                    this.QU.close();
                } catch (AssertionError e) {
                    if (e.getCause() != null && e.getMessage() != null) {
                        String message = e.getMessage();
                        int iUU3 = C0333iU.UU();
                        short s2 = (short) ((iUU3 | 8663) & ((~iUU3) | (~8663)));
                        int iUU4 = C0333iU.UU();
                        short s3 = (short) ((iUU4 | 3443) & ((~iUU4) | (~3443)));
                        int[] iArr3 = new int["\u0015\u0012 \u001e\u0019\f\u0013\u0015\u0007\u0012\tB\b\u0002\t\u000b\u0003\u0001".length()];
                        Xr xr3 = new Xr("\u0015\u0012 \u001e\u0019\f\u0013\u0015\u0007\u0012\tB\b\u0002\t\u000b\u0003\u0001");
                        short s4 = 0;
                        while (xr3.zm()) {
                            int iHm3 = xr3.hm();
                            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                            iArr3[s4] = abstractC0283bUUU3.kj(((s2 + s4) + abstractC0283bUUU3.bj(iHm3)) - s3);
                            s4 = (s4 & 1) + (s4 | 1);
                        }
                        if (message.contains(new String(iArr3, 0, s4))) {
                            ((Logger) HV.Jdz(257503, new Object[0])).log(Level.WARNING, str + this.QU, (Throwable) e);
                        }
                    }
                    throw e;
                } catch (Exception e2) {
                    ((Logger) HV.Jdz(257503, new Object[0])).log(Level.WARNING, str + this.QU, (Throwable) e2);
                }
                return socketTimeoutException;
        }
    }

    @Override // qe.C0403pw, qe.C0472xV
    public Object mnz(int i, Object... objArr) {
        return yGz(i, objArr);
    }
}
