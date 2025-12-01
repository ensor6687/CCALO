package org.apache.cordova.devicemotion;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaInterface;
import org.apache.cordova.CordovaPlugin;
import org.apache.cordova.CordovaWebView;
import org.apache.cordova.PluginResult;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import qe.AbstractC0283bU;
import qe.Bf;
import qe.C0300eb;
import qe.C0317gZ;
import qe.C0333iU;
import qe.C0388nq;
import qe.C0470xS;
import qe.C0478xe;
import qe.C0495yd;
import qe.C0520zr;
import qe.KK;
import qe.LK;
import qe.Lq;
import qe.QS;
import qe.ServiceConnectionC0361kT;
import qe.TL;
import qe.Xe;
import qe.Xr;
import qe.ZK;
import qe.qd;
import qe.uq;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class AccelListener extends CordovaPlugin implements SensorEventListener {
    private int delayMicroseconds = 1000000;
    private boolean isRunning = false;
    private CallbackContext jsCallbackContext;
    private Sensor mAccelSensor;
    private SensorManager sensorManager;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v23, types: [int] */
    private void fail(String str) {
        int iUU = qd.UU();
        short s = (short) ((iUU | (-3332)) & ((~iUU) | (~(-3332))));
        int iUU2 = qd.UU();
        LK.qU("\u001f}4VU\u00101Sc\u001dBvclBCi\u0016O+}6]K}", s, (short) ((iUU2 | (-5209)) & ((~iUU2) | (~(-5209)))));
        if (this.jsCallbackContext != null) {
            PluginResult.Status status = PluginResult.Status.ERROR;
            int iUU3 = Bf.UU();
            short s2 = (short) (((~(-17973)) & iUU3) | ((~iUU3) & (-17973)));
            short sUU = (short) (Bf.UU() ^ (-14110));
            int[] iArr = new int["`\u000e\u0012\u0005\u0011\u0019\u0005t\u0012\u001c\u000f\u0012\u0018n\u0011#\u0017\u0012\u0015}!'\u001d$$V\u001d+,*.v]".length()];
            Xr xr = new Xr("`\u000e\u0012\u0005\u0011\u0019\u0005t\u0012\u001c\u000f\u0012\u0018n\u0011#\u0017\u0012\u0015}!'\u001d$$V\u001d+,*.v]");
            short s3 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                iArr[s3] = abstractC0283bUUU.kj((abstractC0283bUUU.bj(iHm) - ((s2 & s3) + (s2 | s3))) - sUU);
                s3 = (s3 & 1) + (s3 | 1);
            }
            PluginResult pluginResult = new PluginResult(status, new String(iArr, 0, s3) + str);
            pluginResult.setKeepCallback(true);
            this.jsCallbackContext.sendPluginResult(pluginResult);
        }
    }

    private boolean registerListener() {
        Sensor sensor = this.mAccelSensor;
        if (sensor == null) {
            int iUU = Xe.UU();
            fail(Lq.xU("IE7U.\u0003\u001d<weX@\u0007\u0018xln3t\u0017R\u0001$", (short) ((iUU | (-9410)) & ((~iUU) | (~(-9410))))));
            return false;
        }
        boolean zRegisterListener = this.sensorManager.registerListener(this, sensor, this.delayMicroseconds);
        if (!zRegisterListener) {
            int iUU2 = qd.UU();
            fail(QS.PU(":Zj\\UV\u0010bS[_Z\\\tZLZZVQGE\u007f@L|AMLHJ\u0005", (short) ((iUU2 | (-11839)) & ((~iUU2) | (~(-11839))))));
        }
        return zRegisterListener;
    }

    private void unregisterListener() {
        if (this.mAccelSensor != null) {
            this.sensorManager.unregisterListener(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v55, types: [int] */
    @Override // org.apache.cordova.CordovaPlugin
    public boolean execute(String str, JSONArray jSONArray, CallbackContext callbackContext) {
        short sUU = (short) (C0333iU.UU() ^ 13053);
        short sUU2 = (short) (C0333iU.UU() ^ 13966);
        int[] iArr = new int["d 6%{pc\u000f\u0003G?:\u001543V".length()];
        Xr xr = new Xr("d 6%{pc\u000f\u0003G?:\u001543V");
        short s = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s2 = C0495yd.UU[s % C0495yd.UU.length];
            int i = s * sUU2;
            int i2 = sUU;
            while (i2 != 0) {
                int i3 = i ^ i2;
                i2 = (i & i2) << 1;
                i = i3;
            }
            iArr[s] = abstractC0283bUUU.kj(iBj - ((s2 | i) & ((~s2) | (~i))));
            s = (s & 1) + (s | 1);
        }
        String str2 = new String(iArr, 0, s);
        try {
            this.jsCallbackContext = callbackContext;
            int iUU = C0478xe.UU();
            short s3 = (short) ((iUU | (-1483)) & ((~iUU) | (~(-1483))));
            int[] iArr2 = new int[" \"\u0010\"%".length()];
            Xr xr2 = new Xr(" \"\u0010\"%");
            short s4 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                iArr2[s4] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - (s3 + s4));
                int i4 = 1;
                while (i4 != 0) {
                    int i5 = s4 ^ i4;
                    i4 = (s4 & i4) << 1;
                    s4 = i5 == true ? 1 : 0;
                }
            }
            if (str.equals(new String(iArr2, 0, s4))) {
                this.delayMicroseconds = jSONArray.getInt(0) * 1000;
                if (this.isRunning) {
                    unregisterListener();
                }
                if (registerListener()) {
                    this.isRunning = true;
                    PluginResult pluginResult = new PluginResult(PluginResult.Status.NO_RESULT, "");
                    pluginResult.setKeepCallback(true);
                    callbackContext.sendPluginResult(pluginResult);
                } else {
                    this.isRunning = false;
                }
                return true;
            }
            int iUU2 = Bf.UU();
            short s5 = (short) ((iUU2 | (-31451)) & ((~iUU2) | (~(-31451))));
            short sUU3 = (short) (Bf.UU() ^ (-12097));
            int[] iArr3 = new int["\u001a\u001c\u0018\u001a".length()];
            Xr xr3 = new Xr("\u001a\u001c\u0018\u001a");
            short s6 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                iArr3[s6] = abstractC0283bUUU3.kj((abstractC0283bUUU3.bj(iHm3) - ((s5 & s6) + (s5 | s6))) + sUU3);
                int i6 = 1;
                while (i6 != 0) {
                    int i7 = s6 ^ i6;
                    i6 = (s6 & i6) << 1;
                    s6 = i7 == true ? 1 : 0;
                }
            }
            if (!str.equals(new String(iArr3, 0, s6))) {
                fail(str2 + str);
                return false;
            }
            unregisterListener();
            this.isRunning = false;
            callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.OK, ""));
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            short sUU4 = (short) (C0478xe.UU() ^ (-19913));
            int iUU3 = C0478xe.UU();
            fail(TL.JU("Jxx\"gmu\u0002\u000b", sUU4, (short) ((iUU3 | (-22686)) & ((~iUU3) | (~(-22686))))) + e.getMessage());
            return false;
        }
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void initialize(CordovaInterface cordovaInterface, CordovaWebView cordovaWebView) {
        super.initialize(cordovaInterface, cordovaWebView);
        SensorManager sensorManager = (SensorManager) cordovaInterface.getActivity().getSystemService(C0520zr.VU("%DK-xV", (short) (C0333iU.UU() ^ 19290)));
        this.sensorManager = sensorManager;
        this.mAccelSensor = sensorManager.getDefaultSensor(1);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void onDestroy() {
        try {
            if (this.isRunning) {
                unregisterListener();
            }
        } catch (Exception e) {
            e.printStackTrace();
            fail(ServiceConnectionC0361kT.gU(" \u001er\u0013  \u001d\u0019\"aF", (short) (Bf.UU() ^ (-6630))) + e.getMessage());
        }
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void onPause(boolean z) {
        try {
            if (this.isRunning) {
                unregisterListener();
            }
        } catch (Exception e) {
            e.printStackTrace();
            fail(C0317gZ.KU("fdEUheV*\u000f", (short) (C0333iU.UU() ^ 6660)) + e.getMessage());
        }
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void onReset() {
        try {
            unregisterListener();
            this.isRunning = false;
        } catch (Exception e) {
            e.printStackTrace();
            int iUU = ZK.UU();
            fail(C0300eb.QU("aaBVaT`'\u001a", (short) ((iUU | 10916) & ((~iUU) | (~10916)))) + e.getMessage());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [int] */
    @Override // org.apache.cordova.CordovaPlugin
    public void onResume(boolean z) {
        try {
            if (this.isRunning) {
                registerListener();
            }
        } catch (Exception e) {
            e.printStackTrace();
            short sUU = (short) (Bf.UU() ^ (-5672));
            short sUU2 = (short) (Bf.UU() ^ (-16170));
            int[] iArr = new int["?= 2?@7.\u0002f".length()];
            Xr xr = new Xr("?= 2?@7.\u0002f");
            short s = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                int i = sUU + s;
                iArr[s] = abstractC0283bUUU.kj(((i & iBj) + (i | iBj)) - sUU2);
                s = (s & 1) + (s | 1);
            }
            fail(new String(iArr, 0, s) + e.getMessage());
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) throws JSONException {
        try {
            if (sensorEvent.sensor.getType() != 1) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            int iUU = KK.UU();
            jSONObject.put(C0470xS.kU("w", (short) ((iUU | (-28373)) & ((~iUU) | (~(-28373))))), sensorEvent.values[0]);
            jSONObject.put(C0388nq.GU("\u0003", (short) (KK.UU() ^ (-12347)), (short) (KK.UU() ^ (-10988))), sensorEvent.values[1]);
            int iUU2 = C0333iU.UU();
            jSONObject.put(C0470xS.bU("{", (short) (((~2092) & iUU2) | ((~iUU2) & 2092))), sensorEvent.values[2]);
            int iUU3 = qd.UU();
            short s = (short) (((~(-29077)) & iUU3) | ((~iUU3) & (-29077)));
            int iUU4 = qd.UU();
            short s2 = (short) (((~(-29814)) & iUU4) | ((~iUU4) & (-29814)));
            int[] iArr = new int["\u007f\u0007O\u0006%gRla".length()];
            Xr xr = new Xr("\u007f\u0007O\u0006%gRla");
            int i = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                short s3 = C0495yd.UU[i % C0495yd.UU.length];
                short s4 = s;
                int i2 = s;
                while (i2 != 0) {
                    int i3 = s4 ^ i2;
                    i2 = (s4 & i2) << 1;
                    s4 = i3 == true ? 1 : 0;
                }
                int i4 = s4 + (i * s2);
                int i5 = (s3 | i4) & ((~s3) | (~i4));
                while (iBj != 0) {
                    int i6 = i5 ^ iBj;
                    iBj = (i5 & iBj) << 1;
                    i5 = i6;
                }
                iArr[i] = abstractC0283bUUU.kj(i5);
                i++;
            }
            jSONObject.put(new String(iArr, 0, i), System.currentTimeMillis());
            PluginResult pluginResult = new PluginResult(PluginResult.Status.OK, jSONObject);
            pluginResult.setKeepCallback(true);
            this.jsCallbackContext.sendPluginResult(pluginResult);
        } catch (Exception e) {
            e.printStackTrace();
            int iUU5 = Xe.UU();
            fail(uq.vU("IG/@LPOQ%IEQMJL!i", (short) ((iUU5 | (-4560)) & ((~iUU5) | (~(-4560))))) + e.getMessage());
        }
    }
}
