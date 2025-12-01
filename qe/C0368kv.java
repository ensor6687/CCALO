package qe;

/* renamed from: qe.kv, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public /* synthetic */ class C0368kv {
    public static double UU = 0.0d;
    public static String bU = "";

    public static String BU(String str, short s, short s2) {
        int[] iArr = new int[str.length()];
        Xr xr = new Xr(str);
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[i] = abstractC0283bUUU.kj((abstractC0283bUUU.bj(iHm) - ((s & i) + (s | i))) - s2);
            i++;
        }
        return new String(iArr, 0, i);
    }
}
