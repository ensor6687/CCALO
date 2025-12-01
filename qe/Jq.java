package qe;

import java.util.Map;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class Jq extends AbstractC0492yX {
    private static C0409qP VU = null;
    public String PU;
    public C0409qP vU;

    static {
        int iUU = ZK.UU();
        short s = (short) ((iUU | 19087) & ((~iUU) | (~19087)));
        int[] iArr = new int["D6JG\u0003EB8AG\u0015>D>PREU\u001fXXK\u0013\u001f".length()];
        Xr xr = new Xr("D6JG\u0003EB8AG\u0015>D>PREU\u001fXXK\u0013\u001f");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i2 = s + s;
            int i3 = i;
            while (i3 != 0) {
                int i4 = i2 ^ i3;
                i3 = (i2 & i3) << 1;
                i2 = i4;
            }
            iArr[i] = abstractC0283bUUU.kj(iBj - i2);
            int i5 = 1;
            while (i5 != 0) {
                int i6 = i ^ i5;
                i5 = (i & i5) << 1;
                i = i6;
            }
        }
        VU = (C0409qP) C0409qP.gVz(355355, new String(iArr, 0, i));
    }

    public Jq(String str, Object obj, Map<String, String> map, Map<String, String> map2, String str2, C0409qP c0409qP) {
        super(str, obj, map, map2);
        this.PU = str2;
        this.vU = c0409qP;
        if (str2 == null) {
            RunnableC0316gX.eRz(324452, XW.jU("\u0005W&BZ\u0016\"MsF4FCD&+q\u0006y\u001e\u001fRH\u001c)]\u0010\b$", (short) (qd.UU() ^ (-17326)), (short) (qd.UU() ^ (-23549))), new Object[0]);
        }
        if (this.vU == null) {
            this.vU = VU;
        }
    }

    private Object dpz(int i, Object... objArr) {
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 2:
                return (C0234Kv) ((C0320gv) this.KU.mnz(252359, (AbstractC0246Pv) objArr[0])).mnz(175102, new Object[0]);
            case 3:
                return C0430tK.bU(this.vU, this.PU);
            default:
                return super.mnz(iUU, objArr);
        }
    }

    @Override // qe.AbstractC0492yX
    public Object mnz(int i, Object... objArr) {
        return dpz(i, objArr);
    }
}
