package com.ws.WebSocketClient;

import qe.AbstractC0283bU;
import qe.Bf;
import qe.C0290cX;
import qe.C0300eb;
import qe.C0317gZ;
import qe.C0333iU;
import qe.C0368kv;
import qe.C0388nq;
import qe.C0470xS;
import qe.C0478xe;
import qe.C0495yd;
import qe.GZ;
import qe.KK;
import qe.LK;
import qe.LX;
import qe.Lq;
import qe.QS;
import qe.ServiceConnectionC0361kT;
import qe.XW;
import qe.Xe;
import qe.Xr;
import qe.ZK;
import qe.qd;
import qe.uq;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class WebSocketError {
    public static final /* synthetic */ WebSocketError[] $VALUES;
    public static final WebSocketError COMPRESSION_ERROR;
    public static final WebSocketError CONTINUATION_NOT_CLOSED;
    public static final WebSocketError DECOMPRESSION_ERROR;
    public static final WebSocketError EXTENSIONS_CONFLICT;
    public static final WebSocketError EXTENSION_PARSE_ERROR;
    public static final WebSocketError FLUSH_ERROR;
    public static final WebSocketError FRAGMENTED_CONTROL_FRAME;
    public static final WebSocketError FRAME_MASKED;
    public static final WebSocketError HOSTNAME_UNVERIFIED;
    public static final WebSocketError HTTP_HEADER_FAILURE;
    public static final WebSocketError INSUFFICENT_DATA;
    public static final WebSocketError INSUFFICIENT_MEMORY_FOR_PAYLOAD;
    public static final WebSocketError INTERRUPTED_IN_READING;
    public static final WebSocketError INVALID_PAYLOAD_LENGTH;
    public static final WebSocketError IO_ERROR_IN_READING;
    public static final WebSocketError IO_ERROR_IN_WRITING;
    public static final WebSocketError MESSAGE_CONSTRUCTION_ERROR;
    public static final WebSocketError NON_ZERO_RESERVED_BITS;
    public static final WebSocketError NOT_IN_CREATED_STATE = new WebSocketError(C0290cX.uU("YY]gPTdGUGBTDB\\OO;M=", (short) (qd.UU() ^ (-23652)), (short) (qd.UU() ^ (-22139))), 0);
    public static final WebSocketError NOT_SWITCHING_PROTOCOLS;
    public static final WebSocketError NO_CONNECTION_HEADER;
    public static final WebSocketError NO_MORE_FRAME;
    public static final WebSocketError NO_SEC_WEBSOCKET_ACCEPT_HEADER;
    public static final WebSocketError NO_UPGRADE_HEADER;
    public static final WebSocketError NO_UPGRADE_IN_CONNECTION_HEADER;
    public static final WebSocketError NO_WEBSOCKET_IN_UPGRADE_HEADER;
    public static final WebSocketError OPENING_HAHDSHAKE_REQUEST_FAILURE;
    public static final WebSocketError OPENING_HANDSHAKE_RESPONSE_FAILURE;
    public static final WebSocketError PERMESSAGE_DEFLATE_INVALID_MAX_WINDOW_BITS;
    public static final WebSocketError PERMESSAGE_DEFLATE_UNSUPPORTED_PARAMETER;
    public static final WebSocketError PROXY_HANDSHAKE_ERROR;
    public static final WebSocketError SOCKET_CONNECT_ERROR;
    public static final WebSocketError SOCKET_INPUT_STREAM_FAILURE;
    public static final WebSocketError SOCKET_OUTPUT_STREAM_FAILURE;
    public static final WebSocketError SOCKET_OVERLAY_ERROR;
    public static final WebSocketError SSL_HANDSHAKE_ERROR;
    public static final WebSocketError STATUS_LINE_BAD_FORMAT;
    public static final WebSocketError STATUS_LINE_EMPTY;
    public static final WebSocketError TEXT_MESSAGE_CONSTRUCTION_ERROR;
    public static final WebSocketError TOO_LONG_CONTROL_FRAME_PAYLOAD;
    public static final WebSocketError TOO_LONG_PAYLOAD;
    public static final WebSocketError UNEXPECTED_CONTINUATION_FRAME;
    public static final WebSocketError UNEXPECTED_ERROR_IN_READING_THREAD;
    public static final WebSocketError UNEXPECTED_ERROR_IN_WRITING_THREAD;
    public static final WebSocketError UNEXPECTED_RESERVED_BIT;
    public static final WebSocketError UNEXPECTED_SEC_WEBSOCKET_ACCEPT_HEADER;
    public static final WebSocketError UNKNOWN_OPCODE;
    public static final WebSocketError UNSUPPORTED_EXTENSION;
    public static final WebSocketError UNSUPPORTED_PROTOCOL;

    private static /* synthetic */ WebSocketError[] $values() {
        return (WebSocketError[]) tcz(25751, new Object[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v313, types: [int] */
    /* JADX WARN: Type inference failed for: r0v339, types: [int] */
    /* JADX WARN: Type inference failed for: r0v365, types: [int] */
    /* JADX WARN: Type inference failed for: r0v390, types: [int] */
    /* JADX WARN: Type inference failed for: r0v400, types: [int] */
    /* JADX WARN: Type inference failed for: r0v428, types: [int] */
    /* JADX WARN: Type inference failed for: r0v432, types: [int] */
    static {
        short sUU = (short) (Xe.UU() ^ (-5077));
        int[] iArr = new int["WTIRM]iTZ]ccodfeYVcv^Zcgqoc".length()];
        Xr xr = new Xr("WTIRM]iTZ]ccodfeYVcv^Zcgqoc");
        short s = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s2 = sUU;
            int i = sUU;
            while (i != 0) {
                int i2 = s2 ^ i;
                i = (s2 & i) << 1;
                s2 = i2 == true ? 1 : 0;
            }
            int i3 = sUU;
            while (i3 != 0) {
                int i4 = s2 ^ i3;
                i3 = (s2 & i3) << 1;
                s2 = i4 == true ? 1 : 0;
            }
            iArr[s] = abstractC0283bUUU.kj(iBj - (s2 + s));
            s = (s & 1) + (s | 1);
        }
        SOCKET_INPUT_STREAM_FAILURE = new WebSocketError(new String(iArr, 0, s), 1);
        int iUU = KK.UU();
        short s3 = (short) ((iUU | (-30720)) & ((~iUU) | (~(-30720))));
        int iUU2 = KK.UU();
        SOCKET_OUTPUT_STREAM_FAILURE = new WebSocketError(C0388nq.GU("\"\u001d\u0010\u0017\u0010\u001e(\u0017\u001c\u001a\u0015\u0019\u0017!\u0014\u0014\u0011\u0003}\t\u001a\u007fy\u0001\u0003\u000b\u0007x", s3, (short) (((~(-30220)) & iUU2) | ((~iUU2) & (-30220)))), 2);
        int iUU3 = C0478xe.UU();
        OPENING_HAHDSHAKE_REQUEST_FAILURE = new WebSocketError(C0470xS.bU("\u0005\u0007|\u0007\u0003\t\u0003\u001c\u0006\u007f\b\u0005\u0015\u000b\u0005\u0010\u000b&\u001a\u000e\u001b \u0011 \".\u0016\u0012\u001b\u001f)'\u001b", (short) (((~(-27977)) & iUU3) | ((~iUU3) & (-27977)))), 3);
        int iUU4 = KK.UU();
        short s4 = (short) (((~(-11400)) & iUU4) | ((~iUU4) & (-11400)));
        int iUU5 = KK.UU();
        OPENING_HANDSHAKE_RESPONSE_FAILURE = new WebSocketError(XW.jU("g\u0004\b5NOezd/lceqJ\u0019b\u000eDR\u0012\u0006&Q\u0005\f\u0001Ok(\byN*", s4, (short) ((iUU5 | (-27842)) & ((~iUU5) | (~(-27842))))), 4);
        short sUU2 = (short) (C0478xe.UU() ^ (-8004));
        int[] iArr2 = new int["[[GYa^iUIMC\\IPRUQ".length()];
        Xr xr2 = new Xr("[[GYa^iUIMC\\IPRUQ");
        short s5 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            iArr2[s5] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - ((sUU2 | s5) & ((~sUU2) | (~s5))));
            s5 = (s5 & 1) + (s5 | 1);
        }
        STATUS_LINE_EMPTY = new WebSocketError(new String(iArr2, 0, s5), 5);
        int iUU6 = qd.UU();
        STATUS_LINE_BAD_FORMAT = new WebSocketError(LK.qU("ou,4|\u007fEyo:9\b49r\u00132\u007f\f<:\u0014", (short) (((~(-348)) & iUU6) | ((~iUU6) & (-348))), (short) (qd.UU() ^ (-10770))), 6);
        short sUU3 = (short) (KK.UU() ^ (-23377));
        int iUU7 = KK.UU();
        NOT_SWITCHING_PROTOCOLS = new WebSocketError(C0368kv.BU("\u001b\u001d#/$)\u001c(\u0018\u001e & 9+.,2.#0.6", sUU3, (short) ((iUU7 | (-20810)) & ((~iUU7) | (~(-20810))))), 7);
        int iUU8 = Xe.UU();
        HTTP_HEADER_FAILURE = new WebSocketError(QS.PU("Ydc^lTPKMMYeKELNVRD", (short) (((~(-30829)) & iUU8) | ((~iUU8) & (-30829)))), 8);
        NO_UPGRADE_HEADER = new WebSocketError(Lq.xU("F\u00186S\u001ei\u0011\u0018a7S\u0016]_fB,", (short) (Bf.UU() ^ (-14319))), 9);
        int iUU9 = Bf.UU();
        NO_WEBSOCKET_IN_UPGRADE_HEADER = new WebSocketError(LX.pU("YR\u001c9jw\u0015\u0015\u00030\u0016'..\u0012yW[trLg\u0007\u001d\u0015oF.\u0019\u0013", (short) (((~(-525)) & iUU9) | ((~iUU9) & (-525))), (short) (Bf.UU() ^ (-4331))), 10);
        int iUU10 = Bf.UU();
        NO_CONNECTION_HEADER = new WebSocketError(C0470xS.UU("LN_DQQRJI[QXXjTROSUc", (short) (((~(-23376)) & iUU10) | ((~iUU10) & (-23376)))), 11);
        short sUU4 = (short) (Bf.UU() ^ (-12698));
        int iUU11 = Bf.UU();
        NO_UPGRADE_IN_CONNECTION_HEADER = new WebSocketError(ServiceConnectionC0361kT.XU("24E<80<,02M8>P5BBC;:LBII[EC@DFT", sUU4, (short) ((iUU11 | (-12008)) & ((~iUU11) | (~(-12008))))), 12);
        int iUU12 = Xe.UU();
        short s6 = (short) (((~(-3367)) & iUU12) | ((~iUU12) & (-3367)));
        int iUU13 = Xe.UU();
        short s7 = (short) (((~(-19758)) & iUU13) | ((~iUU13) & (-19758)));
        int[] iArr3 = new int["dC+\tV.4\b_5#\ttV=%\u001aW4\u001cz_LQ&{QA\u001c\u0001".length()];
        Xr xr3 = new Xr("dC+\tV.4\b_5#\ttV=%\u001aW4\u001cz_LQ&{QA\u001c\u0001");
        short s8 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj2 = abstractC0283bUUU3.bj(iHm3);
            int i5 = s8 * s7;
            int i6 = (i5 | s6) & ((~i5) | (~s6));
            iArr3[s8] = abstractC0283bUUU3.kj((i6 & iBj2) + (i6 | iBj2));
            int i7 = 1;
            while (i7 != 0) {
                int i8 = s8 ^ i7;
                i7 = (s8 & i7) << 1;
                s8 = i8 == true ? 1 : 0;
            }
        }
        NO_SEC_WEBSOCKET_ACCEPT_HEADER = new WebSocketError(new String(iArr3, 0, s8), 13);
        int iUU14 = KK.UU();
        short s9 = (short) (((~(-24641)) & iUU14) | ((~iUU14) & (-24641)));
        int[] iArr4 = new int[")[\u0005/7\baB\u0001?`2QY\n_\u0005\u0018`t&i5DI\u0007f2\u0012\u000bjS(r\u0004T'\u0018".length()];
        Xr xr4 = new Xr(")[\u0005/7\baB\u0001?`2QY\n_\u0005\u0018`t&i5DI\u0007f2\u0012\u000bjS(r\u0004T'\u0018");
        int i9 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            int iBj3 = abstractC0283bUUU4.bj(iHm4);
            short s10 = C0495yd.UU[i9 % C0495yd.UU.length];
            int i10 = s9 + i9;
            iArr4[i9] = abstractC0283bUUU4.kj(iBj3 - ((s10 | i10) & ((~s10) | (~i10))));
            i9++;
        }
        UNEXPECTED_SEC_WEBSOCKET_ACCEPT_HEADER = new WebSocketError(new String(iArr4, 0, i9), 14);
        EXTENSION_PARSE_ERROR = new WebSocketError(ServiceConnectionC0361kT.gU("Pb]MUYNSQaQAQQB[@LKGI", (short) (ZK.UU() ^ 7460)), 15);
        int iUU15 = ZK.UU();
        short s11 = (short) (((~10515) & iUU15) | ((~iUU15) & 10515));
        int[] iArr5 = new int["PHLMGFDFG75O4FA19=275".length()];
        Xr xr5 = new Xr("PHLMGFDFG75O4FA19=275");
        int i11 = 0;
        while (xr5.zm()) {
            int iHm5 = xr5.hm();
            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
            int iBj4 = abstractC0283bUUU5.bj(iHm5);
            int i12 = (s11 & s11) + (s11 | s11);
            int i13 = (i12 & i11) + (i12 | i11);
            iArr5[i11] = abstractC0283bUUU5.kj((i13 & iBj4) + (i13 | iBj4));
            i11 = (i11 & 1) + (i11 | 1);
        }
        UNSUPPORTED_EXTENSION = new WebSocketError(new String(iArr5, 0, i11), 16);
        int iUU16 = Bf.UU();
        short s12 = (short) ((iUU16 | (-8426)) & ((~iUU16) | (~(-8426))));
        int[] iArr6 = new int["`tm_ek^eqw\u0001enncjto}".length()];
        Xr xr6 = new Xr("`tm_ek^eqw\u0001enncjto}");
        short s13 = 0;
        while (xr6.zm()) {
            int iHm6 = xr6.hm();
            AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
            iArr6[s13] = abstractC0283bUUU6.kj((s12 ^ s13) + abstractC0283bUUU6.bj(iHm6));
            s13 = (s13 & 1) + (s13 | 1);
        }
        EXTENSIONS_CONFLICT = new WebSocketError(new String(iArr6, 0, s13), 17);
        short sUU5 = (short) (C0478xe.UU() ^ (-5921));
        short sUU6 = (short) (C0478xe.UU() ^ (-11034));
        int[] iArr7 = new int["'\u001f#$\u001e\u001d\u001b\u001d\u001e\u000e\f&\u0016\u0017\u0013\u0017\u0011\u0004\u000f\u000b".length()];
        Xr xr7 = new Xr("'\u001f#$\u001e\u001d\u001b\u001d\u001e\u000e\f&\u0016\u0017\u0013\u0017\u0011\u0004\u000f\u000b");
        int i14 = 0;
        while (xr7.zm()) {
            int iHm7 = xr7.hm();
            AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
            int iBj5 = abstractC0283bUUU7.bj(iHm7);
            short s14 = sUU5;
            int i15 = i14;
            while (i15 != 0) {
                int i16 = s14 ^ i15;
                i15 = (s14 & i15) << 1;
                s14 = i16 == true ? 1 : 0;
            }
            iArr7[i14] = abstractC0283bUUU7.kj((s14 + iBj5) - sUU6);
            i14++;
        }
        UNSUPPORTED_PROTOCOL = new WebSocketError(new String(iArr7, 0, i14), 18);
        INSUFFICENT_DATA = new WebSocketError(C0470xS.kU("RX^aSTXSV`gsYWkY", (short) (ZK.UU() ^ 7220)), 19);
        int iUU17 = C0333iU.UU();
        short s15 = (short) ((iUU17 | 28081) & ((~iUU17) | (~28081)));
        int iUU18 = C0333iU.UU();
        INVALID_PAYLOAD_LENGTH = new WebSocketError(C0388nq.GU("nrycmic}m]tfhY[uaYaYeX", s15, (short) ((iUU18 | 18063) & ((~iUU18) | (~18063)))), 20);
        int iUU19 = C0333iU.UU();
        TOO_LONG_PAYLOAD = new WebSocketError(C0470xS.bU("\u0005\u0001\u0002\u0013\u0001\u0005\u0005~\u0018\n{\u0015\t\r\u007f\u0004", (short) ((iUU19 | 30078) & ((~iUU19) | (~30078)))), 21);
        int iUU20 = qd.UU();
        short s16 = (short) ((iUU20 | (-27677)) & ((~iUU20) | (~(-27677))));
        short sUU7 = (short) (qd.UU() ^ (-24346));
        int[] iArr8 = new int["Z\u001b\u000e\u0019P;L\t^\u001emyvPbj\u000f_\u00168@U#R0\u001fkl\u0010\b\u0003".length()];
        Xr xr8 = new Xr("Z\u001b\u000e\u0019P;L\t^\u001emyvPbj\u000f_\u00168@U#R0\u001fkl\u0010\b\u0003");
        short s17 = 0;
        while (xr8.zm()) {
            int iHm8 = xr8.hm();
            AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
            int i17 = (s16 & s16) + (s16 | s16);
            int i18 = s17 * sUU7;
            iArr8[s17] = abstractC0283bUUU8.kj((C0495yd.UU[s17 % C0495yd.UU.length] ^ ((i17 & i18) + (i17 | i18))) + abstractC0283bUUU8.bj(iHm8));
            s17 = (s17 & 1) + (s17 | 1);
        }
        INSUFFICIENT_MEMORY_FOR_PAYLOAD = new WebSocketError(new String(iArr8, 0, s17), 22);
        INTERRUPTED_IN_READING = new WebSocketError(uq.vU("\u0019\u001d&\u0016&%+%,\u001c\u001e8%)=/% &*2*", (short) (C0478xe.UU() ^ (-20378))), 23);
        int iUU21 = Bf.UU();
        short s18 = (short) ((iUU21 | (-14144)) & ((~iUU21) | (~(-14144))));
        int iUU22 = Bf.UU();
        IO_ERROR_IN_READING = new WebSocketError(LK.qU("|\u001e2\u001c5\u0019\u001a!*w\u0001\u0016\u0015kkrs\\Y", s18, (short) ((iUU22 | (-6733)) & ((~iUU22) | (~(-6733))))), 24);
        int iUU23 = ZK.UU();
        short s19 = (short) ((iUU23 | 7403) & ((~iUU23) | (~7403)));
        int iUU24 = ZK.UU();
        IO_ERROR_IN_WRITING = new WebSocketError(C0368kv.BU("BIZAOPNR`KQc\\XP\\RXR", s19, (short) ((iUU24 | 23502) & ((~iUU24) | (~23502)))), 25);
        int iUU25 = KK.UU();
        FLUSH_ERROR = new WebSocketError(QS.PU("ot|ym\u0004htsoq", (short) (((~(-27598)) & iUU25) | ((~iUU25) & (-27598)))), 26);
        int iUU26 = qd.UU();
        NON_ZERO_RESERVED_BITS = new WebSocketError(Lq.xU("v'V\u0001n'\u001a`0P?q\u000f\u001cJ\\\t,8)s\u0018", (short) ((iUU26 | (-19223)) & ((~iUU26) | (~(-19223))))), 27);
        int iUU27 = C0478xe.UU();
        short s20 = (short) (((~(-20887)) & iUU27) | ((~iUU27) & (-20887)));
        short sUU8 = (short) (C0478xe.UU() ^ (-1380));
        int[] iArr9 = new int["\u0016yRM\u007f,y\\i5Jp&}h{ggH{\ti2".length()];
        Xr xr9 = new Xr("\u0016yRM\u007f,y\\i5Jp&}h{ggH{\ti2");
        short s21 = 0;
        while (xr9.zm()) {
            int iHm9 = xr9.hm();
            AbstractC0283bU abstractC0283bUUU9 = AbstractC0283bU.UU(iHm9);
            int iBj6 = abstractC0283bUUU9.bj(iHm9);
            short s22 = C0495yd.UU[s21 % C0495yd.UU.length];
            int i19 = s21 * sUU8;
            int i20 = s20;
            while (i20 != 0) {
                int i21 = i19 ^ i20;
                i20 = (i19 & i20) << 1;
                i19 = i21;
            }
            iArr9[s21] = abstractC0283bUUU9.kj(iBj6 - ((s22 | i19) & ((~s22) | (~i19))));
            int i22 = 1;
            while (i22 != 0) {
                int i23 = s21 ^ i22;
                i22 = (s21 & i22) << 1;
                s21 = i23 == true ? 1 : 0;
            }
        }
        UNEXPECTED_RESERVED_BIT = new WebSocketError(new String(iArr9, 0, s21), 28);
        int iUU28 = Xe.UU();
        FRAME_MASKED = new WebSocketError(C0470xS.UU("\u000b\u0018\b\u0015\u000e)\u0018\r \u0019\u0014\u0014", (short) (((~(-7986)) & iUU28) | ((~iUU28) & (-7986)))), 29);
        int iUU29 = ZK.UU();
        short s23 = (short) ((iUU29 | 14779) & ((~iUU29) | (~14779)));
        short sUU9 = (short) (ZK.UU() ^ 26057);
        int[] iArr10 = new int["\u000f\t\u0007\u000b\r\u0016\u000e \u0011\u0013\u0007\u0014\n\f".length()];
        Xr xr10 = new Xr("\u000f\t\u0007\u000b\r\u0016\u000e \u0011\u0013\u0007\u0014\n\f");
        int i24 = 0;
        while (xr10.zm()) {
            int iHm10 = xr10.hm();
            AbstractC0283bU abstractC0283bUUU10 = AbstractC0283bU.UU(iHm10);
            int iBj7 = abstractC0283bUUU10.bj(iHm10);
            short s24 = s23;
            int i25 = i24;
            while (i25 != 0) {
                int i26 = s24 ^ i25;
                i25 = (s24 & i25) << 1;
                s24 = i26 == true ? 1 : 0;
            }
            int i27 = iBj7 - s24;
            int i28 = sUU9;
            while (i28 != 0) {
                int i29 = i27 ^ i28;
                i28 = (i27 & i28) << 1;
                i27 = i29;
            }
            iArr10[i24] = abstractC0283bUUU10.kj(i27);
            int i30 = 1;
            while (i30 != 0) {
                int i31 = i24 ^ i30;
                i30 = (i24 & i30) << 1;
                i24 = i31;
            }
        }
        UNKNOWN_OPCODE = new WebSocketError(new String(iArr10, 0, i24), 30);
        int iUU30 = Xe.UU();
        short s25 = (short) (((~(-10340)) & iUU30) | ((~iUU30) & (-10340)));
        short sUU10 = (short) (Xe.UU() ^ (-19384));
        int[] iArr11 = new int["L5\rmd7)\nkEI\b\u0005fE.\fs_3\u001ey\\A".length()];
        Xr xr11 = new Xr("L5\rmd7)\nkEI\b\u0005fE.\fs_3\u001ey\\A");
        short s26 = 0;
        while (xr11.zm()) {
            int iHm11 = xr11.hm();
            AbstractC0283bU abstractC0283bUUU11 = AbstractC0283bU.UU(iHm11);
            int iBj8 = abstractC0283bUUU11.bj(iHm11);
            int i32 = s26 * sUU10;
            int i33 = (i32 | s25) & ((~i32) | (~s25));
            while (iBj8 != 0) {
                int i34 = i33 ^ iBj8;
                iBj8 = (i33 & iBj8) << 1;
                i33 = i34;
            }
            iArr11[s26] = abstractC0283bUUU11.kj(i33);
            s26 = (s26 & 1) + (s26 | 1);
        }
        FRAGMENTED_CONTROL_FRAME = new WebSocketError(new String(iArr11, 0, s26), 31);
        int iUU31 = GZ.UU();
        short s27 = (short) (((~22508) & iUU31) | ((~iUU31) & 22508));
        int[] iArr12 = new int["wKT\u007fg\u0017pr\u0010/PR+4.A\u001d\u001a^)Z=N_^\u0007T\u000b\u0001".length()];
        Xr xr12 = new Xr("wKT\u007fg\u0017pr\u0010/PR+4.A\u001d\u001a^)Z=N_^\u0007T\u000b\u0001");
        short s28 = 0;
        while (xr12.zm()) {
            int iHm12 = xr12.hm();
            AbstractC0283bU abstractC0283bUUU12 = AbstractC0283bU.UU(iHm12);
            int iBj9 = abstractC0283bUUU12.bj(iHm12);
            short s29 = C0495yd.UU[s28 % C0495yd.UU.length];
            int i35 = (s27 & s28) + (s27 | s28);
            iArr12[s28] = abstractC0283bUUU12.kj(iBj9 - ((s29 | i35) & ((~s29) | (~i35))));
            int i36 = 1;
            while (i36 != 0) {
                int i37 = s28 ^ i36;
                i36 = (s28 & i36) << 1;
                s28 = i37 == true ? 1 : 0;
            }
        }
        UNEXPECTED_CONTINUATION_FRAME = new WebSocketError(new String(iArr12, 0, s28), 32);
        short sUU11 = (short) (ZK.UU() ^ 9344);
        int[] iArr13 = new int["|\b\u0006\u000b~\u0003\ts\u0006y~|\rzz~\tksuxig".length()];
        Xr xr13 = new Xr("|\b\u0006\u000b~\u0003\ts\u0006y~|\rzz~\tksuxig");
        int i38 = 0;
        while (xr13.zm()) {
            int iHm13 = xr13.hm();
            AbstractC0283bU abstractC0283bUUU13 = AbstractC0283bU.UU(iHm13);
            int iBj10 = abstractC0283bUUU13.bj(iHm13);
            short s30 = sUU11;
            int i39 = i38;
            while (i39 != 0) {
                int i40 = s30 ^ i39;
                i39 = (s30 & i39) << 1;
                s30 = i40 == true ? 1 : 0;
            }
            while (iBj10 != 0) {
                int i41 = s30 ^ iBj10;
                iBj10 = (s30 & iBj10) << 1;
                s30 = i41 == true ? 1 : 0;
            }
            iArr13[i38] = abstractC0283bUUU13.kj(s30);
            int i42 = 1;
            while (i42 != 0) {
                int i43 = i38 ^ i42;
                i42 = (i38 & i42) << 1;
                i38 = i43;
            }
        }
        CONTINUATION_NOT_CLOSED = new WebSocketError(new String(iArr13, 0, i38), 33);
        int iUU32 = qd.UU();
        TOO_LONG_CONTROL_FRAME_PAYLOAD = new WebSocketError(C0317gZ.KU("A;:I575-D'2052.*<\"-\u001b&\u001d6&\u0016-\u001f!\u0012\u0014", (short) ((iUU32 | (-29981)) & ((~iUU32) | (~(-29981))))), 34);
        MESSAGE_CONSTRUCTION_ERROR = new WebSocketError(C0300eb.QU("\u001a\u0013\u001e\u001f\n\u0011\f'\u0018%!'%$$\u0013\u0011\u0007\n\n\u0018~\t\n\u0014\u0018", (short) (C0333iU.UU() ^ 21381)), 35);
        int iUU33 = qd.UU();
        short s31 = (short) (((~(-16372)) & iUU33) | ((~iUU33) & (-16372)));
        int iUU34 = qd.UU();
        TEXT_MESSAGE_CONSTRUCTION_ERROR = new WebSocketError(C0290cX.uU("iYkfp]Ta`MROhKVTXXUWDTHMK[@LKGI", s31, (short) ((iUU34 | (-1529)) & ((~iUU34) | (~(-1529))))), 36);
        int iUU35 = C0333iU.UU();
        UNEXPECTED_ERROR_IN_READING_THREAD = new WebSocketError(C0470xS.kU("TNFZSIHZLLhO]^\\`nY_qeYVZ`f`yodoc`d", (short) (((~25960) & iUU35) | ((~iUU35) & 25960))), 37);
        int iUU36 = ZK.UU();
        short s32 = (short) (((~31999) & iUU36) | ((~iUU36) & 31999));
        int iUU37 = ZK.UU();
        UNEXPECTED_ERROR_IN_WRITING_THREAD = new WebSocketError(C0388nq.GU("KC9KB63C31K0<;79E.2B93)3'+#:.!*\u001c\u0017\u0019", s32, (short) ((iUU37 | 20788) & ((~iUU37) | (~20788)))), 38);
        short sUU12 = (short) (ZK.UU() ^ 24603);
        int[] iArr14 = new int["cYgc\\kl[ba|bdfmcwi\u0005{u{~z{{\u007f\u0003tt\u0011\u0003t\u0007v\u0004|\r~\r".length()];
        Xr xr14 = new Xr("cYgc\\kl[ba|bdfmcwi\u0005{u{~z{{\u007f\u0003tt\u0011\u0003t\u0007v\u0004|\r~\r");
        int i44 = 0;
        while (xr14.zm()) {
            int iHm14 = xr14.hm();
            AbstractC0283bU abstractC0283bUUU14 = AbstractC0283bU.UU(iHm14);
            int iBj11 = abstractC0283bUUU14.bj(iHm14);
            short s33 = sUU12;
            int i45 = sUU12;
            while (i45 != 0) {
                int i46 = s33 ^ i45;
                i45 = (s33 & i45) << 1;
                s33 = i46 == true ? 1 : 0;
            }
            iArr14[i44] = abstractC0283bUUU14.kj(iBj11 - ((s33 & i44) + (s33 | i44)));
            i44++;
        }
        PERMESSAGE_DEFLATE_UNSUPPORTED_PARAMETER = new WebSocketError(new String(iArr14, 0, i44), 39);
        int iUU38 = Xe.UU();
        short s34 = (short) ((iUU38 | (-2358)) & ((~iUU38) | (~(-2358))));
        short sUU13 = (short) (Xe.UU() ^ (-22302));
        int[] iArr15 = new int["\u0007F\u001bmoT<nUm\u001c\u0019@czCM,\u0016\fl\u001e@E(\u000bO\u0011\u0015U^uo\u001e2\u0007ygYR]y".length()];
        Xr xr15 = new Xr("\u0007F\u001bmoT<nUm\u001c\u0019@czCM,\u0016\fl\u001e@E(\u000bO\u0011\u0015U^uo\u001e2\u0007ygYR]y");
        short s35 = 0;
        while (xr15.zm()) {
            int iHm15 = xr15.hm();
            AbstractC0283bU abstractC0283bUUU15 = AbstractC0283bU.UU(iHm15);
            int iBj12 = abstractC0283bUUU15.bj(iHm15);
            short s36 = C0495yd.UU[s35 % C0495yd.UU.length];
            int i47 = s34 + s34;
            int i48 = s35 * sUU13;
            int i49 = (i47 & i48) + (i47 | i48);
            int i50 = (s36 | i49) & ((~s36) | (~i49));
            while (iBj12 != 0) {
                int i51 = i50 ^ iBj12;
                iBj12 = (i50 & iBj12) << 1;
                i50 = i51;
            }
            iArr15[s35] = abstractC0283bUUU15.kj(i50);
            s35 = (s35 & 1) + (s35 | 1);
        }
        PERMESSAGE_DEFLATE_INVALID_MAX_WINDOW_BITS = new WebSocketError(new String(iArr15, 0, s35), 40);
        int iUU39 = C0333iU.UU();
        COMPRESSION_ERROR = new WebSocketError(uq.vU("{\t\u0004\b\u0007z\u0006\u0007\n\u0011\r\u001f\u0002\u0010\r\u000bz", (short) ((iUU39 | 5914) & ((~iUU39) | (~5914)))), 41);
        short sUU14 = (short) (GZ.UU() ^ 18210);
        int iUU40 = GZ.UU();
        DECOMPRESSION_ERROR = new WebSocketError(LK.qU("H$u\\>\u001dq@2\rV8\u001a\u0007@(\u000bc9", sUU14, (short) ((iUU40 | 3951) & ((~iUU40) | (~3951)))), 42);
        short sUU15 = (short) (C0478xe.UU() ^ (-12998));
        int iUU41 = C0478xe.UU();
        short s37 = (short) ((iUU41 | (-20324)) & ((~iUU41) | (~(-20324))));
        int[] iArr16 = new int["2/$-(8D)667/.@L3AB@D".length()];
        Xr xr16 = new Xr("2/$-(8D)667/.@L3AB@D");
        int i52 = 0;
        while (xr16.zm()) {
            int iHm16 = xr16.hm();
            AbstractC0283bU abstractC0283bUUU16 = AbstractC0283bU.UU(iHm16);
            int iBj13 = abstractC0283bUUU16.bj(iHm16);
            short s38 = sUU15;
            int i53 = i52;
            while (i53 != 0) {
                int i54 = s38 ^ i53;
                i53 = (s38 & i53) << 1;
                s38 = i54 == true ? 1 : 0;
            }
            iArr16[i52] = abstractC0283bUUU16.kj((iBj13 - s38) - s37);
            i52 = (i52 & 1) + (i52 | 1);
        }
        SOCKET_CONNECT_ERROR = new WebSocketError(new String(iArr16, 0, i52), 43);
        short sUU16 = (short) (GZ.UU() ^ 16608);
        int[] iArr17 = new int["\u000f\u0010\f\u0014\u0014\u0019\u0001x\u0005y\b{s|u\u000fs\u007f~z|".length()];
        Xr xr17 = new Xr("\u000f\u0010\f\u0014\u0014\u0019\u0001x\u0005y\b{s|u\u000fs\u007f~z|");
        int i55 = 0;
        while (xr17.zm()) {
            int iHm17 = xr17.hm();
            AbstractC0283bU abstractC0283bUUU17 = AbstractC0283bU.UU(iHm17);
            int iBj14 = abstractC0283bUUU17.bj(iHm17);
            int i56 = (sUU16 & sUU16) + (sUU16 | sUU16);
            int i57 = (i56 & sUU16) + (i56 | sUU16);
            int i58 = (i57 & i55) + (i57 | i55);
            while (iBj14 != 0) {
                int i59 = i58 ^ iBj14;
                iBj14 = (i58 & iBj14) << 1;
                i58 = i59;
            }
            iArr17[i55] = abstractC0283bUUU17.kj(i58);
            i55 = (i55 & 1) + (i55 | 1);
        }
        PROXY_HANDSHAKE_ERROR = new WebSocketError(new String(iArr17, 0, i55), 44);
        int iUU42 = KK.UU();
        SOCKET_OVERLAY_ERROR = new WebSocketError(Lq.xU("R\u0001#J\u0004`O\u0007M\u007f\u0007#CY[b\u001d;_\u001b", (short) ((iUU42 | (-26692)) & ((~iUU42) | (~(-26692))))), 45);
        short sUU17 = (short) (C0333iU.UU() ^ 2760);
        int iUU43 = C0333iU.UU();
        short s39 = (short) ((iUU43 | 18812) & ((~iUU43) | (~18812)));
        int[] iArr18 = new int["r*e,Au?\u0016M\u0015Ys\r9\u0016\u001b\u0002\r[".length()];
        Xr xr18 = new Xr("r*e,Au?\u0016M\u0015Ys\r9\u0016\u001b\u0002\r[");
        short s40 = 0;
        while (xr18.zm()) {
            int iHm18 = xr18.hm();
            AbstractC0283bU abstractC0283bUUU18 = AbstractC0283bU.UU(iHm18);
            int iBj15 = abstractC0283bUUU18.bj(iHm18);
            short s41 = C0495yd.UU[s40 % C0495yd.UU.length];
            int i60 = (s40 * s39) + sUU17;
            iArr18[s40] = abstractC0283bUUU18.kj(iBj15 - (((~i60) & s41) | ((~s41) & i60)));
            s40 = (s40 & 1) + (s40 | 1);
        }
        SSL_HANDSHAKE_ERROR = new WebSocketError(new String(iArr18, 0, s40), 46);
        short sUU18 = (short) (Xe.UU() ^ (-8494));
        int[] iArr19 = new int["km~mpth\u0004kxhun".length()];
        Xr xr19 = new Xr("km~mpth\u0004kxhun");
        short s42 = 0;
        while (xr19.zm()) {
            int iHm19 = xr19.hm();
            AbstractC0283bU abstractC0283bUUU19 = AbstractC0283bU.UU(iHm19);
            iArr19[s42] = abstractC0283bUUU19.kj(abstractC0283bUUU19.bj(iHm19) - (sUU18 + s42));
            int i61 = 1;
            while (i61 != 0) {
                int i62 = s42 ^ i61;
                i61 = (s42 & i61) << 1;
                s42 = i62 == true ? 1 : 0;
            }
        }
        NO_MORE_FRAME = new WebSocketError(new String(iArr19, 0, s42), 47);
        int iUU44 = KK.UU();
        short s43 = (short) ((iUU44 | (-29687)) & ((~iUU44) | (~(-29687))));
        int iUU45 = KK.UU();
        HOSTNAME_UNVERIFIED = new WebSocketError(ServiceConnectionC0361kT.XU("muz|wkxq\r\u0004}\u0007v\u0005|z~{{", s43, (short) ((iUU45 | (-4331)) & ((~iUU45) | (~(-4331))))), 48);
        $VALUES = $values();
    }

    private WebSocketError(String str, int i) {
    }

    public static Object tcz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                return new WebSocketError[]{NOT_IN_CREATED_STATE, SOCKET_INPUT_STREAM_FAILURE, SOCKET_OUTPUT_STREAM_FAILURE, OPENING_HAHDSHAKE_REQUEST_FAILURE, OPENING_HANDSHAKE_RESPONSE_FAILURE, STATUS_LINE_EMPTY, STATUS_LINE_BAD_FORMAT, NOT_SWITCHING_PROTOCOLS, HTTP_HEADER_FAILURE, NO_UPGRADE_HEADER, NO_WEBSOCKET_IN_UPGRADE_HEADER, NO_CONNECTION_HEADER, NO_UPGRADE_IN_CONNECTION_HEADER, NO_SEC_WEBSOCKET_ACCEPT_HEADER, UNEXPECTED_SEC_WEBSOCKET_ACCEPT_HEADER, EXTENSION_PARSE_ERROR, UNSUPPORTED_EXTENSION, EXTENSIONS_CONFLICT, UNSUPPORTED_PROTOCOL, INSUFFICENT_DATA, INVALID_PAYLOAD_LENGTH, TOO_LONG_PAYLOAD, INSUFFICIENT_MEMORY_FOR_PAYLOAD, INTERRUPTED_IN_READING, IO_ERROR_IN_READING, IO_ERROR_IN_WRITING, FLUSH_ERROR, NON_ZERO_RESERVED_BITS, UNEXPECTED_RESERVED_BIT, FRAME_MASKED, UNKNOWN_OPCODE, FRAGMENTED_CONTROL_FRAME, UNEXPECTED_CONTINUATION_FRAME, CONTINUATION_NOT_CLOSED, TOO_LONG_CONTROL_FRAME_PAYLOAD, MESSAGE_CONSTRUCTION_ERROR, TEXT_MESSAGE_CONSTRUCTION_ERROR, UNEXPECTED_ERROR_IN_READING_THREAD, UNEXPECTED_ERROR_IN_WRITING_THREAD, PERMESSAGE_DEFLATE_UNSUPPORTED_PARAMETER, PERMESSAGE_DEFLATE_INVALID_MAX_WINDOW_BITS, COMPRESSION_ERROR, DECOMPRESSION_ERROR, SOCKET_CONNECT_ERROR, PROXY_HANDSHAKE_ERROR, SOCKET_OVERLAY_ERROR, SSL_HANDSHAKE_ERROR, NO_MORE_FRAME, HOSTNAME_UNVERIFIED};
            case 2:
            case 3:
            default:
                return null;
            case 4:
                return (WebSocketError) Enum.valueOf(WebSocketError.class, (String) objArr[0]);
            case 5:
                return (WebSocketError[]) $VALUES.clone();
        }
    }

    public static WebSocketError valueOf(String str) {
        return (WebSocketError) tcz(293554, str);
    }

    public static WebSocketError[] values() {
        return (WebSocketError[]) tcz(412005, new Object[0]);
    }
}
