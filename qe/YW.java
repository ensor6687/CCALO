package qe;

import java.util.ArrayList;
import java.util.List;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class YW {
    public final List<String> UU = new ArrayList(20);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v145, types: [int] */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Object, qe.YW] */
    private Object KGz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                String str = (String) objArr[0];
                int iUU = ZK.UU();
                int iIndexOf = str.indexOf(LX.pU("\"", (short) ((iUU | 20151) & ((~iUU) | (~20151))), (short) (ZK.UU() ^ 16226)));
                if (iIndexOf == -1) {
                    int iUU2 = C0333iU.UU();
                    throw new IllegalArgumentException(C0470xS.UU("Oiaundcugg$mkhln|E,", (short) ((iUU2 | 14640) & ((~iUU2) | (~14640)))) + str);
                }
                String strTrim = str.substring(0, iIndexOf).trim();
                int i2 = 1;
                while (i2 != 0) {
                    int i3 = iIndexOf ^ i2;
                    i2 = (iIndexOf & i2) << 1;
                    iIndexOf = i3;
                }
                return (YW) mnz(406852, strTrim, str.substring(iIndexOf));
            case 2:
                String str2 = (String) objArr[0];
                String str3 = (String) objArr[1];
                KGz(211160, str2, str3);
                return (YW) mnz(432604, str2, str3);
            case 3:
                String str4 = (String) objArr[0];
                int iUU3 = qd.UU();
                short s = (short) (((~(-22058)) & iUU3) | ((~iUU3) & (-22058)));
                int iUU4 = qd.UU();
                String strXU = ServiceConnectionC0361kT.XU("\\", s, (short) (((~(-1958)) & iUU4) | ((~iUU4) & (-1958))));
                int i4 = 1;
                int iIndexOf2 = str4.indexOf(strXU, 1);
                if (iIndexOf2 == -1) {
                    return str4.startsWith(strXU) ? (YW) mnz(216304, "", str4.substring(1)) : (YW) mnz(108154, "", str4);
                }
                String strSubstring = str4.substring(0, iIndexOf2);
                while (i4 != 0) {
                    int i5 = iIndexOf2 ^ i4;
                    i4 = (iIndexOf2 & i4) << 1;
                    iIndexOf2 = i5;
                }
                return (YW) mnz(211154, strSubstring, str4.substring(iIndexOf2));
            case 4:
                String str5 = (String) objArr[0];
                String str6 = (String) objArr[1];
                this.UU.add(str5);
                this.UU.add(str6.trim());
                return this;
            case 5:
                return new ZP(this, null);
            case 6:
                String str7 = (String) objArr[0];
                int size = this.UU.size() - 2;
                while (size >= 0) {
                    if (str7.equalsIgnoreCase(this.UU.get(size))) {
                        return this.UU.get((size & 1) + (size | 1));
                    }
                    int i6 = -2;
                    while (i6 != 0) {
                        int i7 = size ^ i6;
                        i6 = (size & i6) << 1;
                        size = i7;
                    }
                }
                return null;
            case 7:
                String str8 = (String) objArr[0];
                int i8 = 0;
                while (i8 < this.UU.size()) {
                    if (str8.equalsIgnoreCase(this.UU.get(i8))) {
                        this.UU.remove(i8);
                        this.UU.remove(i8);
                        int i9 = -2;
                        while (i9 != 0) {
                            int i10 = i8 ^ i9;
                            i9 = (i8 & i9) << 1;
                            i8 = i10;
                        }
                    }
                    i8 += 2;
                }
                return this;
            case 8:
                String str9 = (String) objArr[0];
                String str10 = (String) objArr[1];
                KGz(211160, str9, str10);
                return this;
            case 9:
            default:
                return null;
            case 10:
                String str11 = (String) objArr[0];
                String str12 = (String) objArr[1];
                if (str11 == null) {
                    int iUU5 = KK.UU();
                    throw new IllegalArgumentException(Lq.xU("o0\ffcU3p\u0006+&B", (short) (((~(-5562)) & iUU5) | ((~iUU5) & (-5562)))));
                }
                if (str11.isEmpty()) {
                    int iUU6 = Bf.UU();
                    short s2 = (short) ((iUU6 | (-25543)) & ((~iUU6) | (~(-25543))));
                    int[] iArr = new int["_Q\\S\rU^\nNUWZ^".length()];
                    Xr xr = new Xr("_Q\\S\rU^\nNUWZ^");
                    int i11 = 0;
                    while (xr.zm()) {
                        int iHm = xr.hm();
                        AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                        int iBj = abstractC0283bUUU.bj(iHm);
                        int i12 = (s2 & s2) + (s2 | s2);
                        int i13 = (i12 & s2) + (i12 | s2);
                        int i14 = (i13 & i11) + (i13 | i11);
                        while (iBj != 0) {
                            int i15 = i14 ^ iBj;
                            iBj = (i14 & iBj) << 1;
                            i14 = i15;
                        }
                        iArr[i11] = abstractC0283bUUU.kj(i14);
                        i11 = (i11 & 1) + (i11 | 1);
                    }
                    throw new IllegalArgumentException(new String(iArr, 0, i11));
                }
                int length = str11.length();
                int i16 = 0;
                for (int i17 = 0; i17 < length; i17++) {
                    char cCharAt = str11.charAt(i17);
                    if (cCharAt <= 31 || cCharAt >= 127) {
                        Object[] objArr2 = {Integer.valueOf(cCharAt), Integer.valueOf(i17), str11};
                        int iUU7 = C0333iU.UU();
                        short s3 = (short) (((~20943) & iUU7) | ((~iUU7) & 20943));
                        int[] iArr2 = new int["F^TfeYVf^\\\u0017Ye]m\u001a&#/2}$dv)-k&vz+r6133GsA3F=\u0011u\u0002O".length()];
                        Xr xr2 = new Xr("F^TfeYVf^\\\u0017Ye]m\u001a&#/2}$dv)-k&vz+r6133GsA3F=\u0011u\u0002O");
                        short s4 = 0;
                        while (xr2.zm()) {
                            int iHm2 = xr2.hm();
                            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                            iArr2[s4] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - ((s3 | s4) & ((~s3) | (~s4))));
                            s4 = (s4 & 1) + (s4 | 1);
                        }
                        throw new IllegalArgumentException(String.format(new String(iArr2, 0, s4), objArr2));
                    }
                }
                if (str12 == null) {
                    throw new IllegalArgumentException(C0368kv.BU("2\u001e*4%`~\u007fc3;34", (short) (GZ.UU() ^ 10629), (short) (GZ.UU() ^ 31562)));
                }
                int length2 = str12.length();
                while (i16 < length2) {
                    char cCharAt2 = str12.charAt(i16);
                    if (cCharAt2 <= 31 || cCharAt2 >= 127) {
                        Object[] objArr3 = {Integer.valueOf(cCharAt2), Integer.valueOf(i16), str11, str12};
                        short sUU = (short) (C0478xe.UU() ^ (-474));
                        int iUU8 = C0478xe.UU();
                        short s5 = (short) ((iUU8 | (-16960)) & ((~iUU8) | (~(-16960))));
                        int[] iArr3 = new int["h]5\u0005]n-\u001aK'\u0003\u0003h=NX\u001exff\u000b\u000f\u0011@,\u000e-%\u000fpbD\u0013\u001bRyen?o\u0016wf".length()];
                        Xr xr3 = new Xr("h]5\u0005]n-\u001aK'\u0003\u0003h=NX\u001exff\u000b\u000f\u0011@,\u000e-%\u000fpbD\u0013\u001bRyen?o\u0016wf");
                        short s6 = 0;
                        while (xr3.zm()) {
                            int iHm3 = xr3.hm();
                            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                            int iBj2 = abstractC0283bUUU3.bj(iHm3);
                            int i18 = s6 * s5;
                            iArr3[s6] = abstractC0283bUUU3.kj(iBj2 - ((i18 | sUU) & ((~i18) | (~sUU))));
                            int i19 = 1;
                            while (i19 != 0) {
                                int i20 = s6 ^ i19;
                                i19 = (s6 & i19) << 1;
                                s6 = i20 == true ? 1 : 0;
                            }
                        }
                        throw new IllegalArgumentException(String.format(new String(iArr3, 0, s6), objArr3));
                    }
                    int i21 = 1;
                    while (i21 != 0) {
                        int i22 = i16 ^ i21;
                        i21 = (i16 & i21) << 1;
                        i16 = i22;
                    }
                }
                return null;
        }
    }

    public static void kU() {
        if (C0350jg.vU()) {
            return;
        }
        if (Qf.QU() || QH.XU() || QW.xU()) {
            kf.vU();
        } else {
            VV.PU();
        }
    }

    public Object mnz(int i, Object... objArr) {
        return KGz(i, objArr);
    }
}
