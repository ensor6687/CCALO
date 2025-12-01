package qe;

/* renamed from: qe.bX, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class C0285bX {
    public static final String KU;
    public static final boolean PU = false;
    public static final int UU = 241;
    public static final String bU = "";
    public static final String gU;
    public static final String kU;

    static {
        int iUU = qd.UU();
        int i = (iUU | (-609674225)) & ((~iUU) | (~(-609674225)));
        int iUU2 = Bf.UU();
        kU = C0520zr.VU("\"RD(x", (short) (((~i) & iUU2) | ((~iUU2) & i)));
        int i2 = (1512117566 ^ 129867293) ^ (-1570557601);
        int iUU3 = KK.UU();
        short s = (short) (((~i2) & iUU3) | ((~iUU3) & i2));
        int[] iArr = new int[". &\u001e\u0019*\u001b".length()];
        Xr xr = new Xr(". &\u001e\u0019*\u001b");
        int i3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s2 = s;
            int i4 = i3;
            while (i4 != 0) {
                int i5 = s2 ^ i4;
                i4 = (s2 & i4) << 1;
                s2 = i5 == true ? 1 : 0;
            }
            iArr[i3] = abstractC0283bUUU.kj(s2 + iBj);
            i3 = (i3 & 1) + (i3 | 1);
        }
        KU = new String(iArr, 0, i3);
        int iUU4 = qd.UU();
        int i6 = ((~609674286) & iUU4) | ((~iUU4) & 609674286);
        int iUU5 = ZK.UU();
        short s3 = (short) (((~i6) & iUU5) | ((~iUU5) & i6));
        int[] iArr2 = new int["\u0019$!`,\u0019)\\\u0016! \u001bW\u0018\u0013\u000f\u001a\u0019\u0014".length()];
        Xr xr2 = new Xr("\u0019$!`,\u0019)\\\u0016! \u001bW\u0018\u0013\u000f\u001a\u0019\u0014");
        short s4 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            short s5 = s3;
            int i7 = s3;
            while (i7 != 0) {
                int i8 = s5 ^ i7;
                i7 = (s5 & i7) << 1;
                s5 = i8 == true ? 1 : 0;
            }
            int i9 = s5 + s4;
            while (iBj2 != 0) {
                int i10 = i9 ^ iBj2;
                iBj2 = (i9 & iBj2) << 1;
                i9 = i10;
            }
            iArr2[s4] = abstractC0283bUUU2.kj(i9);
            int i11 = 1;
            while (i11 != 0) {
                int i12 = s4 ^ i11;
                i11 = (s4 & i11) << 1;
                s4 = i12 == true ? 1 : 0;
            }
        }
        gU = new String(iArr2, 0, s4);
    }
}
