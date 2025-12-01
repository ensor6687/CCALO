package com.twca.twid.client;

import android.app.AlertDialog;
import android.content.Context;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.twca.android.task.d;
import com.twca.twid.client.TwidBrowserClient;
import com.twca.twid.core.R;
import com.twca.twid.util.h;
import java.util.HashSet;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class p extends TwidBrowserClient.m0 {
    public final /* synthetic */ com.twca.android.task.f e;
    public final /* synthetic */ TwidBrowserClient.e0.a f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(TwidBrowserClient.e0.a aVar, com.twca.android.task.f fVar) {
        super();
        this.f = aVar;
        this.e = fVar;
    }

    @Override // com.twca.twid.client.TwidBrowserClient.m0
    public final void a() {
        ((d.b.a) this.e).a(null);
    }

    @Override // com.twca.twid.client.TwidBrowserClient.m0
    public final void b() {
        String str = this.c;
        if (str != null) {
            ((d.b.a) this.e).a(str);
            return;
        }
        TwidBrowserClient.e0.a aVar = this.f;
        com.twca.android.task.f fVar = this.e;
        TwidBrowserClient twidBrowserClient = TwidBrowserClient.this;
        HashSet hashSet = twidBrowserClient.l;
        Context context = twidBrowserClient.i;
        String string = context.getString(R.string.twid_title_dialog_pwd_verify_cert);
        int i = R.layout.twid_dialog_custom_pwd_verify;
        p pVar = new p(aVar, fVar);
        int i2 = com.twca.twid.util.h.f199a;
        String string2 = context.getString(R.string.twid_btn_cancel);
        String string3 = context.getString(R.string.twid_btn_confirm);
        View viewInflate = LayoutInflater.from(context).inflate(i, (ViewGroup) null);
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setView(viewInflate);
        pVar.f201a = viewInflate;
        builder.setTitle(string);
        h.a aVar2 = new h.a();
        com.twca.twid.util.f fVar2 = new com.twca.twid.util.f(aVar2, pVar);
        builder.setPositiveButton(string3, fVar2);
        builder.setNegativeButton(string2, fVar2);
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setOnDismissListener(new com.twca.twid.util.g(aVar2, pVar));
        alertDialogCreate.show();
        ((TextView) alertDialogCreate.findViewById(android.R.id.message)).setMovementMethod(LinkMovementMethod.getInstance());
        hashSet.add(alertDialogCreate);
    }
}
