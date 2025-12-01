package org.apache.cordova;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import org.apache.cordova.PluginResult;
import qe.AbstractC0283bU;
import qe.Bf;
import qe.C0290cX;
import qe.C0333iU;
import qe.C0368kv;
import qe.C0470xS;
import qe.C0478xe;
import qe.C0495yd;
import qe.C0520zr;
import qe.KK;
import qe.Lq;
import qe.ServiceConnectionC0361kT;
import qe.TL;
import qe.Xe;
import qe.Xr;
import qe.ZK;
import qe.qd;
import qe.uq;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class NativeToJsMessageQueue {
    private static int COMBINED_RESPONSE_CUTOFF = 16777216;
    static final boolean DISABLE_EXEC_CHAINING = false;
    private static final boolean FORCE_ENCODE_USING_EVAL = false;
    private static final String LOG_TAG;
    public BridgeMode activeBridgeMode;
    private boolean paused;
    public final LinkedList<JsMessage> queue = new LinkedList<>();
    private ArrayList<BridgeMode> bridgeModes = new ArrayList<>();

    public static abstract class BridgeMode {
        public void notifyOfFlush(NativeToJsMessageQueue nativeToJsMessageQueue, boolean z) {
        }

        public abstract void onNativeToJsMessageAvailable(NativeToJsMessageQueue nativeToJsMessageQueue);

        public void reset() {
        }
    }

    public static class EvalBridgeMode extends BridgeMode {

        /* renamed from: cordova, reason: collision with root package name */
        private final CordovaInterface f223cordova;
        public final CordovaWebViewEngine engine;

        public EvalBridgeMode(CordovaWebViewEngine cordovaWebViewEngine, CordovaInterface cordovaInterface) {
            this.engine = cordovaWebViewEngine;
            this.f223cordova = cordovaInterface;
        }

        @Override // org.apache.cordova.NativeToJsMessageQueue.BridgeMode
        public void onNativeToJsMessageAvailable(final NativeToJsMessageQueue nativeToJsMessageQueue) {
            this.f223cordova.getActivity().runOnUiThread(new Runnable() { // from class: org.apache.cordova.NativeToJsMessageQueue.EvalBridgeMode.1
                @Override // java.lang.Runnable
                public void run() {
                    String strPopAndEncodeAsJs = nativeToJsMessageQueue.popAndEncodeAsJs();
                    if (strPopAndEncodeAsJs != null) {
                        EvalBridgeMode.this.engine.evaluateJavascript(strPopAndEncodeAsJs, null);
                    }
                }
            });
        }
    }

    public static class JsMessage {
        final String jsPayloadOrCallbackId;
        final PluginResult pluginResult;

        JsMessage(String str) {
            str.getClass();
            this.jsPayloadOrCallbackId = str;
            this.pluginResult = null;
        }

        JsMessage(PluginResult pluginResult, String str) {
            if (str == null || pluginResult == null) {
                throw null;
            }
            this.jsPayloadOrCallbackId = str;
            this.pluginResult = pluginResult;
        }

        static int calculateEncodedLengthHelper(PluginResult pluginResult) {
            int i = 1;
            switch (pluginResult.getMessageType()) {
                case 1:
                    int length = pluginResult.getStrMessage().length();
                    return (length & 1) + (length | 1);
                case 2:
                default:
                    return pluginResult.getMessage().length();
                case 3:
                    return pluginResult.getMessage().length() + 1;
                case 4:
                case 5:
                    return 1;
                case 6:
                    return pluginResult.getMessage().length() + 1;
                case 7:
                    int length2 = pluginResult.getMessage().length();
                    while (i != 0) {
                        int i2 = length2 ^ i;
                        i = (length2 & i) << 1;
                        length2 = i2;
                    }
                    return length2;
                case 8:
                    int i3 = 1;
                    for (int i4 = 0; i4 < pluginResult.getMultipartMessagesSize(); i4 = (i4 & 1) + (i4 | 1)) {
                        int iCalculateEncodedLengthHelper = calculateEncodedLengthHelper(pluginResult.getMultipartMessage(i4));
                        int length3 = String.valueOf(iCalculateEncodedLengthHelper).length() + 1;
                        i3 += (length3 & iCalculateEncodedLengthHelper) + (length3 | iCalculateEncodedLengthHelper);
                    }
                    return i3;
            }
        }

        static void encodeAsMessageHelper(StringBuilder sb, PluginResult pluginResult) {
            switch (pluginResult.getMessageType()) {
                case 1:
                    sb.append('s');
                    sb.append(pluginResult.getStrMessage());
                    break;
                case 2:
                default:
                    sb.append(pluginResult.getMessage());
                    break;
                case 3:
                    sb.append('n').append(pluginResult.getMessage());
                    break;
                case 4:
                    sb.append(pluginResult.getMessage().charAt(0));
                    break;
                case 5:
                    sb.append('N');
                    break;
                case 6:
                    sb.append('A');
                    sb.append(pluginResult.getMessage());
                    break;
                case 7:
                    sb.append('S');
                    sb.append(pluginResult.getMessage());
                    break;
                case 8:
                    sb.append('M');
                    for (int i = 0; i < pluginResult.getMultipartMessagesSize(); i++) {
                        PluginResult multipartMessage = pluginResult.getMultipartMessage(i);
                        sb.append(String.valueOf(calculateEncodedLengthHelper(multipartMessage)));
                        sb.append(' ');
                        encodeAsMessageHelper(sb, multipartMessage);
                    }
                    break;
            }
        }

        void buildJsMessage(StringBuilder sb) {
            int messageType = this.pluginResult.getMessageType();
            if (messageType == 5) {
                int iUU = qd.UU();
                short s = (short) ((iUU | (-18723)) & ((~iUU) | (~(-18723))));
                int iUU2 = qd.UU();
                short s2 = (short) (((~(-467)) & iUU2) | ((~iUU2) & (-467)));
                int[] iArr = new int["bxBU".length()];
                Xr xr = new Xr("bxBU");
                int i = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    int i2 = i * s2;
                    iArr[i] = abstractC0283bUUU.kj(iBj - (((~s) & i2) | ((~i2) & s)));
                    i++;
                }
                sb.append(new String(iArr, 0, i));
                return;
            }
            short sUU = (short) (Xe.UU() ^ (-17906));
            int iUU3 = Xe.UU();
            short s3 = (short) ((iUU3 | (-45)) & ((~iUU3) | (~(-45))));
            int[] iArr2 = new int["89".length()];
            Xr xr2 = new Xr("89");
            int i3 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                short s4 = sUU;
                int i4 = i3;
                while (i4 != 0) {
                    int i5 = s4 ^ i4;
                    i4 = (s4 & i4) << 1;
                    s4 = i5 == true ? 1 : 0;
                }
                iArr2[i3] = abstractC0283bUUU2.kj(s4 + iBj2 + s3);
                i3++;
            }
            String str = new String(iArr2, 0, i3);
            if (messageType == 6) {
                int iUU4 = C0478xe.UU();
                short s5 = (short) (((~(-20124)) & iUU4) | ((~iUU4) & (-20124)));
                int[] iArr3 = new int["7BD5GM7\u0003N@KNIQC\u0005\u000bFQSLV\\F\u001bMK\\U%\"\u0014\\`& x)(\u00165|/\u001f&$0dj".length()];
                Xr xr3 = new Xr("7BD5GM7\u0003N@KNIQC\u0005\u000bFQSLV\\F\u001bMK\\U%\"\u0014\\`& x)(\u00165|/\u001f&$0dj");
                int i6 = 0;
                while (xr3.zm()) {
                    int iHm3 = xr3.hm();
                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                    iArr3[i6] = abstractC0283bUUU3.kj(abstractC0283bUUU3.bj(iHm3) - (((~i6) & s5) | ((~s5) & i6)));
                    i6 = (i6 & 1) + (i6 | 1);
                }
                sb.append(new String(iArr3, 0, i6)).append(this.pluginResult.getMessage()).append(str);
                return;
            }
            if (messageType != 7) {
                if (messageType != 8) {
                    sb.append(this.pluginResult.getMessage());
                    return;
                }
                int multipartMessagesSize = this.pluginResult.getMultipartMessagesSize();
                for (int i7 = 0; i7 < multipartMessagesSize; i7++) {
                    new JsMessage(this.pluginResult.getMultipartMessage(i7), this.jsPayloadOrCallbackId).buildJsMessage(sb);
                    if (i7 < (-1) + multipartMessagesSize) {
                        int iUU5 = C0478xe.UU();
                        sb.append(C0470xS.bU("7", (short) ((iUU5 | (-10589)) & ((~iUU5) | (~(-10589))))));
                    }
                }
                return;
            }
            int iUU6 = KK.UU();
            short s6 = (short) (((~(-9272)) & iUU6) | ((~iUU6) & (-9272)));
            short sUU2 = (short) (KK.UU() ^ (-9579));
            int[] iArr4 = new int["7+>i>f".length()];
            Xr xr4 = new Xr("7+>i>f");
            short s7 = 0;
            while (xr4.zm()) {
                int iHm4 = xr4.hm();
                AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                int iBj3 = abstractC0283bUUU4.bj(iHm4);
                short s8 = C0495yd.UU[s7 % C0495yd.UU.length];
                int i8 = s6 + s6;
                int i9 = s7 * sUU2;
                int i10 = (i8 & i9) + (i8 | i9);
                iArr4[s7] = abstractC0283bUUU4.kj(((s8 | i10) & ((~s8) | (~i10))) + iBj3);
                int i11 = 1;
                while (i11 != 0) {
                    int i12 = s7 ^ i11;
                    i11 = (s7 & i11) << 1;
                    s7 = i12 == true ? 1 : 0;
                }
            }
            sb.append(new String(iArr4, 0, s7)).append(this.pluginResult.getMessage()).append(str);
        }

        public int calculateEncodedLength() {
            PluginResult pluginResult = this.pluginResult;
            if (pluginResult == null) {
                int length = this.jsPayloadOrCallbackId.length();
                int i = 1;
                while (i != 0) {
                    int i2 = length ^ i;
                    i = (length & i) << 1;
                    length = i2;
                }
                return length;
            }
            int length2 = String.valueOf(pluginResult.getStatus()).length();
            int i3 = (length2 & 3) + (length2 | 3);
            int length3 = this.jsPayloadOrCallbackId.length();
            int i4 = (i3 & length3) + (i3 | length3) + 1;
            int iCalculateEncodedLengthHelper = calculateEncodedLengthHelper(this.pluginResult);
            while (iCalculateEncodedLengthHelper != 0) {
                int i5 = i4 ^ iCalculateEncodedLengthHelper;
                iCalculateEncodedLengthHelper = (i4 & iCalculateEncodedLengthHelper) << 1;
                i4 = i5;
            }
            return i4;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v48, types: [int] */
        /* JADX WARN: Type inference failed for: r0v56, types: [int] */
        void encodeAsJsMessage(StringBuilder sb) {
            PluginResult pluginResult = this.pluginResult;
            if (pluginResult == null) {
                sb.append(this.jsPayloadOrCallbackId);
                return;
            }
            int status = pluginResult.getStatus();
            boolean z = status == PluginResult.Status.OK.ordinal() || status == PluginResult.Status.NO_RESULT.ordinal();
            int iUU = C0333iU.UU();
            StringBuilder sbAppend = sb.append(C0368kv.BU("\u001e+/\".6\"o&%12)),5\u0011><;\u001d1E;I9||", (short) ((iUU | 1712) & ((~iUU) | (~1712))), (short) (C0333iU.UU() ^ 20929))).append(this.jsPayloadOrCallbackId);
            int iUU2 = C0478xe.UU();
            short s = (short) ((iUU2 | (-18234)) & ((~iUU2) | (~(-18234))));
            int[] iArr = new int["ko".length()];
            Xr xr = new Xr("ko");
            int i = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                iArr[i] = abstractC0283bUUU.kj(s + s + s + i + abstractC0283bUUU.bj(iHm));
                i++;
            }
            StringBuilder sbAppend2 = sbAppend.append(new String(iArr, 0, i)).append(z);
            int iUU3 = Bf.UU();
            StringBuilder sbAppend3 = sbAppend2.append(Lq.xU("^", (short) ((iUU3 | (-13968)) & ((~iUU3) | (~(-13968)))))).append(status);
            int iUU4 = qd.UU();
            short s2 = (short) ((iUU4 | (-31273)) & ((~iUU4) | (~(-31273))));
            int iUU5 = qd.UU();
            short s3 = (short) (((~(-25981)) & iUU5) | ((~iUU5) & (-25981)));
            int[] iArr2 = new int["\f\u0017".length()];
            Xr xr2 = new Xr("\f\u0017");
            short s4 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj = abstractC0283bUUU2.bj(iHm2);
                short s5 = C0495yd.UU[s4 % C0495yd.UU.length];
                int i2 = s4 * s3;
                int i3 = s2;
                while (i3 != 0) {
                    int i4 = i2 ^ i3;
                    i3 = (i2 & i3) << 1;
                    i2 = i4;
                }
                iArr2[s4] = abstractC0283bUUU2.kj(iBj - ((s5 | i2) & ((~s5) | (~i2))));
                s4 = (s4 & 1) + (s4 | 1);
            }
            sbAppend3.append(new String(iArr2, 0, s4));
            buildJsMessage(sb);
            int iUU6 = C0333iU.UU();
            short s6 = (short) (((~24417) & iUU6) | ((~iUU6) & 24417));
            int[] iArr3 = new int["=\r".length()];
            Xr xr3 = new Xr("=\r");
            short s7 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                iArr3[s7] = abstractC0283bUUU3.kj(abstractC0283bUUU3.bj(iHm3) - (s6 + s7));
                s7 = (s7 & 1) + (s7 | 1);
            }
            StringBuilder sbAppend4 = sb.append(new String(iArr3, 0, s7)).append(this.pluginResult.getKeepCallback());
            short sUU = (short) (KK.UU() ^ (-21771));
            int iUU7 = KK.UU();
            sbAppend4.append(ServiceConnectionC0361kT.XU("\u0018+", sUU, (short) (((~(-3728)) & iUU7) | ((~iUU7) & (-3728)))));
        }

        public void encodeAsMessage(StringBuilder sb) {
            PluginResult pluginResult = this.pluginResult;
            if (pluginResult == null) {
                sb.append('J').append(this.jsPayloadOrCallbackId);
                return;
            }
            int status = pluginResult.getStatus();
            sb.append(((status == PluginResult.Status.NO_RESULT.ordinal()) || (status == PluginResult.Status.OK.ordinal())) ? 'S' : 'F').append(this.pluginResult.getKeepCallback() ? '1' : '0').append(status).append(' ').append(this.jsPayloadOrCallbackId).append(' ');
            encodeAsMessageHelper(sb, this.pluginResult);
        }
    }

    public static class LoadUrlBridgeMode extends BridgeMode {

        /* renamed from: cordova, reason: collision with root package name */
        private final CordovaInterface f224cordova;
        public final CordovaWebViewEngine engine;

        public LoadUrlBridgeMode(CordovaWebViewEngine cordovaWebViewEngine, CordovaInterface cordovaInterface) {
            this.engine = cordovaWebViewEngine;
            this.f224cordova = cordovaInterface;
        }

        @Override // org.apache.cordova.NativeToJsMessageQueue.BridgeMode
        public void onNativeToJsMessageAvailable(final NativeToJsMessageQueue nativeToJsMessageQueue) {
            this.f224cordova.getActivity().runOnUiThread(new Runnable() { // from class: org.apache.cordova.NativeToJsMessageQueue.LoadUrlBridgeMode.1
                @Override // java.lang.Runnable
                public void run() {
                    String strPopAndEncodeAsJs = nativeToJsMessageQueue.popAndEncodeAsJs();
                    if (strPopAndEncodeAsJs != null) {
                        CordovaWebViewEngine cordovaWebViewEngine = LoadUrlBridgeMode.this.engine;
                        short sUU = (short) (C0333iU.UU() ^ 9759);
                        int iUU = C0333iU.UU();
                        cordovaWebViewEngine.loadUrl(TL.JU("S|;0l.'hY\u000f\u001f", sUU, (short) (((~25035) & iUU) | ((~iUU) & 25035))) + strPopAndEncodeAsJs, false);
                    }
                }
            });
        }
    }

    public static class NoOpBridgeMode extends BridgeMode {
        @Override // org.apache.cordova.NativeToJsMessageQueue.BridgeMode
        public void onNativeToJsMessageAvailable(NativeToJsMessageQueue nativeToJsMessageQueue) {
        }
    }

    public static class OnlineEventsBridgeMode extends BridgeMode {
        private final OnlineEventsBridgeModeDelegate delegate;
        private boolean ignoreNextFlush;
        public boolean online;

        public interface OnlineEventsBridgeModeDelegate {
            void runOnUiThread(Runnable runnable);

            void setNetworkAvailable(boolean z);
        }

        public OnlineEventsBridgeMode(OnlineEventsBridgeModeDelegate onlineEventsBridgeModeDelegate) {
            this.delegate = onlineEventsBridgeModeDelegate;
        }

        @Override // org.apache.cordova.NativeToJsMessageQueue.BridgeMode
        public void notifyOfFlush(NativeToJsMessageQueue nativeToJsMessageQueue, boolean z) {
            if (!z || this.ignoreNextFlush) {
                return;
            }
            this.online = !this.online;
        }

        @Override // org.apache.cordova.NativeToJsMessageQueue.BridgeMode
        public void onNativeToJsMessageAvailable(final NativeToJsMessageQueue nativeToJsMessageQueue) {
            this.delegate.runOnUiThread(new Runnable() { // from class: org.apache.cordova.NativeToJsMessageQueue.OnlineEventsBridgeMode.2
                @Override // java.lang.Runnable
                public void run() {
                    if (nativeToJsMessageQueue.queue.isEmpty()) {
                        return;
                    }
                    OnlineEventsBridgeMode.this.ignoreNextFlush = false;
                    OnlineEventsBridgeMode.this.delegate.setNetworkAvailable(OnlineEventsBridgeMode.this.online);
                }
            });
        }

        @Override // org.apache.cordova.NativeToJsMessageQueue.BridgeMode
        public void reset() {
            this.delegate.runOnUiThread(new Runnable() { // from class: org.apache.cordova.NativeToJsMessageQueue.OnlineEventsBridgeMode.1
                @Override // java.lang.Runnable
                public void run() {
                    OnlineEventsBridgeMode.this.online = false;
                    OnlineEventsBridgeMode.this.ignoreNextFlush = true;
                    OnlineEventsBridgeMode.this.delegate.setNetworkAvailable(true);
                }
            });
        }
    }

    static {
        int iUU = C0333iU.UU();
        LOG_TAG = C0520zr.VU("\u0003[% {NZv\u0016/Wg-\u001d", (short) (((~18644) & iUU) | ((~iUU) & 18644)));
    }

    private int calculatePackedMessageLength(JsMessage jsMessage) {
        int iCalculateEncodedLength = jsMessage.calculateEncodedLength();
        int length = String.valueOf(iCalculateEncodedLength).length();
        while (iCalculateEncodedLength != 0) {
            int i = length ^ iCalculateEncodedLength;
            iCalculateEncodedLength = (length & iCalculateEncodedLength) << 1;
            length = i;
        }
        return (length & 1) + (length | 1);
    }

    private void enqueueMessage(JsMessage jsMessage) {
        synchronized (this) {
            if (this.activeBridgeMode != null) {
                this.queue.add(jsMessage);
                if (!this.paused) {
                    this.activeBridgeMode.onNativeToJsMessageAvailable(this);
                }
                return;
            }
            String strGU = ServiceConnectionC0361kT.gU("g\u0010h\u007f\r\fx}ze\tw\u0007u", (short) (ZK.UU() ^ 25312));
            int iUU = KK.UU();
            short s = (short) (((~(-10826)) & iUU) | ((~iUU) & (-10826)));
            int[] iArr = new int["%RNNMEIAx&8J>J8~\u000f\u001a\"m:1>=*/,e)9(a5/^\"&/\u001c\u001c%\u001d\u001bU\u0017&\u001c\u0016\u0018\u0015".length()];
            Xr xr = new Xr("%RNNMEIAx&8J>J8~\u000f\u001a\"m:1>=*/,e)9(a5/^\"&/\u001c\u001c%\u001d\u001bU\u0017&\u001c\u0016\u0018\u0015");
            int i = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                int i2 = (s & s) + (s | s);
                int i3 = i;
                while (i3 != 0) {
                    int i4 = i2 ^ i3;
                    i3 = (i2 & i3) << 1;
                    i2 = i4;
                }
                iArr[i] = abstractC0283bUUU.kj(i2 + iBj);
                int i5 = 1;
                while (i5 != 0) {
                    int i6 = i ^ i5;
                    i5 = (i & i5) << 1;
                    i = i6;
                }
            }
            LOG.d(strGU, new String(iArr, 0, i));
        }
    }

    private void packMessage(JsMessage jsMessage, StringBuilder sb) {
        sb.append(jsMessage.calculateEncodedLength()).append(' ');
        jsMessage.encodeAsMessage(sb);
    }

    public void addBridgeMode(BridgeMode bridgeMode) {
        this.bridgeModes.add(bridgeMode);
    }

    public void addJavaScript(String str) {
        enqueueMessage(new JsMessage(str));
    }

    public void addPluginResult(PluginResult pluginResult, String str) {
        if (str != null) {
            boolean z = pluginResult.getStatus() == PluginResult.Status.NO_RESULT.ordinal();
            boolean keepCallback = pluginResult.getKeepCallback();
            if (z && keepCallback) {
                return;
            }
            enqueueMessage(new JsMessage(pluginResult, str));
            return;
        }
        Throwable th = new Throwable();
        short sUU = (short) (KK.UU() ^ (-17554));
        int[] iArr = new int["\u0012:\u0017.?>/4%\u00107&9(".length()];
        Xr xr = new Xr("\u0012:\u0017.?>/4%\u00107&9(");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[i] = abstractC0283bUUU.kj(((sUU | i) & ((~sUU) | (~i))) + abstractC0283bUUU.bj(iHm));
            i++;
        }
        String str2 = new String(iArr, 0, i);
        int iUU = Bf.UU();
        short s = (short) ((iUU | (-19585)) & ((~iUU) | (~(-19585))));
        int iUU2 = Bf.UU();
        LOG.e(str2, C0290cX.uU("1X\\\u0007VQYJKO\u007fQCPQGNxO@J=sAAp30:9.,-4\u0011+", s, (short) (((~(-4534)) & iUU2) | ((~iUU2) & (-4534)))), th);
    }

    public boolean isBridgeEnabled() {
        return this.activeBridgeMode != null;
    }

    public boolean isEmpty() {
        return this.queue.isEmpty();
    }

    public String popAndEncode(boolean z) {
        int i;
        synchronized (this) {
            BridgeMode bridgeMode = this.activeBridgeMode;
            if (bridgeMode == null) {
                return null;
            }
            bridgeMode.notifyOfFlush(this, z);
            if (this.queue.isEmpty()) {
                return null;
            }
            Iterator<JsMessage> it2 = this.queue.iterator();
            int i2 = 0;
            int i3 = 0;
            while (it2.hasNext()) {
                int iCalculateEncodedLength = it2.next().calculateEncodedLength();
                int length = String.valueOf(iCalculateEncodedLength).length();
                int i4 = (length & iCalculateEncodedLength) + (length | iCalculateEncodedLength);
                int i5 = (i4 & 1) + (i4 | 1);
                if (i2 > 0 && (i = COMBINED_RESPONSE_CUTOFF) > 0) {
                    int i6 = i3;
                    int i7 = i5;
                    while (i7 != 0) {
                        int i8 = i6 ^ i7;
                        i7 = (i6 & i7) << 1;
                        i6 = i8;
                    }
                    if (i6 > i) {
                        break;
                    }
                }
                i3 += i5;
                int i9 = 1;
                while (i9 != 0) {
                    int i10 = i2 ^ i9;
                    i9 = (i2 & i9) << 1;
                    i2 = i10;
                }
            }
            StringBuilder sb = new StringBuilder(i3);
            for (int i11 = 0; i11 < i2; i11 = (i11 & 1) + (i11 | 1)) {
                JsMessage jsMessageRemoveFirst = this.queue.removeFirst();
                sb.append(jsMessageRemoveFirst.calculateEncodedLength()).append(' ');
                jsMessageRemoveFirst.encodeAsMessage(sb);
            }
            if (!this.queue.isEmpty()) {
                sb.append('*');
            }
            return sb.toString();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0088 A[Catch: all -> 0x0136, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0009, B:8:0x000c, B:9:0x0015, B:11:0x001b, B:13:0x0029, B:15:0x0032, B:17:0x0036, B:20:0x003b, B:22:0x0043, B:24:0x004b, B:28:0x0056, B:34:0x0061, B:35:0x0068, B:37:0x006d, B:41:0x007b, B:43:0x0084, B:54:0x0102, B:44:0x0088, B:45:0x00c9, B:47:0x00cf, B:49:0x00ee, B:51:0x00f6, B:57:0x010d, B:59:0x0124, B:60:0x0130, B:61:0x0134), top: B:66:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String popAndEncodeAsJs() {
        /*
            Method dump skipped, instructions count: 313
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.cordova.NativeToJsMessageQueue.popAndEncodeAsJs():java.lang.String");
    }

    public void reset() {
        synchronized (this) {
            this.queue.clear();
            setBridgeMode(-1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v79, types: [int] */
    public void setBridgeMode(int i) {
        String simpleName;
        if (i < -1 || i >= this.bridgeModes.size()) {
            short sUU = (short) (qd.UU() ^ (-18247));
            int iUU = qd.UU();
            short s = (short) (((~(-14639)) & iUU) | ((~iUU) & (-14639)));
            int[] iArr = new int["=gB[jkZa`Mrcte".length()];
            Xr xr = new Xr("=gB[jkZa`Mrcte");
            int i2 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                iArr[i2] = abstractC0283bUUU.kj((abstractC0283bUUU.bj(iHm) - (sUU + i2)) - s);
                i2++;
            }
            String str = new String(iArr, 0, i2);
            int iUU2 = qd.UU();
            short s2 = (short) ((iUU2 | (-1999)) & ((~iUU2) | (~(-1999))));
            int[] iArr2 = new int["t\u0019 \n\u0014\u0010\nDq\u0004\u0016\n\u0016\u0004q\fe\u000e[\u000b\u0001z|y`\u0002uuI.".length()];
            Xr xr2 = new Xr("t\u0019 \n\u0014\u0010\nDq\u0004\u0016\n\u0016\u0004q\fe\u000e[\u000b\u0001z|y`\u0002uuI.");
            int i3 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj = abstractC0283bUUU2.bj(iHm2);
                int i4 = s2 + s2;
                int i5 = (i4 & s2) + (i4 | s2) + i3;
                while (iBj != 0) {
                    int i6 = i5 ^ iBj;
                    iBj = (i5 & iBj) << 1;
                    i5 = i6;
                }
                iArr2[i3] = abstractC0283bUUU2.kj(i5);
                i3 = (i3 & 1) + (i3 | 1);
            }
            LOG.d(str, new String(iArr2, 0, i3) + i);
            return;
        }
        BridgeMode bridgeMode = i < 0 ? null : this.bridgeModes.get(i);
        if (bridgeMode != this.activeBridgeMode) {
            int iUU3 = C0333iU.UU();
            short s3 = (short) (((~17793) & iUU3) | ((~iUU3) & 17793));
            int iUU4 = C0333iU.UU();
            short s4 = (short) (((~14906) & iUU4) | ((~iUU4) & 14906));
            int[] iArr3 = new int["#,ae\u001fT4l\u001f*#\u0018\tH".length()];
            Xr xr3 = new Xr("#,ae\u001fT4l\u001f*#\u0018\tH");
            short s5 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                int iBj2 = abstractC0283bUUU3.bj(iHm3);
                short s6 = C0495yd.UU[s5 % C0495yd.UU.length];
                int i7 = s3 + s3;
                int i8 = s5 * s4;
                int i9 = (i7 & i8) + (i7 | i8);
                int i10 = ((~i9) & s6) | ((~s6) & i9);
                iArr3[s5] = abstractC0283bUUU3.kj((i10 & iBj2) + (i10 | iBj2));
                s5 = (s5 & 1) + (s5 | 1);
            }
            String str2 = new String(iArr3, 0, s5);
            int iUU5 = qd.UU();
            StringBuilder sb = new StringBuilder(uq.vU(":KY\u0004QCUIeS\u001a*5=\tUfZZ\u0014ga\u0011", (short) (((~(-8038)) & iUU5) | ((~iUU5) & (-8038)))));
            if (bridgeMode == null) {
                int iUU6 = C0478xe.UU();
                short s7 = (short) (((~(-2413)) & iUU6) | ((~iUU6) & (-2413)));
                int iUU7 = C0478xe.UU();
                short s8 = (short) ((iUU7 | (-28645)) & ((~iUU7) | (~(-28645))));
                int[] iArr4 = new int["cLX\u001c".length()];
                Xr xr4 = new Xr("cLX\u001c");
                short s9 = 0;
                while (xr4.zm()) {
                    int iHm4 = xr4.hm();
                    AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                    int iBj3 = abstractC0283bUUU4.bj(iHm4);
                    int i11 = s9 * s8;
                    iArr4[s9] = abstractC0283bUUU4.kj(iBj3 - (((~s7) & i11) | ((~i11) & s7)));
                    int i12 = 1;
                    while (i12 != 0) {
                        int i13 = s9 ^ i12;
                        i12 = (s9 & i12) << 1;
                        s9 = i13 == true ? 1 : 0;
                    }
                }
                simpleName = new String(iArr4, 0, s9);
            } else {
                simpleName = bridgeMode.getClass().getSimpleName();
            }
            LOG.d(str2, sb.append(simpleName).toString());
            synchronized (this) {
                this.activeBridgeMode = bridgeMode;
                if (bridgeMode != null) {
                    bridgeMode.reset();
                    if (!this.paused && !this.queue.isEmpty()) {
                        bridgeMode.onNativeToJsMessageAvailable(this);
                    }
                }
            }
        }
    }

    public void setPaused(boolean z) {
        BridgeMode bridgeMode;
        if (this.paused && z) {
            int iUU = Xe.UU();
            short s = (short) ((iUU | (-12060)) & ((~iUU) | (~(-12060))));
            int[] iArr = new int["T&sq)vn.W5Y%dP".length()];
            Xr xr = new Xr("T&sq)vn.W5Y%dP");
            int i = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                short s2 = C0495yd.UU[i % C0495yd.UU.length];
                int i2 = (s & s) + (s | s) + i;
                iArr[i] = abstractC0283bUUU.kj(((s2 | i2) & ((~s2) | (~i2))) + iBj);
                int i3 = 1;
                while (i3 != 0) {
                    int i4 = i ^ i3;
                    i3 = (i & i3) << 1;
                    i = i4;
                }
            }
            String str = new String(iArr, 0, i);
            short sUU = (short) (C0333iU.UU() ^ 5146);
            int iUU2 = C0333iU.UU();
            short s3 = (short) ((iUU2 | 28555) & ((~iUU2) | (~28555)));
            int[] iArr2 = new int["-kG\u007f\fNfDi\u000bD\u0012\u000f\u00128=e\u0003lD+\u0019/\u001b\u0019DnW,E\u00110we".length()];
            Xr xr2 = new Xr("-kG\u007f\fNfDi\u000bD\u0012\u000f\u00128=e\u0003lD+\u0019/\u001b\u0019DnW,E\u00110we");
            int i5 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                iArr2[i5] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - (C0495yd.UU[i5 % C0495yd.UU.length] ^ ((i5 * s3) + sUU)));
                i5++;
            }
            LOG.e(str, new String(iArr2, 0, i5), new Throwable());
        }
        this.paused = z;
        if (z) {
            return;
        }
        synchronized (this) {
            if (!this.queue.isEmpty() && (bridgeMode = this.activeBridgeMode) != null) {
                bridgeMode.onNativeToJsMessageAvailable(this);
            }
        }
    }
}
