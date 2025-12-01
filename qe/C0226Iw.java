package qe;

import java.io.IOException;
import java.util.zip.Deflater;

/* renamed from: qe.Iw, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0226Iw implements InterfaceC0372lV {
    public boolean UU;
    public final Deflater bU;
    public final InterfaceC0229Jw kU;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [int] */
    C0226Iw(InterfaceC0229Jw interfaceC0229Jw, Deflater deflater) {
        if (interfaceC0229Jw != null) {
            if (deflater == null) {
                throw new IllegalArgumentException(C0470xS.bU("bhah^rdr!?@$s{st", (short) (Xe.UU() ^ (-6462))));
            }
            this.kU = interfaceC0229Jw;
            this.bU = deflater;
            return;
        }
        int iUU = ZK.UU();
        short s = (short) (((~17565) & iUU) | ((~iUU) & 17565));
        int iUU2 = ZK.UU();
        short s2 = (short) ((iUU2 | 6817) & ((~iUU2) | (~6817)));
        int[] iArr = new int["_ T\u0011z\u0011G,_t.&;\u0017".length()];
        Xr xr = new Xr("_ T\u0011z\u0011G,_t.&;\u0017");
        short s3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s4 = C0495yd.UU[s3 % C0495yd.UU.length];
            int i = (s & s) + (s | s);
            int i2 = s3 * s2;
            while (i2 != 0) {
                int i3 = i ^ i2;
                i2 = (i & i2) << 1;
                i = i3;
            }
            iArr[s3] = abstractC0283bUUU.kj((s4 ^ i) + iBj);
            s3 = (s3 & 1) + (s3 | 1);
        }
        throw new IllegalArgumentException(new String(iArr, 0, s3));
    }

    public C0226Iw(InterfaceC0372lV interfaceC0372lV, Deflater deflater) {
        this(HV.bU(interfaceC0372lV), deflater);
    }

    private Object Ddz(int i, Object... objArr) throws IOException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                this.bU.finish();
                UU(false);
                break;
            case 4:
                boolean zBooleanValue = ((Boolean) objArr[0]).booleanValue();
                C0431tL c0431tL = (C0431tL) this.kU.mnz(464234, new Object[0]);
                while (true) {
                    C0511zV c0511zV = (C0511zV) c0431tL.mnz(468665, 1);
                    int iDeflate = zBooleanValue ? this.bU.deflate(c0511zV.vU, c0511zV.UU, 2048 - c0511zV.UU, 2) : this.bU.deflate(c0511zV.vU, c0511zV.UU, 2048 - c0511zV.UU);
                    if (iDeflate > 0) {
                        int i2 = c0511zV.UU;
                        c0511zV.UU = (i2 & iDeflate) + (i2 | iDeflate);
                        long j = c0431tL.UU;
                        long j2 = iDeflate;
                        c0431tL.UU = (j & j2) + (j | j2);
                        this.kU.vvU();
                    } else if (this.bU.needsInput()) {
                        if (c0511zV.bU == c0511zV.UU) {
                            c0431tL.bU = (C0511zV) c0511zV.mnz(87552, new Object[0]);
                            C0223Hw.Mdz(267804, c0511zV);
                            break;
                        }
                    }
                }
                break;
            case 388:
                C0431tL c0431tL2 = (C0431tL) objArr[0];
                long jLongValue = ((Long) objArr[1]).longValue();
                XV.XGz(108154, Long.valueOf(c0431tL2.UU), 0L, Long.valueOf(jLongValue));
                while (jLongValue > 0) {
                    C0511zV c0511zV2 = c0431tL2.bU;
                    int iMin = (int) Math.min(jLongValue, c0511zV2.UU - c0511zV2.bU);
                    this.bU.setInput(c0511zV2.vU, c0511zV2.bU, iMin);
                    UU(false);
                    long j3 = iMin;
                    c0431tL2.UU -= j3;
                    int i3 = c0511zV2.bU;
                    c0511zV2.bU = (i3 & iMin) + (i3 | iMin);
                    if (c0511zV2.bU == c0511zV2.UU) {
                        c0431tL2.bU = (C0511zV) c0511zV2.mnz(5152, new Object[0]);
                        C0223Hw.Mdz(267804, c0511zV2);
                    }
                    jLongValue -= j3;
                }
                break;
            case 844:
                if (!this.UU) {
                    try {
                        KP();
                        th = null;
                    } catch (Throwable th) {
                        th = th;
                    }
                    try {
                        this.bU.end();
                    } catch (Throwable th2) {
                        if (th == null) {
                            th = th2;
                        }
                    }
                    try {
                        this.kU.close();
                    } catch (Throwable th3) {
                        if (th == null) {
                            th = th3;
                        }
                    }
                    this.UU = true;
                    if (th != null) {
                        XV.XGz(303858, th);
                        break;
                    }
                }
                break;
            case 1317:
                UU(true);
                this.kU.flush();
                break;
            case 4252:
                break;
            case 4856:
                short sUU = (short) (Bf.UU() ^ (-14349));
                int[] iArr = new int[";]_fThZhBY_]\u0013".length()];
                Xr xr = new Xr(";]_fThZhBY_]\u0013");
                int i4 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    iArr[i4] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (((~i4) & sUU) | ((~sUU) & i4)));
                    i4++;
                }
                StringBuilder sbAppend = new StringBuilder(new String(iArr, 0, i4)).append(this.kU);
                int iUU = Xe.UU();
                break;
        }
        return null;
    }

    private void UU(boolean z) throws IOException {
        Ddz(159654, Boolean.valueOf(z));
    }

    public void KP() throws IOException {
        Ddz(432601, new Object[0]);
    }

    @Override // qe.InterfaceC0372lV
    public void LCU(C0431tL c0431tL, long j) throws IOException {
        Ddz(165188, c0431tL, Long.valueOf(j));
    }

    @Override // qe.InterfaceC0372lV, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        Ddz(88394, new Object[0]);
    }

    @Override // qe.InterfaceC0372lV, java.io.Flushable
    public void flush() throws IOException {
        Ddz(387567, new Object[0]);
    }

    @Override // qe.InterfaceC0372lV
    public Object mnz(int i, Object... objArr) {
        return Ddz(i, objArr);
    }

    @Override // qe.InterfaceC0372lV
    public C0472xV sCU() {
        return (C0472xV) Ddz(76352, new Object[0]);
    }

    public String toString() {
        return (String) Ddz(514706, new Object[0]);
    }
}
