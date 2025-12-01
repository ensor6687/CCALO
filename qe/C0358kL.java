package qe;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* renamed from: qe.kL, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0358kL implements OV {
    public int UU;
    public boolean bU;
    public final InterfaceC0353jw gU;
    public final Inflater kU;

    public C0358kL(OV ov, Inflater inflater) {
        this(HV.vU(ov), inflater);
    }

    C0358kL(InterfaceC0353jw interfaceC0353jw, Inflater inflater) {
        if (interfaceC0353jw == null) {
            throw new IllegalArgumentException(QS.PU(" \u001b \u001c\f\rFbaC\u0011\u0017\r\f", (short) (Xe.UU() ^ (-3727))));
        }
        if (inflater == null) {
            int iUU = Xe.UU();
            throw new IllegalArgumentException(C0368kv.BU("\u0014\u001a\u0013\u001a\u0010$\u0016$RpqU%-%&", (short) ((iUU | (-21464)) & ((~iUU) | (~(-21464)))), (short) (Xe.UU() ^ (-18567))));
        }
        this.gU = interfaceC0353jw;
        this.kU = inflater;
    }

    private void UU() throws DataFormatException, IOException {
        eTz(375954, new Object[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v40, types: [int] */
    private Object eTz(int i, Object... objArr) throws DataFormatException, IOException {
        boolean zIeU;
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                boolean z = false;
                if (this.kU.needsInput()) {
                    UU();
                    if (this.kU.getRemaining() != 0) {
                        int iUU = GZ.UU();
                        throw new IllegalStateException(ServiceConnectionC0361kT.XU("*", (short) (((~5525) & iUU) | ((~iUU) & 5525)), (short) (GZ.UU() ^ 6212)));
                    }
                    if (this.gU.VvU()) {
                        z = true;
                    } else {
                        C0511zV c0511zV = ((C0431tL) this.gU.mnz(83134, new Object[0])).bU;
                        this.UU = c0511zV.UU - c0511zV.bU;
                        this.kU.setInput(c0511zV.vU, c0511zV.bU, this.UU);
                    }
                }
                return Boolean.valueOf(z);
            case 4:
                int i2 = this.UU;
                if (i2 == 0) {
                    return null;
                }
                int remaining = i2 - this.kU.getRemaining();
                this.UU -= remaining;
                this.gU.rCU(remaining);
                return null;
            case 844:
                if (this.bU) {
                    return null;
                }
                this.kU.end();
                this.bU = true;
                this.gU.close();
                return null;
            case 4252:
                return this.gU.sCU();
            case 5038:
                C0431tL c0431tL = (C0431tL) objArr[0];
                long jLongValue = ((Long) objArr[1]).longValue();
                long j = 0;
                if (jLongValue < 0) {
                    int iUU2 = GZ.UU();
                    short s = (short) ((iUU2 | 4565) & ((~iUU2) | (~4565)));
                    int[] iArr = new int["9QM?\u001eKRLS\u007f\u001d\u0002\u0013\u001e\u0005".length()];
                    Xr xr = new Xr("9QM?\u001eKRLS\u007f\u001d\u0002\u0013\u001e\u0005");
                    short s2 = 0;
                    while (xr.zm()) {
                        int iHm = xr.hm();
                        AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                        iArr[s2] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (s + s2));
                        s2 = (s2 & 1) + (s2 | 1);
                    }
                    throw new IllegalArgumentException(new String(iArr, 0, s2) + jLongValue);
                }
                if (this.bU) {
                    int iUU3 = Xe.UU();
                    short s3 = (short) ((iUU3 | (-4720)) & ((~iUU3) | (~(-4720))));
                    int iUU4 = Xe.UU();
                    short s4 = (short) ((iUU4 | (-219)) & ((~iUU4) | (~(-219))));
                    int[] iArr2 = new int["d\u000eo;d\"".length()];
                    Xr xr2 = new Xr("d\u000eo;d\"");
                    short s5 = 0;
                    while (xr2.zm()) {
                        int iHm2 = xr2.hm();
                        AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                        int i3 = s5 * s4;
                        iArr2[s5] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - (C0495yd.UU[s5 % C0495yd.UU.length] ^ ((i3 & s3) + (i3 | s3))));
                        int i4 = 1;
                        while (i4 != 0) {
                            int i5 = s5 ^ i4;
                            i4 = (s5 & i4) << 1;
                            s5 = i5 == true ? 1 : 0;
                        }
                    }
                    throw new IllegalStateException(new String(iArr2, 0, s5));
                }
                if (jLongValue != 0) {
                    do {
                        zIeU = IeU();
                        try {
                            C0511zV c0511zV2 = (C0511zV) c0431tL.mnz(314165, 1);
                            int iInflate = this.kU.inflate(c0511zV2.vU, c0511zV2.UU, 2048 - c0511zV2.UU);
                            if (iInflate > 0) {
                                int i6 = c0511zV2.UU;
                                int i7 = iInflate;
                                while (i7 != 0) {
                                    int i8 = i6 ^ i7;
                                    i7 = (i6 & i7) << 1;
                                    i6 = i8;
                                }
                                c0511zV2.UU = i6;
                                j = iInflate;
                                c0431tL.UU += j;
                            } else if (this.kU.finished() || this.kU.needsDictionary()) {
                                UU();
                                if (c0511zV2.bU == c0511zV2.UU) {
                                    c0431tL.bU = (C0511zV) c0511zV2.mnz(56652, new Object[0]);
                                    C0223Hw.Mdz(267804, c0511zV2);
                                }
                                j = -1;
                            }
                        } catch (DataFormatException e) {
                            throw new IOException(e);
                        }
                    } while (!zIeU);
                    int iUU5 = C0478xe.UU();
                    throw new EOFException(Lq.xU("\u0015>t\u000b~^n\u000ep]R\u000bTe0RK$_\\$=lk\u0018)O\u0012", (short) (((~(-22057)) & iUU5) | ((~iUU5) & (-22057)))));
                }
                return Long.valueOf(j);
            default:
                return null;
        }
    }

    public boolean IeU() throws IOException {
        return ((Boolean) eTz(180251, new Object[0])).booleanValue();
    }

    @Override // qe.OV, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws DataFormatException, IOException {
        eTz(11144, new Object[0]);
    }

    @Override // qe.OV
    public Object mnz(int i, Object... objArr) {
        return eTz(i, objArr);
    }

    @Override // qe.OV
    public C0472xV sCU() {
        return (C0472xV) eTz(302952, new Object[0]);
    }

    @Override // qe.OV
    public long wcU(C0431tL c0431tL, long j) throws IOException {
        return ((Long) eTz(15338, c0431tL, Long.valueOf(j))).longValue();
    }
}
