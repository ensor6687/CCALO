package org.libsdl.app;

import com.ws.WebSocketClient.ThreadType;
import com.ws.WebSocketClient.WebSocketException;
import com.ws.WebSocketClient.WebSocketState;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import qe.C0230Jx;
import qe.C0354jx;
import qe.C0425qx;
import qe.Yx;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class WebSocketThread extends Thread {
    private void doConnect() throws JSONException {
        try {
            SDLActivity.webSocketClient = new C0230Jx().dN(SDLActivity.jsonObject.optString("wss"), 3000);
            SDLActivity.webSocketClient.ue.mnz(118451, new Yx() { // from class: org.libsdl.app.WebSocketThread.1
                @Override // qe.Yx
                public void onBinaryFrame(C0425qx c0425qx, C0354jx c0354jx) {
                }

                @Override // qe.Yx
                public void onBinaryMessage(C0425qx c0425qx, byte[] bArr) {
                }

                @Override // qe.Yx
                public void onCloseFrame(C0425qx c0425qx, C0354jx c0354jx) {
                }

                @Override // qe.Yx
                public void onContinuationFrame(C0425qx c0425qx, C0354jx c0354jx) {
                }

                @Override // qe.Yx
                public void onFrame(C0425qx c0425qx, C0354jx c0354jx) {
                }

                @Override // qe.Yx
                public void onFrameSent(C0425qx c0425qx, C0354jx c0354jx) {
                }

                @Override // qe.Yx
                public void onFrameUnsent(C0425qx c0425qx, C0354jx c0354jx) {
                }

                @Override // qe.Yx
                public void onPingFrame(C0425qx c0425qx, C0354jx c0354jx) {
                }

                @Override // qe.Yx
                public void onSendingFrame(C0425qx c0425qx, C0354jx c0354jx) {
                }

                @Override // qe.Yx
                public void onSendingHandshake(C0425qx c0425qx, String str, List<String[]> list) {
                }

                @Override // qe.Yx
                public void onTextMessage(C0425qx c0425qx, String str) {
                }

                @Override // qe.Yx
                public void onThreadCreated(C0425qx c0425qx, ThreadType threadType, Thread thread) {
                }

                @Override // qe.Yx
                public void onThreadStarted(C0425qx c0425qx, ThreadType threadType, Thread thread) {
                }

                @Override // qe.Yx
                public void onThreadStopping(C0425qx c0425qx, ThreadType threadType, Thread thread) {
                }

                @Override // qe.Yx
                public void onStateChanged(C0425qx c0425qx, WebSocketState webSocketState) throws JSONException {
                    Log.e("WebSocket", "onStateChanged " + webSocketState);
                    if (webSocketState == WebSocketState.CLOSED) {
                        SDLActivity.FireEventError("WEBSOCKET_CLOSED");
                    }
                }

                @Override // qe.Yx
                public void onConnected(C0425qx c0425qx, Map<String, List<String>> map) {
                    Log.e("WebSocket", "onConnected");
                    SDLActivity.SendMsg2Agent(SDLActivity.msgWillBeSent);
                }

                @Override // qe.Yx
                public void onDisconnected(C0425qx c0425qx, C0354jx c0354jx, C0354jx c0354jx2, boolean z) {
                    Log.e("WebSocket", "onDisconnected");
                }

                @Override // qe.Yx
                public void onTextFrame(C0425qx c0425qx, C0354jx c0354jx) {
                    SDLActivity.callEventListener.onMessage((String) c0354jx.mnz(128754, new Object[0]));
                }

                @Override // qe.Yx
                public void onPongFrame(C0425qx c0425qx, C0354jx c0354jx) {
                    Log.e("WebSocket", "onPongFrame");
                }

                @Override // qe.Yx
                public void onConnectError(C0425qx c0425qx, WebSocketException webSocketException) {
                    Log.e("WebSocket", "onConnectError");
                }

                @Override // qe.Yx
                public void onError(C0425qx c0425qx, WebSocketException webSocketException) {
                    Log.e("WebSocket", "onError");
                }

                @Override // qe.Yx
                public void onFrameError(C0425qx c0425qx, WebSocketException webSocketException, C0354jx c0354jx) {
                    Log.e("WebSocket", "onFrameError");
                }

                @Override // qe.Yx
                public void onMessageError(C0425qx c0425qx, WebSocketException webSocketException, List<C0354jx> list) {
                    Log.e("WebSocket", "onMessageError");
                }

                @Override // qe.Yx
                public void onMessageDecompressionError(C0425qx c0425qx, WebSocketException webSocketException, byte[] bArr) {
                    Log.e("WebSocket", "onMessageDecompressionError");
                }

                @Override // qe.Yx
                public void onTextMessageError(C0425qx c0425qx, WebSocketException webSocketException, byte[] bArr) {
                    Log.e("WebSocket", "onTextMessageError");
                }

                @Override // qe.Yx
                public void onSendError(C0425qx c0425qx, WebSocketException webSocketException, C0354jx c0354jx) {
                    Log.e("WebSocket", "onSendError");
                }

                @Override // qe.Yx
                public void onUnexpectedError(C0425qx c0425qx, WebSocketException webSocketException) {
                    Log.e("WebSocket", "onUnexpectedError");
                }

                @Override // qe.Yx
                public void handleCallbackError(C0425qx c0425qx, Throwable th) {
                    Log.e("WebSocket", "handleCallbackError");
                }
            });
            SDLActivity.webSocketClient.qU = true;
            SDLActivity.webSocketClient.jbU();
        } catch (Exception e) {
            Log.e("WebSocket", e.toString());
            SDLActivity.FireEventError("WEBSOCKET_CONNECT_FIALED");
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws JSONException, InterruptedException {
        Log.e("WebSocket", "WebSocketThread enter");
        doConnect();
        int i = 1;
        while (SDLActivity.webSocketClient != null) {
            try {
            } catch (Exception e) {
                Log.e("WebSocket", e.toString());
            }
            if (SDLActivity.singleton == null && SIPActivity.singleton == null) {
                break;
            }
            WebSocketState webSocketState = (WebSocketState) SDLActivity.webSocketClient.mnz(360522, new Object[0]);
            if (webSocketState == WebSocketState.OPEN) {
            } else if (webSocketState == WebSocketState.CLOSED) {
                i++;
                if (i > 3) {
                    break;
                } else {
                    doConnect();
                }
            }
            try {
                Thread.sleep(1000L);
            } catch (Exception e2) {
                Log.e("WebSocket", e2.toString());
            }
        }
        SDLActivity.webSocketStarted = false;
        Log.e("WebSocket", "WebSocketThread exit");
        SDLActivity.closeWindow();
        SIPActivity.closeWindow();
    }
}
