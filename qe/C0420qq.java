package qe;

import java.io.File;
import java.util.Map;

/* renamed from: qe.qq, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class C0420qq extends AbstractC0492yX {
    private static C0409qP VU = null;
    public File PU;
    public C0409qP vU;

    static {
        short sUU = (short) (Bf.UU() ^ (-31085));
        int[] iArr = new int["5\r\u001b:Ov\\_3\u001a\u00139D6#vR|\fh%lVf".length()];
        Xr xr = new Xr("5\r\u001b:Ov\\_3\u001a\u00139D6#vR|\fh%lVf");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s = C0495yd.UU[i % C0495yd.UU.length];
            short s2 = sUU;
            int i2 = sUU;
            while (i2 != 0) {
                int i3 = s2 ^ i2;
                i2 = (s2 & i2) << 1;
                s2 = i3 == true ? 1 : 0;
            }
            int i4 = s2 + i;
            int i5 = ((~i4) & s) | ((~s) & i4);
            while (iBj != 0) {
                int i6 = i5 ^ iBj;
                iBj = (i5 & iBj) << 1;
                i5 = i6;
            }
            iArr[i] = abstractC0283bUUU.kj(i5);
            i++;
        }
        VU = (C0409qP) C0409qP.gVz(355355, new String(iArr, 0, i));
    }

    public C0420qq(String str, Object obj, Map<String, String> map, Map<String, String> map2, File file, C0409qP c0409qP) {
        super(str, obj, map, map2);
        this.PU = file;
        this.vU = c0409qP;
        if (file == null) {
            Object[] objArr = new Object[0];
            int iUU = GZ.UU();
            short s = (short) (((~6705) & iUU) | ((~iUU) & 6705));
            int iUU2 = GZ.UU();
            short s2 = (short) (((~25639) & iUU2) | ((~iUU2) & 25639));
            int[] iArr = new int["PT{Q+1nU\u001a\u0015^S]z)\u0004+NT}\u0001\u000f3haW".length()];
            Xr xr = new Xr("PT{Q+1nU\u001a\u0015^S]z)\u0004+NT}\u0001\u000f3haW");
            short s3 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int i = s3 * s2;
                iArr[s3] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (C0495yd.UU[s3 % C0495yd.UU.length] ^ ((i & s) + (i | s))));
                int i2 = 1;
                while (i2 != 0) {
                    int i3 = s3 ^ i2;
                    i2 = (s3 & i2) << 1;
                    s3 = i3 == true ? 1 : 0;
                }
            }
            RunnableC0316gX.eRz(324452, new String(iArr, 0, s3), objArr);
        }
        if (this.vU == null) {
            this.vU = VU;
        }
    }

    private Object Brz(int i, Object... objArr) {
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 2:
                return (C0234Kv) ((C0320gv) this.KU.mnz(92709, (AbstractC0246Pv) objArr[0])).mnz(417152, new Object[0]);
            case 3:
                return (AbstractC0246Pv) ThreadFactoryC0394ov.WVz(381102, this.vU, this.PU);
            default:
                return super.mnz(iUU, objArr);
        }
    }

    @Override // qe.AbstractC0492yX
    public Object mnz(int i, Object... objArr) {
        return Brz(i, objArr);
    }
}
