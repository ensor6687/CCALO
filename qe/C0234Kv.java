package qe;

import java.net.URI;

/* renamed from: qe.Kv, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0234Kv {
    public final C0508zP KU;
    private volatile URI PU;
    public final Object UU;
    public final String bU;
    public final ZP gU;
    public final AbstractC0246Pv kU;
    public volatile C0295dW vU;

    private C0234Kv(C0320gv c0320gv) {
        this.KU = c0320gv.KU;
        this.bU = c0320gv.bU;
        this.gU = (ZP) c0320gv.gU.mnz(144205, new Object[0]);
        this.kU = c0320gv.kU;
        this.UU = c0320gv.UU != null ? c0320gv.UU : this;
    }

    public /* synthetic */ C0234Kv(C0320gv c0320gv, C0310fv c0310fv) {
        this(c0320gv);
    }

    private Object apz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                C0295dW c0295dW = this.vU;
                if (c0295dW != null) {
                    return c0295dW;
                }
                C0295dW c0295dW2 = (C0295dW) C0295dW.cRz(242058, this.gU);
                this.vU = c0295dW2;
                return c0295dW2;
            case 2:
                return (String) this.gU.mnz(87551, (String) objArr[0]);
            case 3:
                return Boolean.valueOf(((Boolean) this.KU.mnz(216309, new Object[0])).booleanValue());
            case 4:
                return this.bU;
            case 5:
                return new C0320gv(this, null);
            case 6:
                return this.KU;
            case 4856:
                int iUU = Bf.UU();
                short s = (short) (((~(-3351)) & iUU) | ((~iUU) & (-3351)));
                short sUU = (short) (Bf.UU() ^ (-18610));
                int[] iArr = new int["I\u0019\u007faJ6\u0012U1\b\u0011aBu'".length()];
                Xr xr = new Xr("I\u0019\u007faJ6\u0012U1\b\u0011aBu'");
                short s2 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    iArr[s2] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - ((s2 * sUU) ^ s));
                    int i2 = 1;
                    while (i2 != 0) {
                        int i3 = s2 ^ i2;
                        i2 = (s2 & i2) << 1;
                        s2 = i3 == true ? 1 : 0;
                    }
                }
                StringBuilder sbAppend = new StringBuilder(new String(iArr, 0, s2)).append(this.bU);
                short sUU2 = (short) (qd.UU() ^ (-29909));
                int iUU2 = qd.UU();
                StringBuilder sbAppend2 = sbAppend.append(C0368kv.BU("\u0019\u000edb]/", sUU2, (short) ((iUU2 | (-18207)) & ((~iUU2) | (~(-18207)))))).append(this.KU);
                int iUU3 = GZ.UU();
                StringBuilder sbAppend3 = sbAppend2.append(QS.PU("K>\u0012}\u0003W", (short) ((iUU3 | 16642) & ((~iUU3) | (~16642)))));
                Object obj = this.UU;
                if (obj == this) {
                    obj = null;
                }
                return sbAppend3.append(obj).append('}').toString();
            default:
                return null;
        }
    }

    public static void xe(int i) {
        VW.UU = i;
    }

    public Object mnz(int i, Object... objArr) {
        return apz(i, objArr);
    }

    public String toString() {
        return (String) apz(185106, new Object[0]);
    }
}
