package com.ctbc.plugin.signing;

import android.R;
import android.graphics.Bitmap;
import android.util.Base64;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.changingtec.signaturepad.SignaturePad;
import java.io.ByteArrayOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaPlugin;
import org.apache.cordova.LOG;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class SigningBoardPlugin extends CordovaPlugin {
    private SigningBoardDialog dialog;
    private SignaturePad signaturePad;

    @Override // org.apache.cordova.CordovaPlugin
    public boolean execute(String str, JSONArray jSONArray, CallbackContext callbackContext) throws JSONException {
        if ("show".equals(str)) {
            doShowSigningBoard(callbackContext);
            return true;
        }
        if ("startSigning".equals(str)) {
            doStartSigning(jSONArray, callbackContext);
            return true;
        }
        if ("setPenWidth".equals(str)) {
            int i = jSONArray.getInt(0);
            if (setPenWith(i)) {
                callbackContext.success(i);
                return true;
            }
            callbackContext.error("invalid penWidth");
        } else if ("setPenColor".equals(str)) {
            String string = jSONArray.getString(0);
            if (setPenColor(string)) {
                callbackContext.success(string);
                return true;
            }
            callbackContext.error("invalid penColor format");
        } else if ("setStopButtonText".equals(str)) {
            String string2 = jSONArray.getString(0);
            if (setStopButtonText(string2)) {
                callbackContext.success(string2);
                return true;
            }
            callbackContext.error("invalid stopButtonText");
        } else {
            if ("hide".equals(str)) {
                doHide(callbackContext);
                return true;
            }
            if ("getSignatureImage".equals(str)) {
                return getSignatureImage(callbackContext);
            }
            if ("getSignatureTrajectory".equals(str)) {
                return getSignatureTrajectory(callbackContext);
            }
            if ("clearSign".equals(str)) {
                doClearSign(callbackContext);
            }
        }
        return false;
    }

    private void doStartSigning(JSONArray jSONArray, final CallbackContext callbackContext) throws JSONException {
        JSONObject jSONObject = jSONArray.getJSONObject(0);
        if (jSONObject.has("penWidth")) {
            setPenWith(jSONObject.getInt("penWidth"));
        }
        if (jSONObject.has("penColor")) {
            setPenColor(jSONObject.getString("penColor"));
        }
        if (jSONObject.has("stopButtonText")) {
            setStopButtonText(jSONObject.getString("stopButtonText"));
        }
        this.signaturePad.startSign(getTimestamp(), new SignaturePad.a() { // from class: com.ctbc.plugin.signing.SigningBoardPlugin$$ExternalSyntheticLambda2
            @Override // com.changingtec.signaturepad.SignaturePad.a
            public final void a() {
                this.f$0.lambda$doStartSigning$0(callbackContext);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$doStartSigning$0(CallbackContext callbackContext) {
        String timestamp = getTimestamp();
        this.signaturePad.setFinishTimeStamp(timestamp);
        callbackContext.success(timestamp);
    }

    private void doShowSigningBoard(final CallbackContext callbackContext) {
        this.f221cordova.getActivity().runOnUiThread(new Runnable() { // from class: com.ctbc.plugin.signing.SigningBoardPlugin$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$doShowSigningBoard$1(callbackContext);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$doShowSigningBoard$1(CallbackContext callbackContext) {
        showSigningBoard();
        callbackContext.success("OK");
    }

    private void doHide(final CallbackContext callbackContext) {
        this.f221cordova.getActivity().runOnUiThread(new Runnable() { // from class: com.ctbc.plugin.signing.SigningBoardPlugin$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$doHide$2(callbackContext);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: hide, reason: merged with bridge method [inline-methods] */
    public boolean lambda$doHide$2(CallbackContext callbackContext) {
        try {
            SignaturePad newSignaturePad = getNewSignaturePad();
            this.signaturePad = newSignaturePad;
            newSignaturePad.clearSign();
            SigningBoardDialog signingBoardDialog = this.dialog;
            if (signingBoardDialog != null) {
                signingBoardDialog.dismiss();
            }
            callbackContext.success();
            return true;
        } catch (Exception e) {
            callbackContext.error(e.getMessage());
            return false;
        }
    }

    private void doClearSign(final CallbackContext callbackContext) {
        this.f221cordova.getActivity().runOnUiThread(new Runnable() { // from class: com.ctbc.plugin.signing.SigningBoardPlugin$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$doClearSign$3(callbackContext);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: clearSign, reason: merged with bridge method [inline-methods] */
    public boolean lambda$doClearSign$3(CallbackContext callbackContext) {
        try {
            SignaturePad newSignaturePad = getNewSignaturePad();
            this.signaturePad = newSignaturePad;
            newSignaturePad.clearSign();
            callbackContext.success();
            return true;
        } catch (Exception e) {
            callbackContext.error(e.getMessage());
            return false;
        }
    }

    private boolean getSignatureTrajectory(CallbackContext callbackContext) {
        try {
            SignaturePad newSignaturePad = getNewSignaturePad();
            this.signaturePad = newSignaturePad;
            callbackContext.success(newSignaturePad.getSignatureTrajectory());
            return true;
        } catch (Exception e) {
            callbackContext.error(e.getMessage());
            return false;
        }
    }

    private boolean getSignatureImage(CallbackContext callbackContext) {
        try {
            SignaturePad newSignaturePad = getNewSignaturePad();
            this.signaturePad = newSignaturePad;
            Bitmap signatureImage = newSignaturePad.getSignatureImage();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            signatureImage.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            callbackContext.success(Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0));
            return true;
        } catch (Exception e) {
            callbackContext.error(e.getMessage());
            return false;
        }
    }

    private boolean setStopButtonText(String str) {
        if (str == null || str.length() <= 0) {
            return false;
        }
        SignaturePad newSignaturePad = getNewSignaturePad();
        this.signaturePad = newSignaturePad;
        newSignaturePad.setFinishButtonText(str);
        return true;
    }

    private boolean setPenColor(String str) {
        if (!str.matches("^#[0-9A-Fa-f]{6}$")) {
            return false;
        }
        SignaturePad newSignaturePad = getNewSignaturePad();
        this.signaturePad = newSignaturePad;
        newSignaturePad.setPenColor(str);
        return true;
    }

    private boolean setPenWith(int i) {
        if (1 > i || i > 8) {
            return false;
        }
        if (i != 1 && i % 2 != 0) {
            return false;
        }
        SignaturePad newSignaturePad = getNewSignaturePad();
        this.signaturePad = newSignaturePad;
        newSignaturePad.setPenWidth(i);
        return true;
    }

    private String getTimestamp() {
        return new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());
    }

    private void showSigningBoard() {
        this.signaturePad = getNewSignaturePad();
        if (this.dialog == null) {
            SigningBoardDialog signingBoardDialog = new SigningBoardDialog(this.f221cordova.getActivity(), R.style.Theme.NoTitleBar);
            signingBoardDialog.getWindow().getAttributes().windowAnimations = R.style.Animation.Dialog;
            signingBoardDialog.requestWindowFeature(1);
            signingBoardDialog.getWindow().setFlags(1024, 1024);
            signingBoardDialog.setCancelable(true);
            signingBoardDialog.setSignaturePad(this.signaturePad);
            RelativeLayout relativeLayout = new RelativeLayout(this.f221cordova.getActivity());
            this.signaturePad.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            relativeLayout.addView(this.signaturePad);
            LinearLayout linearLayout = new LinearLayout(this.f221cordova.getActivity());
            linearLayout.setOrientation(1);
            linearLayout.addView(relativeLayout);
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.copyFrom(signingBoardDialog.getWindow().getAttributes());
            layoutParams.width = -1;
            layoutParams.height = -1;
            signingBoardDialog.setContentView(linearLayout);
            signingBoardDialog.getWindow().setAttributes(layoutParams);
            this.dialog = signingBoardDialog;
        }
        this.dialog.show();
    }

    private SignaturePad getNewSignaturePad() {
        if (this.signaturePad == null) {
            this.signaturePad = new SignaturePad(this.f221cordova.getActivity(), null);
        }
        return this.signaturePad;
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void onDestroy() {
        if (this.signaturePad != null) {
            this.signaturePad = null;
        }
        SigningBoardDialog signingBoardDialog = this.dialog;
        if (signingBoardDialog != null) {
            signingBoardDialog.dismiss();
            LOG.d("SB", "dialog dismissed");
        }
        super.onDestroy();
    }
}
