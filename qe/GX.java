package qe;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class GX {
    public PW KU;
    public YV PU;
    public long UU;
    public long bU;
    public C0234Kv gU;
    public long kU;
    public AbstractC0492yX vU;

    public GX(AbstractC0492yX abstractC0492yX) {
        this.vU = abstractC0492yX;
    }

    private Object Vdz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                HX hx = (HX) objArr[0];
                AbstractC0492yX abstractC0492yX = this.vU;
                this.gU = (C0234Kv) abstractC0492yX.mnz(458352, (AbstractC0246Pv) abstractC0492yX.mnz(365654, (AbstractC0246Pv) abstractC0492yX.mnz(72103, new Object[0]), hx));
                long j = this.bU;
                if (j > 0 || this.kU > 0 || this.UU > 0) {
                    if (j <= 0) {
                        j = 10000;
                    }
                    this.bU = j;
                    long j2 = this.kU;
                    if (j2 <= 0) {
                        j2 = 10000;
                    }
                    this.kU = j2;
                    long j3 = this.UU;
                    this.UU = j3 > 0 ? j3 : 10000L;
                    YV yv = (YV) ((C0288bv) ((C0288bv) ((C0288bv) ((C0288bv) ((PX) JT.gdz(406853, new Object[0])).bU.mnz(489253, new Object[0])).mnz(10319, Long.valueOf(this.bU), TimeUnit.MILLISECONDS)).mnz(154523, Long.valueOf(this.kU), TimeUnit.MILLISECONDS)).mnz(283255, Long.valueOf(this.UU), TimeUnit.MILLISECONDS)).mnz(319303, new Object[0]);
                    this.PU = yv;
                    this.KU = (PW) yv.mnz(373681, this.gU);
                } else {
                    this.KU = (PW) ((PX) JT.gdz(406853, new Object[0])).bU.mnz(502431, this.gU);
                }
                return this.KU;
            case 2:
                PW pw = this.KU;
                if (pw == null) {
                    return null;
                }
                pw.cancel();
                return null;
            case 3:
                this.UU = ((Long) objArr[0]).longValue();
                return this;
            case 4:
                return this.KU.NvU();
            case 5:
                HX hx2 = (HX) objArr[0];
                if (hx2 != null) {
                    C0234Kv c0234Kv = this.gU;
                }
                PX px = (PX) JT.gdz(406853, new Object[0]);
                if (hx2 == null) {
                    hx2 = HX.bU;
                }
                this.KU.mnz(139409, new Lq(px, hx2));
                return null;
            case 6:
                return this.vU;
            case 7:
                return this.gU;
            case 8:
                this.bU = ((Long) objArr[0]).longValue();
                return this;
            case 9:
                this.kU = ((Long) objArr[0]).longValue();
                return this;
            default:
                return null;
        }
    }

    public C0222Hv VK() throws IOException {
        return (C0222Hv) Vdz(46354, new Object[0]);
    }

    public Object mnz(int i, Object... objArr) {
        return Vdz(i, objArr);
    }
}
