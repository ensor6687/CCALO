package com.twca.mid.lock;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.internal.view.SupportMenu;
import androidx.drawerlayout.widget.DrawerLayout;
import com.twca.mid.core.d;
import com.twca.twid.core.R;
import java.security.SecureRandom;
import java.util.Formatter;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class b implements c {

    /* renamed from: a, reason: collision with root package name */
    public EditText f76a;
    public AlertDialog b;
    public String c;
    public boolean d = false;
    public LinearLayout e;
    public TextView f;
    public Context g;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(final Context context, DialogInterface dialogInterface) {
        this.b.getButton(-1).setOnClickListener(new View.OnClickListener() { // from class: com.twca.mid.lock.b$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.a(context, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(DialogInterface dialogInterface, int i) {
        this.f76a.getText().toString();
        this.d = false;
        dialogInterface.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(d dVar, DialogInterface dialogInterface) {
        dVar.apply(this.d ? com.twca.mid.core.c.SUCCESS : com.twca.mid.core.c.MID_CANCEL_INTERVENTION_ERR);
    }

    public final void a(final Context context, final d<com.twca.mid.core.c, Void> dVar) {
        String string = this.g.getString(R.string.digitslock_title);
        AlertDialog alertDialogCreate = new AlertDialog.Builder(context).setTitle(string).setMessage(this.g.getString(R.string.digitslock_msg)).setView(this.e).setPositiveButton(this.g.getString(R.string.twid_btn_confirm), (DialogInterface.OnClickListener) null).setNegativeButton(this.g.getString(R.string.twid_btn_cancel), new DialogInterface.OnClickListener() { // from class: com.twca.mid.lock.b$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.a(dialogInterface, i);
            }
        }).create();
        this.b = alertDialogCreate;
        alertDialogCreate.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.twca.mid.lock.b$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f$0.a(context, dialogInterface);
            }
        });
        this.b.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.twca.mid.lock.b$$ExternalSyntheticLambda3
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                this.f$0.a(dVar, dialogInterface);
            }
        });
        this.b.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, View view) {
        if (this.f76a.getText().toString().equals(this.c)) {
            this.d = true;
            this.b.dismiss();
            return;
        }
        TextView textView = this.f;
        SecureRandom secureRandom = new SecureRandom();
        secureRandom.nextBytes(secureRandom.generateSeed(8));
        String strSubstring = new Formatter().format("%04d", Integer.valueOf(Math.abs(secureRandom.nextInt()))).toString().substring(0, 4);
        this.c = strSubstring;
        textView.setText(strSubstring);
        this.f76a.setText("");
        Toast.makeText(context, this.g.getString(R.string.digitslock_error), 0).show();
    }

    @Override // com.twca.mid.lock.c
    public final void a(Activity activity, d<com.twca.mid.core.c, Void> dVar) {
        this.g = activity;
        LinearLayout linearLayout = new LinearLayout(activity);
        this.e = linearLayout;
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        this.e.setOrientation(1);
        this.e.setGravity(17);
        this.e.setPadding(16, 16, 16, 16);
        TextView textView = new TextView(activity);
        this.f = textView;
        textView.setTextSize(36.0f);
        TextView textView2 = this.f;
        SecureRandom secureRandom = new SecureRandom();
        secureRandom.nextBytes(secureRandom.generateSeed(8));
        String strSubstring = new Formatter().format("%04d", Integer.valueOf(Math.abs(secureRandom.nextInt()))).toString().substring(0, 4);
        this.c = strSubstring;
        textView2.setText(strSubstring);
        this.f.setTextColor(SupportMenu.CATEGORY_MASK);
        this.f.setGravity(17);
        this.f.setLayoutParams(new DrawerLayout.LayoutParams(-2, 180));
        EditText editText = new EditText(activity);
        this.f76a = editText;
        editText.setInputType(2);
        this.f76a.setSingleLine();
        this.f76a.setTextSize(32.0f);
        this.f76a.setMinWidth(180);
        this.f76a.setLayoutParams(new DrawerLayout.LayoutParams(-2, -2));
        this.e.addView(this.f);
        this.e.addView(this.f76a);
        a((Context) activity, dVar);
    }
}
