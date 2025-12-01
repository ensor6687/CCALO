package qe;

import com.ws.WebSocketClient.ThreadType;
import com.ws.WebSocketClient.WebSocketException;
import java.io.IOException;
import java.util.LinkedList;

/* renamed from: qe.wq, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class C0465wq extends ZX {
    public boolean KU;
    public boolean PU;
    public final AbstractC0454vq VU;
    public boolean gU;
    public C0354jx kU;
    public final LinkedList<C0354jx> vU;

    /* JADX WARN: Illegal instructions before constructor call */
    public C0465wq(C0425qx c0425qx) {
        int iUU = Xe.UU();
        super(uq.vU("n\u000b\u0003\u000f\u0005\u000b\u0005r\b\u0013\u0007\u0004\b", (short) ((iUU | (-9903)) & ((~iUU) | (~(-9903))))), c0425qx, ThreadType.WRITING_THREAD);
        this.vU = new LinkedList<>();
        this.VU = c0425qx.BU;
    }

    private void KU() throws WebSocketException, IOException {
        ouz(345057, new Object[0]);
    }

    private void XU(boolean z) throws WebSocketException {
        ouz(164811, Boolean.valueOf(z));
    }

    private long bU(long j) throws WebSocketException {
        return ((Long) ouz(391408, Long.valueOf(j))).longValue();
    }

    private void gU() throws WebSocketException {
        ouz(144206, new Object[0]);
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x007e, code lost:
    
        xU(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0091, code lost:
    
        if (((java.lang.Boolean) r4.mnz(319311, new java.lang.Object[0])).booleanValue() != false) goto L298;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00a2, code lost:
    
        if (((java.lang.Boolean) r4.mnz(12, new java.lang.Object[0])).booleanValue() == false) goto L302;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00a4, code lost:
    
        gU();
        r1 = java.lang.System.currentTimeMillis();
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00c3, code lost:
    
        if (((java.lang.Boolean) ouz(185409, java.lang.Boolean.valueOf(r6))).booleanValue() != false) goto L300;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00c6, code lost:
    
        r1 = bU(r1);
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x003f A[Catch: all -> 0x005d, DONT_GENERATE, TryCatch #20 {, blocks: (B:8:0x0018, B:10:0x001d, B:12:0x001f, B:14:0x0023, B:16:0x0025, B:18:0x002f, B:20:0x0033, B:21:0x0035, B:23:0x0038, B:24:0x003b, B:26:0x003f, B:28:0x0041, B:30:0x0049, B:32:0x004d, B:33:0x004f, B:35:0x0052, B:37:0x0055), top: B:297:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0041 A[Catch: all -> 0x005d, TryCatch #20 {, blocks: (B:8:0x0018, B:10:0x001d, B:12:0x001f, B:14:0x0023, B:16:0x0025, B:18:0x002f, B:20:0x0033, B:21:0x0035, B:23:0x0038, B:24:0x003b, B:26:0x003f, B:28:0x0041, B:30:0x0049, B:32:0x004d, B:33:0x004f, B:35:0x0052, B:37:0x0055), top: B:297:0x0018 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.Object ouz(int r16, java.lang.Object... r17) throws com.ws.WebSocketClient.WebSocketException {
        /*
            Method dump skipped, instructions count: 1346
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qe.C0465wq.ouz(int, java.lang.Object[]):java.lang.Object");
    }

    private void xU(C0354jx c0354jx) throws WebSocketException {
        ouz(103010, c0354jx);
    }

    @Override // qe.ZX
    public Object mnz(int i, Object... objArr) {
        return ouz(i, objArr);
    }
}
