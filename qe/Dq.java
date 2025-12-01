package qe;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class Dq extends NX implements CX {
    private Object Ehz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                String str = (String) objArr[0];
                String str2 = (String) objArr[1];
                if (this.kU == null) {
                    this.kU = new LinkedHashMap();
                }
                this.kU.put(str, str2);
                return this;
            case 2:
                if (this.gU != null) {
                    String str3 = this.bU;
                    Map<String, String> map = this.gU;
                    StringBuilder sb = new StringBuilder();
                    StringBuilder sbAppend = new StringBuilder().append(str3);
                    int iUU = ZK.UU();
                    short s = (short) ((iUU | 6640) & ((~iUU) | (~6640)));
                    int[] iArr = new int["@".length()];
                    Xr xr = new Xr("@");
                    int i2 = 0;
                    while (xr.zm()) {
                        int iHm = xr.hm();
                        AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                        int iBj = abstractC0283bUUU.bj(iHm);
                        short s2 = C0495yd.UU[i2 % C0495yd.UU.length];
                        short s3 = s;
                        int i3 = s;
                        while (i3 != 0) {
                            int i4 = s3 ^ i3;
                            i3 = (s3 & i3) << 1;
                            s3 = i4 == true ? 1 : 0;
                        }
                        int i5 = s2 ^ ((s3 & i2) + (s3 | i2));
                        while (iBj != 0) {
                            int i6 = i5 ^ iBj;
                            iBj = (i5 & iBj) << 1;
                            i5 = i6;
                        }
                        iArr[i2] = abstractC0283bUUU.kj(i5);
                        i2++;
                    }
                    sb.append(sbAppend.append(new String(iArr, 0, i2)).toString());
                    if (map != null && !map.isEmpty()) {
                        for (String str4 : map.keySet()) {
                            StringBuilder sbAppend2 = sb.append(str4);
                            int iUU2 = C0478xe.UU();
                            StringBuilder sbAppend3 = sbAppend2.append(LX.pU("\u0013", (short) ((iUU2 | (-5382)) & ((~iUU2) | (~(-5382)))), (short) (C0478xe.UU() ^ (-10899)))).append(map.get(str4));
                            int iUU3 = Xe.UU();
                            short s4 = (short) ((iUU3 | (-14505)) & ((~iUU3) | (~(-14505))));
                            int[] iArr2 = new int["7".length()];
                            Xr xr2 = new Xr("7");
                            short s5 = 0;
                            while (xr2.zm()) {
                                int iHm2 = xr2.hm();
                                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                                iArr2[s5] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - (s4 + s5));
                                int i7 = 1;
                                while (i7 != 0) {
                                    int i8 = s5 ^ i7;
                                    i7 = (s5 & i7) << 1;
                                    s5 = i8 == true ? 1 : 0;
                                }
                            }
                            sbAppend3.append(new String(iArr2, 0, s5));
                        }
                    }
                    this.bU = sb.deleteCharAt(sb.length() - 1).toString();
                }
                return (GX) new Bq(this.bU, this.UU, this.gU, this.kU).mnz(437751, new Object[0]);
            case 3:
                this.kU = (Map) objArr[0];
                return this;
            case 4:
                this.UU = objArr[0];
                return this;
            case 5:
                this.bU = (String) objArr[0];
                return this;
            case 283:
                String str5 = (String) objArr[0];
                String str6 = (String) objArr[1];
                if (this.gU == null) {
                    this.gU = new LinkedHashMap();
                }
                this.gU.put(str5, str6);
                return this;
            case TypedValues.Cycle.TYPE_VISIBILITY /* 402 */:
                this.gU = (Map) objArr[0];
                return this;
            default:
                return null;
        }
    }

    public static long vU() {
        byte[] bArrVU = YT.VU();
        int iBU = oa.bU(bArrVU[((~318791734) & 318791748) | ((~318791748) & 318791734)]) << 56;
        int i = (1798314601 | 1343184722) & ((~1798314601) | (~1343184722));
        int iBU2 = oa.bU(bArrVU[((~994002255) & i) | ((~i) & 994002255)]) << 48;
        int i2 = (iBU & iBU2) + (iBU | iBU2);
        int iBU3 = oa.bU(bArrVU[726811234 ^ 726811156]) << 40;
        while (iBU3 != 0) {
            int i3 = i2 ^ iBU3;
            iBU3 = (i2 & iBU3) << 1;
            i2 = i3;
        }
        int iUU = Bf.UU();
        int i4 = (1763480149 | 800082146) & ((~1763480149) | (~800082146));
        int iBU4 = oa.bU(bArrVU[((~i4) & iUU) | ((~iUU) & i4)]) << 32;
        while (iBU4 != 0) {
            int i5 = i2 ^ iBU4;
            iBU4 = (i2 & iBU4) << 1;
            i2 = i5;
        }
        int iUU2 = C0333iU.UU();
        int i6 = ((~(-1621999589)) & 1484355469) | ((~1484355469) & (-1621999589));
        int iBU5 = oa.bU(bArrVU[((~i6) & iUU2) | ((~iUU2) & i6)]) << 24;
        int iBU6 = (i2 & iBU5) + (i2 | iBU5) + (oa.bU(bArrVU[Bf.UU() ^ ((1438797773 | 326014334) & ((~1438797773) | (~326014334)))]) << 16);
        int iUU3 = KK.UU();
        int iBU7 = oa.bU(bArrVU[(iUU3 | 377004566) & ((~iUU3) | (~377004566))]) << 8;
        int i7 = (iBU6 & iBU7) + (iBU6 | iBU7);
        int iBU8 = oa.bU(bArrVU[161130736 ^ 161130608]);
        while (iBU8 != 0) {
            int i8 = i7 ^ iBU8;
            iBU8 = (i7 & iBU8) << 1;
            i7 = i8;
        }
        return i7;
    }

    @Override // qe.CX
    public /* bridge */ /* synthetic */ NX PcU(Map map) {
        return (NX) Ehz(453602, map);
    }

    @Override // qe.NX
    public /* bridge */ /* synthetic */ NX jh(Map map) {
        return (NX) Ehz(375953, map);
    }

    @Override // qe.NX, qe.CX
    public Object mnz(int i, Object... objArr) {
        return Ehz(i, objArr);
    }
}
