package qe;

import java.net.URL;

/* renamed from: qe.gv, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class C0320gv {
    public C0508zP KU;
    public Object UU;
    public String bU;
    public YW gU;
    public AbstractC0246Pv kU;

    public C0320gv() {
        int iUU = C0333iU.UU();
        short s = (short) ((iUU | 8544) & ((~iUU) | (~8544)));
        int[] iArr = new int["\u0001\u007f\u0010".length()];
        Xr xr = new Xr("\u0001\u007f\u0010");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[i] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (s ^ i));
            i++;
        }
        this.bU = new String(iArr, 0, i);
        this.gU = new YW();
    }

    private C0320gv(C0234Kv c0234Kv) {
        this.KU = c0234Kv.KU;
        this.bU = c0234Kv.bU;
        this.kU = c0234Kv.kU;
        this.UU = c0234Kv.UU;
        this.gU = (YW) c0234Kv.gU.mnz(489254, new Object[0]);
    }

    public /* synthetic */ C0320gv(C0234Kv c0234Kv, C0310fv c0310fv) {
        this(c0234Kv);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0, types: [java.lang.Object, qe.gv] */
    /* JADX WARN: Type inference failed for: r1v117, types: [int] */
    private Object NRz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                return this;
            case 2:
                if (this.KU != null) {
                    return new C0234Kv(this, null);
                }
                short sUU = (short) (C0478xe.UU() ^ (-23769));
                int iUU = C0478xe.UU();
                throw new IllegalStateException(LK.qU("b='Tqi:\u0001)\u0018\b", sUU, (short) ((iUU | (-32733)) & ((~iUU) | (~(-32733))))));
            case 3:
                String string = ((C0295dW) objArr[0]).toString();
                boolean zIsEmpty = string.isEmpty();
                int iUU2 = GZ.UU();
                short s = (short) (((~10030) & iUU2) | ((~iUU2) & 10030));
                int iUU3 = GZ.UU();
                short s2 = (short) (((~16518) & iUU3) | ((~iUU3) & 16518));
                int[] iArr = new int["(GJPN\u0017.[[ba_]".length()];
                Xr xr = new Xr("(GJPN\u0017.[[ba_]");
                int i2 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    short s3 = s;
                    int i3 = i2;
                    while (i3 != 0) {
                        int i4 = s3 ^ i3;
                        i3 = (s3 & i3) << 1;
                        s3 = i4 == true ? 1 : 0;
                    }
                    iArr[i2] = abstractC0283bUUU.kj((iBj - s3) - s2);
                    i2++;
                }
                String str = new String(iArr, 0, i2);
                return zIsEmpty ? (C0320gv) mnz(360510, str) : (C0320gv) mnz(370806, str, string);
            case 4:
                AbstractC0246Pv abstractC0246Pv = (AbstractC0246Pv) objArr[0];
                int iUU4 = Xe.UU();
                short s4 = (short) ((iUU4 | (-32306)) & ((~iUU4) | (~(-32306))));
                int[] iArr2 = new int[",,2*8(".length()];
                Xr xr2 = new Xr(",,2*8(");
                int i5 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    int iBj2 = abstractC0283bUUU2.bj(iHm2);
                    int i6 = s4 + s4;
                    int i7 = s4;
                    while (i7 != 0) {
                        int i8 = i6 ^ i7;
                        i7 = (i6 & i7) << 1;
                        i6 = i8;
                    }
                    int i9 = i5;
                    while (i9 != 0) {
                        int i10 = i6 ^ i9;
                        i9 = (i6 & i9) << 1;
                        i6 = i10;
                    }
                    iArr2[i5] = abstractC0283bUUU2.kj((i6 & iBj2) + (i6 | iBj2));
                    i5 = (i5 & 1) + (i5 | 1);
                }
                return (C0320gv) mnz(267808, new String(iArr2, 0, i5), abstractC0246Pv);
            case 5:
                int iUU5 = KK.UU();
                return (C0320gv) mnz(15458, Lq.xU("@\u000eY6", (short) (((~(-9884)) & iUU5) | ((~iUU5) & (-9884)))), null);
            case 6:
                return this;
            case 7:
                this.gU = (YW) ((ZP) objArr[0]).mnz(345054, new Object[0]);
                return this;
            case 8:
                String str2 = (String) objArr[0];
                AbstractC0246Pv abstractC0246Pv2 = (AbstractC0246Pv) objArr[1];
                if (str2 == null || str2.length() == 0) {
                    int iUU6 = ZK.UU();
                    short s5 = (short) (((~17572) & iUU6) | ((~iUU6) & 17572));
                    short sUU2 = (short) (ZK.UU() ^ 17501);
                    int[] iArr3 = new int["\u000bj\u001e8c@0q\u0018\u001eU\u0001,S)n\u0013Y_yq\u000b4QMs\u0013>_Pz`\u0004\"$Zc\u0017".length()];
                    Xr xr3 = new Xr("\u000bj\u001e8c@0q\u0018\u001eU\u0001,S)n\u0013Y_yq\u000b4QMs\u0013>_Pz`\u0004\"$Zc\u0017");
                    short s6 = 0;
                    while (xr3.zm()) {
                        int iHm3 = xr3.hm();
                        AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                        int iBj3 = abstractC0283bUUU3.bj(iHm3);
                        int i11 = s6 * sUU2;
                        int i12 = (i11 | s5) & ((~i11) | (~s5));
                        iArr3[s6] = abstractC0283bUUU3.kj((i12 & iBj3) + (i12 | iBj3));
                        int i13 = 1;
                        while (i13 != 0) {
                            int i14 = s6 ^ i13;
                            i13 = (s6 & i13) << 1;
                            s6 = i14 == true ? 1 : 0;
                        }
                    }
                    throw new IllegalArgumentException(new String(iArr3, 0, s6));
                }
                int iUU7 = KK.UU();
                short s7 = (short) (((~(-7426)) & iUU7) | ((~iUU7) & (-7426)));
                int iUU8 = KK.UU();
                String strPU = LX.pU("\u0006R&\\.-\u001a", s7, (short) ((iUU8 | (-16972)) & ((~iUU8) | (~(-16972)))));
                if (abstractC0246Pv2 != null && !((Boolean) C0489yT.FXz(453203, str2)).booleanValue()) {
                    StringBuilder sbAppend = new StringBuilder(strPU).append(str2);
                    int iUU9 = C0333iU.UU();
                    throw new IllegalArgumentException(sbAppend.append(C0470xS.UU("\u0011_hgi\u0016egm\u001ac]sc\u001fa!thuzkz|)lzp\u0007<", (short) ((iUU9 | 26974) & ((~iUU9) | (~26974))))).toString());
                }
                if (abstractC0246Pv2 != null || !((Boolean) C0489yT.FXz(448054, str2)).booleanValue()) {
                    this.bU = str2;
                    this.kU = abstractC0246Pv2;
                    return this;
                }
                StringBuilder sbAppend2 = new StringBuilder(strPU).append(str2);
                int iUU10 = Xe.UU();
                short s8 = (short) (((~(-3476)) & iUU10) | ((~iUU10) & (-3476)));
                int iUU11 = Xe.UU();
                throw new IllegalArgumentException(sbAppend2.append(ServiceConnectionC0361kT.XU("b1:9;g1+A1l/nB6CH9HJv:H>T\n", s8, (short) (((~(-8851)) & iUU11) | ((~iUU11) & (-8851))))).toString());
            case 9:
                AbstractC0246Pv abstractC0246Pv3 = (AbstractC0246Pv) objArr[0];
                int iUU12 = C0333iU.UU();
                return (C0320gv) mnz(442908, C0520zr.VU("8\\^?", (short) (((~16410) & iUU12) | ((~iUU12) & 16410))), abstractC0246Pv3);
            case 10:
                return this;
            case 11:
                String str3 = (String) objArr[0];
                if (str3 == null) {
                    int iUU13 = qd.UU();
                    short s9 = (short) (((~(-30486)) & iUU13) | ((~iUU13) & (-30486)));
                    short sUU3 = (short) (qd.UU() ^ (-16267));
                    int[] iArr4 = new int["gc\\\u000f+*\fY_UT".length()];
                    Xr xr4 = new Xr("gc\\\u000f+*\fY_UT");
                    short s10 = 0;
                    while (xr4.zm()) {
                        int iHm4 = xr4.hm();
                        AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                        int iBj4 = s9 + s10 + abstractC0283bUUU4.bj(iHm4);
                        int i15 = sUU3;
                        while (i15 != 0) {
                            int i16 = iBj4 ^ i15;
                            i15 = (iBj4 & i15) << 1;
                            iBj4 = i16;
                        }
                        iArr4[s10] = abstractC0283bUUU4.kj(iBj4);
                        int i17 = 1;
                        while (i17 != 0) {
                            int i18 = s10 ^ i17;
                            i17 = (s10 & i17) << 1;
                            s10 = i18 == true ? 1 : 0;
                        }
                    }
                    throw new IllegalArgumentException(new String(iArr4, 0, s10));
                }
                int iUU14 = Bf.UU();
                short s11 = (short) ((iUU14 | (-15679)) & ((~iUU14) | (~(-15679))));
                int[] iArr5 = new int["94y".length()];
                Xr xr5 = new Xr("94y");
                int i19 = 0;
                while (xr5.zm()) {
                    int iHm5 = xr5.hm();
                    AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                    int iBj5 = abstractC0283bUUU5.bj(iHm5);
                    short s12 = s11;
                    int i20 = i19;
                    while (i20 != 0) {
                        int i21 = s12 ^ i20;
                        i20 = (s12 & i20) << 1;
                        s12 = i21 == true ? 1 : 0;
                    }
                    while (iBj5 != 0) {
                        int i22 = s12 ^ iBj5;
                        iBj5 = (s12 & iBj5) << 1;
                        s12 = i22 == true ? 1 : 0;
                    }
                    iArr5[i19] = abstractC0283bUUU5.kj(s12);
                    i19++;
                }
                if (str3.regionMatches(true, 0, new String(iArr5, 0, i19), 0, 3)) {
                    int iUU15 = C0333iU.UU();
                    str3 = C0317gZ.KU("r}|w@", (short) ((iUU15 | 15496) & ((~iUU15) | (~15496)))) + str3.substring(3);
                } else {
                    int iUU16 = KK.UU();
                    if (str3.regionMatches(true, 0, C0300eb.QU("mjk3", (short) ((iUU16 | (-13601)) & ((~iUU16) | (~(-13601))))), 0, 4)) {
                        int iUU17 = C0478xe.UU();
                        short s13 = (short) ((iUU17 | (-7556)) & ((~iUU17) | (~(-7556))));
                        int iUU18 = C0478xe.UU();
                        short s14 = (short) ((iUU18 | (-9029)) & ((~iUU18) | (~(-9029))));
                        int[] iArr6 = new int["\u0016! \u001b\u001db".length()];
                        Xr xr6 = new Xr("\u0016! \u001b\u001db");
                        short s15 = 0;
                        while (xr6.zm()) {
                            int iHm6 = xr6.hm();
                            AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                            iArr6[s15] = abstractC0283bUUU6.kj((((s13 & s15) + (s13 | s15)) + abstractC0283bUUU6.bj(iHm6)) - s14);
                            s15 = (s15 & 1) + (s15 | 1);
                        }
                        str3 = new String(iArr6, 0, s15) + str3.substring(4);
                    }
                }
                C0508zP c0508zP = (C0508zP) C0508zP.cxz(319336, str3);
                if (c0508zP != null) {
                    return (C0320gv) mnz(427463, c0508zP);
                }
                throw new IllegalArgumentException(C0470xS.kU("NH@TMCBTFF\u0003YWR!\b", (short) (C0478xe.UU() ^ (-32542))) + str3);
            case 12:
                URL url = (URL) objArr[0];
                if (url == null) {
                    short sUU4 = (short) (C0333iU.UU() ^ 19852);
                    int iUU19 = C0333iU.UU();
                    throw new IllegalArgumentException(XW.jU("H}{\u0011tEw\u0016?P\u001b", sUU4, (short) ((iUU19 | 107) & ((~iUU19) | (~107)))));
                }
                C0508zP c0508zP2 = (C0508zP) C0508zP.cxz(190583, url);
                if (c0508zP2 != null) {
                    return (C0320gv) mnz(427463, c0508zP2);
                }
                throw new IllegalArgumentException(C0470xS.bU("ZTL`YON`RR\u000fec^-\u0014", (short) (qd.UU() ^ (-16749))) + url);
            case 13:
                C0508zP c0508zP3 = (C0508zP) objArr[0];
                if (c0508zP3 != null) {
                    this.KU = c0508zP3;
                    return this;
                }
                int iUU20 = C0478xe.UU();
                throw new IllegalArgumentException(uq.vU("qmj\u001d=<\"oi_b", (short) (((~(-27042)) & iUU20) | ((~iUU20) & (-27042)))));
            default:
                return null;
        }
    }

    public Object mnz(int i, Object... objArr) {
        return NRz(i, objArr);
    }
}
