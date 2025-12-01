package qe;

import java.util.Date;
import java.util.List;
import java.util.regex.Pattern;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class GW {
    public static final Pattern BU;
    public static final Pattern XU;
    public static final Pattern uU;
    public static final Pattern xU;
    public final String KU;
    public final boolean PU;
    public final boolean QU;
    public final long UU;
    public final boolean VU;
    public final String bU;
    public final String gU;
    public final String kU;
    public final boolean vU;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v30, types: [int] */
    static {
        int iUU = GZ.UU();
        BU = Pattern.compile(ServiceConnectionC0361kT.gU("d\u0018\u001f5jcj3]\u000f\u0011\u000e\u0015\rX", (short) (((~12673) & iUU) | ((~iUU) & 12673))));
        int iUU2 = Bf.UU();
        XU = Pattern.compile(C0317gZ.KU("DZ\u0004B@\u0002w\u0004\u0011yws\r|o\u007f\tlz{\u0005tg~\u0001mwo|isix\\o`tj[epbUel]]chOOL\u0011\u0015\u0010", (short) (((~(-6850)) & iUU2) | ((~iUU2) & (-6850)))));
        xU = Pattern.compile(C0300eb.QU("Cv\u0002\u0018HBK\u0016<mspsk;", (short) (Bf.UU() ^ (-19875))));
        int iUU3 = Bf.UU();
        short s = (short) (((~(-640)) & iUU3) | ((~iUU3) & (-640)));
        short sUU = (short) (Bf.UU() ^ (-32223));
        int[] iArr = new int["+^e{0*/y$4!T[q& %o\u001a*\u0017JQg\u001c\u0016\u001be\u0010AC@G?\u000b".length()];
        Xr xr = new Xr("+^e{0*/y$4!T[q& %o\u001a*\u0017JQg\u001c\u0016\u001be\u0010AC@G?\u000b");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i = (s & s2) + (s | s2);
            while (iBj != 0) {
                int i2 = i ^ iBj;
                iBj = (i & iBj) << 1;
                i = i2;
            }
            iArr[s2] = abstractC0283bUUU.kj(i - sUU);
            s2 = (s2 & 1) + (s2 | 1);
        }
        uU = Pattern.compile(new String(iArr, 0, s2));
    }

    private GW(String str, String str2, long j, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4) {
        this.kU = str;
        this.KU = str2;
        this.UU = j;
        this.bU = str3;
        this.gU = str4;
        this.QU = z;
        this.vU = z2;
        this.PU = z3;
        this.VU = z4;
    }

    private GW(C0491yW c0491yW) {
        if (c0491yW.kU == null) {
            throw new IllegalArgumentException(C0470xS.bU("\u001f3(,%'5q3'4-h\u0007\bk;C;<", (short) (Xe.UU() ^ (-20622))));
        }
        if (c0491yW.KU == null) {
            short sUU = (short) (ZK.UU() ^ 28854);
            int iUU = ZK.UU();
            throw new IllegalArgumentException(C0388nq.GU("y\f~\u0001ww\u0004>\u0006oy\u0002p*FE'tzpo", sUU, (short) (((~30321) & iUU) | ((~iUU) & 30321))));
        }
        if (c0491yW.bU != null) {
            this.kU = c0491yW.kU;
            this.KU = c0491yW.KU;
            this.UU = c0491yW.UU;
            this.bU = c0491yW.bU;
            this.gU = c0491yW.gU;
            this.QU = c0491yW.QU;
            this.vU = c0491yW.vU;
            this.VU = c0491yW.VU;
            this.PU = c0491yW.PU;
            return;
        }
        int iUU2 = KK.UU();
        short s = (short) (((~(-7597)) & iUU2) | ((~iUU2) & (-7597)));
        int[] iArr = new int["\u0018,!%\u001e .j\".-\"+1c\u0002\u0003f6>67".length()];
        Xr xr = new Xr("\u0018,!%\u001e .j\".-\"+1c\u0002\u0003f6>67");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i2 = (s & s) + (s | s);
            int i3 = s;
            while (i3 != 0) {
                int i4 = i2 ^ i3;
                i3 = (i2 & i3) << 1;
                i2 = i4;
            }
            iArr[i] = abstractC0283bUUU.kj(iBj - ((i2 & i) + (i2 | i)));
            i = (i & 1) + (i | 1);
        }
        throw new IllegalArgumentException(new String(iArr, 0, i));
    }

    public /* synthetic */ GW(C0491yW c0491yW, XW xw) {
        this(c0491yW);
    }

    public static List<GW> KU(C0508zP c0508zP, ZP zp) {
        return (List) Tdz(25760, c0508zP, zp);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v93, types: [int] */
    private Object Rdz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                C0508zP c0508zP = (C0508zP) objArr[0];
                boolean z = false;
                if ((this.PU ? ((String) c0508zP.mnz(200858, new Object[0])).equals(this.bU) : ((Boolean) Tdz(118458, c0508zP, this.bU)).booleanValue()) && ((Boolean) Tdz(61812, c0508zP, this.gU)).booleanValue() && (!this.QU || ((Boolean) c0508zP.mnz(77259, new Object[0])).booleanValue())) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 2:
                return this.kU;
            case 1223:
                Object obj = objArr[0];
                boolean z2 = false;
                if (obj instanceof GW) {
                    GW gw = (GW) obj;
                    if (gw.kU.equals(this.kU) && gw.KU.equals(this.KU) && gw.bU.equals(this.bU) && gw.gU.equals(this.gU) && gw.UU == this.UU && gw.QU == this.QU && gw.vU == this.vU && gw.VU == this.VU && gw.PU == this.PU) {
                        z2 = true;
                    }
                }
                return Boolean.valueOf(z2);
            case 2536:
                int iHashCode = (527 + this.kU.hashCode()) * 31;
                int iHashCode2 = this.KU.hashCode();
                while (iHashCode2 != 0) {
                    int i2 = iHashCode ^ iHashCode2;
                    iHashCode2 = (iHashCode & iHashCode2) << 1;
                    iHashCode = i2;
                }
                int iHashCode3 = ((((iHashCode * 31) + this.bU.hashCode()) * 31) + this.gU.hashCode()) * 31;
                long j = this.UU;
                long j2 = j >>> 32;
                int i3 = (int) (((~j2) & j) | ((~j) & j2));
                while (i3 != 0) {
                    int i4 = iHashCode3 ^ i3;
                    i3 = (iHashCode3 & i3) << 1;
                    iHashCode3 = i4;
                }
                int i5 = iHashCode3 * 31;
                int i6 = !this.QU ? 1 : 0;
                while (i6 != 0) {
                    int i7 = i5 ^ i6;
                    i6 = (i5 & i6) << 1;
                    i5 = i7;
                }
                int i8 = i5 * 31;
                int i9 = !this.vU ? 1 : 0;
                while (i9 != 0) {
                    int i10 = i8 ^ i9;
                    i9 = (i8 & i9) << 1;
                    i8 = i10;
                }
                int i11 = i8 * 31;
                int i12 = !this.VU ? 1 : 0;
                int i13 = ((i11 & i12) + (i11 | i12)) * 31;
                int i14 = !this.PU ? 1 : 0;
                return Integer.valueOf((i13 & i14) + (i13 | i14));
            case 4856:
                StringBuilder sb = new StringBuilder();
                sb.append(this.kU);
                sb.append('=');
                sb.append(this.KU);
                if (this.VU) {
                    if (this.UU == Long.MIN_VALUE) {
                        int iUU = qd.UU();
                        short s = (short) (((~(-4574)) & iUU) | ((~iUU) & (-4574)));
                        int[] iArr = new int["4\u0018dWm!TYV-\u001f".length()];
                        Xr xr = new Xr("4\u0018dWm!TYV-\u001f");
                        int i15 = 0;
                        while (xr.zm()) {
                            int iHm = xr.hm();
                            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                            int iBj = abstractC0283bUUU.bj(iHm);
                            int i16 = (s & s) + (s | s) + i15;
                            iArr[i15] = abstractC0283bUUU.kj((i16 & iBj) + (i16 | iBj));
                            int i17 = 1;
                            while (i17 != 0) {
                                int i18 = i15 ^ i17;
                                i17 = (i15 & i17) << 1;
                                i15 = i18;
                            }
                        }
                        sb.append(new String(iArr, 0, i15));
                    } else {
                        int iUU2 = KK.UU();
                        sb.append(C0300eb.QU("\u0018{@RQIQCH\u0011", (short) (((~(-2916)) & iUU2) | ((~iUU2) & (-2916))))).append((String) QN.Fwz(278103, new Date(this.UU)));
                    }
                }
                if (!this.PU) {
                    int iUU3 = Bf.UU();
                    sb.append(C0290cX.uU("7\u001b^heX_c1", (short) (((~(-30293)) & iUU3) | ((~iUU3) & (-30293))), (short) (Bf.UU() ^ (-29781)))).append(this.bU);
                }
                int iUU4 = C0333iU.UU();
                short s2 = (short) ((iUU4 | 29381) & ((~iUU4) | (~29381)));
                int[] iArr2 = new int["X>\u0010\u0002\u0016\u000b`".length()];
                Xr xr2 = new Xr("X>\u0010\u0002\u0016\u000b`");
                int i19 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    int iBj2 = abstractC0283bUUU2.bj(iHm2);
                    int i20 = s2 + s2;
                    int i21 = s2;
                    while (i21 != 0) {
                        int i22 = i20 ^ i21;
                        i21 = (i20 & i21) << 1;
                        i20 = i22;
                    }
                    iArr2[i19] = abstractC0283bUUU2.kj(iBj2 - ((i20 & i19) + (i20 | i19)));
                    i19++;
                }
                sb.append(new String(iArr2, 0, i19)).append(this.gU);
                if (this.QU) {
                    short sUU = (short) (Xe.UU() ^ (-21605));
                    int iUU5 = Xe.UU();
                    short s3 = (short) (((~(-3643)) & iUU5) | ((~iUU5) & (-3643)));
                    int[] iArr3 = new int["`D\u0017\b\u0005\u0016\u0012\u0004".length()];
                    Xr xr3 = new Xr("`D\u0017\b\u0005\u0016\u0012\u0004");
                    short s4 = 0;
                    while (xr3.zm()) {
                        int iHm3 = xr3.hm();
                        AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                        iArr3[s4] = abstractC0283bUUU3.kj(sUU + s4 + abstractC0283bUUU3.bj(iHm3) + s3);
                        int i23 = 1;
                        while (i23 != 0) {
                            int i24 = s4 ^ i23;
                            i23 = (s4 & i23) << 1;
                            s4 = i24 == true ? 1 : 0;
                        }
                    }
                    sb.append(new String(iArr3, 0, s4));
                }
                if (this.vU) {
                    short sUU2 = (short) (qd.UU() ^ (-26985));
                    int[] iArr4 = new int["7\u001dfstqqqp~".length()];
                    Xr xr4 = new Xr("7\u001dfstqqqp~");
                    short s5 = 0;
                    while (xr4.zm()) {
                        int iHm4 = xr4.hm();
                        AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                        int iBj3 = abstractC0283bUUU4.bj(iHm4);
                        short s6 = sUU2;
                        int i25 = sUU2;
                        while (i25 != 0) {
                            int i26 = s6 ^ i25;
                            i25 = (s6 & i25) << 1;
                            s6 = i26 == true ? 1 : 0;
                        }
                        iArr4[s5] = abstractC0283bUUU4.kj(iBj3 - (s6 + s5));
                        s5 = (s5 & 1) + (s5 | 1);
                    }
                    sb.append(new String(iArr4, 0, s5));
                }
                return sb.toString();
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0412  */
    /* JADX WARN: Type inference failed for: r0v243, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object Tdz(int r39, java.lang.Object... r40) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 2074
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qe.GW.Tdz(int, java.lang.Object[]):java.lang.Object");
    }

    public boolean equals(Object obj) {
        return ((Boolean) Rdz(351423, obj)).booleanValue();
    }

    public int hashCode() {
        return ((Integer) Rdz(342436, new Object[0])).intValue();
    }

    public Object mnz(int i, Object... objArr) {
        return Rdz(i, objArr);
    }

    public String toString() {
        return (String) Rdz(231456, new Object[0]);
    }
}
