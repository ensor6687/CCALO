package org.apache.cordova;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.telephony.TelephonyManager;
import com.nimbusds.jose.jwk.JWKParameterNames;
import java.util.HashMap;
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
import qe.LX;
import qe.QS;
import qe.ServiceConnectionC0361kT;
import qe.TL;
import qe.XW;
import qe.Xe;
import qe.Xr;
import qe.ZK;
import qe.qd;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class CoreAndroid extends CordovaPlugin {
    public static final String PLUGIN_NAME;
    protected static final String TAG;
    public CallbackContext messageChannel;
    private final Object messageChannelLock = new Object();
    public PluginResult pendingPause;
    private PluginResult pendingResume;
    public BroadcastReceiver telephonyReceiver;

    /* renamed from: org.apache.cordova.CoreAndroid$2, reason: invalid class name */
    public class AnonymousClass2 implements Runnable {
        public AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CoreAndroid.this.webView.clearCache();
        }
    }

    /* renamed from: org.apache.cordova.CoreAndroid$3, reason: invalid class name */
    public class AnonymousClass3 implements Runnable {
        public AnonymousClass3() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CoreAndroid.this.webView.clearHistory();
        }
    }

    /* renamed from: org.apache.cordova.CoreAndroid$4, reason: invalid class name */
    public class AnonymousClass4 implements Runnable {
        public AnonymousClass4() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CoreAndroid.this.webView.backHistory();
        }
    }

    /* renamed from: org.apache.cordova.CoreAndroid$5, reason: invalid class name */
    public class AnonymousClass5 extends BroadcastReceiver {
        public AnonymousClass5() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v99, types: [int] */
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                String action = intent.getAction();
                int iUU = ZK.UU();
                short s = (short) ((iUU | 13524) & ((~iUU) | (~13524)));
                int[] iArr = new int["/=0?94,v?EH:@G}2ASELH\t(!55)D57!53".length()];
                Xr xr = new Xr("/=0?94,v?EH:@G}2ASELH\t(!55)D57!53");
                short s2 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    iArr[s2] = abstractC0283bUUU.kj(((s | s2) & ((~s) | (~s2))) + abstractC0283bUUU.bj(iHm));
                    int i = 1;
                    while (i != 0) {
                        int i2 = s2 ^ i;
                        i = (s2 & i) << 1;
                        s2 = i2 == true ? 1 : 0;
                    }
                }
                if (action.equals(new String(iArr, 0, s2))) {
                    int iUU2 = ZK.UU();
                    short s3 = (short) ((iUU2 | 3783) & ((~iUU2) | (~3783)));
                    short sUU = (short) (ZK.UU() ^ 3646);
                    int[] iArr2 = new int["\u001e\u001e\n\u001c\f".length()];
                    Xr xr2 = new Xr("\u001e\u001e\n\u001c\f");
                    int i3 = 0;
                    while (xr2.zm()) {
                        int iHm2 = xr2.hm();
                        AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                        int iBj = abstractC0283bUUU2.bj(iHm2);
                        int i4 = s3 + i3;
                        iArr2[i3] = abstractC0283bUUU2.kj(((i4 & iBj) + (i4 | iBj)) - sUU);
                        i3++;
                    }
                    String str = new String(iArr2, 0, i3);
                    if (intent.hasExtra(str)) {
                        String stringExtra = intent.getStringExtra(str);
                        boolean zEquals = stringExtra.equals(TelephonyManager.EXTRA_STATE_RINGING);
                        int iUU3 = C0333iU.UU();
                        short s4 = (short) ((iUU3 | 7044) & ((~iUU3) | (~7044)));
                        int[] iArr3 = new int["9+3-92::2".length()];
                        Xr xr3 = new Xr("9+3-92::2");
                        int i5 = 0;
                        while (xr3.zm()) {
                            int iHm3 = xr3.hm();
                            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                            int iBj2 = abstractC0283bUUU3.bj(iHm3);
                            short s5 = s4;
                            int i6 = s4;
                            while (i6 != 0) {
                                int i7 = s5 ^ i6;
                                i6 = (s5 & i6) << 1;
                                s5 = i7 == true ? 1 : 0;
                            }
                            int i8 = s5 + s4;
                            iArr3[i5] = abstractC0283bUUU3.kj(iBj2 - ((i8 & i5) + (i8 | i5)));
                            int i9 = 1;
                            while (i9 != 0) {
                                int i10 = i5 ^ i9;
                                i9 = (i5 & i9) << 1;
                                i5 = i10;
                            }
                        }
                        String str2 = new String(iArr3, 0, i5);
                        int iUU4 = C0478xe.UU();
                        String strGU = C0388nq.GU("/Z\\MW]G&TS", (short) (((~(-16212)) & iUU4) | ((~iUU4) & (-16212))), (short) (C0478xe.UU() ^ (-24566)));
                        if (zEquals) {
                            LOG.i(strGU, C0470xS.bU("m\u007f\b\u0002\u000e\u0007\u000f\u000f\u0007Bumsmpvp", (short) (Xe.UU() ^ (-10319))));
                            PluginManager pluginManager = CoreAndroid.this.webView.getPluginManager();
                            int iUU5 = Bf.UU();
                            short s6 = (short) ((iUU5 | (-18194)) & ((~iUU5) | (~(-18194))));
                            int iUU6 = Bf.UU();
                            short s7 = (short) (((~(-6155)) & iUU6) | ((~iUU6) & (-6155)));
                            int[] iArr4 = new int["%3\u001fwDRn".length()];
                            Xr xr4 = new Xr("%3\u001fwDRn");
                            short s8 = 0;
                            while (xr4.zm()) {
                                int iHm4 = xr4.hm();
                                AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                                int iBj3 = abstractC0283bUUU4.bj(iHm4);
                                short s9 = C0495yd.UU[s8 % C0495yd.UU.length];
                                int i11 = (s6 & s6) + (s6 | s6);
                                int i12 = s8 * s7;
                                while (i12 != 0) {
                                    int i13 = i11 ^ i12;
                                    i12 = (i11 & i12) << 1;
                                    i11 = i13;
                                }
                                iArr4[s8] = abstractC0283bUUU4.kj(((s9 | i11) & ((~s9) | (~i11))) + iBj3);
                                s8 = (s8 & 1) + (s8 | 1);
                            }
                            pluginManager.postMessage(str2, new String(iArr4, 0, s8));
                            return;
                        }
                        if (stringExtra.equals(TelephonyManager.EXTRA_STATE_OFFHOOK)) {
                            short sUU2 = (short) (KK.UU() ^ (-20969));
                            int[] iArr5 = new int["l|\u0003z\u0005{\u0002\u007fu/]SRSYXS".length()];
                            Xr xr5 = new Xr("l|\u0003z\u0005{\u0002\u007fu/]SRSYXS");
                            short s10 = 0;
                            while (xr5.zm()) {
                                int iHm5 = xr5.hm();
                                AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                                iArr5[s10] = abstractC0283bUUU5.kj(abstractC0283bUUU5.bj(iHm5) - ((sUU2 | s10) & ((~sUU2) | (~s10))));
                                int i14 = 1;
                                while (i14 != 0) {
                                    int i15 = s10 ^ i14;
                                    i14 = (s10 & i14) << 1;
                                    s10 = i15 == true ? 1 : 0;
                                }
                            }
                            LOG.i(strGU, new String(iArr5, 0, s10));
                            PluginManager pluginManager2 = CoreAndroid.this.webView.getPluginManager();
                            int iUU7 = ZK.UU();
                            pluginManager2.postMessage(str2, LK.qU("8Qb\u0017/P^", (short) (((~27926) & iUU7) | ((~iUU7) & 27926)), (short) (ZK.UU() ^ 7018)));
                            return;
                        }
                        if (stringExtra.equals(TelephonyManager.EXTRA_STATE_IDLE)) {
                            short sUU3 = (short) (C0333iU.UU() ^ 5768);
                            short sUU4 = (short) (C0333iU.UU() ^ 31526);
                            int[] iArr6 = new int["`rzt\u0001y\u0002\u0002y5_[d^".length()];
                            Xr xr6 = new Xr("`rzt\u0001y\u0002\u0002y5_[d^");
                            short s11 = 0;
                            while (xr6.zm()) {
                                int iHm6 = xr6.hm();
                                AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                                iArr6[s11] = abstractC0283bUUU6.kj((abstractC0283bUUU6.bj(iHm6) - ((sUU3 & s11) + (sUU3 | s11))) - sUU4);
                                int i16 = 1;
                                while (i16 != 0) {
                                    int i17 = s11 ^ i16;
                                    i16 = (s11 & i16) << 1;
                                    s11 = i17 == true ? 1 : 0;
                                }
                            }
                            LOG.i(strGU, new String(iArr6, 0, s11));
                            PluginManager pluginManager3 = CoreAndroid.this.webView.getPluginManager();
                            int iUU8 = ZK.UU();
                            short s12 = (short) (((~26600) & iUU8) | ((~iUU8) & 26600));
                            int[] iArr7 = new int[";5<4".length()];
                            Xr xr7 = new Xr(";5<4");
                            int i18 = 0;
                            while (xr7.zm()) {
                                int iHm7 = xr7.hm();
                                AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
                                int iBj4 = abstractC0283bUUU7.bj(iHm7);
                                int i19 = (s12 & s12) + (s12 | s12);
                                int i20 = (i19 & s12) + (i19 | s12);
                                int i21 = i18;
                                while (i21 != 0) {
                                    int i22 = i20 ^ i21;
                                    i21 = (i20 & i21) << 1;
                                    i20 = i22;
                                }
                                iArr7[i18] = abstractC0283bUUU7.kj((i20 & iBj4) + (i20 | iBj4));
                                i18 = (i18 & 1) + (i18 | 1);
                            }
                            pluginManager3.postMessage(str2, new String(iArr7, 0, i18));
                        }
                    }
                }
            }
        }
    }

    static {
        int i = (1930451747 | 1819031450) & ((~1930451747) | (~1819031450));
        TAG = LX.pU("\u0014e HqZ\u001f@_\u0013", (short) (GZ.UU() ^ (((~528236813) & i) | ((~i) & 528236813))), (short) (GZ.UU() ^ ((666180836 | 666177568) & ((~666180836) | (~666177568)))));
        int i2 = (6377575 | 1288815527) & ((~6377575) | (~1288815527));
        int i3 = (i2 | (-1286636268)) & ((~i2) | (~(-1286636268)));
        int iUU = Xe.UU();
        PLUGIN_NAME = C0470xS.UU("\u0002/3'\u00042)861-", (short) ((iUU | i3) & ((~iUU) | (~i3))));
    }

    public static Object getBuildConfigValue(Context context, String str) {
        int iUU = C0333iU.UU();
        short s = (short) (((~20266) & iUU) | ((~iUU) & 20266));
        short sUU = (short) (C0333iU.UU() ^ 16509);
        int[] iArr = new int["z(,\u001f+3\u001f\u007f01".length()];
        Xr xr = new Xr("z(,\u001f+3\u001f\u007f01");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm) - ((s & s2) + (s | s2));
            iArr[s2] = abstractC0283bUUU.kj((iBj & sUU) + (iBj | sUU));
            int i = 1;
            while (i != 0) {
                int i2 = s2 ^ i;
                i = (s2 & i) << 1;
                s2 = i2 == true ? 1 : 0;
            }
        }
        String str2 = new String(iArr, 0, s2);
        try {
            StringBuilder sbAppend = new StringBuilder().append(context.getClass().getPackage().getName());
            int iUU2 = C0333iU.UU();
            short s3 = (short) ((iUU2 | 18778) & ((~iUU2) | (~18778)));
            int iUU3 = C0333iU.UU();
            short s4 = (short) ((iUU3 | 1626) & ((~iUU3) | (~1626)));
            int[] iArr2 = new int["x#_z\u000b\u001e\"Tz\f\u001aA".length()];
            Xr xr2 = new Xr("x#_z\u000b\u001e\"Tz\f\u001aA");
            short s5 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                int i3 = s5 * s4;
                int i4 = (i3 | s3) & ((~i3) | (~s3));
                while (iBj2 != 0) {
                    int i5 = i4 ^ iBj2;
                    iBj2 = (i4 & iBj2) << 1;
                    i4 = i5;
                }
                iArr2[s5] = abstractC0283bUUU2.kj(i4);
                int i6 = 1;
                while (i6 != 0) {
                    int i7 = s5 ^ i6;
                    i6 = (s5 & i6) << 1;
                    s5 = i7 == true ? 1 : 0;
                }
            }
            return Class.forName(sbAppend.append(new String(iArr2, 0, s5)).toString()).getField(str).get(null);
        } catch (ClassNotFoundException e) {
            int iUU4 = Bf.UU();
            short s6 = (short) (((~(-7919)) & iUU4) | ((~iUU4) & (-7919)));
            int[] iArr3 = new int["~\u0017\r\r\u001a\u0012O#!P\u001b\u0018*T,\u001f\u001fX}0')$\u00021/*,-pg0|(\u007frv\u007f/p\u0007y\u007f\u00075\f\u0001\u000b\u00028\\hq[".length()];
            Xr xr3 = new Xr("~\u0017\r\r\u001a\u0012O#!P\u001b\u0018*T,\u001f\u001fX}0')$\u00021/*,-pg0|(\u007frv\u007f/p\u0007y\u007f\u00075\f\u0001\u000b\u00028\\hq[");
            int i8 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                int iBj3 = abstractC0283bUUU3.bj(iHm3);
                int i9 = ((~i8) & s6) | ((~s6) & i8);
                while (iBj3 != 0) {
                    int i10 = i9 ^ iBj3;
                    iBj3 = (i9 & iBj3) << 1;
                    i9 = i10;
                }
                iArr3[i8] = abstractC0283bUUU3.kj(i9);
                i8 = (i8 & 1) + (i8 | 1);
            }
            LOG.d(str2, new String(iArr3, 0, i8));
            e.printStackTrace();
            return null;
        } catch (IllegalAccessException e2) {
            short sUU2 = (short) (Xe.UU() ^ (-2344));
            int[] iArr4 = new int["Vxwopis&Fgfgts\u001fCu_`jmafd/\u0014?We\u0017b\u000e]^TX]\bH\u0006XXDEL\u007fSP>?@\b".length()];
            Xr xr4 = new Xr("Vxwopis&Fgfgts\u001fCu_`jmafd/\u0014?We\u0017b\u000e]^TX]\bH\u0006XXDEL\u007fSP>?@\b");
            int i11 = 0;
            while (xr4.zm()) {
                int iHm4 = xr4.hm();
                AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                int iBj4 = abstractC0283bUUU4.bj(iHm4);
                short s7 = sUU2;
                int i12 = i11;
                while (i12 != 0) {
                    int i13 = s7 ^ i12;
                    i12 = (s7 & i12) << 1;
                    s7 = i13 == true ? 1 : 0;
                }
                iArr4[i11] = abstractC0283bUUU4.kj((s7 & iBj4) + (s7 | iBj4));
                int i14 = 1;
                while (i14 != 0) {
                    int i15 = i11 ^ i14;
                    i14 = (i11 & i14) << 1;
                    i11 = i15;
                }
            }
            LOG.d(str2, new String(iArr4, 0, i11));
            e2.printStackTrace();
            return null;
        } catch (NoSuchFieldException unused) {
            StringBuilder sbAppend2 = new StringBuilder().append(str);
            int iUU5 = Bf.UU();
            short s8 = (short) ((iUU5 | (-15869)) & ((~iUU5) | (~(-15869))));
            int[] iArr5 = new int["$lu!nnr\u001d]\u001bpZd`Z\u0015Z\\W]T\u001d\u000e0TPMT\b`UZV\u0003DVIKB\u000bCM;=D<".length()];
            Xr xr5 = new Xr("$lu!nnr\u001d]\u001bpZd`Z\u0015Z\\W]T\u001d\u000e0TPMT\b`UZV\u0003DVIKB\u000bCM;=D<");
            int i16 = 0;
            while (xr5.zm()) {
                int iHm5 = xr5.hm();
                AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                int iBj5 = abstractC0283bUUU5.bj(iHm5);
                short s9 = s8;
                int i17 = s8;
                while (i17 != 0) {
                    int i18 = s9 ^ i17;
                    i17 = (s9 & i17) << 1;
                    s9 = i18 == true ? 1 : 0;
                }
                int i19 = i16;
                while (i19 != 0) {
                    int i20 = s9 ^ i19;
                    i19 = (s9 & i19) << 1;
                    s9 = i20 == true ? 1 : 0;
                }
                while (iBj5 != 0) {
                    int i21 = s9 ^ iBj5;
                    iBj5 = (s9 & iBj5) << 1;
                    s9 = i21 == true ? 1 : 0;
                }
                iArr5[i16] = abstractC0283bUUU5.kj(s9);
                i16 = (i16 & 1) + (i16 | 1);
            }
            LOG.d(str2, sbAppend2.append(new String(iArr5, 0, i16)).toString());
            return null;
        } catch (NullPointerException e3) {
            LOG.d(str2, C0520zr.VU("UOb\u007fPLU\ro\u0007\u007f%$Ez|JQ;F\n>qQkva;\f\u0004>\u001anO\u0004f\u000e.)\u0016\u0005\\>VfN\u0017K=c", (short) (C0478xe.UU() ^ (-1399))));
            e3.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [int] */
    private void initTelephonyReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        short sUU = (short) (GZ.UU() ^ 20883);
        int iUU = GZ.UU();
        short s = (short) (((~11726) & iUU) | ((~iUU) & 11726));
        int[] iArr = new int["gshuqjd-gkp`hm&XYi]b`\u001f@7=;1J==);+".length()];
        Xr xr = new Xr("gshuqjd-gkp`hm&XYi]b`\u001f@7=;1J==);+");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i = (sUU & s2) + (sUU | s2);
            while (iBj != 0) {
                int i2 = i ^ iBj;
                iBj = (i & iBj) << 1;
                i = i2;
            }
            iArr[s2] = abstractC0283bUUU.kj(i - s);
            s2 = (s2 & 1) + (s2 | 1);
        }
        intentFilter.addAction(new String(iArr, 0, s2));
        this.telephonyReceiver = new AnonymousClass5();
        this.webView.getContext().registerReceiver(this.telephonyReceiver, intentFilter);
    }

    private void sendEventMessage(String str) throws JSONException {
        int iUU = Xe.UU();
        String strKU = C0470xS.kU("\n7;.:B.\u000f?@", (short) (((~(-1753)) & iUU) | ((~iUU) & (-1753))));
        JSONObject jSONObject = new JSONObject();
        int iUU2 = KK.UU();
        short s = (short) ((iUU2 | (-27421)) & ((~iUU2) | (~(-27421))));
        int iUU3 = KK.UU();
        short s2 = (short) (((~(-114)) & iUU3) | ((~iUU3) & (-114)));
        int[] iArr = new int["EFVJOM".length()];
        Xr xr = new Xr("EFVJOM");
        short s3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i = s + s3;
            int i2 = (i & iBj) + (i | iBj);
            iArr[s3] = abstractC0283bUUU.kj((i2 & s2) + (i2 | s2));
            int i3 = 1;
            while (i3 != 0) {
                int i4 = s3 ^ i3;
                i3 = (s3 & i3) << 1;
                s3 = i4 == true ? 1 : 0;
            }
        }
        try {
            jSONObject.put(new String(iArr, 0, s3), str);
        } catch (JSONException e) {
            int iUU4 = Xe.UU();
            LOG.e(strKU, C0470xS.bU("\u0012.7;55qGCt9I=:N@{BTDNU\u0002PIXYHON", (short) ((iUU4 | (-6229)) & ((~iUU4) | (~(-6229))))), e);
        }
        PluginResult pluginResult = new PluginResult(PluginResult.Status.OK, jSONObject);
        if (this.messageChannel != null) {
            sendEventMessage(pluginResult);
            return;
        }
        short sUU = (short) (qd.UU() ^ (-19182));
        int iUU5 = qd.UU();
        LOG.i(strKU, XW.jU("E\bR\u0016\u0016|\u000b3=]\u0012d)Qww)k/L\u001aY1%<x73$NGe!JY6M(=]v\u0010r;%F\u001c>\u0003A\u0014\u000eahMG\u0012", sUU, (short) (((~(-4667)) & iUU5) | ((~iUU5) & (-4667)))) + str);
        short sUU2 = (short) (ZK.UU() ^ 27422);
        int[] iArr2 = new int["-\u001d0-&".length()];
        Xr xr2 = new Xr("-\u001d0-&");
        int i5 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            iArr2[i5] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - ((sUU2 | i5) & ((~sUU2) | (~i5))));
            i5++;
        }
        if (new String(iArr2, 0, i5).equals(str)) {
            this.pendingPause = pluginResult;
            return;
        }
        int iUU6 = Xe.UU();
        if (LK.qU("gU@?\f\u0011", (short) (((~(-4595)) & iUU6) | ((~iUU6) & (-4595))), (short) (Xe.UU() ^ (-31088))).equals(str)) {
            this.pendingPause = null;
        }
    }

    private void sendEventMessage(PluginResult pluginResult) {
        pluginResult.setKeepCallback(true);
        CallbackContext callbackContext = this.messageChannel;
        if (callbackContext != null) {
            callbackContext.sendPluginResult(pluginResult);
        }
    }

    public void backHistory() {
        this.f221cordova.getActivity().runOnUiThread(new AnonymousClass4());
    }

    public void clearCache() {
        this.f221cordova.getActivity().runOnUiThread(new AnonymousClass2());
    }

    public void clearHistory() {
        this.f221cordova.getActivity().runOnUiThread(new AnonymousClass3());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v109, types: [int] */
    /* JADX WARN: Type inference failed for: r0v262, types: [int] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [org.apache.cordova.CallbackContext] */
    /* JADX WARN: Type inference failed for: r4v3, types: [org.apache.cordova.CallbackContext] */
    /* JADX WARN: Type inference failed for: r4v4, types: [qe.bU] */
    @Override // org.apache.cordova.CordovaPlugin
    public boolean execute(String str, JSONArray jSONArray, CallbackContext callbackContext) throws JSONException {
        boolean z;
        boolean z2;
        PluginResult.Status status = PluginResult.Status.OK;
        ?? UU = "JTNK]/NQWU";
        int iUU = Bf.UU();
        short s = (short) ((iUU | (-7328)) & ((~iUU) | (~(-7328))));
        int iUU2 = Bf.UU();
        short s2 = (short) (((~(-13457)) & iUU2) | ((~iUU2) & (-13457)));
        int[] iArr = new int["JTNK]/NQWU".length()];
        Xr xr = new Xr("JTNK]/NQWU");
        short s3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            UU = AbstractC0283bU.UU(iHm);
            iArr[s3] = UU.kj((UU.bj(iHm) - ((s & s3) + (s | s3))) - s2);
            int i = 1;
            while (i != 0) {
                int i2 = s3 ^ i;
                i = (s3 & i) << 1;
                s3 = i2 == true ? 1 : 0;
            }
        }
        try {
            UU = callbackContext;
            if (str.equals(new String(iArr, 0, s3))) {
                this.f221cordova.getActivity().runOnUiThread(new AnonymousClass2());
            } else {
                int iUU3 = ZK.UU();
                if (str.equals(QS.PU(", &-", (short) (((~30254) & iUU3) | ((~iUU3) & 30254))))) {
                    this.f221cordova.getActivity().runOnUiThread(new Runnable() { // from class: org.apache.cordova.CoreAndroid.1
                        @Override // java.lang.Runnable
                        public void run() {
                            PluginManager pluginManager = CoreAndroid.this.webView.getPluginManager();
                            int iUU4 = Xe.UU();
                            short s4 = (short) (((~(-30049)) & iUU4) | ((~iUU4) & (-30049)));
                            int[] iArr2 = new int["2.&*)\u001f+".length()];
                            Xr xr2 = new Xr("2.&*)\u001f+");
                            short s5 = 0;
                            while (xr2.zm()) {
                                int iHm2 = xr2.hm();
                                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm2);
                                iArr2[s5] = abstractC0283bUUU.kj((s4 & s5) + (s4 | s5) + abstractC0283bUUU.bj(iHm2));
                                int i3 = 1;
                                while (i3 != 0) {
                                    int i4 = s5 ^ i3;
                                    i3 = (s5 & i3) << 1;
                                    s5 = i4 == true ? 1 : 0;
                                }
                            }
                            String str2 = new String(iArr2, 0, s5);
                            int iUU5 = C0333iU.UU();
                            short s6 = (short) ((iUU5 | 23677) & ((~iUU5) | (~23677)));
                            int[] iArr3 = new int["  \u001a\u001a".length()];
                            Xr xr3 = new Xr("  \u001a\u001a");
                            int i5 = 0;
                            while (xr3.zm()) {
                                int iHm3 = xr3.hm();
                                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm3);
                                int i6 = s6 + s6;
                                iArr3[i5] = abstractC0283bUUU2.kj((i6 & i5) + (i6 | i5) + abstractC0283bUUU2.bj(iHm3));
                                int i7 = 1;
                                while (i7 != 0) {
                                    int i8 = i5 ^ i7;
                                    i7 = (i5 & i7) << 1;
                                    i5 = i8;
                                }
                            }
                            pluginManager.postMessage(str2, new String(iArr3, 0, i5));
                        }
                    });
                } else {
                    int iUU4 = qd.UU();
                    short s4 = (short) (((~(-21521)) & iUU4) | ((~iUU4) & (-21521)));
                    int[] iArr2 = new int["t(Jn\u0011s[".length()];
                    Xr xr2 = new Xr("t(Jn\u0011s[");
                    int i3 = 0;
                    while (xr2.zm()) {
                        int iHm2 = xr2.hm();
                        AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm2);
                        int iBj = abstractC0283bUUU.bj(iHm2);
                        short s5 = C0495yd.UU[i3 % C0495yd.UU.length];
                        short s6 = s4;
                        int i4 = s4;
                        while (i4 != 0) {
                            int i5 = s6 ^ i4;
                            i4 = (s6 & i4) << 1;
                            s6 = i5 == true ? 1 : 0;
                        }
                        int i6 = s5 ^ (s6 + i3);
                        while (iBj != 0) {
                            int i7 = i6 ^ iBj;
                            iBj = (i6 & iBj) << 1;
                            i6 = i7;
                        }
                        iArr2[i3] = abstractC0283bUUU.kj(i6);
                        i3++;
                    }
                    if (str.equals(new String(iArr2, 0, i3))) {
                        String string = jSONArray.getString(0);
                        JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(1);
                        int iUU5 = KK.UU();
                        short s7 = (short) ((iUU5 | (-5529)) & ((~iUU5) | (~(-5529))));
                        int iUU6 = KK.UU();
                        String strPU = LX.pU("a9+", s7, (short) ((iUU6 | (-6907)) & ((~iUU6) | (~(-6907)))));
                        int iUU7 = qd.UU();
                        StringBuilder sbAppend = new StringBuilder(C0470xS.UU("l\u001d\u001e\\\u001c \u0013\u0017\t'\"^", (short) (((~(-24875)) & iUU7) | ((~iUU7) & (-24875))))).append(string);
                        int iUU8 = C0478xe.UU();
                        short s8 = (short) (((~(-7944)) & iUU8) | ((~iUU8) & (-7944)));
                        int iUU9 = C0478xe.UU();
                        StringBuilder sbAppend2 = sbAppend.append(ServiceConnectionC0361kT.XU("$", s8, (short) (((~(-7806)) & iUU9) | ((~iUU9) & (-7806))))).append(jSONObjectOptJSONObject);
                        short sUU = (short) (C0478xe.UU() ^ (-11619));
                        int iUU10 = C0478xe.UU();
                        LOG.d(strPU, sbAppend2.append(TL.JU(JWKParameterNames.RSA_EXPONENT, sUU, (short) (((~(-14357)) & iUU10) | ((~iUU10) & (-14357))))).toString());
                        HashMap map = new HashMap();
                        int i8 = 0;
                        if (jSONObjectOptJSONObject != null) {
                            JSONArray jSONArrayNames = jSONObjectOptJSONObject.names();
                            int i9 = 0;
                            z = false;
                            z2 = false;
                            while (i8 < jSONArrayNames.length()) {
                                String string2 = jSONArrayNames.getString(i8);
                                int iUU11 = ZK.UU();
                                short s9 = (short) ((iUU11 | 7520) & ((~iUU11) | (~7520)));
                                int[] iArr3 = new int["0l\u00036".length()];
                                Xr xr3 = new Xr("0l\u00036");
                                int i10 = 0;
                                while (xr3.zm()) {
                                    int iHm3 = xr3.hm();
                                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm3);
                                    int iBj2 = abstractC0283bUUU2.bj(iHm3);
                                    short s10 = C0495yd.UU[i10 % C0495yd.UU.length];
                                    short s11 = s9;
                                    int i11 = i10;
                                    while (i11 != 0) {
                                        int i12 = s11 ^ i11;
                                        i11 = (s11 & i11) << 1;
                                        s11 = i12 == true ? 1 : 0;
                                    }
                                    iArr3[i10] = abstractC0283bUUU2.kj(iBj2 - (((~s11) & s10) | ((~s10) & s11)));
                                    i10++;
                                }
                                if (string2.equals(new String(iArr3, 0, i10))) {
                                    i9 = jSONObjectOptJSONObject.getInt(string2);
                                } else {
                                    short sUU2 = (short) (Bf.UU() ^ (-9201));
                                    int[] iArr4 = new int["\"\"\u0016\u001e\u0014&!\u0011\u001d\u0018\n\u0014".length()];
                                    Xr xr4 = new Xr("\"\"\u0016\u001e\u0014&!\u0011\u001d\u0018\n\u0014");
                                    short s12 = 0;
                                    while (xr4.zm()) {
                                        int iHm4 = xr4.hm();
                                        AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm4);
                                        int iBj3 = abstractC0283bUUU3.bj(iHm4);
                                        int i13 = sUU2 + s12;
                                        iArr4[s12] = abstractC0283bUUU3.kj((i13 & iBj3) + (i13 | iBj3));
                                        s12 = (s12 & 1) + (s12 | 1);
                                    }
                                    if (string2.equalsIgnoreCase(new String(iArr4, 0, s12))) {
                                        z = jSONObjectOptJSONObject.getBoolean(string2);
                                    } else {
                                        int iUU12 = ZK.UU();
                                        short s13 = (short) ((iUU12 | 1820) & ((~iUU12) | (~1820)));
                                        int[] iArr5 = new int["AIA<LAAJJDFL".length()];
                                        Xr xr5 = new Xr("AIA<LAAJJDFL");
                                        int i14 = 0;
                                        while (xr5.zm()) {
                                            int iHm5 = xr5.hm();
                                            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm5);
                                            int iBj4 = abstractC0283bUUU4.bj(iHm5);
                                            int i15 = (s13 & s13) + (s13 | s13) + i14;
                                            iArr5[i14] = abstractC0283bUUU4.kj((i15 & iBj4) + (i15 | iBj4));
                                            int i16 = 1;
                                            while (i16 != 0) {
                                                int i17 = i14 ^ i16;
                                                i16 = (i14 & i16) << 1;
                                                i14 = i17;
                                            }
                                        }
                                        if (string2.equalsIgnoreCase(new String(iArr5, 0, i14))) {
                                            z2 = jSONObjectOptJSONObject.getBoolean(string2);
                                        } else {
                                            Object obj = jSONObjectOptJSONObject.get(string2);
                                            if (obj != null) {
                                                if (obj.getClass().equals(String.class)) {
                                                    map.put(string2, (String) obj);
                                                } else if (obj.getClass().equals(Boolean.class)) {
                                                    map.put(string2, (Boolean) obj);
                                                } else if (obj.getClass().equals(Integer.class)) {
                                                    map.put(string2, (Integer) obj);
                                                }
                                            }
                                        }
                                    }
                                }
                                int i18 = 1;
                                while (i18 != 0) {
                                    int i19 = i8 ^ i18;
                                    i18 = (i8 & i18) << 1;
                                    i8 = i19;
                                }
                            }
                            i8 = i9;
                        } else {
                            z = false;
                            z2 = false;
                        }
                        if (i8 > 0) {
                            try {
                                synchronized (this) {
                                    wait(i8);
                                }
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                        }
                        this.webView.showWebPage(string, z, z2, map);
                    } else {
                        int iUU13 = GZ.UU();
                        short s14 = (short) (((~11936) & iUU13) | ((~iUU13) & 11936));
                        int[] iArr6 = new int["-,:0+3\u0014837)G:".length()];
                        Xr xr6 = new Xr("-,:0+3\u0014837)G:");
                        short s15 = 0;
                        while (xr6.zm()) {
                            int iHm6 = xr6.hm();
                            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm6);
                            int iBj5 = abstractC0283bUUU5.bj(iHm6);
                            int i20 = (s14 | s15) & ((~s14) | (~s15));
                            iArr6[s15] = abstractC0283bUUU5.kj((i20 & iBj5) + (i20 | iBj5));
                            int i21 = 1;
                            while (i21 != 0) {
                                int i22 = s15 ^ i21;
                                i21 = (s15 & i21) << 1;
                                s15 = i22 == true ? 1 : 0;
                            }
                        }
                        if (!str.equals(new String(iArr6, 0, s15))) {
                            int iUU14 = Xe.UU();
                            short s16 = (short) (((~(-10865)) & iUU14) | ((~iUU14) & (-10865)));
                            int iUU15 = Xe.UU();
                            if (str.equals(C0290cX.uU("GOGBR'GPPJLR", s16, (short) ((iUU15 | (-12314)) & ((~iUU15) | (~(-12314))))))) {
                                this.f221cordova.getActivity().runOnUiThread(new AnonymousClass3());
                            } else {
                                int iUU16 = qd.UU();
                                if (str.equals(C0470xS.kU("\u0012\u0012\u0015\u001e{\u001e)+'+3", (short) (((~(-1140)) & iUU16) | ((~iUU16) & (-1140)))))) {
                                    this.f221cordova.getActivity().runOnUiThread(new AnonymousClass4());
                                } else {
                                    int iUU17 = KK.UU();
                                    short s17 = (short) (((~(-10146)) & iUU17) | ((~iUU17) & (-10146)));
                                    int iUU18 = KK.UU();
                                    short s18 = (short) (((~(-31773)) & iUU18) | ((~iUU18) & (-31773)));
                                    int[] iArr7 = new int["tzhtsicc?qonhf".length()];
                                    Xr xr7 = new Xr("tzhtsicc?qonhf");
                                    int i23 = 0;
                                    while (xr7.zm()) {
                                        int iHm7 = xr7.hm();
                                        AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm7);
                                        int iBj6 = abstractC0283bUUU6.bj(iHm7);
                                        short s19 = s17;
                                        int i24 = i23;
                                        while (i24 != 0) {
                                            int i25 = s19 ^ i24;
                                            i24 = (s19 & i24) << 1;
                                            s19 = i25 == true ? 1 : 0;
                                        }
                                        while (iBj6 != 0) {
                                            int i26 = s19 ^ iBj6;
                                            iBj6 = (s19 & iBj6) << 1;
                                            s19 = i26 == true ? 1 : 0;
                                        }
                                        iArr7[i23] = abstractC0283bUUU6.kj(s19 + s18);
                                        i23++;
                                    }
                                    if (str.equals(new String(iArr7, 0, i23))) {
                                        String string3 = jSONArray.getString(0);
                                        boolean z3 = jSONArray.getBoolean(1);
                                        int iUU19 = C0333iU.UU();
                                        short s20 = (short) (((~25768) & iUU19) | ((~iUU19) & 25768));
                                        int[] iArr8 = new int["\u0019IJ".length()];
                                        Xr xr8 = new Xr("\u0019IJ");
                                        int i27 = 0;
                                        while (xr8.zm()) {
                                            int iHm8 = xr8.hm();
                                            AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm8);
                                            int i28 = s20 + s20;
                                            iArr8[i27] = abstractC0283bUUU7.kj(abstractC0283bUUU7.bj(iHm8) - ((i28 & i27) + (i28 | i27)));
                                            i27++;
                                        }
                                        String str2 = new String(iArr8, 0, i27);
                                        int iUU20 = KK.UU();
                                        LOG.i(str2, XW.jU("H![t\u0016\u001db:\u001d,>^WRy,%\rT-'<en\u0018minN$g\u001a(\n\u001b${]\u0007\u001e\u0016\u0004\u0013\u000fg\u0018b\bC'\u0011\u001f)D;iaOyN\u000f~i\t\nIEI*BBdkm\u0011)\u0007\u0006\b\u001a\u0003vN,Vz\u0007~U\u0004'\u0013", (short) ((iUU20 | (-6316)) & ((~iUU20) | (~(-6316)))), (short) (KK.UU() ^ (-13800))));
                                        int iUU21 = C0333iU.UU();
                                        short s21 = (short) (((~13046) & iUU21) | ((~iUU21) & 13046));
                                        int[] iArr9 = new int["\u001b\u0015\u000f\u0019\u0016\u000f\u001c\u0018".length()];
                                        Xr xr9 = new Xr("\u001b\u0015\u000f\u0019\u0016\u000f\u001c\u0018");
                                        short s22 = 0;
                                        while (xr9.zm()) {
                                            int iHm9 = xr9.hm();
                                            AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm9);
                                            iArr9[s22] = abstractC0283bUUU8.kj(abstractC0283bUUU8.bj(iHm9) - (s21 ^ s22));
                                            int i29 = 1;
                                            while (i29 != 0) {
                                                int i30 = s22 ^ i29;
                                                i29 = (s22 & i29) << 1;
                                                s22 = i30 == true ? 1 : 0;
                                            }
                                        }
                                        if (string3.equals(new String(iArr9, 0, s22))) {
                                            this.webView.setButtonPlumbedToJs(24, z3);
                                        } else {
                                            int iUU22 = Bf.UU();
                                            if (string3.equals(LK.qU("R\u001c\u000b&\u0010QB_iZ", (short) ((iUU22 | (-3896)) & ((~iUU22) | (~(-3896)))), (short) (Bf.UU() ^ (-22858))))) {
                                                this.webView.setButtonPlumbedToJs(25, z3);
                                            } else if (string3.equals(C0368kv.BU("0)3;)==>::", (short) (GZ.UU() ^ 16651), (short) (GZ.UU() ^ 10786)))) {
                                                this.webView.setButtonPlumbedToJs(82, z3);
                                            }
                                        }
                                    } else {
                                        int iUU23 = GZ.UU();
                                        short s23 = (short) ((iUU23 | 26235) & ((~iUU23) | (~26235)));
                                        int[] iArr10 = new int["TZHTSICC\u001f=>E;MKJDB".length()];
                                        Xr xr10 = new Xr("TZHTSICC\u001f=>E;MKJDB");
                                        int i31 = 0;
                                        while (xr10.zm()) {
                                            int iHm10 = xr10.hm();
                                            AbstractC0283bU abstractC0283bUUU9 = AbstractC0283bU.UU(iHm10);
                                            int iBj7 = abstractC0283bUUU9.bj(iHm10);
                                            short s24 = s23;
                                            int i32 = s23;
                                            while (i32 != 0) {
                                                int i33 = s24 ^ i32;
                                                i32 = (s24 & i32) << 1;
                                                s24 = i33 == true ? 1 : 0;
                                            }
                                            int i34 = s23;
                                            while (i34 != 0) {
                                                int i35 = s24 ^ i34;
                                                i34 = (s24 & i34) << 1;
                                                s24 = i35 == true ? 1 : 0;
                                            }
                                            int i36 = i31;
                                            while (i36 != 0) {
                                                int i37 = s24 ^ i36;
                                                i36 = (s24 & i36) << 1;
                                                s24 = i37 == true ? 1 : 0;
                                            }
                                            iArr10[i31] = abstractC0283bUUU9.kj(s24 + iBj7);
                                            i31++;
                                        }
                                        if (str.equals(new String(iArr10, 0, i31))) {
                                            boolean z4 = jSONArray.getBoolean(0);
                                            int iUU24 = KK.UU();
                                            short s25 = (short) (((~(-30970)) & iUU24) | ((~iUU24) & (-30970)));
                                            int[] iArr11 = new int["NW%".length()];
                                            Xr xr11 = new Xr("NW%");
                                            int i38 = 0;
                                            while (xr11.zm()) {
                                                int iHm11 = xr11.hm();
                                                AbstractC0283bU abstractC0283bUUU10 = AbstractC0283bU.UU(iHm11);
                                                int iBj8 = abstractC0283bUUU10.bj(iHm11);
                                                short s26 = C0495yd.UU[i38 % C0495yd.UU.length];
                                                int i39 = (s25 & s25) + (s25 | s25);
                                                int i40 = (i39 & i38) + (i39 | i38);
                                                iArr11[i38] = abstractC0283bUUU10.kj(((s26 | i40) & ((~s26) | (~i40))) + iBj8);
                                                int i41 = 1;
                                                while (i41 != 0) {
                                                    int i42 = i38 ^ i41;
                                                    i41 = (i38 & i41) << 1;
                                                    i38 = i42;
                                                }
                                            }
                                            String str3 = new String(iArr11, 0, i38);
                                            int iUU25 = ZK.UU();
                                            short s27 = (short) (((~27885) & iUU25) | ((~iUU25) & 27885));
                                            int iUU26 = ZK.UU();
                                            short s28 = (short) (((~810) & iUU26) | ((~iUU26) & 810));
                                            int[] iArr12 = new int["!./1L\u0019T\u0018o\u001bu]9#Qx`\"w\u001fCx=l\u000fh\u0002>}\u0004,2n<Y3P{K\u00113c\u0016:~5?|_W\u0003>\u0004CJmu#\u0012Wq}A\n\u0002\u001f\u001f*R\u0004&l\r[?//4\u007fbr=KI\u0005\u00155IqB}\u0013:&".length()];
                                            Xr xr12 = new Xr("!./1L\u0019T\u0018o\u001bu]9#Qx`\"w\u001fCx=l\u000fh\u0002>}\u0004,2n<Y3P{K\u00113c\u0016:~5?|_W\u0003>\u0004CJmu#\u0012Wq}A\n\u0002\u001f\u001f*R\u0004&l\r[?//4\u007fbr=KI\u0005\u00155IqB}\u0013:&");
                                            short s29 = 0;
                                            while (xr12.zm()) {
                                                int iHm12 = xr12.hm();
                                                AbstractC0283bU abstractC0283bUUU11 = AbstractC0283bU.UU(iHm12);
                                                iArr12[s29] = abstractC0283bUUU11.kj(abstractC0283bUUU11.bj(iHm12) - (C0495yd.UU[s29 % C0495yd.UU.length] ^ ((s29 * s28) + s27)));
                                                s29 = (s29 & 1) + (s29 | 1);
                                            }
                                            LOG.i(str3, new String(iArr12, 0, s29));
                                            this.webView.setButtonPlumbedToJs(4, z4);
                                        } else if (str.equals(C0470xS.UU("w\f}\nW\b\t", (short) (C0478xe.UU() ^ (-13570))))) {
                                            PluginManager pluginManager = this.webView.getPluginManager();
                                            int iUU27 = Bf.UU();
                                            short s30 = (short) ((iUU27 | (-11338)) & ((~iUU27) | (~(-11338))));
                                            int iUU28 = Bf.UU();
                                            pluginManager.postMessage(ServiceConnectionC0361kT.XU("\u0004\u0018\n\u0016", s30, (short) (((~(-10467)) & iUU28) | ((~iUU28) & (-10467)))), null);
                                        } else {
                                            int iUU29 = KK.UU();
                                            if (str.equals(TL.JU("H\u0005\u0006\fnvk=eT&\u0019\u0006\u0012", (short) (((~(-20202)) & iUU29) | ((~iUU29) & (-20202))), (short) (KK.UU() ^ (-21456))))) {
                                                synchronized (this.messageChannelLock) {
                                                    this.messageChannel = UU;
                                                    PluginResult pluginResult = this.pendingPause;
                                                    if (pluginResult != null) {
                                                        sendEventMessage(pluginResult);
                                                        this.pendingPause = null;
                                                    }
                                                    PluginResult pluginResult2 = this.pendingResume;
                                                    if (pluginResult2 != null) {
                                                        sendEventMessage(pluginResult2);
                                                        this.pendingResume = null;
                                                    }
                                                }
                                                return true;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            UU.sendPluginResult(new PluginResult(status, ""));
            return true;
        } catch (JSONException unused) {
            UU.sendPluginResult(new PluginResult(PluginResult.Status.JSON_EXCEPTION));
            return false;
        }
    }

    public void exitApp() {
        PluginManager pluginManager = this.webView.getPluginManager();
        int iUU = C0333iU.UU();
        short s = (short) (((~18429) & iUU) | ((~iUU) & 18429));
        int[] iArr = new int["X%Bk".length()];
        Xr xr = new Xr("X%Bk");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s3 = C0495yd.UU[s2 % C0495yd.UU.length];
            int i = (s & s2) + (s | s2);
            iArr[s2] = abstractC0283bUUU.kj(iBj - (((~i) & s3) | ((~s3) & i)));
            int i2 = 1;
            while (i2 != 0) {
                int i3 = s2 ^ i2;
                i2 = (s2 & i2) << 1;
                s2 = i3 == true ? 1 : 0;
            }
        }
        pluginManager.postMessage(new String(iArr, 0, s2), null);
    }

    public void fireJavascriptEvent(String str) {
        int iUU = ZK.UU();
        String strGU = ServiceConnectionC0361kT.gU("\u000613$.4\u001e|+*", (short) ((iUU | 22416) & ((~iUU) | (~22416))));
        JSONObject jSONObject = new JSONObject();
        short sUU = (short) (qd.UU() ^ (-21440));
        int[] iArr = new int["\u0015\u0016&\u001a\u001f\u001d".length()];
        Xr xr = new Xr("\u0015\u0016&\u001a\u001f\u001d");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i2 = sUU + sUU;
            int i3 = i;
            while (i3 != 0) {
                int i4 = i2 ^ i3;
                i3 = (i2 & i3) << 1;
                i2 = i4;
            }
            while (iBj != 0) {
                int i5 = i2 ^ iBj;
                iBj = (i2 & iBj) << 1;
                i2 = i5;
            }
            iArr[i] = abstractC0283bUUU.kj(i2);
            int i6 = 1;
            while (i6 != 0) {
                int i7 = i ^ i6;
                i6 = (i & i6) << 1;
                i = i7;
            }
        }
        try {
            jSONObject.put(new String(iArr, 0, i), str);
        } catch (JSONException e) {
            short sUU2 = (short) (Xe.UU() ^ (-19228));
            int[] iArr2 = new int["\u0003\u001f$(&&^4$U\u0016&\u001e\u001b+\u001dL\u0013!\u0011\u001f&N\u001d\n\u0019\u0016\u0005\u0010\u000f".length()];
            Xr xr2 = new Xr("\u0003\u001f$(&&^4$U\u0016&\u001e\u001b+\u001dL\u0013!\u0011\u001f&N\u001d\n\u0019\u0016\u0005\u0010\u000f");
            int i8 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                int i9 = ((~i8) & sUU2) | ((~sUU2) & i8);
                while (iBj2 != 0) {
                    int i10 = i9 ^ iBj2;
                    iBj2 = (i9 & iBj2) << 1;
                    i9 = i10;
                }
                iArr2[i8] = abstractC0283bUUU2.kj(i9);
                int i11 = 1;
                while (i11 != 0) {
                    int i12 = i8 ^ i11;
                    i11 = (i8 & i11) << 1;
                    i8 = i12;
                }
            }
            LOG.e(strGU, new String(iArr2, 0, i8), e);
        }
        PluginResult pluginResult = new PluginResult(PluginResult.Status.OK, jSONObject);
        if (this.messageChannel != null) {
            sendEventMessage(pluginResult);
            return;
        }
        int iUU2 = Bf.UU();
        short s = (short) ((iUU2 | (-6818)) & ((~iUU2) | (~(-6818))));
        int iUU3 = Bf.UU();
        LOG.i(strGU, C0290cX.uU("+=HK:GGqE?nA2:/i.>,49c%''/1#\\) -,\u0019\u001e\u001bw\u001c\u0014 \u001f\u0015\u001bM\u0016\u001a\u0014\u001e\u0012\t\u0013\u000f\u0018\t\u0007[@", s, (short) (((~(-14067)) & iUU3) | ((~iUU3) & (-14067)))) + str);
        if (C0470xS.kU("\u0010\u0002\u0017\u0016\t", (short) (qd.UU() ^ (-12858))).equals(str)) {
            this.pendingPause = pluginResult;
        } else if (C0388nq.GU("cUbcZQ", (short) (ZK.UU() ^ 1421), (short) (ZK.UU() ^ 1817)).equals(str)) {
            this.pendingPause = null;
        }
    }

    public boolean isBackbuttonOverridden() {
        return this.webView.isButtonPlumbedToJs(4);
    }

    public void loadUrl(String str, JSONObject jSONObject) throws JSONException {
        boolean z;
        boolean z2;
        short sUU = (short) (ZK.UU() ^ 4968);
        int[] iArr = new int[":jk".length()];
        Xr xr = new Xr(":jk");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[i] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - ((sUU + sUU) + i));
            int i2 = 1;
            while (i2 != 0) {
                int i3 = i ^ i2;
                i2 = (i & i2) << 1;
                i = i3;
            }
        }
        String str2 = new String(iArr, 0, i);
        int iUU = Xe.UU();
        short s = (short) ((iUU | (-19523)) & ((~iUU) | (~(-19523))));
        int iUU2 = Xe.UU();
        StringBuilder sbAppend = new StringBuilder(XW.jU("\u001f\n\nBo\"\t\u000f3%l\u0003", s, (short) ((iUU2 | (-30863)) & ((~iUU2) | (~(-30863)))))).append(str);
        short sUU2 = (short) (ZK.UU() ^ 20199);
        int[] iArr2 = new int["C".length()];
        Xr xr2 = new Xr("C");
        int i4 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            iArr2[i4] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - (sUU2 ^ i4));
            i4++;
        }
        StringBuilder sbAppend2 = sbAppend.append(new String(iArr2, 0, i4)).append(jSONObject);
        short sUU3 = (short) (GZ.UU() ^ 15980);
        int iUU3 = GZ.UU();
        short s2 = (short) ((iUU3 | 2925) & ((~iUU3) | (~2925)));
        int[] iArr3 = new int[JWKParameterNames.ELLIPTIC_CURVE_Y_COORDINATE.length()];
        Xr xr3 = new Xr(JWKParameterNames.ELLIPTIC_CURVE_Y_COORDINATE);
        int i5 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj = abstractC0283bUUU3.bj(iHm3);
            int i6 = i5 * s2;
            iArr3[i5] = abstractC0283bUUU3.kj(iBj - ((i6 | sUU3) & ((~i6) | (~sUU3))));
            i5++;
        }
        LOG.d(str2, sbAppend2.append(new String(iArr3, 0, i5)).toString());
        HashMap map = new HashMap();
        int i7 = 0;
        if (jSONObject != null) {
            JSONArray jSONArrayNames = jSONObject.names();
            int i8 = 0;
            z = false;
            z2 = false;
            while (i7 < jSONArrayNames.length()) {
                String string = jSONArrayNames.getString(i7);
                int iUU4 = KK.UU();
                short s3 = (short) (((~(-21938)) & iUU4) | ((~iUU4) & (-21938)));
                int iUU5 = KK.UU();
                short s4 = (short) (((~(-20772)) & iUU5) | ((~iUU5) & (-20772)));
                int[] iArr4 = new int["{fo{".length()];
                Xr xr4 = new Xr("{fo{");
                int i9 = 0;
                while (xr4.zm()) {
                    int iHm4 = xr4.hm();
                    AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                    iArr4[i9] = abstractC0283bUUU4.kj((abstractC0283bUUU4.bj(iHm4) - (s3 + i9)) - s4);
                    i9++;
                }
                if (string.equals(new String(iArr4, 0, i9))) {
                    i8 = jSONObject.getInt(string);
                } else {
                    int iUU6 = Xe.UU();
                    if (string.equalsIgnoreCase(QS.PU("WWKSI[VFRM?I", (short) ((iUU6 | (-22176)) & ((~iUU6) | (~(-22176))))))) {
                        z = jSONObject.getBoolean(string);
                    } else {
                        int iUU7 = Xe.UU();
                        short s5 = (short) (((~(-4547)) & iUU7) | ((~iUU7) & (-4547)));
                        int[] iArr5 = new int["\u001ajq\u0011z\u001e\u0007\u0001`<9&".length()];
                        Xr xr5 = new Xr("\u001ajq\u0011z\u001e\u0007\u0001`<9&");
                        int i10 = 0;
                        while (xr5.zm()) {
                            int iHm5 = xr5.hm();
                            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                            int iBj2 = abstractC0283bUUU5.bj(iHm5);
                            short s6 = C0495yd.UU[i10 % C0495yd.UU.length];
                            int i11 = s5 + s5 + i10;
                            iArr5[i10] = abstractC0283bUUU5.kj((((~i11) & s6) | ((~s6) & i11)) + iBj2);
                            int i12 = 1;
                            while (i12 != 0) {
                                int i13 = i10 ^ i12;
                                i12 = (i10 & i12) << 1;
                                i10 = i13;
                            }
                        }
                        if (string.equalsIgnoreCase(new String(iArr5, 0, i10))) {
                            z2 = jSONObject.getBoolean(string);
                        } else {
                            Object obj = jSONObject.get(string);
                            if (obj != null) {
                                if (obj.getClass().equals(String.class)) {
                                    map.put(string, (String) obj);
                                } else if (obj.getClass().equals(Boolean.class)) {
                                    map.put(string, (Boolean) obj);
                                } else if (obj.getClass().equals(Integer.class)) {
                                    map.put(string, (Integer) obj);
                                }
                            }
                        }
                    }
                }
                int i14 = 1;
                while (i14 != 0) {
                    int i15 = i7 ^ i14;
                    i14 = (i7 & i14) << 1;
                    i7 = i15;
                }
            }
            i7 = i8;
        } else {
            z = false;
            z2 = false;
        }
        if (i7 > 0) {
            try {
                synchronized (this) {
                    wait(i7);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        this.webView.showWebPage(str, z, z2, map);
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void onDestroy() {
        this.webView.getContext().unregisterReceiver(this.telephonyReceiver);
    }

    public void overrideBackbutton(boolean z) {
        short sUU = (short) (ZK.UU() ^ 17097);
        int iUU = ZK.UU();
        String strPU = LX.pU("z|v", sUU, (short) (((~20064) & iUU) | ((~iUU) & 20064)));
        int iUU2 = qd.UU();
        short s = (short) ((iUU2 | (-16806)) & ((~iUU2) | (~(-16806))));
        int[] iArr = new int["C.@=9?9-\u00147WZc\u0019<ppqmm Egiezr{(Kosm\u0004w~\u00031\n|\u0001\u00026y}9\n\u0012\u0002\u0010\u0011\t\u0005\u0006\b\u0012REF{\u0011\u000fJ\u000e\u000e\u0011\u001a\u0012&&'##U\u001c.\u001e(/[4'+,`$(c+/9--j".length()];
        Xr xr = new Xr("C.@=9?9-\u00147WZc\u0019<ppqmm Egiezr{(Kosm\u0004w~\u00031\n|\u0001\u00026y}9\n\u0012\u0002\u0010\u0011\t\u0005\u0006\b\u0012REF{\u0011\u000fJ\u000e\u000e\u0011\u001a\u0012&&'##U\u001c.\u001e(/[4'+,`$(c+/9--j");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s2] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (s + s2));
            int i = 1;
            while (i != 0) {
                int i2 = s2 ^ i;
                i = (s2 & i) << 1;
                s2 = i2 == true ? 1 : 0;
            }
        }
        LOG.i(strPU, new String(iArr, 0, s2));
        this.webView.setButtonPlumbedToJs(4, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v42, types: [int] */
    public void overrideButton(String str, boolean z) {
        int iUU = qd.UU();
        short s = (short) ((iUU | (-9002)) & ((~iUU) | (~(-9002))));
        short sUU = (short) (qd.UU() ^ (-9087));
        int[] iArr = new int["o !".length()];
        Xr xr = new Xr("o !");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s2] = abstractC0283bUUU.kj((abstractC0283bUUU.bj(iHm) - (s + s2)) + sUU);
            s2 = (s2 & 1) + (s2 | 1);
        }
        String str2 = new String(iArr, 0, s2);
        int iUU2 = KK.UU();
        LOG.i(str2, TL.JU("O\u0019J\u0012n\u0010XE\u001d/HS\u001c\u0012\u001a2DsT^9\u0014WwHid$;A<XMLe&\u001b?\u0012\u001d\u0005RUAT\u0013&\u001e}\u00033LL\u001f\f\u0006V}\u001dZz/r\f\u0018jc,5Ip)~k<S9@*w\tdyHKC\u001c\u001bsdck", (short) ((iUU2 | (-25858)) & ((~iUU2) | (~(-25858)))), (short) (KK.UU() ^ (-28797))));
        int iUU3 = C0333iU.UU();
        if (str.equals(C0520zr.VU("|>\t\u0002!d\u0019#", (short) ((iUU3 | 31745) & ((~iUU3) | (~31745)))))) {
            this.webView.setButtonPlumbedToJs(24, z);
            return;
        }
        int iUU4 = C0478xe.UU();
        short s3 = (short) (((~(-28165)) & iUU4) | ((~iUU4) & (-28165)));
        int[] iArr2 = new int["JB>F=42<C9".length()];
        Xr xr2 = new Xr("JB>F=42<C9");
        int i = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj = abstractC0283bUUU2.bj(iHm2);
            short s4 = s3;
            int i2 = i;
            while (i2 != 0) {
                int i3 = s4 ^ i2;
                i2 = (s4 & i2) << 1;
                s4 = i3 == true ? 1 : 0;
            }
            iArr2[i] = abstractC0283bUUU2.kj(s4 + iBj);
            int i4 = 1;
            while (i4 != 0) {
                int i5 = i ^ i4;
                i4 = (i & i4) << 1;
                i = i5;
            }
        }
        if (str.equals(new String(iArr2, 0, i))) {
            this.webView.setButtonPlumbedToJs(25, z);
            return;
        }
        int iUU5 = C0478xe.UU();
        if (str.equals(C0317gZ.KU("*!)/\u001b-+*$\"", (short) (((~(-21873)) & iUU5) | ((~iUU5) & (-21873)))))) {
            this.webView.setButtonPlumbedToJs(82, z);
        }
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void pluginInitialize() {
        IntentFilter intentFilter = new IntentFilter();
        int iUU = qd.UU();
        intentFilter.addAction(C0300eb.QU("eqjwohf/eirbfk(Zw\b\u007f\u0005~=bY[YSl[[K])", (short) ((iUU | (-13521)) & ((~iUU) | (~(-13521))))));
        this.telephonyReceiver = new AnonymousClass5();
        this.webView.getContext().registerReceiver(this.telephonyReceiver, intentFilter);
    }

    public void sendResumeEvent(PluginResult pluginResult) {
        synchronized (this.messageChannelLock) {
            if (this.messageChannel != null) {
                sendEventMessage(pluginResult);
            } else {
                this.pendingResume = pluginResult;
            }
        }
    }
}
