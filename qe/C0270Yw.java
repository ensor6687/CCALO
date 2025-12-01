package qe;

import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Deflater;

/* renamed from: qe.Yw, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0270Yw implements InterfaceC0372lV {
    public final InterfaceC0229Jw KU;
    public boolean UU;
    public final CRC32 bU = new CRC32();
    public final C0226Iw gU;
    public final Deflater kU;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [int] */
    public C0270Yw(InterfaceC0372lV interfaceC0372lV) {
        if (interfaceC0372lV != null) {
            Deflater deflater = new Deflater(-1, true);
            this.kU = deflater;
            InterfaceC0229Jw interfaceC0229JwBU = HV.bU(interfaceC0372lV);
            this.KU = interfaceC0229JwBU;
            this.gU = new C0226Iw(interfaceC0229JwBU, deflater);
            C0431tL c0431tL = (C0431tL) this.KU.mnz(186134, new Object[0]);
            return;
        }
        int iUU = C0478xe.UU();
        short s = (short) (((~(-14213)) & iUU) | ((~iUU) & (-14213)));
        int[] iArr = new int["\u000e+\"\u0004@\th;Cyn\u0011".length()];
        Xr xr = new Xr("\u000e+\"\u0004@\th;Cyn\u0011");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s3 = C0495yd.UU[s2 % C0495yd.UU.length];
            int i = (s & s2) + (s | s2);
            iArr[s2] = abstractC0283bUUU.kj(iBj - (((~i) & s3) | ((~s3) & i)));
            s2 = (s2 & 1) + (s2 | 1);
        }
        throw new IllegalArgumentException(new String(iArr, 0, s2));
    }

    private Object cBz(int i, Object... objArr) throws IOException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 388:
                C0431tL c0431tL = (C0431tL) objArr[0];
                long jLongValue = ((Long) objArr[1]).longValue();
                if (jLongValue >= 0) {
                    if (jLongValue == 0) {
                        return null;
                    }
                    long j = jLongValue;
                    C0511zV c0511zV = c0431tL.bU;
                    while (j > 0) {
                        int iMin = (int) Math.min(j, c0511zV.UU - c0511zV.bU);
                        this.bU.update(c0511zV.vU, c0511zV.bU, iMin);
                        j -= iMin;
                        c0511zV = c0511zV.kU;
                    }
                    this.gU.LCU(c0431tL, jLongValue);
                    return null;
                }
                short sUU = (short) (GZ.UU() ^ 11152);
                int[] iArr = new int["!71!}).&+UpSbkP".length()];
                Xr xr = new Xr("!71!}).&+UpSbkP");
                int i2 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    int i3 = sUU + sUU;
                    int i4 = (i3 & i2) + (i3 | i2);
                    iArr[i2] = abstractC0283bUUU.kj((i4 & iBj) + (i4 | iBj));
                    i2 = (i2 & 1) + (i2 | 1);
                }
                throw new IllegalArgumentException(new String(iArr, 0, i2) + jLongValue);
            case 844:
                if (this.UU) {
                    return null;
                }
                try {
                    this.gU.KP();
                    this.KU.lCU((int) this.bU.getValue());
                    this.KU.lCU(this.kU.getTotalIn());
                    th = null;
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    this.kU.end();
                } catch (Throwable th2) {
                    if (th == null) {
                        th = th2;
                    }
                }
                try {
                    this.KU.close();
                } catch (Throwable th3) {
                    if (th == null) {
                        th = th3;
                    }
                }
                this.UU = true;
                if (th == null) {
                    return null;
                }
                XV.XGz(303858, th);
                return null;
            case 1317:
                this.gU.flush();
                return null;
            case 4252:
                return this.KU.sCU();
            default:
                return null;
        }
    }

    @Override // qe.InterfaceC0372lV
    public void LCU(C0431tL c0431tL, long j) throws IOException {
        cBz(170338, c0431tL, Long.valueOf(j));
    }

    @Override // qe.InterfaceC0372lV, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        cBz(206844, new Object[0]);
    }

    @Override // qe.InterfaceC0372lV, java.io.Flushable
    public void flush() throws IOException {
        cBz(459667, new Object[0]);
    }

    @Override // qe.InterfaceC0372lV
    public Object mnz(int i, Object... objArr) {
        return cBz(i, objArr);
    }

    @Override // qe.InterfaceC0372lV
    public C0472xV sCU() {
        return (C0472xV) cBz(81502, new Object[0]);
    }
}
