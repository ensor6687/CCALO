package qe;

import com.ws.WebSocketClient.WebSocketError;

/* renamed from: qe.zx, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public /* synthetic */ class C0524zx {
    public static final /* synthetic */ int[] UU;

    static {
        int[] iArr = new int[WebSocketError.values().length];
        UU = iArr;
        try {
            iArr[WebSocketError.INSUFFICENT_DATA.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            UU[WebSocketError.INVALID_PAYLOAD_LENGTH.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            UU[WebSocketError.NO_MORE_FRAME.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            UU[WebSocketError.TOO_LONG_PAYLOAD.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            UU[WebSocketError.INSUFFICIENT_MEMORY_FOR_PAYLOAD.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            UU[WebSocketError.NON_ZERO_RESERVED_BITS.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            UU[WebSocketError.UNEXPECTED_RESERVED_BIT.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            UU[WebSocketError.UNKNOWN_OPCODE.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            UU[WebSocketError.FRAME_MASKED.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            UU[WebSocketError.FRAGMENTED_CONTROL_FRAME.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            UU[WebSocketError.UNEXPECTED_CONTINUATION_FRAME.ordinal()] = 11;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            UU[WebSocketError.CONTINUATION_NOT_CLOSED.ordinal()] = 12;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            UU[WebSocketError.TOO_LONG_CONTROL_FRAME_PAYLOAD.ordinal()] = 13;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            UU[WebSocketError.INTERRUPTED_IN_READING.ordinal()] = 14;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            UU[WebSocketError.IO_ERROR_IN_READING.ordinal()] = 15;
        } catch (NoSuchFieldError unused15) {
        }
    }
}
