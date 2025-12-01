package qe;

import android.text.TextUtils;
import java.util.Map;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class Gq extends AbstractC0492yX {
    public static C0409qP QU = null;
    public String PU;
    public AbstractC0246Pv VU;
    public String vU;

    static {
        int iUU = qd.UU();
        short s = (short) (((~(-21047)) & iUU) | ((~iUU) & (-21047)));
        int[] iArr = new int["C5IF\u0002DA7@F\u0014=C=OQDT\u001eWWJ\u0012\u001e".length()];
        Xr xr = new Xr("C5IF\u0002DA7@F\u0014=C=OQDT\u001eWWJ\u0012\u001e");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s3 = s;
            int i = s;
            while (i != 0) {
                int i2 = s3 ^ i;
                i = (s3 & i) << 1;
                s3 = i2 == true ? 1 : 0;
            }
            int i3 = s;
            while (i3 != 0) {
                int i4 = s3 ^ i3;
                i3 = (s3 & i3) << 1;
                s3 = i4 == true ? 1 : 0;
            }
            iArr[s2] = abstractC0283bUUU.kj(iBj - ((s3 & s2) + (s3 | s2)));
            int i5 = 1;
            while (i5 != 0) {
                int i6 = s2 ^ i5;
                i5 = (s2 & i5) << 1;
                s2 = i6 == true ? 1 : 0;
            }
        }
        QU = (C0409qP) C0409qP.gVz(355355, new String(iArr, 0, s2));
    }

    public Gq(AbstractC0246Pv abstractC0246Pv, String str, String str2, String str3, Object obj, Map<String, String> map, Map<String, String> map2) {
        super(str3, obj, map, map2);
        this.VU = abstractC0246Pv;
        this.vU = str2;
        this.PU = str;
    }

    private Object udz(int i, Object... objArr) {
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 2:
                AbstractC0246Pv abstractC0246Pv = (AbstractC0246Pv) objArr[0];
                if (this.vU.equals(C0388nq.GU("KOM", (short) (GZ.UU() ^ 8124), (short) (GZ.UU() ^ 30243)))) {
                    C0320gv c0320gv = this.KU;
                    int iUU2 = C0333iU.UU();
                } else {
                    String str = this.vU;
                    int iUU3 = ZK.UU();
                    short s = (short) ((iUU3 | 12678) & ((~iUU3) | (~12678)));
                    int iUU4 = ZK.UU();
                    if (!str.equals(XW.jU("\u0007G98/Z", s, (short) (((~28746) & iUU4) | ((~iUU4) & 28746))))) {
                        String str2 = this.vU;
                        short sUU = (short) (Bf.UU() ^ (-14891));
                        int[] iArr = new int["!\u001f\u0018\u001c".length()];
                        Xr xr = new Xr("!\u001f\u0018\u001c");
                        int i2 = 0;
                        while (xr.zm()) {
                            int iHm = xr.hm();
                            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                            iArr[i2] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - ((sUU | i2) & ((~sUU) | (~i2))));
                            i2++;
                        }
                        if (str2.equals(new String(iArr, 0, i2))) {
                        } else {
                            String str3 = this.vU;
                            int iUU5 = C0478xe.UU();
                            if (str3.equals(LK.qU("<V+\u0015[", (short) ((iUU5 | (-11707)) & ((~iUU5) | (~(-11707)))), (short) (C0478xe.UU() ^ (-32343))))) {
                                C0320gv c0320gv2 = this.KU;
                                int iUU6 = KK.UU();
                                short s2 = (short) (((~(-3466)) & iUU6) | ((~iUU6) & (-3466)));
                                int iUU7 = KK.UU();
                            }
                        }
                    } else if (abstractC0246Pv == null) {
                    }
                }
                return (C0234Kv) this.KU.mnz(15452, new Object[0]);
            case 3:
                if (this.VU == null && TextUtils.isEmpty(this.PU) && ((Boolean) C0489yT.FXz(448054, this.vU)).booleanValue()) {
                    int iUU8 = ZK.UU();
                    RunnableC0316gX.eRz(324452, QS.PU("\u0001r}\u0001o||Iui}#cod\u001faljo_gl\u0017YVb\u0013``d\u000fPR\fY_UT\u0007OS\u0004PGUHNB\u0017", (short) ((iUU8 | 14141) & ((~iUU8) | (~14141)))) + this.vU, new Object[0]);
                }
                if (this.VU == null && !TextUtils.isEmpty(this.PU)) {
                    this.VU = C0430tK.bU(QU, this.PU);
                }
                return this.VU;
            default:
                return super.mnz(iUU, objArr);
        }
    }

    @Override // qe.AbstractC0492yX
    public Object mnz(int i, Object... objArr) {
        return udz(i, objArr);
    }
}
