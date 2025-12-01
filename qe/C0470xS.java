package qe;

/* renamed from: qe.xS, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class C0470xS extends C0506zL {
    public final /* synthetic */ C0243Ov kU;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0470xS(C0243Ov c0243Ov, InterfaceC0372lV interfaceC0372lV) {
        super(interfaceC0372lV);
        this.kU = c0243Ov;
    }

    public static String UU(String str, short s) {
        int[] iArr = new int[str.length()];
        Xr xr = new Xr(str);
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s2 = s;
            int i2 = i;
            while (i2 != 0) {
                int i3 = s2 ^ i2;
                i2 = (s2 & i2) << 1;
                s2 = i3 == true ? 1 : 0;
            }
            iArr[i] = abstractC0283bUUU.kj(iBj - s2);
            i++;
        }
        return new String(iArr, 0, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [int] */
    public static String bU(String str, short s) {
        int[] iArr = new int[str.length()];
        Xr xr = new Xr(str);
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s3 = s;
            int i = s;
            while (i != 0) {
                int i2 = s3 ^ i;
                i = (s3 & i) << 1;
                s3 = i2 == true ? 1 : 0;
            }
            iArr[s2] = abstractC0283bUUU.kj(iBj - ((s3 & s2) + (s3 | s2)));
            s2 = (s2 & 1) + (s2 | 1);
        }
        return new String(iArr, 0, s2);
    }

    public static String kU(String str, short s) {
        int[] iArr = new int[str.length()];
        Xr xr = new Xr(str);
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i2 = s + s;
            int i3 = s;
            while (i3 != 0) {
                int i4 = i2 ^ i3;
                i3 = (i2 & i3) << 1;
                i2 = i4;
            }
            iArr[i] = abstractC0283bUUU.kj(iBj - ((i2 & i) + (i2 | i)));
            i = (i & 1) + (i | 1);
        }
        return new String(iArr, 0, i);
    }

    private Object lXz(int i, Object... objArr) {
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 2:
                synchronized (this.kU.KU) {
                    this.kU.bU = true;
                }
                return null;
            default:
                return super.mnz(iUU, objArr);
        }
    }

    @Override // qe.C0506zL, qe.AbstractC0436tw, qe.InterfaceC0372lV
    public Object mnz(int i, Object... objArr) {
        return lXz(i, objArr);
    }
}
