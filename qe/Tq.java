package qe;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class Tq extends HX {
    Tq() {
    }

    private Object mmz(int i, Object... objArr) {
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 2:
                return null;
            case 3:
                Object obj = objArr[1];
                return null;
            case 4:
                return ((C0222Hv) objArr[0]).VU.yS();
            default:
                return super.mnz(iUU, objArr);
        }
    }

    @Override // qe.HX
    public void gW(PW pw, Object obj) {
        mmz(51503, pw, obj);
    }

    @Override // qe.HX
    public Object mnz(int i, Object... objArr) {
        return mmz(i, objArr);
    }

    @Override // qe.HX
    public Object ys(C0222Hv c0222Hv) throws Exception {
        return mmz(36054, c0222Hv);
    }
}
