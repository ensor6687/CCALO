package qe;

/* renamed from: qe.jk, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class C0351jk {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [int] */
    public static void XU(String str) {
        if (str == null || str.length() != C0256Tk.bU) {
            return;
        }
        String str2 = C0327hf.bU + RK.UU;
        int iUU = Xe.UU();
        short sUU = (short) (GZ.UU() ^ (((~(-430324058)) & iUU) | ((~iUU) & (-430324058))));
        int[] iArr = new int["\u0010Px\u0004\u000fK~".length()];
        Xr xr = new Xr("\u0010Px\u0004\u000fK~");
        short s = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (C0495yd.UU[s % C0495yd.UU.length] ^ (sUU + s)));
            s = (s & 1) + (s | 1);
        }
        str2.concat(new String(iArr, 0, s));
        C0332iK.UU = str2.length();
    }
}
