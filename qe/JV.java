package qe;

import java.io.IOException;
import java.util.List;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class JV extends AbstractC0246Pv {
    public static final C0409qP kU;
    public final List<String> UU;
    public final List<String> bU;

    static {
        int iUU = Xe.UU();
        kU = (C0409qP) C0409qP.gVz(355355, ServiceConnectionC0361kT.gU("\u0010\u001e\u001d\u0018\u0014\r\n\u001c\u0010\u0015\u0013R\u001bN\u0018\u0017\u0016J\u0003\u000b\r\u0007E\r\t\u0002y\u0002u\u0001ttr", (short) (((~(-20230)) & iUU) | ((~iUU) & (-20230)))));
    }

    private JV(List<String> list, List<String> list2) {
        this.UU = C0269Yv.XU(list);
        this.bU = C0269Yv.XU(list2);
    }

    public /* synthetic */ JV(List list, List list2, IW iw) {
        this(list, list2);
    }

    private Object vdz(int i, Object... objArr) {
        long j;
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 1:
                return Long.valueOf(((Long) vdz(468661, null, true)).longValue());
            case 2:
                return kU;
            case 3:
                ((Long) vdz(468661, (InterfaceC0229Jw) objArr[0], false)).longValue();
                return null;
            case 4:
                return (String) C0508zP.cxz(216338, this.UU.get(((Integer) objArr[0]).intValue()), true);
            case 5:
                return Integer.valueOf(this.UU.size());
            case 6:
                return (String) C0508zP.cxz(216338, this.bU.get(((Integer) objArr[0]).intValue()), true);
            case 7:
            case 8:
            case 9:
            case 10:
            default:
                return super.mnz(iUU, objArr);
            case 11:
                InterfaceC0229Jw interfaceC0229Jw = (InterfaceC0229Jw) objArr[0];
                boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
                C0431tL c0431tL = zBooleanValue ? new C0431tL() : (C0431tL) interfaceC0229Jw.mnz(340634, new Object[0]);
                int size = this.UU.size();
                for (int i2 = 0; i2 < size; i2 = (i2 & 1) + (i2 | 1)) {
                    if (i2 > 0) {
                    }
                }
                if (zBooleanValue) {
                    j = c0431tL.UU;
                    c0431tL.mnz(10301, new Object[0]);
                } else {
                    j = 0;
                }
                return Long.valueOf(j);
        }
    }

    @Override // qe.AbstractC0246Pv
    public void Kl(InterfaceC0229Jw interfaceC0229Jw) throws IOException {
        vdz(30903, interfaceC0229Jw);
    }

    @Override // qe.AbstractC0246Pv
    public long Zl() {
        return ((Long) vdz(82401, new Object[0])).longValue();
    }

    @Override // qe.AbstractC0246Pv
    public Object mnz(int i, Object... objArr) {
        return vdz(i, objArr);
    }
}
