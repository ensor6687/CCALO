package qe;

import java.util.Map;

/* renamed from: qe.yX, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public abstract class AbstractC0492yX {
    public C0320gv KU = new C0320gv();
    public Object UU;
    public String bU;
    public Map<String, String> gU;
    public Map<String, String> kU;

    protected AbstractC0492yX(String str, Object obj, Map<String, String> map, Map<String, String> map2) {
        this.bU = str;
        this.UU = obj;
        this.gU = map;
        this.kU = map2;
        if (str == null) {
            Object[] objArr = new Object[0];
            short sUU = (short) (GZ.UU() ^ 28334);
            int[] iArr = new int["%!\u001eP\u000f\f\u001cL&&.X\u0016\u0018U#5+.n".length()];
            Xr xr = new Xr("%!\u001eP\u000f\f\u001cL&&.X\u0016\u0018U#5+.n");
            int i = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                iArr[i] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - ((sUU | i) & ((~sUU) | (~i))));
                i++;
            }
            RunnableC0316gX.eRz(324452, new String(iArr, 0, i), objArr);
        }
        ((C0320gv) this.KU.mnz(427461, this.bU)).UU = this.UU;
        YW yw = new YW();
        Map<String, String> map3 = this.kU;
        if (map3 == null || map3.isEmpty()) {
            return;
        }
        for (String str2 : this.kU.keySet()) {
        }
    }

    private Object NXz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                return new GX(this);
            case 2:
            case 3:
            default:
                return null;
            case 4:
                AbstractC0246Pv abstractC0246Pv = (AbstractC0246Pv) objArr[0];
                return abstractC0246Pv;
        }
    }

    public Object mnz(int i, Object... objArr) {
        return NXz(i, objArr);
    }
}
