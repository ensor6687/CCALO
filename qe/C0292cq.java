package qe;

/* renamed from: qe.cq, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class C0292cq extends AbstractC0239Lx {
    private static final String vU;

    static {
        int i = 1726943596 ^ (-1726939675);
        int i2 = (1142360960 ^ 1923166756) ^ (-917906985);
        int iUU = Bf.UU();
        short s = (short) ((iUU | i) & ((~iUU) | (~i)));
        int iUU2 = Bf.UU();
        vU = C0388nq.GU("j\u0003\u0007~iz\u0003ww\u0004", s, (short) (((~i2) & iUU2) | ((~iUU2) & i2)));
    }

    public C0292cq(C0425qx c0425qx, InterfaceC0242Nx interfaceC0242Nx) {
        int iUU = Xe.UU();
        short s = (short) ((iUU | (-11810)) & ((~iUU) | (~(-11810))));
        int[] iArr = new int["?Y_YFYcZ\\j".length()];
        Xr xr = new Xr("?Y_YFYcZ\\j");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[i] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (((s & s) + (s | s)) + i));
            i = (i & 1) + (i | 1);
        }
        super(c0425qx, new String(iArr, 0, i), interfaceC0242Nx);
    }

    private Object gBz(int i, Object... objArr) {
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 1:
                return Lr.pU((byte[]) objArr[0]);
            default:
                return super.mnz(iUU, objArr);
        }
    }

    @Override // qe.AbstractC0239Lx
    public Object mnz(int i, Object... objArr) {
        return gBz(i, objArr);
    }
}
