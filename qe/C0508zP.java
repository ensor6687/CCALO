package qe;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import okhttp3.HttpUrl$Builder$ParseResult;
import org.apache.commons.io.IOUtils;

/* renamed from: qe.zP, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0508zP {
    static final String BU;
    static final String GU;
    static final String IU;
    static final String JU;
    static final String XU;
    public static final char[] iU;
    static final String jU;
    static final String pU;
    static final String qU;
    static final String uU;
    static final String xU = "";
    public final String KU;
    public final String PU;
    public final List<String> QU;
    public final int UU;
    public final List<String> VU;
    public final String bU;
    public final String gU;
    public final String kU;
    public final String vU;

    static {
        int iUU = Bf.UU();
        BU = QS.PU("CDHZZZZZ[uvvw\u0012\u0013\u0011BnP3", (short) ((iUU | (-25719)) & ((~iUU) | (~(-25719)))));
        int iUU2 = qd.UU();
        short s = (short) ((iUU2 | (-3725)) & ((~iUU2) | (~(-3725))));
        int[] iArr = new int["H\u001ani^\u0019".length()];
        Xr xr = new Xr("H\u001ani^\u0019");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s2 = C0495yd.UU[i % C0495yd.UU.length];
            int i2 = (s & s) + (s | s) + i;
            int i3 = ((~i2) & s2) | ((~s2) & i2);
            while (iBj != 0) {
                int i4 = i3 ^ iBj;
                iBj = (i3 & iBj) << 1;
                i3 = i4;
            }
            iArr[i] = abstractC0283bUUU.kj(i3);
            i = (i & 1) + (i | 1);
        }
        qU = new String(iArr, 0, i);
        int iUU3 = Xe.UU();
        short s3 = (short) (((~(-27907)) & iUU3) | ((~iUU3) & (-27907)));
        int iUU4 = Xe.UU();
        IU = LX.pU("k{]_\u001b7", s3, (short) ((iUU4 | (-31982)) & ((~iUU4) | (~(-31982)))));
        int iUU5 = C0333iU.UU();
        short s4 = (short) (((~27496) & iUU5) | ((~iUU5) & 27496));
        int[] iArr2 = new int["^ag}\u0001fj\u0003".length()];
        Xr xr2 = new Xr("^ag}\u0001fj\u0003");
        int i5 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            iArr2[i5] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - ((s4 & i5) + (s4 | i5)));
            i5++;
        }
        pU = new String(iArr2, 0, i5);
        int iUU6 = qd.UU();
        short s5 = (short) (((~(-11490)) & iUU6) | ((~iUU6) & (-11490)));
        int iUU7 = qd.UU();
        jU = ServiceConnectionC0361kT.XU("&)", s5, (short) ((iUU7 | (-31482)) & ((~iUU7) | (~(-31482)))));
        int iUU8 = C0478xe.UU();
        JU = TL.JU("d\u001a-h\u0002%xs*m\u00141\u000e", (short) ((iUU8 | (-23704)) & ((~iUU8) | (~(-23704)))), (short) (C0478xe.UU() ^ (-28341)));
        int iUU9 = Xe.UU();
        short s6 = (short) ((iUU9 | (-5397)) & ((~iUU9) | (~(-5397))));
        int[] iArr3 = new int["+\u0006\u0019Hq%\u0016_6QUtGhRsp\bC\u000b".length()];
        Xr xr3 = new Xr("+\u0006\u0019Hq%\u0016_6QUtGhRsp\bC\u000b");
        int i6 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj2 = abstractC0283bUUU3.bj(iHm3);
            short s7 = C0495yd.UU[i6 % C0495yd.UU.length];
            short s8 = s6;
            int i7 = i6;
            while (i7 != 0) {
                int i8 = s8 ^ i7;
                i7 = (s8 & i7) << 1;
                s8 = i8 == true ? 1 : 0;
            }
            iArr3[i6] = abstractC0283bUUU3.kj(iBj2 - (s7 ^ s8));
            i6++;
        }
        uU = new String(iArr3, 0, i6);
        short sUU = (short) (qd.UU() ^ (-31984));
        int[] iArr4 = new int["wxx\u0011\u0012/01KKK".length()];
        Xr xr4 = new Xr("wxx\u0011\u0012/01KKK");
        int i9 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            int iBj3 = abstractC0283bUUU4.bj(iHm4);
            int i10 = sUU + i9;
            iArr4[i9] = abstractC0283bUUU4.kj((i10 & iBj3) + (i10 | iBj3));
            i9++;
        }
        XU = new String(iArr4, 0, i9);
        int iUU10 = Xe.UU();
        short s9 = (short) (((~(-11738)) & iUU10) | ((~iUU10) & (-11738)));
        int[] iArr5 = new int["/04FFFFFGabbc}~|.Z<\u001f!\u001b\u001d  \"s".length()];
        Xr xr5 = new Xr("/04FFFFFGabbc}~|.Z<\u001f!\u001b\u001d  \"s");
        int i11 = 0;
        while (xr5.zm()) {
            int iHm5 = xr5.hm();
            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
            int iBj4 = abstractC0283bUUU5.bj(iHm5);
            int i12 = (s9 & s9) + (s9 | s9);
            int i13 = (i12 & i11) + (i12 | i11);
            while (iBj4 != 0) {
                int i14 = i13 ^ iBj4;
                iBj4 = (i13 & iBj4) << 1;
                i13 = i14;
            }
            iArr5[i11] = abstractC0283bUUU5.kj(i13);
            i11 = (i11 & 1) + (i11 | 1);
        }
        GU = new String(iArr5, 0, i11);
        iU = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    }

    private C0508zP(KP kp) {
        this.KU = kp.PU;
        this.vU = (String) cxz(216338, kp.gU, false);
        this.gU = (String) cxz(216338, kp.kU, false);
        this.kU = kp.KU;
        this.UU = ((Integer) kp.mnz(77256, new Object[0])).intValue();
        this.VU = XU(kp.VU, false);
        this.QU = kp.vU != null ? XU(kp.vU, true) : null;
        this.bU = kp.bU != null ? (String) cxz(216338, kp.bU, false) : null;
        this.PU = kp.toString();
    }

    public /* synthetic */ C0508zP(KP kp, C0360kP c0360kP) {
        this(kp);
    }

    private List<String> XU(List<String> list, boolean z) {
        return (List) nxz(5189, list, Boolean.valueOf(z));
    }

    /* JADX WARN: Removed duplicated region for block: B:158:0x0592 A[PHI: r5
  0x0592: PHI (r5v7 int) = (r5v3 int), (r5v3 int), (r5v8 int) binds: [B:153:0x0568, B:155:0x056c, B:157:0x0590] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object cxz(int r20, java.lang.Object... r21) throws java.net.MalformedURLException, java.net.UnknownHostException {
        /*
            Method dump skipped, instructions count: 1914
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qe.C0508zP.cxz(int, java.lang.Object[]):java.lang.Object");
    }

    private Object nxz(int i, Object... objArr) throws MalformedURLException, UnknownHostException {
        URI uriCreate;
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                if (this.bU == null) {
                    return null;
                }
                int iIndexOf = this.PU.indexOf(35);
                int i2 = 1;
                while (i2 != 0) {
                    int i3 = iIndexOf ^ i2;
                    i2 = (iIndexOf & i2) << 1;
                    iIndexOf = i3;
                }
                return this.PU.substring(iIndexOf);
            case 2:
                if (this.gU.isEmpty()) {
                    return "";
                }
                String str = this.PU;
                int length = this.KU.length();
                return this.PU.substring(str.indexOf(58, (length & 3) + (length | 3)) + 1, this.PU.indexOf(64));
            case 3:
                String str2 = this.PU;
                int length2 = this.KU.length();
                int iIndexOf2 = str2.indexOf(47, (length2 & 3) + (length2 | 3));
                String str3 = this.PU;
                int length3 = str3.length();
                short sUU = (short) (qd.UU() ^ (-28078));
                int iUU = qd.UU();
                short s = (short) (((~(-17176)) & iUU) | ((~iUU) & (-17176)));
                int[] iArr = new int["\u000b;".length()];
                Xr xr = new Xr("\u000b;");
                int i4 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    int i5 = i4 * s;
                    iArr[i4] = abstractC0283bUUU.kj(iBj - ((i5 | sUU) & ((~i5) | (~sUU))));
                    i4++;
                }
                return this.PU.substring(iIndexOf2, ((Integer) C0269Yv.nBz(211161, str3, Integer.valueOf(iIndexOf2), Integer.valueOf(length3), new String(iArr, 0, i4))).intValue());
            case 4:
                String str4 = this.PU;
                int length4 = this.KU.length();
                int iIndexOf3 = str4.indexOf(47, (length4 & 3) + (length4 | 3));
                String str5 = this.PU;
                int length5 = str5.length();
                int iUU2 = ZK.UU();
                short s2 = (short) (((~9992) & iUU2) | ((~iUU2) & 9992));
                int iUU3 = ZK.UU();
                int iIntValue = ((Integer) C0269Yv.nBz(211161, str5, Integer.valueOf(iIndexOf3), Integer.valueOf(length5), C0368kv.BU("jO", s2, (short) ((iUU3 | 24277) & ((~iUU3) | (~24277)))))).intValue();
                ArrayList arrayList = new ArrayList();
                while (iIndexOf3 < iIntValue) {
                    int i6 = iIndexOf3 + 1;
                    int iIntValue2 = ((Integer) C0269Yv.nBz(252360, this.PU, Integer.valueOf(i6), Integer.valueOf(iIntValue), Character.valueOf(IOUtils.DIR_SEPARATOR_UNIX))).intValue();
                    arrayList.add(this.PU.substring(i6, iIntValue2));
                    iIndexOf3 = iIntValue2;
                }
                return arrayList;
            case 5:
                if (this.QU == null) {
                    return null;
                }
                int iIndexOf4 = this.PU.indexOf(63);
                int i7 = (iIndexOf4 & 1) + (1 | iIndexOf4);
                String str6 = this.PU;
                return this.PU.substring(i7, ((Integer) C0269Yv.nBz(252360, str6, Integer.valueOf(iIndexOf4 + 2), Integer.valueOf(str6.length()), '#')).intValue());
            case 6:
                if (this.vU.isEmpty()) {
                    return "";
                }
                int length6 = this.KU.length() + 3;
                String str7 = this.PU;
                int length7 = str7.length();
                int iUU4 = C0333iU.UU();
                short s3 = (short) ((iUU4 | 32158) & ((~iUU4) | (~32158)));
                int[] iArr2 = new int["\"'".length()];
                Xr xr2 = new Xr("\"'");
                int i8 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    int iBj2 = abstractC0283bUUU2.bj(iHm2);
                    int i9 = s3 + s3 + s3 + i8;
                    iArr2[i8] = abstractC0283bUUU2.kj((i9 & iBj2) + (i9 | iBj2));
                    i8++;
                }
                return this.PU.substring(length6, ((Integer) C0269Yv.nBz(211161, str7, Integer.valueOf(length6), Integer.valueOf(length7), new String(iArr2, 0, i8))).intValue());
            case 7:
                return this.bU;
            case 8:
                return this.kU;
            case 9:
                String str8 = this.KU;
                int iUU5 = GZ.UU();
                short s4 = (short) ((iUU5 | 22952) & ((~iUU5) | (~22952)));
                int[] iArr3 = new int["S\u0017xTO".length()];
                Xr xr3 = new Xr("S\u0017xTO");
                int i10 = 0;
                while (xr3.zm()) {
                    int iHm3 = xr3.hm();
                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                    int iBj3 = abstractC0283bUUU3.bj(iHm3);
                    short s5 = C0495yd.UU[i10 % C0495yd.UU.length];
                    int i11 = s4 + s4;
                    int i12 = i10;
                    while (i12 != 0) {
                        int i13 = i11 ^ i12;
                        i12 = (i11 & i12) << 1;
                        i11 = i13;
                    }
                    iArr3[i10] = abstractC0283bUUU3.kj(((s5 | i11) & ((~s5) | (~i11))) + iBj3);
                    i10++;
                }
                return Boolean.valueOf(str8.equals(new String(iArr3, 0, i10)));
            case 10:
                return this.gU;
            case 11:
                return this.VU;
            case 12:
                return Integer.valueOf(this.VU.size());
            case 13:
                if (this.QU == null) {
                    return null;
                }
                StringBuilder sb = new StringBuilder();
                pU(sb, this.QU);
                return sb.toString();
            case 14:
                String str9 = (String) objArr[0];
                List<String> list = this.QU;
                if (list == null) {
                    return null;
                }
                int size = list.size();
                int i14 = 0;
                while (i14 < size) {
                    if (str9.equals(this.QU.get(i14))) {
                        List<String> list2 = this.QU;
                        int i15 = 1;
                        while (i15 != 0) {
                            int i16 = i14 ^ i15;
                            i15 = (i14 & i15) << 1;
                            i14 = i16;
                        }
                        return list2.get(i14);
                    }
                    i14 += 2;
                }
                return null;
            case 15:
                return this.QU.get(((Integer) objArr[0]).intValue() * 2);
            case 16:
                if (this.QU == null) {
                    return Collections.emptySet();
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                int size2 = this.QU.size();
                int i17 = 0;
                while (i17 < size2) {
                    linkedHashSet.add(this.QU.get(i17));
                    int i18 = 2;
                    while (i18 != 0) {
                        int i19 = i17 ^ i18;
                        i18 = (i17 & i18) << 1;
                        i17 = i19;
                    }
                }
                return Collections.unmodifiableSet(linkedHashSet);
            case 17:
                int iIntValue3 = ((Integer) objArr[0]).intValue();
                List<String> list3 = this.QU;
                int i20 = iIntValue3 * 2;
                int i21 = 1;
                while (i21 != 0) {
                    int i22 = i20 ^ i21;
                    i21 = (i20 & i21) << 1;
                    i20 = i22;
                }
                return list3.get(i20);
            case 18:
                String str10 = (String) objArr[0];
                if (this.QU == null) {
                    return Collections.emptyList();
                }
                ArrayList arrayList2 = new ArrayList();
                int size3 = this.QU.size();
                int i23 = 0;
                while (i23 < size3) {
                    if (str10.equals(this.QU.get(i23))) {
                        arrayList2.add(this.QU.get(1 + i23));
                    }
                    int i24 = 2;
                    while (i24 != 0) {
                        int i25 = i23 ^ i24;
                        i24 = (i23 & i24) << 1;
                        i23 = i25;
                    }
                }
                return Collections.unmodifiableList(arrayList2);
            case 19:
                List<String> list4 = this.QU;
                return Integer.valueOf(list4 != null ? list4.size() / 2 : 0);
            case 20:
                String str11 = (String) objArr[0];
                KP kp = new KP();
                if (((HttpUrl$Builder$ParseResult) kp.mnz(149363, this, str11)) != HttpUrl$Builder$ParseResult.SUCCESS) {
                    kp = null;
                }
                if (kp != null) {
                    return (C0508zP) kp.mnz(458355, new Object[0]);
                }
                return null;
            case 21:
                KP kp2 = new KP();
                kp2.PU = this.KU;
                kp2.gU = (String) mnz(272956, new Object[0]);
                kp2.kU = (String) mnz(427452, new Object[0]);
                kp2.KU = this.kU;
                kp2.UU = this.UU != ((Integer) cxz(293581, this.KU)).intValue() ? this.UU : -1;
                kp2.VU.clear();
                kp2.VU.addAll(nWU());
                kp2.bU = (String) mnz(144201, new Object[0]);
                int size4 = kp2.VU.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    String str12 = kp2.VU.get(i26);
                    List<String> list5 = kp2.VU;
                    int iUU6 = ZK.UU();
                    list5.set(i26, (String) cxz(463529, str12, LX.pU("DY", (short) (((~21825) & iUU6) | ((~iUU6) & 21825)), (short) (ZK.UU() ^ 5853)), true, true, false, true));
                }
                List<String> list6 = kp2.vU;
                if (list6 != null) {
                    int size5 = list6.size();
                    for (int i27 = 0; i27 < size5; i27 = (i27 & 1) + (i27 | 1)) {
                        String str13 = kp2.vU.get(i27);
                        if (str13 != null) {
                            List<String> list7 = kp2.vU;
                            int iUU7 = Xe.UU();
                            list7.set(i27, (String) cxz(463529, str13, C0470xS.UU("lor\u000f\u0011\u0013", (short) ((iUU7 | (-7583)) & ((~iUU7) | (~(-7583))))), true, true, true, true));
                        }
                    }
                }
                String str14 = kp2.bU;
                if (str14 != null) {
                    int iUU8 = GZ.UU();
                    short s6 = (short) (((~2523) & iUU8) | ((~iUU8) & 2523));
                    int iUU9 = GZ.UU();
                    kp2.bU = (String) cxz(463529, str14, ServiceConnectionC0361kT.XU("@CE_b\u0002\u0005\b$&(", s6, (short) (((~4426) & iUU9) | ((~iUU9) & 4426))), true, true, false, false);
                }
                String string = kp2.toString();
                try {
                    uriCreate = new URI(string);
                } catch (URISyntaxException e) {
                    short sUU2 = (short) (ZK.UU() ^ 1510);
                    int iUU10 = ZK.UU();
                    short s7 = (short) ((iUU10 | 23790) & ((~iUU10) | (~23790)));
                    int[] iArr4 = new int["6!\u001cHiS%\u0004dg\u0004Uwv~yE/\u0018\u0019!:%AreT<qfG F\u001bru\u0018\rO?mH,\u007f9\u0003".length()];
                    Xr xr4 = new Xr("6!\u001cHiS%\u0004dg\u0004Uwv~yE/\u0018\u0019!:%AreT<qfG F\u001bru\u0018\rO?mH,\u007f9\u0003");
                    short s8 = 0;
                    while (xr4.zm()) {
                        int iHm4 = xr4.hm();
                        AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                        int iBj4 = abstractC0283bUUU4.bj(iHm4);
                        int i28 = (s8 * s7) ^ sUU2;
                        while (iBj4 != 0) {
                            int i29 = i28 ^ iBj4;
                            iBj4 = (i28 & iBj4) << 1;
                            i28 = i29;
                        }
                        iArr4[s8] = abstractC0283bUUU4.kj(i28);
                        int i30 = 1;
                        while (i30 != 0) {
                            int i31 = s8 ^ i30;
                            i30 = (s8 & i30) << 1;
                            s8 = i31 == true ? 1 : 0;
                        }
                    }
                    try {
                        uriCreate = URI.create(string.replaceAll(new String(iArr4, 0, s8), ""));
                    } catch (Exception unused) {
                        throw new RuntimeException(e);
                    }
                }
                return uriCreate;
            case 22:
                try {
                    return new URL(this.PU);
                } catch (MalformedURLException e2) {
                    throw new RuntimeException(e2);
                }
            case 23:
                return this.vU;
            case 39:
                List<String> list8 = (List) objArr[0];
                boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
                ArrayList arrayList3 = new ArrayList(list8.size());
                for (String str15 : list8) {
                    arrayList3.add(str15 != null ? (String) cxz(216338, str15, Boolean.valueOf(zBooleanValue)) : null);
                }
                return Collections.unmodifiableList(arrayList3);
            case 1223:
                Object obj = objArr[0];
                return Boolean.valueOf((obj instanceof C0508zP) && ((C0508zP) obj).PU.equals(this.PU));
            case 2536:
                return Integer.valueOf(this.PU.hashCode());
            case 4856:
                return this.PU;
            default:
                return null;
        }
    }

    public static void pU(StringBuilder sb, List<String> list) throws MalformedURLException, UnknownHostException {
        cxz(401735, sb, list);
    }

    public static C0508zP uU(String str) throws MalformedURLException, UnknownHostException {
        return (C0508zP) cxz(272984, str);
    }

    public static List<String> xU(String str) {
        return (List) cxz(66991, str);
    }

    public Set<String> IWU() {
        return (Set) nxz(123616, new Object[0]);
    }

    public List<String> JWU() {
        return (List) nxz(442911, new Object[0]);
    }

    public boolean equals(Object obj) {
        return ((Boolean) nxz(227823, obj)).booleanValue();
    }

    public int hashCode() {
        return ((Integer) nxz(213686, new Object[0])).intValue();
    }

    public List<String> jWU(String str) {
        return (List) nxz(432618, str);
    }

    public Object mnz(int i, Object... objArr) {
        return nxz(i, objArr);
    }

    public List<String> nWU() {
        return (List) nxz(386254, new Object[0]);
    }

    public String toString() {
        return (String) nxz(319006, new Object[0]);
    }
}
