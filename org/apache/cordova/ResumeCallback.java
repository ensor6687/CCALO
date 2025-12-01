package org.apache.cordova;

import java.util.ArrayList;
import org.apache.cordova.PluginResult;
import org.json.JSONException;
import org.json.JSONObject;
import qe.AbstractC0283bU;
import qe.C0368kv;
import qe.C0470xS;
import qe.C0478xe;
import qe.C0495yd;
import qe.KK;
import qe.LK;
import qe.Lq;
import qe.QS;
import qe.Xe;
import qe.Xr;
import qe.qd;
import qe.uq;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class ResumeCallback extends CallbackContext {
    private final String TAG;
    private PluginManager pluginManager;
    private String serviceName;

    public ResumeCallback(String str, PluginManager pluginManager) {
        int iUU = C0478xe.UU();
        short s = (short) (((~(-16338)) & iUU) | ((~iUU) & (-16338)));
        int iUU2 = C0478xe.UU();
        short s2 = (short) (((~(-24500)) & iUU2) | ((~iUU2) & (-24500)));
        int[] iArr = new int["TFSTKB?<FE:89@".length()];
        Xr xr = new Xr("TFSTKB?<FE:89@");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s3 = s;
            int i2 = i;
            while (i2 != 0) {
                int i3 = s3 ^ i2;
                i2 = (s3 & i2) << 1;
                s3 = i3 == true ? 1 : 0;
            }
            iArr[i] = abstractC0283bUUU.kj((s3 + iBj) - s2);
            int i4 = 1;
            while (i4 != 0) {
                int i5 = i ^ i4;
                i4 = (i & i4) << 1;
                i = i5;
            }
        }
        super(new String(iArr, 0, i), null);
        int iUU3 = KK.UU();
        short s4 = (short) (((~(-6506)) & iUU3) | ((~iUU3) & (-6506)));
        int[] iArr2 = new int["^\f\u0010\u0003\u000f\u0017\u0003t\t\u0018\u001b\u0014\rk\u000b\u0017\u0018\u000f\u000f\u0012\u001b".length()];
        Xr xr2 = new Xr("^\f\u0010\u0003\u000f\u0017\u0003t\t\u0018\u001b\u0014\rk\u000b\u0017\u0018\u000f\u000f\u0012\u001b");
        int i6 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            int i7 = s4 + s4;
            int i8 = s4;
            while (i8 != 0) {
                int i9 = i7 ^ i8;
                i8 = (i7 & i8) << 1;
                i7 = i9;
            }
            int i10 = i6;
            while (i10 != 0) {
                int i11 = i7 ^ i10;
                i10 = (i7 & i10) << 1;
                i7 = i11;
            }
            iArr2[i6] = abstractC0283bUUU2.kj(iBj2 - i7);
            i6 = (i6 & 1) + (i6 | 1);
        }
        this.TAG = new String(iArr2, 0, i6);
        this.serviceName = str;
        this.pluginManager = pluginManager;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v66, types: [int] */
    /* JADX WARN: Type inference failed for: r6v0, types: [org.json.JSONObject] */
    @Override // org.apache.cordova.CallbackContext
    public void sendPluginResult(PluginResult pluginResult) throws JSONException {
        synchronized (this) {
            if (this.finished) {
                short sUU = (short) (Xe.UU() ^ (-15345));
                short sUU2 = (short) (Xe.UU() ^ (-30102));
                int[] iArr = new int["+VXISYC3ERSJA\u001e;ED978?".length()];
                Xr xr = new Xr("+VXISYC3ERSJA\u001e;ED978?");
                short s = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    int i = (sUU & s) + (sUU | s);
                    while (iBj != 0) {
                        int i2 = i ^ iBj;
                        iBj = (i & iBj) << 1;
                        i = i2;
                    }
                    int i3 = sUU2;
                    while (i3 != 0) {
                        int i4 = i ^ i3;
                        i3 = (i & i3) << 1;
                        i = i4;
                    }
                    iArr[s] = abstractC0283bUUU.kj(i);
                    int i5 = 1;
                    while (i5 != 0) {
                        int i6 = s ^ i5;
                        i5 = (s & i5) << 1;
                        s = i6 == true ? 1 : 0;
                    }
                }
                LOG.w(new String(iArr, 0, s), this.serviceName + C0470xS.bU(":|\u0011\u0012\u0004\r\u0011\u0016\b\bD\u001a\u0016G\u001c\u000f\u0019\u0010L\u000fN#\u0016\u0015\"\"\u0019U\u001a\u0019%&\u001d\u001d )^40a\u0015)8;4-\f+78//2;Z$8GJBKwP;N\u0016|", (short) (qd.UU() ^ (-14173))) + pluginResult.getMessage());
                return;
            }
            this.finished = true;
            ?? jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            int iUU = qd.UU();
            short s2 = (short) ((iUU | (-25513)) & ((~iUU) | (~(-25513))));
            short sUU3 = (short) (qd.UU() ^ (-18728));
            int[] iArr2 = new int["\fX@\u0017c%NBv4M\u000eB\u00148_\u0004".length()];
            Xr xr2 = new Xr("\fX@\u0017c%NBv4M\u000eB\u00148_\u0004");
            short s3 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                short s4 = C0495yd.UU[s3 % C0495yd.UU.length];
                int i7 = s2 + s2;
                int i8 = s3 * sUU3;
                int i9 = (i7 & i8) + (i7 | i8);
                int i10 = ((~i9) & s4) | ((~s4) & i9);
                while (iBj2 != 0) {
                    int i11 = i10 ^ iBj2;
                    iBj2 = (i10 & iBj2) << 1;
                    i10 = i11;
                }
                iArr2[s3] = abstractC0283bUUU2.kj(i10);
                s3 = (s3 & 1) + (s3 | 1);
            }
            try {
                jSONObject2.put(new String(iArr2, 0, s3), this.serviceName);
                int iUU2 = KK.UU();
                jSONObject2.put(uq.vU("\u0019\u0016 \u0013\u0016\u001c\u0002$\u0012&('", (short) ((iUU2 | (-11992)) & ((~iUU2) | (~(-11992))))), PluginResult.StatusMessages[pluginResult.getStatus()]);
                int iUU3 = KK.UU();
                String strQU = LK.qU("y('^RO", (short) ((iUU3 | (-26938)) & ((~iUU3) | (~(-26938)))), (short) (KK.UU() ^ (-1106)));
                short sUU4 = (short) (Xe.UU() ^ (-10593));
                int iUU4 = Xe.UU();
                jSONObject.put(strQU, C0368kv.BU("\u0002u\u0005\b\u0001y", sUU4, (short) ((iUU4 | (-18883)) & ((~iUU4) | (~(-18883))))));
                int iUU5 = KK.UU();
                jSONObject.put(QS.PU("|pxmqumWivwmt", (short) ((iUU5 | (-6503)) & ((~iUU5) | (~(-6503))))), jSONObject2);
            } catch (JSONException unused) {
                int iUU6 = KK.UU();
                String strXU = Lq.xU("\u001btk;X-\"D\u0003\u0003\u0005X\u007fY}h\u001e$L\u0015X", (short) ((iUU6 | (-23059)) & ((~iUU6) | (~(-23059)))));
                int iUU7 = KK.UU();
                short s5 = (short) ((iUU7 | (-20)) & ((~iUU7) | (~(-20))));
                int iUU8 = KK.UU();
                short s6 = (short) (((~(-23197)) & iUU8) | ((~iUU8) & (-23197)));
                int[] iArr3 = new int["\u0016\u00152k\u0006D#C{c\u0002fieM\u000b\u0010\"\u0013S3\rh~1$\u0017P0[73<#I\n@[;\u0018x\u001e>`2K;-B\u0003".length()];
                Xr xr3 = new Xr("\u0016\u00152k\u0006D#C{c\u0002fieM\u000b\u0010\"\u0013S3\rh~1$\u0017P0[73<#I\n@[;\u0018x\u001e>`2K;-B\u0003");
                int i12 = 0;
                while (xr3.zm()) {
                    int iHm3 = xr3.hm();
                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                    int iBj3 = abstractC0283bUUU3.bj(iHm3);
                    short s7 = C0495yd.UU[i12 % C0495yd.UU.length];
                    int i13 = i12 * s6;
                    int i14 = s5;
                    while (i14 != 0) {
                        int i15 = i13 ^ i14;
                        i14 = (i13 & i14) << 1;
                        i13 = i15;
                    }
                    iArr3[i12] = abstractC0283bUUU3.kj(iBj3 - (s7 ^ i13));
                    i12++;
                }
                LOG.e(strXU, new String(iArr3, 0, i12));
            }
            PluginResult pluginResult2 = new PluginResult(PluginResult.Status.OK, (JSONObject) jSONObject);
            ArrayList arrayList = new ArrayList();
            arrayList.add(pluginResult2);
            arrayList.add(pluginResult);
            PluginManager pluginManager = this.pluginManager;
            int iUU9 = C0478xe.UU();
            ((CoreAndroid) pluginManager.getPlugin(C0470xS.UU("=jnb?mdsqlh", (short) (((~(-1159)) & iUU9) | ((~iUU9) & (-1159)))))).sendResumeEvent(new PluginResult(PluginResult.Status.OK, arrayList));
        }
    }
}
