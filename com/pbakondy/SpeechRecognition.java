package com.pbakondy;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.speech.SpeechRecognizer;
import android.view.View;
import java.io.PrintStream;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaInterface;
import org.apache.cordova.CordovaPlugin;
import org.apache.cordova.CordovaWebView;
import org.apache.cordova.PluginResult;
import org.json.JSONArray;
import org.json.JSONException;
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
import qe.Lq;
import qe.QS;
import qe.ServiceConnectionC0361kT;
import qe.XW;
import qe.Xe;
import qe.Xr;
import qe.ZK;
import qe.ZT;
import qe.oa;
import qe.qa;
import qe.qd;
import qe.ua;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class SpeechRecognition extends CordovaPlugin {
    private static final String GET_SUPPORTED_LANGUAGES;
    private static final String HAS_PERMISSION;
    private static final String IS_RECOGNITION_AVAILABLE;
    private static final String LOG_TAG;
    private static final int MAX_RESULTS = 5;
    private static final String MISSING_PERMISSION;
    private static final String NOT_AVAILABLE;
    private static final String RECORD_AUDIO_PERMISSION;
    private static final int REQUEST_CODE_PERMISSION = 2001;
    private static final int REQUEST_CODE_SPEECH = 2002;
    private static final String REQUEST_PERMISSION;
    private static final String START_LISTENING;
    private static final String STOP_LISTENING;
    public Activity activity;
    public CallbackContext callbackContext;
    public Context context;
    public ua languageDetailsChecker;
    public SpeechRecognizer recognizer;
    public View view;

    /* renamed from: -$$Nest$fgetactivity, reason: not valid java name */
    public static /* bridge */ /* synthetic */ Activity m366$$Nest$fgetactivity(SpeechRecognition speechRecognition) {
        return (Activity) acz(375951, speechRecognition);
    }

    /* renamed from: -$$Nest$fgetcallbackContext, reason: not valid java name */
    public static /* bridge */ /* synthetic */ CallbackContext m367$$Nest$fgetcallbackContext(SpeechRecognition speechRecognition) {
        return (CallbackContext) acz(355352, speechRecognition);
    }

    /* renamed from: -$$Nest$fgetrecognizer, reason: not valid java name */
    public static /* bridge */ /* synthetic */ SpeechRecognizer m368$$Nest$fgetrecognizer(SpeechRecognition speechRecognition) {
        return (SpeechRecognizer) acz(226603, speechRecognition);
    }

    /* renamed from: -$$Nest$smgetAvailableVoiceRecognitionService, reason: not valid java name */
    public static /* bridge */ /* synthetic */ String m370$$Nest$smgetAvailableVoiceRecognitionService(Activity activity) {
        return (String) acz(61840, activity);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v128, types: [int] */
    static {
        int i = (((~229250033) & 1634287484) | ((~1634287484) & 229250033)) ^ 1824727608;
        int iUU = C0478xe.UU();
        int i2 = (iUU | 239370960) & ((~iUU) | (~239370960));
        int iUU2 = GZ.UU();
        short s = (short) (((~i) & iUU2) | ((~iUU2) & i));
        int iUU3 = GZ.UU();
        STOP_LISTENING = XW.jU("a0NksY>\u000f\"\u0010\u0012}\u000b", s, (short) (((~i2) & iUU3) | ((~iUU3) & i2)));
        short sUU = (short) (Bf.UU() ^ (Xe.UU() ^ (793128973 ^ 920663411)));
        int[] iArr = new int["02 25\u000e,79+5171".length()];
        Xr xr = new Xr("02 25\u000e,79+5171");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s2] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (sUU ^ s2));
            s2 = (s2 & 1) + (s2 | 1);
        }
        START_LISTENING = new String(iArr, 0, s2);
        int iUU4 = C0333iU.UU();
        int i3 = (iUU4 | (-953456582)) & ((~iUU4) | (~(-953456582)));
        int i4 = (936278770 | 936275047) & ((~936278770) | (~936275047));
        int iUU5 = C0333iU.UU();
        short s3 = (short) (((~i3) & iUU5) | ((~iUU5) & i3));
        int iUU6 = C0333iU.UU();
        REQUEST_PERMISSION = LK.qU("~<\u0010_#|%L%}?'\u0005P\u000e_\"", s3, (short) (((~i4) & iUU6) | ((~iUU6) & i4)));
        int iUU7 = qd.UU();
        int i5 = ((~(-201434533)) & 676815777) | ((~676815777) & (-201434533));
        int i6 = ((~i5) & iUU7) | ((~iUU7) & i5);
        int i7 = (692274232 | 134107289) & ((~692274232) | (~134107289));
        int i8 = ((~(-784156153)) & i7) | ((~i7) & (-784156153));
        int iUU8 = qd.UU();
        short s4 = (short) ((iUU8 | i6) & ((~iUU8) | (~i6)));
        int iUU9 = qd.UU();
        short s5 = (short) ((iUU9 | i8) & ((~iUU9) | (~i8)));
        int[] iArr2 = new int["\u0010\u001e\u0015$\"\u001d\u0019c'\u001d+'$/0'..n\u0014\b\u0007\u0014\u0018\u000b'\n\u001f\u000f\u0015\u001c".length()];
        Xr xr2 = new Xr("\u0010\u001e\u0015$\"\u001d\u0019c'\u001d+'$/0'..n\u0014\b\u0007\u0014\u0018\u000b'\n\u001f\u000f\u0015\u001c");
        short s6 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            iArr2[s6] = abstractC0283bUUU2.kj((abstractC0283bUUU2.bj(iHm2) - ((s4 & s6) + (s4 | s6))) - s5);
            int i9 = 1;
            while (i9 != 0) {
                int i10 = s6 ^ i9;
                i9 = (s6 & i9) << 1;
                s6 = i10 == true ? 1 : 0;
            }
        }
        RECORD_AUDIO_PERMISSION = new String(iArr2, 0, s6);
        int iUU10 = Bf.UU();
        int i11 = (941731374 | 2123180050) & ((~941731374) | (~2123180050));
        int i12 = ((~i11) & iUU10) | ((~iUU10) & i11);
        int iUU11 = GZ.UU();
        NOT_AVAILABLE = QS.PU("c\u007fsros*{mjulrlvjom\u001epampb[\\\u0016^g\u0013``d\u000fOcMTVJJSK\u0005SQ\u0002UHD}PUNN>E\u0005", (short) ((iUU11 | i12) & ((~iUU11) | (~i12))));
        int i13 = ((~641859266) & 668315302) | ((~668315302) & 641859266);
        int i14 = ((~(-26486854)) & i13) | ((~i13) & (-26486854));
        int iUU12 = Bf.UU();
        MISSING_PERMISSION = Lq.xU("4~=V>!wq\u001e -H\u0014*\u0010%Pk", (short) ((iUU12 | i14) & ((~iUU12) | (~i14))));
        int iUU13 = ZK.UU();
        int i15 = ((~1059553185) & 1565942401) | ((~1565942401) & 1059553185);
        int i16 = (iUU13 | i15) & ((~iUU13) | (~i15));
        int i17 = (1942311339 | 1942320876) & ((~1942311339) | (~1942320876));
        int iUU14 = ZK.UU();
        short s7 = (short) ((iUU14 | i16) & ((~iUU14) | (~i16)));
        int iUU15 = ZK.UU();
        LOG_TAG = LX.pU(".-u]\"k:\tPhBz0\u0011.6P", s7, (short) ((iUU15 | i17) & ((~iUU15) | (~i17))));
        int iUU16 = ZK.UU();
        int i18 = 925440992 ^ 1431860037;
        int i19 = ((~i18) & iUU16) | ((~iUU16) & i18);
        int iUU17 = C0333iU.UU();
        IS_RECOGNITION_AVAILABLE = C0470xS.UU(">I)=<IBJFRHOO#YENRHJUO", (short) (((~i19) & iUU17) | ((~iUU17) & i19)));
        int i20 = (555985574 | 172870412) & ((~555985574) | (~172870412));
        int i21 = ((~(-728629455)) & i20) | ((~i20) & (-728629455));
        int iUU18 = ZK.UU() ^ ((988849368 | (-1484893558)) & ((~988849368) | (~(-1484893558))));
        short sUU2 = (short) (C0478xe.UU() ^ i21);
        int iUU19 = C0478xe.UU();
        short s8 = (short) ((iUU19 | iUU18) & ((~iUU19) | (~iUU18)));
        int[] iArr3 = new int["\u000e\b\u001bx\u000f\u001d\u0019\u0016!\"\u0019  ".length()];
        Xr xr3 = new Xr("\u000e\b\u001bx\u000f\u001d\u0019\u0016!\"\u0019  ");
        int i22 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj = abstractC0283bUUU3.bj(iHm3);
            short s9 = sUU2;
            int i23 = i22;
            while (i23 != 0) {
                int i24 = s9 ^ i23;
                i23 = (s9 & i23) << 1;
                s9 = i24 == true ? 1 : 0;
            }
            int i25 = iBj - s9;
            int i26 = s8;
            while (i26 != 0) {
                int i27 = i25 ^ i26;
                i26 = (i25 & i26) << 1;
                i25 = i27;
            }
            iArr3[i22] = abstractC0283bUUU3.kj(i25);
            i22++;
        }
        HAS_PERMISSION = new String(iArr3, 0, i22);
        int i28 = 589610220 ^ 2087879617;
        int i29 = (i28 | (-1599489118)) & ((~i28) | (~(-1599489118)));
        int iUU20 = KK.UU();
        int i30 = (119471955 | (-291905983)) & ((~119471955) | (~(-291905983)));
        int i31 = (iUU20 | i30) & ((~iUU20) | (~i30));
        short sUU3 = (short) (C0478xe.UU() ^ i29);
        int iUU21 = C0478xe.UU();
        short s10 = (short) ((iUU21 | i31) & ((~iUU21) | (~i31)));
        int[] iArr4 = new int["Y`m(H3B-&\u0014v\u0002XiTMQ:>\u0018(".length()];
        Xr xr4 = new Xr("Y`m(H3B-&\u0014v\u0002XiTMQ:>\u0018(");
        int i32 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            int iBj2 = abstractC0283bUUU4.bj(iHm4);
            int i33 = (i32 * s10) ^ sUU3;
            while (iBj2 != 0) {
                int i34 = i33 ^ iBj2;
                iBj2 = (i33 & iBj2) << 1;
                i33 = i34;
            }
            iArr4[i32] = abstractC0283bUUU4.kj(i33);
            i32++;
        }
        GET_SUPPORTED_LANGUAGES = new String(iArr4, 0, i32);
    }

    public static Object acz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                return ((SpeechRecognition) objArr[0]).activity;
            case 2:
                return ((SpeechRecognition) objArr[0]).callbackContext;
            case 3:
                return ((SpeechRecognition) objArr[0]).recognizer;
            case 39:
                ((SpeechRecognition) objArr[0]).recognizer = (SpeechRecognizer) objArr[1];
                return null;
            case 40:
                Activity activity = (Activity) objArr[0];
                PackageManager packageManager = activity.getPackageManager();
                String strUU = C0290cX.uU("WcXeaZT\u001da]QPMQ\u00169KHSJPJTHMK/@LOA:;", (short) (GZ.UU() ^ 26845), (short) (GZ.UU() ^ 12625));
                List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(new Intent(strUU), PackageManager.ResolveInfoFlags.of(0L));
                PrintStream printStream = System.out;
                int iUU = Xe.UU();
                short s = (short) ((iUU | (-7490)) & ((~iUU) | (~(-7490))));
                int[] iArr = new int["F9GL@;>M\tOFXD\u007f\u001e\u0002".length()];
                Xr xr = new Xr("F9GL@;>M\tOFXD\u007f\u001e\u0002");
                int i2 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    iArr[i2] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (((s + s) + s) + i2));
                    i2 = (i2 & 1) + (i2 | 1);
                }
                printStream.println(new String(iArr, 0, i2) + listQueryIntentServices.size());
                for (ResolveInfo resolveInfo : listQueryIntentServices) {
                    String str = resolveInfo.serviceInfo.packageName;
                    String str2 = resolveInfo.serviceInfo.name;
                    StringBuilder sbAppend = new StringBuilder().append(str);
                    int iUU2 = C0478xe.UU();
                    short s2 = (short) ((iUU2 | (-1229)) & ((~iUU2) | (~(-1229))));
                    int iUU3 = C0478xe.UU();
                    String string = sbAppend.append(C0388nq.GU("-", s2, (short) (((~(-13125)) & iUU3) | ((~iUU3) & (-13125))))).append(str2).toString();
                    ServiceConnectionC0361kT serviceConnectionC0361kT = new ServiceConnectionC0361kT();
                    Intent intent = new Intent(strUU);
                    ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(string);
                    if (componentNameUnflattenFromString != null) {
                        intent.setComponent(componentNameUnflattenFromString);
                        try {
                            if (activity.bindService(intent, serviceConnectionC0361kT, 1)) {
                                activity.unbindService(serviceConnectionC0361kT);
                                return string;
                            }
                            continue;
                        } catch (SecurityException e) {
                            int iUU4 = C0333iU.UU();
                            short s3 = (short) ((iUU4 | 30066) & ((~iUU4) | (~30066)));
                            int[] iArr2 = new int["\u001c:0106!54A:B>J@GG".length()];
                            Xr xr2 = new Xr("\u001c:0106!54A:B>J@GG");
                            int i3 = 0;
                            while (xr2.zm()) {
                                int iHm2 = xr2.hm();
                                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                                iArr2[i3] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - (((s3 & s3) + (s3 | s3)) + i3));
                                int i4 = 1;
                                while (i4 != 0) {
                                    int i5 = i3 ^ i4;
                                    i4 = (i3 & i4) << 1;
                                    i3 = i5;
                                }
                            }
                            new String(iArr2, 0, i3);
                            e.getLocalizedMessage();
                        }
                    }
                }
                return null;
            case 44:
                Activity activity2 = (Activity) objArr[0];
                PackageManager packageManager2 = activity2.getPackageManager();
                int iUU5 = Xe.UU();
                String strVU = C0520zr.VU(";\u0002iSP\u00169\u0002%upJ\u0016\u0015>@\u001bQ\u00046y/^Q\u007f\r\u000eJ\u0018(I_{", (short) ((iUU5 | (-8562)) & ((~iUU5) | (~(-8562)))));
                List<ResolveInfo> listQueryIntentServices2 = packageManager2.queryIntentServices(new Intent(strVU), PackageManager.ResolveInfoFlags.of(0L));
                PrintStream printStream2 = System.out;
                short sUU = (short) (GZ.UU() ^ 28013);
                int[] iArr3 = new int["~o{~pijw1ujzd\u001e:\u001c".length()];
                Xr xr3 = new Xr("~o{~pijw1ujzd\u001e:\u001c");
                short s4 = 0;
                while (xr3.zm()) {
                    int iHm3 = xr3.hm();
                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                    int iBj = abstractC0283bUUU3.bj(iHm3);
                    int i6 = (sUU & s4) + (sUU | s4);
                    while (iBj != 0) {
                        int i7 = i6 ^ iBj;
                        iBj = (i6 & iBj) << 1;
                        i6 = i7;
                    }
                    iArr3[s4] = abstractC0283bUUU3.kj(i6);
                    int i8 = 1;
                    while (i8 != 0) {
                        int i9 = s4 ^ i8;
                        i8 = (s4 & i8) << 1;
                        s4 = i9 == true ? 1 : 0;
                    }
                }
                printStream2.println(new String(iArr3, 0, s4) + listQueryIntentServices2.size());
                for (ResolveInfo resolveInfo2 : listQueryIntentServices2) {
                    String str3 = resolveInfo2.serviceInfo.packageName;
                    String str4 = resolveInfo2.serviceInfo.name;
                    StringBuilder sbAppend2 = new StringBuilder().append(str3);
                    short sUU2 = (short) (C0478xe.UU() ^ (-18444));
                    int[] iArr4 = new int["\u0002".length()];
                    Xr xr4 = new Xr("\u0002");
                    int i10 = 0;
                    while (xr4.zm()) {
                        int iHm4 = xr4.hm();
                        AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                        int iBj2 = abstractC0283bUUU4.bj(iHm4);
                        int i11 = sUU2 + sUU2;
                        int i12 = i10;
                        while (i12 != 0) {
                            int i13 = i11 ^ i12;
                            i12 = (i11 & i12) << 1;
                            i11 = i13;
                        }
                        iArr4[i10] = abstractC0283bUUU4.kj((i11 & iBj2) + (i11 | iBj2));
                        int i14 = 1;
                        while (i14 != 0) {
                            int i15 = i10 ^ i14;
                            i14 = (i10 & i14) << 1;
                            i10 = i15;
                        }
                    }
                    String string2 = sbAppend2.append(new String(iArr4, 0, i10)).append(str4).toString();
                    ServiceConnectionC0361kT serviceConnectionC0361kT2 = new ServiceConnectionC0361kT();
                    Intent intent2 = new Intent(strVU);
                    ComponentName componentNameUnflattenFromString2 = ComponentName.unflattenFromString(string2);
                    if (componentNameUnflattenFromString2 != null) {
                        intent2.setComponent(componentNameUnflattenFromString2);
                        try {
                            if (activity2.bindService(intent2, serviceConnectionC0361kT2, 1)) {
                                activity2.unbindService(serviceConnectionC0361kT2);
                                return string2;
                            }
                            continue;
                        } catch (SecurityException e2) {
                            int iUU6 = ZK.UU();
                            C0300eb.QU("n\u000b~}\u0003\u0007o\u0002\u0007\u0012\t\u000f\u0011\u001b\u000f\u0014y", (short) ((iUU6 | 25441) & ((~iUU6) | (~25441))));
                            e2.getLocalizedMessage();
                        }
                    }
                }
                return null;
            default:
                return null;
        }
    }

    private boolean audioPermissionGranted(String str) {
        return ((Boolean) jcz(169993, str)).booleanValue();
    }

    private static String getAvailableVoiceRecognitionService(Activity activity) {
        return (String) acz(386294, activity);
    }

    private void getSupportedLanguages() {
        jcz(118495, new Object[0]);
    }

    private void hasAudioPermission() {
        jcz(118496, new Object[0]);
    }

    private boolean isRecognitionAvailable() {
        return ((Boolean) jcz(489297, new Object[0])).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v208, types: [int] */
    /* JADX WARN: Type inference failed for: r0v232, types: [int] */
    /* JADX WARN: Type inference failed for: r0v337, types: [int] */
    /* JADX WARN: Type inference failed for: r0v365, types: [int] */
    private Object jcz(int i, Object... objArr) {
        boolean z;
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 6:
                String str = (String) objArr[0];
                JSONArray jSONArray = (JSONArray) objArr[1];
                CallbackContext callbackContext = (CallbackContext) objArr[2];
                short sUU = (short) (C0478xe.UU() ^ (-24148));
                int[] iArr = new int["j|hevtd&&\u001c\\]mafd\u0015".length()];
                Xr xr = new Xr("j|hevtd&&\u001c\\]mafd\u0015");
                int i2 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    int i3 = (sUU & i2) + (sUU | i2);
                    iArr[i2] = abstractC0283bUUU.kj((i3 & iBj) + (i3 | iBj));
                    i2++;
                }
                String str2 = new String(iArr, 0, i2) + str;
                int iUU = KK.UU();
                C0317gZ.KU("IeYXUYBTQ\\SYS]QVT", (short) (((~(-8169)) & iUU) | ((~iUU) & (-8169))));
                short sUU2 = (short) (qd.UU() ^ (-4514));
                int[] iArr2 = new int["bmMaXe^fZf\\c[/eQRVLNQK".length()];
                Xr xr2 = new Xr("bmMaXe^fZf\\c[/eQRVLNQK");
                int i4 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    iArr2[i4] = abstractC0283bUUU2.kj((((~i4) & sUU2) | ((~sUU2) & i4)) + abstractC0283bUUU2.bj(iHm2));
                    i4 = (i4 & 1) + (i4 | 1);
                }
                try {
                    z = true;
                } catch (Exception e) {
                    e.printStackTrace();
                    callbackContext.error(e.getMessage());
                }
                if (new String(iArr2, 0, i4).equals(str)) {
                    callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.OK, isRecognitionAvailable()));
                } else {
                    int iUU2 = Xe.UU();
                    short s = (short) ((iUU2 | (-7299)) & ((~iUU2) | (~(-7299))));
                    short sUU3 = (short) (Xe.UU() ^ (-32025));
                    int[] iArr3 = new int["\u001e\u001e\n\u001a\u001bq\u000e\u0017\u0017\u0007\u000f\t\r\u0005".length()];
                    Xr xr3 = new Xr("\u001e\u001e\n\u001a\u001bq\u000e\u0017\u0017\u0007\u000f\t\r\u0005");
                    int i5 = 0;
                    while (xr3.zm()) {
                        int iHm3 = xr3.hm();
                        AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                        int iBj2 = abstractC0283bUUU3.bj(iHm3);
                        short s2 = s;
                        int i6 = i5;
                        while (i6 != 0) {
                            int i7 = s2 ^ i6;
                            i6 = (s2 & i6) << 1;
                            s2 = i7 == true ? 1 : 0;
                        }
                        while (iBj2 != 0) {
                            int i8 = s2 ^ iBj2;
                            iBj2 = (s2 & iBj2) << 1;
                            s2 = i8 == true ? 1 : 0;
                        }
                        iArr3[i5] = abstractC0283bUUU3.kj(s2 - sUU3);
                        int i9 = 1;
                        while (i9 != 0) {
                            int i10 = i5 ^ i9;
                            i9 = (i5 & i9) << 1;
                            i5 = i10;
                        }
                    }
                    if (!new String(iArr3, 0, i5).equals(str)) {
                        int iUU3 = ZK.UU();
                        short s3 = (short) ((iUU3 | 1379) & ((~iUU3) | (~1379)));
                        int[] iArr4 = new int["JJHH'CPPDLJNJ".length()];
                        Xr xr4 = new Xr("JJHH'CPPDLJNJ");
                        short s4 = 0;
                        while (xr4.zm()) {
                            int iHm4 = xr4.hm();
                            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                            int iBj3 = abstractC0283bUUU4.bj(iHm4);
                            int i11 = s3 ^ s4;
                            while (iBj3 != 0) {
                                int i12 = i11 ^ iBj3;
                                iBj3 = (i11 & iBj3) << 1;
                                i11 = i12;
                            }
                            iArr4[s4] = abstractC0283bUUU4.kj(i11);
                            int i13 = 1;
                            while (i13 != 0) {
                                int i14 = s4 ^ i13;
                                i13 = (s4 & i13) << 1;
                                s4 = i14 == true ? 1 : 0;
                            }
                        }
                        if (new String(iArr4, 0, s4).equals(str)) {
                            this.view.post(new ZT(this));
                            PluginResult pluginResult = new PluginResult(PluginResult.Status.OK);
                            pluginResult.setKeepCallback(true);
                            callbackContext.sendPluginResult(pluginResult);
                        } else {
                            int iUU4 = C0333iU.UU();
                            short s5 = (short) (((~32384) & iUU4) | ((~iUU4) & 32384));
                            short sUU4 = (short) (C0333iU.UU() ^ 8871);
                            int[] iArr5 = new int["]ZhFga`^`aQO6JVN[FKHU".length()];
                            Xr xr5 = new Xr("]ZhFga`^`aQO6JVN[FKHU");
                            int i15 = 0;
                            while (xr5.zm()) {
                                int iHm5 = xr5.hm();
                                AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                                int iBj4 = abstractC0283bUUU5.bj(iHm5);
                                short s6 = s5;
                                int i16 = i15;
                                while (i16 != 0) {
                                    int i17 = s6 ^ i16;
                                    i16 = (s6 & i16) << 1;
                                    s6 = i17 == true ? 1 : 0;
                                }
                                iArr5[i15] = abstractC0283bUUU5.kj(((s6 & iBj4) + (s6 | iBj4)) - sUU4);
                                i15++;
                            }
                            if (new String(iArr5, 0, i15).equals(str)) {
                                getSupportedLanguages();
                            } else {
                                int iUU5 = C0333iU.UU();
                                if (C0470xS.kU("\b\u0002\u0015r\t\u0017\u0013\u0010\u001b\u001c\u0013\u001a\u001a", (short) ((iUU5 | 28610) & ((~iUU5) | (~28610)))).equals(str)) {
                                    PluginResult.Status status = PluginResult.Status.OK;
                                    int iUU6 = ZK.UU();
                                    short s7 = (short) ((iUU6 | 15572) & ((~iUU6) | (~15572)));
                                    int iUU7 = ZK.UU();
                                    this.callbackContext.sendPluginResult(new PluginResult(status, audioPermissionGranted(C0388nq.GU("\u0010\u001c\u0011\u001e\u001a\u0013\rU\u0017\u000b\u0017\u0011\f\u0015\u0014\t\u000e\fJm_\\giZtUhVZ_", s7, (short) ((iUU7 | 32047) & ((~iUU7) | (~32047)))))));
                                } else {
                                    short sUU5 = (short) (qd.UU() ^ (-7289));
                                    int[] iArr6 = new int["ZN[`Q`b?Uc_\\gh_ff".length()];
                                    Xr xr6 = new Xr("ZN[`Q`b?Uc_\\gh_ff");
                                    int i18 = 0;
                                    while (xr6.zm()) {
                                        int iHm6 = xr6.hm();
                                        AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                                        int i19 = sUU5 + sUU5;
                                        iArr6[i18] = abstractC0283bUUU6.kj(abstractC0283bUUU6.bj(iHm6) - ((i19 & i18) + (i19 | i18)));
                                        i18++;
                                    }
                                    if (new String(iArr6, 0, i18).equals(str)) {
                                        this.callbackContext = callbackContext;
                                        short sUU6 = (short) (GZ.UU() ^ 12424);
                                        short sUU7 = (short) (GZ.UU() ^ 5605);
                                        int[] iArr7 = new int["l\u0019miH<l\u0004)P\u000f\u001cw\u0001.1x\u000f\u0013HTIVf\u0019fTh\u0014XG".length()];
                                        Xr xr7 = new Xr("l\u0019miH<l\u0004)P\u000f\u001cw\u0001.1x\u000f\u0013HTIVf\u0019fTh\u0014XG");
                                        short s8 = 0;
                                        while (xr7.zm()) {
                                            int iHm7 = xr7.hm();
                                            AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
                                            int iBj5 = abstractC0283bUUU7.bj(iHm7);
                                            short s9 = C0495yd.UU[s8 % C0495yd.UU.length];
                                            short s10 = sUU6;
                                            int i20 = sUU6;
                                            while (i20 != 0) {
                                                int i21 = s10 ^ i20;
                                                i20 = (s10 & i20) << 1;
                                                s10 = i21 == true ? 1 : 0;
                                            }
                                            int i22 = s10 + (s8 * sUU7);
                                            int i23 = ((~i22) & s9) | ((~s9) & i22);
                                            while (iBj5 != 0) {
                                                int i24 = i23 ^ iBj5;
                                                iBj5 = (i23 & iBj5) << 1;
                                                i23 = i24;
                                            }
                                            iArr7[s8] = abstractC0283bUUU7.kj(i23);
                                            int i25 = 1;
                                            while (i25 != 0) {
                                                int i26 = s8 ^ i25;
                                                i25 = (s8 & i25) << 1;
                                                s8 = i26 == true ? 1 : 0;
                                            }
                                        }
                                        String str3 = new String(iArr7, 0, s8);
                                        if (audioPermissionGranted(str3)) {
                                            this.callbackContext.success();
                                        } else {
                                            this.f221cordova.requestPermission(this, 23456, str3);
                                        }
                                    } else {
                                        z = false;
                                    }
                                }
                            }
                        }
                    } else if (isRecognitionAvailable()) {
                        int iUU8 = ZK.UU();
                        short s11 = (short) ((iUU8 | 15391) & ((~iUU8) | (~15391)));
                        int iUU9 = ZK.UU();
                        short s12 = (short) (((~12155) & iUU9) | ((~iUU9) & 12155));
                        int[] iArr8 = new int["\u001f+ -)\"\u001cd&\u001a& \u001b$#\u0018\u001d\u001bY|nkvxi\u0004dwein".length()];
                        Xr xr8 = new Xr("\u001f+ -)\"\u001cd&\u001a& \u001b$#\u0018\u001d\u001bY|nkvxi\u0004dwein");
                        int i27 = 0;
                        while (xr8.zm()) {
                            int iHm8 = xr8.hm();
                            AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
                            int iBj6 = abstractC0283bUUU8.bj(iHm8);
                            short s13 = s11;
                            int i28 = i27;
                            while (i28 != 0) {
                                int i29 = s13 ^ i28;
                                i28 = (s13 & i28) << 1;
                                s13 = i29 == true ? 1 : 0;
                            }
                            while (iBj6 != 0) {
                                int i30 = s13 ^ iBj6;
                                iBj6 = (s13 & iBj6) << 1;
                                s13 = i30 == true ? 1 : 0;
                            }
                            iArr8[i27] = abstractC0283bUUU8.kj((s13 & s12) + (s13 | s12));
                            int i31 = 1;
                            while (i31 != 0) {
                                int i32 = i27 ^ i31;
                                i31 = (i27 & i31) << 1;
                                i27 = i32;
                            }
                        }
                        if (audioPermissionGranted(new String(iArr8, 0, i27))) {
                            String strOptString = jSONArray.optString(0);
                            int iUU10 = ZK.UU();
                            String strJU = XW.jU("h\rV$", (short) (((~1806) & iUU10) | ((~iUU10) & 1806)), (short) (ZK.UU() ^ 20196));
                            if (strOptString == null || strOptString.isEmpty() || strOptString.equals(strJU)) {
                                strOptString = Locale.getDefault().toString();
                            }
                            int iOptInt = jSONArray.optInt(1, 5);
                            String strOptString2 = jSONArray.optString(2);
                            if (strOptString2 == null || strOptString2.isEmpty() || strOptString2.equals(strJU)) {
                                strOptString2 = null;
                            }
                            Boolean boolValueOf = Boolean.valueOf(jSONArray.optBoolean(4, true));
                            this.callbackContext = callbackContext;
                            int iUU11 = Bf.UU();
                            short s14 = (short) (((~(-18945)) & iUU11) | ((~iUU11) & (-18945)));
                            int[] iArr9 = new int["\u0004\u0006s\u0006\ta\u007f\u000b\r~\t\u0005\u000b\u0005FH mcqkzgnmC*".length()];
                            Xr xr9 = new Xr("\u0004\u0006s\u0006\ta\u007f\u000b\r~\t\u0005\u000b\u0005FH mcqkzgnmC*");
                            short s15 = 0;
                            while (xr9.zm()) {
                                int iHm9 = xr9.hm();
                                AbstractC0283bU abstractC0283bUUU9 = AbstractC0283bU.UU(iHm9);
                                iArr9[s15] = abstractC0283bUUU9.kj(abstractC0283bUUU9.bj(iHm9) - (s14 ^ s15));
                                int i33 = 1;
                                while (i33 != 0) {
                                    int i34 = s15 ^ i33;
                                    i33 = (s15 & i33) << 1;
                                    s15 = i34 == true ? 1 : 0;
                                }
                            }
                            StringBuilder sbAppend = new StringBuilder(new String(iArr9, 0, s15)).append(strOptString);
                            int iUU12 = Bf.UU();
                            short s16 = (short) (((~(-32235)) & iUU12) | ((~iUU12) & (-32235)));
                            int iUU13 = Bf.UU();
                            short s17 = (short) ((iUU13 | (-27210)) & ((~iUU13) | (~(-27210))));
                            int[] iArr10 = new int["9r%\u0003\u0003\u001d\u0003mT\u0007\u0012".length()];
                            Xr xr10 = new Xr("9r%\u0003\u0003\u001d\u0003mT\u0007\u0012");
                            short s18 = 0;
                            while (xr10.zm()) {
                                int iHm10 = xr10.hm();
                                AbstractC0283bU abstractC0283bUUU10 = AbstractC0283bU.UU(iHm10);
                                int iBj7 = abstractC0283bUUU10.bj(iHm10);
                                int i35 = s18 * s17;
                                iArr10[s18] = abstractC0283bUUU10.kj(iBj7 - (((~s16) & i35) | ((~i35) & s16)));
                                s18 = (s18 & 1) + (s18 | 1);
                            }
                            StringBuilder sbAppend2 = sbAppend.append(new String(iArr10, 0, s18)).append(iOptInt).append(C0368kv.BU("aV(+)(,1w^", (short) (Xe.UU() ^ (-24397)), (short) (Xe.UU() ^ (-6317)))).append(strOptString2);
                            int iUU14 = KK.UU();
                            sbAppend2.append(QS.PU("sf9-3:\u0012004.v[", (short) ((iUU14 | (-26076)) & ((~iUU14) | (~(-26076)))))).append(boolValueOf).toString();
                            int iUU15 = C0478xe.UU();
                            Lq.xU("?\u0002fL4\u0017\u0013G\u0015rfM\u0014/mW\u0014", (short) ((iUU15 | (-23993)) & ((~iUU15) | (~(-23993)))));
                            int iUU16 = KK.UU();
                            Intent intent = new Intent(LX.pU("A\u000b4\u0001Q\u00126g\"MP.\u0006\u001d\u001c\u001cc\nu#\u0015pMO\"~v L>wK\u0002Va7\u0001C", (short) ((iUU16 | (-30240)) & ((~iUU16) | (~(-30240)))), (short) (KK.UU() ^ (-10735))));
                            short sUU8 = (short) (ZK.UU() ^ 431);
                            int[] iArr11 = new int["6D;JHC?\nPNDEDJ\u0011I]ZYI\u00176,:4C076Q@C9;C".length()];
                            Xr xr11 = new Xr("6D;JHC?\nPNDEDJ\u0011I]ZYI\u00176,:4C076Q@C9;C");
                            int i36 = 0;
                            while (xr11.zm()) {
                                int iHm11 = xr11.hm();
                                AbstractC0283bU abstractC0283bUUU11 = AbstractC0283bU.UU(iHm11);
                                iArr11[i36] = abstractC0283bUUU11.kj(abstractC0283bUUU11.bj(iHm11) - ((sUU8 & i36) + (sUU8 | i36)));
                                i36++;
                            }
                            String str4 = new String(iArr11, 0, i36);
                            short sUU9 = (short) (KK.UU() ^ (-13022));
                            short sUU10 = (short) (KK.UU() ^ (-8999));
                            int[] iArr12 = new int["`mab]eoso".length()];
                            Xr xr12 = new Xr("`mab]eoso");
                            short s19 = 0;
                            while (xr12.zm()) {
                                int iHm12 = xr12.hm();
                                AbstractC0283bU abstractC0283bUUU12 = AbstractC0283bU.UU(iHm12);
                                int iBj8 = abstractC0283bUUU12.bj(iHm12) - (sUU9 + s19);
                                int i37 = sUU10;
                                while (i37 != 0) {
                                    int i38 = iBj8 ^ i37;
                                    i37 = (iBj8 & i37) << 1;
                                    iBj8 = i38;
                                }
                                iArr12[s19] = abstractC0283bUUU12.kj(iBj8);
                                int i39 = 1;
                                while (i39 != 0) {
                                    int i40 = s19 ^ i39;
                                    i39 = (s19 & i39) << 1;
                                    s19 = i40 == true ? 1 : 0;
                                }
                            }
                            intent.putExtra(str4, new String(iArr12, 0, s19));
                            int iUU17 = Xe.UU();
                            short s20 = (short) ((iUU17 | (-20555)) & ((~iUU17) | (~(-20555))));
                            int iUU18 = Xe.UU();
                            short s21 = (short) (((~(-1788)) & iUU18) | ((~iUU18) & (-1788)));
                            int[] iArr13 = new int["\u0001\u000f~u\u001fqv\u00106=5?\u001e|BR\bvnFj\u0003`\bk\u0004)..".length()];
                            Xr xr13 = new Xr("\u0001\u000f~u\u001fqv\u00106=5?\u001e|BR\bvnFj\u0003`\bk\u0004)..");
                            short s22 = 0;
                            while (xr13.zm()) {
                                int iHm13 = xr13.hm();
                                AbstractC0283bU abstractC0283bUUU13 = AbstractC0283bU.UU(iHm13);
                                int iBj9 = abstractC0283bUUU13.bj(iHm13);
                                int i41 = s22 * s21;
                                int i42 = (i41 | s20) & ((~i41) | (~s20));
                                iArr13[s22] = abstractC0283bUUU13.kj((i42 & iBj9) + (i42 | iBj9));
                                int i43 = 1;
                                while (i43 != 0) {
                                    int i44 = s22 ^ i43;
                                    i43 = (s22 & i43) << 1;
                                    s22 = i44 == true ? 1 : 0;
                                }
                            }
                            intent.putExtra(new String(iArr13, 0, s22), strOptString);
                            int iUU19 = Xe.UU();
                            intent.putExtra(C0520zr.VU("\u000bHl\u001b\bT+=3!\u0018y(3h\u000bDR\to|T\u001eU!_5\u001aeO3\u001b", (short) ((iUU19 | (-21000)) & ((~iUU19) | (~(-21000))))), iOptInt);
                            intent.putExtra(ServiceConnectionC0361kT.gU("\\Ycb^bZQaQRYNSP", (short) (Xe.UU() ^ (-12580))), this.activity.getPackageName());
                            if (strOptString2 != null) {
                                int iUU20 = GZ.UU();
                                short s23 = (short) ((iUU20 | 18852) & ((~iUU20) | (~18852)));
                                int[] iArr14 = new int["s\u007ft\u0002}vp9}ymlim2hzur`,MNJGIL".length()];
                                Xr xr14 = new Xr("s\u007ft\u0002}vp9}ymlim2hzur`,MNJGIL");
                                short s24 = 0;
                                while (xr14.zm()) {
                                    int iHm14 = xr14.hm();
                                    AbstractC0283bU abstractC0283bUUU14 = AbstractC0283bU.UU(iHm14);
                                    int iBj10 = abstractC0283bUUU14.bj(iHm14);
                                    short s25 = s23;
                                    int i45 = s23;
                                    while (i45 != 0) {
                                        int i46 = s25 ^ i45;
                                        i45 = (s25 & i45) << 1;
                                        s25 = i46 == true ? 1 : 0;
                                    }
                                    int i47 = s25 + s24;
                                    iArr14[s24] = abstractC0283bUUU14.kj((i47 & iBj10) + (i47 | iBj10));
                                    s24 = (s24 & 1) + (s24 | 1);
                                }
                                intent.putExtra(new String(iArr14, 0, s24), strOptString2);
                            }
                            if (boolValueOf.booleanValue()) {
                                this.f221cordova.startActivityForResult(this, intent, REQUEST_CODE_SPEECH);
                            } else {
                                this.view.post(new oa(this, intent));
                            }
                        } else {
                            int iUU21 = qd.UU();
                            callbackContext.error(C0470xS.bU("@]hi`f`\u001akaokhstkrr", (short) ((iUU21 | (-1647)) & ((~iUU21) | (~(-1647))))));
                        }
                    } else {
                        short sUU11 = (short) (ZK.UU() ^ 3673);
                        int[] iArr15 = new int["\u00186,-,2j>21>7?;G=DDvK>LQE@C~IT\u0002QSY\u0006H^JSWMOZT\u0010``\u0013h][\u0017krmoaj,".length()];
                        Xr xr15 = new Xr("\u00186,-,2j>21>7?;G=DDvK>LQE@C~IT\u0002QSY\u0006H^JSWMOZT\u0010``\u0013h][\u0017krmoaj,");
                        int i48 = 0;
                        while (xr15.zm()) {
                            int iHm15 = xr15.hm();
                            AbstractC0283bU abstractC0283bUUU15 = AbstractC0283bU.UU(iHm15);
                            int iBj11 = abstractC0283bUUU15.bj(iHm15);
                            short s26 = sUU11;
                            int i49 = sUU11;
                            while (i49 != 0) {
                                int i50 = s26 ^ i49;
                                i49 = (s26 & i49) << 1;
                                s26 = i50 == true ? 1 : 0;
                            }
                            int i51 = s26 + sUU11;
                            iArr15[i48] = abstractC0283bUUU15.kj(iBj11 - ((i51 & i48) + (i51 | i48)));
                            int i52 = 1;
                            while (i52 != 0) {
                                int i53 = i48 ^ i52;
                                i52 = (i48 & i52) << 1;
                                i48 = i53;
                            }
                        }
                        callbackContext.error(new String(iArr15, 0, i48));
                    }
                }
                return Boolean.valueOf(z);
            case 12:
                CordovaInterface cordovaInterface = (CordovaInterface) objArr[0];
                CordovaWebView cordovaWebView = (CordovaWebView) objArr[1];
                super.initialize(cordovaInterface, cordovaWebView);
                this.activity = cordovaInterface.getActivity();
                this.context = cordovaWebView.getContext();
                View view = cordovaWebView.getView();
                this.view = view;
                view.post(new qa(this));
                return null;
            case 13:
                int iIntValue = ((Integer) objArr[0]).intValue();
                int iIntValue2 = ((Integer) objArr[1]).intValue();
                Intent intent2 = (Intent) objArr[2];
                short sUU12 = (short) (KK.UU() ^ (-3488));
                int[] iArr16 = new int["\u0019\u0019l\u0010\"\u0018&\u001a\u0016\u001cu\n\u0019\u001c\u0014\u001dac[/#05&%'v$\u001a\u001cqX".length()];
                Xr xr16 = new Xr("\u0019\u0019l\u0010\"\u0018&\u001a\u0016\u001cu\n\u0019\u001c\u0014\u001dac[/#05&%'v$\u001a\u001cqX");
                int i54 = 0;
                while (xr16.zm()) {
                    int iHm16 = xr16.hm();
                    AbstractC0283bU abstractC0283bUUU16 = AbstractC0283bU.UU(iHm16);
                    iArr16[i54] = abstractC0283bUUU16.kj(abstractC0283bUUU16.bj(iHm16) - (sUU12 ^ i54));
                    i54++;
                }
                StringBuilder sbAppend3 = new StringBuilder(new String(iArr16, 0, i54)).append(iIntValue);
                int iUU22 = Xe.UU();
                short s27 = (short) (((~(-17865)) & iUU22) | ((~iUU22) & (-17865)));
                int iUU23 = Xe.UU();
                short s28 = (short) ((iUU23 | (-6113)) & ((~iUU23) | (~(-6113))));
                int[] iArr17 = new int["$mGAVOM\u001cq519\u00152".length()];
                Xr xr17 = new Xr("$mGAVOM\u001cq519\u00152");
                short s29 = 0;
                while (xr17.zm()) {
                    int iHm17 = xr17.hm();
                    AbstractC0283bU abstractC0283bUUU17 = AbstractC0283bU.UU(iHm17);
                    int iBj12 = abstractC0283bUUU17.bj(iHm17);
                    int i55 = s29 * s28;
                    iArr17[s29] = abstractC0283bUUU17.kj(iBj12 - (((~s27) & i55) | ((~i55) & s27)));
                    s29 = (s29 & 1) + (s29 | 1);
                }
                sbAppend3.append(new String(iArr17, 0, s29)).append(iIntValue2).toString();
                int iUU24 = Bf.UU();
                short s30 = (short) ((iUU24 | (-17306)) & ((~iUU24) | (~(-17306))));
                short sUU13 = (short) (Bf.UU() ^ (-16168));
                int[] iArr18 = new int["\u00175+,+1\u001c0/<5=9E;BB".length()];
                Xr xr18 = new Xr("\u00175+,+1\u001c0/<5=9E;BB");
                int i56 = 0;
                while (xr18.zm()) {
                    int iHm18 = xr18.hm();
                    AbstractC0283bU abstractC0283bUUU18 = AbstractC0283bU.UU(iHm18);
                    iArr18[i56] = abstractC0283bUUU18.kj((abstractC0283bUUU18.bj(iHm18) - ((s30 & i56) + (s30 | i56))) - sUU13);
                    i56++;
                }
                new String(iArr18, 0, i56);
                if (iIntValue != REQUEST_CODE_SPEECH) {
                    super.onActivityResult(iIntValue, iIntValue2, intent2);
                    return null;
                }
                if (iIntValue2 != -1) {
                    this.callbackContext.error(Integer.toString(iIntValue2));
                    return null;
                }
                int iUU25 = C0333iU.UU();
                try {
                    this.callbackContext.success(new JSONArray((Collection) intent2.getStringArrayListExtra(QS.PU("r~s\u0001|uo8|xlkhl1gytq_+N@MNDKI", (short) ((iUU25 | 19764) & ((~iUU25) | (~19764)))))));
                    return null;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    this.callbackContext.error(e2.getMessage());
                    return null;
                }
            case 22:
                ((Integer) objArr[0]).intValue();
                int[] iArr19 = (int[]) objArr[2];
                if (iArr19.length > 0 && iArr19[0] == 0) {
                    this.callbackContext.success();
                    return null;
                }
                CallbackContext callbackContext2 = this.callbackContext;
                int iUU26 = qd.UU();
                short s31 = (short) ((iUU26 | (-14980)) & ((~iUU26) | (~(-14980))));
                int[] iArr20 = new int["c\u001f \u0001\u0016}\u0018\u0017x9j\u000b[p\u0002]\u0002".length()];
                Xr xr19 = new Xr("c\u001f \u0001\u0016}\u0018\u0017x9j\u000b[p\u0002]\u0002");
                short s32 = 0;
                while (xr19.zm()) {
                    int iHm19 = xr19.hm();
                    AbstractC0283bU abstractC0283bUUU19 = AbstractC0283bU.UU(iHm19);
                    int iBj13 = abstractC0283bUUU19.bj(iHm19);
                    short s33 = C0495yd.UU[s32 % C0495yd.UU.length];
                    short s34 = s31;
                    int i57 = s31;
                    while (i57 != 0) {
                        int i58 = s34 ^ i57;
                        i57 = (s34 & i57) << 1;
                        s34 = i58 == true ? 1 : 0;
                    }
                    int i59 = (s34 & s32) + (s34 | s32);
                    iArr20[s32] = abstractC0283bUUU19.kj(((s33 | i59) & ((~s33) | (~i59))) + iBj13);
                    s32 = (s32 & 1) + (s32 | 1);
                }
                callbackContext2.error(new String(iArr20, 0, s32));
                return null;
            case 43:
                return Boolean.valueOf(this.f221cordova.hasPermission((String) objArr[0]));
            case 45:
                if (this.languageDetailsChecker == null) {
                    this.languageDetailsChecker = new ua(this.callbackContext);
                }
                List<String> list = this.languageDetailsChecker.bU;
                if (list != null) {
                    this.callbackContext.success(new JSONArray((Collection) list));
                    return null;
                }
                int iUU27 = KK.UU();
                short s35 = (short) (((~(-4546)) & iUU27) | ((~iUU27) & (-4546)));
                int iUU28 = KK.UU();
                this.activity.sendOrderedBroadcast(new Intent(C0290cX.uU("\u000e\u001a\u000f\u001c\u0018\u0011\u000bS\u0018\u0014\b\u0007\u0004\bL~\u007f\u0010\u0004\t\u0007E]Zhr^R^VcNSPiMM[GNPV", s35, (short) (((~(-3312)) & iUU28) | ((~iUU28) & (-3312))))), null, this.languageDetailsChecker, null, -1, null, null);
                return null;
            case 46:
                PluginResult.Status status2 = PluginResult.Status.OK;
                short sUU14 = (short) (C0333iU.UU() ^ 25205);
                int[] iArr21 = new int["2@7FD?;\u0006I?MIFQRIPP\u00116*)6:-I,A17>".length()];
                Xr xr20 = new Xr("2@7FD?;\u0006I?MIFQRIPP\u00116*)6:-I,A17>");
                int i60 = 0;
                while (xr20.zm()) {
                    int iHm20 = xr20.hm();
                    AbstractC0283bU abstractC0283bUUU20 = AbstractC0283bU.UU(iHm20);
                    int iBj14 = abstractC0283bUUU20.bj(iHm20);
                    short s36 = sUU14;
                    int i61 = sUU14;
                    while (i61 != 0) {
                        int i62 = s36 ^ i61;
                        i61 = (s36 & i61) << 1;
                        s36 = i62 == true ? 1 : 0;
                    }
                    int i63 = (s36 & sUU14) + (s36 | sUU14);
                    iArr21[i60] = abstractC0283bUUU20.kj(iBj14 - ((i63 & i60) + (i63 | i60)));
                    i60 = (i60 & 1) + (i60 | 1);
                }
                this.callbackContext.sendPluginResult(new PluginResult(status2, audioPermissionGranted(new String(iArr21, 0, i60))));
                return null;
            case 47:
                return Boolean.valueOf(SpeechRecognizer.isRecognitionAvailable(this.context));
            case 48:
                int iUU29 = Xe.UU();
                short s37 = (short) ((iUU29 | (-7484)) & ((~iUU29) | (~(-7484))));
                short sUU15 = (short) (Xe.UU() ^ (-27256));
                int[] iArr22 = new int["@LANJC=\u0006G;GA<ED9><z\u001e\u0010\r\u0018\u001a\u000b%\u0006\u0019\u0007\u000b\u0010".length()];
                Xr xr21 = new Xr("@LANJC=\u0006G;GA<ED9><z\u001e\u0010\r\u0018\u001a\u000b%\u0006\u0019\u0007\u000b\u0010");
                int i64 = 0;
                while (xr21.zm()) {
                    int iHm21 = xr21.hm();
                    AbstractC0283bU abstractC0283bUUU21 = AbstractC0283bU.UU(iHm21);
                    int iBj15 = abstractC0283bUUU21.bj(iHm21);
                    short s38 = s37;
                    int i65 = i64;
                    while (i65 != 0) {
                        int i66 = s38 ^ i65;
                        i65 = (s38 & i65) << 1;
                        s38 = i66 == true ? 1 : 0;
                    }
                    while (iBj15 != 0) {
                        int i67 = s38 ^ iBj15;
                        iBj15 = (s38 & iBj15) << 1;
                        s38 = i67 == true ? 1 : 0;
                    }
                    iArr22[i64] = abstractC0283bUUU21.kj(s38 + sUU15);
                    i64++;
                }
                String str5 = new String(iArr22, 0, i64);
                if (audioPermissionGranted(str5)) {
                    this.callbackContext.success();
                    return null;
                }
                this.f221cordova.requestPermission(this, 23456, str5);
                return null;
            case 49:
                String str6 = (String) objArr[0];
                if (audioPermissionGranted(str6)) {
                    this.callbackContext.success();
                    return null;
                }
                this.f221cordova.requestPermission(this, 23456, str6);
                return null;
            case 50:
                String str7 = (String) objArr[0];
                int iIntValue3 = ((Integer) objArr[1]).intValue();
                String str8 = (String) objArr[2];
                Boolean bool = (Boolean) objArr[3];
                int iUU30 = GZ.UU();
                short s39 = (short) ((iUU30 | 30360) & ((~iUU30) | (~30360)));
                int[] iArr23 = new int["\u000f\u0011~\u0011\u0014l\u000b\u0016\u0018\n\u0014\u0010\u0016\u0010QSK\u0019\u000f\u001d\u0017&\u0013\u001a\u0019nU".length()];
                Xr xr22 = new Xr("\u000f\u0011~\u0011\u0014l\u000b\u0016\u0018\n\u0014\u0010\u0016\u0010QSK\u0019\u000f\u001d\u0017&\u0013\u001a\u0019nU");
                int i68 = 0;
                while (xr22.zm()) {
                    int iHm22 = xr22.hm();
                    AbstractC0283bU abstractC0283bUUU22 = AbstractC0283bU.UU(iHm22);
                    int iBj16 = abstractC0283bUUU22.bj(iHm22);
                    int i69 = (s39 & s39) + (s39 | s39);
                    int i70 = i68;
                    while (i70 != 0) {
                        int i71 = i69 ^ i70;
                        i70 = (i69 & i70) << 1;
                        i69 = i71;
                    }
                    iArr23[i68] = abstractC0283bUUU22.kj(iBj16 - i69);
                    i68++;
                }
                StringBuilder sbAppend4 = new StringBuilder(new String(iArr23, 0, i68)).append(str7);
                int iUU31 = C0478xe.UU();
                StringBuilder sbAppend5 = sbAppend4.append(XW.jU("|>S-UuR?\f1s", (short) ((iUU31 | (-4349)) & ((~iUU31) | (~(-4349)))), (short) (C0478xe.UU() ^ (-25521)))).append(iIntValue3);
                int iUU32 = C0478xe.UU();
                short s40 = (short) ((iUU32 | (-31753)) & ((~iUU32) | (~(-31753))));
                int[] iArr24 = new int["(\u001dnqonrw>%".length()];
                Xr xr23 = new Xr("(\u001dnqonrw>%");
                int i72 = 0;
                while (xr23.zm()) {
                    int iHm23 = xr23.hm();
                    AbstractC0283bU abstractC0283bUUU23 = AbstractC0283bU.UU(iHm23);
                    iArr24[i72] = abstractC0283bUUU23.kj(abstractC0283bUUU23.bj(iHm23) - (((~i72) & s40) | ((~s40) & i72)));
                    int i73 = 1;
                    while (i73 != 0) {
                        int i74 = i72 ^ i73;
                        i73 = (i72 & i73) << 1;
                        i72 = i74;
                    }
                }
                StringBuilder sbAppend6 = sbAppend5.append(new String(iArr24, 0, i72)).append(str8);
                int iUU33 = C0478xe.UU();
                short s41 = (short) ((iUU33 | (-10923)) & ((~iUU33) | (~(-10923))));
                int iUU34 = C0478xe.UU();
                sbAppend6.append(LK.qU("&\u0004KwJ\fXO<9K|\u001e", s41, (short) ((iUU34 | (-24542)) & ((~iUU34) | (~(-24542)))))).append(bool).toString();
                int iUU35 = qd.UU();
                short s42 = (short) (((~(-4133)) & iUU35) | ((~iUU35) & (-4133)));
                short sUU16 = (short) (qd.UU() ^ (-16639));
                int[] iArr25 = new int["\u001a8./.4\u001f32?8@<H>EE".length()];
                Xr xr24 = new Xr("\u001a8./.4\u001f32?8@<H>EE");
                int i75 = 0;
                while (xr24.zm()) {
                    int iHm24 = xr24.hm();
                    AbstractC0283bU abstractC0283bUUU24 = AbstractC0283bU.UU(iHm24);
                    iArr25[i75] = abstractC0283bUUU24.kj((abstractC0283bUUU24.bj(iHm24) - ((s42 & i75) + (s42 | i75))) - sUU16);
                    i75++;
                }
                new String(iArr25, 0, i75);
                int iUU36 = GZ.UU();
                Intent intent3 = new Intent(QS.PU("'3(51*$l1-! \u001d!e\u0018\u0019)\u001d\" ^\u0002sp{rxr\u0003l\u0006xthgdh", (short) (((~32500) & iUU36) | ((~iUU36) & 32500))));
                int iUU37 = C0478xe.UU();
                short s43 = (short) ((iUU37 | (-374)) & ((~iUU37) | (~(-374))));
                int[] iArr26 = new int["e;\u0003t)P[|\u000e*\u001d?\r\fI\u001e\u0007x>hpfm~3Yf\u001eR}\f-Jp+".length()];
                Xr xr25 = new Xr("e;\u0003t)P[|\u000e*\u001d?\r\fI\u001e\u0007x>hpfm~3Yf\u001eR}\f-Jp+");
                int i76 = 0;
                while (xr25.zm()) {
                    int iHm25 = xr25.hm();
                    AbstractC0283bU abstractC0283bUUU25 = AbstractC0283bU.UU(iHm25);
                    int iBj17 = abstractC0283bUUU25.bj(iHm25);
                    short s44 = C0495yd.UU[i76 % C0495yd.UU.length];
                    int i77 = (s43 & s43) + (s43 | s43);
                    int i78 = i76;
                    while (i78 != 0) {
                        int i79 = i77 ^ i78;
                        i78 = (i77 & i78) << 1;
                        i77 = i79;
                    }
                    int i80 = s44 ^ i77;
                    iArr26[i76] = abstractC0283bUUU25.kj((i80 & iBj17) + (i80 | iBj17));
                    i76 = (i76 & 1) + (i76 | 1);
                }
                String str9 = new String(iArr26, 0, i76);
                short sUU17 = (short) (GZ.UU() ^ 13272);
                int iUU38 = GZ.UU();
                intent3.putExtra(str9, LX.pU("n?TF\u0019,y\\u", sUU17, (short) ((iUU38 | 21615) & ((~iUU38) | (~21615)))));
                intent3.putExtra(C0470xS.UU("0>5DB=9\u0004JH>?>D\u000bCWTSC\u00110&4.=*10", (short) (Xe.UU() ^ (-8446))), str7);
                int iUU39 = KK.UU();
                short s45 = (short) ((iUU39 | (-22600)) & ((~iUU39) | (~(-22600))));
                int iUU40 = KK.UU();
                intent3.putExtra(ServiceConnectionC0361kT.XU(" .%42-)s:8./.4z3GDC3\u0001!\u0016.6*\u001e-0(11", s45, (short) ((iUU40 | (-20883)) & ((~iUU40) | (~(-20883))))), iIntValue3);
                String packageName = this.activity.getPackageName();
                int iUU41 = C0333iU.UU();
                short s46 = (short) ((iUU41 | 18950) & ((~iUU41) | (~18950)));
                int iUU42 = C0333iU.UU();
                short s47 = (short) ((iUU42 | 31859) & ((~iUU42) | (~31859)));
                int[] iArr27 = new int["{~?t'i I\u0014.i\u001bF\n=".length()];
                Xr xr26 = new Xr("{~?t'i I\u0014.i\u001bF\n=");
                short s48 = 0;
                while (xr26.zm()) {
                    int iHm26 = xr26.hm();
                    AbstractC0283bU abstractC0283bUUU26 = AbstractC0283bU.UU(iHm26);
                    int iBj18 = abstractC0283bUUU26.bj(iHm26);
                    int i81 = s48 * s47;
                    int i82 = (i81 | s46) & ((~i81) | (~s46));
                    while (iBj18 != 0) {
                        int i83 = i82 ^ iBj18;
                        iBj18 = (i82 & iBj18) << 1;
                        i82 = i83;
                    }
                    iArr27[s48] = abstractC0283bUUU26.kj(i82);
                    int i84 = 1;
                    while (i84 != 0) {
                        int i85 = s48 ^ i84;
                        i84 = (s48 & i84) << 1;
                        s48 = i85 == true ? 1 : 0;
                    }
                }
                intent3.putExtra(new String(iArr27, 0, s48), packageName);
                if (str8 != null) {
                    int iUU43 = C0478xe.UU();
                    short s49 = (short) (((~(-9126)) & iUU43) | ((~iUU43) & (-9126)));
                    int[] iArr28 = new int["t+O\u0012\u0017;VPN0\u001f\u000536$>wy038'\u0013\u0010ZU<".length()];
                    Xr xr27 = new Xr("t+O\u0012\u0017;VPN0\u001f\u000536$>wy038'\u0013\u0010ZU<");
                    int i86 = 0;
                    while (xr27.zm()) {
                        int iHm27 = xr27.hm();
                        AbstractC0283bU abstractC0283bUUU27 = AbstractC0283bU.UU(iHm27);
                        int iBj19 = abstractC0283bUUU27.bj(iHm27);
                        short s50 = C0495yd.UU[i86 % C0495yd.UU.length];
                        short s51 = s49;
                        int i87 = i86;
                        while (i87 != 0) {
                            int i88 = s51 ^ i87;
                            i87 = (s51 & i87) << 1;
                            s51 = i88 == true ? 1 : 0;
                        }
                        iArr28[i86] = abstractC0283bUUU27.kj(iBj19 - (((~s51) & s50) | ((~s50) & s51)));
                        i86++;
                    }
                    intent3.putExtra(new String(iArr28, 0, i86), str8);
                }
                if (bool.booleanValue()) {
                    this.f221cordova.startActivityForResult(this, intent3, REQUEST_CODE_SPEECH);
                    return null;
                }
                this.view.post(new oa(this, intent3));
                return null;
            case 51:
                this.view.post(new ZT(this));
                return null;
            default:
                return null;
        }
    }

    private void requestAudioPermission() {
        jcz(293598, new Object[0]);
    }

    private void requestPermission(String str) {
        jcz(41249, str);
    }

    private void startListening(String str, int i, String str2, Boolean bool) {
        jcz(494450, str, Integer.valueOf(i), str2, bool);
    }

    private void stopListening() {
        jcz(468701, new Object[0]);
    }

    @Override // org.apache.cordova.CordovaPlugin
    public boolean execute(String str, JSONArray jSONArray, CallbackContext callbackContext) throws JSONException {
        return ((Boolean) jcz(345056, str, jSONArray, callbackContext)).booleanValue();
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void initialize(CordovaInterface cordovaInterface, CordovaWebView cordovaWebView) {
        jcz(30912, cordovaInterface, cordovaWebView);
    }

    public Object mnz(int i, Object... objArr) {
        return jcz(i, objArr);
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void onActivityResult(int i, int i2, Intent intent) {
        jcz(257513, Integer.valueOf(i), Integer.valueOf(i2), intent);
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void onRequestPermissionResult(int i, String[] strArr, int[] iArr) throws JSONException {
        jcz(149372, Integer.valueOf(i), strArr, iArr);
    }
}
