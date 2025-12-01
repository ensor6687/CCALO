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

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class k extends TwidBrowserClient.m0 {
    public final /* synthetic */ com.twca.android.task.f e;
    public final /* synthetic */ Context f;
    public final /* synthetic */ com.twca.twid.data.entity.h g;
    public final /* synthetic */ TwidBrowserClient h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(TwidBrowserClient twidBrowserClient, com.twca.android.task.f fVar, Context context, com.twca.twid.data.entity.h hVar) {
        super();
        this.h = twidBrowserClient;
        this.e = fVar;
        this.f = context;
        this.g = hVar;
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
        TwidBrowserClient twidBrowserClient = this.h;
        Context context = this.f;
        com.twca.twid.data.entity.h hVar = this.g;
        com.twca.android.task.f fVar = this.e;
        twidBrowserClient.getClass();
        String string = context.getString(R.string.twid_title_dialog_pwd_verify_cert);
        int i = R.layout.twid_dialog_custom_pwd_verify_cert_info;
        k kVar = new k(twidBrowserClient, fVar, context, hVar);
        View viewInflate = LayoutInflater.from(context).inflate(i, (ViewGroup) null);
        View viewFindViewById = viewInflate.findViewById(R.id.twid_dialog_twid_detail_info_fragment);
        viewFindViewById.setClickable(true);
        new com.twca.twid.view.c(viewFindViewById).a(hVar);
        String string2 = context.getString(R.string.twid_btn_cancel);
        String string3 = context.getString(R.string.twid_btn_confirm);
        int i2 = com.twca.twid.util.h.f199a;
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setView(viewInflate);
        kVar.f201a = viewInflate;
        builder.setTitle(string);
        h.a aVar = new h.a();
        com.twca.twid.util.f fVar2 = new com.twca.twid.util.f(aVar, kVar);
        builder.setPositiveButton(string3, fVar2);
        builder.setNegativeButton(string2, fVar2);
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setOnDismissListener(new com.twca.twid.util.g(aVar, kVar));
        alertDialogCreate.show();
        ((TextView) alertDialogCreate.findViewById(android.R.id.message)).setMovementMethod(LinkMovementMethod.getInstance());
        twidBrowserClient.l.add(alertDialogCreate);
    }
}
