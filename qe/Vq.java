package qe;

import com.ws.WebSocketClient.ThreadType;
import com.ws.WebSocketClient.WebSocketException;
import com.ws.WebSocketClient.WebSocketState;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class Vq implements Yx {
    public static double UU = 0.0d;

    public static ByteBuffer KU(ByteBuffer byteBuffer, int i) {
        if (i < 0) {
            StringBuilder sb = new StringBuilder();
            int i2 = (712575934 | 243308812) & ((~712575934) | (~243308812));
            int i3 = (i2 | (-620351460)) & ((~i2) | (~(-620351460)));
            int iUU = ZK.UU();
            int i4 = (1268503378 | (-703259971)) & ((~1268503378) | (~(-703259971)));
            int i5 = ((~i4) & iUU) | ((~iUU) & i4);
            int iUU2 = C0478xe.UU();
            short s = (short) (((~i3) & iUU2) | ((~iUU2) & i3));
            int iUU3 = C0478xe.UU();
            throw new IllegalArgumentException(sb.append(XW.jU("\u000e@\b6&n", s, (short) (((~i5) & iUU3) | ((~iUU3) & i5)))).append(i).toString());
        }
        int iLimit = byteBuffer.limit();
        int iPosition = byteBuffer.position();
        int i6 = iPosition + i;
        if (i6 < iPosition || i6 > iLimit) {
            throw new BufferUnderflowException();
        }
        byteBuffer.limit(i6);
        try {
            ByteBuffer byteBufferSlice = byteBuffer.slice();
            byteBufferSlice.order(byteBuffer.order());
            byteBuffer.position(i6);
            return byteBufferSlice;
        } finally {
            byteBuffer.limit(iLimit);
        }
    }

    private Object Kmz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 2483:
                return null;
            case 3182:
                return null;
            case 3183:
                return null;
            case 3231:
                return null;
            case 3244:
                return null;
            case 3248:
                return null;
            case 3259:
                return null;
            case 3301:
                ((Boolean) objArr[3]).booleanValue();
                return null;
            case 3339:
                return null;
            case 3367:
                return null;
            case 3369:
                return null;
            case 3371:
                return null;
            case 3372:
                return null;
            case 3467:
                return null;
            case 3468:
                return null;
            case 3517:
                return null;
            case 3526:
                return null;
            case 3618:
                return null;
            case 3620:
                return null;
            case 3621:
                return null;
            case 3660:
                return null;
            case 3687:
                return null;
            case 3688:
                return null;
            case 3689:
                return null;
            case 3691:
                return null;
            case 3692:
                return null;
            case 3693:
                return null;
            case 3720:
                return null;
            default:
                return null;
        }
    }

    public static Object Umz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 4:
                return new C0435tq();
            default:
                return null;
        }
    }

    @Override // qe.Yx
    public void handleCallbackError(C0425qx c0425qx, Throwable th) throws Exception {
        Kmz(177583, c0425qx, th);
    }

    @Override // qe.Yx
    public Object mnz(int i, Object... objArr) {
        return Kmz(i, objArr);
    }

    @Override // qe.Yx
    public void onBinaryFrame(C0425qx c0425qx, C0354jx c0354jx) throws Exception {
        Kmz(147382, c0425qx, c0354jx);
    }

    @Override // qe.Yx
    public void onBinaryMessage(C0425qx c0425qx, byte[] bArr) throws Exception {
        Kmz(440933, c0425qx, bArr);
    }

    @Override // qe.Yx
    public void onCloseFrame(C0425qx c0425qx, C0354jx c0354jx) throws Exception {
        Kmz(39281, c0425qx, c0354jx);
    }

    @Override // qe.Yx
    public void onConnectError(C0425qx c0425qx, WebSocketException webSocketException) throws Exception {
        Kmz(224694, c0425qx, webSocketException);
    }

    @Override // qe.Yx
    public void onConnected(C0425qx c0425qx, Map<String, List<String>> map) throws Exception {
        Kmz(461598, c0425qx, map);
    }

    @Override // qe.Yx
    public void onContinuationFrame(C0425qx c0425qx, C0354jx c0354jx) throws Exception {
        Kmz(456459, c0425qx, c0354jx);
    }

    @Override // qe.Yx
    public void onDisconnected(C0425qx c0425qx, C0354jx c0354jx, C0354jx c0354jx2, boolean z) throws Exception {
        Kmz(214451, c0425qx, c0354jx, c0354jx2, Boolean.valueOf(z));
    }

    @Override // qe.Yx
    public void onError(C0425qx c0425qx, WebSocketException webSocketException) throws Exception {
        Kmz(286589, c0425qx, webSocketException);
    }

    @Override // qe.Yx
    public void onFrame(C0425qx c0425qx, C0354jx c0354jx) throws Exception {
        Kmz(291767, c0425qx, c0354jx);
    }

    @Override // qe.Yx
    public void onFrameError(C0425qx c0425qx, WebSocketException webSocketException, C0354jx c0354jx) throws Exception {
        Kmz(317519, c0425qx, webSocketException, c0354jx);
    }

    @Override // qe.Yx
    public void onFrameSent(C0425qx c0425qx, C0354jx c0354jx) throws Exception {
        Kmz(245421, c0425qx, c0354jx);
    }

    @Override // qe.Yx
    public void onFrameUnsent(C0425qx c0425qx, C0354jx c0354jx) throws Exception {
        Kmz(214522, c0425qx, c0354jx);
    }

    @Override // qe.Yx
    public void onMessageDecompressionError(C0425qx c0425qx, WebSocketException webSocketException, byte[] bArr) throws Exception {
        Kmz(204317, c0425qx, webSocketException, bArr);
    }

    @Override // qe.Yx
    public void onMessageError(C0425qx c0425qx, WebSocketException webSocketException, List<C0354jx> list) throws Exception {
        Kmz(420618, c0425qx, webSocketException, list);
    }

    @Override // qe.Yx
    public void onPingFrame(C0425qx c0425qx, C0354jx c0354jx) throws Exception {
        Kmz(400067, c0425qx, c0354jx);
    }

    @Override // qe.Yx
    public void onPongFrame(C0425qx c0425qx, C0354jx c0354jx) throws Exception {
        Kmz(39576, c0425qx, c0354jx);
    }

    @Override // qe.Yx
    public void onSendError(C0425qx c0425qx, WebSocketException webSocketException, C0354jx c0354jx) throws Exception {
        Kmz(281718, c0425qx, webSocketException, c0354jx);
    }

    @Override // qe.Yx
    public void onSendingFrame(C0425qx c0425qx, C0354jx c0354jx) throws Exception {
        Kmz(70570, c0425qx, c0354jx);
    }

    @Override // qe.Yx
    public void onSendingHandshake(C0425qx c0425qx, String str, List<String[]> list) throws Exception {
        Kmz(461971, c0425qx, str, list);
    }

    @Override // qe.Yx
    public void onStateChanged(C0425qx c0425qx, WebSocketState webSocketState) throws Exception {
        Kmz(297210, c0425qx, webSocketState);
    }

    @Override // qe.Yx
    public void onTextFrame(C0425qx c0425qx, C0354jx c0354jx) throws Exception {
        Kmz(209687, c0425qx, c0354jx);
    }

    @Override // qe.Yx
    public void onTextMessage(C0425qx c0425qx, String str) throws Exception {
        Kmz(168488, c0425qx, str);
    }

    @Override // qe.Yx
    public void onTextMessageError(C0425qx c0425qx, WebSocketException webSocketException, byte[] bArr) throws Exception {
        Kmz(513539, c0425qx, webSocketException, bArr);
    }

    @Override // qe.Yx
    public void onThreadCreated(C0425qx c0425qx, ThreadType threadType, Thread thread) throws Exception {
        Kmz(477491, c0425qx, threadType, thread);
    }

    @Override // qe.Yx
    public void onThreadStarted(C0425qx c0425qx, ThreadType threadType, Thread thread) throws Exception {
        Kmz(425992, c0425qx, threadType, thread);
    }

    @Override // qe.Yx
    public void onThreadStopping(C0425qx c0425qx, ThreadType threadType, Thread thread) throws Exception {
        Kmz(189093, c0425qx, threadType, thread);
    }

    @Override // qe.Yx
    public void onUnexpectedError(C0425qx c0425qx, WebSocketException webSocketException) throws Exception {
        Kmz(348770, c0425qx, webSocketException);
    }
}
