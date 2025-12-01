package qe;

import java.io.OutputStream;

/* renamed from: qe.vV, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class C0449vV extends OutputStream {
    public final /* synthetic */ C0431tL UU;

    public C0449vV(C0431tL c0431tL) {
        this.UU = c0431tL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [int] */
    private Object Vuz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 844:
                break;
            case 1317:
                break;
            case 4856:
                StringBuilder sbAppend = new StringBuilder().append(this);
                int iUU = C0478xe.UU();
                short s = (short) (((~(-27344)) & iUU) | ((~iUU) & (-27344)));
                short sUU = (short) (C0478xe.UU() ^ (-10353));
                int[] iArr = new int["x9><7;9\u001774&!,ee".length()];
                Xr xr = new Xr("x9><7;9\u001774&!,ee");
                short s2 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    int i2 = s + s2;
                    while (iBj != 0) {
                        int i3 = i2 ^ iBj;
                        iBj = (i2 & iBj) << 1;
                        i2 = i3;
                    }
                    iArr[s2] = abstractC0283bUUU.kj(i2 - sUU);
                    s2 = (s2 & 1) + (s2 | 1);
                }
                break;
            case 5063:
                break;
            case 5067:
                break;
        }
        return null;
    }

    public static boolean kU(byte b) {
        int iUU = ZK.UU();
        if (b > (((~1651575026) & iUU) | ((~iUU) & 1651575026))) {
            int iUU2 = GZ.UU();
            int i = (949785441 | 358336885) & ((~949785441) | (~358336885));
            if (b != (((~i) & iUU2) | ((~iUU2) & i))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Vuz(454044, new Object[0]);
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() {
        Vuz(27067, new Object[0]);
    }

    public Object mnz(int i, Object... objArr) {
        return Vuz(i, objArr);
    }

    public String toString() {
        return (String) Vuz(432306, new Object[0]);
    }

    @Override // java.io.OutputStream
    public void write(int i) {
        Vuz(30813, Integer.valueOf(i));
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
        Vuz(283167, bArr, Integer.valueOf(i), Integer.valueOf(i2));
    }
}
