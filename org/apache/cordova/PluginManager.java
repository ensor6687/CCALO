package org.apache.cordova;

import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.os.Debug;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.BiConsumer;
import org.apache.cordova.PluginResult;
import org.json.JSONException;
import qe.AbstractC0283bU;
import qe.Bf;
import qe.C0300eb;
import qe.C0317gZ;
import qe.C0333iU;
import qe.C0388nq;
import qe.C0470xS;
import qe.C0478xe;
import qe.C0495yd;
import qe.GZ;
import qe.KK;
import qe.TL;
import qe.XW;
import qe.Xe;
import qe.Xr;
import qe.ZK;
import qe.qd;
import qe.uq;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class PluginManager {
    private static final int SLOW_EXEC_WARNING_THRESHOLD;
    private static String TAG = "";
    private final CordovaWebView app;
    private final CordovaInterface ctx;
    public boolean isInitialized;
    private CordovaPlugin permissionRequester;
    public final Map<String, CordovaPlugin> pluginMap = Collections.synchronizedMap(new LinkedHashMap());
    public final Map<String, PluginEntry> entryMap = Collections.synchronizedMap(new LinkedHashMap());

    static {
        String str = TAG;
        int iUU = Bf.UU();
        short s = (short) ((iUU | (-7034)) & ((~iUU) | (~(-7034))));
        int[] iArr = new int["\u00172>/48\u001a--\u001f(%5".length()];
        Xr xr = new Xr("\u00172>/48\u001a--\u001f(%5");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[i] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (((~i) & s) | ((~s) & i)));
            int i2 = 1;
            while (i2 != 0) {
                int i3 = i ^ i2;
                i2 = (i & i2) << 1;
                i = i3;
            }
        }
        TAG = new String(iArr, 0, i);
        SLOW_EXEC_WARNING_THRESHOLD = Debug.isDebuggerConnected() ? 60 : 16;
    }

    public PluginManager(CordovaWebView cordovaWebView, CordovaInterface cordovaInterface, Collection<PluginEntry> collection) {
        this.ctx = cordovaInterface;
        this.app = cordovaWebView;
        if (this.isInitialized) {
            onPause(false);
            onDestroy();
            this.pluginMap.clear();
            this.entryMap.clear();
        }
        Iterator<PluginEntry> it2 = collection.iterator();
        while (it2.hasNext()) {
            addService(it2.next());
        }
        if (this.isInitialized) {
            startupPlugins();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private org.apache.cordova.CordovaPlugin instantiatePlugin(java.lang.String r12) {
        /*
            r11 = this;
            r10 = 0
            if (r12 == 0) goto L10
            java.lang.String r0 = ""
            boolean r0 = r0.equals(r12)     // Catch: java.lang.Exception -> L2c
            if (r0 != 0) goto L10
            java.lang.Class r2 = java.lang.Class.forName(r12)     // Catch: java.lang.Exception -> L2c
            goto L11
        L10:
            r2 = r10
        L11:
            if (r2 == 0) goto L15
            r1 = 1
            goto L16
        L15:
            r1 = 0
        L16:
            java.lang.Class<org.apache.cordova.CordovaPlugin> r0 = org.apache.cordova.CordovaPlugin.class
            boolean r0 = r0.isAssignableFrom(r2)     // Catch: java.lang.Exception -> L2c
            int r1 = (-1) - r1
            int r0 = (-1) - r0
            r1 = r1 | r0
            int r0 = (-1) - r1
            if (r0 == 0) goto L9c
            java.lang.Object r0 = r2.newInstance()     // Catch: java.lang.Exception -> L2c
            org.apache.cordova.CordovaPlugin r0 = (org.apache.cordova.CordovaPlugin) r0     // Catch: java.lang.Exception -> L2c
            goto L9b
        L2c:
            r0 = move-exception
            r0.printStackTrace()
            java.io.PrintStream r6 = java.lang.System.out
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r3 = "f]m\u0010\nr\u0006\u00070vw\u0015\u0003[Eq71{b"
            r2 = -3655(0xfffffffffffff1b9, float:NaN)
            int r0 = qe.qd.UU()
            int r1 = ~r2
            r1 = r1 & r0
            int r0 = ~r0
            r0 = r0 & r2
            r1 = r1 | r0
            short r0 = (short) r1
            java.lang.String r0 = qe.C0520zr.VU(r3, r0)
            r4.<init>(r0)
            java.lang.StringBuilder r8 = r4.append(r12)
            java.lang.String r2 = "M"
            r1 = -44
            int r0 = qe.Xe.UU()
            r0 = r0 ^ r1
            short r9 = (short) r0
            int r0 = r2.length()
            int[] r7 = new int[r0]
            qe.Xr r5 = new qe.Xr
            r5.<init>(r2)
            r4 = 0
        L63:
            boolean r0 = r5.zm()
            if (r0 == 0) goto L89
            int r0 = r5.hm()
            qe.bU r3 = qe.AbstractC0283bU.UU(r0)
            int r2 = r3.bj(r0)
            int r1 = r9 + r4
        L77:
            if (r2 == 0) goto L80
            r0 = r1 ^ r2
            r1 = r1 & r2
            int r2 = r1 << 1
            r1 = r0
            goto L77
        L80:
            int r0 = r3.kj(r1)
            r7[r4] = r0
            r0 = 1
            int r4 = r4 + r0
            goto L63
        L89:
            java.lang.String r1 = new java.lang.String
            r0 = 0
            r1.<init>(r7, r0, r4)
            java.lang.StringBuilder r0 = r8.append(r1)
            java.lang.String r0 = r0.toString()
            r6.println(r0)
            goto L9c
        L9b:
            r10 = r0
        L9c:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.cordova.PluginManager.instantiatePlugin(java.lang.String):org.apache.cordova.CordovaPlugin");
    }

    static /* synthetic */ void lambda$postMessage$0(String str, Object obj, String str2, CordovaPlugin cordovaPlugin) {
        if (cordovaPlugin != null) {
            cordovaPlugin.onMessage(str, obj);
        }
    }

    private void startupPlugins() {
        synchronized (this.entryMap) {
            for (PluginEntry pluginEntry : this.entryMap.values()) {
                if (pluginEntry.onload) {
                    getPlugin(pluginEntry.service);
                } else {
                    String str = TAG;
                    StringBuilder sb = new StringBuilder();
                    int iUU = qd.UU();
                    short s = (short) ((iUU | (-28549)) & ((~iUU) | (~(-28549))));
                    int[] iArr = new int["''\u0013#$$\u001e|\u0018 \u0011\u0012\u0016\u001a_D\u0014\u0018\u0016@L>".length()];
                    Xr xr = new Xr("''\u0013#$$\u001e|\u0018 \u0011\u0012\u0016\u001a_D\u0014\u0018\u0016@L>");
                    int i = 0;
                    while (xr.zm()) {
                        int iHm = xr.hm();
                        AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                        int iBj = abstractC0283bUUU.bj(iHm);
                        int i2 = s + s;
                        int i3 = i;
                        while (i3 != 0) {
                            int i4 = i2 ^ i3;
                            i3 = (i2 & i3) << 1;
                            i2 = i4;
                        }
                        iArr[i] = abstractC0283bUUU.kj((i2 & iBj) + (i2 | iBj));
                        int i5 = 1;
                        while (i5 != 0) {
                            int i6 = i ^ i5;
                            i5 = (i & i5) << 1;
                            i = i6;
                        }
                    }
                    LOG.d(str, sb.append(new String(iArr, 0, i)).append(pluginEntry.service).toString());
                    this.pluginMap.put(pluginEntry.service, null);
                }
            }
        }
    }

    public void addService(String str, String str2) {
        addService(new PluginEntry(str, str2, false));
    }

    public void addService(PluginEntry pluginEntry) {
        this.entryMap.put(pluginEntry.service, pluginEntry);
        if (pluginEntry.plugin != null) {
            CordovaPlugin cordovaPlugin = pluginEntry.plugin;
            String str = pluginEntry.service;
            CordovaInterface cordovaInterface = this.ctx;
            CordovaWebView cordovaWebView = this.app;
            cordovaPlugin.privateInitialize(str, cordovaInterface, cordovaWebView, cordovaWebView.getPreferences());
            LOG.d(TAG, C0300eb.QU(".23#.<A58;\u0011wAGGs\n}", (short) (C0333iU.UU() ^ 3159)) + pluginEntry.service);
            this.pluginMap.put(pluginEntry.service, pluginEntry.plugin);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v118, types: [int] */
    public void exec(String str, String str2, String str3, String str4) {
        CallbackContext callbackContext;
        int iUU = ZK.UU();
        short s = (short) ((iUU | 6819) & ((~iUU) | (~6819)));
        int iUU2 = ZK.UU();
        short s2 = (short) ((iUU2 | 22988) & ((~iUU2) | (~22988)));
        int[] iArr = new int["&\u0019\"\u0014\u000f\u0011k\"\u000b\u001b\u0016\u0010\u0014\f}b'9%\"ee[\u001e\u001b%$V*$S".length()];
        Xr xr = new Xr("&\u0019\"\u0014\u000f\u0011k\"\u000b\u001b\u0016\u0010\u0014\f}b'9%\"ee[\u001e\u001b%$V*$S");
        short s3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i = (s & s3) + (s | s3);
            iArr[s3] = abstractC0283bUUU.kj(((i & iBj) + (i | iBj)) - s2);
            s3 = (s3 & 1) + (s3 | 1);
        }
        String str5 = new String(iArr, 0, s3);
        CordovaPlugin plugin = getPlugin(str);
        if (plugin == null) {
            String str6 = TAG;
            int iUU3 = Bf.UU();
            short s4 = (short) ((iUU3 | (-10571)) & ((~iUU3) | (~(-10571))));
            int[] iArr2 = new int["\u001f3! eg_$#/0d:6g>86:<E=oA>H;>D\u0011w".length()];
            Xr xr2 = new Xr("\u001f3! eg_$#/0d:6g>86:<E=oA>H;>D\u0011w");
            int i2 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                short s5 = s4;
                int i3 = s4;
                while (i3 != 0) {
                    int i4 = s5 ^ i3;
                    i3 = (s5 & i3) << 1;
                    s5 = i4 == true ? 1 : 0;
                }
                int i5 = (s5 & s4) + (s5 | s4);
                iArr2[i2] = abstractC0283bUUU2.kj(iBj2 - ((i5 & i2) + (i5 | i2)));
                i2 = (i2 & 1) + (i2 | 1);
            }
            LOG.d(str6, new String(iArr2, 0, i2) + str);
            this.app.sendPluginResult(new PluginResult(PluginResult.Status.CLASS_NOT_FOUND_EXCEPTION), str3);
            return;
        }
        try {
            callbackContext = new CallbackContext(str3, this.app);
        } catch (Exception e) {
            String str7 = TAG;
            int iUU4 = GZ.UU();
            short s6 = (short) (((~18182) & iUU4) | ((~iUU4) & 18182));
            int iUU5 = GZ.UU();
            short s7 = (short) (((~15053) & iUU5) | ((~iUU5) & 15053));
            int[] iArr3 = new int["D\\PM`QQ\\\u0007K]GHRUINL|BMIFwGBJ;<@p30:9.,-4\u000b649);6`|{]+1'&X".length()];
            Xr xr3 = new Xr("D\\PM`QQ\\\u0007K]GHRUINL|BMIFwGBJ;<@p30:9.,-4\u000b649);6`|{]+1'&X");
            int i6 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                int iBj3 = abstractC0283bUUU3.bj(iHm3);
                int i7 = (s6 & i6) + (s6 | i6);
                iArr3[i6] = abstractC0283bUUU3.kj((i7 & iBj3) + (i7 | iBj3) + s7);
                i6++;
            }
            LOG.e(str7, new String(iArr3, 0, i6) + str, e);
            callbackContext = null;
        }
        if (callbackContext == null) {
            System.out.println(TAG + C0470xS.bU("TS_`WWZc<iipbvs >?#rzrs()", (short) (Xe.UU() ^ (-9174))) + str + XW.jU("ae-", (short) (KK.UU() ^ (-8714)), (short) (KK.UU() ^ (-2818))) + str3);
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean zExecute = plugin.execute(str2, str4, callbackContext);
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (jCurrentTimeMillis2 > SLOW_EXEC_WARNING_THRESHOLD) {
                String str8 = TAG;
                StringBuilder sbAppend = new StringBuilder(str5).append(str).append(uq.vU("1", (short) (GZ.UU() ^ 24339))).append(str2);
                short sUU = (short) (qd.UU() ^ (-10295));
                short sUU2 = (short) (qd.UU() ^ (-19484));
                int[] iArr4 = new int["dY\u0016\r+e\u0013\u0005{b)y~_&\u0001A%-\u0014Hn\u001d\u0013\nb?\u0015\r".length()];
                Xr xr4 = new Xr("dY\u0016\r+e\u0013\u0005{b)y~_&\u0001A%-\u0014Hn\u001d\u0013\nb?\u0015\r");
                short s8 = 0;
                while (xr4.zm()) {
                    int iHm4 = xr4.hm();
                    AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                    iArr4[s8] = abstractC0283bUUU4.kj(abstractC0283bUUU4.bj(iHm4) - ((s8 * sUU2) ^ sUU));
                    int i8 = 1;
                    while (i8 != 0) {
                        int i9 = s8 ^ i8;
                        i8 = (s8 & i8) << 1;
                        s8 = i9 == true ? 1 : 0;
                    }
                }
                StringBuilder sbAppend2 = sbAppend.append(new String(iArr4, 0, s8)).append(jCurrentTimeMillis2);
                int iUU6 = Bf.UU();
                short s9 = (short) (((~(-15277)) & iUU6) | ((~iUU6) & (-15277)));
                int iUU7 = Bf.UU();
                short s10 = (short) (((~(-4748)) & iUU7) | ((~iUU7) & (-4748)));
                int[] iArr5 = new int["ry5(Yv\u0001sv|/\u0004y\u0002\t\u0001y6\r\f~:^\f\u0010\u0003\u000f\u0017\u0003k\u0012\u0019\u000b\u0019\u000e\n\r\u0010Y\u0014\u0013#\u0004\u0019$\u0018\u0015\u0019\u0006&'%aci".length()];
                Xr xr5 = new Xr("ry5(Yv\u0001sv|/\u0004y\u0002\t\u0001y6\r\f~:^\f\u0010\u0003\u000f\u0017\u0003k\u0012\u0019\u000b\u0019\u000e\n\r\u0010Y\u0014\u0013#\u0004\u0019$\u0018\u0015\u0019\u0006&'%aci");
                short s11 = 0;
                while (xr5.zm()) {
                    int iHm5 = xr5.hm();
                    AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                    iArr5[s11] = abstractC0283bUUU5.kj((abstractC0283bUUU5.bj(iHm5) - ((s9 & s11) + (s9 | s11))) - s10);
                    int i10 = 1;
                    while (i10 != 0) {
                        int i11 = s11 ^ i10;
                        i10 = (s11 & i10) << 1;
                        s11 = i11 == true ? 1 : 0;
                    }
                }
                LOG.w(str8, sbAppend2.append(new String(iArr5, 0, s11)).toString());
            }
            if (zExecute) {
                return;
            }
            callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.INVALID_ACTION));
        } catch (JSONException unused) {
            callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.JSON_EXCEPTION));
        } catch (Exception e2) {
            String str9 = TAG;
            int iUU8 = KK.UU();
            short s12 = (short) ((iUU8 | (-7274)) & ((~iUU8) | (~(-7274))));
            int[] iArr6 = new int["LdXUhYYd\u000fSeOPZ]QVT\u0005JUQN\u007fOJRCDH".length()];
            Xr xr6 = new Xr("LdXUhYYd\u000fSeOPZ]QVT\u0005JUQN\u007fOJRCDH");
            int i12 = 0;
            while (xr6.zm()) {
                int iHm6 = xr6.hm();
                AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                int iBj4 = abstractC0283bUUU6.bj(iHm6);
                int i13 = s12 + s12;
                int i14 = (i13 & s12) + (i13 | s12);
                int i15 = (i14 & i12) + (i14 | i12);
                while (iBj4 != 0) {
                    int i16 = i15 ^ iBj4;
                    iBj4 = (i15 & iBj4) << 1;
                    i15 = i16;
                }
                iArr6[i12] = abstractC0283bUUU6.kj(i15);
                i12 = (i12 & 1) + (i12 | 1);
            }
            LOG.e(str9, new String(iArr6, 0, i12), e2);
            callbackContext.error(e2.getMessage());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0060  */
    /* JADX WARN: Type inference failed for: r0v27, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.apache.cordova.CordovaPlugin getPlugin(java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 253
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.cordova.PluginManager.getPlugin(java.lang.String):org.apache.cordova.CordovaPlugin");
    }

    public Collection<PluginEntry> getPluginEntries() {
        return this.entryMap.values();
    }

    public ArrayList<CordovaPluginPathHandler> getPluginPathHandlers() {
        ArrayList<CordovaPluginPathHandler> arrayList = new ArrayList<>();
        for (CordovaPlugin cordovaPlugin : this.pluginMap.values()) {
            if (cordovaPlugin != null && cordovaPlugin.getPathHandler() != null) {
                arrayList.add(cordovaPlugin.getPathHandler());
            }
        }
        return arrayList;
    }

    public void init() {
        String str = TAG;
        short sUU = (short) (Bf.UU() ^ (-295));
        short sUU2 = (short) (Bf.UU() ^ (-3659));
        int[] iArr = new int["v|x\u00059;".length()];
        Xr xr = new Xr("v|x\u00059;");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s = sUU;
            int i2 = i;
            while (i2 != 0) {
                int i3 = s ^ i2;
                i2 = (s & i2) << 1;
                s = i3 == true ? 1 : 0;
            }
            int i4 = iBj - s;
            int i5 = sUU2;
            while (i5 != 0) {
                int i6 = i4 ^ i5;
                i5 = (i4 & i5) << 1;
                i4 = i6;
            }
            iArr[i] = abstractC0283bUUU.kj(i4);
            i++;
        }
        LOG.d(str, new String(iArr, 0, i));
        this.isInitialized = true;
        onPause(false);
        onDestroy();
        this.pluginMap.clear();
        startupPlugins();
    }

    public void onConfigurationChanged(Configuration configuration) {
        synchronized (this.pluginMap) {
            for (CordovaPlugin cordovaPlugin : this.pluginMap.values()) {
                if (cordovaPlugin != null) {
                    cordovaPlugin.onConfigurationChanged(configuration);
                }
            }
        }
    }

    public void onDestroy() {
        synchronized (this.pluginMap) {
            for (CordovaPlugin cordovaPlugin : this.pluginMap.values()) {
                if (cordovaPlugin != null) {
                    cordovaPlugin.onDestroy();
                }
            }
        }
    }

    public void onNewIntent(Intent intent) {
        synchronized (this.pluginMap) {
            for (CordovaPlugin cordovaPlugin : this.pluginMap.values()) {
                if (cordovaPlugin != null) {
                    cordovaPlugin.onNewIntent(intent);
                }
            }
        }
    }

    public boolean onOverrideUrlLoading(String str) {
        synchronized (this.entryMap) {
            Iterator<PluginEntry> it2 = this.entryMap.values().iterator();
            while (it2.hasNext()) {
                if (this.pluginMap.get(it2.next().service) != null && 0 != 0) {
                    return true;
                }
            }
            return false;
        }
    }

    public void onPause(boolean z) {
        synchronized (this.pluginMap) {
            for (CordovaPlugin cordovaPlugin : this.pluginMap.values()) {
                if (cordovaPlugin != null) {
                    cordovaPlugin.onPause(z);
                }
            }
        }
    }

    public boolean onReceivedClientCertRequest(CordovaWebView cordovaWebView, ICordovaClientCertRequest iCordovaClientCertRequest) {
        synchronized (this.pluginMap) {
            Iterator<CordovaPlugin> it2 = this.pluginMap.values().iterator();
            while (it2.hasNext()) {
                if (it2.next() != null) {
                    CordovaWebView cordovaWebView2 = this.app;
                    if (0 != 0) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    public boolean onReceivedHttpAuthRequest(CordovaWebView cordovaWebView, ICordovaHttpAuthHandler iCordovaHttpAuthHandler, String str, String str2) {
        synchronized (this.pluginMap) {
            Iterator<CordovaPlugin> it2 = this.pluginMap.values().iterator();
            while (it2.hasNext()) {
                if (it2.next() != null) {
                    CordovaWebView cordovaWebView2 = this.app;
                    if (0 != 0) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    public void onReset() {
        synchronized (this.pluginMap) {
            for (CordovaPlugin cordovaPlugin : this.pluginMap.values()) {
                if (cordovaPlugin != null) {
                    cordovaPlugin.onReset();
                }
            }
        }
    }

    public void onResume(boolean z) {
        synchronized (this.pluginMap) {
            for (CordovaPlugin cordovaPlugin : this.pluginMap.values()) {
                if (cordovaPlugin != null) {
                    cordovaPlugin.onResume(z);
                }
            }
        }
    }

    public Bundle onSaveInstanceState() {
        Bundle bundleOnSaveInstanceState;
        Bundle bundle = new Bundle();
        synchronized (this.pluginMap) {
            for (CordovaPlugin cordovaPlugin : this.pluginMap.values()) {
                if (cordovaPlugin != null && (bundleOnSaveInstanceState = cordovaPlugin.onSaveInstanceState()) != null) {
                    bundle.putBundle(cordovaPlugin.getServiceName(), bundleOnSaveInstanceState);
                }
            }
        }
        return bundle;
    }

    public void onStart() {
        synchronized (this.pluginMap) {
            Iterator<CordovaPlugin> it2 = this.pluginMap.values().iterator();
            while (it2.hasNext()) {
                if (it2.next() != null) {
                }
            }
        }
    }

    public void onStop() {
        synchronized (this.pluginMap) {
            Iterator<CordovaPlugin> it2 = this.pluginMap.values().iterator();
            while (it2.hasNext()) {
                if (it2.next() != null) {
                }
            }
        }
    }

    public Object postMessage(final String str, final Object obj) {
        String str2 = TAG;
        int iUU = KK.UU();
        short s = (short) ((iUU | (-32027)) & ((~iUU) | (~(-32027))));
        int iUU2 = KK.UU();
        LOG.d(str2, TL.JU("\"p(b\u000fT\u0016o\u0011D\u0017%>", s, (short) (((~(-7853)) & iUU2) | ((~iUU2) & (-7853)))) + str);
        synchronized (this.pluginMap) {
            this.pluginMap.forEach(new BiConsumer() { // from class: org.apache.cordova.PluginManager$$ExternalSyntheticLambda0
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj2, Object obj3) {
                    PluginManager.lambda$postMessage$0(str, obj, (String) obj2, (CordovaPlugin) obj3);
                }
            });
        }
        return this.ctx.onMessage(str, obj);
    }

    Uri remapUri(Uri uri) {
        Uri uriRemapUri;
        synchronized (this.pluginMap) {
            for (CordovaPlugin cordovaPlugin : this.pluginMap.values()) {
                if (cordovaPlugin != null && (uriRemapUri = cordovaPlugin.remapUri(uri)) != null) {
                    return uriRemapUri;
                }
            }
            return null;
        }
    }

    public void setPluginEntries(Collection<PluginEntry> collection) {
        if (this.isInitialized) {
            onPause(false);
            onDestroy();
            this.pluginMap.clear();
            this.entryMap.clear();
        }
        Iterator<PluginEntry> it2 = collection.iterator();
        while (it2.hasNext()) {
            addService(it2.next());
        }
        if (this.isInitialized) {
            startupPlugins();
        }
    }

    public boolean shouldAllowBridgeAccess(String str) {
        Boolean boolShouldAllowNavigation;
        synchronized (this.entryMap) {
            Iterator<PluginEntry> it2 = this.entryMap.values().iterator();
            while (it2.hasNext()) {
                CordovaPlugin cordovaPlugin = this.pluginMap.get(it2.next().service);
                if (cordovaPlugin != null && (boolShouldAllowNavigation = cordovaPlugin.shouldAllowNavigation(str)) != null) {
                    return boolShouldAllowNavigation.booleanValue();
                }
            }
            int iUU = C0478xe.UU();
            short s = (short) ((iUU | (-21001)) & ((~iUU) | (~(-21001))));
            int[] iArr = new int[".aT02i\u0018".length()];
            Xr xr = new Xr(".aT02i\u0018");
            int i = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                short s2 = C0495yd.UU[i % C0495yd.UU.length];
                short s3 = s;
                int i2 = i;
                while (i2 != 0) {
                    int i3 = s3 ^ i2;
                    i2 = (s3 & i2) << 1;
                    s3 = i3 == true ? 1 : 0;
                }
                iArr[i] = abstractC0283bUUU.kj(iBj - (s2 ^ s3));
                int i4 = 1;
                while (i4 != 0) {
                    int i5 = i ^ i4;
                    i4 = (i & i4) << 1;
                    i = i5;
                }
            }
            return str.startsWith(new String(iArr, 0, i));
        }
    }

    public boolean shouldAllowNavigation(String str) {
        Boolean boolShouldAllowNavigation;
        synchronized (this.entryMap) {
            Iterator<PluginEntry> it2 = this.entryMap.values().iterator();
            while (it2.hasNext()) {
                CordovaPlugin cordovaPlugin = this.pluginMap.get(it2.next().service);
                if (cordovaPlugin != null && (boolShouldAllowNavigation = cordovaPlugin.shouldAllowNavigation(str)) != null) {
                    return boolShouldAllowNavigation.booleanValue();
                }
            }
            int iUU = KK.UU();
            short s = (short) ((iUU | (-31520)) & ((~iUU) | (~(-31520))));
            int[] iArr = new int["\u0011\u0013\u0015\r`TS".length()];
            Xr xr = new Xr("\u0011\u0013\u0015\r`TS");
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
                int i3 = 1;
                while (i3 != 0) {
                    int i4 = s2 ^ i3;
                    i3 = (s2 & i3) << 1;
                    s2 = i4 == true ? 1 : 0;
                }
            }
            if (!str.startsWith(new String(iArr, 0, s2))) {
                int iUU2 = qd.UU();
                if (!str.startsWith(C0317gZ.KU("\u0011\u0011\u001d\" d\f\u0015\t\u0015\u0011", (short) (((~(-22581)) & iUU2) | ((~iUU2) & (-22581)))))) {
                    return false;
                }
            }
            return true;
        }
    }

    public boolean shouldAllowRequest(String str) {
        Boolean boolShouldAllowRequest;
        synchronized (this.entryMap) {
            Iterator<PluginEntry> it2 = this.entryMap.values().iterator();
            while (it2.hasNext()) {
                CordovaPlugin cordovaPlugin = this.pluginMap.get(it2.next().service);
                if (cordovaPlugin != null && (boolShouldAllowRequest = cordovaPlugin.shouldAllowRequest(str)) != null) {
                    return boolShouldAllowRequest.booleanValue();
                }
            }
            int iUU = C0478xe.UU();
            short s = (short) (((~(-8503)) & iUU) | ((~iUU) & (-8503)));
            int[] iArr = new int["clrd?".length()];
            Xr xr = new Xr("clrd?");
            short s2 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                int i = (s | s2) & ((~s) | (~s2));
                while (iBj != 0) {
                    int i2 = i ^ iBj;
                    iBj = (i & iBj) << 1;
                    i = i2;
                }
                iArr[s2] = abstractC0283bUUU.kj(i);
                int i3 = 1;
                while (i3 != 0) {
                    int i4 = s2 ^ i3;
                    i3 = (s2 & i3) << 1;
                    s2 = i4 == true ? 1 : 0;
                }
            }
            if (!str.startsWith(new String(iArr, 0, s2))) {
                short sUU = (short) (Xe.UU() ^ (-18559));
                int iUU2 = Xe.UU();
                short s3 = (short) ((iUU2 | (-1161)) & ((~iUU2) | (~(-1161))));
                int[] iArr2 = new int["\u007f{\u000eyQ".length()];
                Xr xr2 = new Xr("\u007f{\u000eyQ");
                int i5 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    int iBj2 = abstractC0283bUUU2.bj(iHm2);
                    int i6 = sUU + i5;
                    while (iBj2 != 0) {
                        int i7 = i6 ^ iBj2;
                        iBj2 = (i6 & iBj2) << 1;
                        i6 = i7;
                    }
                    iArr2[i5] = abstractC0283bUUU2.kj(i6 - s3);
                    i5++;
                }
                if (!str.startsWith(new String(iArr2, 0, i5))) {
                    int iUU3 = KK.UU();
                    if (!str.startsWith(C0470xS.kU("/1?FF\r6A7EC", (short) ((iUU3 | (-29181)) & ((~iUU3) | (~(-29181))))))) {
                        int iUU4 = KK.UU();
                        short s4 = (short) ((iUU4 | (-18279)) & ((~iUU4) | (~(-18279))));
                        int iUU5 = KK.UU();
                        if (str.startsWith(C0388nq.GU("\u0013\u001e\u001d\u0018\u001a_SR\u0016\u0015\rM\u0006\u0011\u0011|\u000f\u0003{Ey\u0005\u0002Bstst\u0002\u0001umsuq{\u007f4ndxbsbpflo)Zf[hd]W!", s4, (short) ((iUU5 | (-6793)) & ((~iUU5) | (~(-6793))))))) {
                            return true;
                        }
                        int iUU6 = GZ.UU();
                        short s5 = (short) (((~24355) & iUU6) | ((~iUU6) & 24355));
                        int[] iArr3 = new int["\f\u0010\u0014\u000ecYZ".length()];
                        Xr xr3 = new Xr("\f\u0010\u0014\u000ecYZ");
                        int i8 = 0;
                        while (xr3.zm()) {
                            int iHm3 = xr3.hm();
                            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                            int iBj3 = abstractC0283bUUU3.bj(iHm3);
                            int i9 = (s5 & s5) + (s5 | s5);
                            int i10 = i8;
                            while (i10 != 0) {
                                int i11 = i9 ^ i10;
                                i10 = (i9 & i10) << 1;
                                i9 = i11;
                            }
                            iArr3[i8] = abstractC0283bUUU3.kj(iBj3 - i9);
                            int i12 = 1;
                            while (i12 != 0) {
                                int i13 = i8 ^ i12;
                                i12 = (i8 & i12) << 1;
                                i8 = i13;
                            }
                        }
                        if (!str.startsWith(new String(iArr3, 0, i8))) {
                            return false;
                        }
                        short sUU2 = (short) (Xe.UU() ^ (-9462));
                        int iUU7 = Xe.UU();
                        return !str.contains(XW.jU("\u0012\u0015wV)\u000bY2a3yD1", sUU2, (short) (((~(-22907)) & iUU7) | ((~iUU7) & (-22907)))));
                    }
                }
            }
            return true;
        }
    }

    public Boolean shouldOpenExternalUrl(String str) {
        Boolean boolShouldOpenExternalUrl;
        synchronized (this.entryMap) {
            Iterator<PluginEntry> it2 = this.entryMap.values().iterator();
            while (it2.hasNext()) {
                CordovaPlugin cordovaPlugin = this.pluginMap.get(it2.next().service);
                if (cordovaPlugin != null && (boolShouldOpenExternalUrl = cordovaPlugin.shouldOpenExternalUrl(str)) != null) {
                    return boolShouldOpenExternalUrl;
                }
            }
            return false;
        }
    }
}
