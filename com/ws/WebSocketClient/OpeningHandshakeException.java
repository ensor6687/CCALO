package com.ws.WebSocketClient;

import java.util.List;
import java.util.Map;
import qe.C0503yx;
import qe.Xe;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class OpeningHandshakeException extends WebSocketException {
    private static final long serialVersionUID = 1;
    public final byte[] mBody;
    public final Map<String, List<String>> mHeaders;
    public final C0503yx mStatusLine;

    public OpeningHandshakeException(WebSocketError webSocketError, String str, C0503yx c0503yx, Map<String, List<String>> map) {
        this(webSocketError, str, c0503yx, map, null);
    }

    public OpeningHandshakeException(WebSocketError webSocketError, String str, C0503yx c0503yx, Map<String, List<String>> map, byte[] bArr) {
        super(webSocketError, str);
        this.mStatusLine = c0503yx;
        this.mHeaders = map;
        this.mBody = bArr;
    }

    private Object Dcz(int i, Object... objArr) {
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 2:
                return this.mBody;
            case 3:
                return this.mHeaders;
            case 4:
                return this.mStatusLine;
            default:
                return super.mnz(iUU, objArr);
        }
    }

    public byte[] getBody() {
        return (byte[]) Dcz(46352, new Object[0]);
    }

    public Map<String, List<String>> getHeaders() {
        return (Map) Dcz(41203, new Object[0]);
    }

    public C0503yx getStatusLine() {
        return (C0503yx) Dcz(10304, new Object[0]);
    }

    @Override // com.ws.WebSocketClient.WebSocketException
    public Object mnz(int i, Object... objArr) {
        return Dcz(i, objArr);
    }
}
