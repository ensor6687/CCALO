package qe;

import javax.security.auth.x500.X500Principal;

/* renamed from: qe.gx, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class C0322gx {
    public char[] KU;
    public final int PU;
    public int UU;
    public int bU;
    public int gU;
    public int kU;
    public final String vU;

    public C0322gx(X500Principal x500Principal) {
        short sUU = (short) (Xe.UU() ^ (-3344));
        int iUU = Xe.UU();
        short s = (short) (((~(-6333)) & iUU) | ((~iUU) & (-6333)));
        int[] iArr = new int["\u0015{X 9[}".length()];
        Xr xr = new Xr("\u0015{X 9[}");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s3 = C0495yd.UU[s2 % C0495yd.UU.length];
            int i = (s2 * s) + sUU;
            iArr[s2] = abstractC0283bUUU.kj(iBj - ((s3 | i) & ((~s3) | (~i))));
            int i2 = 1;
            while (i2 != 0) {
                int i3 = s2 ^ i2;
                i2 = (s2 & i2) << 1;
                s2 = i3 == true ? 1 : 0;
            }
        }
        String name = x500Principal.getName(new String(iArr, 0, s2));
        this.vU = name;
        this.PU = name.length();
    }

    /* JADX WARN: Code restructure failed: missing block: B:205:0x043a, code lost:
    
        r3 = r20.KU;
        r1 = r20.UU;
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x053a, code lost:
    
        r3.kU = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:412:?, code lost:
    
        return new java.lang.String(r3, r1, r20.bU - r1);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v76, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.Object SRz(int r21, java.lang.Object... r22) {
        /*
            Method dump skipped, instructions count: 1954
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qe.C0322gx.SRz(int, java.lang.Object[]):java.lang.Object");
    }

    public Object mnz(int i, Object... objArr) {
        return SRz(i, objArr);
    }
}
