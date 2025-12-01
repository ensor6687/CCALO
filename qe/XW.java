package qe;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public /* synthetic */ class XW {
    public static int KU = 1005;
    public static int PU = 1006;
    public static int QU = 1009;
    public static int UU = 1000;
    public static int VU = 1008;
    public static int XU = 1011;
    public static int bU = 1001;
    public static int gU = 1003;
    public static int kU = 1002;
    public static int uU = 1015;
    public static int vU = 1007;
    public static int xU = 1010;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [int] */
    public static String jU(String str, short s, short s2) {
        int[] iArr = new int[str.length()];
        Xr xr = new Xr(str);
        short s3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s4 = C0495yd.UU[s3 % C0495yd.UU.length];
            int i = (s & s) + (s | s);
            int i2 = s3 * s2;
            int i3 = (i & i2) + (i | i2);
            int i4 = (s4 | i3) & ((~s4) | (~i3));
            iArr[s3] = abstractC0283bUUU.kj((i4 & iBj) + (i4 | iBj));
            s3 = (s3 & 1) + (s3 | 1);
        }
        return new String(iArr, 0, s3);
    }
}
