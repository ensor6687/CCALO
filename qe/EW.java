package qe;

import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.util.Iterator;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class EW implements Closeable, Flushable {
    public int KU;
    public final InterfaceC0210Bv PU;
    public int UU;
    public int bU;
    public int gU;
    public int kU;
    public final C0501yv vU;

    public EW(File file, long j) {
        this(file, j, ZV.UU);
    }

    EW(File file, long j, ZV zv) {
        this.PU = new FV(this);
        this.vU = (C0501yv) C0501yv.tXz(355365, zv, file, 201105, 2, Long.valueOf(j));
    }

    private Object Ahz(int i, Object... objArr) throws IOException {
        int i2;
        long j;
        int i3;
        int i4;
        long j2;
        int i5;
        int i6;
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                this.vU.sWU();
                return null;
            case 2:
                return this.vU.uU;
            case 3:
                C0501yv c0501yv = this.vU;
                synchronized (c0501yv) {
                    c0501yv.PWU();
                    C0482xv[] c0482xvArr = (C0482xv[]) c0501yv.JU.values().toArray(new C0482xv[c0501yv.JU.size()]);
                    int length = c0482xvArr.length;
                    for (int i7 = 0; i7 < length; i7 = (i7 & 1) + (i7 | 1)) {
                        C0501yv.ke(c0501yv, c0482xvArr[i7]);
                    }
                    c0501yv.QU = false;
                }
                return null;
            case 4:
                C0234Kv c0234Kv = (C0234Kv) objArr[0];
                C0222Hv c0222Hv = null;
                try {
                    C0265Xv c0265XvKWU = this.vU.KWU(C0426rK.KU(c0234Kv));
                    if (c0265XvKWU != null) {
                        try {
                            Ys ys = new Ys(c0265XvKWU.gU[0]);
                            ZP zp = ys.PU;
                            short sUU = (short) (C0478xe.UU() ^ (-4577));
                            int[] iArr = new int["Y\u0005\u0003\bw\u007f\u0005<r\u0017\r\u0001".length()];
                            Xr xr = new Xr("Y\u0005\u0003\bw\u007f\u0005<r\u0017\r\u0001");
                            short s = 0;
                            while (xr.zm()) {
                                int iHm = xr.hm();
                                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                                int iBj = abstractC0283bUUU.bj(iHm);
                                int i8 = sUU ^ s;
                                while (iBj != 0) {
                                    int i9 = i8 ^ iBj;
                                    iBj = (i8 & iBj) << 1;
                                    i8 = i9;
                                }
                                iArr[s] = abstractC0283bUUU.kj(i8);
                                int i10 = 1;
                                while (i10 != 0) {
                                    int i11 = s ^ i10;
                                    i10 = (s & i10) << 1;
                                    s = i11 == true ? 1 : 0;
                                }
                            }
                            String str = (String) zp.mnz(118451, new String(iArr, 0, s));
                            ZP zp2 = ys.PU;
                            int iUU = ZK.UU();
                            short s2 = (short) (((~11380) & iUU) | ((~iUU) & 11380));
                            int iUU2 = ZK.UU();
                            short s3 = (short) ((iUU2 | 7913) & ((~iUU2) | (~7913)));
                            int[] iArr2 = new int["\u0011<:?/7<s\u0012*2*6)".length()];
                            Xr xr2 = new Xr("\u0011<:?/7<s\u0012*2*6)");
                            int i12 = 0;
                            while (xr2.zm()) {
                                int iHm2 = xr2.hm();
                                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                                short s4 = s2;
                                int i13 = i12;
                                while (i13 != 0) {
                                    int i14 = s4 ^ i13;
                                    i13 = (s4 & i13) << 1;
                                    s4 = i14 == true ? 1 : 0;
                                }
                                iArr2[i12] = abstractC0283bUUU2.kj(((s4 & iBj2) + (s4 | iBj2)) - s3);
                                i12 = (i12 & 1) + (i12 | 1);
                            }
                            String str2 = (String) zp2.mnz(309001, new String(iArr2, 0, i12));
                            C0234Kv c0234Kv2 = (C0234Kv) ((C0320gv) ((C0320gv) ((C0320gv) new C0320gv().mnz(247211, ys.gU)).mnz(30908, ys.kU, null)).mnz(169957, ys.vU)).mnz(489252, new Object[0]);
                            C0260Vv c0260Vv = new C0260Vv();
                            c0260Vv.vU = c0234Kv2;
                            c0260Vv.kU = ys.KU;
                            c0260Vv.UU = ys.UU;
                            c0260Vv.bU = ys.bU;
                            C0260Vv c0260Vv2 = (C0260Vv) c0260Vv.mnz(206003, ys.PU);
                            c0260Vv2.VU = new GV(c0265XvKWU, str, str2);
                            c0260Vv2.xU = ys.VU;
                            C0222Hv c0222Hv2 = (C0222Hv) c0260Vv2.mnz(10301, new Object[0]);
                            if (ys.gU.equals(c0234Kv.KU.toString()) && ys.kU.equals(c0234Kv.bU) && ((Boolean) BN.Phz(61813, c0222Hv2, ys.vU, c0234Kv)).booleanValue()) {
                                c0222Hv = c0222Hv2;
                            } else {
                                C0269Yv.nBz(36055, c0222Hv2.VU);
                            }
                        } catch (IOException unused) {
                            C0269Yv.nBz(36055, c0265XvKWU);
                        }
                    }
                } catch (IOException unused2) {
                }
                return c0222Hv;
            case 5:
                synchronized (this) {
                    i2 = this.UU;
                }
                return Integer.valueOf(i2);
            case 6:
                this.vU.PWU();
                return null;
            case 7:
                return Boolean.valueOf(((Boolean) this.vU.mnz(123604, new Object[0])).booleanValue());
            case 8:
                C0501yv c0501yv2 = this.vU;
                synchronized (c0501yv2) {
                    j = c0501yv2.bU;
                }
                return Long.valueOf(j);
            case 9:
                synchronized (this) {
                    i3 = this.bU;
                }
                return Integer.valueOf(i3);
            case 10:
                synchronized (this) {
                    i4 = this.kU;
                }
                return Integer.valueOf(i4);
            case 11:
                C0501yv c0501yv3 = this.vU;
                synchronized (c0501yv3) {
                    c0501yv3.PWU();
                    j2 = c0501yv3.gU;
                }
                return Long.valueOf(j2);
            case 12:
                return new C0422qs(this);
            case 13:
                synchronized (this) {
                    i5 = this.gU;
                }
                return Integer.valueOf(i5);
            case 14:
                synchronized (this) {
                    i6 = this.KU;
                }
                return Integer.valueOf(i6);
            case 844:
                this.vU.close();
                return null;
            case 1317:
                this.vU.flush();
                return null;
            default:
                return null;
        }
    }

    public static Object Khz(int i, Object... objArr) throws IOException {
        C0243Ov c0243OvPU;
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 17:
                InterfaceC0353jw interfaceC0353jw = (InterfaceC0353jw) objArr[0];
                String strVU = C0520zr.VU("F#+FC\u0017i7G\u000f\u0018m\u0004\t\u001dlulB3O\b\u00024\u0017", (short) (C0333iU.UU() ^ 24039));
                try {
                    long jLcU = interfaceC0353jw.lcU();
                    String strQcU = interfaceC0353jw.qcU();
                    if (jLcU < 0 || jLcU > 2147483647L || !strQcU.isEmpty()) {
                        throw new IOException(strVU + jLcU + strQcU + ServiceConnectionC0361kT.gU("#", (short) (C0478xe.UU() ^ (-1657))));
                    }
                    return Integer.valueOf((int) jLcU);
                } catch (NumberFormatException e) {
                    throw new IOException(e.getMessage());
                }
            case 18:
                ((EW) objArr[0]).vU.CWU(C0426rK.KU((C0234Kv) objArr[1]));
                return null;
            case 19:
                EW ew = (EW) objArr[0];
                C0222Hv c0222Hv = (C0222Hv) objArr[1];
                String str = c0222Hv.vU.bU;
                BV bv = null;
                if (!((Boolean) C0405qH.EVz(422304, c0222Hv.vU.bU)).booleanValue()) {
                    if (str.equals(C0317gZ.KU("'$2", (short) (C0478xe.UU() ^ (-13326)))) && !((Boolean) BN.Phz(453206, c0222Hv)).booleanValue()) {
                        Ys ys = new Ys(c0222Hv);
                        try {
                            c0243OvPU = C0501yv.PU(ew.vU, C0426rK.KU(c0222Hv.vU), -1L);
                            if (c0243OvPU != null) {
                                try {
                                    ys.jq(c0243OvPU);
                                    bv = new BV(ew, c0243OvPU);
                                } catch (IOException unused) {
                                    if (c0243OvPU != null) {
                                        c0243OvPU.UQ();
                                    }
                                    return bv;
                                }
                            }
                        } catch (IOException unused2) {
                            c0243OvPU = null;
                        }
                    }
                    return bv;
                }
                pU(ew, c0222Hv.vU);
                return bv;
            default:
                return null;
        }
    }

    public static void pU(EW ew, C0234Kv c0234Kv) throws IOException {
        Khz(468668, ew, c0234Kv);
    }

    public static KN vU(EW ew, C0222Hv c0222Hv) throws IOException {
        return (KN) Khz(51519, ew, c0222Hv);
    }

    public Iterator<String> Vf() throws IOException {
        return (Iterator) Ahz(339912, new Object[0]);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        Ahz(304694, new Object[0]);
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        Ahz(63117, new Object[0]);
    }

    public void hf() throws IOException {
        Ahz(242053, new Object[0]);
    }

    public Object mnz(int i, Object... objArr) {
        return Ahz(i, objArr);
    }

    public long vf() throws IOException {
        return ((Long) Ahz(489261, new Object[0])).longValue();
    }

    public void wf() throws IOException {
        Ahz(206001, new Object[0]);
    }

    public void zf() throws IOException {
        Ahz(453206, new Object[0]);
    }
}
