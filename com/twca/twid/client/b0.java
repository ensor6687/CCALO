package com.twca.twid.client;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import androidx.biometric.BiometricPrompt;
import androidx.core.os.HandlerCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.twca.twid.client.TwidCrypto;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.Provider;
import java.security.PublicKey;
import java.security.Signature;
import java.util.HashMap;
import org.json.JSONException;
import org.slf4j.Logger;
import org.spongycastle.pkcs.PKCS10CertificationRequest;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class b0 extends TwidCrypto.b0 {
    public final /* synthetic */ int e;
    public final /* synthetic */ String f;
    public final /* synthetic */ String g;
    public final /* synthetic */ String h;
    public final /* synthetic */ int i;
    public final /* synthetic */ String j;
    public final /* synthetic */ Context k;
    public final /* synthetic */ Fragment l;
    public final /* synthetic */ TwidCrypto m;

    public class a extends BiometricPrompt.AuthenticationCallback {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.twca.twid.data.entity.e f128a;
        public final /* synthetic */ PublicKey b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ Signature d;

        public a(com.twca.twid.data.entity.e eVar, PublicKey publicKey, boolean z, Signature signature) {
            this.f128a = eVar;
            this.b = publicKey;
            this.c = z;
            this.d = signature;
        }

        @Override // androidx.biometric.BiometricPrompt.AuthenticationCallback
        public final void onAuthenticationError(int i, CharSequence charSequence) {
            b0 b0Var;
            e0 e0Var;
            super.onAuthenticationError(i, charSequence);
            TwidCrypto.o.info("onAuthenticationError. errorCode: {}, errString: {}", Integer.valueOf(i), charSequence);
            if (i == 13 || i == 10) {
                b0Var = b0.this;
                e0Var = e0.OPERATION_CANCELED;
            } else {
                b0Var = b0.this;
                e0Var = e0.GEN_KEY_IN_HARDWARE_ERROR;
            }
            b0Var.a((b0) e0Var);
        }

        @Override // androidx.biometric.BiometricPrompt.AuthenticationCallback
        public final void onAuthenticationFailed() {
            super.onAuthenticationFailed();
            TwidCrypto.o.info("onAuthenticationFailed.");
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:54:0x012a  */
        /* JADX WARN: Type inference failed for: r2v14, types: [byte[]] */
        /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.String] */
        @Override // androidx.biometric.BiometricPrompt.AuthenticationCallback
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void onAuthenticationSucceeded(androidx.biometric.BiometricPrompt.AuthenticationResult r7) throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 322
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.twca.twid.client.b0.a.onAuthenticationSucceeded(androidx.biometric.BiometricPrompt$AuthenticationResult):void");
        }
    }

    public class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ BiometricPrompt f129a;
        public final /* synthetic */ BiometricPrompt.PromptInfo b;
        public final /* synthetic */ Signature c;

        public b(BiometricPrompt biometricPrompt, BiometricPrompt.PromptInfo promptInfo, Signature signature) {
            this.f129a = biometricPrompt;
            this.b = promptInfo;
            this.c = signature;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.f129a.authenticate(this.b, new BiometricPrompt.CryptoObject(this.c));
            } catch (Exception e) {
                TwidCrypto.o.error("", (Throwable) e);
                b0.this.a((b0) e0.SIGN_ERROR);
            }
        }
    }

    public class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ BiometricPrompt f130a;
        public final /* synthetic */ BiometricPrompt.PromptInfo b;

        public c(BiometricPrompt biometricPrompt, BiometricPrompt.PromptInfo promptInfo) {
            this.f130a = biometricPrompt;
            this.b = promptInfo;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.f130a.authenticate(this.b);
            } catch (Exception e) {
                TwidCrypto.o.error("", (Throwable) e);
                b0.this.a((b0) e0.SIGN_ERROR);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(TwidCrypto twidCrypto, TwidCrypto.ResultHandler resultHandler, int i, String str, String str2, String str3, int i2, String str4, Context context, Fragment fragment) {
        super(twidCrypto, resultHandler);
        this.m = twidCrypto;
        this.e = i;
        this.f = str;
        this.g = str2;
        this.h = str3;
        this.i = i2;
        this.j = str4;
        this.k = context;
        this.l = fragment;
    }

    @Override // com.twca.android.task.a
    public final void b() throws com.twca.android.crypto.a {
        String strA;
        d dVarA;
        e0 e0VarA;
        Handler handlerCreateAsync;
        Runnable bVar;
        Logger logger = TwidCrypto.o;
        logger.info("MakeCSR: {}, {}, {}, {}, {}, {}", Integer.valueOf(this.e), this.f, this.g, this.h, Integer.valueOf(this.i), this.j);
        TwidCrypto twidCrypto = this.m;
        int i = this.i;
        twidCrypto.getClass();
        int i2 = i != 1 ? i != 2 ? i != 3 ? 1 : 0 : 2 : 3;
        TwidCrypto twidCrypto2 = this.m;
        String str = this.f;
        twidCrypto2.getClass();
        String strA2 = TwidCrypto.a(str);
        TwidCrypto twidCrypto3 = this.m;
        String str2 = this.g;
        twidCrypto3.getClass();
        String strA3 = TwidCrypto.a(str2);
        if (i2 != 0) {
            TwidCrypto twidCrypto4 = this.m;
            String str3 = this.h;
            twidCrypto4.getClass();
            strA = TwidCrypto.a(str3);
        } else {
            strA = null;
        }
        TwidCrypto twidCrypto5 = this.m;
        String str4 = this.j;
        twidCrypto5.getClass();
        String strA4 = TwidCrypto.a(str4);
        if (TextUtils.isEmpty(strA2) || TextUtils.isEmpty(strA3) || this.e == 0) {
            a((b0) e0.INVALID_PARAM);
            return;
        }
        if (TextUtils.isEmpty(strA4)) {
            dVarA = new d();
        } else {
            try {
                dVarA = d.a(strA4);
            } catch (JSONException e) {
                TwidCrypto.o.info("MakeCsr options parsing error", (Throwable) e);
                a((b0) e0.INVALID_PARAM);
                return;
            }
        }
        if (dVarA.f) {
            Context context = this.k;
            if (!(context instanceof FragmentActivity)) {
                a((b0) e0.INVALID_PARAM);
                return;
            } else if (!TwidCrypto.a(this.m, context, dVarA.i)) {
                a((b0) e0.BIOMETRIC_DEVICE_CHECK);
                return;
            } else if (TextUtils.isEmpty(dVarA.g)) {
                a((b0) e0.INVALID_PARAM);
                return;
            }
        } else if (this.e % 1024 != 0) {
            a((b0) e0.INVALID_KEY_BITS);
            return;
        } else if (i2 != 0 && TextUtils.isEmpty(strA)) {
            a((b0) e0.PASSWORD_INVALID);
            return;
        }
        com.twca.twid.data.entity.e eVar = new com.twca.twid.data.entity.e();
        com.twca.twid.data.entity.j jVar = this.m.k;
        eVar.f186a = jVar != null ? jVar.f187a : 1L;
        eVar.b = strA2;
        eVar.c = strA3;
        Integer num = dVarA.b;
        if (num != null) {
            eVar.j = num.intValue();
        }
        eVar.k = dVarA.c;
        this.m.c.g();
        this.m.c.g();
        int i3 = dVarA.f133a ? 2 : 0;
        eVar.l = i3;
        eVar.m = dVarA.e;
        eVar.d = i2 != 0 ? com.twca.android.concurrent.b.a(i2) : 0;
        boolean z = dVarA.f;
        eVar.n = z ? 1 : 0;
        eVar.o = dVarA.g;
        eVar.e = (z || strA == null) ? false : true;
        eVar.f = strA;
        if (z) {
            try {
                PublicKey publicKeyA = dVarA.h ? com.twca.twid.util.a.a().a(eVar.o) : com.twca.twid.util.a.a().a(eVar.o, dVarA.i);
                logger.debug("MakeCsr.GenKeyStep: ok");
                HashMap mapA = com.twca.twid.util.a.a().a(PlaybackStateCompat.ACTION_PLAY_FROM_URI, eVar.o);
                Signature signature = (Signature) mapA.get("signature");
                boolean zBooleanValue = ((Boolean) mapA.get("isUserAuthenticationRequired")).booleanValue();
                logger.debug("MakeCsr.PrepareSignature. signature: {}, isUserAuthenticationRequired: {}", Boolean.valueOf(signature != null), Boolean.valueOf(zBooleanValue));
                a aVar = new a(eVar, publicKeyA, zBooleanValue, signature);
                BiometricPrompt biometricPrompt = this.l != null ? new BiometricPrompt(this.l, aVar) : new BiometricPrompt((FragmentActivity) this.k, aVar);
                if (zBooleanValue) {
                    BiometricPrompt.PromptInfo promptInfoBuild = new BiometricPrompt.PromptInfo.Builder().setTitle("確認您的身分以進行憑證申請").setNegativeButtonText("取消").setAllowedAuthenticators(15).build();
                    handlerCreateAsync = HandlerCompat.createAsync(Looper.getMainLooper());
                    bVar = new b(biometricPrompt, promptInfoBuild, signature);
                } else {
                    BiometricPrompt.PromptInfo promptInfoBuild2 = new BiometricPrompt.PromptInfo.Builder().setTitle("確認您的身分以進行憑證申請").setAllowedAuthenticators(32768).build();
                    handlerCreateAsync = HandlerCompat.createAsync(Looper.getMainLooper());
                    bVar = new c(biometricPrompt, promptInfoBuild2);
                }
                handlerCreateAsync.post(bVar);
                return;
            } catch (com.twca.android.crypto.a | IllegalArgumentException e2) {
                TwidCrypto.o.error("MakeCsr.GenKeyStep error: ", e2);
                if (!(e2 instanceof com.twca.android.crypto.a) || (e0VarA = e0.a(e2.getMessage())) == null) {
                    a((b0) e0.GEN_KEY_IN_HARDWARE_ERROR);
                    return;
                } else {
                    a((b0) e0VarA);
                    return;
                }
            }
        }
        try {
            String strA5 = strA != null ? i3 > 0 ? this.m.h.a(strA, i3) : this.m.h.a(strA) : i3 > 0 ? this.m.h.a(i3) : this.m.h.b();
            eVar.p = strA5;
            int i4 = this.e;
            String str5 = dVarA.d;
            if (str5 == null) {
                str5 = eVar.c;
            }
            com.twca.twid.crypto.i iVarA = com.twca.twid.crypto.f.a(i4, str5, strA5);
            try {
                PKCS10CertificationRequest pKCS10CertificationRequest = new PKCS10CertificationRequest(com.twca.android.util.b.a(iVarA.f169a));
                if (pKCS10CertificationRequest.toASN1Structure() == null) {
                    throw new com.twca.android.crypto.a("invalid csr");
                }
                try {
                    byte[] encoded = pKCS10CertificationRequest.getSubjectPublicKeyInfo().getEncoded("DER");
                    Provider provider = com.twca.android.crypto.b.f40a;
                    try {
                        eVar.g = com.twca.android.util.b.a(MessageDigest.getInstance("SHA256").digest(encoded));
                        eVar.h = iVarA.b;
                        String str6 = iVarA.f169a;
                        logger.debug("MakeCsr.GenKeyStep: ok");
                        logger.info("csr: {}", str6);
                        if (str6 == null) {
                            throw new com.twca.android.crypto.a("make csr fail.");
                        }
                        try {
                            this.m.i.b(eVar);
                            logger.debug("MakeCsr.StoreKeyStep: ok");
                            HashMap map = new HashMap();
                            map.put("csr", str6);
                            TwidCrypto.this.l.a((com.twca.android.task.b<e0>) this.f41a, (com.twca.android.task.b<V>) e0.OK, (e0) map);
                        } catch (com.twca.twid.data.b e3) {
                            TwidCrypto.o.error("MakeCsr.StoreKeyStep error: ", (Throwable) e3);
                            a((b0) e0.STORE_KEY_ERROR);
                        }
                    } catch (Exception e4) {
                        throw new com.twca.android.crypto.a("doSha256 error", e4);
                    }
                } catch (IOException e5) {
                    throw new com.twca.android.crypto.a(e5);
                }
            } catch (IOException e6) {
                throw new com.twca.android.crypto.a(e6);
            }
        } catch (com.twca.android.crypto.a e7) {
            e = e7;
            TwidCrypto.o.error("MakeCsr.GenKeyStep error: ", e);
            a((b0) e0.GEN_KEY_ERROR);
        } catch (IllegalArgumentException e8) {
            e = e8;
            TwidCrypto.o.error("MakeCsr.GenKeyStep error: ", e);
            a((b0) e0.GEN_KEY_ERROR);
        } catch (SecurityException e9) {
            TwidCrypto.o.error("MakeCsr.GenKeyStep error: ", (Throwable) e9);
            a((b0) e0.PHONE_PERMISSION_NOT_GRANTED);
        }
    }
}
