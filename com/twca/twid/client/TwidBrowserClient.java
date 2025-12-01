package com.twca.twid.client;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.webkit.ProxyConfig;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.silkimen.http.HttpRequest;
import com.twca.android.task.d;
import com.twca.twid.DataHolder;
import com.twca.twid.cert.a;
import com.twca.twid.cert.b;
import com.twca.twid.client.TwidCrypto;
import com.twca.twid.client.b;
import com.twca.twid.core.R;
import com.twca.twid.util.h;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.Provider;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;
import javax.inject.Inject;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.spongycastle.asn1.ASN1Primitive;
import org.spongycastle.asn1.x509.SubjectPublicKeyInfo;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class TwidBrowserClient {
    public static final Logger u = LoggerFactory.getLogger((Class<?>) TwidBrowserClient.class);
    public static final Pattern v = Pattern.compile("^[$A-Za-z_](?:[$0-9A-Za-z_.]*[$0-9A-Za-z_])?$");
    public static final String w = "mobile";
    public static final String x = "twidMobile";

    /* renamed from: a, reason: collision with root package name */
    @Inject
    public com.twca.twid.client.e f94a;

    @Inject
    public com.twca.twid.client.i0 b;

    @Inject
    public com.twca.twid.config.g c;

    @Inject
    public com.twca.twid.cert.k d;

    @Inject
    public com.twca.twid.client.j0 e;

    @Inject
    public com.twca.twid.cert.b f;

    @Inject
    public com.twca.twid.client.f0 g;

    @Inject
    public TwidCrypto h;
    public Context i;
    public WebView j;
    public com.twca.twid.data.entity.j k;
    public final HashSet l = new HashSet();
    public volatile boolean m;
    public String n;
    public int o;
    public int p;
    public OnExitWebviewListener q;
    public CertProcessListener r;
    public OnRequestPermissionListener s;
    public OnChangeWebListener t;

    public interface CertProcessListener {
        boolean onDone(TwidBrowserClient twidBrowserClient, WebView webView, boolean z);
    }

    public interface OnChangeWebListener {
        boolean onChangeWeb(TwidBrowserClient twidBrowserClient, com.twca.twid.data.entity.j jVar, long j, String str, int i);
    }

    public interface OnExitWebviewListener {
        void onExitWebview(TwidBrowserClient twidBrowserClient, WebView webView);
    }

    public interface OnExitWebviewListener2 extends OnExitWebviewListener {
        void onExitWebview(TwidBrowserClient twidBrowserClient, WebView webView, String str);
    }

    public interface OnRequestPermissionListener {
        void onRequestPermission(String str, ValueCallback<Boolean> valueCallback);
    }

    public class a extends TwidCrypto.b0 {
        public final /* synthetic */ String e;
        public final /* synthetic */ long f;
        public final /* synthetic */ TwidCrypto.ResultHandler g;
        public final /* synthetic */ TwidBrowserClient h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j, TwidBrowserClient twidBrowserClient, l0 l0Var, l0 l0Var2, TwidCrypto twidCrypto, String str) {
            super(twidCrypto, l0Var);
            this.h = twidBrowserClient;
            this.e = str;
            this.f = j;
            this.g = l0Var2;
        }

        @Override // com.twca.android.task.a
        public final void b() throws InterruptedException {
            Logger logger = TwidBrowserClient.u;
            logger.info("SignPkcs7. message: {}, flags: {}", this.e, Long.valueOf(this.f));
            if (TextUtils.isEmpty(this.h.n)) {
                a((a) com.twca.twid.client.e0.SIGNER_NOT_SELECTED);
                return;
            }
            Uri uriB = this.h.b();
            if (uriB == null) {
                a((a) com.twca.twid.client.e0.ERROR);
                return;
            }
            String host = uriB.getHost();
            logger.info("signing domain: {}, signer domain: {}", host, this.h.n);
            if (!host.endsWith(this.h.n)) {
                a((a) com.twca.twid.client.e0.UNAUTHORIZED_DOMAIN);
                return;
            }
            TwidBrowserClient twidBrowserClient = this.h;
            TwidCrypto twidCrypto = twidBrowserClient.h;
            com.twca.twid.data.entity.c cVar = twidCrypto.j;
            if (cVar == null) {
                a((a) com.twca.twid.client.e0.SIGNER_NOT_SELECTED);
                return;
            }
            if (cVar.I != 1) {
                twidCrypto.signPkcs7(this.e, this.f, new TwidCrypto.d0(this.g));
                return;
            }
            Context context = twidBrowserClient.i;
            if (context instanceof FragmentActivity) {
                twidCrypto.signPkcs7((FragmentActivity) context, null, this.e, this.f, new TwidCrypto.d0(this.g));
            } else {
                logger.info("need fragmentActivity when key in hardware");
                a((a) com.twca.twid.client.e0.INVALID_PARAM);
            }
        }
    }

    public class a0 extends TwidCrypto.b0 {
        public final /* synthetic */ long e;
        public final /* synthetic */ String f;

        public class a implements com.twca.android.task.c<Void, Boolean> {
            public a() {
            }

            @Override // com.twca.android.task.c
            public final void a(Object obj, d.b.a aVar) {
                com.twca.twid.client.a.a().getClass();
                a0 a0Var = a0.this;
                TwidBrowserClient twidBrowserClient = TwidBrowserClient.this;
                aVar.a(Boolean.valueOf(twidBrowserClient.t.onChangeWeb(twidBrowserClient, twidBrowserClient.k, a0Var.e, a0Var.f, 1)));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a0(TwidCrypto twidCrypto, l0 l0Var, long j, String str) {
            super(twidCrypto, l0Var);
            this.e = j;
            this.f = str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.twca.android.task.a
        public final void b() throws InterruptedException {
            TwidBrowserClient.u.info("ChangeWeb, has listener: {}", Boolean.valueOf(TwidBrowserClient.this.t != null));
            TwidBrowserClient twidBrowserClient = TwidBrowserClient.this;
            if (twidBrowserClient.t == null) {
                a((a0) com.twca.twid.client.e0.ERROR);
                return;
            }
            com.twca.android.task.g<R, E> gVarA = twidBrowserClient.h.l.a((com.twca.android.task.d<com.twca.twid.client.e0>) null, new a(), 0);
            E e = gVarA.f48a;
            if (e != 0) {
                a((a0) e);
            } else if (((Boolean) gVarA.b).booleanValue()) {
                a();
            } else {
                a((a0) com.twca.twid.client.e0.ERROR);
            }
        }
    }

    public class b extends TwidCrypto.b0 {
        public final /* synthetic */ String e;
        public final /* synthetic */ long f;
        public final /* synthetic */ TwidCrypto.ResultHandler g;
        public final /* synthetic */ TwidBrowserClient h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j, TwidBrowserClient twidBrowserClient, l0 l0Var, l0 l0Var2, TwidCrypto twidCrypto, String str) {
            super(twidCrypto, l0Var);
            this.h = twidBrowserClient;
            this.e = str;
            this.f = j;
            this.g = l0Var2;
        }

        @Override // com.twca.android.task.a
        public final void b() throws InterruptedException {
            if (TextUtils.isEmpty(this.e)) {
                a((b) com.twca.twid.client.e0.INVALID_PARAM);
                return;
            }
            if (TextUtils.isEmpty(this.h.n)) {
                a((b) com.twca.twid.client.e0.SIGNER_NOT_SELECTED);
                return;
            }
            Uri uriB = this.h.b();
            if (uriB == null) {
                a((b) com.twca.twid.client.e0.ERROR);
                return;
            }
            String host = uriB.getHost();
            TwidBrowserClient.u.info("signing domain: {}, signer domain: {}", host, this.h.n);
            if (!host.endsWith(this.h.n)) {
                a((b) com.twca.twid.client.e0.UNAUTHORIZED_DOMAIN);
                return;
            }
            String[] strArrSplit = this.e.split("#");
            ArrayList arrayList = new ArrayList(strArrSplit.length);
            try {
                for (String str : strArrSplit) {
                    try {
                        arrayList.add(new String(com.twca.android.util.b.a(str), HttpRequest.CHARSET_UTF8));
                    } catch (UnsupportedEncodingException e) {
                        throw new AssertionError(e);
                    }
                }
                this.h.h.signPkcs7Batch(arrayList, this.f, new TwidCrypto.d0(this.g));
            } catch (Exception e2) {
                TwidBrowserClient.u.info("parse message list error", (Throwable) e2);
                a((b) com.twca.twid.client.e0.INVALID_PARAM);
            }
        }
    }

    public class b0 extends TwidCrypto.b0 {
        public final /* synthetic */ String e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b0(TwidCrypto twidCrypto, l0 l0Var, String str) {
            super(twidCrypto, l0Var);
            this.e = str;
        }

        @Override // com.twca.android.task.a
        public final void b() {
            DataHolder.getInstance().setSharedData(this.e);
            a();
        }
    }

    public class c extends TwidCrypto.b0 {
        public final /* synthetic */ long e;
        public final /* synthetic */ String f;
        public final /* synthetic */ TwidCrypto.ResultHandler g;
        public final /* synthetic */ TwidBrowserClient h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j, TwidBrowserClient twidBrowserClient, l0 l0Var, l0 l0Var2, TwidCrypto twidCrypto, String str) {
            super(twidCrypto, l0Var);
            this.h = twidBrowserClient;
            this.e = j;
            this.f = str;
            this.g = l0Var2;
        }

        @Override // com.twca.android.task.a
        public final void b() throws InterruptedException {
            if (TextUtils.isEmpty(this.h.n)) {
                a((c) com.twca.twid.client.e0.SIGNER_NOT_SELECTED);
                return;
            }
            Uri uriB = this.h.b();
            if (uriB == null) {
                a((c) com.twca.twid.client.e0.ERROR);
                return;
            }
            String host = uriB.getHost();
            TwidBrowserClient.u.info("signing domain: {}, signer domain: {}", host, this.h.n);
            if (!host.endsWith(this.h.n)) {
                a((c) com.twca.twid.client.e0.UNAUTHORIZED_DOMAIN);
            } else {
                this.h.h.signPkcs7(this.f, (this.e & (-16)) | 1, new TwidCrypto.d0(this.g));
            }
        }
    }

    public class c0 extends TwidCrypto.b0 {
        public c0(TwidCrypto twidCrypto, l0 l0Var) {
            super(twidCrypto, l0Var);
        }

        @Override // com.twca.android.task.a
        public final void b() {
            String sharedData = DataHolder.getInstance().getSharedData();
            HashMap map = new HashMap();
            map.put("data", sharedData);
            TwidCrypto.this.l.a((com.twca.android.task.b<com.twca.twid.client.e0>) this.f41a, (com.twca.android.task.b<V>) com.twca.twid.client.e0.OK, (com.twca.twid.client.e0) map);
            DataHolder.getInstance().setSharedData(null);
        }
    }

    public class d extends TwidCrypto.b0 {
        public final /* synthetic */ String e;
        public final /* synthetic */ long f;
        public final /* synthetic */ TwidCrypto.ResultHandler g;
        public final /* synthetic */ TwidBrowserClient h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(long j, TwidBrowserClient twidBrowserClient, l0 l0Var, l0 l0Var2, TwidCrypto twidCrypto, String str) {
            super(twidCrypto, l0Var);
            this.h = twidBrowserClient;
            this.e = str;
            this.f = j;
            this.g = l0Var2;
        }

        @Override // com.twca.android.task.a
        public final void b() throws InterruptedException {
            if (TextUtils.isEmpty(this.h.n)) {
                a((d) com.twca.twid.client.e0.SIGNER_NOT_SELECTED);
                return;
            }
            Uri uriB = this.h.b();
            if (uriB == null) {
                a((d) com.twca.twid.client.e0.ERROR);
                return;
            }
            String host = uriB.getHost();
            Logger logger = TwidBrowserClient.u;
            logger.info("signing domain: {}, signer domain: {}", host, this.h.n);
            if (!host.endsWith(this.h.n)) {
                a((d) com.twca.twid.client.e0.UNAUTHORIZED_DOMAIN);
                return;
            }
            TwidBrowserClient twidBrowserClient = this.h;
            TwidCrypto twidCrypto = twidBrowserClient.h;
            com.twca.twid.data.entity.c cVar = twidCrypto.j;
            if (cVar == null) {
                a((d) com.twca.twid.client.e0.SIGNER_NOT_SELECTED);
                return;
            }
            if (cVar.I != 1) {
                twidCrypto.signPkcs1(this.e, this.f, new TwidCrypto.d0(this.g));
                return;
            }
            Context context = twidBrowserClient.i;
            if (context instanceof FragmentActivity) {
                twidCrypto.signPkcs1((FragmentActivity) context, null, this.e, this.f, new TwidCrypto.d0(this.g));
            } else {
                logger.info("need fragmentActivity when key in hardware");
                a((d) com.twca.twid.client.e0.INVALID_PARAM);
            }
        }
    }

    public class d0 extends TwidCrypto.w<List<Map<String, String>>> {
        public final /* synthetic */ String e;
        public final /* synthetic */ String f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d0(TwidCrypto twidCrypto, z zVar, String str, String str2) {
            super(zVar);
            this.e = str;
            this.f = str2;
        }

        @Override // com.twca.android.task.a
        public final void b() {
            String strB;
            TwidBrowserClient.u.info("ListCerts: {}, {}", this.e, this.f);
            TwidBrowserClient twidBrowserClient = TwidBrowserClient.this;
            String str = this.e;
            twidBrowserClient.getClass();
            String strA = TwidBrowserClient.a(str);
            TwidBrowserClient twidBrowserClient2 = TwidBrowserClient.this;
            String str2 = this.f;
            twidBrowserClient2.getClass();
            String strA2 = TwidBrowserClient.a(str2);
            if (TextUtils.isEmpty(strA) || TextUtils.isEmpty(strA2)) {
                a((d0) com.twca.twid.client.e0.INVALID_PARAM);
                return;
            }
            if (!TwidBrowserClient.this.k.b.equals(strA)) {
                a((d0) com.twca.twid.client.e0.UNAUTHORIZED_WEBCOM);
                return;
            }
            ArrayList arrayListC = TwidBrowserClient.this.d.c(strA, strA2);
            if (arrayListC.isEmpty()) {
                a((d0) com.twca.twid.client.e0.CERT_NOT_FOUND);
                return;
            }
            b.a aVar = new b.a();
            Iterator it2 = arrayListC.iterator();
            while (it2.hasNext()) {
                com.twca.twid.data.entity.c cVar = (com.twca.twid.data.entity.c) it2.next();
                try {
                    strB = com.twca.android.util.b.b(com.twca.android.crypto.b.b(cVar.z));
                } catch (com.twca.android.crypto.a e) {
                    TwidBrowserClient.u.error("check cert error: ", (Throwable) e);
                    strB = null;
                }
                aVar.b.add(new b.C0049b().a(cVar.c).f(cVar.e).e(cVar.f).g(cVar.g).d(cVar.d).b(cVar.q).a(cVar.r).a(com.twca.android.util.b.a(cVar.z)).c(cVar.u).b(strB).f127a);
            }
            a((d0) aVar);
        }
    }

    public class e extends TwidCrypto.b0 {
        public final /* synthetic */ String e;
        public final /* synthetic */ TwidCrypto.ResultHandler f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(TwidCrypto twidCrypto, l0 l0Var, String str, l0 l0Var2) {
            super(twidCrypto, l0Var);
            this.e = str;
            this.f = l0Var2;
        }

        @Override // com.twca.android.task.a
        public final void b() throws InterruptedException {
            if (TextUtils.isEmpty(TwidBrowserClient.this.n)) {
                a((e) com.twca.twid.client.e0.SIGNER_NOT_SELECTED);
                return;
            }
            Uri uriB = TwidBrowserClient.this.b();
            if (uriB == null) {
                a((e) com.twca.twid.client.e0.ERROR);
                return;
            }
            String host = uriB.getHost();
            TwidBrowserClient.u.info("signing domain: {}, signer domain: {}", host, TwidBrowserClient.this.n);
            if (host.endsWith(TwidBrowserClient.this.n)) {
                TwidBrowserClient.this.h.signPkcs1FromHash(this.e, new TwidCrypto.d0(this.f));
            } else {
                a((e) com.twca.twid.client.e0.UNAUTHORIZED_DOMAIN);
            }
        }
    }

    public class e0 extends TwidCrypto.b0 {
        public final /* synthetic */ String e;
        public final /* synthetic */ String f;
        public final /* synthetic */ String g;
        public final /* synthetic */ String h;

        public class a implements com.twca.android.task.c<Void, String> {
            public a() {
            }

            @Override // com.twca.android.task.c
            public final void a(Object obj, d.b.a aVar) {
                TwidBrowserClient twidBrowserClient = TwidBrowserClient.this;
                HashSet hashSet = twidBrowserClient.l;
                Context context = twidBrowserClient.i;
                String string = context.getString(R.string.twid_title_dialog_pwd_verify_cert);
                int i = R.layout.twid_dialog_custom_pwd_verify;
                com.twca.twid.client.p pVar = new com.twca.twid.client.p(this, aVar);
                int i2 = com.twca.twid.util.h.f199a;
                String string2 = context.getString(R.string.twid_btn_cancel);
                String string3 = context.getString(R.string.twid_btn_confirm);
                View viewInflate = LayoutInflater.from(context).inflate(i, (ViewGroup) null);
                AlertDialog.Builder builder = new AlertDialog.Builder(context);
                builder.setView(viewInflate);
                pVar.f201a = viewInflate;
                builder.setTitle(string);
                h.a aVar2 = new h.a();
                com.twca.twid.util.f fVar = new com.twca.twid.util.f(aVar2, pVar);
                builder.setPositiveButton(string3, fVar);
                builder.setNegativeButton(string2, fVar);
                AlertDialog alertDialogCreate = builder.create();
                alertDialogCreate.setOnDismissListener(new com.twca.twid.util.g(aVar2, pVar));
                alertDialogCreate.show();
                ((TextView) alertDialogCreate.findViewById(android.R.id.message)).setMovementMethod(LinkMovementMethod.getInstance());
                hashSet.add(alertDialogCreate);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e0(TwidCrypto twidCrypto, l0 l0Var, String str, String str2, String str3, String str4) {
            super(twidCrypto, l0Var);
            this.e = str;
            this.f = str2;
            this.g = str3;
            this.h = str4;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.twca.android.task.a
        public final void b() throws InterruptedException, com.twca.android.crypto.a {
            com.twca.twid.client.e0 e0VarA;
            Logger logger = TwidBrowserClient.u;
            logger.info("ImportCert: {}, {}, {}, {}", this.e, this.f, this.g, this.h);
            TwidBrowserClient twidBrowserClient = TwidBrowserClient.this;
            String str = this.e;
            twidBrowserClient.getClass();
            String strA = TwidBrowserClient.a(str);
            TwidBrowserClient twidBrowserClient2 = TwidBrowserClient.this;
            String str2 = this.f;
            twidBrowserClient2.getClass();
            String strA2 = TwidBrowserClient.a(str2);
            TwidBrowserClient twidBrowserClient3 = TwidBrowserClient.this;
            String str3 = this.h;
            twidBrowserClient3.getClass();
            String strA3 = TwidBrowserClient.a(str3);
            TwidBrowserClient twidBrowserClient4 = TwidBrowserClient.this;
            String str4 = this.g;
            twidBrowserClient4.getClass();
            String strA4 = TwidBrowserClient.a(str4);
            if (TextUtils.isEmpty(strA) || TextUtils.isEmpty(strA2) || TextUtils.isEmpty(strA3)) {
                a((e0) com.twca.twid.client.e0.INVALID_PARAM);
                return;
            }
            if (!TwidBrowserClient.this.k.b.equals(strA)) {
                a((e0) com.twca.twid.client.e0.UNAUTHORIZED_WEBCOM);
                return;
            }
            try {
                X509Certificate x509CertificateA = com.twca.twid.crypto.f.a(com.twca.android.util.b.a(strA3));
                if (x509CertificateA == null) {
                    throw new com.twca.android.crypto.a("certificate unavailable");
                }
                try {
                    try {
                        byte[] encoded = SubjectPublicKeyInfo.getInstance(ASN1Primitive.fromByteArray(x509CertificateA.getPublicKey().getEncoded())).getEncoded("DER");
                        Provider provider = com.twca.android.crypto.b.f40a;
                        try {
                            String strA5 = com.twca.android.util.b.a(MessageDigest.getInstance("SHA256").digest(encoded));
                            TwidBrowserClient twidBrowserClient5 = TwidBrowserClient.this;
                            com.twca.twid.cert.k kVar = twidBrowserClient5.d;
                            long j = twidBrowserClient5.k.f187a;
                            kVar.getClass();
                            try {
                                if (kVar.c.a(j, strA, strA2, strA5, false) != null) {
                                    try {
                                        TwidBrowserClient twidBrowserClient6 = TwidBrowserClient.this;
                                        com.twca.twid.cert.k kVar2 = twidBrowserClient6.d;
                                        long j2 = twidBrowserClient6.k.f187a;
                                        kVar2.getClass();
                                        Logger logger2 = com.twca.twid.cert.k.e;
                                        logger2.debug("checkTempKeyIsDeviceBound: sn={}, ubn={}, userId={}, keyHash={}", Long.valueOf(j2), strA, strA2, strA5);
                                        if (kVar2.c.a(j2, strA, strA2, strA5, false).l == 1 && (e0VarA = TwidBrowserClient.this.a()) != com.twca.twid.client.e0.OK) {
                                            a((e0) e0VarA);
                                            return;
                                        }
                                        TwidBrowserClient twidBrowserClient7 = TwidBrowserClient.this;
                                        com.twca.twid.cert.k kVar3 = twidBrowserClient7.d;
                                        long j3 = twidBrowserClient7.k.f187a;
                                        kVar3.getClass();
                                        logger2.debug("checkTempKeyHasPwd: sn={}, ubn={}, userId={}, keyHash={}", Long.valueOf(j3), strA, strA2, strA5);
                                        com.twca.twid.data.entity.e eVarA = kVar3.c.a(j3, strA, strA2, strA5, false);
                                        logger2.trace("hasKeyPwd: {}", Boolean.valueOf(eVarA.e));
                                        boolean z = eVarA.e;
                                        String strB = null;
                                        if (TextUtils.isEmpty(strA4) && z) {
                                            com.twca.android.task.g<R, E> gVarA = TwidBrowserClient.this.h.l.a((com.twca.android.task.d<com.twca.twid.client.e0>) null, new a(), 0);
                                            E e = gVarA.f48a;
                                            if (e != 0) {
                                                a((e0) e);
                                                return;
                                            } else {
                                                if (TextUtils.isEmpty((CharSequence) gVarA.b)) {
                                                    a((e0) com.twca.twid.client.e0.ERROR);
                                                    return;
                                                }
                                                strA4 = (String) gVarA.b;
                                            }
                                        }
                                        TwidBrowserClient twidBrowserClient8 = TwidBrowserClient.this;
                                        if (!twidBrowserClient8.d.a(strA, strA2, strA5, twidBrowserClient8.k.f187a, strA4)) {
                                            a((e0) com.twca.twid.client.e0.PASSWORD_INVALID);
                                            return;
                                        }
                                        TwidBrowserClient twidBrowserClient9 = TwidBrowserClient.this;
                                        b.a aVarA = twidBrowserClient9.f.a(strA, strA2, strA3, twidBrowserClient9.k.f187a, strA4);
                                        logger.info("import MyWeb cert Complete");
                                        int iA = com.twca.android.concurrent.b.a(aVarA.f82a);
                                        if (iA != 0) {
                                            a((e0) (iA != 3 ? iA != 4 ? iA != 5 ? iA != 6 ? iA != 7 ? com.twca.twid.client.e0.ERROR : com.twca.twid.client.e0.PHONE_PERMISSION_NOT_GRANTED : com.twca.twid.client.e0.STORE_CERT_ERROR : com.twca.twid.client.e0.INVALID_CERT : com.twca.twid.client.e0.IMPORT_CERT_ERROR : com.twca.twid.client.e0.LOAD_KEY_ERROR));
                                            return;
                                        }
                                        com.twca.twid.data.entity.c cVar = aVarA.b;
                                        try {
                                            strB = com.twca.android.util.b.b(com.twca.android.crypto.b.b(cVar.z));
                                        } catch (com.twca.android.crypto.a e2) {
                                            TwidBrowserClient.u.error("cert import error: ", (Throwable) e2);
                                        }
                                        b.C0049b c0049bB = new b.C0049b().a(cVar.c).f(cVar.e).e(cVar.f).g(cVar.g).d(cVar.d).b(cVar.q).a(cVar.r).a(com.twca.android.util.b.a(cVar.z)).c(cVar.u).b(strB);
                                        if (z || !TwidBrowserClient.a(TwidBrowserClient.this)) {
                                            com.twca.twid.client.a.a().getClass();
                                            TwidBrowserClient.u.debug("autoApplyCertClientWeb is not Valid");
                                            a((e0) c0049bB);
                                            return;
                                        }
                                        return;
                                    } catch (com.twca.twid.data.b e3) {
                                        TwidBrowserClient.u.warn("ImportCert error", (Throwable) e3);
                                        a((e0) com.twca.twid.client.e0.ERROR);
                                        return;
                                    }
                                }
                            } catch (com.twca.twid.data.b e4) {
                                com.twca.twid.cert.k.e.info("", (Throwable) e4);
                            }
                            a((e0) com.twca.twid.client.e0.UNMATCHED_KEY);
                        } catch (Exception e5) {
                            throw new com.twca.android.crypto.a("doSha256 error", e5);
                        }
                    } catch (IOException e6) {
                        throw new com.twca.android.crypto.a(e6);
                    }
                } catch (IOException e7) {
                    throw new com.twca.android.crypto.a(e7);
                }
            } catch (com.twca.android.crypto.a unused) {
                a((e0) com.twca.twid.client.e0.INVALID_CERT);
            }
        }
    }

    public class f extends TwidCrypto.b0 {
        public final /* synthetic */ String e;
        public final /* synthetic */ TwidCrypto.ResultHandler f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(TwidCrypto twidCrypto, l0 l0Var, String str, l0 l0Var2) {
            super(twidCrypto, l0Var);
            this.e = str;
            this.f = l0Var2;
        }

        @Override // com.twca.android.task.a
        public final void b() throws InterruptedException {
            if (TextUtils.isEmpty(TwidBrowserClient.this.n)) {
                a((f) com.twca.twid.client.e0.SIGNER_NOT_SELECTED);
                return;
            }
            Uri uriB = TwidBrowserClient.this.b();
            if (uriB == null) {
                a((f) com.twca.twid.client.e0.ERROR);
                return;
            }
            String host = uriB.getHost();
            TwidBrowserClient.u.info("signing domain: {}, signer domain: {}", host, TwidBrowserClient.this.n);
            if (!host.endsWith(TwidBrowserClient.this.n)) {
                a((f) com.twca.twid.client.e0.UNAUTHORIZED_DOMAIN);
                return;
            }
            String[] strArrSplit = this.e.split("#");
            ArrayList arrayList = new ArrayList(strArrSplit.length);
            try {
                for (String str : strArrSplit) {
                    try {
                        arrayList.add(new String(com.twca.android.util.b.a(str), HttpRequest.CHARSET_UTF8));
                    } catch (UnsupportedEncodingException e) {
                        throw new AssertionError(e);
                    }
                }
                TwidBrowserClient.this.h.signPkcs1FromHashBatch(arrayList, new TwidCrypto.d0(this.f));
            } catch (Exception e2) {
                TwidBrowserClient.u.info("parse message list error", (Throwable) e2);
                a((f) com.twca.twid.client.e0.INVALID_PARAM);
            }
        }
    }

    public class f0 extends TwidCrypto.b0 {
        public f0(TwidCrypto twidCrypto, l0 l0Var) {
            super(twidCrypto, l0Var);
        }

        @Override // com.twca.android.task.a
        public final void b() {
            TwidBrowserClient.u.info("ResetKey");
            TwidBrowserClient twidBrowserClient = TwidBrowserClient.this;
            twidBrowserClient.n = null;
            twidBrowserClient.h.j = null;
            a();
        }
    }

    public class g extends TwidCrypto.b0 {
        public final /* synthetic */ String e;
        public final /* synthetic */ long f;
        public final /* synthetic */ TwidCrypto.ResultHandler g;
        public final /* synthetic */ TwidBrowserClient h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(long j, TwidBrowserClient twidBrowserClient, l0 l0Var, l0 l0Var2, TwidCrypto twidCrypto, String str) {
            super(twidCrypto, l0Var);
            this.h = twidBrowserClient;
            this.e = str;
            this.f = j;
            this.g = l0Var2;
        }

        @Override // com.twca.android.task.a
        public final void b() throws InterruptedException {
            if (TextUtils.isEmpty(this.e)) {
                a((g) com.twca.twid.client.e0.INVALID_PARAM);
                return;
            }
            if (TextUtils.isEmpty(this.h.n)) {
                a((g) com.twca.twid.client.e0.SIGNER_NOT_SELECTED);
                return;
            }
            Uri uriB = this.h.b();
            if (uriB == null) {
                a((g) com.twca.twid.client.e0.ERROR);
                return;
            }
            String host = uriB.getHost();
            TwidBrowserClient.u.info("signing domain: {}, signer domain: {}", host, this.h.n);
            if (!host.endsWith(this.h.n)) {
                a((g) com.twca.twid.client.e0.UNAUTHORIZED_DOMAIN);
                return;
            }
            String[] strArrSplit = this.e.split("#");
            ArrayList arrayList = new ArrayList(strArrSplit.length);
            try {
                for (String str : strArrSplit) {
                    try {
                        arrayList.add(new String(com.twca.android.util.b.a(str), HttpRequest.CHARSET_UTF8));
                    } catch (UnsupportedEncodingException e) {
                        throw new AssertionError(e);
                    }
                }
                this.h.h.signPkcs1Batch(arrayList, this.f, new TwidCrypto.d0(this.g));
            } catch (Exception e2) {
                TwidBrowserClient.u.info("parse message list error", (Throwable) e2);
                a((g) com.twca.twid.client.e0.INVALID_PARAM);
            }
        }
    }

    public class g0 extends TwidCrypto.b0 {
        public final /* synthetic */ String e;
        public final /* synthetic */ long f;
        public final /* synthetic */ String g;
        public final /* synthetic */ String h;
        public final /* synthetic */ long i;
        public final /* synthetic */ TwidCrypto.ResultHandler j;
        public final /* synthetic */ String k;

        public class a implements com.twca.android.task.c<String, com.twca.twid.client.e0> {
            public a(String str) {
            }

            @Override // com.twca.android.task.c
            public final void a(Object obj, d.b.a aVar) {
                TwidBrowserClient.this.f94a.a(new com.twca.twid.client.q(this, aVar));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g0(TwidCrypto twidCrypto, l0 l0Var, String str, long j, String str2, String str3, long j2, l0 l0Var2, String str4) {
            super(twidCrypto, l0Var);
            this.e = str;
            this.f = j;
            this.g = str2;
            this.h = str3;
            this.i = j2;
            this.j = l0Var2;
            this.k = str4;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.twca.android.task.a
        public final void b() throws InterruptedException {
            TwidBrowserClient twidBrowserClient;
            String str;
            Logger logger = TwidBrowserClient.u;
            logger.info("SelectSignerEx, token: {}", this.e);
            TwidBrowserClient twidBrowserClient2 = TwidBrowserClient.this;
            String str2 = this.e;
            twidBrowserClient2.getClass();
            String strA = TwidBrowserClient.a(str2);
            TwidBrowserClient twidBrowserClient3 = TwidBrowserClient.this;
            twidBrowserClient3.n = null;
            TwidCrypto twidCrypto = twidBrowserClient3.h;
            twidCrypto.j = null;
            com.twca.android.task.g<R, E> gVarA = twidCrypto.l.a((com.twca.android.task.d<com.twca.twid.client.e0>) strA, (com.twca.android.task.c<com.twca.android.task.d<com.twca.twid.client.e0>, R>) new a(strA), 0);
            logger.info("verify token result: {}", gVarA.f48a);
            E e = gVarA.f48a;
            if (e != 0) {
                a((g0) e);
                return;
            }
            T t = gVarA.b;
            com.twca.twid.client.e0 e0Var = com.twca.twid.client.e0.OK;
            if (t != e0Var) {
                a((g0) t);
                return;
            }
            long j = this.f;
            if ((j & PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) == PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
                TwidBrowserClient twidBrowserClient4 = TwidBrowserClient.this;
                twidBrowserClient4.h.getCert(this.g, this.h, j, this.i, twidBrowserClient4.new k0(this.j));
                return;
            }
            TwidBrowserClient twidBrowserClient5 = TwidBrowserClient.this;
            n0 n0Var = twidBrowserClient5.new n0();
            twidBrowserClient5.h.selectSignerEx(twidBrowserClient5.i, this.g, this.k, this.h, j, this.i, n0Var);
            com.twca.twid.client.e0 e0Var2 = n0Var.f102a;
            if (e0Var != e0Var2) {
                a((g0) e0Var2);
                return;
            }
            Uri uriB = TwidBrowserClient.this.b();
            if (uriB == null) {
                a((g0) com.twca.twid.client.e0.ERROR);
                return;
            }
            logger.debug("current url: {}", uriB);
            String[] strArrSplit = uriB.getHost().split("\\.", 2);
            if (strArrSplit.length == 2) {
                twidBrowserClient = TwidBrowserClient.this;
                str = strArrSplit[1];
            } else {
                twidBrowserClient = TwidBrowserClient.this;
                str = strArrSplit[0];
            }
            twidBrowserClient.n = str;
            logger.info("signer domain: {}", TwidBrowserClient.this.n);
            Map<String, String> map = n0Var.b;
            com.twca.android.task.d<E> dVar = this.b;
            dVar.a((com.twca.android.task.b<E>) this.f41a, (Object) dVar.f, (E) map);
        }
    }

    public class h extends TwidCrypto.b0 {
        public final /* synthetic */ String e;
        public final /* synthetic */ String f;
        public final /* synthetic */ String g;
        public final /* synthetic */ String h;
        public final /* synthetic */ String i;
        public final /* synthetic */ TwidCrypto.ResultHandler j;

        public class a extends i0 {
            public a(TwidCrypto.ResultHandler resultHandler) {
                super(resultHandler);
            }

            @Override // com.twca.twid.client.TwidCrypto.d0, com.twca.twid.client.TwidCrypto.ResultHandler
            public final void onResult(String str, String str2, Map<String, String> map) {
                if (com.twca.twid.client.e0.OK.equals(com.twca.twid.client.e0.a(str))) {
                    TwidBrowserClient.a(TwidBrowserClient.this);
                }
                h.this.j.onResult(str, str2, map);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(TwidCrypto twidCrypto, l0 l0Var, String str, String str2, String str3, String str4, String str5, l0 l0Var2) {
            super(twidCrypto, l0Var);
            this.e = str;
            this.f = str2;
            this.g = str3;
            this.h = str4;
            this.i = str5;
            this.j = l0Var2;
        }

        @Override // com.twca.android.task.a
        public final void b() {
            TwidBrowserClient.u.info("ChangePIN: {}, {}, {}, {}, {}", this.e, this.f, this.g, this.h, this.i);
            TwidBrowserClient twidBrowserClient = TwidBrowserClient.this;
            String str = this.e;
            twidBrowserClient.getClass();
            String strA = TwidBrowserClient.a(str);
            TwidBrowserClient twidBrowserClient2 = TwidBrowserClient.this;
            String str2 = this.f;
            twidBrowserClient2.getClass();
            String strA2 = TwidBrowserClient.a(str2);
            TwidBrowserClient twidBrowserClient3 = TwidBrowserClient.this;
            String str3 = this.g;
            twidBrowserClient3.getClass();
            String strA3 = TwidBrowserClient.a(str3);
            TwidBrowserClient twidBrowserClient4 = TwidBrowserClient.this;
            String str4 = this.h;
            twidBrowserClient4.getClass();
            String strA4 = TwidBrowserClient.a(str4);
            TwidBrowserClient twidBrowserClient5 = TwidBrowserClient.this;
            String str5 = this.i;
            twidBrowserClient5.getClass();
            String strA5 = TwidBrowserClient.a(str5);
            if (TextUtils.isEmpty(strA) || TextUtils.isEmpty(strA2) || TextUtils.isEmpty(strA3)) {
                a((h) com.twca.twid.client.e0.INVALID_PARAM);
            } else if (TwidBrowserClient.this.k.b.equals(strA)) {
                TwidBrowserClient.this.h.changePin(strA2, strA3, strA4, strA5, new a(this.j));
            } else {
                a((h) com.twca.twid.client.e0.UNAUTHORIZED_WEBCOM);
            }
        }
    }

    public class h0 implements com.twca.android.task.c<WebView, Uri> {
        public h0() {
        }

        @Override // com.twca.android.task.c
        public final void a(Object obj, d.b.a aVar) {
            aVar.a(Uri.parse(TwidBrowserClient.this.j.getUrl()));
        }
    }

    public class i extends TwidCrypto.b0 {
        public final /* synthetic */ String e;
        public final /* synthetic */ String f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(TwidCrypto twidCrypto, l0 l0Var, String str, String str2) {
            super(twidCrypto, l0Var);
            this.e = str;
            this.f = str2;
        }

        @Override // com.twca.android.task.a
        public final void b() {
            TwidBrowserClient.u.info("DeleteCert: {}, {}", this.e, this.f);
            TwidBrowserClient twidBrowserClient = TwidBrowserClient.this;
            String str = this.e;
            twidBrowserClient.getClass();
            String strA = TwidBrowserClient.a(str);
            TwidBrowserClient twidBrowserClient2 = TwidBrowserClient.this;
            String str2 = this.f;
            twidBrowserClient2.getClass();
            String strA2 = TwidBrowserClient.a(str2);
            TwidBrowserClient twidBrowserClient3 = TwidBrowserClient.this;
            twidBrowserClient3.n = null;
            twidBrowserClient3.h.j = null;
            if (TextUtils.isEmpty(strA) || TextUtils.isEmpty(strA2)) {
                a((i) com.twca.twid.client.e0.INVALID_PARAM);
                return;
            }
            if (!TwidBrowserClient.this.k.b.equals(strA)) {
                a((i) com.twca.twid.client.e0.UNAUTHORIZED_WEBCOM);
            } else if (TwidBrowserClient.this.d.c(this.e, this.f).size() <= 0) {
                TwidBrowserClient.this.d.b(strA, strA2);
                a((i) com.twca.twid.client.e0.CERT_NOT_FOUND);
            } else {
                TwidBrowserClient.this.d.b(strA, strA2);
                a();
            }
        }
    }

    public class i0 extends TwidCrypto.d0 implements TwidCrypto.y {

        public class a extends j0 {
            public final /* synthetic */ com.twca.android.task.f g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(com.twca.android.task.f fVar) {
                super();
                this.g = fVar;
            }

            @Override // com.twca.twid.client.TwidBrowserClient.m0
            public final void a() {
                ((d.b.a) this.g).a(null);
            }

            @Override // com.twca.twid.client.TwidBrowserClient.m0
            public final void b() {
                if (this.e == null || this.c == null) {
                    i0.this.a(this.g);
                    return;
                }
                ((d.b.a) this.g).a(new Pair(this.e, this.c));
            }
        }

        public i0(TwidCrypto.ResultHandler resultHandler) {
            super(resultHandler);
        }

        @Override // com.twca.twid.client.TwidCrypto.y
        public final void a(com.twca.android.task.f<Pair<String, String>> fVar) {
            TwidBrowserClient twidBrowserClient = TwidBrowserClient.this;
            HashSet hashSet = twidBrowserClient.l;
            Context context = twidBrowserClient.i;
            String string = context.getString(R.string.twid_title_dialog_pwd_change_cert);
            int i = R.layout.twid_dialog_custom_pwd_change;
            a aVar = new a(fVar);
            int i2 = com.twca.twid.util.h.f199a;
            String string2 = context.getString(R.string.twid_btn_cancel);
            String string3 = context.getString(R.string.twid_btn_confirm);
            View viewInflate = LayoutInflater.from(context).inflate(i, (ViewGroup) null);
            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            builder.setView(viewInflate);
            aVar.f201a = viewInflate;
            builder.setTitle(string);
            h.a aVar2 = new h.a();
            com.twca.twid.util.f fVar2 = new com.twca.twid.util.f(aVar2, aVar);
            builder.setPositiveButton(string3, fVar2);
            builder.setNegativeButton(string2, fVar2);
            AlertDialog alertDialogCreate = builder.create();
            alertDialogCreate.setOnDismissListener(new com.twca.twid.util.g(aVar2, aVar));
            alertDialogCreate.show();
            ((TextView) alertDialogCreate.findViewById(android.R.id.message)).setMovementMethod(LinkMovementMethod.getInstance());
            hashSet.add(alertDialogCreate);
        }

        @Override // com.twca.android.task.h, com.twca.android.task.b
        public /* bridge */ /* synthetic */ void onResult(String str, String str2, Map<String, String> map) {
            onResult(str, str2, (Map) map);
        }
    }

    public class j extends TwidCrypto.b0 {
        public final /* synthetic */ String e;
        public final /* synthetic */ String f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(TwidCrypto twidCrypto, l0 l0Var, String str, String str2) {
            super(twidCrypto, l0Var);
            this.e = str;
            this.f = str2;
        }

        @Override // com.twca.android.task.a
        public final void b() {
            TwidBrowserClient.u.info("QueryDeviceId: {}, {}", this.e, this.f);
            TwidBrowserClient twidBrowserClient = TwidBrowserClient.this;
            String str = this.e;
            twidBrowserClient.getClass();
            String strA = TwidBrowserClient.a(str);
            TwidBrowserClient twidBrowserClient2 = TwidBrowserClient.this;
            String str2 = this.f;
            twidBrowserClient2.getClass();
            String strA2 = TwidBrowserClient.a(str2);
            if (TextUtils.isEmpty(strA) || TextUtils.isEmpty(strA2)) {
                a((j) com.twca.twid.client.e0.INVALID_PARAM);
                return;
            }
            String strA3 = TwidBrowserClient.this.e.a(strA, strA2);
            if (strA3 == null) {
                a((j) com.twca.twid.client.e0.ERROR);
                return;
            }
            Context context = TwidBrowserClient.this.i;
            try {
                String str3 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
                HashMap map = new HashMap();
                TwidBrowserClient.this.c.d();
                map.put("deviceType", "GP");
                map.put("vendor", TwidBrowserClient.this.c.c());
                map.put("deviceId", strA3);
                map.put("appVersion", str3);
                map.put("osVersion", String.valueOf(Build.VERSION.RELEASE));
                TwidBrowserClient.this.c.f();
                map.put("brdId", null);
                map.put("bundleId", TwidBrowserClient.this.i.getPackageName());
                map.put("componentVersion", TwidBrowserClient.this.c.a());
                map.put("deviceModel", TwidBrowserClient.getDeviceName());
                TwidCrypto.this.l.a((com.twca.android.task.b<com.twca.twid.client.e0>) this.f41a, (com.twca.android.task.b<V>) com.twca.twid.client.e0.OK, (com.twca.twid.client.e0) map);
            } catch (PackageManager.NameNotFoundException e) {
                throw new IllegalStateException("Could not get package name: " + e);
            }
        }
    }

    public abstract class j0 extends m0 {
        public String e;

        public j0() {
            super(0);
        }

        @Override // com.twca.twid.client.TwidBrowserClient.m0
        public final boolean a(View view) {
            String strTrim = ((EditText) view.findViewById(R.id.dialog_edit_oldpw)).getText().toString().trim();
            if (!"".equals(strTrim)) {
                this.e = strTrim;
                return true;
            }
            String string = TwidBrowserClient.this.i.getString(R.string.twid_invalid_pwd_verify_key_pwd_empty);
            Context context = TwidBrowserClient.this.i;
            int i = com.twca.twid.util.h.f199a;
            com.twca.twid.util.h.a(context, context.getString(R.string.twid_alert_title_warn), string, this);
            return false;
        }
    }

    public class k extends TwidCrypto.b0 {
        public k(TwidCrypto twidCrypto, l0 l0Var) {
            super(twidCrypto, l0Var);
        }

        @Override // com.twca.android.task.a
        public final void b() throws com.twca.android.crypto.a, UnsupportedEncodingException {
            TwidBrowserClient twidBrowserClient;
            TwidBrowserClient.u.info("GetServerAuth");
            SecureRandom secureRandom = new SecureRandom();
            do {
                TwidBrowserClient.this.o = secureRandom.nextInt();
                twidBrowserClient = TwidBrowserClient.this;
            } while (twidBrowserClient.o <= 268435456);
            String strB = twidBrowserClient.k.c;
            if (strB == null) {
                strB = twidBrowserClient.c.b();
                TwidBrowserClient.u.debug("put with default authIV");
            }
            String str = String.format("%s-%08X", strB, Integer.valueOf(TwidBrowserClient.this.o));
            Provider provider = com.twca.android.crypto.b.f40a;
            try {
                try {
                    String str2 = com.twca.android.util.b.b(MessageDigest.getInstance("SHA256").digest(str.getBytes(HttpRequest.CHARSET_UTF8))) + "-" + TwidBrowserClient.this.o;
                    TwidBrowserClient.this.p = AuthApiStatusCodes.AUTH_API_ACCESS_FORBIDDEN;
                    HashMap map = new HashMap();
                    map.put(FirebaseAnalytics.Param.CONTENT, str2);
                    TwidCrypto.this.l.a((com.twca.android.task.b<com.twca.twid.client.e0>) this.f41a, (com.twca.android.task.b<V>) com.twca.twid.client.e0.OK, (com.twca.twid.client.e0) map);
                } catch (Exception e) {
                    throw new com.twca.android.crypto.a("doSha256 error", e);
                }
            } catch (Exception e2) {
                throw new com.twca.android.crypto.a("doSha256 error", e2);
            }
        }
    }

    public class k0 extends TwidCrypto.d0 implements TwidCrypto.z {
        public k0(TwidCrypto.ResultHandler resultHandler) {
            super(resultHandler);
        }

        @Override // com.twca.twid.client.TwidCrypto.z
        public final void a(List list, d.b.a aVar) {
            TwidBrowserClient twidBrowserClient = TwidBrowserClient.this;
            Context context = twidBrowserClient.i;
            TwidBrowserClient.u.debug("prompt for cert selection");
            com.twca.twid.view.b bVar = new com.twca.twid.view.b(context, list);
            bVar.d = new com.twca.twid.client.m(aVar);
            bVar.show();
            twidBrowserClient.l.add(bVar);
        }
    }

    public class l extends TwidCrypto.b0 {
        public final /* synthetic */ String e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(TwidCrypto twidCrypto, l0 l0Var, String str) {
            super(twidCrypto, l0Var);
            this.e = str;
        }

        @Override // com.twca.android.task.a
        public final void b() throws com.twca.android.crypto.a, UnsupportedEncodingException {
            Logger logger = TwidBrowserClient.u;
            logger.info("VerifyServerResponse: {}", this.e);
            TwidBrowserClient twidBrowserClient = TwidBrowserClient.this;
            twidBrowserClient.p = AuthApiStatusCodes.AUTH_TOKEN_ERROR;
            int i = twidBrowserClient.o + 1;
            String strB = twidBrowserClient.k.c;
            if (strB == null) {
                strB = twidBrowserClient.c.b();
                logger.debug("response with default authIV");
            }
            String str = String.format("%s-%08X", strB, Integer.valueOf(i));
            Provider provider = com.twca.android.crypto.b.f40a;
            try {
                try {
                    if (com.twca.android.util.b.b(MessageDigest.getInstance("SHA256").digest(str.getBytes(HttpRequest.CHARSET_UTF8))).equalsIgnoreCase(this.e)) {
                        TwidBrowserClient.this.p = 0;
                    }
                    b.f fVar = new b.f();
                    fVar.f127a.put("result", Long.valueOf(TwidBrowserClient.this.p));
                    a((l) fVar);
                } catch (Exception e) {
                    throw new com.twca.android.crypto.a("doSha256 error", e);
                }
            } catch (Exception e2) {
                throw new com.twca.android.crypto.a("doSha256 error", e2);
            }
        }
    }

    public class l0 implements TwidCrypto.ResultHandler {

        /* renamed from: a, reason: collision with root package name */
        public final String f99a;

        public l0(String str) {
            this.f99a = str;
        }

        @Override // com.twca.twid.client.TwidCrypto.ResultHandler, com.twca.android.task.b
        public final void onResult(String str, String str2, Map<String, String> map) {
            if (map != null) {
                TwidBrowserClient.this.a(this.f99a, str, str2, new com.twca.twid.client.b(map).toString());
            } else {
                TwidBrowserClient.this.a(this.f99a, str, str2, "");
            }
        }
    }

    public class m implements TwidCrypto.ResultHandler {
        @Override // com.twca.twid.client.TwidCrypto.ResultHandler, com.twca.android.task.b
        public final void onResult(String str, String str2, Map<String, String> map) {
            TwidBrowserClient.u.info("OpenBrowser result: [{}]{}", str, str2);
        }
    }

    public abstract class m0 extends h.b implements DialogInterface.OnDismissListener {
        public final boolean b = false;
        public String c;

        public m0() {
        }

        public m0(int i) {
        }

        public abstract void a();

        @Override // com.twca.twid.util.h.b
        public final void a(int i, View view) {
            Context context;
            int i2;
            com.twca.twid.util.j.a(TwidBrowserClient.this.i, view);
            if (i != -1) {
                a();
                return;
            }
            if (a(view)) {
                String strTrim = ((EditText) view.findViewById(R.id.dialog_edit_pw)).getText().toString().trim();
                if ("".equals(strTrim)) {
                    if (this.b) {
                        context = TwidBrowserClient.this.i;
                        i2 = R.string.twid_invalid_pwd_set_key_pwd_empty;
                    } else {
                        context = TwidBrowserClient.this.i;
                        i2 = R.string.twid_invalid_pwd_verify_key_pwd_empty;
                    }
                    String string = context.getString(i2);
                    TwidBrowserClient twidBrowserClient = TwidBrowserClient.this;
                    HashSet hashSet = twidBrowserClient.l;
                    Context context2 = twidBrowserClient.i;
                    int i3 = com.twca.twid.util.h.f199a;
                    hashSet.add(com.twca.twid.util.h.a(context2, context2.getString(R.string.twid_alert_title_warn), string, this));
                    return;
                }
                if (this.b) {
                    if (strTrim.length() < TwidBrowserClient.this.c.e()) {
                        TwidBrowserClient twidBrowserClient2 = TwidBrowserClient.this;
                        HashSet hashSet2 = twidBrowserClient2.l;
                        Context context3 = twidBrowserClient2.i;
                        String string2 = context3.getString(R.string.twid_invalid_pwd_set_key_pwd_length, Integer.valueOf(twidBrowserClient2.c.e()));
                        int i4 = com.twca.twid.util.h.f199a;
                        hashSet2.add(com.twca.twid.util.h.a(context3, context3.getString(R.string.twid_alert_title_warn), string2, this));
                        return;
                    }
                    String strTrim2 = ((EditText) view.findViewById(R.id.dialog_edit_confirmpw)).getText().toString().trim();
                    if ("".equals(strTrim2)) {
                        TwidBrowserClient twidBrowserClient3 = TwidBrowserClient.this;
                        HashSet hashSet3 = twidBrowserClient3.l;
                        Context context4 = twidBrowserClient3.i;
                        String string3 = context4.getString(R.string.twid_invalid_pwd_set_confirmpw_empty);
                        int i5 = com.twca.twid.util.h.f199a;
                        hashSet3.add(com.twca.twid.util.h.a(context4, context4.getString(R.string.twid_alert_title_warn), string3, this));
                        return;
                    }
                    if (!strTrim2.equals(strTrim)) {
                        TwidBrowserClient twidBrowserClient4 = TwidBrowserClient.this;
                        HashSet hashSet4 = twidBrowserClient4.l;
                        Context context5 = twidBrowserClient4.i;
                        String string4 = context5.getString(R.string.twid_invalid_pwd_set_confirmpw_notmatch);
                        int i6 = com.twca.twid.util.h.f199a;
                        hashSet4.add(com.twca.twid.util.h.a(context5, context5.getString(R.string.twid_alert_title_warn), string4, this));
                        return;
                    }
                }
                this.c = strTrim;
                b();
            }
        }

        public boolean a(View view) {
            return true;
        }

        public abstract void b();

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            TwidBrowserClient.this.l.remove(dialogInterface);
            b();
        }
    }

    public class n extends TwidCrypto.b0 {
        public final /* synthetic */ String e;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                Context context = TwidBrowserClient.this.i;
                String strB = com.twca.twid.client.e0.INVALID_PARAM.b();
                int i = com.twca.twid.util.h.f199a;
                com.twca.twid.util.h.a(context, context.getString(R.string.twid_alert_title_warn), strB, null);
            }
        }

        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                com.twca.twid.client.a.a().getClass();
                n nVar = n.this;
                TwidBrowserClient.a(TwidBrowserClient.this, Uri.parse(nVar.e), (String) null, false);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(TwidCrypto twidCrypto, m mVar, String str) {
            super(twidCrypto, mVar);
            this.e = str;
        }

        @Override // com.twca.android.task.a
        public final void b() {
            Logger logger = TwidBrowserClient.u;
            logger.info("OpenBrowser: {}", this.e);
            if (TextUtils.isEmpty(this.e)) {
                com.twca.android.util.d.a(new a());
                a((n) com.twca.twid.client.e0.INVALID_PARAM);
            } else {
                logger.info("open url");
                com.twca.android.util.d.a(new b());
                a();
            }
        }
    }

    public class o implements TwidCrypto.ResultHandler {
        @Override // com.twca.twid.client.TwidCrypto.ResultHandler, com.twca.android.task.b
        public final void onResult(String str, String str2, Map<String, String> map) {
            TwidBrowserClient.u.info("OpenBrowser result: [{}]{}", str, str2);
        }
    }

    public class p extends TwidCrypto.b0 {
        public final /* synthetic */ String e;
        public final /* synthetic */ boolean f;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                Context context = TwidBrowserClient.this.i;
                String strB = com.twca.twid.client.e0.INVALID_PARAM.b();
                int i = com.twca.twid.util.h.f199a;
                com.twca.twid.util.h.a(context, context.getString(R.string.twid_alert_title_warn), strB, null);
            }
        }

        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                com.twca.twid.client.a.a().getClass();
                p pVar = p.this;
                TwidBrowserClient.a(TwidBrowserClient.this, Uri.parse(pVar.e), (String) null, p.this.f);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(TwidCrypto twidCrypto, o oVar, String str, boolean z) {
            super(twidCrypto, oVar);
            this.e = str;
            this.f = z;
        }

        @Override // com.twca.android.task.a
        public final void b() {
            Logger logger = TwidBrowserClient.u;
            logger.info("OpenBrowser: {}", this.e);
            if (TextUtils.isEmpty(this.e)) {
                com.twca.android.util.d.a(new a());
                a((p) com.twca.twid.client.e0.INVALID_PARAM);
            } else {
                logger.info("open url");
                com.twca.android.util.d.a(new b());
                a();
            }
        }
    }

    public class q implements TwidCrypto.ResultHandler {
        @Override // com.twca.twid.client.TwidCrypto.ResultHandler, com.twca.android.task.b
        public final void onResult(String str, String str2, Map<String, String> map) {
            TwidBrowserClient.u.info("OpenBrowser2 result: [{}]{}", str, str2);
        }
    }

    public class r extends TwidCrypto.b0 {
        public final /* synthetic */ String e;
        public final /* synthetic */ String f;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                Context context = TwidBrowserClient.this.i;
                String strB = com.twca.twid.client.e0.INVALID_PARAM.b();
                int i = com.twca.twid.util.h.f199a;
                com.twca.twid.util.h.a(context, context.getString(R.string.twid_alert_title_warn), strB, null);
            }
        }

        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                com.twca.twid.client.a.a().getClass();
                r rVar = r.this;
                TwidBrowserClient.a(TwidBrowserClient.this, Uri.parse(rVar.e), Uri.parse(r.this.f));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(TwidCrypto twidCrypto, q qVar, String str, String str2) {
            super(twidCrypto, qVar);
            this.e = str;
            this.f = str2;
        }

        @Override // com.twca.android.task.a
        public final void b() {
            if (TextUtils.isEmpty(this.e) || TextUtils.isEmpty(this.f)) {
                com.twca.android.util.d.a(new a());
                a((r) com.twca.twid.client.e0.INVALID_PARAM);
            } else {
                TwidBrowserClient.u.info("open url");
                com.twca.android.util.d.a(new b());
                a();
            }
        }
    }

    public class s extends TwidCrypto.b0 {
        public final /* synthetic */ String e;
        public final /* synthetic */ String f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(TwidCrypto twidCrypto, l0 l0Var, String str, String str2) {
            super(twidCrypto, l0Var);
            this.e = str;
            this.f = str2;
        }

        @Override // com.twca.android.task.a
        public final void b() {
            com.twca.twid.data.entity.c cVarA;
            TwidBrowserClient.u.info("CheckCert: {}, {}", this.e, this.f);
            TwidBrowserClient twidBrowserClient = TwidBrowserClient.this;
            String str = this.e;
            twidBrowserClient.getClass();
            String strA = TwidBrowserClient.a(str);
            TwidBrowserClient twidBrowserClient2 = TwidBrowserClient.this;
            String str2 = this.f;
            twidBrowserClient2.getClass();
            String strA2 = TwidBrowserClient.a(str2);
            if (TextUtils.isEmpty(strA) || TextUtils.isEmpty(strA2)) {
                a((s) com.twca.twid.client.e0.INVALID_PARAM);
                return;
            }
            if (!TwidBrowserClient.this.k.b.equals(strA)) {
                a((s) com.twca.twid.client.e0.UNAUTHORIZED_WEBCOM);
                return;
            }
            com.twca.twid.cert.k kVar = TwidBrowserClient.this.d;
            com.twca.twid.data.g gVar = kVar.c;
            com.twca.twid.data.type.d[] dVarArr = {com.twca.twid.data.type.d.DELETED, com.twca.twid.data.type.d.NOCERT, com.twca.twid.data.type.d.REVOKED, com.twca.twid.data.type.d.LOCKED, com.twca.twid.data.type.d.ERASED};
            gVar.getClass();
            com.twca.twid.data.g.f.debug("getMyWebCertId: {}, {}", strA, strA2);
            Cursor cursorQuery = gVar.d.query("certs_with_app", new String[]{"_id"}, "type=1 and (cn like ? or userid=?) and comno=? and state not in " + com.twca.twid.data.g.a(Arrays.asList(dVarArr)), new String[]{strA2.concat("%"), com.twca.twid.data.g.b(strA2), strA}, null, null, "nta desc");
            ArrayList arrayList = new ArrayList();
            while (cursorQuery.moveToNext()) {
                arrayList.add(Long.valueOf(cursorQuery.getLong(0)));
            }
            cursorQuery.close();
            String strB = null;
            if (arrayList.isEmpty()) {
                cVarA = null;
            } else {
                try {
                    cVarA = kVar.c.a(((Long) arrayList.get(0)).longValue(), false);
                } catch (com.twca.twid.data.b e) {
                    com.twca.twid.cert.k.e.error("", (Throwable) e);
                    throw new AssertionError(e);
                }
            }
            if (cVarA != null) {
                if (new Date().getTime() > cVarA.r.getTime()) {
                    a((s) com.twca.twid.client.e0.CERT_NOT_FOUND);
                    return;
                }
                try {
                    strB = com.twca.android.util.b.b(com.twca.android.crypto.b.b(cVarA.z));
                } catch (com.twca.android.crypto.a e2) {
                    TwidBrowserClient.u.error("check cert error: ", (Throwable) e2);
                }
                b.C0049b c0049bB = new b.C0049b().a(cVarA.c).f(cVarA.e).e(cVarA.f).g(cVarA.g).d(cVarA.d).b(cVarA.q).a(cVarA.r).a(com.twca.android.util.b.a(cVarA.z)).c(cVarA.u).b(strB);
                c0049bB.f127a.put("errTry", String.valueOf(cVarA.A));
                c0049bB.f127a.put("errLimit", String.valueOf(Math.max(cVarA.B, 0)));
                a((s) c0049bB);
                return;
            }
            TwidBrowserClient twidBrowserClient3 = TwidBrowserClient.this;
            com.twca.twid.cert.k kVar2 = twidBrowserClient3.d;
            long j = twidBrowserClient3.k.f187a;
            kVar2.getClass();
            try {
                if (kVar2.c.a(j, strA, strA2, null, false) != null) {
                    a((s) com.twca.twid.client.e0.EXISTENT_KEY);
                    return;
                }
            } catch (com.twca.twid.data.b e3) {
                com.twca.twid.cert.k.e.info("", (Throwable) e3);
            }
            a((s) com.twca.twid.client.e0.CERT_NOT_FOUND);
        }
    }

    public class t extends TwidCrypto.b0 {
        public t(TwidCrypto twidCrypto, l0 l0Var, String str, String str2) {
            super(twidCrypto, l0Var);
        }

        @Override // com.twca.android.task.a
        public final void b() {
            com.twca.twid.client.a.a().getClass();
        }
    }

    public class u implements TwidCrypto.ResultHandler {
        @Override // com.twca.twid.client.TwidCrypto.ResultHandler, com.twca.android.task.b
        public final void onResult(String str, String str2, Map<String, String> map) {
            TwidBrowserClient.u.info("CertProcessDone result: [{}]{}", str, str2);
        }
    }

    public class v extends TwidCrypto.b0 {

        public class a implements com.twca.android.task.c<Void, Boolean> {
            public a() {
            }

            @Override // com.twca.android.task.c
            public final void a(Object obj, d.b.a aVar) {
                TwidBrowserClient twidBrowserClient = TwidBrowserClient.this;
                if (twidBrowserClient.r.onDone(twidBrowserClient, twidBrowserClient.j, true)) {
                    TwidBrowserClient.u.info("terminate client after cert process done");
                    TwidBrowserClient.this.destroy();
                }
                aVar.a(Boolean.TRUE);
            }
        }

        public v(TwidCrypto twidCrypto, u uVar) {
            super(twidCrypto, uVar);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.twca.android.task.a
        public final void b() throws InterruptedException {
            com.twca.android.task.g<R, E> gVarA = TwidBrowserClient.this.h.l.a((com.twca.android.task.d<com.twca.twid.client.e0>) null, new a(), 0);
            E e = gVarA.f48a;
            if (e != 0) {
                a((v) e);
            } else if (((Boolean) gVarA.b).booleanValue()) {
                a();
            } else {
                a((v) com.twca.twid.client.e0.ERROR);
            }
        }
    }

    public class w implements Runnable {
        public w() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            TwidBrowserClient twidBrowserClient = TwidBrowserClient.this;
            OnExitWebviewListener onExitWebviewListener = twidBrowserClient.q;
            if (onExitWebviewListener instanceof OnExitWebviewListener2) {
                ((OnExitWebviewListener2) onExitWebviewListener).onExitWebview(twidBrowserClient, twidBrowserClient.j, null);
            } else {
                onExitWebviewListener.onExitWebview(twidBrowserClient, twidBrowserClient.j);
            }
        }
    }

    public class x implements TwidCrypto.a0 {
        public x() {
        }

        @Override // com.twca.twid.client.TwidCrypto.a0
        public final com.twca.twid.client.e0 a() {
            return TwidBrowserClient.this.a();
        }
    }

    public class y implements com.twca.android.task.c<Void, Boolean> {
        public y() {
        }

        @Override // com.twca.android.task.c
        public final void a(Object obj, d.b.a aVar) {
            TwidBrowserClient.this.s.onRequestPermission("android.permission.READ_PHONE_STATE", new com.twca.twid.client.j(this, aVar));
        }
    }

    public class z implements com.twca.android.task.b<Map<String, List<Map<String, String>>>> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f111a;

        public z(String str) {
            this.f111a = str;
        }

        @Override // com.twca.android.task.b
        public final void onResult(String str, String str2, Map<String, List<Map<String, String>>> map) {
            Map<String, List<Map<String, String>>> map2 = map;
            if (map2 != null) {
                TwidBrowserClient.this.a(this.f111a, str, str2, new com.twca.twid.client.b(map2).toString());
            } else {
                TwidBrowserClient.this.a(this.f111a, str, str2, "");
            }
        }
    }

    @Inject
    public TwidBrowserClient() {
    }

    public static String a(String str) {
        if (str == null) {
            return "";
        }
        String strTrim = str.trim();
        return strTrim.equalsIgnoreCase("null") ? "" : strTrim;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean a(TwidBrowserClient twidBrowserClient) {
        boolean zBooleanValue = false;
        u.info("CertProcessDoneDefaultCall in ImportCert end, has listener: {}", Boolean.valueOf(twidBrowserClient.r != null));
        try {
            if (twidBrowserClient.r == null || twidBrowserClient.j == null) {
                return false;
            }
            zBooleanValue = ((Boolean) twidBrowserClient.h.l.a((com.twca.android.task.d<com.twca.twid.client.e0>) null, new com.twca.twid.client.i(twidBrowserClient), 0).b).booleanValue();
            return zBooleanValue;
        } catch (Exception e2) {
            u.error("onDoneChecking Exception !", (Throwable) e2);
            return zBooleanValue;
        }
    }

    public static String getDeviceName() {
        String string = Build.MANUFACTURER;
        String str = Build.MODEL;
        if (str.startsWith(string)) {
            int i2 = com.twca.twid.util.l.f203a;
            if (TextUtils.isEmpty(str)) {
                return str;
            }
            char[] charArray = str.toCharArray();
            StringBuilder sb = new StringBuilder();
            boolean z2 = true;
            for (char c2 : charArray) {
                if (z2 && Character.isLetter(c2)) {
                    sb.append(Character.toUpperCase(c2));
                    z2 = false;
                } else {
                    if (Character.isWhitespace(c2)) {
                        z2 = true;
                    }
                    sb.append(c2);
                }
            }
            return sb.toString();
        }
        if (string.equalsIgnoreCase("HTC")) {
            return "HTC ".concat(str);
        }
        StringBuilder sb2 = new StringBuilder();
        int i3 = com.twca.twid.util.l.f203a;
        if (!TextUtils.isEmpty(string)) {
            char[] charArray2 = string.toCharArray();
            StringBuilder sb3 = new StringBuilder();
            boolean z3 = true;
            for (char c3 : charArray2) {
                if (z3 && Character.isLetter(c3)) {
                    sb3.append(Character.toUpperCase(c3));
                    z3 = false;
                } else {
                    if (Character.isWhitespace(c3)) {
                        z3 = true;
                    }
                    sb3.append(c3);
                }
            }
            string = sb3.toString();
        }
        return sb2.append(string).append(" ").append(str).toString();
    }

    @JavascriptInterface
    public void CertEncryptPkcs7(String str, String str2, long j2, String str3) {
        this.m = true;
        if (TextUtils.isEmpty(str3)) {
            u.info("CertEncryptPkcs7: JS callback function is not provided");
        }
        this.h.certEncryptPkcs7(str, str2, j2, new l0(str3));
    }

    @JavascriptInterface
    public void CertProcessDone() throws InterruptedException {
        u.info("CertProcessDone, has listener: {}", Boolean.valueOf(this.r != null));
        if (this.r == null || this.j == null) {
            this.j.post(new w());
            return;
        }
        com.twca.android.task.d<com.twca.twid.client.e0> dVar = this.h.l;
        TwidCrypto twidCrypto = this.h;
        Objects.requireNonNull(twidCrypto);
        dVar.a(new v(twidCrypto, new u()));
    }

    @JavascriptInterface
    public void ChangePIN(String str, String str2, String str3, String str4, String str5, String str6) throws InterruptedException {
        this.m = true;
        if (TextUtils.isEmpty(str6)) {
            u.info("ChangePIN: JS callback function is not provided");
        }
        l0 l0Var = new l0(str6);
        com.twca.android.task.d<com.twca.twid.client.e0> dVar = this.h.l;
        TwidCrypto twidCrypto = this.h;
        Objects.requireNonNull(twidCrypto);
        dVar.a(new h(twidCrypto, l0Var, str, str2, str3, str4, str5, l0Var));
    }

    @JavascriptInterface
    public void ChangeWeb(long j2, String str, String str2) throws InterruptedException {
        Logger logger = u;
        logger.info("ChangeWeb: webSn: {}, url: {}", Long.valueOf(j2), str);
        this.m = true;
        if (TextUtils.isEmpty(str2)) {
            logger.info("ChangeWeb: JS callback function is not provided");
        }
        com.twca.android.task.d<com.twca.twid.client.e0> dVar = this.h.l;
        TwidCrypto twidCrypto = this.h;
        Objects.requireNonNull(twidCrypto);
        dVar.a(new a0(twidCrypto, new l0(str2), j2, str));
    }

    @JavascriptInterface
    public void CheckCert(String str, String str2, String str3) throws InterruptedException {
        this.m = true;
        if (TextUtils.isEmpty(str3)) {
            u.info("CheckCert: JS callback function is not provided");
        }
        com.twca.android.task.d<com.twca.twid.client.e0> dVar = this.h.l;
        TwidCrypto twidCrypto = this.h;
        Objects.requireNonNull(twidCrypto);
        dVar.a(new s(twidCrypto, new l0(str3), str, str2));
    }

    @JavascriptInterface
    public void DeleteCert(String str, String str2, String str3) throws InterruptedException {
        this.m = true;
        if (TextUtils.isEmpty(str3)) {
            u.info("DeleteCert: JS callback function is not provided");
        }
        com.twca.android.task.d<com.twca.twid.client.e0> dVar = this.h.l;
        TwidCrypto twidCrypto = this.h;
        Objects.requireNonNull(twidCrypto);
        dVar.a(new i(twidCrypto, new l0(str3), str, str2));
    }

    @JavascriptInterface
    public void ExitWebview() {
        WebView webView;
        u.info("ExitWebview, has listener: {}", Boolean.valueOf(this.q != null));
        if (this.q == null || (webView = this.j) == null) {
            return;
        }
        webView.post(new com.twca.twid.client.h(this, null));
    }

    @JavascriptInterface
    public void ExitWebview2(String str) {
        WebView webView;
        u.info("ExitWebview, has listener: {}", Boolean.valueOf(this.q != null));
        if (this.q == null || (webView = this.j) == null) {
            return;
        }
        webView.post(new com.twca.twid.client.h(this, str));
    }

    @JavascriptInterface
    public void GetData(String str) throws InterruptedException {
        Logger logger = u;
        logger.info("GetData.");
        if (TextUtils.isEmpty(str)) {
            logger.info("GetData. JS callback function is not provided");
        }
        com.twca.android.task.d<com.twca.twid.client.e0> dVar = this.h.l;
        TwidCrypto twidCrypto = this.h;
        Objects.requireNonNull(twidCrypto);
        dVar.a(new c0(twidCrypto, new l0(str)));
    }

    @JavascriptInterface
    public void GetServerAuth(String str) throws InterruptedException {
        this.m = true;
        if (TextUtils.isEmpty(str)) {
            u.info("GetServerAuth: JS callback function is not provided");
        }
        com.twca.android.task.d<com.twca.twid.client.e0> dVar = this.h.l;
        TwidCrypto twidCrypto = this.h;
        Objects.requireNonNull(twidCrypto);
        dVar.a(new k(twidCrypto, new l0(str)));
    }

    @JavascriptInterface
    public void GetVersion(String str) {
        this.m = true;
        if (TextUtils.isEmpty(str)) {
            u.info("GetVersion: JS callback function is not provided");
        }
        this.h.getVersion(new l0(str));
    }

    @JavascriptInterface
    public void Hash(String str, int i2, String str2) {
        this.m = true;
        if (TextUtils.isEmpty(str2)) {
            u.info("Hash: JS callback function is not provided");
        }
        this.h.hash(str, i2, new l0(str2));
    }

    @JavascriptInterface
    public void ImportCert(String str, String str2, String str3, String str4, String str5) throws InterruptedException {
        this.m = true;
        if (TextUtils.isEmpty(str5)) {
            u.info("ImportCert: JS callback function is not provided");
        }
        com.twca.android.task.d<com.twca.twid.client.e0> dVar = this.h.l;
        TwidCrypto twidCrypto = this.h;
        Objects.requireNonNull(twidCrypto);
        dVar.a(new e0(twidCrypto, new l0(str5), str, str2, str4, str3));
    }

    @JavascriptInterface
    public void ListCerts(String str, String str2, String str3) throws InterruptedException {
        this.m = true;
        if (TextUtils.isEmpty(str3)) {
            u.info("ListCerts: JS callback function is not provided");
        }
        com.twca.android.task.d<com.twca.twid.client.e0> dVar = this.h.l;
        TwidCrypto twidCrypto = this.h;
        Objects.requireNonNull(twidCrypto);
        dVar.a(new d0(twidCrypto, new z(str3), str, str2));
    }

    @JavascriptInterface
    public void MakeCSR(int i2, String str, String str2, String str3, int i3, String str4) throws InterruptedException {
        this.m = true;
        if (TextUtils.isEmpty(str4)) {
            u.info("MakeCSR: JS callback function is not provided");
        }
        l0 l0Var = new l0(str4);
        com.twca.android.task.d<com.twca.twid.client.e0> dVar = this.h.l;
        TwidCrypto twidCrypto = this.h;
        Objects.requireNonNull(twidCrypto);
        dVar.a(new com.twca.twid.client.o(this, twidCrypto, l0Var, i2, str, str2, str3, i3, null, l0Var));
    }

    @JavascriptInterface
    public void MakeCSREx(int i2, String str, String str2, String str3, int i3, String str4, String str5) throws InterruptedException {
        this.m = true;
        if (TextUtils.isEmpty(str5)) {
            u.info("MakeCSR: JS callback function is not provided");
        }
        l0 l0Var = new l0(str5);
        com.twca.android.task.d<com.twca.twid.client.e0> dVar = this.h.l;
        TwidCrypto twidCrypto = this.h;
        Objects.requireNonNull(twidCrypto);
        dVar.a(new com.twca.twid.client.o(this, twidCrypto, l0Var, i2, str, str2, str3, i3, str4, l0Var));
    }

    @JavascriptInterface
    public void OpenBrowser(String str) throws InterruptedException {
        u.debug("OpenBrowser backUrl: {}", str);
        com.twca.android.task.d<com.twca.twid.client.e0> dVar = this.h.l;
        TwidCrypto twidCrypto = this.h;
        Objects.requireNonNull(twidCrypto);
        dVar.a(new n(twidCrypto, new m(), str));
    }

    @JavascriptInterface
    public void OpenBrowser2(String str, String str2) throws InterruptedException {
        u.debug("OpenBrowser2 backUrlBrowser: {}, backUrlApp: {}", str, str2);
        com.twca.android.task.d<com.twca.twid.client.e0> dVar = this.h.l;
        TwidCrypto twidCrypto = this.h;
        Objects.requireNonNull(twidCrypto);
        dVar.a(new r(twidCrypto, new q(), str, str2));
    }

    @JavascriptInterface
    public void QueryDeviceID(String str, String str2, String str3) throws InterruptedException {
        this.m = true;
        if (TextUtils.isEmpty(str3)) {
            u.info("QueryDeviceID: JS callback function is not provided");
        }
        com.twca.android.task.d<com.twca.twid.client.e0> dVar = this.h.l;
        TwidCrypto twidCrypto = this.h;
        Objects.requireNonNull(twidCrypto);
        dVar.a(new j(twidCrypto, new l0(str3), str, str2));
    }

    @JavascriptInterface
    public void ResetKey(String str) throws InterruptedException {
        this.m = true;
        if (TextUtils.isEmpty(str)) {
            u.info("ResetKey: JS callback function is not provided");
        }
        l0 l0Var = new l0(str);
        com.twca.android.task.d<com.twca.twid.client.e0> dVar = this.h.l;
        TwidCrypto twidCrypto = this.h;
        Objects.requireNonNull(twidCrypto);
        dVar.a(new f0(twidCrypto, l0Var));
    }

    @JavascriptInterface
    public void SelectSignerEx(String str, String str2, String str3, String str4, String str5, long j2, long j3, String str6, String str7) throws InterruptedException {
        this.m = true;
        if (TextUtils.isEmpty(str7)) {
            u.info("SelectSignerEx: JS callback function is not provided");
        }
        l0 l0Var = new l0(str7);
        com.twca.android.task.d<com.twca.twid.client.e0> dVar = this.h.l;
        TwidCrypto twidCrypto = this.h;
        Objects.requireNonNull(twidCrypto);
        dVar.a(new g0(twidCrypto, l0Var, str6, j2, str, str5, j3, l0Var, str4));
    }

    @JavascriptInterface
    public void SetData(String str, String str2) throws InterruptedException {
        Logger logger = u;
        logger.info("SetData. data: {}", str);
        if (TextUtils.isEmpty(str2)) {
            logger.info("SetData. JS callback function is not provided");
        }
        com.twca.android.task.d<com.twca.twid.client.e0> dVar = this.h.l;
        TwidCrypto twidCrypto = this.h;
        Objects.requireNonNull(twidCrypto);
        dVar.a(new b0(twidCrypto, new l0(str2), str));
    }

    @JavascriptInterface
    public void SetErrorCode(String str, String str2, String str3) throws InterruptedException {
        WebView webView;
        Logger logger = u;
        logger.info("SetErrorCode code: {}, msg: {}, callbackFuncName: {}", str, str2, str3);
        this.m = true;
        if (TextUtils.isEmpty(str3)) {
            logger.info("SetErrorCode: JS callback function is not provided");
        }
        com.twca.twid.client.a.a().getClass();
        if (this.q != null && (webView = this.j) != null) {
            webView.post(new com.twca.twid.client.h(this, null));
        }
        if ("WebCA".equals(str3)) {
            logger.info("SetErrorCode: WebCA mode");
            com.twca.twid.client.a.a().getClass();
            return;
        }
        logger.info("SetErrorCode: general mode");
        com.twca.android.task.d<com.twca.twid.client.e0> dVar = this.h.l;
        TwidCrypto twidCrypto = this.h;
        Objects.requireNonNull(twidCrypto);
        dVar.a(new t(twidCrypto, new l0(str3), str, str2));
    }

    @JavascriptInterface
    public void SignPkcs1(String str, long j2, String str2) throws InterruptedException {
        this.m = true;
        if (TextUtils.isEmpty(str2)) {
            u.info("SignPkcs1: JS callback function is not provided");
        }
        l0 l0Var = new l0(str2);
        com.twca.android.task.d<com.twca.twid.client.e0> dVar = this.h.l;
        TwidCrypto twidCrypto = this.h;
        Objects.requireNonNull(twidCrypto);
        dVar.a(new d(j2, this, l0Var, l0Var, twidCrypto, str));
    }

    @JavascriptInterface
    public void SignPkcs1Batch(String str, long j2, String str2) throws InterruptedException {
        this.m = true;
        if (TextUtils.isEmpty(str2)) {
            u.info("SignPkcs1Batch: JS callback function is not provided");
        }
        l0 l0Var = new l0(str2);
        com.twca.android.task.d<com.twca.twid.client.e0> dVar = this.h.l;
        TwidCrypto twidCrypto = this.h;
        Objects.requireNonNull(twidCrypto);
        dVar.a(new g(j2, this, l0Var, l0Var, twidCrypto, str));
    }

    @JavascriptInterface
    public void SignPkcs1FromHash(String str, String str2) throws InterruptedException {
        this.m = true;
        if (TextUtils.isEmpty(str2)) {
            u.info("SignPkcs1FromHash: JS callback function is not provided");
        }
        l0 l0Var = new l0(str2);
        com.twca.android.task.d<com.twca.twid.client.e0> dVar = this.h.l;
        TwidCrypto twidCrypto = this.h;
        Objects.requireNonNull(twidCrypto);
        dVar.a(new e(twidCrypto, l0Var, str, l0Var));
    }

    @JavascriptInterface
    public void SignPkcs1FromHashBatch(String str, String str2) throws InterruptedException {
        this.m = true;
        if (TextUtils.isEmpty(str2)) {
            u.info("SignPkcs1FromHashBatch: JS callback function is not provided");
        }
        l0 l0Var = new l0(str2);
        com.twca.android.task.d<com.twca.twid.client.e0> dVar = this.h.l;
        TwidCrypto twidCrypto = this.h;
        Objects.requireNonNull(twidCrypto);
        dVar.a(new f(twidCrypto, l0Var, str, l0Var));
    }

    @JavascriptInterface
    public void SignPkcs7(String str, long j2, String str2) throws InterruptedException {
        this.m = true;
        if (TextUtils.isEmpty(str2)) {
            u.info("SignPkcs7: JS callback function is not provided");
        }
        l0 l0Var = new l0(str2);
        com.twca.android.task.d<com.twca.twid.client.e0> dVar = this.h.l;
        TwidCrypto twidCrypto = this.h;
        Objects.requireNonNull(twidCrypto);
        dVar.a(new a(j2, this, l0Var, l0Var, twidCrypto, str));
    }

    @JavascriptInterface
    public void SignPkcs7Batch(String str, long j2, String str2) throws InterruptedException {
        this.m = true;
        if (TextUtils.isEmpty(str2)) {
            u.info("SignPkcs7Batch: JS callback function is not provided");
        }
        l0 l0Var = new l0(str2);
        com.twca.android.task.d<com.twca.twid.client.e0> dVar = this.h.l;
        TwidCrypto twidCrypto = this.h;
        Objects.requireNonNull(twidCrypto);
        dVar.a(new b(j2, this, l0Var, l0Var, twidCrypto, str));
    }

    @JavascriptInterface
    @Deprecated
    public void SignPkcs7Utf8(String str, long j2, String str2) throws InterruptedException {
        this.m = true;
        if (TextUtils.isEmpty(str2)) {
            u.info("SignPkcs7Utf8: JS callback function is not provided");
        }
        l0 l0Var = new l0(str2);
        com.twca.android.task.d<com.twca.twid.client.e0> dVar = this.h.l;
        TwidCrypto twidCrypto = this.h;
        Objects.requireNonNull(twidCrypto);
        dVar.a(new c(j2, this, l0Var, l0Var, twidCrypto, str));
    }

    @JavascriptInterface
    public void SymDecrypt(String str, String str2, String str3, long j2, String str4) {
        this.m = true;
        if (TextUtils.isEmpty(str4)) {
            u.info("SymDecrypt: JS callback function is not provided");
        }
        this.h.symDecrypt(str, str2, str3, j2, new l0(str4));
    }

    @JavascriptInterface
    public void SymEncrypt(String str, String str2, String str3, long j2, String str4) {
        this.m = true;
        if (TextUtils.isEmpty(str4)) {
            u.info("SymEncrypt: JS callback function is not provided");
        }
        this.h.symEncrypt(str, str2, str3, j2, new l0(str4));
    }

    @JavascriptInterface
    public void VerifyServerResponse(String str, String str2) throws InterruptedException {
        this.m = true;
        if (TextUtils.isEmpty(str2)) {
            u.info("VerifyServerResponse: JS callback function is not provided");
        }
        com.twca.android.task.d<com.twca.twid.client.e0> dVar = this.h.l;
        TwidCrypto twidCrypto = this.h;
        Objects.requireNonNull(twidCrypto);
        dVar.a(new l(twidCrypto, new l0(str2), str));
    }

    public final void a(String str, String str2, String str3, String str4) {
        this.m = false;
        if (TextUtils.isEmpty(str) || this.j == null || !v.matcher(str).matches()) {
            return;
        }
        this.j.post(new com.twca.twid.client.f(this, str4, str, str2, str3));
    }

    public void attach(Context context, WebView webView) {
        Logger logger = u;
        this.c.g();
        logger.info("attach. isTWID: {}", Boolean.FALSE);
        this.i = context;
        this.j = webView;
        webView.addJavascriptInterface(this, w);
        this.j.addJavascriptInterface(this, x);
        String userAgentString = this.j.getSettings().getUserAgentString();
        if (!userAgentString.contains("TWID/")) {
            this.j.getSettings().setUserAgentString(userAgentString + " TWID/" + this.c.a());
        }
        com.twca.twid.util.m.a(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Uri b() throws InterruptedException {
        com.twca.android.task.g<R, E> gVarA = this.h.l.a((com.twca.android.task.d<com.twca.twid.client.e0>) this.j, (com.twca.android.task.c<com.twca.android.task.d<com.twca.twid.client.e0>, R>) new h0(), 0);
        if (gVarA.f48a != 0) {
            return null;
        }
        return (Uri) gVarA.b;
    }

    public void destroy() {
        detach();
        this.h.destroy();
        this.n = null;
    }

    public void detach() {
        com.twca.twid.util.m.f204a.unregister(this);
        Iterator it2 = this.l.iterator();
        while (it2.hasNext()) {
            ((DialogInterface) it2.next()).dismiss();
        }
        this.l.clear();
        WebView webView = this.j;
        if (webView != null) {
            webView.removeJavascriptInterface(w);
            this.j.removeJavascriptInterface(x);
        }
        this.j = null;
        this.i = null;
    }

    public boolean isDestroyed() {
        return this.h.isDestroyed();
    }

    public boolean isProcessing() {
        return this.m;
    }

    public void onEventMainThread(a.d dVar) {
        int i2;
        com.twca.twid.data.entity.h hVarA;
        com.twca.twid.data.entity.c cVar = this.h.j;
        if (cVar != null) {
            int i3 = cVar.h;
            int[] iArrB = com.twca.android.concurrent.b.b(2);
            int length = iArrB.length;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                if (i5 >= length) {
                    i2 = 0;
                    break;
                }
                i2 = iArrB[i5];
                if (com.twca.android.concurrent.b.a(i2) == i3) {
                    break;
                } else {
                    i5++;
                }
            }
            if (i2 == 1 && (dVar instanceof a.g)) {
                String str = this.h.j.b;
                if (str != null) {
                    ((a.g) dVar).getClass();
                    if (str.equals(null)) {
                        u.debug("reset deleted cert of type TWID, cert: {}", this.h.j);
                        this.h.j = null;
                        return;
                    }
                    return;
                }
                return;
            }
            int i6 = this.h.j.h;
            int[] iArrB2 = com.twca.android.concurrent.b.b(2);
            int length2 = iArrB2.length;
            int i7 = 0;
            while (true) {
                if (i7 >= length2) {
                    break;
                }
                int i8 = iArrB2[i7];
                if (com.twca.android.concurrent.b.a(i8) == i6) {
                    i4 = i8;
                    break;
                }
                i7++;
            }
            if (i4 == 2 && (dVar instanceof a.f) && (hVarA = this.g.a(this.h.j.f185a)) != null && (hVarA instanceof com.twca.twid.data.entity.d)) {
                a.f fVar = (a.f) dVar;
                if (((com.twca.twid.data.entity.d) hVarA).n.equals(fVar.f81a) && hVarA.e().startsWith(fVar.b)) {
                    u.debug("reset deleted cert of type Other, certInfo: {}", hVarA);
                    this.h.j = null;
                }
            }
        }
    }

    public void setCertProcessListener(CertProcessListener certProcessListener) {
        this.r = certProcessListener;
    }

    public void setChangeWebListener(OnChangeWebListener onChangeWebListener) {
        this.t = onChangeWebListener;
    }

    public void setExitWebviewListener(OnExitWebviewListener onExitWebviewListener) {
        this.q = onExitWebviewListener;
    }

    public void setRequestPermissionListener(OnRequestPermissionListener onRequestPermissionListener) {
        this.s = onRequestPermissionListener;
        if (onRequestPermissionListener != null) {
            this.h.m = new x();
        }
    }

    public void setWebInfo(com.twca.twid.data.entity.j jVar) {
        u.debug("set webinfo: {}", jVar);
        this.k = jVar;
        this.h.k = jVar;
    }

    @JavascriptInterface
    public void OpenBrowser(String str, String str2) throws InterruptedException {
        u.debug("OpenBrowser backUrl: {}, isForce: {}", str, str2);
        boolean zEquals = "Y".equals(str2);
        com.twca.android.task.d<com.twca.twid.client.e0> dVar = this.h.l;
        TwidCrypto twidCrypto = this.h;
        Objects.requireNonNull(twidCrypto);
        dVar.a(new p(twidCrypto, new o(), str, zEquals));
    }

    public class n0 implements TwidCrypto.ResultHandler, TwidCrypto.z, TwidCrypto.x {

        /* renamed from: a, reason: collision with root package name */
        public com.twca.twid.client.e0 f102a;
        public Map<String, String> b;

        public n0() {
        }

        @Override // com.twca.twid.client.TwidCrypto.x
        public final void a(com.twca.twid.data.entity.h hVar, d.b.a aVar) {
            TwidBrowserClient twidBrowserClient = TwidBrowserClient.this;
            Context context = twidBrowserClient.i;
            String string = context.getString(R.string.twid_title_dialog_cert_chooser);
            int i = R.layout.twid_dialog_custom_confirm_cert_info;
            com.twca.twid.client.l lVar = new com.twca.twid.client.l(context, aVar);
            View viewInflate = LayoutInflater.from(context).inflate(i, (ViewGroup) null);
            View viewFindViewById = viewInflate.findViewById(R.id.twid_dialog_twid_detail_info_fragment);
            viewFindViewById.setClickable(true);
            new com.twca.twid.view.c(viewFindViewById).a(hVar);
            String string2 = context.getString(R.string.twid_btn_cancel);
            String string3 = context.getString(R.string.twid_btn_confirm);
            int i2 = com.twca.twid.util.h.f199a;
            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            builder.setView(viewInflate);
            lVar.f201a = viewInflate;
            builder.setTitle(string);
            h.a aVar2 = new h.a();
            com.twca.twid.util.f fVar = new com.twca.twid.util.f(aVar2, lVar);
            builder.setPositiveButton(string3, fVar);
            builder.setNegativeButton(string2, fVar);
            AlertDialog alertDialogCreate = builder.create();
            alertDialogCreate.setOnDismissListener(new com.twca.twid.util.g(aVar2, lVar));
            alertDialogCreate.show();
            ((TextView) alertDialogCreate.findViewById(android.R.id.message)).setMovementMethod(LinkMovementMethod.getInstance());
            twidBrowserClient.l.add(alertDialogCreate);
        }

        @Override // com.twca.twid.client.TwidCrypto.x
        public final void b(com.twca.twid.data.entity.h hVar, d.b.a aVar) {
            TwidBrowserClient.this.getClass();
            TwidBrowserClient twidBrowserClient = TwidBrowserClient.this;
            Context context = twidBrowserClient.i;
            String string = context.getString(R.string.twid_title_dialog_pwd_verify_cert);
            int i = R.layout.twid_dialog_custom_pwd_verify_cert_info;
            com.twca.twid.client.k kVar = new com.twca.twid.client.k(twidBrowserClient, aVar, context, hVar);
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
            h.a aVar2 = new h.a();
            com.twca.twid.util.f fVar = new com.twca.twid.util.f(aVar2, kVar);
            builder.setPositiveButton(string3, fVar);
            builder.setNegativeButton(string2, fVar);
            AlertDialog alertDialogCreate = builder.create();
            alertDialogCreate.setOnDismissListener(new com.twca.twid.util.g(aVar2, kVar));
            alertDialogCreate.show();
            ((TextView) alertDialogCreate.findViewById(android.R.id.message)).setMovementMethod(LinkMovementMethod.getInstance());
            twidBrowserClient.l.add(alertDialogCreate);
        }

        @Override // com.twca.twid.client.TwidCrypto.ResultHandler, com.twca.android.task.b
        public final void onResult(String str, String str2, Map<String, String> map) {
            this.f102a = com.twca.twid.client.e0.a(str);
            this.b = map;
        }

        @Override // com.twca.twid.client.TwidCrypto.z
        public final void a(List list, d.b.a aVar) {
            TwidBrowserClient twidBrowserClient = TwidBrowserClient.this;
            Context context = twidBrowserClient.i;
            TwidBrowserClient.u.debug("prompt for cert selection");
            com.twca.twid.view.b bVar = new com.twca.twid.view.b(context, list);
            bVar.d = new com.twca.twid.client.m(aVar);
            bVar.show();
            twidBrowserClient.l.add(bVar);
        }

        @Override // com.twca.twid.client.TwidCrypto.x
        public final void b(d.b.a aVar) {
            TwidBrowserClient.this.getClass();
            TwidBrowserClient.u.debug("localAuthDelegate is null, callback with default false");
            aVar.a(Boolean.FALSE);
        }

        @Override // com.twca.twid.client.TwidCrypto.x
        public final void a(d.b.a aVar) {
            TwidBrowserClient.this.getClass();
            TwidBrowserClient.u.debug("localAuthDelegate is null, callback with default false");
            aVar.a(Boolean.FALSE);
        }
    }

    public static void a(TwidBrowserClient twidBrowserClient, Uri uri, String str, boolean z2) {
        Logger logger;
        String str2;
        Intent intent;
        twidBrowserClient.getClass();
        u.info("opemBrowser openUri: {}, srcApp: {}, isForce: {}", uri, str, Boolean.valueOf(z2));
        if ("line".equalsIgnoreCase(uri.getScheme())) {
            str = "jp.naver.line.android";
        }
        if ((ProxyConfig.MATCH_HTTP.equalsIgnoreCase(uri.getScheme()) || ProxyConfig.MATCH_HTTPS.equalsIgnoreCase(uri.getScheme())) && (str == null || z2)) {
            com.twca.twid.view.a aVar = new com.twca.twid.view.a(twidBrowserClient.i, com.twca.twid.client.c.f131a, R.string.twid_title_dialog_browser_chooser, R.string.twid_msg_browser_not_selected, R.layout.twid_list_item_app_selectable);
            aVar.e = new com.twca.twid.client.g(twidBrowserClient, uri);
            twidBrowserClient.l.add(aVar);
            aVar.show();
            return;
        }
        if (str != null) {
            try {
                if ("tpetest".equalsIgnoreCase(str)) {
                    intent = new Intent("android.intent.action.VIEW", Uri.parse("LedgerTaipeiTestGo://"));
                } else {
                    if (!"tpe".equalsIgnoreCase(str)) {
                        if ((str.contains("chrome") || str.contains("firefox") || str.contains("browser")) && (ProxyConfig.MATCH_HTTP.equalsIgnoreCase(uri.getScheme()) || ProxyConfig.MATCH_HTTPS.equalsIgnoreCase(uri.getScheme()))) {
                            try {
                                Intent intent2 = new Intent("android.intent.action.VIEW", uri);
                                intent2.setPackage(str);
                                intent2.addFlags(SQLiteDatabase.CREATE_IF_NECESSARY);
                                twidBrowserClient.i.startActivity(intent2);
                                return;
                            } catch (Exception unused) {
                                u.error("openBrowser error. srcApp: {}", str);
                                return;
                            }
                        }
                        try {
                            Intent intent3 = new Intent("android.intent.action.VIEW", Uri.parse(str + "://" + uri.toString()));
                            intent3.addFlags(SQLiteDatabase.CREATE_IF_NECESSARY);
                            twidBrowserClient.i.startActivity(intent3);
                            return;
                        } catch (Exception e2) {
                            e = e2;
                            logger = u;
                            logger.error("openBrowser error. srcApp: {}", str);
                            str2 = "DeployDelegate return to mobile browser error: ";
                            logger.error(str2, (Throwable) e);
                            return;
                        }
                    }
                    intent = new Intent("android.intent.action.VIEW", Uri.parse("LedgerTaipeiGo://"));
                }
                intent.addFlags(SQLiteDatabase.CREATE_IF_NECESSARY);
                twidBrowserClient.i.startActivity(intent);
            } catch (Exception e3) {
                e = e3;
                logger = u;
                str2 = "openBrowser error. tpe";
            }
        } else {
            try {
                Intent intent4 = new Intent("android.intent.action.VIEW", uri);
                intent4.addFlags(SQLiteDatabase.CREATE_IF_NECESSARY);
                twidBrowserClient.i.startActivity(intent4);
            } catch (Exception e4) {
                Logger logger2 = u;
                logger2.error("openBrowser error. urlScheme: ", uri);
                logger2.error("openBrowser error.", (Throwable) e4);
            }
        }
    }

    public static void a(TwidBrowserClient twidBrowserClient, Uri uri, Uri uri2) {
        twidBrowserClient.getClass();
        u.info("opemBrowser2 openUriBrowser: {}, openUriApp: {}, srcApp: {}", uri, uri2, null);
        try {
            Intent intent = new Intent("android.intent.action.VIEW", uri);
            intent.addFlags(SQLiteDatabase.CREATE_IF_NECESSARY);
            twidBrowserClient.i.startActivity(intent);
        } catch (Exception e2) {
            u.error("openBrowser2 error.", (Throwable) e2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final com.twca.twid.client.e0 a() throws InterruptedException {
        Context context = this.i;
        if (context != null && com.twca.twid.util.b.a(context, "android.permission.READ_PHONE_STATE") == 0) {
            return com.twca.twid.client.e0.OK;
        }
        if (this.s == null) {
            return com.twca.twid.client.e0.PHONE_PERMISSION_NOT_GRANTED;
        }
        com.twca.android.task.d<com.twca.twid.client.e0> dVar = this.h.l;
        dVar.getClass();
        if (Thread.currentThread() != dVar.f42a) {
            throw new IllegalThreadStateException("Method must be called on TwidCryptoThread");
        }
        com.twca.android.task.g<R, E> gVarA = this.h.l.a((com.twca.android.task.d<com.twca.twid.client.e0>) null, new y(), 60);
        return (gVarA.f48a == 0 && ((Boolean) gVarA.b).booleanValue()) ? com.twca.twid.client.e0.OK : com.twca.twid.client.e0.PHONE_PERMISSION_NOT_GRANTED;
    }
}
