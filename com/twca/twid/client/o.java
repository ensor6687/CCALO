package com.twca.twid.client;

import android.app.AlertDialog;
import android.content.Context;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.twca.android.task.d;
import com.twca.twid.client.TwidBrowserClient;
import com.twca.twid.client.TwidCrypto;
import com.twca.twid.core.R;
import com.twca.twid.util.h;
import java.util.HashSet;
import org.json.JSONException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class o extends TwidCrypto.b0 {
    public final /* synthetic */ int e;
    public final /* synthetic */ String f;
    public final /* synthetic */ String g;
    public final /* synthetic */ String h;
    public final /* synthetic */ int i;
    public final /* synthetic */ String j;
    public final /* synthetic */ TwidCrypto.ResultHandler k;
    public final /* synthetic */ TwidBrowserClient l;

    public class a implements com.twca.android.task.c<Void, String> {
        public a() {
        }

        @Override // com.twca.android.task.c
        public final void a(Object obj, d.b.a aVar) {
            TwidBrowserClient twidBrowserClient = o.this.l;
            HashSet hashSet = twidBrowserClient.l;
            Context context = twidBrowserClient.i;
            String string = context.getString(R.string.twid_title_dialog_pwd_set_cert);
            int i = R.layout.twid_dialog_custom_pwd_set;
            n nVar = new n(this, aVar);
            int i2 = com.twca.twid.util.h.f199a;
            String string2 = context.getString(R.string.twid_btn_cancel);
            String string3 = context.getString(R.string.twid_btn_confirm);
            View viewInflate = LayoutInflater.from(context).inflate(i, (ViewGroup) null);
            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            builder.setView(viewInflate);
            nVar.f201a = viewInflate;
            builder.setTitle(string);
            h.a aVar2 = new h.a();
            com.twca.twid.util.f fVar = new com.twca.twid.util.f(aVar2, nVar);
            builder.setPositiveButton(string3, fVar);
            builder.setNegativeButton(string2, fVar);
            AlertDialog alertDialogCreate = builder.create();
            alertDialogCreate.setOnDismissListener(new com.twca.twid.util.g(aVar2, nVar));
            alertDialogCreate.show();
            ((TextView) alertDialogCreate.findViewById(android.R.id.message)).setMovementMethod(LinkMovementMethod.getInstance());
            hashSet.add(alertDialogCreate);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(TwidBrowserClient twidBrowserClient, TwidCrypto twidCrypto, TwidBrowserClient.l0 l0Var, int i, String str, String str2, String str3, int i2, String str4, TwidBrowserClient.l0 l0Var2) {
        super(twidCrypto, l0Var);
        this.l = twidBrowserClient;
        this.e = i;
        this.f = str;
        this.g = str2;
        this.h = str3;
        this.i = i2;
        this.j = str4;
        this.k = l0Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.twca.android.task.a
    public final void b() throws InterruptedException {
        String strA;
        d dVarA;
        TwidBrowserClient.u.info("MakeCSR: {}, {}, {}, {}, {}, {}", Integer.valueOf(this.e), this.f, this.g, this.h, Integer.valueOf(this.i), this.j);
        TwidBrowserClient twidBrowserClient = this.l;
        int i = this.i;
        twidBrowserClient.getClass();
        char c = i != 1 ? i != 2 ? i != 3 ? (char) 1 : (char) 0 : (char) 2 : (char) 3;
        TwidBrowserClient twidBrowserClient2 = this.l;
        String str = this.f;
        twidBrowserClient2.getClass();
        String strA2 = TwidBrowserClient.a(str);
        TwidBrowserClient twidBrowserClient3 = this.l;
        String str2 = this.g;
        twidBrowserClient3.getClass();
        String strA3 = TwidBrowserClient.a(str2);
        if (c != 0) {
            TwidBrowserClient twidBrowserClient4 = this.l;
            String str3 = this.h;
            twidBrowserClient4.getClass();
            strA = TwidBrowserClient.a(str3);
        } else {
            strA = null;
        }
        TwidBrowserClient twidBrowserClient5 = this.l;
        String str4 = this.j;
        twidBrowserClient5.getClass();
        String strA4 = TwidBrowserClient.a(str4);
        if (TextUtils.isEmpty(strA2) || TextUtils.isEmpty(strA3) || this.e == 0) {
            a((o) e0.INVALID_PARAM);
            return;
        }
        if (TextUtils.isEmpty(strA4)) {
            dVarA = new d();
        } else {
            try {
                dVarA = d.a(strA4);
            } catch (JSONException e) {
                TwidBrowserClient.u.info("MakeCsr options parsing error", (Throwable) e);
                a((o) e0.INVALID_PARAM);
                return;
            }
        }
        if (!this.l.k.b.equals(strA2)) {
            a((o) e0.UNAUTHORIZED_WEBCOM);
            return;
        }
        if (dVarA.f) {
            if (TextUtils.isEmpty(dVarA.g)) {
                a((o) e0.INVALID_PARAM);
                return;
            }
        } else {
            if (this.e % 1024 != 0) {
                a((o) e0.INVALID_KEY_BITS);
                return;
            }
            if (c != 0 && TextUtils.isEmpty(strA)) {
                com.twca.android.task.g<R, E> gVarA = this.l.h.l.a((com.twca.android.task.d<e0>) null, new a(), 0);
                E e2 = gVarA.f48a;
                if (e2 != 0) {
                    a((o) e2);
                    return;
                } else {
                    if (TextUtils.isEmpty((CharSequence) gVarA.b)) {
                        a((o) e0.ERROR);
                        return;
                    }
                    strA = (String) gVarA.b;
                }
            }
        }
        TwidBrowserClient twidBrowserClient6 = this.l;
        twidBrowserClient6.h.makeCSREx(twidBrowserClient6.i, this.e, strA2, this.g, strA, this.i, this.j, new TwidCrypto.d0(this.k));
    }
}
