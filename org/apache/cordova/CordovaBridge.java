package org.apache.cordova;

import java.security.SecureRandom;
import org.json.JSONArray;
import org.json.JSONException;
import qe.AbstractC0283bU;
import qe.C0290cX;
import qe.C0333iU;
import qe.C0368kv;
import qe.C0388nq;
import qe.C0470xS;
import qe.C0478xe;
import qe.C0495yd;
import qe.C0520zr;
import qe.GZ;
import qe.KK;
import qe.LK;
import qe.LX;
import qe.QS;
import qe.XW;
import qe.Xe;
import qe.Xr;
import qe.ZK;
import qe.qd;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class CordovaBridge {
    private static final String LOG_TAG;
    public volatile int expectedBridgeSecret = -1;
    public NativeToJsMessageQueue jsMessageQueue;
    private PluginManager pluginManager;

    static {
        int iUU = C0478xe.UU() ^ 239399164;
        int iUU2 = ZK.UU();
        LOG_TAG = C0520zr.VU("W,m\u0003\u0015w:rp\u0007,\u00054", (short) (((~iUU) & iUU2) | ((~iUU2) & iUU)));
    }

    public CordovaBridge(PluginManager pluginManager, NativeToJsMessageQueue nativeToJsMessageQueue) {
        this.pluginManager = pluginManager;
        this.jsMessageQueue = nativeToJsMessageQueue;
    }

    private boolean verifySecret(String str, int i) throws IllegalAccessException {
        boolean z = this.jsMessageQueue.activeBridgeMode != null;
        int iUU = KK.UU();
        short s = (short) (((~(-13123)) & iUU) | ((~iUU) & (-13123)));
        int[] iArr = new int["\u000f:<-7='\u00076,&(%".length()];
        Xr xr = new Xr("\u000f:<-7='\u00076,&(%");
        int i2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i3 = s + i2;
            iArr[i2] = abstractC0283bUUU.kj((i3 & iBj) + (i3 | iBj));
            i2++;
        }
        String str2 = new String(iArr, 0, i2);
        if (z) {
            if (this.expectedBridgeSecret >= 0 && i == this.expectedBridgeSecret) {
                return true;
            }
            int iUU2 = Xe.UU();
            LOG.e(str2, C0470xS.kU("q#\u001b\u0017\u001b\u001aU\u0018\u001b\u001c\u001f./\\\u001f34&/38d=0<1iB><<6oD76F:JvLHE@J\t}OOTULFQ_\u0007N[YX\fZO[YT[bih\u0016Zg]_)\u001cAgracnlrl&l\u0001nm35-p\u0002yuyx5", (short) ((iUU2 | (-1804)) & ((~iUU2) | (~(-1804))))));
            clearBridgeSecret();
            throw new IllegalAccessException();
        }
        if (i == -1) {
            StringBuilder sbAppend = new StringBuilder().append(str);
            int iUU3 = KK.UU();
            short s2 = (short) ((iUU3 | (-8099)) & ((~iUU3) | (~(-8099))));
            int[] iArr2 = new int["+mjts&regg!bddln`\u001a[j`Z\\Y\u0013iRc\u000fS[MMVNL\u0015".length()];
            Xr xr2 = new Xr("+mjts&regg!bddln`\u001a[j`Z\\Y\u0013iRc\u000fS[MMVNL\u0015");
            int i4 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                iArr2[i4] = abstractC0283bUUU2.kj(s2 + s2 + i4 + abstractC0283bUUU2.bj(iHm2));
                int i5 = 1;
                while (i5 != 0) {
                    int i6 = i4 ^ i5;
                    i5 = (i4 & i5) << 1;
                    i4 = i6;
                }
            }
            LOG.d(str2, sbAppend.append(new String(iArr2, 0, i4)).toString());
            return false;
        }
        int iUU4 = Xe.UU();
        short s3 = (short) ((iUU4 | (-1113)) & ((~iUU4) | (~(-1113))));
        int[] iArr3 = new int["_|\u0007\u0007\r\u0003\u000b\u0003.".length()];
        Xr xr3 = new Xr("_|\u0007\u0007\r\u0003\u000b\u0003.");
        short s4 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            iArr3[s4] = abstractC0283bUUU3.kj((s3 ^ s4) + abstractC0283bUUU3.bj(iHm3));
            int i7 = 1;
            while (i7 != 0) {
                int i8 = s4 ^ i7;
                i7 = (s4 & i7) << 1;
                s4 = i8 == true ? 1 : 0;
            }
        }
        StringBuilder sbAppend2 = new StringBuilder(new String(iArr3, 0, s4)).append(str);
        int iUU5 = Xe.UU();
        short s5 = (short) (((~(-2083)) & iUU5) | ((~iUU5) & (-2083)));
        int iUU6 = Xe.UU();
        LOG.d(str2, sbAppend2.append(C0290cX.uU("\\\"-)&W'(\u001a*\u001c!&#N\u001e\u000e\u0013\u0010I\u0015\u0017\b\nR", s5, (short) ((iUU6 | (-9549)) & ((~iUU6) | (~(-9549)))))).toString());
        return false;
    }

    public void clearBridgeSecret() {
        this.expectedBridgeSecret = -1;
    }

    int generateBridgeSecret() {
        this.expectedBridgeSecret = new SecureRandom().nextInt(Integer.MAX_VALUE);
        return this.expectedBridgeSecret;
    }

    public boolean isSecretEstablished() {
        return this.expectedBridgeSecret != -1;
    }

    public String jsExec(int i, String str, String str2, String str3, String str4) throws JSONException, IllegalAccessException {
        String strPopAndEncode;
        int iUU = GZ.UU();
        short s = (short) ((iUU | 7216) & ((~iUU) | (~7216)));
        int iUU2 = GZ.UU();
        if (!verifySecret(C0388nq.GU("\u001f1\u001d\u001a]]", s, (short) (((~3397) & iUU2) | ((~iUU2) & 3397))), i)) {
            return null;
        }
        if (str4 == null) {
            int iUU3 = qd.UU();
            return C0470xS.bU("-<d\\]\u0012Tf\\kd]gnn*", (short) ((iUU3 | (-6593)) & ((~iUU3) | (~(-6593)))));
        }
        this.jsMessageQueue.setPaused(true);
        try {
            CordovaResourceApi.jsThread = Thread.currentThread();
            this.pluginManager.exec(str, str2, str3, str4);
            strPopAndEncode = this.jsMessageQueue.popAndEncode(false);
        } catch (Throwable th) {
            try {
                th.printStackTrace();
                strPopAndEncode = "";
            } finally {
                this.jsMessageQueue.setPaused(false);
            }
        }
        return strPopAndEncode;
    }

    public String jsRetrieveJsMessages(int i, boolean z) throws IllegalAccessException {
        int iUU = GZ.UU();
        if (verifySecret(XW.jU("u\u0014 -\u0007mEL{MI\u0006)\u0006\u001a\u000b/p3\u0014", (short) ((iUU | 30351) & ((~iUU) | (~30351))), (short) (GZ.UU() ^ 14649)), i)) {
            return this.jsMessageQueue.popAndEncode(z);
        }
        return null;
    }

    public void jsSetNativeToJsBridgeMode(int i, int i2) throws IllegalAccessException {
        short sUU = (short) (KK.UU() ^ (-26494));
        int[] iArr = new int["TGS.FZLZ>.F\"P MEUYT=dZX\u001c\u0012".length()];
        Xr xr = new Xr("TGS.FZLZ>.F\"P MEUYT=dZX\u001c\u0012");
        int i3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[i3] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (((~i3) & sUU) | ((~sUU) & i3)));
            int i4 = 1;
            while (i4 != 0) {
                int i5 = i3 ^ i4;
                i4 = (i3 & i4) << 1;
                i3 = i5;
            }
        }
        if (verifySecret(new String(iArr, 0, i3), i)) {
            this.jsMessageQueue.setBridgeMode(i2);
        }
    }

    public String promptOnJsPrompt(String str, String str2, String str3) throws NumberFormatException {
        if (str3 != null && str3.startsWith(LK.qU("\u0012[C|", (short) (KK.UU() ^ (-19054)), (short) (KK.UU() ^ (-20126))))) {
            try {
                JSONArray jSONArray = new JSONArray(str3.substring(4));
                String strJsExec = jsExec(jSONArray.getInt(0), jSONArray.getString(1), jSONArray.getString(2), jSONArray.getString(3), str2);
                return strJsExec == null ? "" : strJsExec;
            } catch (IllegalAccessException e) {
                e.printStackTrace();
                return "";
            } catch (JSONException e2) {
                e2.printStackTrace();
                return "";
            }
        }
        if (str3 != null) {
            int iUU = C0333iU.UU();
            if (str3.startsWith(C0368kv.BU("faqaevnjnmhwzprH", (short) ((iUU | 16010) & ((~iUU) | (~16010))), (short) (C0333iU.UU() ^ 31745)))) {
                try {
                    jsSetNativeToJsBridgeMode(Integer.parseInt(str3.substring(16)), Integer.parseInt(str2));
                } catch (IllegalAccessException e3) {
                    e3.printStackTrace();
                } catch (NumberFormatException e4) {
                    e4.printStackTrace();
                }
                return "";
            }
        }
        if (str3 != null) {
            int iUU2 = KK.UU();
            if (str3.startsWith(QS.PU("~w\u0006s\u0004\u0002}|I", (short) (((~(-24146)) & iUU2) | ((~iUU2) & (-24146)))))) {
                int i = Integer.parseInt(str3.substring(9));
                int iUU3 = GZ.UU();
                short s = (short) (((~27397) & iUU3) | ((~iUU3) & 27397));
                int[] iArr = new int["\u000e".length()];
                Xr xr = new Xr("\u000e");
                int i2 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    short s2 = C0495yd.UU[i2 % C0495yd.UU.length];
                    int i3 = (s & s) + (s | s) + i2;
                    iArr[i2] = abstractC0283bUUU.kj((((~i3) & s2) | ((~s2) & i3)) + iBj);
                    i2 = (i2 & 1) + (i2 | 1);
                }
                try {
                    String strJsRetrieveJsMessages = jsRetrieveJsMessages(i, new String(iArr, 0, i2).equals(str2));
                    return strJsRetrieveJsMessages == null ? "" : strJsRetrieveJsMessages;
                } catch (IllegalAccessException e5) {
                    e5.printStackTrace();
                    return "";
                }
            }
        }
        if (str3 == null) {
            return null;
        }
        short sUU = (short) (C0478xe.UU() ^ (-26820));
        int iUU4 = C0478xe.UU();
        if (!str3.startsWith(LX.pU("HT3\bLMD\u000fU", sUU, (short) (((~(-21011)) & iUU4) | ((~iUU4) & (-21011)))))) {
            return null;
        }
        if (this.pluginManager.shouldAllowBridgeAccess(str)) {
            this.jsMessageQueue.setBridgeMode(Integer.parseInt(str3.substring(9)));
            this.expectedBridgeSecret = new SecureRandom().nextInt(Integer.MAX_VALUE);
            return "" + this.expectedBridgeSecret;
        }
        int iUU5 = GZ.UU();
        String str4 = C0470xS.UU("`[k[flht!edpqkk(o|zy-\u0001t\u0004\u0006\u0005|w\n{{8\t\r\u0005\u0004\u0007\rY@", (short) (((~1749) & iUU5) | ((~iUU5) & 1749))) + str;
        int iUU6 = GZ.UU();
        short s3 = (short) (((~21796) & iUU6) | ((~iUU6) & 21796));
        short sUU2 = (short) (GZ.UU() ^ 2895);
        int[] iArr2 = new int["i\u0017\u001b\u000e\u001a\"\u000eo!\u0019\u0015\u0019\u0018".length()];
        Xr xr2 = new Xr("i\u0017\u001b\u000e\u001a\"\u000eo!\u0019\u0015\u0019\u0018");
        int i4 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2) - ((s3 & i4) + (s3 | i4));
            int i5 = sUU2;
            while (i5 != 0) {
                int i6 = iBj2 ^ i5;
                i5 = (iBj2 & i5) << 1;
                iBj2 = i6;
            }
            iArr2[i4] = abstractC0283bUUU2.kj(iBj2);
            i4++;
        }
        LOG.e(new String(iArr2, 0, i4), str4);
        return "";
    }

    public void reset() {
        NativeToJsMessageQueue nativeToJsMessageQueue = this.jsMessageQueue;
        synchronized (nativeToJsMessageQueue) {
            nativeToJsMessageQueue.queue.clear();
            nativeToJsMessageQueue.setBridgeMode(-1);
        }
        clearBridgeSecret();
    }
}
