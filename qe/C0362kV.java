package qe;

import javax.security.auth.x500.X500Principal;

/* renamed from: qe.kV, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0362kV {
    public char[] KU;
    public final int PU;
    public int UU;
    public int bU;
    public int gU;
    public int kU;
    public final String vU;

    public C0362kV(X500Principal x500Principal) {
        short sUU = (short) (Bf.UU() ^ (-28874));
        int iUU = Bf.UU();
        String name = x500Principal.getName(XW.jU("\u0006rK(8\"\u0005", sUU, (short) ((iUU | (-14252)) & ((~iUU) | (~(-14252))))));
        this.vU = name;
        this.PU = name.length();
    }

    /* JADX WARN: Code restructure failed: missing block: B:175:0x03bc, code lost:
    
        r2 = r18.KU;
        r1 = r18.UU;
     */
    /* JADX WARN: Code restructure failed: missing block: B:405:?, code lost:
    
        return new java.lang.String(r2, r1, r18.kU - r1);
     */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.Object jTz(int r19, java.lang.Object... r20) {
        /*
            Method dump skipped, instructions count: 1860
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qe.C0362kV.jTz(int, java.lang.Object[]):java.lang.Object");
    }

    public Object mnz(int i, Object... objArr) {
        return jTz(i, objArr);
    }
}
