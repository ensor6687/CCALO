package qe;

/* renamed from: qe.hw, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class C0329hw extends AbstractC0237Lv {
    C0329hw() {
    }

    private Object KRz(int i, Object... objArr) {
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 3:
                return 0L;
            case 4:
                return null;
            case 5:
                return new C0431tL();
            default:
                return super.mnz(iUU, objArr);
        }
    }

    public static byte[] QU(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return bArr3;
    }

    @Override // qe.AbstractC0237Lv
    public Object mnz(int i, Object... objArr) {
        return KRz(i, objArr);
    }
}
