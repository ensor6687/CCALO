package com.twca.twid.util;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import com.twca.twid.core.R;
import org.slf4j.LoggerFactory;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f199a = 0;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public boolean f200a = false;
    }

    public static abstract class b implements DialogInterface.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public View f201a;

        public abstract void a(int i, View view);

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            a(i, this.f201a);
        }
    }

    static {
        LoggerFactory.getLogger((Class<?>) h.class);
    }

    public static AlertDialog a(Context context, String str, String str2, DialogInterface.OnDismissListener onDismissListener) {
        String string = context.getString(R.string.twid_btn_confirm);
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(str);
        builder.setMessage(str2);
        a aVar = new a();
        builder.setPositiveButton(string, new d(aVar, onDismissListener));
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setOnDismissListener(new e(aVar, onDismissListener));
        alertDialogCreate.show();
        return alertDialogCreate;
    }
}
