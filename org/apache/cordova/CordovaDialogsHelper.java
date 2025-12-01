package org.apache.cordova;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.KeyEvent;
import android.widget.EditText;
import qe.AbstractC0283bU;
import qe.C0520zr;
import qe.GZ;
import qe.Xr;
import qe.ZK;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class CordovaDialogsHelper {
    public final Context context;
    public AlertDialog lastHandledDialog;

    /* renamed from: org.apache.cordova.CordovaDialogsHelper$1, reason: invalid class name */
    public class AnonymousClass1 implements DialogInterface.OnClickListener {
        final /* synthetic */ Result val$result;

        public AnonymousClass1(Result result) {
            this.val$result = result;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            this.val$result.gotResult(true, null);
        }
    }

    /* renamed from: org.apache.cordova.CordovaDialogsHelper$2, reason: invalid class name */
    public class AnonymousClass2 implements DialogInterface.OnCancelListener {
        final /* synthetic */ Result val$result;

        public AnonymousClass2(Result result) {
            this.val$result = result;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            this.val$result.gotResult(false, null);
        }
    }

    /* renamed from: org.apache.cordova.CordovaDialogsHelper$3, reason: invalid class name */
    public class AnonymousClass3 implements DialogInterface.OnKeyListener {
        final /* synthetic */ Result val$result;

        public AnonymousClass3(Result result) {
            this.val$result = result;
        }

        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
            if (i != 4) {
                return true;
            }
            this.val$result.gotResult(true, null);
            return false;
        }
    }

    /* renamed from: org.apache.cordova.CordovaDialogsHelper$4, reason: invalid class name */
    public class AnonymousClass4 implements DialogInterface.OnClickListener {
        final /* synthetic */ Result val$result;

        public AnonymousClass4(Result result) {
            this.val$result = result;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            this.val$result.gotResult(true, null);
        }
    }

    /* renamed from: org.apache.cordova.CordovaDialogsHelper$5, reason: invalid class name */
    public class AnonymousClass5 implements DialogInterface.OnClickListener {
        final /* synthetic */ Result val$result;

        public AnonymousClass5(Result result) {
            this.val$result = result;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            this.val$result.gotResult(false, null);
        }
    }

    /* renamed from: org.apache.cordova.CordovaDialogsHelper$6, reason: invalid class name */
    public class AnonymousClass6 implements DialogInterface.OnCancelListener {
        final /* synthetic */ Result val$result;

        public AnonymousClass6(Result result) {
            this.val$result = result;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            this.val$result.gotResult(false, null);
        }
    }

    /* renamed from: org.apache.cordova.CordovaDialogsHelper$7, reason: invalid class name */
    public class AnonymousClass7 implements DialogInterface.OnKeyListener {
        final /* synthetic */ Result val$result;

        public AnonymousClass7(Result result) {
            this.val$result = result;
        }

        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
            if (i != 4) {
                return true;
            }
            this.val$result.gotResult(false, null);
            return false;
        }
    }

    /* renamed from: org.apache.cordova.CordovaDialogsHelper$8, reason: invalid class name */
    public class AnonymousClass8 implements DialogInterface.OnClickListener {
        final /* synthetic */ EditText val$input;
        final /* synthetic */ Result val$result;

        public AnonymousClass8(EditText editText, Result result) {
            this.val$input = editText;
            this.val$result = result;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            this.val$result.gotResult(true, this.val$input.getText().toString());
        }
    }

    /* renamed from: org.apache.cordova.CordovaDialogsHelper$9, reason: invalid class name */
    public class AnonymousClass9 implements DialogInterface.OnClickListener {
        final /* synthetic */ Result val$result;

        public AnonymousClass9(Result result) {
            this.val$result = result;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            this.val$result.gotResult(false, null);
        }
    }

    public interface Result {
        void gotResult(boolean z, String str);
    }

    public CordovaDialogsHelper(Context context) {
        this.context = context;
    }

    public void destroyLastDialog() {
        AlertDialog alertDialog = this.lastHandledDialog;
        if (alertDialog != null) {
            alertDialog.cancel();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [int] */
    public void showAlert(String str, Result result) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this.context);
        builder.setMessage(str);
        int iUU = GZ.UU();
        short s = (short) (((~4597) & iUU) | ((~iUU) & 4597));
        int iUU2 = GZ.UU();
        short s2 = (short) ((iUU2 | 17340) & ((~iUU2) | (~17340)));
        int[] iArr = new int["\u000b}CKX".length()];
        Xr xr = new Xr("\u000b}CKX");
        short s3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i = s3 * s2;
            iArr[s3] = abstractC0283bUUU.kj(((i | s) & ((~i) | (~s))) + iBj);
            s3 = (s3 & 1) + (s3 | 1);
        }
        builder.setTitle(new String(iArr, 0, s3));
        builder.setCancelable(true);
        builder.setPositiveButton(android.R.string.ok, new AnonymousClass1(result));
        builder.setOnCancelListener(new AnonymousClass2(result));
        builder.setOnKeyListener(new AnonymousClass3(result));
        this.lastHandledDialog = builder.show();
    }

    public void showConfirm(String str, Result result) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this.context);
        builder.setMessage(str);
        int iUU = ZK.UU();
        builder.setTitle(C0520zr.VU("=\u0019D^0{\\", (short) ((iUU | 31743) & ((~iUU) | (~31743)))));
        builder.setCancelable(true);
        builder.setPositiveButton(android.R.string.ok, new AnonymousClass4(result));
        builder.setNegativeButton(android.R.string.cancel, new AnonymousClass5(result));
        builder.setOnCancelListener(new AnonymousClass6(result));
        builder.setOnKeyListener(new AnonymousClass7(result));
        this.lastHandledDialog = builder.show();
    }

    public void showPrompt(String str, String str2, Result result) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this.context);
        builder.setMessage(str);
        EditText editText = new EditText(this.context);
        if (str2 != null) {
            editText.setText(str2);
        }
        builder.setView(editText);
        builder.setCancelable(false);
        builder.setPositiveButton(android.R.string.ok, new AnonymousClass8(editText, result));
        builder.setNegativeButton(android.R.string.cancel, new AnonymousClass9(result));
        this.lastHandledDialog = builder.show();
    }
}
