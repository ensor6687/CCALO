package qe;

import android.os.Build;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.concurrent.TimeUnit;

/* renamed from: qe.Vw, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0261Vw implements InterfaceC0372lV {
    public boolean UU;
    public final C0395ow bU;
    public final /* synthetic */ C0238Lw kU;

    private C0261Vw(C0238Lw c0238Lw) {
        this.kU = c0238Lw;
        this.bU = new C0395ow(c0238Lw.kU.sCU());
    }

    private Object Imz(int i, Object... objArr) throws IOException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 388:
                C0431tL c0431tL = (C0431tL) objArr[0];
                long jLongValue = ((Long) objArr[1]).longValue();
                if (this.UU) {
                    int iUU = C0333iU.UU();
                    throw new IllegalStateException(uq.vU("KUUZQQ", (short) ((iUU | 5454) & ((~iUU) | (~5454)))));
                }
                if (jLongValue == 0) {
                    return null;
                }
                this.kU.kU.zCU(jLongValue);
                InterfaceC0229Jw interfaceC0229Jw = this.kU.kU;
                int iUU2 = Bf.UU();
                short s = (short) ((iUU2 | (-30668)) & ((~iUU2) | (~(-30668))));
                short sUU = (short) (Bf.UU() ^ (-2425));
                int[] iArr = new int["Hz".length()];
                Xr xr = new Xr("Hz");
                short s2 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    short s3 = C0495yd.UU[s2 % C0495yd.UU.length];
                    int i2 = (s & s) + (s | s);
                    int i3 = s2 * sUU;
                    int i4 = (i2 & i3) + (i2 | i3);
                    int i5 = ((~i4) & s3) | ((~s3) & i4);
                    iArr[s2] = abstractC0283bUUU.kj((i5 & iBj) + (i5 | iBj));
                    int i6 = 1;
                    while (i6 != 0) {
                        int i7 = s2 ^ i6;
                        i6 = (s2 & i6) << 1;
                        s2 = i7 == true ? 1 : 0;
                    }
                }
                String str = new String(iArr, 0, s2);
                interfaceC0229Jw.mCU(str);
                this.kU.kU.LCU(c0431tL, jLongValue);
                this.kU.kU.mCU(str);
                return null;
            case 844:
                synchronized (this) {
                    if (this.UU) {
                        return null;
                    }
                    this.UU = true;
                    InterfaceC0229Jw interfaceC0229Jw2 = this.kU.kU;
                    int iUU3 = Xe.UU();
                    short s4 = (short) (((~(-10854)) & iUU3) | ((~iUU3) & (-10854)));
                    int[] iArr2 = new int["(\u0006\u0004\b\u0006".length()];
                    Xr xr2 = new Xr("(\u0006\u0004\b\u0006");
                    int i8 = 0;
                    while (xr2.zm()) {
                        int iHm2 = xr2.hm();
                        AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                        int iBj2 = abstractC0283bUUU2.bj(iHm2);
                        int i9 = s4 + s4;
                        int i10 = i8;
                        while (i10 != 0) {
                            int i11 = i9 ^ i10;
                            i10 = (i9 & i10) << 1;
                            i9 = i11;
                        }
                        iArr2[i8] = abstractC0283bUUU2.kj(iBj2 - i9);
                        int i12 = 1;
                        while (i12 != 0) {
                            int i13 = i8 ^ i12;
                            i12 = (i8 & i12) << 1;
                            i8 = i13;
                        }
                    }
                    interfaceC0229Jw2.mCU(new String(iArr2, 0, i8));
                    C0238Lw.vpz(195707, this.kU, this.bU);
                    this.kU.UU = 3;
                    return null;
                }
            case 1317:
                synchronized (this) {
                    if (this.UU) {
                        return null;
                    }
                    this.kU.kU.flush();
                    return null;
                }
            case 4252:
                return this.bU;
            default:
                return null;
        }
    }

    public static void VU(int i) {
        float f = C0256Tk.bU;
        VK.PU((int) (C0332iK.UU - (C0216Fk.UU % 10)));
    }

    public static ArrayList gU(String[] strArr, long j) throws InterruptedException, IOException {
        ArrayList arrayListUU = null;
        try {
            Process processExec = Runtime.getRuntime().exec(strArr);
            int i = Build.VERSION.SDK_INT;
            int i2 = ((~133909092) & 300954232) | ((~300954232) & 133909092);
            if (i >= ((i2 | 369850374) & ((~i2) | (~369850374)))) {
                processExec.waitFor(j, TimeUnit.MILLISECONDS);
            } else {
                Date date = new Date();
                long time = date.getTime();
                while (true) {
                    try {
                        processExec.exitValue();
                        break;
                    } catch (IllegalThreadStateException e) {
                        if (date.getTime() - time > ((3955115152784821565L | 3955115152784821973L) & ((~3955115152784821565L) | (~3955115152784821973L)))) {
                            return null;
                        }
                        Thread.sleep(((~586682569437788344L) & 586682569437788338L) | ((~586682569437788338L) & 586682569437788344L));
                    }
                }
            }
            arrayListUU = Uf.UU(processExec);
            return arrayListUU;
        } catch (Exception e2) {
            return arrayListUU;
        }
    }

    @Override // qe.InterfaceC0372lV
    public void LCU(C0431tL c0431tL, long j) throws IOException {
        Imz(154888, c0431tL, Long.valueOf(j));
    }

    @Override // qe.InterfaceC0372lV, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        Imz(242894, new Object[0]);
    }

    @Override // qe.InterfaceC0372lV, java.io.Flushable
    public synchronized void flush() throws IOException {
        Imz(485417, new Object[0]);
    }

    @Override // qe.InterfaceC0372lV
    public Object mnz(int i, Object... objArr) {
        return Imz(i, objArr);
    }

    @Override // qe.InterfaceC0372lV
    public C0472xV sCU() {
        return (C0472xV) Imz(55752, new Object[0]);
    }
}
