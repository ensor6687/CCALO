package qe;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public abstract class Xq extends HX<String> {
    private Object JGz(int i, Object... objArr) {
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 4:
                return ((C0222Hv) objArr[0]).VU.yS();
            default:
                return super.mnz(iUU, objArr);
        }
    }

    @Override // qe.HX
    public Object mnz(int i, Object... objArr) {
        return JGz(i, objArr);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, java.lang.String] */
    @Override // qe.HX
    public /* bridge */ /* synthetic */ String ys(C0222Hv c0222Hv) throws Exception {
        return JGz(133904, c0222Hv);
    }
}
