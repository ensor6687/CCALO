package qe;

import com.ws.WebSocketClient.WebSocketState;

/* renamed from: qe.Gx, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public /* synthetic */ class C0221Gx {
    public static final /* synthetic */ int[] UU;

    static {
        int[] iArr = new int[WebSocketState.values().length];
        UU = iArr;
        try {
            iArr[WebSocketState.CREATED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            UU[WebSocketState.OPEN.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
