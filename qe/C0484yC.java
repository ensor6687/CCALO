package qe;

/* renamed from: qe.yC, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0484yC {
    public static int QU = 2;
    public static int VU = 1;
    public static int XU = 0;
    public static int xU = 201105;
    public final int UU;
    public final int bU;
    public final C0484yC[] kU;

    public C0484yC() {
        this.kU = new C0484yC[256];
        this.UU = 0;
        this.bU = 0;
    }

    public C0484yC(int i, int i2) {
        this.kU = null;
        this.UU = i;
        int i3 = i2 & 7;
        this.bU = i3 == 0 ? 8 : i3;
    }
}
