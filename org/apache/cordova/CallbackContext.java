package org.apache.cordova;

import org.apache.cordova.PluginResult;
import org.json.JSONArray;
import org.json.JSONObject;
import qe.AbstractC0283bU;
import qe.Bf;
import qe.C0478xe;
import qe.LX;
import qe.Lq;
import qe.QS;
import qe.Xe;
import qe.Xr;
import qe.ZK;
import qe.qd;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class CallbackContext {
    private static final String LOG_TAG;
    private String callbackId;
    private int changingThreads;
    public boolean finished;
    private CordovaWebView webView;

    static {
        int iUU = Xe.UU() ^ 430325184;
        int iUU2 = C0478xe.UU();
        LOG_TAG = QS.PU("f\u0012\u0014\u0005\u000f\u0015~l\b\u0010\u0001\u0002\u0006", (short) (((~iUU) & iUU2) | ((~iUU2) & iUU)));
    }

    public CallbackContext(String str, CordovaWebView cordovaWebView) {
        this.callbackId = str;
        this.webView = cordovaWebView;
    }

    public void error(int i) {
        sendPluginResult(new PluginResult(PluginResult.Status.ERROR, i));
    }

    public void error(String str) {
        sendPluginResult(new PluginResult(PluginResult.Status.ERROR, str));
    }

    public void error(JSONObject jSONObject) {
        sendPluginResult(new PluginResult(PluginResult.Status.ERROR, jSONObject));
    }

    public String getCallbackId() {
        return this.callbackId;
    }

    public boolean isChangingThreads() {
        return this.changingThreads > 0;
    }

    public boolean isFinished() {
        return this.finished;
    }

    public void sendPluginResult(PluginResult pluginResult) {
        String strXU = Lq.xU("Y\\^r\u001cD0\u0011C.Y>=\u0003TD~0:Tj5\u001d-n4RN:\u0018\u007f\\+\u0014=(YB\u001e]\u0007ZvJ", (short) (ZK.UU() ^ 1206));
        synchronized (this) {
            if (!this.finished) {
                this.finished = !pluginResult.getKeepCallback();
                this.webView.sendPluginResult(pluginResult, this.callbackId);
                return;
            }
            int iUU = Bf.UU();
            String strPU = LX.pU("bTa<K\u0015Dh-V\"S|", (short) ((iUU | (-13389)) & ((~iUU) | (~(-13389)))), (short) (Bf.UU() ^ (-11979)));
            StringBuilder sbAppend = new StringBuilder(strXU).append(this.callbackId);
            int iUU2 = qd.UU();
            short s = (short) (((~(-6651)) & iUU2) | ((~iUU2) & (-6651)));
            int[] iArr = new int["v@Tcf^g\u0014lWj2\u0019".length()];
            Xr xr = new Xr("v@Tcf^g\u0014lWj2\u0019");
            int i = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                short s2 = s;
                int i2 = i;
                while (i2 != 0) {
                    int i3 = s2 ^ i2;
                    i2 = (s2 & i2) << 1;
                    s2 = i3 == true ? 1 : 0;
                }
                iArr[i] = abstractC0283bUUU.kj(iBj - s2);
                i++;
            }
            LOG.w(strPU, sbAppend.append(new String(iArr, 0, i)).append(pluginResult.getMessage()).toString());
        }
    }

    public void success() {
        sendPluginResult(new PluginResult(PluginResult.Status.OK));
    }

    public void success(int i) {
        sendPluginResult(new PluginResult(PluginResult.Status.OK, i));
    }

    public void success(String str) {
        sendPluginResult(new PluginResult(PluginResult.Status.OK, str));
    }

    public void success(JSONArray jSONArray) {
        sendPluginResult(new PluginResult(PluginResult.Status.OK, jSONArray));
    }

    public void success(JSONObject jSONObject) {
        sendPluginResult(new PluginResult(PluginResult.Status.OK, jSONObject));
    }

    public void success(byte[] bArr) {
        sendPluginResult(new PluginResult(PluginResult.Status.OK, bArr));
    }
}
