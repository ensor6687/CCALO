package qe;

import java.util.Date;
import java.util.concurrent.TimeUnit;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class VN {
    public String KU;
    public String PU;
    public Date QU;
    public int UU;
    public Date VU;
    public final C0222Hv XU;
    public long bU;
    public String gU;
    public long kU;
    public final C0234Kv uU;
    public Date vU;
    public final long xU;

    public VN(long j, C0234Kv c0234Kv, C0222Hv c0222Hv) {
        this.UU = -1;
        this.xU = j;
        this.uU = c0234Kv;
        this.XU = c0222Hv;
        if (c0222Hv != null) {
            ZP zp = c0222Hv.QU;
            int length = zp.UU.length / 2;
            for (int i = 0; i < length; i++) {
                String str = zp.UU[i * 2];
                String str2 = (String) zp.mnz(484106, Integer.valueOf(i));
                short sUU = (short) (Xe.UU() ^ (-12096));
                int iUU = Xe.UU();
                if (ServiceConnectionC0361kT.XU("\t';-", sUU, (short) ((iUU | (-8442)) & ((~iUU) | (~(-8442))))).equalsIgnoreCase(str)) {
                    this.QU = (Date) QN.Fwz(422304, str2);
                    this.PU = str2;
                } else if (TL.JU("v'\u001c\u00120 +", (short) (qd.UU() ^ (-23762)), (short) (qd.UU() ^ (-71))).equalsIgnoreCase(str)) {
                    this.vU = (Date) QN.Fwz(422304, str2);
                } else {
                    int iUU2 = KK.UU();
                    short s = (short) (((~(-21059)) & iUU2) | ((~iUU2) & (-21059)));
                    int[] iArr = new int["A\u0001Aqqmc8\u0007# &V".length()];
                    Xr xr = new Xr("A\u0001Aqqmc8\u0007# &V");
                    int i2 = 0;
                    while (xr.zm()) {
                        int iHm = xr.hm();
                        AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                        int iBj = abstractC0283bUUU.bj(iHm);
                        short s2 = C0495yd.UU[i2 % C0495yd.UU.length];
                        short s3 = s;
                        int i3 = i2;
                        while (i3 != 0) {
                            int i4 = s3 ^ i3;
                            i3 = (s3 & i3) << 1;
                            s3 = i4 == true ? 1 : 0;
                        }
                        iArr[i2] = abstractC0283bUUU.kj(iBj - (s2 ^ s3));
                        i2++;
                    }
                    if (new String(iArr, 0, i2).equalsIgnoreCase(str)) {
                        this.VU = (Date) QN.Fwz(422304, str2);
                        this.KU = str2;
                    } else if (ServiceConnectionC0361kT.gU("bp|\u0002", (short) (GZ.UU() ^ 2900)).equalsIgnoreCase(str)) {
                        this.gU = str2;
                    } else {
                        int iUU3 = Xe.UU();
                        short s4 = (short) (((~(-14195)) & iUU3) | ((~iUU3) & (-14195)));
                        int[] iArr2 = new int["\\\u0002~".length()];
                        Xr xr2 = new Xr("\\\u0002~");
                        int i5 = 0;
                        while (xr2.zm()) {
                            int iHm2 = xr2.hm();
                            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                            int iBj2 = abstractC0283bUUU2.bj(iHm2);
                            int i6 = (s4 & s4) + (s4 | s4);
                            int i7 = (i6 & i5) + (i6 | i5);
                            while (iBj2 != 0) {
                                int i8 = i7 ^ iBj2;
                                iBj2 = (i7 & iBj2) << 1;
                                i7 = i8;
                            }
                            iArr2[i5] = abstractC0283bUUU2.kj(i7);
                            i5++;
                        }
                        if (new String(iArr2, 0, i5).equalsIgnoreCase(str)) {
                            this.UU = ((Integer) BH.Whz(97853, str2, -1)).intValue();
                        } else if (BN.KU.equalsIgnoreCase(str)) {
                            this.kU = Long.parseLong(str2);
                        } else if (BN.bU.equalsIgnoreCase(str)) {
                            this.bU = Long.parseLong(str2);
                        }
                    }
                }
            }
        }
    }

    public static Object Mmz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 3:
                VN vn = (VN) objArr[0];
                if (vn.XU == null) {
                    return new HN(vn.uU, null, null);
                }
                if ((!((Boolean) vn.uU.mnz(77253, new Object[0])).booleanValue() || vn.XU.xU != null) && ((Boolean) Kq.Npz(324455, vn.XU, vn.uU)).booleanValue()) {
                    C0295dW c0295dW = (C0295dW) vn.uU.mnz(267801, new Object[0]);
                    if (c0295dW.QU || ((Boolean) C0215Ew.shz(484104, vn.uU)).booleanValue()) {
                        return new HN(vn.uU, null, null);
                    }
                    Date date = vn.QU;
                    long jMax = date != null ? Math.max(0L, vn.bU - date.getTime()) : 0L;
                    if (vn.UU != -1) {
                        jMax = Math.max(jMax, TimeUnit.SECONDS.toMillis(vn.UU));
                    }
                    long j = vn.bU;
                    long j2 = j - vn.kU;
                    long j3 = (jMax & j2) + (jMax | j2) + (vn.xU - j);
                    long jLongValue = ((Long) vn.emz(175102, new Object[0])).longValue();
                    if (c0295dW.bU != -1) {
                        jLongValue = Math.min(jLongValue, TimeUnit.SECONDS.toMillis(c0295dW.bU));
                    }
                    long millis = 0;
                    long millis2 = c0295dW.gU != -1 ? TimeUnit.SECONDS.toMillis(c0295dW.gU) : 0L;
                    C0295dW c0295dW2 = (C0295dW) vn.XU.mnz(15452, new Object[0]);
                    if (!c0295dW2.VU && c0295dW.kU != -1) {
                        millis = TimeUnit.SECONDS.toMillis(c0295dW.kU);
                    }
                    if (!c0295dW2.QU) {
                        long j4 = j3;
                        while (j4 != 0) {
                            long j5 = millis2 ^ j4;
                            j4 = (millis2 & j4) << 1;
                            millis2 = j5;
                        }
                        if (millis2 < millis + jLongValue) {
                            C0260Vv c0260Vv = (C0260Vv) vn.XU.mnz(494411, new Object[0]);
                            short sUU = (short) (Xe.UU() ^ (-17608));
                            int[] iArr = new int["Zesphnd".length()];
                            Xr xr = new Xr("Zesphnd");
                            int i2 = 0;
                            while (xr.zm()) {
                                int iHm = xr.hm();
                                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                                int iBj = abstractC0283bUUU.bj(iHm);
                                int i3 = sUU ^ i2;
                                iArr[i2] = abstractC0283bUUU.kj((i3 & iBj) + (i3 | iBj));
                                i2++;
                            }
                            String str = new String(iArr, 0, i2);
                            if (millis2 >= jLongValue) {
                                int iUU = ZK.UU();
                                short s = (short) ((iUU | 30830) & ((~iUU) | (~30830)));
                                int iUU2 = ZK.UU();
                                short s2 = (short) ((iUU2 | 22336) & ((~iUU2) | (~22336)));
                                int[] iArr2 = new int["986%LwvqUQJ@kih^[k_db\u0013\u0014CUb^\\Z^O\tQZ\u0006XXDNF\u0002".length()];
                                Xr xr2 = new Xr("986%LwvqUQJ@kih^[k_db\u0013\u0014CUb^\\Z^O\tQZ\u0006XXDNF\u0002");
                                short s3 = 0;
                                while (xr2.zm()) {
                                    int iHm2 = xr2.hm();
                                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                                    iArr2[s3] = abstractC0283bUUU2.kj((((s & s3) + (s | s3)) + abstractC0283bUUU2.bj(iHm2)) - s2);
                                    int i4 = 1;
                                    while (i4 != 0) {
                                        int i5 = s3 ^ i4;
                                        i4 = (s3 & i4) << 1;
                                        s3 = i5 == true ? 1 : 0;
                                    }
                                }
                            }
                            if (j3 > 86400000) {
                                if (((C0295dW) vn.XU.mnz(283252, new Object[0])).bU == -1 && vn.vU == null) {
                                    int iUU3 = KK.UU();
                                }
                            }
                            return new HN(null, (C0222Hv) c0260Vv.mnz(391401, new Object[0]), null);
                        }
                    }
                    C0320gv c0320gv = (C0320gv) vn.uU.mnz(180255, new Object[0]);
                    String str2 = vn.gU;
                    if (str2 != null) {
                        int iUU4 = Xe.UU();
                        short s4 = (short) ((iUU4 | (-13965)) & ((~iUU4) | (~(-13965))));
                        short sUU2 = (short) (Xe.UU() ^ (-4931));
                        int[] iArr3 = new int["\u0007#h\t)'\u001dc\u0003\u0016(\u0016\u001a".length()];
                        Xr xr3 = new Xr("\u0007#h\t)'\u001dc\u0003\u0016(\u0016\u001a");
                        int i6 = 0;
                        while (xr3.zm()) {
                            int iHm3 = xr3.hm();
                            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                            int iBj2 = abstractC0283bUUU3.bj(iHm3);
                            short s5 = s4;
                            int i7 = i6;
                            while (i7 != 0) {
                                int i8 = s5 ^ i7;
                                i7 = (s5 & i7) << 1;
                                s5 = i8 == true ? 1 : 0;
                            }
                            while (iBj2 != 0) {
                                int i9 = s5 ^ iBj2;
                                iBj2 = (s5 & iBj2) << 1;
                                s5 = i9 == true ? 1 : 0;
                            }
                            int i10 = sUU2;
                            while (i10 != 0) {
                                int i11 = s5 ^ i10;
                                i10 = (s5 & i10) << 1;
                                s5 = i11 == true ? 1 : 0;
                            }
                            iArr3[i6] = abstractC0283bUUU3.kj(s5);
                            i6++;
                        }
                    } else {
                        Date date2 = vn.VU;
                        int iUU5 = qd.UU();
                        short s6 = (short) ((iUU5 | (-11454)) & ((~iUU5) | (~(-11454))));
                        int[] iArr4 = new int["z\u0019`\u0002%\u001b!\u001f#  i\u0011(.$'".length()];
                        Xr xr4 = new Xr("z\u0019`\u0002%\u001b!\u001f#  i\u0011(.$'");
                        int i12 = 0;
                        while (xr4.zm()) {
                            int iHm4 = xr4.hm();
                            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                            iArr4[i12] = abstractC0283bUUU4.kj(abstractC0283bUUU4.bj(iHm4) - ((s6 + s6) + i12));
                            i12 = (i12 & 1) + (i12 | 1);
                        }
                        String str3 = new String(iArr4, 0, i12);
                        if (date2 != null) {
                        } else if (vn.QU != null) {
                        }
                    }
                    C0234Kv c0234Kv = (C0234Kv) c0320gv.mnz(72102, new Object[0]);
                    return ((Boolean) C0215Ew.shz(484104, c0234Kv)).booleanValue() ? new HN(c0234Kv, vn.XU, null) : new HN(c0234Kv, null, null);
                }
                return new HN(vn.uU, null, null);
            default:
                return null;
        }
    }

    private Object emz(int i, Object... objArr) {
        long millis;
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 2:
                if (((C0295dW) this.XU.mnz(185402, new Object[0])).bU != -1) {
                    millis = TimeUnit.SECONDS.toMillis(r3.bU);
                } else {
                    millis = 0;
                    if (this.vU != null) {
                        Date date = this.QU;
                        long time = this.vU.getTime() - (date != null ? date.getTime() : this.bU);
                        if (time > 0) {
                            millis = time;
                        }
                    } else if (this.VU != null && ((String) this.XU.vU.KU.mnz(489263, new Object[0])) == null) {
                        Date date2 = this.QU;
                        long time2 = (date2 != null ? date2.getTime() : this.kU) - this.VU.getTime();
                        if (time2 > 0) {
                            millis = time2 / 10;
                        }
                    }
                }
                return Long.valueOf(millis);
            default:
                return null;
        }
    }

    public Object mnz(int i, Object... objArr) {
        return emz(i, objArr);
    }
}
