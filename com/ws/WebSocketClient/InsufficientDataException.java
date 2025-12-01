package com.ws.WebSocketClient;

import qe.AbstractC0283bU;
import qe.Xe;
import qe.Xr;
import qe.ZK;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class InsufficientDataException extends WebSocketException {
    private static final long serialVersionUID = 1;
    public final int mReadByteCount;
    public final int mRequestedByteCount;

    public InsufficientDataException(int i, int i2) {
        WebSocketError webSocketError = WebSocketError.INSUFFICENT_DATA;
        int iUU = ZK.UU();
        short s = (short) ((iUU | 9742) & ((~iUU) | (~9742)));
        int iUU2 = ZK.UU();
        short s2 = (short) ((iUU2 | 31053) & ((~iUU2) | (~31053)));
        int[] iArr = new int["\u0018+'`%-\"\\+!Y- \u001cU((%\u0017\u0012\u001dN\u0016\u000e\u001fJ\f\u000e\r\u0015E\u0017\t\u0004\u0005\t\u0005\u0003=\u0012\n\u007f\u0012\t|y\nyw~\u000b>".length()];
        Xr xr = new Xr("\u0018+'`%-\"\\+!Y- \u001cU((%\u0017\u0012\u001dN\u0016\u000e\u001fJ\f\u000e\r\u0015E\u0017\t\u0004\u0005\t\u0005\u0003=\u0012\n\u007f\u0012\t|y\nyw~\u000b>");
        short s3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i3 = (s & s3) + (s | s3);
            while (iBj != 0) {
                int i4 = i3 ^ iBj;
                iBj = (i3 & iBj) << 1;
                i3 = i4;
            }
            iArr[s3] = abstractC0283bUUU.kj(i3 - s2);
            int i5 = 1;
            while (i5 != 0) {
                int i6 = s3 ^ i5;
                i5 = (s3 & i5) << 1;
                s3 = i6 == true ? 1 : 0;
            }
        }
        super(webSocketError, new String(iArr, 0, s3));
        this.mRequestedByteCount = i;
        this.mReadByteCount = i2;
    }

    private Object Ocz(int i, Object... objArr) {
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 2:
                return Integer.valueOf(this.mReadByteCount);
            case 3:
                return Integer.valueOf(this.mRequestedByteCount);
            default:
                return super.mnz(iUU, objArr);
        }
    }

    public int getReadByteCount() {
        return ((Integer) Ocz(247202, new Object[0])).intValue();
    }

    public int getRequestedByteCount() {
        return ((Integer) Ocz(133903, new Object[0])).intValue();
    }

    @Override // com.ws.WebSocketClient.WebSocketException
    public Object mnz(int i, Object... objArr) {
        return Ocz(i, objArr);
    }
}
