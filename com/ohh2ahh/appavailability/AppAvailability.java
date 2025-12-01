package com.ohh2ahh.appavailability;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaPlugin;
import org.json.JSONArray;
import org.json.JSONException;
import qe.AbstractC0283bU;
import qe.Bf;
import qe.C0300eb;
import qe.C0470xS;
import qe.C0478xe;
import qe.C0495yd;
import qe.GZ;
import qe.KK;
import qe.TL;
import qe.Xe;
import qe.Xr;
import qe.qd;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class AppAvailability extends CordovaPlugin {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v32, types: [int] */
    private Object Ncz(int i, Object... objArr) throws JSONException, PackageManager.NameNotFoundException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                String str = (String) objArr[0];
                PackageManager packageManager = this.f221cordova.getActivity().getApplicationContext().getPackageManager();
                boolean z = false;
                int iUU = GZ.UU();
                short s = (short) (((~7097) & iUU) | ((~iUU) & 7097));
                int iUU2 = GZ.UU();
                try {
                    if (str.indexOf(TL.JU("cw\u001d", s, (short) ((iUU2 | 27370) & ((~iUU2) | (~27370))))) > -1) {
                        short sUU = (short) (Xe.UU() ^ (-2549));
                        int[] iArr = new int["\u0005l.\u001a\f9f5F\u001d#sNX\f\u001flyD@\u0005\u001aq`\u0001K".length()];
                        Xr xr = new Xr("\u0005l.\u001a\f9f5F\u001d#sNX\f\u001flyD@\u0005\u001aq`\u0001K");
                        short s2 = 0;
                        while (xr.zm()) {
                            int iHm = xr.hm();
                            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                            int iBj = abstractC0283bUUU.bj(iHm);
                            short s3 = C0495yd.UU[s2 % C0495yd.UU.length];
                            int i2 = (sUU & s2) + (sUU | s2);
                            iArr[s2] = abstractC0283bUUU.kj(iBj - ((s3 | i2) & ((~s3) | (~i2))));
                            s2 = (s2 & 1) + (s2 | 1);
                        }
                        z = !packageManager.queryIntentActivities(new Intent(new String(iArr, 0, s2), Uri.parse(str)), 0).isEmpty();
                    } else {
                        packageManager.getPackageInfo(str, 128);
                        z = true;
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                }
                return Boolean.valueOf(z);
            case 2:
            case 4:
            case 5:
            default:
                return null;
            case 3:
                String str2 = (String) objArr[0];
                CallbackContext callbackContext = (CallbackContext) objArr[1];
                PackageManager packageManager2 = this.f221cordova.getActivity().getApplicationContext().getPackageManager();
                boolean z2 = false;
                int iUU3 = KK.UU();
                try {
                    if (str2.indexOf(C0470xS.UU("\u000f\u0005\u0006", (short) (((~(-20027)) & iUU3) | ((~iUU3) & (-20027))))) > -1) {
                        int iUU4 = C0478xe.UU();
                        short s4 = (short) ((iUU4 | (-27859)) & ((~iUU4) | (~(-27859))));
                        int iUU5 = C0478xe.UU();
                        short s5 = (short) ((iUU5 | (-2173)) & ((~iUU5) | (~(-2173))));
                        int[] iArr2 = new int["R`Wfd_[&bhoakr-advlss4]QNa".length()];
                        Xr xr2 = new Xr("R`Wfd_[&bhoakr-advlss4]QNa");
                        short s6 = 0;
                        while (xr2.zm()) {
                            int iHm2 = xr2.hm();
                            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                            int iBj2 = abstractC0283bUUU2.bj(iHm2) - (s4 + s6);
                            iArr2[s6] = abstractC0283bUUU2.kj((iBj2 & s5) + (iBj2 | s5));
                            int i3 = 1;
                            while (i3 != 0) {
                                int i4 = s6 ^ i3;
                                i3 = (s6 & i3) << 1;
                                s6 = i4 == true ? 1 : 0;
                            }
                        }
                        boolean zIsEmpty = packageManager2.queryIntentActivities(new Intent(new String(iArr2, 0, s6), Uri.parse(str2)), 0).isEmpty();
                        z2 = (zIsEmpty || 1 != 0) && (!zIsEmpty || 1 == 0);
                    } else {
                        packageManager2.getPackageInfo(str2, 128);
                        z2 = true;
                    }
                } catch (PackageManager.NameNotFoundException unused2) {
                }
                if (z2) {
                    callbackContext.success();
                    return null;
                }
                callbackContext.error("");
                return null;
            case 6:
                String str3 = (String) objArr[0];
                JSONArray jSONArray = (JSONArray) objArr[1];
                CallbackContext callbackContext2 = (CallbackContext) objArr[2];
                int iUU6 = Bf.UU();
                short s7 = (short) ((iUU6 | (-10016)) & ((~iUU6) | (~(-10016))));
                int[] iArr3 = new int["040-4\t='.0$$*,(26".length()];
                Xr xr3 = new Xr("040-4\t='.0$$*,(26");
                int i5 = 0;
                while (xr3.zm()) {
                    int iHm3 = xr3.hm();
                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                    int iBj3 = abstractC0283bUUU3.bj(iHm3);
                    short s8 = s7;
                    int i6 = i5;
                    while (i6 != 0) {
                        int i7 = s8 ^ i6;
                        i6 = (s8 & i6) << 1;
                        s8 = i7 == true ? 1 : 0;
                    }
                    iArr3[i5] = abstractC0283bUUU3.kj((s8 & iBj3) + (s8 | iBj3));
                    int i8 = 1;
                    while (i8 != 0) {
                        int i9 = i5 ^ i8;
                        i8 = (i5 & i8) << 1;
                        i5 = i9;
                    }
                }
                boolean z3 = false;
                if (str3.equals(new String(iArr3, 0, i5))) {
                    String string = jSONArray.getString(0);
                    PackageManager packageManager3 = this.f221cordova.getActivity().getApplicationContext().getPackageManager();
                    boolean z4 = false;
                    short sUU2 = (short) (Xe.UU() ^ (-3795));
                    int[] iArr4 = new int["4('".length()];
                    Xr xr4 = new Xr("4('");
                    int i10 = 0;
                    while (xr4.zm()) {
                        int iHm4 = xr4.hm();
                        AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                        iArr4[i10] = abstractC0283bUUU4.kj((sUU2 & sUU2) + (sUU2 | sUU2) + i10 + abstractC0283bUUU4.bj(iHm4));
                        i10 = (i10 & 1) + (i10 | 1);
                    }
                    try {
                        if (string.indexOf(new String(iArr4, 0, i10)) > -1) {
                            int iUU7 = qd.UU();
                            z4 = !packageManager3.queryIntentActivities(new Intent(C0300eb.QU("FTKZPKG\u0012FLSEGN\t=8J@G?\u007f)\u001d\u0012%", (short) (((~(-31586)) & iUU7) | ((~iUU7) & (-31586)))), Uri.parse(string)), 0).isEmpty();
                        } else {
                            packageManager3.getPackageInfo(string, 128);
                            z4 = true;
                        }
                    } catch (PackageManager.NameNotFoundException unused3) {
                    }
                    if (z4) {
                        callbackContext2.success();
                    } else {
                        callbackContext2.error("");
                    }
                    z3 = true;
                }
                return Boolean.valueOf(z3);
        }
    }

    private void checkAvailability(String str, CallbackContext callbackContext) throws JSONException, PackageManager.NameNotFoundException {
        Ncz(494403, str, callbackContext);
    }

    public boolean appInstalled(String str) {
        return ((Boolean) Ncz(314151, str)).booleanValue();
    }

    @Override // org.apache.cordova.CordovaPlugin
    public boolean execute(String str, JSONArray jSONArray, CallbackContext callbackContext) throws JSONException {
        return ((Boolean) Ncz(51506, str, jSONArray, callbackContext)).booleanValue();
    }

    public Object mnz(int i, Object... objArr) {
        return Ncz(i, objArr);
    }
}
