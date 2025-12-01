package com.ws.WebSocketClient;

import qe.Xe;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class WebSocketException extends Exception {
    private static final long serialVersionUID = 1;
    public final WebSocketError mError;

    public WebSocketException(WebSocketError webSocketError) {
        this.mError = webSocketError;
    }

    public WebSocketException(WebSocketError webSocketError, String str) {
        super(str);
        this.mError = webSocketError;
    }

    public WebSocketException(WebSocketError webSocketError, String str, Throwable th) {
        super(str, th);
        this.mError = webSocketError;
    }

    public WebSocketException(WebSocketError webSocketError, Throwable th) {
        super(th);
        this.mError = webSocketError;
    }

    private Object ocz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                return this.mError;
            default:
                return null;
        }
    }

    public WebSocketError getError() {
        return (WebSocketError) ocz(128751, new Object[0]);
    }

    public Object mnz(int i, Object... objArr) {
        return ocz(i, objArr);
    }
}
