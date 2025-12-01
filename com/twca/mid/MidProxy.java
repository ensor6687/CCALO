package com.twca.mid;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.support.v4.media.session.PlaybackStateCompat;
import android.view.View;
import android.widget.EditText;
import com.twca.mid.cert.PortalResponse;
import com.twca.mid.cert.h;
import com.twca.mid.cert.i;
import com.twca.mid.cert.j;
import com.twca.mid.cert.k;
import com.twca.mid.cert.l;
import com.twca.mid.cert.m;
import com.twca.mid.cert.n;
import com.twca.twid.core.R;
import java.util.List;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class MidProxy {

    /* renamed from: a, reason: collision with root package name */
    public static j f52a = null;

    public class a implements DialogInterface.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f53a;
        public final /* synthetic */ Activity b;
        public final /* synthetic */ String c;
        public final /* synthetic */ String d;
        public final /* synthetic */ long e;
        public final /* synthetic */ PortalResponse f;

        public a(View view, Activity activity, String str, String str2, long j, PortalResponse portalResponse) {
            this.f53a = view;
            this.b = activity;
            this.c = str;
            this.d = str2;
            this.e = j;
            this.f = portalResponse;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            EditText editText = (EditText) this.f53a.findViewById(R.id.dialog_edit_pw);
            String string = editText.getText().toString().equals("") ? null : editText.getText().toString();
            MidProxy midProxy = MidProxy.this;
            Activity activity = this.b;
            String str = this.c;
            String str2 = this.d;
            long j = this.e;
            PortalResponse portalResponse = this.f;
            midProxy.getClass();
            MidProxy.a(activity, str, string, str2, j, portalResponse);
        }
    }

    public class b implements DialogInterface.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Activity f54a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;
        public final /* synthetic */ long d;
        public final /* synthetic */ PortalResponse e;

        public b(Activity activity, String str, String str2, long j, PortalResponse portalResponse) {
            this.f54a = activity;
            this.b = str;
            this.c = str2;
            this.d = j;
            this.e = portalResponse;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            MidProxy midProxy = MidProxy.this;
            Activity activity = this.f54a;
            String str = this.b;
            String str2 = this.c;
            long j = this.d;
            PortalResponse portalResponse = this.e;
            midProxy.getClass();
            MidProxy.a(activity, str, (String) null, str2, j, portalResponse);
        }
    }

    public class c implements DialogInterface.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f55a;
        public final /* synthetic */ Activity b;
        public final /* synthetic */ String c;
        public final /* synthetic */ String d;
        public final /* synthetic */ PortalResponse e;

        public c(View view, Activity activity, String str, String str2, PortalResponse portalResponse) {
            this.f55a = view;
            this.b = activity;
            this.c = str;
            this.d = str2;
            this.e = portalResponse;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            MidProxy midProxy;
            Activity activity;
            PortalResponse portalResponse;
            String str;
            String string;
            String string2;
            EditText editText = (EditText) this.f55a.findViewById(R.id.dialog_edit_oldpw);
            EditText editText2 = (EditText) this.f55a.findViewById(R.id.dialog_edit_pw);
            EditText editText3 = (EditText) this.f55a.findViewById(R.id.dialog_edit_confirmpw);
            String str2 = "";
            if (editText.getText().toString().matches("") || editText2.getText().toString().matches("") || !editText2.getText().toString().equals(editText3.getText().toString())) {
                midProxy = MidProxy.this;
                activity = this.b;
                portalResponse = this.e;
                str = "";
                string = str;
                string2 = string;
            } else {
                midProxy = MidProxy.this;
                activity = this.b;
                str2 = this.c;
                str = this.d;
                string2 = editText.getText().toString();
                string = editText2.getText().toString();
                portalResponse = this.e;
            }
            midProxy.getClass();
            MidProxy.a(activity, str2, str, string2, string, portalResponse);
        }
    }

    public class d implements DialogInterface.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Activity f56a;
        public final /* synthetic */ PortalResponse b;

        public d(Activity activity, PortalResponse portalResponse) {
            this.f56a = activity;
            this.b = portalResponse;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            MidProxy midProxy = MidProxy.this;
            Activity activity = this.f56a;
            PortalResponse portalResponse = this.b;
            midProxy.getClass();
            MidProxy.a(activity, "", "", "", "", portalResponse);
        }
    }

    public class e implements DialogInterface.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f57a;
        public final /* synthetic */ Activity b;
        public final /* synthetic */ String c;
        public final /* synthetic */ String d;
        public final /* synthetic */ String e;
        public final /* synthetic */ PortalResponse f;

        public e(View view, Activity activity, String str, String str2, String str3, PortalResponse portalResponse) {
            this.f57a = view;
            this.b = activity;
            this.c = str;
            this.d = str2;
            this.e = str3;
            this.f = portalResponse;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            EditText editText = (EditText) this.f57a.findViewById(R.id.dialog_edit_pw);
            String string = editText.getText().toString().equals("") ? null : editText.getText().toString();
            MidProxy midProxy = MidProxy.this;
            Activity activity = this.b;
            String str = this.c;
            String str2 = this.d;
            String str3 = this.e;
            PortalResponse portalResponse = this.f;
            midProxy.getClass();
            com.twca.mid.cert.d dVar = new com.twca.mid.cert.d(str, str2, string, str3);
            dVar.b = activity;
            dVar.f66a = portalResponse;
            dVar.b();
        }
    }

    public class f implements DialogInterface.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Activity f58a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;
        public final /* synthetic */ String d;
        public final /* synthetic */ PortalResponse e;

        public f(Activity activity, String str, String str2, String str3, PortalResponse portalResponse) {
            this.f58a = activity;
            this.b = str;
            this.c = str2;
            this.d = str3;
            this.e = portalResponse;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            MidProxy midProxy = MidProxy.this;
            Activity activity = this.f58a;
            String str = this.b;
            String str2 = this.c;
            String str3 = this.d;
            PortalResponse portalResponse = this.e;
            midProxy.getClass();
            com.twca.mid.cert.d dVar = new com.twca.mid.cert.d(str, str2, "", str3);
            dVar.b = activity;
            dVar.f66a = portalResponse;
            dVar.b();
        }
    }

    public MidProxy() {
        a(null);
        if (f52a == null) {
            f52a = new j();
        }
    }

    public MidProxy(Context context) {
        a(context);
        if (f52a == null) {
            f52a = new j(context);
        }
    }

    public MidProxy(Context context, String str, String str2, String str3) {
        a(context);
        if (f52a == null) {
            f52a = new j(context, str, str2, str3);
        }
    }

    public static void a(Activity activity, String str, String str2, String str3, String str4, PortalResponse portalResponse) {
        com.twca.mid.cert.a aVar = new com.twca.mid.cert.a(str, str2, str3, str4);
        aVar.b = activity;
        aVar.f66a = portalResponse;
        aVar.b();
    }

    public static String getVersion() {
        return "S1.32";
    }

    public void ChangePin(Activity activity, String str, String str2, String str3, String str4, PortalResponse portalResponse) {
        if ((str3 != null || str4 != null) && (!str3.isEmpty() || !str4.isEmpty())) {
            a(activity, str, str2, str3, str4, portalResponse);
            return;
        }
        View viewInflate = View.inflate(activity, R.layout.twid_dialog_custom_pwd_change, null);
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        builder.setTitle("憑證密碼");
        builder.setMessage("請輸入憑證密碼");
        builder.setView(viewInflate);
        builder.setPositiveButton("確定", new c(viewInflate, activity, str, str2, portalResponse));
        builder.setNegativeButton("取消", new d(activity, portalResponse));
        builder.show();
    }

    public void DelectCert(Activity activity, String str, PortalResponse portalResponse) {
        com.twca.mid.cert.c cVar = new com.twca.mid.cert.c(str);
        cVar.b = activity;
        cVar.f66a = portalResponse;
        cVar.b();
    }

    public void DoIDPaaSCertCheck(Activity activity, String str, String str2, String str3, PortalResponse portalResponse) {
        com.twca.mid.cert.g gVar = new com.twca.mid.cert.g(str, str2, str3);
        gVar.b = activity;
        gVar.f66a = portalResponse;
        gVar.b();
    }

    public void DoIDPaaSCertImport(Activity activity, String str, String str2, String str3, String str4, PortalResponse portalResponse) {
        h hVar = new h(str, str2, str3, str4);
        hVar.b = activity;
        hVar.f66a = portalResponse;
        hVar.b();
    }

    public void DoIDPaaSSign(Activity activity, String str, String str2, String str3, long j, List<String> list, PortalResponse portalResponse) {
        i iVar = new i(str, str2, str3, j, list);
        iVar.b = activity;
        iVar.f66a = portalResponse;
        iVar.b();
    }

    public synchronized void DoMid(Activity activity, String str, String str2, String str3, MidReqParam midReqParam, PortalResponse portalResponse) {
        com.twca.mid.e eVar = new com.twca.mid.e(midReqParam, str2, str, str3, false);
        String str4 = "KYCMatch";
        if (midReqParam.getRocid() != null && midReqParam.getRocid().length() == 8) {
            str4 = "KYCMatch4B";
        }
        eVar.b = activity;
        eVar.k = str4;
        eVar.f66a = portalResponse;
        eVar.b();
    }

    public void DoMidCert(Activity activity, String str, String str2, String str3, String str4, MidReqParam midReqParam, String str5, String str6, PortalResponse portalResponse) {
        com.twca.mid.cert.e eVar = new com.twca.mid.cert.e(str, str2, str4, str3, midReqParam, str5, str6);
        eVar.g.b = activity;
        eVar.f.b = activity;
        eVar.b = activity;
        eVar.f66a = portalResponse;
        eVar.b();
    }

    public void DoMidEx(Activity activity, String str, String str2, String str3, MidReqParam midReqParam, PortalResponse portalResponse) {
        com.twca.mid.e eVar = new com.twca.mid.e(midReqParam, str2, str, str3, false);
        eVar.b = activity;
        eVar.k = "ExKYCMatch";
        eVar.f66a = portalResponse;
        eVar.b();
    }

    public void DoMsisdnAuth(Activity activity, String str, String str2, String str3, MidReqParam midReqParam, PortalResponse portalResponse) {
        com.twca.mid.e eVar = new com.twca.mid.e(midReqParam, str2, str, str3, false);
        eVar.b = activity;
        eVar.k = "Authorize";
        eVar.f66a = portalResponse;
        eVar.b();
    }

    public synchronized void DoPaaSMID(Activity activity, String str, String str2, String str3, MidReqParam midReqParam, PortalResponse portalResponse) {
        com.twca.mid.e eVar = new com.twca.mid.e(midReqParam, str2, str, str3, true);
        String str4 = "KYCMatch";
        if (midReqParam.getRocid() != null && midReqParam.getRocid().length() == 8) {
            str4 = "KYCMatch4B";
        }
        eVar.b = activity;
        eVar.k = str4;
        eVar.f66a = portalResponse;
        eVar.b();
    }

    public void DoPaaSMsisdnAuth(Activity activity, String str, String str2, String str3, MidReqParam midReqParam, PortalResponse portalResponse) {
        com.twca.mid.e eVar = new com.twca.mid.e(midReqParam, str2, str, str3, true);
        eVar.b = activity;
        eVar.k = "Authorize";
        eVar.f66a = portalResponse;
        eVar.b();
    }

    public void GenerateSignature(Activity activity, String str, String str2, String str3, PortalResponse portalResponse) {
        com.twca.mid.cert.f fVar = new com.twca.mid.cert.f(str3, str, str2);
        fVar.b = activity;
        fVar.f66a = portalResponse;
        fVar.b();
    }

    public void QueryCertState(Activity activity, String str, String str2, String str3, PortalResponse portalResponse) {
        k kVar = new k(str, str3, str2);
        kVar.b = activity;
        kVar.f66a = portalResponse;
        kVar.b();
    }

    public void SignPDF(Activity activity, String str, String str2, PortalResponse portalResponse) {
        m mVar = new m(str2, str);
        mVar.b = activity;
        mVar.f66a = portalResponse;
        mVar.b();
    }

    public void SignVerifyPKCS7(Activity activity, String[] strArr, String str, PortalResponse portalResponse) {
        n nVar = new n(strArr, str);
        nVar.b = activity;
        nVar.f66a = portalResponse;
        nVar.b();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int setSysParams(java.lang.String r4, java.lang.Object r5) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 378
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.twca.mid.MidProxy.setSysParams(java.lang.String, java.lang.Object):int");
    }

    public void SelectSignerEx(Activity activity, String str, String str2, String str3, long j, PortalResponse portalResponse) {
        if ((j & PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) == PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM || (str2 != null && !str2.isEmpty())) {
            a(activity, str, str2, str3, j, portalResponse);
            return;
        }
        View viewInflate = View.inflate(activity, R.layout.twid_dialog_custom_input_pwd, null);
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        builder.setTitle("憑證密碼");
        builder.setMessage("請輸入憑證密碼");
        builder.setView(viewInflate);
        builder.setPositiveButton("確定", new a(viewInflate, activity, str, str3, j, portalResponse));
        builder.setNegativeButton("取消", new b(activity, str, str3, j, portalResponse));
        builder.show();
    }

    public static void a(Activity activity, String str, String str2, String str3, long j, PortalResponse portalResponse) {
        l lVar = new l(str, str2, j, str3);
        lVar.b = activity;
        lVar.f66a = portalResponse;
        lVar.b();
    }

    public void DoCert(Activity activity, String str, String str2, String str3, String str4, PortalResponse portalResponse) {
        if (str3 != null && !str3.isEmpty()) {
            com.twca.mid.cert.d dVar = new com.twca.mid.cert.d(str, str2, str3, str4);
            dVar.b = activity;
            dVar.f66a = portalResponse;
            dVar.b();
            return;
        }
        View viewInflate = View.inflate(activity, R.layout.twid_dialog_custom_input_pwd, null);
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        builder.setTitle("憑證密碼");
        builder.setMessage("請輸入憑證密碼");
        builder.setView(viewInflate);
        builder.setPositiveButton("確定", new e(viewInflate, activity, str, str2, str4, portalResponse));
        builder.setNegativeButton("取消", new f(activity, str, str2, str4, portalResponse));
        builder.show();
    }

    public void DoMsisdnAuth(Activity activity, String str, String str2, String str3, String str4, PortalResponse portalResponse) {
        com.twca.mid.e eVar = new com.twca.mid.e(new MidReqParam("", "", str4, ""), str2, str, str3, false);
        eVar.b = activity;
        eVar.k = "Authorize";
        eVar.f66a = portalResponse;
        eVar.b();
    }

    public void DoPaaSMsisdnAuth(Activity activity, String str, String str2, String str3, String str4, PortalResponse portalResponse) {
        com.twca.mid.e eVar = new com.twca.mid.e(new MidReqParam("", "", str4, ""), str2, str, str3, true);
        eVar.b = activity;
        eVar.k = "Authorize";
        eVar.f66a = portalResponse;
        eVar.b();
    }

    public static void a(Context context) {
        Bundle extras;
        if (!(context instanceof Activity) || (extras = ((Activity) context).getIntent().getExtras()) == null) {
            com.twca.mid.core.b.f68a = false;
        } else {
            com.twca.mid.core.b.f68a = extras.getBoolean("mid.console", false);
        }
    }
}
