package qe;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class GV extends AbstractC0237Lv {
    public final InterfaceC0353jw KU;
    public final String bU;
    public final C0265Xv gU;
    public final String kU;

    public GV(C0265Xv c0265Xv, String str, String str2) {
        this.gU = c0265Xv;
        this.kU = str;
        this.bU = str2;
        this.KU = HV.vU(new C0461wL(this, c0265Xv.gU[1], c0265Xv));
    }

    private Object Bdz(int i, Object... objArr) throws NumberFormatException {
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 3:
                long j = -1;
                try {
                    String str = this.bU;
                    if (str != null) {
                        j = Long.parseLong(str);
                    }
                } catch (NumberFormatException unused) {
                }
                return Long.valueOf(j);
            case 4:
                String str2 = this.kU;
                if (str2 != null) {
                    return (C0409qP) C0409qP.gVz(355355, str2);
                }
                return null;
            case 5:
                return this.KU;
            default:
                return super.mnz(iUU, objArr);
        }
    }

    @Override // qe.AbstractC0237Lv
    public Object mnz(int i, Object... objArr) {
        return Bdz(i, objArr);
    }
}
