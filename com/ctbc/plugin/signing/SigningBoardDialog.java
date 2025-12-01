package com.ctbc.plugin.signing;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import com.changingtec.signaturepad.SignaturePad;
import org.apache.cordova.LOG;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class SigningBoardDialog extends Dialog {
    private Context context;
    private int originalOrientation;
    private SignaturePad signaturePad;

    public SigningBoardDialog(Context context, int i) {
        super(context, i);
        this.originalOrientation = 1;
        this.context = context;
    }

    public SignaturePad getSignaturePad() {
        return this.signaturePad;
    }

    public void setSignaturePad(SignaturePad signaturePad) {
        this.signaturePad = signaturePad;
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        LOG.d("SBD", "back pressed");
    }

    @Override // android.app.Dialog
    public void hide() {
        cleanupResource();
        super.hide();
    }

    private void cleanupResource() {
        SignaturePad signaturePad = this.signaturePad;
        if (signaturePad != null) {
            try {
                signaturePad.clearSign();
            } catch (Exception e) {
                LOG.d("SBD", "error in clearSign, ignore", e);
            }
        }
        ((Activity) this.context).setRequestedOrientation(this.originalOrientation);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        cleanupResource();
        super.dismiss();
    }

    @Override // android.app.Dialog
    public void show() {
        ((Activity) this.context).setRequestedOrientation(0);
        super.show();
    }
}
