package org.apache.cordova.dialogs;

import android.R;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.widget.EditText;
import android.widget.TextView;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaInterface;
import org.apache.cordova.CordovaPlugin;
import org.apache.cordova.LOG;
import org.apache.cordova.PluginResult;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import qe.AbstractC0283bU;
import qe.Bf;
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
import qe.TL;
import qe.XW;
import qe.Xe;
import qe.Xr;
import qe.ZK;
import qe.qd;
import qe.uq;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class Notification extends CordovaPlugin {
    private static final String ACTION_ACTIVITY_START;
    private static final String ACTION_ACTIVITY_STOP;
    private static final String ACTION_ALERT;
    private static final String ACTION_BEEP;
    private static final String ACTION_CONFIRM;
    private static final String ACTION_PROGRESS_START;
    private static final String ACTION_PROGRESS_STOP;
    private static final String ACTION_PROGRESS_VALUE;
    private static final String ACTION_PROMPT;
    private static final long BEEP_TIMEOUT = 5000;
    private static final long BEEP_WAIT_TINE = 100;
    private static final String LOG_TAG;
    public int confirmResult = -1;
    public ProgressDialog spinnerDialog = null;
    public ProgressDialog progressDialog = null;

    /* renamed from: org.apache.cordova.dialogs.Notification$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ long val$count;

        public AnonymousClass1(long j) {
            this.val$count = j;
        }

        @Override // java.lang.Runnable
        public void run() throws InterruptedException {
            Ringtone ringtone = RingtoneManager.getRingtone(Notification.this.f221cordova.getActivity().getBaseContext(), RingtoneManager.getDefaultUri(2));
            if (ringtone != null) {
                for (long j = 0; j < this.val$count; j = (j & 1) + (j | 1)) {
                    ringtone.play();
                    long j2 = 5000;
                    while (ringtone.isPlaying() && j2 > 0) {
                        j2 -= Notification.BEEP_WAIT_TINE;
                        try {
                            Thread.sleep(Notification.BEEP_WAIT_TINE);
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                        }
                    }
                }
            }
        }
    }

    /* renamed from: org.apache.cordova.dialogs.Notification$2, reason: invalid class name */
    public class AnonymousClass2 implements Runnable {
        final /* synthetic */ String val$buttonLabel;
        final /* synthetic */ CallbackContext val$callbackContext;
        final /* synthetic */ CordovaInterface val$cordova;
        final /* synthetic */ String val$message;
        final /* synthetic */ String val$title;

        public AnonymousClass2(CordovaInterface cordovaInterface, String str, String str2, String str3, CallbackContext callbackContext) {
            this.val$cordova = cordovaInterface;
            this.val$message = str;
            this.val$title = str2;
            this.val$buttonLabel = str3;
            this.val$callbackContext = callbackContext;
        }

        @Override // java.lang.Runnable
        public void run() {
            AlertDialog.Builder builderM2062$$Nest$mcreateDialog = Notification.m2062$$Nest$mcreateDialog(Notification.this, this.val$cordova);
            builderM2062$$Nest$mcreateDialog.setMessage(this.val$message);
            builderM2062$$Nest$mcreateDialog.setTitle(this.val$title);
            builderM2062$$Nest$mcreateDialog.setCancelable(true);
            builderM2062$$Nest$mcreateDialog.setPositiveButton(this.val$buttonLabel, new DialogInterface.OnClickListener() { // from class: org.apache.cordova.dialogs.Notification.2.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                    AnonymousClass2.this.val$callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.OK, 0));
                }
            });
            builderM2062$$Nest$mcreateDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: org.apache.cordova.dialogs.Notification.2.2
                @Override // android.content.DialogInterface.OnCancelListener
                public void onCancel(DialogInterface dialogInterface) {
                    dialogInterface.dismiss();
                    AnonymousClass2.this.val$callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.OK, 0));
                }
            });
            Notification.m2061$$Nest$mchangeTextDirection(Notification.this, builderM2062$$Nest$mcreateDialog);
        }
    }

    /* renamed from: org.apache.cordova.dialogs.Notification$3, reason: invalid class name */
    public class AnonymousClass3 implements Runnable {
        final /* synthetic */ JSONArray val$buttonLabels;
        final /* synthetic */ CallbackContext val$callbackContext;
        final /* synthetic */ CordovaInterface val$cordova;
        final /* synthetic */ String val$message;
        final /* synthetic */ String val$title;

        public AnonymousClass3(CordovaInterface cordovaInterface, String str, String str2, JSONArray jSONArray, CallbackContext callbackContext) {
            this.val$cordova = cordovaInterface;
            this.val$message = str;
            this.val$title = str2;
            this.val$buttonLabels = jSONArray;
            this.val$callbackContext = callbackContext;
        }

        @Override // java.lang.Runnable
        public void run() {
            AlertDialog.Builder builderM2062$$Nest$mcreateDialog = Notification.m2062$$Nest$mcreateDialog(Notification.this, this.val$cordova);
            builderM2062$$Nest$mcreateDialog.setMessage(this.val$message);
            builderM2062$$Nest$mcreateDialog.setTitle(this.val$title);
            builderM2062$$Nest$mcreateDialog.setCancelable(true);
            int length = this.val$buttonLabels.length();
            int iUU = ZK.UU();
            short s = (short) (((~13445) & iUU) | ((~iUU) & 13445));
            short sUU = (short) (ZK.UU() ^ 14400);
            int[] iArr = new int["{\u001c \u0014\u0010\u0012\u000b\b\u001a\u000e\u0013\u0011".length()];
            Xr xr = new Xr("{\u001c \u0014\u0010\u0012\u000b\b\u001a\u000e\u0013\u0011");
            int i = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                int i2 = s + i;
                while (iBj != 0) {
                    int i3 = i2 ^ iBj;
                    iBj = (i2 & iBj) << 1;
                    i2 = i3;
                }
                iArr[i] = abstractC0283bUUU.kj(i2 - sUU);
                i++;
            }
            String str = new String(iArr, 0, i);
            if (length > 0) {
                try {
                    builderM2062$$Nest$mcreateDialog.setNegativeButton(this.val$buttonLabels.getString(0), new DialogInterface.OnClickListener() { // from class: org.apache.cordova.dialogs.Notification.3.1
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i4) {
                            dialogInterface.dismiss();
                            AnonymousClass3.this.val$callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.OK, 1));
                        }
                    });
                } catch (JSONException unused) {
                    int iUU2 = C0333iU.UU();
                    LOG.d(str, C0470xS.kU("\f\u0016\u0013\u0013\u000b?+.:?5<<n??q9=GIKw;OOPLL\r", (short) ((iUU2 | 16572) & ((~iUU2) | (~16572)))));
                }
            }
            if (this.val$buttonLabels.length() > 1) {
                try {
                    builderM2062$$Nest$mcreateDialog.setNeutralButton(this.val$buttonLabels.getString(1), new DialogInterface.OnClickListener() { // from class: org.apache.cordova.dialogs.Notification.3.2
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i4) {
                            dialogInterface.dismiss();
                            AnonymousClass3.this.val$callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.OK, 2));
                        }
                    });
                } catch (JSONException unused2) {
                    short sUU2 = (short) (GZ.UU() ^ 31248);
                    int iUU3 = GZ.UU();
                    LOG.d(str, C0388nq.GU("`hcaW\nst~\u0002uzx)wu&xifqod\u001f`rpoig&", sUU2, (short) (((~7541) & iUU3) | ((~iUU3) & 7541))));
                }
            }
            if (this.val$buttonLabels.length() > 2) {
                try {
                    builderM2062$$Nest$mcreateDialog.setPositiveButton(this.val$buttonLabels.getString(2), new DialogInterface.OnClickListener() { // from class: org.apache.cordova.dialogs.Notification.3.3
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i4) {
                            dialogInterface.dismiss();
                            AnonymousClass3.this.val$callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.OK, 3));
                        }
                    });
                } catch (JSONException unused3) {
                    int iUU4 = Xe.UU();
                    short s2 = (short) (((~(-20041)) & iUU4) | ((~iUU4) & (-20041)));
                    int[] iArr2 = new int["hroog\u001c\b\u000b\u0017\u001c\u0012\u0019\u0019K\u001c\u001cN$\u0019\u001b%\u0018T\u0018,,-))i".length()];
                    Xr xr2 = new Xr("hroog\u001c\b\u000b\u0017\u001c\u0012\u0019\u0019K\u001c\u001cN$\u0019\u001b%\u0018T\u0018,,-))i");
                    int i4 = 0;
                    while (xr2.zm()) {
                        int iHm2 = xr2.hm();
                        AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                        iArr2[i4] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - ((s2 + s2) + i4));
                        i4 = (i4 & 1) + (i4 | 1);
                    }
                    LOG.d(str, new String(iArr2, 0, i4));
                }
            }
            builderM2062$$Nest$mcreateDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: org.apache.cordova.dialogs.Notification.3.4
                @Override // android.content.DialogInterface.OnCancelListener
                public void onCancel(DialogInterface dialogInterface) {
                    dialogInterface.dismiss();
                    AnonymousClass3.this.val$callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.OK, 0));
                }
            });
            Notification.m2061$$Nest$mchangeTextDirection(Notification.this, builderM2062$$Nest$mcreateDialog);
        }
    }

    /* renamed from: org.apache.cordova.dialogs.Notification$4, reason: invalid class name */
    public class AnonymousClass4 implements Runnable {
        final /* synthetic */ JSONArray val$buttonLabels;
        final /* synthetic */ CallbackContext val$callbackContext;
        final /* synthetic */ CordovaInterface val$cordova;
        final /* synthetic */ String val$defaultText;
        final /* synthetic */ String val$message;
        final /* synthetic */ String val$title;

        public AnonymousClass4(CordovaInterface cordovaInterface, String str, String str2, String str3, JSONArray jSONArray, CallbackContext callbackContext) {
            this.val$cordova = cordovaInterface;
            this.val$defaultText = str;
            this.val$message = str2;
            this.val$title = str3;
            this.val$buttonLabels = jSONArray;
            this.val$callbackContext = callbackContext;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v56, types: [int] */
        @Override // java.lang.Runnable
        public void run() {
            final EditText editText = new EditText(this.val$cordova.getActivity());
            editText.setTextColor(this.val$cordova.getActivity().getResources().getColor(R.color.primary_text_light));
            editText.setText(this.val$defaultText);
            AlertDialog.Builder builderM2062$$Nest$mcreateDialog = Notification.m2062$$Nest$mcreateDialog(Notification.this, this.val$cordova);
            builderM2062$$Nest$mcreateDialog.setMessage(this.val$message);
            builderM2062$$Nest$mcreateDialog.setTitle(this.val$title);
            builderM2062$$Nest$mcreateDialog.setCancelable(true);
            builderM2062$$Nest$mcreateDialog.setView(editText);
            final JSONObject jSONObject = new JSONObject();
            int length = this.val$buttonLabels.length();
            int iUU = Bf.UU();
            short s = (short) ((iUU | (-19599)) & ((~iUU) | (~(-19599))));
            int iUU2 = Bf.UU();
            short s2 = (short) (((~(-1578)) & iUU2) | ((~iUU2) & (-1578)));
            int[] iArr = new int["\u001b;?3/1*'9-20".length()];
            Xr xr = new Xr("\u001b;?3/1*'9-20");
            short s3 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                int i = s + s3;
                while (iBj != 0) {
                    int i2 = i ^ iBj;
                    iBj = (i & iBj) << 1;
                    i = i2;
                }
                iArr[s3] = abstractC0283bUUU.kj(i - s2);
                s3 = (s3 & 1) + (s3 | 1);
            }
            String str = new String(iArr, 0, s3);
            if (length > 0) {
                try {
                    builderM2062$$Nest$mcreateDialog.setNegativeButton(this.val$buttonLabels.getString(0), new DialogInterface.OnClickListener() { // from class: org.apache.cordova.dialogs.Notification.4.1
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r0v21, types: [int] */
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i3) throws JSONException {
                            dialogInterface.dismiss();
                            try {
                                JSONObject jSONObject2 = jSONObject;
                                short sUU = (short) (C0478xe.UU() ^ (-31365));
                                int iUU3 = C0478xe.UU();
                                jSONObject2.put(XW.jU("X!\u0016\u0016\rV\u0001U\u0011\u001cn", sUU, (short) ((iUU3 | (-26273)) & ((~iUU3) | (~(-26273))))), 1);
                                jSONObject.put(uq.vU("LRQWS\u0011", (short) (GZ.UU() ^ 20517)), editText.getText().toString().trim().length() == 0 ? AnonymousClass4.this.val$defaultText : editText.getText());
                            } catch (JSONException e) {
                                int iUU4 = qd.UU();
                                short s4 = (short) (((~(-20605)) & iUU4) | ((~iUU4) & (-20605)));
                                int iUU5 = qd.UU();
                                short s5 = (short) ((iUU5 | (-12150)) & ((~iUU5) | (~(-12150))));
                                int[] iArr2 = new int["/xcB%\u0012qYR5!\n".length()];
                                Xr xr2 = new Xr("/xcB%\u0012qYR5!\n");
                                short s6 = 0;
                                while (xr2.zm()) {
                                    int iHm2 = xr2.hm();
                                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                                    int iBj2 = abstractC0283bUUU2.bj(iHm2);
                                    int i4 = s6 * s5;
                                    iArr2[s6] = abstractC0283bUUU2.kj(iBj2 - (((~s4) & i4) | ((~i4) & s4)));
                                    s6 = (s6 & 1) + (s6 | 1);
                                }
                                String str2 = new String(iArr2, 0, s6);
                                short sUU2 = (short) (ZK.UU() ^ 31225);
                                int iUU6 = ZK.UU();
                                LOG.d(str2, C0368kv.BU("u\u007f||t)\u0015\u0018$)\u001f&&X))[#'135a%99:66v", sUU2, (short) (((~16754) & iUU6) | ((~iUU6) & 16754))), e);
                            }
                            AnonymousClass4.this.val$callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.OK, jSONObject));
                        }
                    });
                } catch (JSONException unused) {
                    LOG.d(str, C0470xS.kU("kurrj\u001f\u000b\u000e\u001a\u001f\u0015\u001c\u001cN\u001f\u001fQ\u0019\u001d')+W\u001b//0,,l", (short) (qd.UU() ^ (-21282))));
                }
            }
            if (this.val$buttonLabels.length() > 1) {
                try {
                    builderM2062$$Nest$mcreateDialog.setNeutralButton(this.val$buttonLabels.getString(1), new DialogInterface.OnClickListener() { // from class: org.apache.cordova.dialogs.Notification.4.2
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i3) throws JSONException {
                            dialogInterface.dismiss();
                            try {
                                JSONObject jSONObject2 = jSONObject;
                                int iUU3 = Bf.UU();
                                jSONObject2.put(QS.PU("Qca`ZX2VKK]", (short) ((iUU3 | (-9755)) & ((~iUU3) | (~(-9755))))), 2);
                                jSONObject.put(Lq.xU("g<Lq1\u001a", (short) (KK.UU() ^ (-7276))), editText.getText().toString().trim().length() == 0 ? AnonymousClass4.this.val$defaultText : editText.getText());
                            } catch (JSONException e) {
                                String strPU = LX.pU("\u000f\u0002!\u0012gzr\u0003\u001f\u0019A}", (short) (Bf.UU() ^ (-836)), (short) (Bf.UU() ^ (-9264)));
                                int iUU4 = qd.UU();
                                LOG.d(strPU, C0470xS.UU("\u0007\u0011\u000e\u000e\u0006:&)5:077i::lA43@@7s7KKLHH\t", (short) ((iUU4 | (-15748)) & ((~iUU4) | (~(-15748))))), e);
                            }
                            AnonymousClass4.this.val$callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.OK, jSONObject));
                        }
                    });
                } catch (JSONException unused2) {
                    int iUU3 = C0333iU.UU();
                    LOG.d(str, C0388nq.GU("\u0017\u001f\u001a\u0018\u000e@*+58,1/_.,\\/ \u001d(&\u001bU\u0017)'& \u001e\\", (short) ((iUU3 | 14258) & ((~iUU3) | (~14258))), (short) (C0333iU.UU() ^ 31066)));
                }
            }
            if (this.val$buttonLabels.length() > 2) {
                try {
                    builderM2062$$Nest$mcreateDialog.setPositiveButton(this.val$buttonLabels.getString(2), new DialogInterface.OnClickListener() { // from class: org.apache.cordova.dialogs.Notification.4.3
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r0v12, types: [int] */
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i3) throws JSONException {
                            dialogInterface.dismiss();
                            try {
                                JSONObject jSONObject2 = jSONObject;
                                short sUU = (short) (C0478xe.UU() ^ (-16971));
                                short sUU2 = (short) (C0478xe.UU() ^ (-3758));
                                int[] iArr2 = new int["H\\\\]YY5[RTh".length()];
                                Xr xr2 = new Xr("H\\\\]YY5[RTh");
                                short s4 = 0;
                                while (xr2.zm()) {
                                    int iHm2 = xr2.hm();
                                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                                    iArr2[s4] = abstractC0283bUUU2.kj((abstractC0283bUUU2.bj(iHm2) - (sUU + s4)) + sUU2);
                                    int i4 = 1;
                                    while (i4 != 0) {
                                        int i5 = s4 ^ i4;
                                        i4 = (s4 & i4) << 1;
                                        s4 = i5 == true ? 1 : 0;
                                    }
                                }
                                jSONObject2.put(new String(iArr2, 0, s4), 3);
                                JSONObject jSONObject3 = jSONObject;
                                int iUU4 = qd.UU();
                                short s5 = (short) (((~(-31140)) & iUU4) | ((~iUU4) & (-31140)));
                                short sUU3 = (short) (qd.UU() ^ (-18622));
                                int[] iArr3 = new int["\u0014m}\r\u0019i".length()];
                                Xr xr3 = new Xr("\u0014m}\r\u0019i");
                                short s6 = 0;
                                while (xr3.zm()) {
                                    int iHm3 = xr3.hm();
                                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                                    int iBj2 = abstractC0283bUUU3.bj(iHm3);
                                    int i6 = s6 * sUU3;
                                    int i7 = (i6 | s5) & ((~i6) | (~s5));
                                    while (iBj2 != 0) {
                                        int i8 = i7 ^ iBj2;
                                        iBj2 = (i7 & iBj2) << 1;
                                        i7 = i8;
                                    }
                                    iArr3[s6] = abstractC0283bUUU3.kj(i7);
                                    int i9 = 1;
                                    while (i9 != 0) {
                                        int i10 = s6 ^ i9;
                                        i9 = (s6 & i9) << 1;
                                        s6 = i10 == true ? 1 : 0;
                                    }
                                }
                                jSONObject3.put(new String(iArr3, 0, s6), editText.getText().toString().trim().length() == 0 ? AnonymousClass4.this.val$defaultText : editText.getText());
                            } catch (JSONException e) {
                                String strVU = C0520zr.VU("\u0006wZ,h6XVF\f\u001cp", (short) (qd.UU() ^ (-9389)));
                                int iUU5 = Xe.UU();
                                short s7 = (short) ((iUU5 | (-5890)) & ((~iUU5) | (~(-5890))));
                                int[] iArr4 = new int["&.)'\u001dO9:DG;@>n=;k?22:+e'9760.l".length()];
                                Xr xr4 = new Xr("&.)'\u001dO9:DG;@>n=;k?22:+e'9760.l");
                                short s8 = 0;
                                while (xr4.zm()) {
                                    int iHm4 = xr4.hm();
                                    AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                                    int iBj3 = abstractC0283bUUU4.bj(iHm4);
                                    int i11 = (s7 & s8) + (s7 | s8);
                                    while (iBj3 != 0) {
                                        int i12 = i11 ^ iBj3;
                                        iBj3 = (i11 & iBj3) << 1;
                                        i11 = i12;
                                    }
                                    iArr4[s8] = abstractC0283bUUU4.kj(i11);
                                    s8 = (s8 & 1) + (s8 | 1);
                                }
                                LOG.d(strVU, new String(iArr4, 0, s8), e);
                            }
                            AnonymousClass4.this.val$callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.OK, jSONObject));
                        }
                    });
                } catch (JSONException unused3) {
                    int iUU4 = qd.UU();
                    short s4 = (short) (((~(-7417)) & iUU4) | ((~iUU4) & (-7417)));
                    int[] iArr2 = new int["4>;;3gSVbg]dd\u0017gg\u001aodfpc cwwxtt5".length()];
                    Xr xr2 = new Xr("4>;;3gSVbg]dd\u0017gg\u001aodfpc cwwxtt5");
                    int i3 = 0;
                    while (xr2.zm()) {
                        int iHm2 = xr2.hm();
                        AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                        int iBj2 = abstractC0283bUUU2.bj(iHm2);
                        int i4 = (s4 & s4) + (s4 | s4);
                        int i5 = i3;
                        while (i5 != 0) {
                            int i6 = i4 ^ i5;
                            i5 = (i4 & i5) << 1;
                            i4 = i6;
                        }
                        iArr2[i3] = abstractC0283bUUU2.kj(iBj2 - i4);
                        int i7 = 1;
                        while (i7 != 0) {
                            int i8 = i3 ^ i7;
                            i7 = (i3 & i7) << 1;
                            i3 = i8;
                        }
                    }
                    LOG.d(str, new String(iArr2, 0, i3));
                }
            }
            builderM2062$$Nest$mcreateDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: org.apache.cordova.dialogs.Notification.4.4
                @Override // android.content.DialogInterface.OnCancelListener
                public void onCancel(DialogInterface dialogInterface) throws JSONException {
                    dialogInterface.dismiss();
                    try {
                        jSONObject.put(C0317gZ.KU("L^\\[US-QFFX", (short) (Bf.UU() ^ (-14294))), 0);
                        JSONObject jSONObject2 = jSONObject;
                        short sUU = (short) (Xe.UU() ^ (-17967));
                        int[] iArr3 = new int["\u0011\u0015\u0016\u001a\u0018S".length()];
                        Xr xr3 = new Xr("\u0011\u0015\u0016\u001a\u0018S");
                        int i9 = 0;
                        while (xr3.zm()) {
                            int iHm3 = xr3.hm();
                            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                            int iBj3 = abstractC0283bUUU3.bj(iHm3);
                            int i10 = ((~i9) & sUU) | ((~sUU) & i9);
                            while (iBj3 != 0) {
                                int i11 = i10 ^ iBj3;
                                iBj3 = (i10 & iBj3) << 1;
                                i10 = i11;
                            }
                            iArr3[i9] = abstractC0283bUUU3.kj(i10);
                            int i12 = 1;
                            while (i12 != 0) {
                                int i13 = i9 ^ i12;
                                i12 = (i9 & i12) << 1;
                                i9 = i13;
                            }
                        }
                        jSONObject2.put(new String(iArr3, 0, i9), editText.getText().toString().trim().length() == 0 ? AnonymousClass4.this.val$defaultText : editText.getText());
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    AnonymousClass4.this.val$callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.OK, jSONObject));
                }
            });
            Notification.m2061$$Nest$mchangeTextDirection(Notification.this, builderM2062$$Nest$mcreateDialog);
        }
    }

    /* renamed from: org.apache.cordova.dialogs.Notification$5, reason: invalid class name */
    public class AnonymousClass5 implements Runnable {
        final /* synthetic */ CordovaInterface val$cordova;
        final /* synthetic */ String val$message;
        final /* synthetic */ Notification val$notification;
        final /* synthetic */ String val$title;

        public AnonymousClass5(Notification notification, CordovaInterface cordovaInterface, String str, String str2) {
            this.val$notification = notification;
            this.val$cordova = cordovaInterface;
            this.val$title = str;
            this.val$message = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.val$notification.spinnerDialog = Notification.m2063$$Nest$mcreateProgressDialog(Notification.this, this.val$cordova);
            this.val$notification.spinnerDialog.setTitle(this.val$title);
            this.val$notification.spinnerDialog.setMessage(this.val$message);
            this.val$notification.spinnerDialog.setCancelable(true);
            this.val$notification.spinnerDialog.setIndeterminate(true);
            this.val$notification.spinnerDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: org.apache.cordova.dialogs.Notification.5.1
                @Override // android.content.DialogInterface.OnCancelListener
                public void onCancel(DialogInterface dialogInterface) {
                    AnonymousClass5.this.val$notification.spinnerDialog = null;
                }
            });
            this.val$notification.spinnerDialog.show();
        }
    }

    /* renamed from: org.apache.cordova.dialogs.Notification$6, reason: invalid class name */
    public class AnonymousClass6 implements Runnable {
        final /* synthetic */ CordovaInterface val$cordova;
        final /* synthetic */ String val$message;
        final /* synthetic */ Notification val$notification;
        final /* synthetic */ String val$title;

        public AnonymousClass6(Notification notification, CordovaInterface cordovaInterface, String str, String str2) {
            this.val$notification = notification;
            this.val$cordova = cordovaInterface;
            this.val$title = str;
            this.val$message = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.val$notification.progressDialog = Notification.m2063$$Nest$mcreateProgressDialog(Notification.this, this.val$cordova);
            this.val$notification.progressDialog.setProgressStyle(1);
            this.val$notification.progressDialog.setTitle(this.val$title);
            this.val$notification.progressDialog.setMessage(this.val$message);
            this.val$notification.progressDialog.setCancelable(true);
            this.val$notification.progressDialog.setMax(100);
            this.val$notification.progressDialog.setProgress(0);
            this.val$notification.progressDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: org.apache.cordova.dialogs.Notification.6.1
                @Override // android.content.DialogInterface.OnCancelListener
                public void onCancel(DialogInterface dialogInterface) {
                    AnonymousClass6.this.val$notification.progressDialog = null;
                }
            });
            this.val$notification.progressDialog.show();
        }
    }

    /* renamed from: -$$Nest$mchangeTextDirection, reason: not valid java name */
    static /* bridge */ /* synthetic */ void m2061$$Nest$mchangeTextDirection(Notification notification, AlertDialog.Builder builder) {
        builder.create();
        ((TextView) builder.show().findViewById(R.id.message)).setTextDirection(5);
    }

    /* renamed from: -$$Nest$mcreateDialog, reason: not valid java name */
    static /* bridge */ /* synthetic */ AlertDialog.Builder m2062$$Nest$mcreateDialog(Notification notification, CordovaInterface cordovaInterface) {
        return new AlertDialog.Builder(cordovaInterface.getActivity(), 5);
    }

    /* renamed from: -$$Nest$mcreateProgressDialog, reason: not valid java name */
    static /* bridge */ /* synthetic */ ProgressDialog m2063$$Nest$mcreateProgressDialog(Notification notification, CordovaInterface cordovaInterface) {
        return new ProgressDialog(cordovaInterface.getActivity(), 5);
    }

    static {
        int i = ((~(-815137420)) & 815167172) | ((~815167172) & (-815137420));
        int i2 = ((~(-1831740150)) & 1831751257) | ((~1831751257) & (-1831740150));
        short sUU = (short) (Bf.UU() ^ i);
        int iUU = Bf.UU();
        LOG_TAG = LK.qU("q\u0005C2i$\u0014JW\u0006D9", sUU, (short) (((~i2) & iUU) | ((~iUU) & i2)));
        int iUU2 = Xe.UU();
        int i3 = ((~430337943) & iUU2) | ((~iUU2) & 430337943);
        int iUU3 = C0478xe.UU();
        int i4 = (1049805240 | (-819344969)) & ((~1049805240) | (~(-819344969)));
        int i5 = ((~i4) & iUU3) | ((~iUU3) & i4);
        int iUU4 = Bf.UU();
        short s = (short) (((~i3) & iUU4) | ((~iUU4) & i3));
        short sUU2 = (short) (Bf.UU() ^ i5);
        int[] iArr = new int["Y\\ZY]b".length()];
        Xr xr = new Xr("Y\\ZY]b");
        int i6 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[i6] = abstractC0283bUUU.kj((abstractC0283bUUU.bj(iHm) - ((s & i6) + (s | i6))) - sUU2);
            i6++;
        }
        ACTION_PROMPT = new String(iArr, 0, i6);
        int iUU5 = qd.UU();
        int i7 = (iUU5 | 609673694) & ((~iUU5) | (~609673694));
        int iUU6 = ZK.UU();
        ACTION_PROGRESS_VALUE = QS.PU(";<8/9+87\u0019#-5$", (short) ((iUU6 | i7) & ((~iUU6) | (~i7))));
        int i8 = ((1903824716 | 445744425) & ((~1903824716) | (~445744425))) ^ (-1810600635);
        int iUU7 = Bf.UU();
        ACTION_PROGRESS_STOP = Lq.xU("\u0019ut\r\u0010W9\u00124yj\u0012", (short) (((~i8) & iUU7) | ((~iUU7) & i8)));
        int iUU8 = qd.UU();
        int i9 = 418808794 ^ (-1017124828);
        int i10 = (iUU8 | i9) & ((~iUU8) | (~i9));
        int iUU9 = Xe.UU();
        int i11 = ((~430321315) & iUU9) | ((~iUU9) & 430321315);
        int iUU10 = KK.UU();
        short s2 = (short) (((~i10) & iUU10) | ((~iUU10) & i10));
        int iUU11 = KK.UU();
        ACTION_PROGRESS_START = LX.pU("\t2\rq?\u001a*W!\u0010K\u001aE", s2, (short) (((~i11) & iUU11) | ((~iUU11) & i11)));
        short sUU3 = (short) (qd.UU() ^ ((1355920009 | (-1355923440)) & ((~1355920009) | (~(-1355923440)))));
        int[] iArr2 = new int["#00)-73".length()];
        Xr xr2 = new Xr("#00)-73");
        int i12 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            iArr2[i12] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - (sUU3 + i12));
            i12++;
        }
        ACTION_CONFIRM = new String(iArr2, 0, i12);
        int iUU12 = C0333iU.UU();
        int i13 = 1114494314 ^ 2058955461;
        int i14 = (iUU12 | i13) & ((~iUU12) | (~i13));
        int i15 = (1071228691 | (-1071240641)) & ((~1071228691) | (~(-1071240641)));
        short sUU4 = (short) (Xe.UU() ^ i14);
        short sUU5 = (short) (Xe.UU() ^ i15);
        int[] iArr3 = new int[",01=".length()];
        Xr xr3 = new Xr(",01=");
        short s3 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            iArr3[s3] = abstractC0283bUUU3.kj((abstractC0283bUUU3.bj(iHm3) - (sUU4 + s3)) + sUU5);
            int i16 = 1;
            while (i16 != 0) {
                int i17 = s3 ^ i16;
                i16 = (s3 & i16) << 1;
                s3 = i17 == true ? 1 : 0;
            }
        }
        ACTION_BEEP = new String(iArr3, 0, s3);
        int iUU13 = qd.UU();
        int i18 = ((~(-609654080)) & iUU13) | ((~iUU13) & (-609654080));
        int i19 = 1252292015 ^ 857060415;
        int i20 = ((~(-2041682368)) & i19) | ((~i19) & (-2041682368));
        short sUU6 = (short) (qd.UU() ^ i18);
        int iUU14 = qd.UU();
        ACTION_ALERT = TL.JU("JY\u0014#e", sUU6, (short) ((iUU14 | i20) & ((~iUU14) | (~i20))));
        int i21 = ((~(-2106950520)) & 2106977225) | ((~2106977225) & (-2106950520));
        int iUU15 = Bf.UU();
        short s4 = (short) ((iUU15 | i21) & ((~iUU15) | (~i21)));
        int[] iArr4 = new int["\f\\\f\u0019\u0006C:\u007f6ch\u0004".length()];
        Xr xr4 = new Xr("\f\\\f\u0019\u0006C:\u007f6ch\u0004");
        int i22 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            iArr4[i22] = abstractC0283bUUU4.kj(abstractC0283bUUU4.bj(iHm4) - (C0495yd.UU[i22 % C0495yd.UU.length] ^ (s4 + i22)));
            i22++;
        }
        ACTION_ACTIVITY_STOP = new String(iArr4, 0, i22);
        int iUU16 = GZ.UU();
        short sUU7 = (short) (ZK.UU() ^ (((~768034611) & iUU16) | ((~iUU16) & 768034611)));
        int[] iArr5 = new int["\u0001\u0002\u0012\u0006\u0012\u0004\u000e\u0012j\u000bv\u0007\b".length()];
        Xr xr5 = new Xr("\u0001\u0002\u0012\u0006\u0012\u0004\u000e\u0012j\u000bv\u0007\b");
        int i23 = 0;
        while (xr5.zm()) {
            int iHm5 = xr5.hm();
            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
            int iBj = abstractC0283bUUU5.bj(iHm5);
            int i24 = sUU7 + i23;
            iArr5[i23] = abstractC0283bUUU5.kj((i24 & iBj) + (i24 | iBj));
            i23++;
        }
        ACTION_ACTIVITY_START = new String(iArr5, 0, i23);
    }

    private void changeTextDirection(AlertDialog.Builder builder) {
        builder.create();
        ((TextView) builder.show().findViewById(R.id.message)).setTextDirection(5);
    }

    private AlertDialog.Builder createDialog(CordovaInterface cordovaInterface) {
        return new AlertDialog.Builder(cordovaInterface.getActivity(), 5);
    }

    private ProgressDialog createProgressDialog(CordovaInterface cordovaInterface) {
        return new ProgressDialog(cordovaInterface.getActivity(), 5);
    }

    public synchronized void activityStart(String str, String str2) {
        ProgressDialog progressDialog = this.spinnerDialog;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.spinnerDialog = null;
        }
        this.f221cordova.getActivity().runOnUiThread(new AnonymousClass5(this, this.f221cordova, str, str2));
    }

    public synchronized void activityStop() {
        ProgressDialog progressDialog = this.spinnerDialog;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.spinnerDialog = null;
        }
    }

    public synchronized void alert(String str, String str2, String str3, CallbackContext callbackContext) {
        this.f221cordova.getActivity().runOnUiThread(new AnonymousClass2(this.f221cordova, str, str2, str3, callbackContext));
    }

    public void beep(long j) {
        this.f221cordova.getThreadPool().execute(new AnonymousClass1(j));
    }

    public synchronized void confirm(String str, String str2, JSONArray jSONArray, CallbackContext callbackContext) {
        this.f221cordova.getActivity().runOnUiThread(new AnonymousClass3(this.f221cordova, str, str2, jSONArray, callbackContext));
    }

    @Override // org.apache.cordova.CordovaPlugin
    public boolean execute(String str, JSONArray jSONArray, CallbackContext callbackContext) throws JSONException {
        if (this.f221cordova.getActivity().isFinishing()) {
            return true;
        }
        short sUU = (short) (KK.UU() ^ (-32364));
        int[] iArr = new int["Y[Zd".length()];
        Xr xr = new Xr("Y[Zd");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i2 = (sUU & sUU) + (sUU | sUU);
            int i3 = (i2 & i) + (i2 | i);
            iArr[i] = abstractC0283bUUU.kj((i3 & iBj) + (i3 | iBj));
            i = (i & 1) + (i | 1);
        }
        if (str.equals(new String(iArr, 0, i))) {
            this.f221cordova.getThreadPool().execute(new AnonymousClass1(jSONArray.getLong(0)));
        } else {
            int iUU = Xe.UU();
            if (str.equals(C0300eb.QU("jvp~\u0002", (short) (((~(-23242)) & iUU) | ((~iUU) & (-23242)))))) {
                String string = jSONArray.getString(0);
                String string2 = jSONArray.getString(1);
                String string3 = jSONArray.getString(2);
                synchronized (this) {
                    this.f221cordova.getActivity().runOnUiThread(new AnonymousClass2(this.f221cordova, string, string2, string3, callbackContext));
                }
                return true;
            }
            int iUU2 = C0478xe.UU();
            short s = (short) (((~(-4440)) & iUU2) | ((~iUU2) & (-4440)));
            int iUU3 = C0478xe.UU();
            short s2 = (short) ((iUU3 | (-22920)) & ((~iUU3) | (~(-22920))));
            int[] iArr2 = new int["%0.%'/)".length()];
            Xr xr2 = new Xr("%0.%'/)");
            int i4 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                int i5 = s + i4;
                iArr2[i4] = abstractC0283bUUU2.kj(((i5 & iBj2) + (i5 | iBj2)) - s2);
                i4++;
            }
            if (str.equals(new String(iArr2, 0, i4))) {
                String string4 = jSONArray.getString(0);
                String string5 = jSONArray.getString(1);
                JSONArray jSONArray2 = jSONArray.getJSONArray(2);
                synchronized (this) {
                    this.f221cordova.getActivity().runOnUiThread(new AnonymousClass3(this.f221cordova, string4, string5, jSONArray2, callbackContext));
                }
                return true;
            }
            if (str.equals(C0470xS.kU("\u0019\u001c\u001a\u0019\u001d\"", (short) (Bf.UU() ^ (-21317))))) {
                String string6 = jSONArray.getString(0);
                String string7 = jSONArray.getString(1);
                JSONArray jSONArray3 = jSONArray.getJSONArray(2);
                String string8 = jSONArray.getString(3);
                synchronized (this) {
                    this.f221cordova.getActivity().runOnUiThread(new AnonymousClass4(this.f221cordova, string8, string6, string7, jSONArray3, callbackContext));
                }
                return true;
            }
            int iUU4 = Bf.UU();
            short s3 = (short) (((~(-8115)) & iUU4) | ((~iUU4) & (-8115)));
            int iUU5 = Bf.UU();
            short s4 = (short) ((iUU5 | (-1654)) & ((~iUU5) | (~(-1654))));
            int[] iArr3 = new int["]^nbn`jnGgScd".length()];
            Xr xr3 = new Xr("]^nbn`jnGgScd");
            int i6 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                int iBj3 = abstractC0283bUUU3.bj(iHm3);
                int i7 = (s3 & i6) + (s3 | i6);
                int i8 = (i7 & iBj3) + (i7 | iBj3);
                iArr3[i6] = abstractC0283bUUU3.kj((i8 & s4) + (i8 | s4));
                i6++;
            }
            if (str.equals(new String(iArr3, 0, i6))) {
                String string9 = jSONArray.getString(0);
                String string10 = jSONArray.getString(1);
                synchronized (this) {
                    ProgressDialog progressDialog = this.spinnerDialog;
                    if (progressDialog != null) {
                        progressDialog.dismiss();
                        this.spinnerDialog = null;
                    }
                    this.f221cordova.getActivity().runOnUiThread(new AnonymousClass5(this, this.f221cordova, string9, string10));
                }
            } else {
                int iUU6 = qd.UU();
                if (str.equals(C0470xS.bU(" #5+9-9?\u001a<8:", (short) (((~(-7205)) & iUU6) | ((~iUU6) & (-7205)))))) {
                    synchronized (this) {
                        ProgressDialog progressDialog2 = this.spinnerDialog;
                        if (progressDialog2 != null) {
                            progressDialog2.dismiss();
                            this.spinnerDialog = null;
                        }
                    }
                } else {
                    short sUU2 = (short) (KK.UU() ^ (-21518));
                    int iUU7 = KK.UU();
                    if (str.equals(XW.jU("\u0016\u0015\u0012\u0002B0\u001eE\u001e\u0004>\u0004h", sUU2, (short) (((~(-26401)) & iUU7) | ((~iUU7) & (-26401)))))) {
                        String string11 = jSONArray.getString(0);
                        String string12 = jSONArray.getString(1);
                        synchronized (this) {
                            ProgressDialog progressDialog3 = this.progressDialog;
                            if (progressDialog3 != null) {
                                progressDialog3.dismiss();
                                this.progressDialog = null;
                            }
                            this.f221cordova.getActivity().runOnUiThread(new AnonymousClass6(this, this.f221cordova, string11, string12));
                        }
                    } else {
                        int iUU8 = KK.UU();
                        short s5 = (short) ((iUU8 | (-2489)) & ((~iUU8) | (~(-2489))));
                        int[] iArr4 = new int["IJF=G9FE'1;C2".length()];
                        Xr xr4 = new Xr("IJF=G9FE'1;C2");
                        int i9 = 0;
                        while (xr4.zm()) {
                            int iHm4 = xr4.hm();
                            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                            iArr4[i9] = abstractC0283bUUU4.kj(abstractC0283bUUU4.bj(iHm4) - (((~i9) & s5) | ((~s5) & i9)));
                            int i10 = 1;
                            while (i10 != 0) {
                                int i11 = i9 ^ i10;
                                i10 = (i9 & i10) << 1;
                                i9 = i11;
                            }
                        }
                        if (str.equals(new String(iArr4, 0, i9))) {
                            int i12 = jSONArray.getInt(0);
                            synchronized (this) {
                                ProgressDialog progressDialog4 = this.progressDialog;
                                if (progressDialog4 != null) {
                                    progressDialog4.setProgress(i12);
                                }
                            }
                        } else {
                            short sUU3 = (short) (ZK.UU() ^ 12948);
                            short sUU4 = (short) (ZK.UU() ^ 6470);
                            int[] iArr5 = new int["_\u001dQ~CY\u0011Le<^\u0005".length()];
                            Xr xr5 = new Xr("_\u001dQ~CY\u0011Le<^\u0005");
                            int i13 = 0;
                            while (xr5.zm()) {
                                int iHm5 = xr5.hm();
                                AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                                int iBj4 = abstractC0283bUUU5.bj(iHm5);
                                int i14 = i13 * sUU4;
                                iArr5[i13] = abstractC0283bUUU5.kj(iBj4 - (((~sUU3) & i14) | ((~i14) & sUU3)));
                                i13++;
                            }
                            if (!str.equals(new String(iArr5, 0, i13))) {
                                return false;
                            }
                            synchronized (this) {
                                ProgressDialog progressDialog5 = this.progressDialog;
                                if (progressDialog5 != null) {
                                    progressDialog5.dismiss();
                                    this.progressDialog = null;
                                }
                            }
                        }
                    }
                }
            }
        }
        callbackContext.success();
        return true;
    }

    public synchronized void progressStart(String str, String str2) {
        ProgressDialog progressDialog = this.progressDialog;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.progressDialog = null;
        }
        this.f221cordova.getActivity().runOnUiThread(new AnonymousClass6(this, this.f221cordova, str, str2));
    }

    public synchronized void progressStop() {
        ProgressDialog progressDialog = this.progressDialog;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.progressDialog = null;
        }
    }

    public synchronized void progressValue(int i) {
        ProgressDialog progressDialog = this.progressDialog;
        if (progressDialog != null) {
            progressDialog.setProgress(i);
        }
    }

    public synchronized void prompt(String str, String str2, JSONArray jSONArray, String str3, CallbackContext callbackContext) {
        this.f221cordova.getActivity().runOnUiThread(new AnonymousClass4(this.f221cordova, str3, str, str2, jSONArray, callbackContext));
    }
}
