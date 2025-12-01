package org.apache.cordova;

import java.util.Arrays;
import org.json.JSONException;
import qe.AbstractC0283bU;
import qe.C0478xe;
import qe.KK;
import qe.ServiceConnectionC0361kT;
import qe.TL;
import qe.Xr;
import qe.ZK;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class PermissionHelper {
    private static final String LOG_TAG;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [int] */
    static {
        int i = (1148296657 | 1964790699) & ((~1148296657) | (~1964790699));
        int i2 = (i | 829262028) & ((~i) | (~829262028));
        int iUU = ZK.UU();
        short s = (short) (((~i2) & iUU) | ((~iUU) & i2));
        int[] iArr = new int["<im`lt`PftpmxypwwRpx}s\u0002".length()];
        Xr xr = new Xr("<im`lt`PftpmxypwwRpx}s\u0002");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s2] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (s + s2));
            s2 = (s2 & 1) + (s2 | 1);
        }
        LOG_TAG = new String(iArr, 0, s2);
    }

    private static void deliverPermissionResult(CordovaPlugin cordovaPlugin, int i, String[] strArr) {
        int[] iArr = new int[strArr.length];
        Arrays.fill(iArr, 0);
        try {
            cordovaPlugin.onRequestPermissionResult(i, strArr, iArr);
        } catch (JSONException e) {
            int iUU = C0478xe.UU();
            short s = (short) (((~(-10234)) & iUU) | ((~iUU) & (-10234)));
            int iUU2 = C0478xe.UU();
            String strXU = ServiceConnectionC0361kT.XU("\u000526)5=)\u0019/=96AB9@@\u001b9AF<J", s, (short) (((~(-1914)) & iUU2) | ((~iUU2) & (-1914))));
            int iUU3 = KK.UU();
            short s2 = (short) (((~(-7727)) & iUU3) | ((~iUU3) & (-7727)));
            int iUU4 = KK.UU();
            LOG.e(strXU, TL.JU("\tT\u0015D|d\u0010E\u0015I\u0010J\nn\u000b,j(\u001a!g\u001f^\u001fN\u0010J\u007f=7HqBm.j*T-]'\u0006\u0018?\u0010C~7\b", s2, (short) (((~(-30212)) & iUU4) | ((~iUU4) & (-30212)))), e);
        }
    }

    public static boolean hasPermission(CordovaPlugin cordovaPlugin, String str) {
        return cordovaPlugin.f221cordova.hasPermission(str);
    }

    public static void requestPermission(CordovaPlugin cordovaPlugin, int i, String str) {
        requestPermissions(cordovaPlugin, i, new String[]{str});
    }

    public static void requestPermissions(CordovaPlugin cordovaPlugin, int i, String[] strArr) {
        cordovaPlugin.f221cordova.requestPermissions(cordovaPlugin, i, strArr);
    }
}
