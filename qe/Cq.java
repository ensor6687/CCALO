package qe;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class Cq extends AbstractC0239Lx {
    private static final String vU;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v23, types: [int] */
    static {
        int iUU = Xe.UU();
        int i = (1947103784 | 1839755001) & ((~1947103784) | (~1839755001));
        int i2 = ((~i) & iUU) | ((~iUU) & i);
        int iUU2 = C0333iU.UU();
        int i3 = (1115241357 | 2058213493) & ((~1115241357) | (~2058213493));
        int i4 = (iUU2 | i3) & ((~iUU2) | (~i3));
        int iUU3 = C0478xe.UU();
        short s = (short) (((~i2) & iUU3) | ((~iUU3) & i2));
        int iUU4 = C0478xe.UU();
        short s2 = (short) ((iUU4 | i4) & ((~iUU4) | (~i4)));
        int[] iArr = new int[" 8n\u0013)6`gW|".length()];
        Xr xr = new Xr(" 8n\u0013)6`gW|");
        short s3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s4 = C0495yd.UU[s3 % C0495yd.UU.length];
            short s5 = s;
            int i5 = s;
            while (i5 != 0) {
                int i6 = s5 ^ i5;
                i5 = (s5 & i5) << 1;
                s5 = i6 == true ? 1 : 0;
            }
            int i7 = s3 * s2;
            while (i7 != 0) {
                int i8 = s5 ^ i7;
                i7 = (s5 & i7) << 1;
                s5 = i8 == true ? 1 : 0;
            }
            iArr[s3] = abstractC0283bUUU.kj((((~s5) & s4) | ((~s4) & s5)) + iBj);
            s3 = (s3 & 1) + (s3 | 1);
        }
        vU = new String(iArr, 0, s3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Cq(C0425qx c0425qx, InterfaceC0242Nx interfaceC0242Nx) {
        int iUU = Bf.UU();
        super(c0425qx, uq.vU("Jjf`I\\bYWe", (short) ((iUU | (-8415)) & ((~iUU) | (~(-8415))))), interfaceC0242Nx);
    }

    private Object jhz(int i, Object... objArr) {
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 1:
                return TW.JU((byte[]) objArr[0]);
            default:
                return super.mnz(iUU, objArr);
        }
    }

    @Override // qe.AbstractC0239Lx
    public Object mnz(int i, Object... objArr) {
        return jhz(i, objArr);
    }
}
