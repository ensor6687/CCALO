package qe;

import java.io.EOFException;
import java.io.IOException;
import okhttp3.internal.framed.ErrorCode;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class IH implements OV {
    static final /* synthetic */ boolean vU = false;
    public final C0431tL KU;
    public final /* synthetic */ ZC PU;
    public boolean UU;
    public boolean bU;
    public final C0431tL gU;
    public final long kU;

    private IH(ZC zc, long j) {
        this.PU = zc;
        this.KU = new C0431tL();
        this.gU = new C0431tL();
        this.kU = j;
    }

    /* synthetic */ IH(ZC zc, long j, C0267Yc c0267Yc) {
        this(zc, j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Object idz(int i, Object... objArr) throws InterruptedException, IOException {
        boolean z;
        byte b;
        long jWcU;
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                InterfaceC0353jw interfaceC0353jw = (InterfaceC0353jw) objArr[0];
                long jLongValue = ((Long) objArr[1]).longValue();
                while (jLongValue > 0) {
                    synchronized (this.PU) {
                        z = this.bU;
                        long j = this.gU.UU;
                        long j2 = jLongValue;
                        while (j2 != 0) {
                            long j3 = j ^ j2;
                            j2 = (j & j2) << 1;
                            j = j3;
                        }
                        b = j > this.kU;
                    }
                    if (b == true) {
                        interfaceC0353jw.rCU(jLongValue);
                        this.PU.mnz(169953, ErrorCode.FLOW_CONTROL_ERROR);
                        return null;
                    }
                    if (z) {
                        interfaceC0353jw.rCU(jLongValue);
                        return null;
                    }
                    long jWcU2 = interfaceC0353jw.wcU(this.KU, jLongValue);
                    if (jWcU2 == -1) {
                        throw new EOFException();
                    }
                    jLongValue -= jWcU2;
                    synchronized (this.PU) {
                        boolean z2 = this.gU.UU == 0;
                        this.gU.SCU(this.KU);
                        if (z2) {
                            this.PU.notifyAll();
                        }
                    }
                }
                return null;
            case 844:
                synchronized (this.PU) {
                    this.UU = true;
                    this.gU.mnz(87551, new Object[0]);
                    this.PU.notifyAll();
                }
                ZC.mBz(149366, this.PU);
                return null;
            case 4252:
                return this.PU.QU;
            case 5038:
                C0431tL c0431tL = (C0431tL) objArr[0];
                long jLongValue2 = ((Long) objArr[1]).longValue();
                if (jLongValue2 < 0) {
                    int iUU = GZ.UU();
                    short s = (short) (((~9442) & iUU) | ((~iUU) & 9442));
                    short sUU = (short) (GZ.UU() ^ 20058);
                    int[] iArr = new int["ZjZF\u0019>7%2VgJON+".length()];
                    Xr xr = new Xr("ZjZF\u0019>7%2VgJON+");
                    short s2 = 0;
                    while (xr.zm()) {
                        int iHm = xr.hm();
                        AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                        int iBj = abstractC0283bUUU.bj(iHm);
                        int i2 = s2 * sUU;
                        int i3 = ((~s) & i2) | ((~i2) & s);
                        iArr[s2] = abstractC0283bUUU.kj((i3 & iBj) + (i3 | iBj));
                        int i4 = 1;
                        while (i4 != 0) {
                            int i5 = s2 ^ i4;
                            i4 = (s2 & i4) << 1;
                            s2 = i5 == true ? 1 : 0;
                        }
                    }
                    throw new IllegalArgumentException(new String(iArr, 0, s2) + jLongValue2);
                }
                synchronized (this.PU) {
                    this.PU.QU.mnz(128760, new Object[0]);
                    while (this.gU.UU == 0 && !this.bU && !this.UU && this.PU.gU == null) {
                        try {
                            ZC.VU(this.PU);
                        } catch (Throwable th) {
                            this.PU.QU.RKU();
                            throw th;
                        }
                    }
                    this.PU.QU.RKU();
                    if (this.UU) {
                        int iUU2 = Xe.UU();
                        throw new IOException(ServiceConnectionC0361kT.gU(";;8*%0a$,.1\" ", (short) ((iUU2 | (-25932)) & ((~iUU2) | (~(-25932))))));
                    }
                    if (this.PU.gU != null) {
                        int iUU3 = KK.UU();
                        throw new IOException(C0520zr.VU("#t\u0003\u0010i08\u0007\u0019i\u0012\r4J\n=U7", (short) (((~(-2196)) & iUU3) | ((~iUU3) & (-2196)))) + this.PU.gU);
                    }
                    if (this.gU.UU == 0) {
                        jWcU = -1;
                    } else {
                        C0431tL c0431tL2 = this.gU;
                        jWcU = c0431tL2.wcU(c0431tL, Math.min(jLongValue2, c0431tL2.UU));
                        ZC zc = this.PU;
                        long j4 = zc.bU;
                        zc.bU = (j4 & jWcU) + (j4 | jWcU);
                        if (this.PU.bU >= ((Integer) this.PU.XU.kU.mnz(72108, 65536)).intValue() / 2) {
                            this.PU.XU.mnz(30915, Integer.valueOf(this.PU.PU), Long.valueOf(this.PU.bU));
                            this.PU.bU = 0L;
                        }
                        synchronized (this.PU.XU) {
                            C0494yc c0494yc = this.PU.XU;
                            long j5 = c0494yc.bU;
                            c0494yc.bU = (j5 & jWcU) + (j5 | jWcU);
                            if (this.PU.XU.bU >= ((Integer) this.PU.XU.kU.mnz(211158, 65536)).intValue() / 2) {
                                this.PU.XU.mnz(365665, 0, Long.valueOf(this.PU.XU.bU));
                                this.PU.XU.bU = 0L;
                            }
                        }
                    }
                }
                return Long.valueOf(jWcU);
            default:
                return null;
        }
    }

    public void YW(InterfaceC0353jw interfaceC0353jw, long j) throws InterruptedException, IOException {
        idz(72101, interfaceC0353jw, Long.valueOf(j));
    }

    @Override // qe.OV, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws InterruptedException, IOException {
        idz(145044, new Object[0]);
    }

    @Override // qe.OV
    public Object mnz(int i, Object... objArr) {
        return idz(i, objArr);
    }

    @Override // qe.OV
    public C0472xV sCU() {
        return (C0472xV) idz(158752, new Object[0]);
    }

    @Override // qe.OV
    public long wcU(C0431tL c0431tL, long j) throws IOException {
        return ((Long) idz(473688, c0431tL, Long.valueOf(j))).longValue();
    }
}
