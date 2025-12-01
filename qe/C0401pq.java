package qe;

/* renamed from: qe.pq, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class C0401pq implements InterfaceC0438uX {
    public final /* synthetic */ HX UU;
    final /* synthetic */ C0388nq bU;

    public C0401pq(C0388nq c0388nq, HX hx) {
        this.bU = c0388nq;
        this.UU = hx;
    }

    public static int gU(int i) {
        int iRotateRight = Integer.rotateRight(i, 714645513 ^ 714645528);
        int iRotateRight2 = Integer.rotateRight(i, (1775727036 | 1775727023) & ((~1775727036) | (~1775727023)));
        int i2 = (iRotateRight | iRotateRight2) & ((~iRotateRight) | (~iRotateRight2));
        int i3 = i >>> 10;
        return ((~i3) & i2) | ((~i2) & i3);
    }

    private Object iVz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 2889:
                ((PX) JT.gdz(406853, new Object[0])).UU.post(new BX(this, ((Long) objArr[0]).longValue(), ((Long) objArr[1]).longValue()));
                break;
        }
        return null;
    }

    @Override // qe.InterfaceC0438uX
    public Object mnz(int i, Object... objArr) {
        return iVz(i, objArr);
    }
}
