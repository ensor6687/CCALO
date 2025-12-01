package qe;

import com.ws.WebSocketClient.ThreadType;
import com.ws.WebSocketClient.WebSocketException;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class Nq extends ZX {
    public List<C0354jx> KU;
    public Timer PU;
    public boolean QU;
    public C0380lx VU;
    public final AbstractC0454vq XU;
    public Object gU;
    public long kU;
    public C0354jx vU;
    public boolean xU;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [int] */
    public Nq(C0425qx c0425qx) {
        int iUU = C0333iU.UU();
        short s = (short) ((iUU | 13676) & ((~iUU) | (~13676)));
        short sUU = (short) (C0333iU.UU() ^ 11680);
        int[] iArr = new int["Wcfbrpp`m~jqk".length()];
        Xr xr = new Xr("Wcfbrpp`m~jqk");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i = s2 * sUU;
            iArr[s2] = abstractC0283bUUU.kj(iBj - (((~s) & i) | ((~i) & s)));
            s2 = (s2 & 1) + (s2 | 1);
        }
        super(new String(iArr, 0, s2), c0425qx, ThreadType.READING_THREAD);
        this.KU = new ArrayList();
        this.gU = new Object();
        this.XU = c0425qx.BU;
    }

    private void Ke(C0354jx c0354jx) throws WebSocketException {
        pwz(324470, c0354jx);
    }

    private byte[] PZ(List<C0354jx> list) {
        return (byte[]) pwz(61810, list);
    }

    private void Qe(C0354jx c0354jx) throws WebSocketException {
        pwz(499571, c0354jx);
    }

    private void UZ(C0354jx c0354jx) throws WebSocketException {
        pwz(370825, c0354jx);
    }

    private boolean WZ(C0354jx c0354jx) throws WebSocketException {
        return ((Boolean) pwz(185424, c0354jx)).booleanValue();
    }

    private void Xe(C0354jx c0354jx) throws WebSocketException {
        pwz(453223, c0354jx);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:180:0x04d7  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x050f  */
    /* JADX WARN: Type inference failed for: r0v373, types: [int] */
    /* JADX WARN: Type inference failed for: r17v0, types: [qe.Nq, qe.ZX] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [qe.Nq, qe.ZX] */
    /* JADX WARN: Type inference failed for: r6v4, types: [byte[], java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v5, types: [qe.Nq] */
    /* JADX WARN: Type inference failed for: r6v6, types: [qe.Nq, qe.ZX] */
    /* JADX WARN: Type inference failed for: r6v8, types: [byte[], java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.OutOfMemoryError, java.lang.Throwable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.Object pwz(int r18, java.lang.Object... r19) throws com.ws.WebSocketClient.WebSocketException {
        /*
            Method dump skipped, instructions count: 2996
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qe.Nq.pwz(int, java.lang.Object[]):java.lang.Object");
    }

    private byte[] vZ(List<C0354jx> list) {
        return (byte[]) pwz(334763, list);
    }

    private void xe(C0354jx c0354jx) throws WebSocketException {
        pwz(478972, c0354jx);
    }

    @Override // qe.ZX
    public Object mnz(int i, Object... objArr) {
        return pwz(i, objArr);
    }
}
