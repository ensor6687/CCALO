package qe;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class QS extends C0506zL {
    static final /* synthetic */ boolean gU = false;
    public final /* synthetic */ C0501yv kU;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QS(C0501yv c0501yv, InterfaceC0372lV interfaceC0372lV) {
        super(interfaceC0372lV);
        this.kU = c0501yv;
    }

    public static String PU(String str, short s) {
        int[] iArr = new int[str.length()];
        Xr xr = new Xr(str);
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i2 = s + s;
            int i3 = (i2 & s) + (i2 | s);
            int i4 = i;
            while (i4 != 0) {
                int i5 = i3 ^ i4;
                i4 = (i3 & i4) << 1;
                i3 = i5;
            }
            while (iBj != 0) {
                int i6 = i3 ^ iBj;
                iBj = (i3 & iBj) << 1;
                i3 = i6;
            }
            iArr[i] = abstractC0283bUUU.kj(i3);
            i++;
        }
        return new String(iArr, 0, i);
    }

    private Object jwz(int i, Object... objArr) {
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 2:
                this.kU.vU = true;
                return null;
            default:
                return super.mnz(iUU, objArr);
        }
    }

    @Override // qe.C0506zL, qe.AbstractC0436tw, qe.InterfaceC0372lV
    public Object mnz(int i, Object... objArr) {
        return jwz(i, objArr);
    }
}
