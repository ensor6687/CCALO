package qe;

import java.net.URLConnection;
import java.util.List;
import java.util.Map;

/* renamed from: qe.nq, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class C0388nq extends AbstractC0492yX {
    public List<VX> PU;

    public C0388nq(String str, Object obj, Map<String, String> map, Map<String, String> map2, List<VX> list) {
        super(str, obj, map, map2);
        this.PU = list;
    }

    public static String GU(String str, short s, short s2) {
        int[] iArr = new int[str.length()];
        Xr xr = new Xr(str);
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s3 = s;
            int i2 = i;
            while (i2 != 0) {
                int i3 = s3 ^ i2;
                i2 = (s3 & i2) << 1;
                s3 = i3 == true ? 1 : 0;
            }
            int i4 = s3 + iBj;
            int i5 = s2;
            while (i5 != 0) {
                int i6 = i4 ^ i5;
                i5 = (i4 & i5) << 1;
                i4 = i6;
            }
            iArr[i] = abstractC0283bUUU.kj(i4);
            i++;
        }
        return new String(iArr, 0, i);
    }

    private Object uVz(int i, Object... objArr) {
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 2:
                return (C0234Kv) ((C0320gv) this.KU.mnz(66959, (AbstractC0246Pv) objArr[0])).mnz(437752, new Object[0]);
            case 3:
                List<VX> list = this.PU;
                if (list == null || list.isEmpty()) {
                    C0432tW c0432tW = new C0432tW();
                    if (this.gU != null) {
                        for (String str : this.gU.keySet()) {
                            String str2 = this.gU.get(str);
                            c0432tW = c0432tW;
                            List<String> list2 = c0432tW.UU;
                            int iUU2 = C0333iU.UU();
                            list2.add((String) C0508zP.cxz(463529, str, C0317gZ.KU("CDHZZZZZ[uvvw\u0012\u0013\u0011BnP35/1446\b", (short) ((iUU2 | 300) & ((~iUU2) | (~300)))), false, false, true, true));
                            c0432tW.bU.add((String) C0508zP.cxz(463529, str2, C0300eb.QU("}\u0001\u0003\u0017\u001d\u001f\u001d\u001f\u0016213:VUU|+\u000bowssxnrB", (short) (Bf.UU() ^ (-18678))), false, false, true, true));
                        }
                    }
                    return new JV(c0432tW.UU, c0432tW.bU, null);
                }
                YP yp = new YP();
                C0409qP c0409qP = C0346jV.VU;
                if (c0409qP == null) {
                    int iUU3 = Bf.UU();
                    short s = (short) ((iUU3 | (-27856)) & ((~iUU3) | (~(-27856))));
                    short sUU = (short) (Bf.UU() ^ (-25469));
                    int[] iArr = new int["\u0007\u000b\u0001t.JI+x~ts".length()];
                    Xr xr = new Xr("\u0007\u000b\u0001t.JI+x~ts");
                    int i2 = 0;
                    while (xr.zm()) {
                        int iHm = xr.hm();
                        AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                        int iBj = abstractC0283bUUU.bj(iHm);
                        short s2 = s;
                        int i3 = i2;
                        while (i3 != 0) {
                            int i4 = s2 ^ i3;
                            i3 = (s2 & i3) << 1;
                            s2 = i4 == true ? 1 : 0;
                        }
                        while (iBj != 0) {
                            int i5 = s2 ^ iBj;
                            iBj = (s2 & iBj) << 1;
                            s2 = i5 == true ? 1 : 0;
                        }
                        iArr[i2] = abstractC0283bUUU.kj((s2 & sUU) + (s2 | sUU));
                        i2++;
                    }
                    throw new NullPointerException(new String(iArr, 0, i2));
                }
                String str3 = (String) c0409qP.mnz(231752, new Object[0]);
                int iUU4 = Xe.UU();
                if (!str3.equals(C0470xS.UU("lumvltfx{", (short) (((~(-11802)) & iUU4) | ((~iUU4) & (-11802)))))) {
                    int iUU5 = Bf.UU();
                    throw new IllegalArgumentException(C0470xS.kU("\\e]f\\dVhk\u0018\u001a7\u001b", (short) (((~(-7138)) & iUU5) | ((~iUU5) & (-7138)))) + c0409qP);
                }
                yp.UU = c0409qP;
                if (this.gU != null && !this.gU.isEmpty()) {
                    for (String str4 : this.gU.keySet()) {
                        int iUU6 = Bf.UU();
                        short s3 = (short) (((~(-30935)) & iUU6) | ((~iUU6) & (-30935)));
                        int iUU7 = Bf.UU();
                        int iUU8 = C0478xe.UU();
                        short s4 = (short) ((iUU8 | (-26337)) & ((~iUU8) | (~(-26337))));
                        int iUU9 = C0478xe.UU();
                        yp.EB((C0275Zv) C0391oW.QVz(236901, (ZP) ZP.xBz(175111, new String[]{ServiceConnectionC0361kT.XU("v$$+\u001d'.g\u007f&1//4+7-44", s3, (short) (((~(-1820)) & iUU7) | ((~iUU7) & (-1820)))), TL.JU("\r\u0005BlfI\u0005Cn3SP~9ln\u0013", s4, (short) ((iUU9 | (-21989)) & ((~iUU9) | (~(-21989))))) + str4 + C0520zr.VU("7", (short) (qd.UU() ^ (-17232)))}), C0430tK.bU(null, this.gU.get(str4))));
                    }
                }
                int i6 = 0;
                while (i6 < this.PU.size()) {
                    VX vx = this.PU.get(i6);
                    String contentTypeFor = URLConnection.getFileNameMap().getContentTypeFor(vx.bU);
                    if (contentTypeFor == null) {
                        contentTypeFor = ServiceConnectionC0361kT.gU("@NMHD=:L@EC\u0003B5E5Cz@@=/*5", (short) (Xe.UU() ^ (-4105)));
                    }
                    yp.EB((C0275Zv) C0281bH.EBz(128760, vx.kU, vx.bU, (AbstractC0246Pv) ThreadFactoryC0394ov.WVz(381102, (C0409qP) C0409qP.gVz(355355, contentTypeFor), vx.UU)));
                    int i7 = 1;
                    while (i7 != 0) {
                        int i8 = i6 ^ i7;
                        i7 = (i6 & i7) << 1;
                        i6 = i8;
                    }
                }
                if (!yp.bU.isEmpty()) {
                    return new C0346jV(yp.kU, yp.UU, yp.bU);
                }
                int iUU10 = C0478xe.UU();
                short s5 = (short) (((~(-14295)) & iUU10) | ((~iUU10) & (-14295)));
                int iUU11 = C0478xe.UU();
                throw new IllegalStateException(C0290cX.uU("V}szntdtu amau\u001bgnkk\u0016]UiW\u0011Qc\u000eYQL]]\bVTJ\u0004SCST\r", s5, (short) (((~(-24576)) & iUU11) | ((~iUU11) & (-24576)))));
            case 4:
                AbstractC0246Pv abstractC0246Pv = (AbstractC0246Pv) objArr[0];
                HX hx = (HX) objArr[1];
                return hx == null ? abstractC0246Pv : new Fq(abstractC0246Pv, new C0401pq(this, hx));
            default:
                return super.mnz(iUU, objArr);
        }
    }

    @Override // qe.AbstractC0492yX
    public Object mnz(int i, Object... objArr) {
        return uVz(i, objArr);
    }
}
