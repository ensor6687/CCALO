package qe;

import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class KL implements InterfaceC0372lV {
    public static int KU = 307;
    public static int PU = 308;
    public static int gU = 100;
    public final /* synthetic */ OutputStream UU;
    public final /* synthetic */ C0472xV bU;

    public KL(C0472xV c0472xV, OutputStream outputStream) {
        this.bU = c0472xV;
        this.UU = outputStream;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v34, types: [int] */
    public static void KU() throws Throwable {
        int iUU = C0333iU.UU() ^ (((~2089442914) & 1147067173) | ((~1147067173) & 2089442914));
        int i = (949578202 | 978819609) & ((~949578202) | (~978819609));
        int i2 = (i | (-47109748)) & ((~i) | (~(-47109748)));
        int iUU2 = Bf.UU();
        short s = (short) (((~iUU) & iUU2) | ((~iUU2) & iUU));
        short sUU = (short) (Bf.UU() ^ i2);
        int[] iArr = new int[";.u\u000e,".length()];
        Xr xr = new Xr(";.u\u000e,");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s2] = abstractC0283bUUU.kj(((s2 * sUU) ^ s) + abstractC0283bUUU.bj(iHm));
            s2 = (s2 & 1) + (s2 | 1);
        }
        Object[] objArr = new Object[0];
        int i3 = (2019230256 | (-2019230807)) & ((~2019230256) | (~(-2019230807)));
        int iUU3 = KK.UU();
        Method declaredMethod = Class.forName(new String(iArr, 0, s2)).getDeclaredMethod(C0520zr.VU("{E\u001d\u001dzD\u0001", (short) (((~i3) & iUU3) | ((~iUU3) & i3))), new Class[0]);
        try {
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(null, objArr);
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    private Object Xpz(int i, Object... objArr) throws IOException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 388:
                C0431tL c0431tL = (C0431tL) objArr[0];
                long jLongValue = ((Long) objArr[1]).longValue();
                XV.XGz(108154, Long.valueOf(c0431tL.UU), 0L, Long.valueOf(jLongValue));
                while (jLongValue > 0) {
                    this.bU.LKU();
                    C0511zV c0511zV = c0431tL.bU;
                    int iMin = (int) Math.min(jLongValue, c0511zV.UU - c0511zV.bU);
                    this.UU.write(c0511zV.vU, c0511zV.bU, iMin);
                    int i2 = c0511zV.bU;
                    c0511zV.bU = (i2 & iMin) + (i2 | iMin);
                    long j = iMin;
                    jLongValue -= j;
                    c0431tL.UU -= j;
                    if (c0511zV.bU == c0511zV.UU) {
                        c0431tL.bU = (C0511zV) c0511zV.mnz(118452, new Object[0]);
                        C0223Hw.Mdz(267804, c0511zV);
                    }
                }
                return null;
            case 844:
                this.UU.close();
                return null;
            case 1317:
                this.UU.flush();
                return null;
            case 4252:
                return this.bU;
            case 4856:
                StringBuilder sbAppend = new StringBuilder(ServiceConnectionC0361kT.gU("\f\u0001\u0005\u0001<", (short) (ZK.UU() ^ 13697))).append(this.UU);
                int iUU = C0478xe.UU();
                short s = (short) ((iUU | (-3304)) & ((~iUU) | (~(-3304))));
                int[] iArr = new int["\u0013".length()];
                Xr xr = new Xr("\u0013");
                int i3 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    int i4 = (s & s) + (s | s);
                    int i5 = i3;
                    while (i5 != 0) {
                        int i6 = i4 ^ i5;
                        i5 = (i4 & i5) << 1;
                        i4 = i6;
                    }
                    while (iBj != 0) {
                        int i7 = i4 ^ iBj;
                        iBj = (i4 & iBj) << 1;
                        i4 = i7;
                    }
                    iArr[i3] = abstractC0283bUUU.kj(i4);
                    i3++;
                }
                return sbAppend.append(new String(iArr, 0, i3)).toString();
            default:
                return null;
        }
    }

    @Override // qe.InterfaceC0372lV
    public void LCU(C0431tL c0431tL, long j) throws IOException {
        Xpz(371188, c0431tL, Long.valueOf(j));
    }

    @Override // qe.InterfaceC0372lV, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        Xpz(170794, new Object[0]);
    }

    @Override // qe.InterfaceC0372lV, java.io.Flushable
    public void flush() throws IOException {
        Xpz(248517, new Object[0]);
    }

    @Override // qe.InterfaceC0372lV
    public Object mnz(int i, Object... objArr) {
        return Xpz(i, objArr);
    }

    @Override // qe.InterfaceC0372lV
    public C0472xV sCU() {
        return (C0472xV) Xpz(266902, new Object[0]);
    }

    public String toString() {
        return (String) Xpz(107856, new Object[0]);
    }
}
