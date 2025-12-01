package org.apache.cordova.geolocation;

import android.app.Activity;
import android.location.Location;
import android.os.Looper;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.List;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaPlugin;
import org.apache.cordova.LOG;
import org.apache.cordova.PermissionHelper;
import org.apache.cordova.PluginResult;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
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
import qe.C0520zr;
import qe.GZ;
import qe.KK;
import qe.LK;
import qe.Lq;
import qe.QS;
import qe.TL;
import qe.XW;
import qe.Xe;
import qe.Xr;
import qe.ZK;
import qe.qd;
import qe.uq;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class Geolocation extends CordovaPlugin {
    private static final long FASTEST_UPDATE_INTERVAL_IN_MILLISECONDS = 5000;
    private static final long UPDATE_INTERVAL_IN_MILLISECONDS = 10000;
    public static final Object semaphore = new Object();
    public String TAG;
    public CallbackContext context;
    public FusedLocationProviderClient mFusedLocationClient;
    public Location mLocation;
    public LocationCallback mLocationCallback;
    public LocationRequest mLocationRequest;
    String[] permissions;
    public final List<Integer> retryCount;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v31, types: [int] */
    public Geolocation() {
        int iUU = Bf.UU();
        short s = (short) (((~(-25651)) & iUU) | ((~iUU) & (-25651)));
        int[] iArr = new int["Qp{y}rq\u0006{\u0003\u0003e\u0003\r\u007f\u0003\t".length()];
        Xr xr = new Xr("Qp{y}rq\u0006{\u0003\u0003e\u0003\r\u007f\u0003\t");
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
            iArr[i] = abstractC0283bUUU.kj(iBj - i2);
            i = (i & 1) + (i | 1);
        }
        this.TAG = new String(iArr, 0, i);
        String[] strArr = new String[2];
        int iUU2 = ZK.UU();
        short s2 = (short) (((~24287) & iUU2) | ((~iUU2) & 24287));
        int iUU3 = ZK.UU();
        short s3 = (short) ((iUU3 | 30139) & ((~iUU3) | (~30139)));
        int[] iArr2 = new int["\"$\u001c=\u001f'lH\ny3=UC\u0002lWms\u001b\u001ah|brZPZRq>\u0005g-EC-0\u0019W\u001e".length()];
        Xr xr2 = new Xr("\"$\u001c=\u001f'lH\ny3=UC\u0002lWms\u001b\u001ah|brZPZRq>\u0005g-EC-0\u0019W\u001e");
        short s4 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            int i5 = s2 + s2;
            int i6 = s4 * s3;
            int i7 = C0495yd.UU[s4 % C0495yd.UU.length] ^ ((i5 & i6) + (i5 | i6));
            iArr2[s4] = abstractC0283bUUU2.kj((i7 & iBj2) + (i7 | iBj2));
            s4 = (s4 & 1) + (s4 | 1);
        }
        strArr[0] = new String(iArr2, 0, s4);
        int iUU4 = Bf.UU();
        strArr[1] = uq.vU("\u0004\u0012\u0005\u0014\u000e\t\u0001K\u000b\u0001\u000b\u0007\u007f\u000b\b~\u0002\u0002>RQRQ`]jNRTLcQQFAUGNJ", (short) ((iUU4 | (-5263)) & ((~iUU4) | (~(-5263)))));
        this.permissions = strArr;
        this.retryCount = new ArrayList();
    }

    private void createLocationRequest() {
        LocationRequest locationRequest = new LocationRequest();
        this.mLocationRequest = locationRequest;
        locationRequest.setInterval(10000L);
        this.mLocationRequest.setFastestInterval(5000L);
        this.mLocationRequest.setPriority(100);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v77, types: [int] */
    private void getCurrentPosition() {
        if (hasPermisssion()) {
            try {
                this.mFusedLocationClient.requestLocationUpdates(this.mLocationRequest, this.mLocationCallback, Looper.myLooper());
            } catch (Exception e) {
                String str = this.TAG;
                short sUU = (short) (KK.UU() ^ (-12682));
                int iUU = KK.UU();
                LK.qU("Dn.*P\u0019VBK\u0019\n\u000b\u0005m99Bwnp+\u001d.(#\f*\u0012\u0013\u0015\t~\u0005A\u0001(\u0006s7v!jf\u001dj O\b\u0016BW\r:", sUU, (short) (((~(-14074)) & iUU) | ((~iUU) & (-14074))));
            }
            if (this.mLocation != null) {
                this.context.sendPluginResult(new PluginResult(PluginResult.Status.OK, returnLocationJSON(this.mLocation)));
                return;
            }
            getLastKnowLocation();
            Object obj = semaphore;
            synchronized (obj) {
                try {
                    obj.wait();
                } catch (InterruptedException e2) {
                    e2.printStackTrace();
                }
                this.retryCount.clear();
                if (this.mLocation != null) {
                    this.context.sendPluginResult(new PluginResult(PluginResult.Status.OK, returnLocationJSON(this.mLocation)));
                } else {
                    CallbackContext callbackContext = this.context;
                    PluginResult.Status status = PluginResult.Status.ERROR;
                    short sUU2 = (short) (ZK.UU() ^ 32171);
                    int iUU2 = ZK.UU();
                    String strBU = C0368kv.BU("}", sUU2, (short) ((iUU2 | 29810) & ((~iUU2) | (~29810))));
                    int iUU3 = Xe.UU();
                    short s = (short) ((iUU3 | (-27139)) & ((~iUU3) | (~(-27139))));
                    int[] iArr = new int["\ue24d\ude00쳄쁶쿏\udb40".length()];
                    Xr xr = new Xr("\ue24d\ude00쳄쁶쿏\udb40");
                    int i = 0;
                    while (xr.zm()) {
                        int iHm = xr.hm();
                        AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                        int iBj = abstractC0283bUUU.bj(iHm);
                        int i2 = s + s;
                        int i3 = (i2 & s) + (i2 | s) + i;
                        while (iBj != 0) {
                            int i4 = i3 ^ iBj;
                            iBj = (i3 & iBj) << 1;
                            i3 = i4;
                        }
                        iArr[i] = abstractC0283bUUU.kj(i3);
                        i = (i & 1) + (i | 1);
                    }
                    callbackContext.sendPluginResult(new PluginResult(status, getErrorMessageJson(strBU, new String(iArr, 0, i))));
                }
            }
            return;
        }
        CallbackContext callbackContext2 = this.context;
        PluginResult.Status status2 = PluginResult.Status.ERROR;
        short sUU3 = (short) (C0333iU.UU() ^ 18896);
        int[] iArr2 = new int["<".length()];
        Xr xr2 = new Xr("<");
        int i5 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            short s2 = C0495yd.UU[i5 % C0495yd.UU.length];
            int i6 = (sUU3 & sUU3) + (sUU3 | sUU3) + i5;
            int i7 = (s2 | i6) & ((~s2) | (~i6));
            iArr2[i5] = abstractC0283bUUU2.kj((i7 & iBj2) + (i7 | iBj2));
            int i8 = 1;
            while (i8 != 0) {
                int i9 = i5 ^ i8;
                i8 = (i5 & i8) << 1;
                i5 = i9;
            }
        }
        String str2 = new String(iArr2, 0, i5);
        int iUU4 = C0478xe.UU();
        short s3 = (short) ((iUU4 | (-23952)) & ((~iUU4) | (~(-23952))));
        short sUU4 = (short) (C0478xe.UU() ^ (-8296));
        int[] iArr3 = new int["쾂눎㊱\uecad첕ꯂ╓".length()];
        Xr xr3 = new Xr("쾂눎㊱\uecad첕ꯂ╓");
        short s4 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj3 = abstractC0283bUUU3.bj(iHm3);
            short s5 = C0495yd.UU[s4 % C0495yd.UU.length];
            int i10 = s4 * sUU4;
            int i11 = (i10 & s3) + (i10 | s3);
            iArr3[s4] = abstractC0283bUUU3.kj(iBj3 - (((~i11) & s5) | ((~s5) & i11)));
            s4 = (s4 & 1) + (s4 | 1);
        }
        callbackContext2.sendPluginResult(new PluginResult(status2, getErrorMessageJson(str2, new String(iArr3, 0, s4))));
        C0470xS.UU("swlk\u007fu||", (short) (Xe.UU() ^ (-6778)));
        int iUU5 = Xe.UU();
        short s6 = (short) ((iUU5 | (-1441)) & ((~iUU5) | (~(-1441))));
        int iUU6 = Xe.UU();
        short s7 = (short) ((iUU6 | (-2493)) & ((~iUU6) | (~(-2493))));
        int[] iArr4 = new int["继覨䥽侹䍭嬮䛻".length()];
        Xr xr4 = new Xr("继覨䥽侹䍭嬮䛻");
        short s8 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            iArr4[s8] = abstractC0283bUUU4.kj((abstractC0283bUUU4.bj(iHm4) - (s6 + s8)) + s7);
            int i12 = 1;
            while (i12 != 0) {
                int i13 = s8 ^ i12;
                i12 = (s8 & i12) << 1;
                s8 = i13 == true ? 1 : 0;
            }
        }
        new String(iArr4, 0, s8);
    }

    private JSONObject getErrorMessageJson(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        int iUU = C0333iU.UU();
        short s = (short) (((~25887) & iUU) | ((~iUU) & 25887));
        short sUU = (short) (C0333iU.UU() ^ 23772);
        int[] iArr = new int["I8FW".length()];
        Xr xr = new Xr("I8FW");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i2 = i * sUU;
            int i3 = ((~s) & i2) | ((~i2) & s);
            iArr[i] = abstractC0283bUUU.kj((i3 & iBj) + (i3 | iBj));
            i++;
        }
        try {
            jSONObject.put(new String(iArr, 0, i), str);
            int iUU2 = Xe.UU();
            short s2 = (short) (((~(-4920)) & iUU2) | ((~iUU2) & (-4920)));
            int[] iArr2 = new int["$nJ/l%;".length()];
            Xr xr2 = new Xr("$nJ/l%;");
            int i4 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                short s3 = C0495yd.UU[i4 % C0495yd.UU.length];
                short s4 = s2;
                int i5 = i4;
                while (i5 != 0) {
                    int i6 = s4 ^ i5;
                    i5 = (s4 & i5) << 1;
                    s4 = i6 == true ? 1 : 0;
                }
                iArr2[i4] = abstractC0283bUUU2.kj(iBj2 - ((s3 | s4) & ((~s3) | (~s4))));
                int i7 = 1;
                while (i7 != 0) {
                    int i8 = i4 ^ i7;
                    i7 = (i4 & i7) << 1;
                    i4 = i8;
                }
            }
            jSONObject.put(new String(iArr2, 0, i4), str2);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getLastKnowLocation() {
        try {
            this.mFusedLocationClient.getLastLocation().addOnSuccessListener(new OnSuccessListener<Location>() { // from class: org.apache.cordova.geolocation.Geolocation.2
                /* renamed from: onSuccess, reason: avoid collision after fix types in other method */
                public void onSuccess2(Location location) {
                    String str = Geolocation.this.TAG;
                    int iUU = C0333iU.UU();
                    String str2 = C0300eb.QU("65A\u001a,?=\u0015EGL\"B72F(/+w", (short) (((~9189) & iUU) | ((~iUU) & 9189))) + location;
                    if (location != null) {
                        Geolocation.this.mLocation = location;
                    } else if (Geolocation.this.retryCount.size() == 0) {
                        Geolocation.this.retryCount.add(1);
                        Geolocation.this.getLastKnowLocation();
                    }
                    synchronized (Geolocation.semaphore) {
                        Geolocation.semaphore.notifyAll();
                    }
                }

                @Override // com.google.android.gms.tasks.OnSuccessListener
                public /* bridge */ /* synthetic */ void onSuccess(Location location) {
                    Location location2 = location;
                    String str = Geolocation.this.TAG;
                    String str2 = C0290cX.uU("\f\t\u0017m\u0002\u0013\u0013h\u000b\u000b\u0012e\bzw\n}\u0003\u0001K", (short) (Xe.UU() ^ (-30041)), (short) (Xe.UU() ^ (-15311))) + location2;
                    if (location2 != null) {
                        Geolocation.this.mLocation = location2;
                    } else if (Geolocation.this.retryCount.size() == 0) {
                        Geolocation.this.retryCount.add(1);
                        Geolocation.this.getLastKnowLocation();
                    }
                    synchronized (Geolocation.semaphore) {
                        Geolocation.semaphore.notifyAll();
                    }
                }
            });
        } catch (Exception e) {
            String str = this.TAG;
            int iUU = ZK.UU();
            short s = (short) ((iUU | 4254) & ((~iUU) | (~4254)));
            int[] iArr = new int["(JMMwCE85G;@>n>2>83<;053q".length()];
            Xr xr = new Xr("(JMMwCE85G;@>n>2>83<;053q");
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
                iArr[i] = abstractC0283bUUU.kj((s2 & iBj) + (s2 | iBj));
                i = (i & 1) + (i | 1);
            }
            new String(iArr, 0, i);
        }
    }

    private void getLastLocation() {
        try {
            this.mFusedLocationClient.getLastLocation().addOnCompleteListener(this.f221cordova.getActivity(), new OnCompleteListener<Location>() { // from class: org.apache.cordova.geolocation.Geolocation.3
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public void onComplete(Task<Location> task) {
                    if (task.isSuccessful() && task.getResult() != null) {
                        Geolocation.this.mLocation = task.getResult();
                        String str = Geolocation.this.TAG;
                        String str2 = C0470xS.kU("ml|)vzon\u0003x\u007f\u007f@", (short) (Xe.UU() ^ (-29986))) + Geolocation.this.mLocation;
                        return;
                    }
                    String str3 = Geolocation.this.TAG;
                    int iUU = KK.UU();
                    short s = (short) ((iUU | (-3292)) & ((~iUU) | (~(-3292))));
                    int iUU2 = KK.UU();
                    C0388nq.GU("r\r\u0014\u0016\u000e\fF\u001a\u0014C\n\u0007\u0015?\u000b\r\u007f|\u000f\u0003\b\u0006D", s, (short) (((~(-14734)) & iUU2) | ((~iUU2) & (-14734))));
                }
            });
        } catch (SecurityException e) {
            String str = this.TAG;
            String str2 = C0317gZ.KU("Xz}}(suhewkpn\u001fnbnhclk`ec\"", (short) (Bf.UU() ^ (-1032))) + e;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v122, types: [int] */
    @Override // org.apache.cordova.CordovaPlugin
    public boolean execute(String str, JSONArray jSONArray, CallbackContext callbackContext) throws JSONException {
        String str2 = this.TAG;
        short sUU = (short) (Bf.UU() ^ (-24202));
        int[] iArr = new int["%4k.<0g.DK9G;A7pCWA@OO=".length()];
        Xr xr = new Xr("%4k.<0g.DK9G;A7pCWA@OO=");
        short s = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i = (sUU | s) & ((~sUU) | (~s));
            iArr[s] = abstractC0283bUUU.kj((i & iBj) + (i | iBj));
            s = (s & 1) + (s | 1);
        }
        LOG.d(str2, new String(iArr, 0, s));
        this.context = callbackContext;
        int iUU = C0333iU.UU();
        short s2 = (short) ((iUU | 17707) & ((~iUU) | (~17707)));
        int iUU2 = C0333iU.UU();
        if (str.equals(C0290cX.uU("EBP+?KE@IH=B@", s2, (short) (((~23518) & iUU2) | ((~iUU2) & 23518))))) {
            if (!hasPermisssion()) {
                PermissionHelper.requestPermissions(this, 0, this.permissions);
                return true;
            }
            this.context.sendPluginResult(new PluginResult(PluginResult.Status.OK));
            return true;
        }
        int iUU3 = KK.UU();
        short s3 = (short) (((~(-20129)) & iUU3) | ((~iUU3) & (-20129)));
        int[] iArr2 = new int["\u0001\u007f\u0010_\u0013\u0011\u0012\u0006\u0010\u0017s\u0014\u0019\u0010\u001c\u0012\u0019\u0019".length()];
        Xr xr2 = new Xr("\u0001\u007f\u0010_\u0013\u0011\u0012\u0006\u0010\u0017s\u0014\u0019\u0010\u001c\u0012\u0019\u0019");
        int i2 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int i3 = (s3 & s3) + (s3 | s3);
            iArr2[i2] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - (((i3 & s3) + (i3 | s3)) + i2));
            i2 = (i2 & 1) + (i2 | 1);
        }
        if (str.equals(new String(iArr2, 0, i2))) {
            if (hasPermisssion()) {
                try {
                    this.mFusedLocationClient.requestLocationUpdates(this.mLocationRequest, this.mLocationCallback, Looper.myLooper());
                } catch (Exception e) {
                    String str3 = this.TAG;
                    int iUU4 = qd.UU();
                    short s4 = (short) (((~(-32056)) & iUU4) | ((~iUU4) & (-32056)));
                    int iUU5 = qd.UU();
                    short s5 = (short) ((iUU5 | (-1132)) & ((~iUU5) | (~(-1132))));
                    int[] iArr3 = new int[")KNNxDF96H<A?o?3?94=<164rc\u000616,#]++/Y+\u001d(+\u001a''Q& \u0013\u000f!\u0011\u001eWH".length()];
                    Xr xr3 = new Xr(")KNNxDF96H<A?o?3?94=<164rc\u000616,#]++/Y+\u001d(+\u001a''Q& \u0013\u000f!\u0011\u001eWH");
                    int i4 = 0;
                    while (xr3.zm()) {
                        int iHm3 = xr3.hm();
                        AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                        iArr3[i4] = abstractC0283bUUU3.kj(s4 + i4 + abstractC0283bUUU3.bj(iHm3) + s5);
                        i4++;
                    }
                    new String(iArr3, 0, i4);
                }
                if (this.mLocation != null) {
                    this.context.sendPluginResult(new PluginResult(PluginResult.Status.OK, returnLocationJSON(this.mLocation)));
                } else {
                    getLastKnowLocation();
                    Object obj = semaphore;
                    synchronized (obj) {
                        try {
                            obj.wait();
                        } catch (InterruptedException e2) {
                            e2.printStackTrace();
                        }
                        this.retryCount.clear();
                        if (this.mLocation != null) {
                            this.context.sendPluginResult(new PluginResult(PluginResult.Status.OK, returnLocationJSON(this.mLocation)));
                        } else {
                            CallbackContext callbackContext2 = this.context;
                            PluginResult.Status status = PluginResult.Status.ERROR;
                            int iUU6 = KK.UU();
                            short s6 = (short) (((~(-19857)) & iUU6) | ((~iUU6) & (-19857)));
                            int[] iArr4 = new int["\u007f".length()];
                            Xr xr4 = new Xr("\u007f");
                            int i5 = 0;
                            while (xr4.zm()) {
                                int iHm4 = xr4.hm();
                                AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                                iArr4[i5] = abstractC0283bUUU4.kj(abstractC0283bUUU4.bj(iHm4) - ((s6 + s6) + i5));
                                i5 = (i5 & 1) + (i5 | 1);
                            }
                            callbackContext2.sendPluginResult(new PluginResult(status, getErrorMessageJson(new String(iArr4, 0, i5), XW.jU("抗\uf450\udbe9칲ᫎ\ue30a", (short) (GZ.UU() ^ 23854), (short) (GZ.UU() ^ 23021)))));
                        }
                    }
                }
            } else {
                CallbackContext callbackContext3 = this.context;
                PluginResult.Status status2 = PluginResult.Status.ERROR;
                int iUU7 = qd.UU();
                short s7 = (short) (((~(-24749)) & iUU7) | ((~iUU7) & (-24749)));
                int[] iArr5 = new int["a".length()];
                Xr xr5 = new Xr("a");
                int i6 = 0;
                while (xr5.zm()) {
                    int iHm5 = xr5.hm();
                    AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                    iArr5[i6] = abstractC0283bUUU5.kj(abstractC0283bUUU5.bj(iHm5) - (s7 ^ i6));
                    i6++;
                }
                String str4 = new String(iArr5, 0, i6);
                int iUU8 = qd.UU();
                callbackContext3.sendPluginResult(new PluginResult(status2, getErrorMessageJson(str4, LK.qU("ꂌ᧷⏺豠ዂ粭튨", (short) (((~(-13764)) & iUU8) | ((~iUU8) & (-13764))), (short) (qd.UU() ^ (-18864))))));
                int iUU9 = C0333iU.UU();
                short s8 = (short) (((~17111) & iUU9) | ((~iUU9) & 17111));
                int iUU10 = C0333iU.UU();
                short s9 = (short) (((~29032) & iUU10) | ((~iUU10) & 29032));
                int[] iArr6 = new int["&*\u001f\u001e2(//".length()];
                Xr xr6 = new Xr("&*\u001f\u001e2(//");
                int i7 = 0;
                while (xr6.zm()) {
                    int iHm6 = xr6.hm();
                    AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                    iArr6[i7] = abstractC0283bUUU6.kj((abstractC0283bUUU6.bj(iHm6) - ((s8 & i7) + (s8 | i7))) - s9);
                    i7++;
                }
                new String(iArr6, 0, i7);
                int iUU11 = C0333iU.UU();
                QS.PU("䕴倳ဆᙀ৲↱ർ", (short) ((iUU11 | 8433) & ((~iUU11) | (~8433))));
            }
        }
        return false;
    }

    @Override // org.apache.cordova.CordovaPlugin
    public boolean hasPermisssion() {
        for (String str : this.permissions) {
            if (!PermissionHelper.hasPermission(this, str)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [int] */
    @Override // org.apache.cordova.CordovaPlugin
    public void onPause(boolean z) {
        super.onPause(z);
        String str = this.TAG;
        int iUU = qd.UU();
        Lq.xU("L\u0017A_?vc%0|\u00164`ej\u0017:yw?u\u001bXEu", (short) ((iUU | (-26482)) & ((~iUU) | (~(-26482)))));
        try {
            this.mFusedLocationClient.removeLocationUpdates(this.mLocationCallback);
        } catch (Exception e) {
            String str2 = this.TAG;
            int iUU2 = qd.UU();
            short s = (short) ((iUU2 | (-13838)) & ((~iUU2) | (~(-13838))));
            int iUU3 = qd.UU();
            short s2 = (short) (((~(-10423)) & iUU3) | ((~iUU3) & (-10423)));
            int[] iArr = new int["\b@O\u0006\u0015^e\rv#\u0013\u0005\u0019\u007f~P#\u0001!\u001f\u0019\u000b\u001bs\u000b\u000fN~\u0011PaFwfE{!`\u0010u\u00194$@T\u007f\u001c%\u0001\u0001-\u0010".length()];
            Xr xr = new Xr("\b@O\u0006\u0015^e\rv#\u0013\u0005\u0019\u007f~P#\u0001!\u001f\u0019\u000b\u001bs\u000b\u000fN~\u0011PaFwfE{!`\u0010u\u00194$@T\u007f\u001c%\u0001\u0001-\u0010");
            short s3 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                short s4 = C0495yd.UU[s3 % C0495yd.UU.length];
                int i = s3 * s2;
                int i2 = s;
                while (i2 != 0) {
                    int i3 = i ^ i2;
                    i2 = (i & i2) << 1;
                    i = i3;
                }
                iArr[s3] = abstractC0283bUUU.kj(iBj - (s4 ^ i));
                s3 = (s3 & 1) + (s3 | 1);
            }
            new String(iArr, 0, s3);
        }
        String str3 = this.TAG;
        C0470xS.UU("\u001d\u001d\u007f\u0012'&\u0019", (short) (C0478xe.UU() ^ (-4656)));
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void onRequestPermissionResult(int i, String[] strArr, int[] iArr) throws JSONException {
        if (this.context != null) {
            int length = iArr.length;
            for (int i2 = 0; i2 < length; i2 = (i2 & 1) + (i2 | 1)) {
                if (iArr[i2] == -1) {
                    String str = this.TAG;
                    int iUU = C0478xe.UU();
                    short s = (short) (((~(-13189)) & iUU) | ((~iUU) & (-13189)));
                    int iUU2 = C0478xe.UU();
                    short s2 = (short) (((~(-6383)) & iUU2) | ((~iUU2) & (-6383)));
                    int[] iArr2 = new int["\t\u001f-)&12)00b\b*40--j".length()];
                    Xr xr = new Xr("\t\u001f-)&12)00b\b*40--j");
                    int i3 = 0;
                    while (xr.zm()) {
                        int iHm = xr.hm();
                        AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                        int iBj = abstractC0283bUUU.bj(iHm) - ((s & i3) + (s | i3));
                        iArr2[i3] = abstractC0283bUUU.kj((iBj & s2) + (iBj | s2));
                        i3++;
                    }
                    LOG.d(str, new String(iArr2, 0, i3));
                    this.context.sendPluginResult(new PluginResult(PluginResult.Status.ILLEGAL_ACCESS_EXCEPTION));
                    return;
                }
            }
            this.context.sendPluginResult(new PluginResult(PluginResult.Status.OK));
        }
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void onResume(boolean z) {
        super.onPause(z);
        if (hasPermisssion()) {
            try {
                this.mFusedLocationClient.requestLocationUpdates(this.mLocationRequest, this.mLocationCallback, Looper.myLooper());
            } catch (Exception e) {
                String str = this.TAG;
                int iUU = GZ.UU();
                short s = (short) (((~28849) & iUU) | ((~iUU) & 28849));
                int iUU2 = GZ.UU();
                TL.JU("\u001c:M@{\u0003cW\u0017i*}\u0010o\u0010?j)b(wzT\u0002L=~n2%,xWFV\u0001ug}q0\u0010!F\u001bU+'\u0005%\u0006\u000e\u0010", s, (short) (((~17407) & iUU2) | ((~iUU2) & 17407)));
            }
        }
        String str2 = this.TAG;
        C0520zr.VU(" mc\u0017\u0005)\rm", (short) (qd.UU() ^ (-30595)));
    }

    @Override // org.apache.cordova.CordovaPlugin
    protected void pluginInitialize() {
        super.pluginInitialize();
        this.mFusedLocationClient = LocationServices.getFusedLocationProviderClient((Activity) this.f221cordova.getActivity());
        this.mLocationCallback = new LocationCallback() { // from class: org.apache.cordova.geolocation.Geolocation.1
            @Override // com.google.android.gms.location.LocationCallback
            public void onLocationResult(LocationResult locationResult) {
                super.onLocationResult(locationResult);
                if (locationResult.getLastLocation() != null) {
                    Geolocation.this.mLocation = locationResult.getLastLocation();
                    String str = Geolocation.this.TAG;
                    short sUU = (short) (GZ.UU() ^ 28368);
                    int[] iArr = new int["%#\u007f\"\u0015\u0012$\u0018\u001d\u001b}\u0010\u001d\u001e\u0014\u001b_".length()];
                    Xr xr = new Xr("%#\u007f\"\u0015\u0012$\u0018\u001d\u001b}\u0010\u001d\u001e\u0014\u001b_");
                    int i = 0;
                    while (xr.zm()) {
                        int iHm = xr.hm();
                        AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                        int i2 = sUU + sUU;
                        iArr[i] = abstractC0283bUUU.kj((i2 & i) + (i2 | i) + abstractC0283bUUU.bj(iHm));
                        i = (i & 1) + (i | 1);
                    }
                    String str2 = new String(iArr, 0, i) + Geolocation.this.mLocation;
                }
            }
        };
        LocationRequest locationRequest = new LocationRequest();
        this.mLocationRequest = locationRequest;
        locationRequest.setInterval(10000L);
        this.mLocationRequest.setFastestInterval(5000L);
        this.mLocationRequest.setPriority(100);
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void requestPermissions(int i) {
        PermissionHelper.requestPermissions(this, i, this.permissions);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v70, types: [int] */
    /* JADX WARN: Type inference failed for: r3v0, types: [org.json.JSONObject] */
    public JSONObject returnLocationJSON(Location location) throws JSONException {
        ?? jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            int iUU = C0333iU.UU();
            short s = (short) (((~15223) & iUU) | ((~iUU) & 15223));
            int[] iArr = new int["8,>2<<**".length()];
            Xr xr = new Xr("8,>2<<**");
            int i = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                iArr[i] = abstractC0283bUUU.kj(s + i + abstractC0283bUUU.bj(iHm));
                i++;
            }
            jSONObject2.put(new String(iArr, 0, i), location.getLatitude());
            int iUU2 = Bf.UU();
            jSONObject2.put(C0317gZ.KU("\u001b\u001d\u001b\u0013\u0014\u001e\u001e\f\f", (short) (((~(-15367)) & iUU2) | ((~iUU2) & (-15367)))), location.getLongitude());
            int iUU3 = Xe.UU();
            jSONObject.put(C0300eb.QU("?JMO<J", (short) (((~(-20741)) & iUU3) | ((~iUU3) & (-20741)))), jSONObject2);
            int iUU4 = Bf.UU();
            short s2 = (short) ((iUU4 | (-23628)) & ((~iUU4) | (~(-23628))));
            short sUU = (short) (Bf.UU() ^ (-29776));
            int[] iArr2 = new int["\u0015\u001f&\u001a$$\u0012\u0012".length()];
            Xr xr2 = new Xr("\u0015\u001f&\u001a$$\u0012\u0012");
            int i2 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj = abstractC0283bUUU2.bj(iHm2);
                short s3 = s2;
                int i3 = i2;
                while (i3 != 0) {
                    int i4 = s3 ^ i3;
                    i3 = (s3 & i3) << 1;
                    s3 = i4 == true ? 1 : 0;
                }
                iArr2[i2] = abstractC0283bUUU2.kj(((s3 & iBj) + (s3 | iBj)) - sUU);
                i2++;
            }
            Float fValueOf = null;
            jSONObject.put(new String(iArr2, 0, i2), location.hasAltitude() ? Double.valueOf(location.getAltitude()) : null);
            int iUU5 = Bf.UU();
            short s4 = (short) ((iUU5 | (-6367)) & ((~iUU5) | (~(-6367))));
            int[] iArr3 = new int["\"%&97'*A".length()];
            Xr xr3 = new Xr("\"%&97'*A");
            int i5 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                int i6 = (s4 & s4) + (s4 | s4) + s4;
                iArr3[i5] = abstractC0283bUUU3.kj(abstractC0283bUUU3.bj(iHm3) - ((i6 & i5) + (i6 | i5)));
                int i7 = 1;
                while (i7 != 0) {
                    int i8 = i5 ^ i7;
                    i7 = (i5 & i7) << 1;
                    i5 = i8;
                }
            }
            jSONObject.put(new String(iArr3, 0, i5), location.getAccuracy());
            String strGU = C0388nq.GU("|xsuy}u", (short) (Xe.UU() ^ (-10461)), (short) (Xe.UU() ^ (-3689)));
            if (location.hasBearing() && location.hasSpeed()) {
                fValueOf = Float.valueOf(location.getBearing());
            }
            jSONObject.put(strGU, fValueOf);
            int iUU6 = C0478xe.UU();
            short s5 = (short) (((~(-10246)) & iUU6) | ((~iUU6) & (-10246)));
            int[] iArr4 = new int["7'/3(/;A".length()];
            Xr xr4 = new Xr("7'/3(/;A");
            int i9 = 0;
            while (xr4.zm()) {
                int iHm4 = xr4.hm();
                AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                int i10 = (s5 & s5) + (s5 | s5);
                iArr4[i9] = abstractC0283bUUU4.kj(abstractC0283bUUU4.bj(iHm4) - ((i10 & i9) + (i10 | i9)));
                i9++;
            }
            jSONObject.put(new String(iArr4, 0, i9), location.getSpeed());
            int iUU7 = ZK.UU();
            short s6 = (short) (((~25783) & iUU7) | ((~iUU7) & 25783));
            int iUU8 = ZK.UU();
            short s7 = (short) (((~4550) & iUU8) | ((~iUU8) & 4550));
            int[] iArr5 = new int["\fvhb\u000f1='G".length()];
            Xr xr5 = new Xr("\fvhb\u000f1='G");
            short s8 = 0;
            while (xr5.zm()) {
                int iHm5 = xr5.hm();
                AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                int iBj2 = abstractC0283bUUU5.bj(iHm5);
                short s9 = C0495yd.UU[s8 % C0495yd.UU.length];
                int i11 = (s6 & s6) + (s6 | s6);
                int i12 = s8 * s7;
                int i13 = (i11 & i12) + (i11 | i12);
                int i14 = (s9 | i13) & ((~s9) | (~i13));
                while (iBj2 != 0) {
                    int i15 = i14 ^ iBj2;
                    iBj2 = (i14 & iBj2) << 1;
                    i14 = i15;
                }
                iArr5[s8] = abstractC0283bUUU5.kj(i14);
                s8 = (s8 & 1) + (s8 | 1);
            }
            jSONObject.put(new String(iArr5, 0, s8), location.getTime());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }
}
