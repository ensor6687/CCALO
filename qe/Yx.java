package qe;

import com.ws.WebSocketClient.ThreadType;
import com.ws.WebSocketClient.WebSocketException;
import com.ws.WebSocketClient.WebSocketState;
import java.util.List;
import java.util.Map;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public interface Yx {
    void handleCallbackError(C0425qx c0425qx, Throwable th) throws Exception;

    Object mnz(int i, Object... objArr);

    void onBinaryFrame(C0425qx c0425qx, C0354jx c0354jx) throws Exception;

    void onBinaryMessage(C0425qx c0425qx, byte[] bArr) throws Exception;

    void onCloseFrame(C0425qx c0425qx, C0354jx c0354jx) throws Exception;

    void onConnectError(C0425qx c0425qx, WebSocketException webSocketException) throws Exception;

    void onConnected(C0425qx c0425qx, Map<String, List<String>> map) throws Exception;

    void onContinuationFrame(C0425qx c0425qx, C0354jx c0354jx) throws Exception;

    void onDisconnected(C0425qx c0425qx, C0354jx c0354jx, C0354jx c0354jx2, boolean z) throws Exception;

    void onError(C0425qx c0425qx, WebSocketException webSocketException) throws Exception;

    void onFrame(C0425qx c0425qx, C0354jx c0354jx) throws Exception;

    void onFrameError(C0425qx c0425qx, WebSocketException webSocketException, C0354jx c0354jx) throws Exception;

    void onFrameSent(C0425qx c0425qx, C0354jx c0354jx) throws Exception;

    void onFrameUnsent(C0425qx c0425qx, C0354jx c0354jx) throws Exception;

    void onMessageDecompressionError(C0425qx c0425qx, WebSocketException webSocketException, byte[] bArr) throws Exception;

    void onMessageError(C0425qx c0425qx, WebSocketException webSocketException, List<C0354jx> list) throws Exception;

    void onPingFrame(C0425qx c0425qx, C0354jx c0354jx) throws Exception;

    void onPongFrame(C0425qx c0425qx, C0354jx c0354jx) throws Exception;

    void onSendError(C0425qx c0425qx, WebSocketException webSocketException, C0354jx c0354jx) throws Exception;

    void onSendingFrame(C0425qx c0425qx, C0354jx c0354jx) throws Exception;

    void onSendingHandshake(C0425qx c0425qx, String str, List<String[]> list) throws Exception;

    void onStateChanged(C0425qx c0425qx, WebSocketState webSocketState) throws Exception;

    void onTextFrame(C0425qx c0425qx, C0354jx c0354jx) throws Exception;

    void onTextMessage(C0425qx c0425qx, String str) throws Exception;

    void onTextMessageError(C0425qx c0425qx, WebSocketException webSocketException, byte[] bArr) throws Exception;

    void onThreadCreated(C0425qx c0425qx, ThreadType threadType, Thread thread) throws Exception;

    void onThreadStarted(C0425qx c0425qx, ThreadType threadType, Thread thread) throws Exception;

    void onThreadStopping(C0425qx c0425qx, ThreadType threadType, Thread thread) throws Exception;

    void onUnexpectedError(C0425qx c0425qx, WebSocketException webSocketException) throws Exception;
}
