package org.apache.cordova;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Pair;
import androidx.appcompat.app.AppCompatActivity;
import androidx.exifinterface.media.ExifInterface;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.apache.cordova.PluginResult;
import org.json.JSONException;
import org.json.JSONObject;
import qe.AbstractC0283bU;
import qe.Bf;
import qe.C0290cX;
import qe.C0300eb;
import qe.C0333iU;
import qe.C0470xS;
import qe.C0478xe;
import qe.C0495yd;
import qe.GZ;
import qe.KK;
import qe.LK;
import qe.TL;
import qe.XW;
import qe.Xe;
import qe.Xr;
import qe.ZK;
import qe.qd;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class CordovaInterfaceImpl implements CordovaInterface {
    private static final String TAG;
    protected AppCompatActivity activity;
    public CordovaPlugin activityResultCallback;
    protected int activityResultRequestCode;
    public boolean activityWasDestroyed;
    public String initCallbackService;
    public CallbackMap permissionResultCallbacks;
    public PluginManager pluginManager;
    public Bundle savedPluginState;
    public ActivityResultHolder savedResult;
    protected ExecutorService threadPool;

    public static class ActivityResultHolder {
        public Intent intent;
        public int requestCode;
        public int resultCode;

        public ActivityResultHolder(int i, int i2, Intent intent) {
            this.requestCode = i;
            this.resultCode = i2;
            this.intent = intent;
        }
    }

    static {
        int iUU = KK.UU();
        short sUU = (short) (C0333iU.UU() ^ (((~377000137) & iUU) | ((~iUU) & 377000137)));
        int[] iArr = new int["\u0014\u0010d2]\u0012\rD5ZIx<1\u000b*c\u0006Ph".length()];
        Xr xr = new Xr("\u0014\u0010d2]\u0012\rD5ZIx<1\u000b*c\u0006Ph");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i2 = (sUU & sUU) + (sUU | sUU);
            int i3 = C0495yd.UU[i % C0495yd.UU.length] ^ ((i2 & i) + (i2 | i));
            while (iBj != 0) {
                int i4 = i3 ^ iBj;
                iBj = (i3 & iBj) << 1;
                i3 = i4;
            }
            iArr[i] = abstractC0283bUUU.kj(i3);
            i = (i & 1) + (i | 1);
        }
        TAG = new String(iArr, 0, i);
    }

    public CordovaInterfaceImpl(AppCompatActivity appCompatActivity) {
        this(appCompatActivity, Executors.newCachedThreadPool());
    }

    public CordovaInterfaceImpl(AppCompatActivity appCompatActivity, ExecutorService executorService) {
        this.activityWasDestroyed = false;
        this.activity = appCompatActivity;
        this.threadPool = executorService;
        this.permissionResultCallbacks = new CallbackMap();
    }

    @Override // org.apache.cordova.CordovaInterface
    public AppCompatActivity getActivity() {
        return this.activity;
    }

    @Override // org.apache.cordova.CordovaInterface
    public Context getContext() {
        return this.activity;
    }

    @Override // org.apache.cordova.CordovaInterface
    public ExecutorService getThreadPool() {
        return this.threadPool;
    }

    @Override // org.apache.cordova.CordovaInterface
    public boolean hasPermission(String str) {
        return this.activity.checkSelfPermission(str) == 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v54, types: [int] */
    public boolean onActivityResult(int i, int i2, Intent intent) {
        String strJU;
        CordovaPlugin plugin = this.activityResultCallback;
        if (plugin == null && this.initCallbackService != null) {
            this.savedResult = new ActivityResultHolder(i, i2, intent);
            PluginManager pluginManager = this.pluginManager;
            if (pluginManager != null && (plugin = pluginManager.getPlugin(this.initCallbackService)) != null) {
                plugin.onRestoreStateForActivityResult(this.savedPluginState.getBundle(plugin.getServiceName()), new ResumeCallback(plugin.getServiceName(), this.pluginManager));
            }
        }
        this.activityResultCallback = null;
        int iUU = qd.UU();
        short s = (short) (((~(-4714)) & iUU) | ((~iUU) & (-4714)));
        short sUU = (short) (qd.UU() ^ (-30043));
        int[] iArr = new int["\u0014\u00140EX\u000550|+>Nt\u0003\u0011\u000fn}*>".length()];
        Xr xr = new Xr("\u0014\u00140EX\u000550|+>Nt\u0003\u0011\u000fn}*>");
        int i3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s2 = C0495yd.UU[i3 % C0495yd.UU.length];
            int i4 = i3 * sUU;
            int i5 = s;
            while (i5 != 0) {
                int i6 = i4 ^ i5;
                i5 = (i4 & i5) << 1;
                i4 = i6;
            }
            iArr[i3] = abstractC0283bUUU.kj(iBj - (((~i4) & s2) | ((~s2) & i4)));
            i3++;
        }
        String str = new String(iArr, 0, i3);
        if (plugin != null) {
            int iUU2 = GZ.UU();
            short s3 = (short) (((~16373) & iUU2) | ((~iUU2) & 16373));
            int[] iArr2 = new int[">Q[RX^X\u0012TWi_mams\u001bnbqtlu\"ws%vs}psy".length()];
            Xr xr2 = new Xr(">Q[RX^X\u0012TWi_mams\u001bnbqtlu\"ws%vs}psy");
            short s4 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                iArr2[s4] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - ((s3 & s4) + (s3 | s4)));
                s4 = (s4 & 1) + (s4 | 1);
            }
            LOG.d(str, new String(iArr2, 0, s4));
            this.initCallbackService = null;
            this.savedResult = null;
            plugin.onActivityResult(i, i2, intent);
            return true;
        }
        if (this.savedResult != null) {
            int iUU3 = KK.UU();
            short s5 = (short) ((iUU3 | (-10915)) & ((~iUU3) | (~(-10915))));
            short sUU2 = (short) (KK.UU() ^ (-8972));
            int[] iArr3 = new int["*\u0005q\u0002/".length()];
            Xr xr3 = new Xr("*\u0005q\u0002/");
            int i7 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                int iBj2 = abstractC0283bUUU3.bj(iHm3);
                short s6 = s5;
                int i8 = i7;
                while (i8 != 0) {
                    int i9 = s6 ^ i8;
                    i8 = (s6 & i8) << 1;
                    s6 = i9 == true ? 1 : 0;
                }
                int i10 = iBj2 - s6;
                int i11 = sUU2;
                while (i11 != 0) {
                    int i12 = i10 ^ i11;
                    i11 = (i10 & i11) << 1;
                    i10 = i12;
                }
                iArr3[i7] = abstractC0283bUUU3.kj(i10);
                i7++;
            }
            strJU = new String(iArr3, 0, i7);
        } else {
            int iUU4 = KK.UU();
            short s7 = (short) (((~(-7631)) & iUU4) | ((~iUU4) & (-7631)));
            int iUU5 = KK.UU();
            strJU = TL.JU(ExifInterface.LATITUDE_SOUTH, s7, (short) (((~(-8329)) & iUU5) | ((~iUU5) & (-8329))));
        }
        short sUU3 = (short) (Xe.UU() ^ (-4751));
        int[] iArr4 = new int["e@uC\u0003RqyL{t\"idO\u0012GN\u0003~6t\u0014\n=\u000emG\n[y'\u0011~f%\u0013\"xJZm\u0015k&\u001e@k\u0019GPz$^\u0017tO^\u000e\f\u00126P\u001b*\u000f".length()];
        Xr xr4 = new Xr("e@uC\u0003RqyL{t\"idO\u0012GN\u0003~6t\u0014\n=\u000emG\n[y'\u0011~f%\u0013\"xJZm\u0015k&\u001e@k\u0019GPz$^\u0017tO^\u000e\f\u00126P\u001b*\u000f");
        int i13 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            int iBj3 = abstractC0283bUUU4.bj(iHm4);
            short s8 = C0495yd.UU[i13 % C0495yd.UU.length];
            int i14 = sUU3 + i13;
            iArr4[i13] = abstractC0283bUUU4.kj(iBj3 - ((s8 | i14) & ((~s8) | (~i14))));
            i13++;
        }
        LOG.w(str, new String(iArr4, 0, i13).concat(strJU));
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v36, types: [int] */
    public void onCordovaInit(PluginManager pluginManager) throws JSONException {
        this.pluginManager = pluginManager;
        ActivityResultHolder activityResultHolder = this.savedResult;
        if (activityResultHolder != null) {
            onActivityResult(activityResultHolder.requestCode, this.savedResult.resultCode, this.savedResult.intent);
            return;
        }
        if (this.activityWasDestroyed) {
            this.activityWasDestroyed = false;
            if (pluginManager != null) {
                int iUU = ZK.UU();
                short s = (short) ((iUU | 17502) & ((~iUU) | (~17502)));
                int[] iArr = new int["u!#\u0015o\u001c\u0011\u001e\u001a\u0013\r".length()];
                Xr xr = new Xr("u!#\u0015o\u001c\u0011\u001e\u001a\u0013\r");
                short s2 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    int i = s + s2;
                    while (iBj != 0) {
                        int i2 = i ^ iBj;
                        iBj = (i & iBj) << 1;
                        i = i2;
                    }
                    iArr[s2] = abstractC0283bUUU.kj(i);
                    s2 = (s2 & 1) + (s2 | 1);
                }
                CoreAndroid coreAndroid = (CoreAndroid) pluginManager.getPlugin(new String(iArr, 0, s2));
                if (coreAndroid != null) {
                    JSONObject jSONObject = new JSONObject();
                    int iUU2 = ZK.UU();
                    short s3 = (short) ((iUU2 | 1445) & ((~iUU2) | (~1445)));
                    int[] iArr2 = new int["\u001c\u001d-!&$".length()];
                    Xr xr2 = new Xr("\u001c\u001d-!&$");
                    int i3 = 0;
                    while (xr2.zm()) {
                        int iHm2 = xr2.hm();
                        AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                        int iBj2 = abstractC0283bUUU2.bj(iHm2);
                        short s4 = s3;
                        int i4 = s3;
                        while (i4 != 0) {
                            int i5 = s4 ^ i4;
                            i4 = (s4 & i4) << 1;
                            s4 = i5 == true ? 1 : 0;
                        }
                        int i6 = i3;
                        while (i6 != 0) {
                            int i7 = s4 ^ i6;
                            i6 = (s4 & i6) << 1;
                            s4 = i7 == true ? 1 : 0;
                        }
                        iArr2[i3] = abstractC0283bUUU2.kj(s4 + iBj2);
                        int i8 = 1;
                        while (i8 != 0) {
                            int i9 = i3 ^ i8;
                            i8 = (i3 & i8) << 1;
                            i3 = i9;
                        }
                    }
                    try {
                        jSONObject.put(new String(iArr2, 0, i3), C0300eb.QU("\u0013\u0005\u0016\u0017\u0012\t", (short) (qd.UU() ^ (-4221))));
                    } catch (JSONException e) {
                        int iUU3 = Bf.UU();
                        short s5 = (short) ((iUU3 | (-12822)) & ((~iUU3) | (~(-12822))));
                        int iUU4 = Bf.UU();
                        LOG.e(C0290cX.uU("p\u001c\u001e\u000f\u0019\u001f\to\u0014\u0019\t\u0015\b\u0002\u0003\u0004f\n\f\u0007", s5, (short) (((~(-23090)) & iUU4) | ((~iUU4) & (-23090)))), C0470xS.kU("_{\u0005\t\u0003\u0003?\u0015\u0011B\u0007\u0017\u000b\b\u001c\u000eI\u0010\"\u0012\u001c#O\u001e\u0017&'\u0016\u001d\u001c", (short) (KK.UU() ^ (-20399))), e);
                    }
                    coreAndroid.sendResumeEvent(new PluginResult(PluginResult.Status.OK, jSONObject));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [int] */
    @Override // org.apache.cordova.CordovaInterface
    public Object onMessage(String str, Object obj) {
        int iUU = C0478xe.UU();
        short s = (short) ((iUU | (-27222)) & ((~iUU) | (~(-27222))));
        short sUU = (short) (C0478xe.UU() ^ (-4818));
        int[] iArr = new int["\u000f!\u0011\u001b".length()];
        Xr xr = new Xr("\u000f!\u0011\u001b");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = s + s2 + abstractC0283bUUU.bj(iHm);
            int i = sUU;
            while (i != 0) {
                int i2 = iBj ^ i;
                i = (iBj & i) << 1;
                iBj = i2;
            }
            iArr[s2] = abstractC0283bUUU.kj(iBj);
            s2 = (s2 & 1) + (s2 | 1);
        }
        if (!new String(iArr, 0, s2).equals(str)) {
            return null;
        }
        this.activity.finish();
        return null;
    }

    public void onRequestPermissionResult(int i, String[] strArr, int[] iArr) throws JSONException {
        Pair<CordovaPlugin, Integer> pair;
        CallbackMap callbackMap = this.permissionResultCallbacks;
        synchronized (callbackMap) {
            pair = callbackMap.callbacks.get(i);
            callbackMap.callbacks.remove(i);
        }
        if (pair != null) {
            ((CordovaPlugin) pair.first).onRequestPermissionResult(((Integer) pair.second).intValue(), strArr, iArr);
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        Bundle bundleOnSaveInstanceState;
        CordovaPlugin cordovaPlugin = this.activityResultCallback;
        if (cordovaPlugin != null) {
            String serviceName = cordovaPlugin.getServiceName();
            int iUU = KK.UU();
            short s = (short) (((~(-1130)) & iUU) | ((~iUU) & (-1130)));
            int[] iArr = new int["JIUVMMPYBUch\\WZ".length()];
            Xr xr = new Xr("JIUVMMPYBUch\\WZ");
            short s2 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                short s3 = s;
                int i = s;
                while (i != 0) {
                    int i2 = s3 ^ i;
                    i = (s3 & i) << 1;
                    s3 = i2 == true ? 1 : 0;
                }
                iArr[s2] = abstractC0283bUUU.kj(iBj - ((s3 & s2) + (s3 | s2)));
                int i3 = 1;
                while (i3 != 0) {
                    int i4 = s2 ^ i3;
                    i3 = (s2 & i3) << 1;
                    s2 = i4 == true ? 1 : 0;
                }
            }
            bundle.putString(new String(iArr, 0, s2), serviceName);
        }
        PluginManager pluginManager = this.pluginManager;
        if (pluginManager != null) {
            String strJU = XW.jU("\u0001>P3>^", (short) (qd.UU() ^ (-23172)), (short) (qd.UU() ^ (-41)));
            Bundle bundle2 = new Bundle();
            synchronized (pluginManager.pluginMap) {
                for (CordovaPlugin cordovaPlugin2 : pluginManager.pluginMap.values()) {
                    if (cordovaPlugin2 != null && (bundleOnSaveInstanceState = cordovaPlugin2.onSaveInstanceState()) != null) {
                        bundle2.putBundle(cordovaPlugin2.getServiceName(), bundleOnSaveInstanceState);
                    }
                }
            }
            bundle.putBundle(strJU, bundle2);
        }
    }

    @Override // org.apache.cordova.CordovaInterface
    public void requestPermission(CordovaPlugin cordovaPlugin, int i, String str) {
        requestPermissions(cordovaPlugin, i, new String[]{str});
    }

    @Override // org.apache.cordova.CordovaInterface
    public void requestPermissions(CordovaPlugin cordovaPlugin, int i, String[] strArr) {
        int i2;
        CallbackMap callbackMap = this.permissionResultCallbacks;
        synchronized (callbackMap) {
            i2 = callbackMap.currentCallbackId;
            callbackMap.currentCallbackId = (i2 & 1) + (1 | i2);
            callbackMap.callbacks.put(i2, new Pair<>(cordovaPlugin, Integer.valueOf(i)));
        }
        getActivity().requestPermissions(strArr, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [int] */
    public void restoreInstanceState(Bundle bundle) {
        int iUU = KK.UU();
        short s = (short) (((~(-14545)) & iUU) | ((~iUU) & (-14545)));
        int[] iArr = new int["vs}|qopwn\u007f\f\u000f\u0001yz".length()];
        Xr xr = new Xr("vs}|qopwn\u007f\f\u000f\u0001yz");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s2] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (s ^ s2));
            s2 = (s2 & 1) + (s2 | 1);
        }
        this.initCallbackService = bundle.getString(new String(iArr, 0, s2));
        int iUU2 = C0333iU.UU();
        short s3 = (short) (((~25943) & iUU2) | ((~iUU2) & 25943));
        int iUU3 = C0333iU.UU();
        this.savedPluginState = bundle.getBundle(LK.qU("R\u001c<)AW", s3, (short) ((iUU3 | 10690) & ((~iUU3) | (~10690)))));
        this.activityWasDestroyed = true;
    }

    @Override // org.apache.cordova.CordovaInterface
    public void setActivityResultCallback(CordovaPlugin cordovaPlugin) {
        CordovaPlugin cordovaPlugin2 = this.activityResultCallback;
        if (cordovaPlugin2 != null) {
            cordovaPlugin2.onActivityResult(this.activityResultRequestCode, 0, null);
        }
        this.activityResultCallback = cordovaPlugin;
    }

    public void setActivityResultRequestCode(int i) {
        this.activityResultRequestCode = i;
    }

    @Override // org.apache.cordova.CordovaInterface
    public void startActivityForResult(CordovaPlugin cordovaPlugin, Intent intent, int i) {
        setActivityResultCallback(cordovaPlugin);
        try {
            this.activity.startActivityForResult(intent, i);
        } catch (RuntimeException e) {
            this.activityResultCallback = null;
            throw e;
        }
    }
}
