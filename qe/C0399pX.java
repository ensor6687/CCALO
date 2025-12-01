package qe;

/* renamed from: qe.pX, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class C0399pX {
    public int UU;
    public int bU;

    public C0399pX() {
    }

    public C0399pX(int i, int i2) {
        this.bU = i;
        this.UU = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v25, types: [int] */
    private Object LVz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 4856:
                int iUU = C0333iU.UU();
                short s = (short) (((~20156) & iUU) | ((~iUU) & 20156));
                short sUU = (short) (C0333iU.UU() ^ 11871);
                int[] iArr = new int["\u0005G\u00165\n.=-1\"P;\u0011:\r\u0018".length()];
                Xr xr = new Xr("\u0005G\u00165\n.=-1\"P;\u0011:\r\u0018");
                short s2 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    iArr[s2] = abstractC0283bUUU.kj(((s2 * sUU) ^ s) + abstractC0283bUUU.bj(iHm));
                    s2 = (s2 & 1) + (s2 | 1);
                }
                StringBuilder sbAppend = new StringBuilder(new String(iArr, 0, s2)).append(this.bU);
                int iUU2 = Xe.UU();
                return sbAppend.append(C0520zr.VU("K\u0012(\u0011\u0004Mn\u0002$", (short) (((~(-3444)) & iUU2) | ((~iUU2) & (-3444))))).append(this.UU).append('}').toString();
            default:
                return null;
        }
    }

    public Object mnz(int i, Object... objArr) {
        return LVz(i, objArr);
    }

    public String toString() {
        return (String) LVz(241756, new Object[0]);
    }
}
