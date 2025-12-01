package qe;

import java.security.SecureRandom;

/* renamed from: qe.Zs, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class C0274Zs extends MK {
    public static int KU = 0;
    public static int PU = 0;
    public static final SecureRandom VU;
    public static int gU = 0;
    public static boolean vU = false;

    static {
        int i = C0262Vx.UU;
        String str = C0377lr.bU;
        int i2 = 0;
        while (i2 < str.length()) {
            int length = str.length();
            if (str == null) {
                break;
            }
            BU.kU = str;
            Uf.xU(str);
            if (C0433tg.Ke(str) || length >= 0) {
                break;
            }
            int i3 = 2;
            while (i3 != 0) {
                int i4 = i2 ^ i3;
                i3 = (i2 & i3) << 1;
                i2 = i4;
            }
        }
        VU = new SecureRandom();
    }

    public C0274Zs() {
        if (C0413qZ.bU != null) {
            StringBuilder sbAppend = new StringBuilder().append(C0368kv.bU);
            int iUU = GZ.UU();
            int i = ((~(-110725654)) & 727642747) | ((~727642747) & (-110725654));
            int i2 = ((~i) & iUU) | ((~iUU) & i);
            int iUU2 = C0478xe.UU() ^ (-239382706);
            short sUU = (short) (Bf.UU() ^ i2);
            short sUU2 = (short) (Bf.UU() ^ iUU2);
            int[] iArr = new int["/G5#-\u001bh3\no".length()];
            Xr xr = new Xr("/G5#-\u001bh3\no");
            short s = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                short s2 = C0495yd.UU[s % C0495yd.UU.length];
                short s3 = sUU;
                int i3 = sUU;
                while (i3 != 0) {
                    int i4 = s3 ^ i3;
                    i3 = (s3 & i3) << 1;
                    s3 = i4 == true ? 1 : 0;
                }
                iArr[s] = abstractC0283bUUU.kj((s2 ^ (s3 + (s * sUU2))) + iBj);
                int i5 = 1;
                while (i5 != 0) {
                    int i6 = s ^ i5;
                    i5 = (s & i5) << 1;
                    s = i6 == true ? 1 : 0;
                }
            }
            sbAppend.append(new String(iArr, 0, s)).toString().length();
            double d = C0332iK.UU;
            double dLongBitsToDouble = Double.longBitsToDouble(((2533434822383791591L | 6286099942609570048L) & ((~2533434822383791591L) | (~6286099942609570048L))) ^ 5468538848412869863L);
            long j = (8243005413195295505L | 4150222134442287696L) & ((~8243005413195295505L) | (~4150222134442287696L));
            int iCeil = (int) Math.ceil(Math.abs((d * dLongBitsToDouble) / Double.longBitsToDouble((j | 861495185123697753L) & ((~j) | (~861495185123697753L)))));
            if (iCeil < 0) {
                double dLongBitsToDouble2 = Double.longBitsToDouble((((~908356919053367011L) & 7646212790249755174L) | ((~7646212790249755174L) & 908356919053367011L)) ^ (-6444948539581455163L));
                double dSin = Math.sin(Math.random());
                while (true) {
                    if (dLongBitsToDouble2 <= dSin && iCeil * dLongBitsToDouble2 < dSin) {
                        break;
                    }
                    int iUU3 = KK.UU() ^ ((387411385 | (-24105493)) & ((~387411385) | (~(-24105493))));
                    int iUU4 = Xe.UU();
                    C0365ke.bU = uq.vU("`Z=]bX\\T", (short) ((iUU4 | iUU3) & ((~iUU4) | (~iUU3))));
                    dLongBitsToDouble2 -= dLongBitsToDouble;
                    if (dSin > dLongBitsToDouble2 && C0339iq.iU(C0398pW.bU)) {
                        RunnableC0471xT.KU((int) dSin);
                        break;
                    }
                }
            }
        }
    }

    public static Object NBz(int i, Object... objArr) throws Exception {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 13:
                if (AsyncTaskC0272Zk.JU(UX.bU) && C0407qL.jU(0)) {
                    C0261Vw.VU(1);
                    C0261Vw.VU(1);
                    String str = C0413qZ.bU;
                    int i2 = 1968560639 ^ 1968542530;
                    int i3 = ((~683963558) & 683939210) | ((~683939210) & 683963558);
                    int iUU = GZ.UU();
                    short s = (short) (((~i2) & iUU) | ((~iUU) & i2));
                    short sUU = (short) (GZ.UU() ^ i3);
                    int[] iArr = new int["fX\u0015-8\u001bW/".length()];
                    Xr xr = new Xr("fX\u0015-8\u001bW/");
                    int i4 = 0;
                    while (xr.zm()) {
                        int iHm = xr.hm();
                        AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                        int iBj = abstractC0283bUUU.bj(iHm);
                        int i5 = i4 * sUU;
                        iArr[i4] = abstractC0283bUUU.kj(iBj - (((~s) & i5) | ((~i5) & s)));
                        i4++;
                    }
                    C0261Vw.VU(str.compareTo(new String(iArr, 0, i4)));
                }
                Zd.gU();
                break;
            case 15:
                double dRandom = Math.random();
                long jKU = Bf.kU();
                if (dRandom * Double.longBitsToDouble(((~(-6285783940449117489L)) & jKU) | ((~jKU) & (-6285783940449117489L))) < 0.0d) {
                    switch (C0262Vx.UU) {
                        case 1:
                            C0332iK.UU += C0332iK.UU;
                        case 2:
                            C0332iK.UU += C0332iK.UU;
                        case 3:
                            float f = C0332iK.UU;
                            float f2 = C0332iK.UU;
                            int i6 = ((~1845581579) & 747520387) | ((~747520387) & 1845581579);
                            C0332iK.UU = f - (f2 * Float.intBitsToFloat((i6 | (-2104551800)) & ((~i6) | (~(-2104551800)))));
                            break;
                    }
                }
                Zd.gU();
                if (AsyncTaskC0272Zk.JU(JZ.bU)) {
                    C0276Zw.UU(Float.intBitsToFloat(qd.UU() ^ 410323191));
                }
                C0274Zs c0274Zs = new C0274Zs();
                int i7 = gU;
                int i8 = KU;
                TZ.kU(0.0f);
                c0274Zs.bh(i7, i8);
                break;
            case 16:
                boolean z = vU;
                int i9 = (963901901 | 910807036) & ((~963901901) | (~910807036));
                int i10 = ((~(-255487535)) & i9) | ((~i9) & (-255487535));
                int iUU2 = C0333iU.UU() ^ (1598720521 ^ 1738437763);
                int iUU3 = Xe.UU();
                short s2 = (short) ((iUU3 | i10) & ((~iUU3) | (~i10)));
                int iUU4 = Xe.UU();
                short s3 = (short) (((~iUU2) & iUU4) | ((~iUU4) & iUU2));
                int[] iArr2 = new int["cdefghXdXYc'()*+,-".length()];
                Xr xr2 = new Xr("cdefghXdXYc'()*+,-");
                int i11 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    int iBj2 = abstractC0283bUUU2.bj(iHm2);
                    short s4 = s2;
                    int i12 = i11;
                    while (i12 != 0) {
                        int i13 = s4 ^ i12;
                        i12 = (s4 & i12) << 1;
                        s4 = i13 == true ? 1 : 0;
                    }
                    iArr2[i11] = abstractC0283bUUU2.kj((iBj2 - s4) - s3);
                    int i14 = 1;
                    while (i14 != 0) {
                        int i15 = i11 ^ i14;
                        i14 = (i11 & i14) << 1;
                        i11 = i15;
                    }
                }
                if (C0433tg.Ke(new String(iArr2, 0, i11))) {
                    C0327hf.bU = "";
                    JZ.bU = 0;
                    C0332iK.UU = 0.0f;
                }
                if (!z) {
                    if (JZ.kU.length() != 0) {
                        C0332iK.UU = r1.length();
                    }
                    String strUU = UU();
                    RunnableC0471xT.bU(C0332iK.UU);
                    if (C0407qL.jU(C0216Fk.UU)) {
                        C0276Zw.UU(0 - 1);
                    }
                    String strGU = gU();
                    String str2 = C0327hf.bU;
                    if (str2 != null) {
                        RunnableC0471xT.KU(str2.indexOf(((~308649647) & 308649676) | ((~308649676) & 308649647)));
                    }
                    Zd.vU(strUU, strGU);
                    break;
                } else {
                    switch (XT.UU % 8) {
                        case 0:
                            C0241Nk.QU(C0308fk.bU);
                            break;
                        case 1:
                            C0351jk.XU(C0327hf.bU);
                        default:
                            RunnableC0471xT.KU(0);
                            break;
                    }
                    vU();
                    if (RK.UU == null) {
                        String str3 = BU.kU;
                        int i16 = ((~879963482) & 2001659697) | ((~2001659697) & 879963482);
                        short sUU2 = (short) (ZK.UU() ^ ((i16 | 1128118688) & ((~i16) | (~1128118688))));
                        int[] iArr3 = new int["\u0005\u0004\u0003PO\u0002\u0001".length()];
                        Xr xr3 = new Xr("\u0005\u0004\u0003PO\u0002\u0001");
                        int i17 = 0;
                        while (xr3.zm()) {
                            int iHm3 = xr3.hm();
                            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                            int iBj3 = abstractC0283bUUU3.bj(iHm3);
                            short s5 = sUU2;
                            int i18 = sUU2;
                            while (i18 != 0) {
                                int i19 = s5 ^ i18;
                                i18 = (s5 & i18) << 1;
                                s5 = i19 == true ? 1 : 0;
                            }
                            int i20 = sUU2;
                            while (i20 != 0) {
                                int i21 = s5 ^ i20;
                                i20 = (s5 & i20) << 1;
                                s5 = i21 == true ? 1 : 0;
                            }
                            int i22 = s5 + i17;
                            iArr3[i17] = abstractC0283bUUU3.kj((i22 & iBj3) + (i22 | iBj3));
                            i17++;
                        }
                        String str4 = new String(iArr3, 0, i17);
                        int iUU5 = Xe.UU();
                        short sUU3 = (short) (qd.UU() ^ ((iUU5 | 430324785) & ((~iUU5) | (~430324785))));
                        int[] iArr4 = new int["h;\u0005d:".length()];
                        Xr xr4 = new Xr("h;\u0005d:");
                        int i23 = 0;
                        while (xr4.zm()) {
                            int iHm4 = xr4.hm();
                            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                            int iBj4 = abstractC0283bUUU4.bj(iHm4);
                            short s6 = C0495yd.UU[i23 % C0495yd.UU.length];
                            int i24 = (sUU3 & sUU3) + (sUU3 | sUU3);
                            int i25 = i23;
                            while (i25 != 0) {
                                int i26 = i24 ^ i25;
                                i25 = (i24 & i25) << 1;
                                i24 = i26;
                            }
                            int i27 = (s6 | i24) & ((~s6) | (~i24));
                            iArr4[i23] = abstractC0283bUUU4.kj((i27 & iBj4) + (i27 | iBj4));
                            int i28 = 1;
                            while (i28 != 0) {
                                int i29 = i23 ^ i28;
                                i28 = (i23 & i28) << 1;
                                i23 = i29;
                            }
                        }
                        str3.replaceAll(str4, new String(iArr4, 0, i23));
                        break;
                    }
                }
                break;
        }
        return null;
    }

    public static String UU() {
        return (String) NBz(128761, new Object[0]);
    }

    public static String gU() {
        return (String) NBz(133912, new Object[0]);
    }

    private Object iBz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 2:
                boolean z = vU;
                if (Math.random() * Double.longBitsToDouble(1924372300598298590L ^ 6552102392698193886L) < 0.0d) {
                    BU.bU = JZ.bU - ((UX.bU * 2) - UX.bU);
                }
                if (!z) {
                    int i2 = PU;
                    SecureRandom secureRandom = VU;
                    int iUU = Bf.UU();
                    int i3 = ((~1185733291) & iUU) | ((~iUU) & 1185733291);
                    RunnableC0471xT.bU(C0332iK.UU + C0332iK.UU);
                    RunnableC0471xT.KU(new Float(C0332iK.UU).intValue() % 34);
                    int iNextInt = secureRandom.nextInt(i3);
                    JZ.kU = String.valueOf(JZ.bU % 10);
                    if (i2 > iNextInt) {
                        if (C0368kv.bU.length() != 0) {
                            C0332iK.UU = r1.length();
                            break;
                        }
                    }
                } else {
                    if (C0433tg.Ke(BU.kU)) {
                        C0365ke.bU = "";
                    }
                    String str = C0327hf.bU;
                    if (str != null) {
                        C0216Fk.UU = str.hashCode();
                    }
                    Zh();
                    int i4 = XT.UU;
                    while (C0407qL.jU(i4)) {
                        VK.PU(Integer.numberOfLeadingZeros(C0299eW.UU));
                    }
                    break;
                }
                break;
        }
        return null;
    }

    public static void vU() throws Exception {
        NBz(458365, new Object[0]);
    }

    @Override // qe.MK
    public void YD() {
        iBz(10302, new Object[0]);
    }

    public Object mnz(int i, Object... objArr) {
        return iBz(i, objArr);
    }
}
