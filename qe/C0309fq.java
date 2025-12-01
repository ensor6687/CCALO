package qe;

import com.ws.WebSocketClient.ThreadType;
import com.ws.WebSocketClient.WebSocketException;

/* renamed from: qe.fq, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class C0309fq extends ZX {
    /* JADX WARN: Illegal instructions before constructor call */
    public C0309fq(C0425qx c0425qx) {
        short sUU = (short) (C0333iU.UU() ^ 25677);
        int iUU = C0333iU.UU();
        super(LX.pU("\rBL@\u0001hynV](\u0019'", sUU, (short) ((iUU | 27248) & ((~iUU) | (~27248)))), c0425qx, ThreadType.CONNECT_THREAD);
    }

    private Object QRz(int i, Object... objArr) {
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 2:
                try {
                    this.bU.jbU();
                } catch (WebSocketException e) {
                    C0458vx c0458vx = this.bU.ue;
                    c0458vx.mnz(82403, e);
                    for (Yx yx : C0458vx.UU(c0458vx)) {
                        try {
                            yx.onConnectError(c0458vx.gU, e);
                        } catch (Throwable th) {
                            try {
                                yx.handleCallbackError(c0458vx.gU, th);
                            } catch (Throwable unused) {
                            }
                        }
                    }
                }
                return null;
            default:
                return super.mnz(iUU, objArr);
        }
    }

    public static int[] QU() {
        byte[] bArrVU = YT.VU();
        int i = (1982711258 | 1876022752) & ((~1982711258) | (~1876022752));
        int iUU = oa.UU(bArrVU[((~435949616) & i) | ((~i) & 435949616)]);
        int iUU2 = KK.UU();
        int iUU3 = oa.UU(bArrVU[((~377004644) & iUU2) | ((~iUU2) & 377004644)]);
        int iUU4 = Xe.UU();
        int i2 = ((~(-1389956812)) & 1266621275) | ((~1266621275) & (-1389956812));
        return new int[]{iUU, iUU3, oa.UU(bArrVU[(iUU4 | i2) & ((~iUU4) | (~i2))]), oa.UU(bArrVU[((~863780926) & 863780910) | ((~863780910) & 863780926)])};
    }

    @Override // qe.ZX
    public Object mnz(int i, Object... objArr) {
        return QRz(i, objArr);
    }
}
