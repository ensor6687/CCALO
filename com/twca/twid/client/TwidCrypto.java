package com.twca.twid.client;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Looper;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.util.Pair;
import android.webkit.ValueCallback;
import androidx.biometric.BiometricManager;
import androidx.biometric.BiometricPrompt;
import androidx.core.os.HandlerCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.twca.android.task.d;
import com.twca.twid.DataHolder;
import com.twca.twid.cert.b;
import com.twca.twid.client.b;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStoreException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.inject.Inject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.spongycastle.asn1.ASN1Primitive;
import org.spongycastle.asn1.x509.SubjectPublicKeyInfo;
import org.spongycastle.cms.CMSAlgorithm;
import org.spongycastle.cms.CMSEnvelopedDataGenerator;
import org.spongycastle.cms.CMSException;
import org.spongycastle.cms.CMSProcessableByteArray;
import org.spongycastle.cms.jcajce.JceCMSContentEncryptorBuilder;
import org.spongycastle.cms.jcajce.JceKeyTransRecipientInfoGenerator;
import org.spongycastle.operator.OutputEncryptor;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class TwidCrypto {
    public static final Logger o = LoggerFactory.getLogger((Class<?>) TwidCrypto.class);

    /* renamed from: a, reason: collision with root package name */
    @Inject
    public com.twca.twid.client.e f112a;

    @Inject
    public i0 b;

    @Inject
    public com.twca.twid.config.g c;

    @Inject
    public com.twca.twid.cert.k d;

    @Inject
    public j0 e;

    @Inject
    public com.twca.twid.cert.b f;

    @Inject
    public f0 g;

    @Inject
    public com.twca.twid.crypto.r h;
    public final com.twca.twid.data.g i;
    public com.twca.twid.data.entity.c j;
    public com.twca.twid.data.entity.j k;
    public final com.twca.android.task.d<e0> l;
    public a0 m;
    public OnRequestPermissionListener n;

    public interface OnRequestPermissionListener {
        void onRequestPermission(String str, ValueCallback<Boolean> valueCallback);
    }

    public interface ResultHandler extends com.twca.android.task.b<Map<String, String>> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.twca.android.task.b
        void onResult(String str, String str2, Map<String, String> map);
    }

    public class a extends b0 {
        public final /* synthetic */ String e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ResultHandler resultHandler, String str) {
            super(TwidCrypto.this, resultHandler);
            this.e = str;
        }

        @Override // com.twca.android.task.a
        public final void b() {
            String str;
            String str2;
            String str3;
            List listAsList;
            TwidCrypto.o.info("signPkcs1FromHash: {}", this.e);
            TwidCrypto twidCrypto = TwidCrypto.this;
            String str4 = this.e;
            twidCrypto.getClass();
            String strA = TwidCrypto.a(str4);
            if (TextUtils.isEmpty(strA)) {
                a((a) e0.INVALID_PARAM);
                return;
            }
            if (TwidCrypto.this.j == null) {
                a((a) e0.SIGNER_NOT_SELECTED);
                return;
            }
            byte[] bArrB = com.twca.android.util.b.b(strA);
            TwidCrypto twidCrypto2 = TwidCrypto.this;
            com.twca.twid.cert.k kVar = twidCrypto2.d;
            com.twca.twid.data.entity.c cVar = twidCrypto2.j;
            kVar.getClass();
            Logger logger = com.twca.twid.cert.k.e;
            if (logger.isDebugEnabled()) {
                logger.debug("signPkcs1FromHash, cert: {}", cVar);
            }
            String strB = null;
            try {
                str2 = cVar.y;
                str3 = cVar.K;
                Logger logger2 = com.twca.twid.crypto.f.f166a;
                listAsList = Arrays.asList(bArrB);
            } catch (com.twca.android.crypto.a e) {
                com.twca.twid.cert.k.e.error("signPkcs1FromHash: ", (Throwable) e);
                str = null;
            }
            if (com.twca.twid.crypto.f.e == null) {
                throw new IllegalStateException("缺少TWCA行動安控元件");
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < listAsList.size(); i++) {
                arrayList.add(com.twca.twid.crypto.f.e.a((byte[]) listAsList.get(i), str2, str3));
            }
            str = (String) arrayList.get(0);
            logger.debug("signPkcs1FromHash: signPkcs1FromHash ok");
            if (str == null) {
                a((a) e0.SIGN_ERROR);
                return;
            }
            try {
                strB = com.twca.android.util.b.b(com.twca.android.crypto.b.b(TwidCrypto.this.j.z));
            } catch (com.twca.android.crypto.a e2) {
                TwidCrypto.o.error("signPkcs1FromHash calculate cert hash error: ", (Throwable) e2);
            }
            a((a) new b.e().h(str).a(TwidCrypto.this.j.c).f(TwidCrypto.this.j.e).d(TwidCrypto.this.j.d).e(TwidCrypto.this.j.f).g(TwidCrypto.this.j.g).b(TwidCrypto.this.j.q).a(TwidCrypto.this.j.r).a(com.twca.android.util.b.a(TwidCrypto.this.j.z)).c(TwidCrypto.this.j.u).b(strB));
        }
    }

    public interface a0 {
        e0 a();
    }

    public class b extends b0 {
        public final /* synthetic */ String e;
        public final /* synthetic */ long f;
        public final /* synthetic */ FragmentActivity g;
        public final /* synthetic */ Fragment h;

        public class a extends BiometricPrompt.AuthenticationCallback {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ boolean f113a;
            public final /* synthetic */ byte[] b;
            public final /* synthetic */ Signature c;

            public a(boolean z, byte[] bArr, Signature signature) {
                this.f113a = z;
                this.b = bArr;
                this.c = signature;
            }

            @Override // androidx.biometric.BiometricPrompt.AuthenticationCallback
            public final void onAuthenticationError(int i, CharSequence charSequence) {
                b bVar;
                e0 e0Var;
                super.onAuthenticationError(i, charSequence);
                TwidCrypto.o.info("onAuthenticationError. errorCode: {}, errString: {}", Integer.valueOf(i), charSequence);
                if (i == 13 || i == 10) {
                    bVar = b.this;
                    e0Var = e0.OPERATION_CANCELED;
                } else {
                    bVar = b.this;
                    e0Var = e0.SIGN_ERROR;
                }
                bVar.a((b) e0Var);
            }

            @Override // androidx.biometric.BiometricPrompt.AuthenticationCallback
            public final void onAuthenticationFailed() {
                super.onAuthenticationFailed();
                TwidCrypto.o.info("onAuthenticationFailed.");
            }

            @Override // androidx.biometric.BiometricPrompt.AuthenticationCallback
            public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
                String strA;
                String strB;
                super.onAuthenticationSucceeded(authenticationResult);
                Logger logger = TwidCrypto.o;
                logger.info("onAuthenticationSucceeded.");
                try {
                    if (this.f113a) {
                        com.twca.twid.cert.k kVar = TwidCrypto.this.d;
                        Signature signature = authenticationResult.getCryptoObject().getSignature();
                        b bVar = b.this;
                        com.twca.twid.data.entity.c cVar = TwidCrypto.this.j;
                        byte[] bArr = this.b;
                        long j = bVar.f;
                        kVar.getClass();
                        strA = com.twca.twid.cert.k.a(signature, cVar, bArr, j);
                    } else {
                        b bVar2 = b.this;
                        TwidCrypto twidCrypto = TwidCrypto.this;
                        com.twca.twid.cert.k kVar2 = twidCrypto.d;
                        Signature signature2 = this.c;
                        com.twca.twid.data.entity.c cVar2 = twidCrypto.j;
                        byte[] bArr2 = this.b;
                        long j2 = bVar2.f;
                        kVar2.getClass();
                        strA = com.twca.twid.cert.k.a(signature2, cVar2, bArr2, j2);
                    }
                    logger.info("sig_b64: {}", strA);
                    try {
                        strB = com.twca.android.util.b.b(com.twca.android.crypto.b.b(TwidCrypto.this.j.z));
                    } catch (com.twca.android.crypto.a e) {
                        TwidCrypto.o.error("signPkcs1 calculate cert hash error: ", (Throwable) e);
                        strB = null;
                    }
                    b.this.a((b) new b.e().h(strA).a(TwidCrypto.this.j.c).f(TwidCrypto.this.j.e).d(TwidCrypto.this.j.d).e(TwidCrypto.this.j.f).g(TwidCrypto.this.j.g).b(TwidCrypto.this.j.q).a(TwidCrypto.this.j.r).a(com.twca.android.util.b.a(TwidCrypto.this.j.z)).c(TwidCrypto.this.j.u).b(strB));
                } catch (Exception e2) {
                    TwidCrypto.o.error("sign pkcs1 with hardware error: ", (Throwable) e2);
                    b.this.a((b) e0.SIGN_ERROR);
                }
            }
        }

        /* renamed from: com.twca.twid.client.TwidCrypto$b$b, reason: collision with other inner class name */
        public class RunnableC0048b implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ BiometricPrompt f114a;
            public final /* synthetic */ BiometricPrompt.PromptInfo b;
            public final /* synthetic */ Signature c;

            public RunnableC0048b(BiometricPrompt biometricPrompt, BiometricPrompt.PromptInfo promptInfo, Signature signature) {
                this.f114a = biometricPrompt;
                this.b = promptInfo;
                this.c = signature;
            }

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    this.f114a.authenticate(this.b, new BiometricPrompt.CryptoObject(this.c));
                } catch (Exception e) {
                    TwidCrypto.o.error("", (Throwable) e);
                    b.this.a((b) e0.SIGN_ERROR);
                }
            }
        }

        public class c implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ BiometricPrompt f115a;
            public final /* synthetic */ BiometricPrompt.PromptInfo b;

            public c(BiometricPrompt biometricPrompt, BiometricPrompt.PromptInfo promptInfo) {
                this.f115a = biometricPrompt;
                this.b = promptInfo;
            }

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    this.f115a.authenticate(this.b);
                } catch (Exception e) {
                    TwidCrypto.o.error("", (Throwable) e);
                    b.this.a((b) e0.SIGN_ERROR);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ResultHandler resultHandler, String str, long j, FragmentActivity fragmentActivity, Fragment fragment) {
            super(TwidCrypto.this, resultHandler);
            this.e = str;
            this.f = j;
            this.g = fragmentActivity;
            this.h = fragment;
        }

        @Override // com.twca.android.task.a
        public final void b() throws UnsupportedEncodingException {
            byte[] bArrC;
            String strA;
            TwidCrypto.o.info("signPkcs7: {}", this.e);
            TwidCrypto twidCrypto = TwidCrypto.this;
            String str = this.e;
            twidCrypto.getClass();
            String strA2 = TwidCrypto.a(str);
            if (TextUtils.isEmpty(strA2)) {
                a((b) e0.INVALID_PARAM);
                return;
            }
            if (TwidCrypto.this.j == null) {
                a((b) e0.SIGNER_NOT_SELECTED);
                return;
            }
            long j = this.f;
            if ((j & 1) == 1) {
                bArrC = com.twca.android.util.b.d(strA2);
            } else if ((j & 2) == 2) {
                char[] cArr = com.twca.android.util.b.f50a;
                try {
                    bArrC = strA2.getBytes("BIG5");
                } catch (UnsupportedEncodingException e) {
                    throw new AssertionError(e);
                }
            } else {
                bArrC = com.twca.android.util.b.c(strA2);
            }
            TwidCrypto twidCrypto2 = TwidCrypto.this;
            com.twca.twid.data.entity.c cVar = twidCrypto2.j;
            if (cVar.I == 1) {
                try {
                    if (this.g == null) {
                        a((b) e0.INVALID_PARAM);
                        return;
                    }
                    HashMap mapA = com.twca.twid.util.a.a().a(this.f, TwidCrypto.this.j.J);
                    Signature signature = (Signature) mapA.get("signature");
                    boolean zBooleanValue = ((Boolean) mapA.get("isUserAuthenticationRequired")).booleanValue();
                    if (!TwidCrypto.a(TwidCrypto.this, this.g, zBooleanValue)) {
                        a((b) e0.BIOMETRIC_DEVICE_CHECK);
                        return;
                    }
                    a aVar = new a(zBooleanValue, bArrC, signature);
                    BiometricPrompt biometricPrompt = this.h != null ? new BiometricPrompt(this.h, aVar) : new BiometricPrompt(this.g, aVar);
                    if (zBooleanValue) {
                        HandlerCompat.createAsync(Looper.getMainLooper()).post(new RunnableC0048b(biometricPrompt, new BiometricPrompt.PromptInfo.Builder().setTitle("確認您的身分以進行憑證作業").setNegativeButtonText("取消").setAllowedAuthenticators(15).build(), signature));
                        return;
                    } else {
                        HandlerCompat.createAsync(Looper.getMainLooper()).post(new c(biometricPrompt, new BiometricPrompt.PromptInfo.Builder().setTitle("確認您的身分以進行憑證作業").setAllowedAuthenticators(32768).build()));
                        return;
                    }
                } catch (com.twca.android.crypto.a | IllegalArgumentException e2) {
                    TwidCrypto.o.error("MakeCsr.GenKeyStep error: ", e2);
                    if (e2 instanceof com.twca.android.crypto.a) {
                        a((b) e0.a(e2.getMessage()));
                        return;
                    } else {
                        a((b) e0.SIGN_ERROR);
                        return;
                    }
                }
            }
            com.twca.twid.cert.k kVar = twidCrypto2.d;
            long j2 = this.f;
            kVar.getClass();
            Logger logger = com.twca.twid.cert.k.e;
            if (logger.isDebugEnabled()) {
                logger.debug("signPkcs7, cert: {}, flags: {}", cVar, Long.toHexString(j2));
            }
            com.twca.twid.crypto.a aVar2 = new com.twca.twid.crypto.a();
            if ((j2 & 1024) == 1024) {
                aVar2.f161a = true;
            }
            if ((j2 & PlaybackStateCompat.ACTION_PLAY_FROM_URI) == PlaybackStateCompat.ACTION_PLAY_FROM_URI) {
                aVar2.b = 1;
            } else {
                aVar2.b = 0;
            }
            String strB = null;
            try {
                String str2 = cVar.y;
                String str3 = cVar.K;
                byte[] bArr = cVar.z;
                Logger logger2 = com.twca.twid.crypto.f.f166a;
                byte[] bArr2 = (byte[]) com.twca.twid.crypto.f.a(str2, str3, bArr, Arrays.asList(bArrC), aVar2).get(0);
                logger.debug("signPkcs7: signPkcs7 ok");
                strA = com.twca.android.util.b.a(bArr2);
            } catch (com.twca.android.crypto.a e3) {
                com.twca.twid.cert.k.e.error("signPkcs7: ", (Throwable) e3);
                strA = null;
            }
            if (strA == null) {
                a((b) e0.SIGN_ERROR);
                return;
            }
            try {
                strB = com.twca.android.util.b.b(com.twca.android.crypto.b.b(TwidCrypto.this.j.z));
            } catch (com.twca.android.crypto.a e4) {
                TwidCrypto.o.error("signPkcs7 calculate cert hash error: ", (Throwable) e4);
            }
            a((b) new b.e().h(strA).a(TwidCrypto.this.j.c).f(TwidCrypto.this.j.e).d(TwidCrypto.this.j.d).e(TwidCrypto.this.j.f).g(TwidCrypto.this.j.g).b(TwidCrypto.this.j.q).a(TwidCrypto.this.j.r).a(com.twca.android.util.b.a(TwidCrypto.this.j.z)).c(TwidCrypto.this.j.u).b(strB));
        }
    }

    public abstract class b0 extends w<String> {
        public b0(TwidCrypto twidCrypto, ResultHandler resultHandler) {
            super(resultHandler);
        }
    }

    public class c extends b0 {
        public final /* synthetic */ long e;
        public final /* synthetic */ List f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ResultHandler resultHandler, long j, List list) {
            super(TwidCrypto.this, resultHandler);
            this.e = j;
            this.f = list;
        }

        @Override // com.twca.android.task.a
        public final void b() throws BadPaddingException, NoSuchPaddingException, InterruptedException, IllegalBlockSizeException, NoSuchAlgorithmException, SignatureException, InvalidKeyException, InvalidAlgorithmParameterException {
            ArrayList arrayList;
            TwidCrypto.o.info("signPkcs1Batch({}): {}", Long.valueOf(this.e), this.f);
            List list = this.f;
            if (list == null || list.isEmpty()) {
                a((c) e0.INVALID_PARAM);
                return;
            }
            Iterator it2 = this.f.iterator();
            while (it2.hasNext()) {
                if (TextUtils.isEmpty((String) it2.next())) {
                    a((c) e0.INVALID_PARAM);
                    return;
                }
            }
            if (TwidCrypto.this.j == null) {
                a((c) e0.SIGNER_NOT_SELECTED);
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            for (String str : this.f) {
                long j = this.e;
                if ((j & 1) == 1) {
                    arrayList2.add(com.twca.android.util.b.d(str));
                } else if ((j & 2) == 2) {
                    char[] cArr = com.twca.android.util.b.f50a;
                    try {
                        arrayList2.add(str.getBytes("BIG5"));
                    } catch (UnsupportedEncodingException e) {
                        throw new AssertionError(e);
                    }
                } else {
                    arrayList2.add(com.twca.android.util.b.c(str));
                }
            }
            TwidCrypto twidCrypto = TwidCrypto.this;
            com.twca.twid.cert.k kVar = twidCrypto.d;
            com.twca.twid.data.entity.c cVar = twidCrypto.j;
            long j2 = this.e;
            kVar.getClass();
            Logger logger = com.twca.twid.cert.k.e;
            if (logger.isDebugEnabled()) {
                logger.debug("signPkcs1Batch, cert: {}, flags: {}", cVar, Long.toHexString(j2));
            }
            boolean z = (j2 & 1024) == 1024;
            boolean z2 = !((j2 & 256) == 256);
            com.twca.twid.crypto.a aVar = new com.twca.twid.crypto.a();
            if ((j2 & PlaybackStateCompat.ACTION_PLAY_FROM_URI) == PlaybackStateCompat.ACTION_PLAY_FROM_URI) {
                aVar.b = 1;
            } else {
                aVar.b = 0;
            }
            String strB = null;
            try {
                ArrayList arrayListA = com.twca.twid.crypto.f.a(cVar.y, cVar.K, arrayList2, aVar);
                logger.debug("signPkcs1Batch ok");
                arrayList = new ArrayList();
                Iterator it3 = arrayListA.iterator();
                while (it3.hasNext()) {
                    byte[] bArrReverse = (byte[]) it3.next();
                    if (z || z2) {
                        if (z) {
                            bArrReverse = org.spongycastle.util.Arrays.reverse(bArrReverse);
                        }
                        arrayList.add(z2 ? com.twca.android.util.b.b(bArrReverse) : com.twca.android.util.b.a(bArrReverse));
                    } else {
                        arrayList.add(com.twca.android.util.b.a(bArrReverse));
                    }
                }
            } catch (com.twca.android.crypto.a e2) {
                com.twca.twid.cert.k.e.error("signPkcs1Batch error: ", (Throwable) e2);
                arrayList = null;
            }
            if (arrayList == null || arrayList.size() != arrayList2.size()) {
                a((c) e0.SIGN_ERROR);
                return;
            }
            String strA = com.twca.twid.util.l.a(arrayList);
            try {
                strB = com.twca.android.util.b.b(com.twca.android.crypto.b.b(TwidCrypto.this.j.z));
            } catch (com.twca.android.crypto.a e3) {
                TwidCrypto.o.error("signPkcs7 calculate cert hash error: ", (Throwable) e3);
            }
            a((c) new b.e().h(strA).a(TwidCrypto.this.j.c).f(TwidCrypto.this.j.e).d(TwidCrypto.this.j.d).e(TwidCrypto.this.j.f).g(TwidCrypto.this.j.g).b(TwidCrypto.this.j.q).a(TwidCrypto.this.j.r).a(com.twca.android.util.b.a(TwidCrypto.this.j.z)).c(TwidCrypto.this.j.u).b(strB));
        }
    }

    public static class c0<T> extends com.twca.android.task.g<T, e0> {
        public c0(e0 e0Var) {
            super(e0Var);
        }

        public c0(T t) {
            super(t);
        }
    }

    public class d extends b0 {
        public final /* synthetic */ List e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(ResultHandler resultHandler, List list) {
            super(TwidCrypto.this, resultHandler);
            this.e = list;
        }

        @Override // com.twca.android.task.a
        public final void b() {
            ArrayList arrayList;
            String str;
            String str2;
            TwidCrypto.o.info("signPkcs1FromHashBatch: {}", this.e);
            List list = this.e;
            if (list == null || list.isEmpty()) {
                a((d) e0.INVALID_PARAM);
                return;
            }
            Iterator it2 = this.e.iterator();
            while (it2.hasNext()) {
                if (TextUtils.isEmpty((String) it2.next())) {
                    a((d) e0.INVALID_PARAM);
                    return;
                }
            }
            if (TwidCrypto.this.j == null) {
                a((d) e0.SIGNER_NOT_SELECTED);
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < this.e.size(); i++) {
                arrayList2.add(i, com.twca.android.util.b.b((String) this.e.get(i)));
            }
            TwidCrypto twidCrypto = TwidCrypto.this;
            com.twca.twid.cert.k kVar = twidCrypto.d;
            com.twca.twid.data.entity.c cVar = twidCrypto.j;
            kVar.getClass();
            Logger logger = com.twca.twid.cert.k.e;
            if (logger.isDebugEnabled()) {
                logger.debug("signPkcs1FromHashBatch, cert: {}", cVar);
            }
            String strB = null;
            try {
                str = cVar.y;
                str2 = cVar.K;
            } catch (com.twca.android.crypto.a e) {
                com.twca.twid.cert.k.e.error("signPkcs1FromHashBatch: ", (Throwable) e);
                arrayList = null;
            }
            if (com.twca.twid.crypto.f.e == null) {
                throw new IllegalStateException("缺少TWCA行動安控元件");
            }
            arrayList = new ArrayList();
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                arrayList.add(com.twca.twid.crypto.f.e.a((byte[]) arrayList2.get(i2), str, str2));
            }
            logger.debug("signPkcs1FromHashBatch: signPkcs1FromHashBatch ok");
            if (arrayList == null) {
                a((d) e0.SIGN_ERROR);
                return;
            }
            String strA = com.twca.twid.util.l.a(arrayList);
            try {
                strB = com.twca.android.util.b.b(com.twca.android.crypto.b.b(TwidCrypto.this.j.z));
            } catch (com.twca.android.crypto.a e2) {
                TwidCrypto.o.error("signPkcs1FromHash calculate cert hash error: ", (Throwable) e2);
            }
            a((d) new b.e().h(strA).a(TwidCrypto.this.j.c).f(TwidCrypto.this.j.e).d(TwidCrypto.this.j.d).e(TwidCrypto.this.j.f).g(TwidCrypto.this.j.g).b(TwidCrypto.this.j.q).a(TwidCrypto.this.j.r).a(com.twca.android.util.b.a(TwidCrypto.this.j.z)).c(TwidCrypto.this.j.u).b(strB));
        }
    }

    public static class d0 extends com.twca.android.task.h<Map<String, String>> implements ResultHandler {
        public d0(ResultHandler resultHandler) {
            super(resultHandler);
        }

        public void onResult(String str, String str2, Map map) {
            this.f49a.onResult(str, str2, map);
        }
    }

    public class e extends b0 {
        public final /* synthetic */ long e;
        public final /* synthetic */ List f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(ResultHandler resultHandler, long j, List list) {
            super(TwidCrypto.this, resultHandler);
            this.e = j;
            this.f = list;
        }

        @Override // com.twca.android.task.a
        public final void b() throws BadPaddingException, NoSuchPaddingException, InterruptedException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
            ArrayList arrayList;
            TwidCrypto.o.info("signPkcs7Batch({}): {}", Long.valueOf(this.e), this.f);
            List list = this.f;
            if (list == null || list.isEmpty()) {
                a((e) e0.INVALID_PARAM);
                return;
            }
            Iterator it2 = this.f.iterator();
            while (it2.hasNext()) {
                if (TextUtils.isEmpty((String) it2.next())) {
                    a((e) e0.INVALID_PARAM);
                    return;
                }
            }
            if (TwidCrypto.this.j == null) {
                a((e) e0.SIGNER_NOT_SELECTED);
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            for (String str : this.f) {
                long j = this.e;
                if ((j & 1) == 1) {
                    arrayList2.add(com.twca.android.util.b.d(str));
                } else if ((j & 2) == 2) {
                    char[] cArr = com.twca.android.util.b.f50a;
                    try {
                        arrayList2.add(str.getBytes("BIG5"));
                    } catch (UnsupportedEncodingException e) {
                        throw new AssertionError(e);
                    }
                } else {
                    arrayList2.add(com.twca.android.util.b.c(str));
                }
            }
            TwidCrypto twidCrypto = TwidCrypto.this;
            com.twca.twid.cert.k kVar = twidCrypto.d;
            com.twca.twid.data.entity.c cVar = twidCrypto.j;
            long j2 = this.e;
            kVar.getClass();
            Logger logger = com.twca.twid.cert.k.e;
            if (logger.isDebugEnabled()) {
                logger.debug("signPkcs7Batch, cert: {}, flags: {}", cVar, Long.toHexString(j2));
            }
            com.twca.twid.crypto.a aVar = new com.twca.twid.crypto.a();
            if ((j2 & 1024) == 1024) {
                aVar.f161a = true;
            }
            if ((j2 & PlaybackStateCompat.ACTION_PLAY_FROM_URI) == PlaybackStateCompat.ACTION_PLAY_FROM_URI) {
                aVar.b = 1;
            } else {
                aVar.b = 0;
            }
            String strB = null;
            try {
                ArrayList arrayListA = com.twca.twid.crypto.f.a(cVar.y, cVar.K, cVar.z, arrayList2, aVar);
                logger.debug("signPkcs7Batch ok");
                arrayList = new ArrayList();
                Iterator it3 = arrayListA.iterator();
                while (it3.hasNext()) {
                    arrayList.add(com.twca.android.util.b.a((byte[]) it3.next()));
                }
            } catch (com.twca.android.crypto.a e2) {
                com.twca.twid.cert.k.e.error("signPkcs7Batch error: ", (Throwable) e2);
                arrayList = null;
            }
            if (arrayList == null || arrayList.size() != arrayList2.size()) {
                a((e) e0.SIGN_ERROR);
                return;
            }
            String strA = com.twca.twid.util.l.a(arrayList);
            try {
                strB = com.twca.android.util.b.b(com.twca.android.crypto.b.b(TwidCrypto.this.j.z));
            } catch (com.twca.android.crypto.a e3) {
                TwidCrypto.o.error("signPkcs7 calculate cert hash error: ", (Throwable) e3);
            }
            a((e) new b.e().h(strA).a(TwidCrypto.this.j.c).f(TwidCrypto.this.j.e).d(TwidCrypto.this.j.d).e(TwidCrypto.this.j.f).g(TwidCrypto.this.j.g).b(TwidCrypto.this.j.q).a(TwidCrypto.this.j.r).a(com.twca.android.util.b.a(TwidCrypto.this.j.z)).c(TwidCrypto.this.j.u).b(strB));
        }
    }

    public class f extends b0 {
        public f(ResultHandler resultHandler) {
            super(TwidCrypto.this, resultHandler);
        }

        @Override // com.twca.android.task.a
        public final void b() {
            TwidCrypto.o.info("resetKey");
            TwidCrypto.this.j = null;
            a();
        }
    }

    public class h extends b0 {
        public final /* synthetic */ String e;
        public final /* synthetic */ String f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(ResultHandler resultHandler, String str, String str2) {
            super(TwidCrypto.this, resultHandler);
            this.e = str;
            this.f = str2;
        }

        @Override // com.twca.android.task.a
        public final void b() throws com.twca.android.crypto.a, KeyStoreException {
            TwidCrypto.o.info("deleteCert. webCom: {}, uid: {}", this.e, this.f);
            TwidCrypto twidCrypto = TwidCrypto.this;
            String str = this.e;
            twidCrypto.getClass();
            String strA = TwidCrypto.a(str);
            TwidCrypto twidCrypto2 = TwidCrypto.this;
            String str2 = this.f;
            twidCrypto2.getClass();
            String strA2 = TwidCrypto.a(str2);
            TwidCrypto.this.j = null;
            if (TextUtils.isEmpty(strA) || TextUtils.isEmpty(strA2)) {
                a((h) e0.INVALID_PARAM);
                return;
            }
            ArrayList arrayListC = TwidCrypto.this.d.c(this.e, this.f);
            if (arrayListC.size() <= 0) {
                TwidCrypto.this.d.b(strA, strA2);
                a((h) e0.CERT_NOT_FOUND);
                return;
            }
            if (TwidCrypto.this.d.b(strA, strA2)) {
                Iterator it2 = arrayListC.iterator();
                while (it2.hasNext()) {
                    com.twca.twid.data.entity.c cVar = (com.twca.twid.data.entity.c) it2.next();
                    if (cVar.I == 1) {
                        com.twca.twid.util.a aVarA = com.twca.twid.util.a.a();
                        String str3 = cVar.J;
                        aVarA.getClass();
                        try {
                            Logger logger = com.twca.twid.util.a.b;
                            logger.info("do deleteCertKey[{}].", str3);
                            if (!com.twca.twid.util.a.b(str3)) {
                                logger.info("key label invalid");
                                e0 e0Var = e0.OK;
                                throw new com.twca.android.crypto.a(String.valueOf(5005));
                            }
                            if (aVarA.f194a.containsAlias(str3)) {
                                aVarA.f194a.deleteEntry(str3);
                            }
                        } catch (Exception e) {
                            com.twca.twid.util.a.b.error("", (Throwable) e);
                        }
                    }
                }
            }
            a();
        }
    }

    public class i extends b0 {
        public final /* synthetic */ String e;
        public final /* synthetic */ String f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(ResultHandler resultHandler, String str, String str2) {
            super(TwidCrypto.this, resultHandler);
            this.e = str;
            this.f = str2;
        }

        @Override // com.twca.android.task.a
        public final void b() throws com.twca.android.crypto.a {
            TwidCrypto.o.info("certEncryptPkcs7, plainText: {}, cert: {}", this.e, this.f);
            TwidCrypto twidCrypto = TwidCrypto.this;
            String str = this.e;
            twidCrypto.getClass();
            String strA = TwidCrypto.a(str);
            TwidCrypto twidCrypto2 = TwidCrypto.this;
            String str2 = this.f;
            twidCrypto2.getClass();
            String strA2 = TwidCrypto.a(str2);
            if (TextUtils.isEmpty(strA) || TextUtils.isEmpty(strA2)) {
                a((i) e0.INVALID_PARAM);
                return;
            }
            byte[] bArrC = com.twca.android.util.b.c(strA);
            Logger logger = com.twca.twid.crypto.f.f166a;
            try {
                X509Certificate x509CertificateA = com.twca.twid.crypto.f.a(com.twca.android.util.b.a(strA2));
                if (x509CertificateA == null) {
                    throw new com.twca.android.crypto.a("certificate unavailable");
                }
                CMSProcessableByteArray cMSProcessableByteArray = new CMSProcessableByteArray(bArrC);
                CMSEnvelopedDataGenerator cMSEnvelopedDataGenerator = new CMSEnvelopedDataGenerator();
                JceCMSContentEncryptorBuilder jceCMSContentEncryptorBuilder = new JceCMSContentEncryptorBuilder(CMSAlgorithm.DES_EDE3_CBC);
                com.twca.twid.crypto.g gVar = com.twca.twid.crypto.f.d;
                OutputEncryptor outputEncryptorBuild = jceCMSContentEncryptorBuilder.setProvider(gVar.f167a).build();
                cMSEnvelopedDataGenerator.addRecipientInfoGenerator(new JceKeyTransRecipientInfoGenerator(x509CertificateA).setProvider(gVar.f167a));
                String strA3 = com.twca.android.util.b.a(cMSEnvelopedDataGenerator.generate(cMSProcessableByteArray, outputEncryptorBuild).getEncoded());
                b.d dVar = new b.d();
                dVar.f127a.put("strCipher", strA3);
                a((i) dVar);
            } catch (IOException | CertificateEncodingException | CMSException e) {
                throw new com.twca.android.crypto.a("P7 encryption error", e);
            }
        }
    }

    public class j extends b0 {
        public final /* synthetic */ String e;
        public final /* synthetic */ String f;
        public final /* synthetic */ String g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(ResultHandler resultHandler, String str, String str2, String str3) {
            super(TwidCrypto.this, resultHandler);
            this.e = str;
            this.f = str2;
            this.g = str3;
        }

        @Override // com.twca.android.task.a
        public final void b() throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, com.twca.android.crypto.a, InvalidAlgorithmParameterException {
            TwidCrypto.o.info("symEncrypt, plainText: {}, iv: {}", this.e, this.f);
            TwidCrypto twidCrypto = TwidCrypto.this;
            String str = this.e;
            twidCrypto.getClass();
            String strA = TwidCrypto.a(str);
            TwidCrypto twidCrypto2 = TwidCrypto.this;
            String str2 = this.g;
            twidCrypto2.getClass();
            String strA2 = TwidCrypto.a(str2);
            TwidCrypto twidCrypto3 = TwidCrypto.this;
            String str3 = this.f;
            twidCrypto3.getClass();
            String strA3 = TwidCrypto.a(str3);
            if (TextUtils.isEmpty(strA) || TextUtils.isEmpty(strA2) || TextUtils.isEmpty(strA3)) {
                a((j) e0.INVALID_PARAM);
                return;
            }
            if (strA2.length() != 48 || strA3.length() != 16) {
                a((j) e0.INVALID_PARAM);
                return;
            }
            byte[] bArrC = com.twca.android.util.b.c(strA);
            byte[] bArrB = com.twca.android.util.b.b(strA2);
            byte[] bArrB2 = com.twca.android.util.b.b(strA3);
            byte[] bArrB3 = com.twca.android.crypto.b.b(bArrB, bArrB2, bArrC, bArrC.length);
            Arrays.fill(bArrB, (byte) 0);
            Arrays.fill(bArrB2, (byte) 0);
            HashMap map = new HashMap();
            map.put("strCipher", com.twca.android.util.b.a(bArrB3));
            TwidCrypto.this.l.a((com.twca.android.task.b<e0>) this.f41a, (com.twca.android.task.b<V>) e0.OK, (e0) map);
        }
    }

    public class k extends b0 {
        public k(ResultHandler resultHandler) {
            super(TwidCrypto.this, resultHandler);
        }

        /* JADX WARN: Not initialized variable reg: 2, insn: 0x0091: MOVE (r5 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:33:0x0091 */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0048 A[Catch: Exception -> 0x004d, all -> 0x008a, LOOP:1: B:43:0x0042->B:16:0x0048, LOOP_END, TRY_LEAVE, TryCatch #8 {Exception -> 0x004d, all -> 0x008a, blocks: (B:14:0x0042, B:16:0x0048), top: B:43:0x0042 }] */
        @Override // com.twca.android.task.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void b() throws java.lang.Throwable {
            /*
                r7 = this;
                java.lang.String r3 = ""
                org.slf4j.Logger r1 = com.twca.twid.client.TwidCrypto.o
                java.lang.String r0 = "GetVersion"
                r1.info(r0)
                com.twca.twid.client.TwidCrypto r0 = com.twca.twid.client.TwidCrypto.this
                com.twca.twid.data.g r0 = r0.i
                r0.getClass()
                r6 = 0
                r5 = 0
                net.zetetic.database.sqlcipher.SQLiteDatabase r1 = r0.d     // Catch: java.lang.Exception -> L28 java.lang.Throwable -> L93
                java.lang.String r0 = "select sqlite_version() AS sqlite_version"
                android.database.Cursor r2 = r1.rawQuery(r0, r5)     // Catch: java.lang.Exception -> L28 java.lang.Throwable -> L93
                r4 = r5
            L1b:
                boolean r0 = r2.moveToNext()     // Catch: java.lang.Exception -> L26 java.lang.Throwable -> L90
                if (r0 == 0) goto L30
                java.lang.String r4 = r2.getString(r6)     // Catch: java.lang.Exception -> L26 java.lang.Throwable -> L90
                goto L1b
            L26:
                r1 = move-exception
                goto L2b
            L28:
                r1 = move-exception
                r2 = r5
                r4 = r2
            L2b:
                org.slf4j.Logger r0 = com.twca.twid.data.g.f     // Catch: java.lang.Throwable -> L90
                r0.error(r3, r1)     // Catch: java.lang.Throwable -> L90
            L30:
                r2.close()
                com.twca.twid.client.TwidCrypto r0 = com.twca.twid.client.TwidCrypto.this
                com.twca.twid.data.g r0 = r0.i
                r0.getClass()
                net.zetetic.database.sqlcipher.SQLiteDatabase r1 = r0.d     // Catch: java.lang.Exception -> L51 java.lang.Throwable -> L88
                java.lang.String r0 = "PRAGMA cipher_version"
                android.database.Cursor r2 = r1.rawQuery(r0, r5)     // Catch: java.lang.Exception -> L51 java.lang.Throwable -> L88
            L42:
                boolean r0 = r2.moveToNext()     // Catch: java.lang.Exception -> L4d java.lang.Throwable -> L8a
                if (r0 == 0) goto L5d
                java.lang.String r5 = r2.getString(r6)     // Catch: java.lang.Exception -> L4d java.lang.Throwable -> L8a
                goto L42
            L4d:
                r1 = move-exception
                r6 = r5
                r5 = r2
                goto L53
            L51:
                r1 = move-exception
                r6 = r5
            L53:
                org.slf4j.Logger r0 = com.twca.twid.data.g.f     // Catch: java.lang.Throwable -> L88
                r0.error(r3, r1)     // Catch: java.lang.Throwable -> L88
                r5.close()
                r5 = r6
                goto L60
            L5d:
                r2.close()
            L60:
                java.util.HashMap r3 = new java.util.HashMap
                r3.<init>()
                com.twca.twid.client.TwidCrypto r0 = com.twca.twid.client.TwidCrypto.this
                com.twca.twid.config.g r0 = r0.c
                java.lang.String r1 = r0.a()
                java.lang.String r0 = "version"
                r3.put(r0, r1)
                java.lang.String r0 = "sqlCipherVer"
                r3.put(r0, r5)
                java.lang.String r0 = "sqliteVer"
                r3.put(r0, r4)
                com.twca.twid.client.TwidCrypto r0 = com.twca.twid.client.TwidCrypto.this
                com.twca.android.task.d<com.twca.twid.client.e0> r2 = r0.l
                com.twca.android.task.b<V> r1 = r7.f41a
                com.twca.twid.client.e0 r0 = com.twca.twid.client.e0.OK
                r2.a(r1, r0, r3)
                return
            L88:
                r0 = move-exception
                goto L8c
            L8a:
                r0 = move-exception
                r5 = r2
            L8c:
                r5.close()
                throw r0
            L90:
                r0 = move-exception
                r5 = r2
                goto L94
            L93:
                r0 = move-exception
            L94:
                r5.close()
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.twca.twid.client.TwidCrypto.k.b():void");
        }
    }

    public class l extends b0 {
        public final /* synthetic */ String e;
        public final /* synthetic */ String f;
        public final /* synthetic */ String g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(ResultHandler resultHandler, String str, String str2, String str3) {
            super(TwidCrypto.this, resultHandler);
            this.e = str;
            this.f = str2;
            this.g = str3;
        }

        @Override // com.twca.android.task.a
        public final void b() throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, com.twca.android.crypto.a, InvalidAlgorithmParameterException {
            TwidCrypto.o.info("symDecrypt, cipher: {}, iv: {}", this.e, this.f);
            TwidCrypto twidCrypto = TwidCrypto.this;
            String str = this.e;
            twidCrypto.getClass();
            String strA = TwidCrypto.a(str);
            TwidCrypto twidCrypto2 = TwidCrypto.this;
            String str2 = this.g;
            twidCrypto2.getClass();
            String strA2 = TwidCrypto.a(str2);
            TwidCrypto twidCrypto3 = TwidCrypto.this;
            String str3 = this.f;
            twidCrypto3.getClass();
            String strA3 = TwidCrypto.a(str3);
            if (TextUtils.isEmpty(strA) || TextUtils.isEmpty(strA2) || TextUtils.isEmpty(strA3)) {
                a((l) e0.INVALID_PARAM);
                return;
            }
            if (strA2.length() != 48 || strA3.length() != 16) {
                a((l) e0.INVALID_PARAM);
                return;
            }
            byte[] bArrA = com.twca.android.util.b.a(strA);
            byte[] bArrB = com.twca.android.util.b.b(strA2);
            byte[] bArrB2 = com.twca.android.util.b.b(strA3);
            byte[] bArrA2 = com.twca.android.crypto.b.a(bArrB, bArrB2, bArrA, bArrA.length);
            Arrays.fill(bArrB, (byte) 0);
            Arrays.fill(bArrB2, (byte) 0);
            HashMap map = new HashMap();
            map.put("strPlainText", com.twca.android.util.b.a(bArrA2));
            TwidCrypto.this.l.a((com.twca.android.task.b<e0>) this.f41a, (com.twca.android.task.b<V>) e0.OK, (e0) map);
        }
    }

    public class m extends b0 {
        public final /* synthetic */ long e;
        public final /* synthetic */ String f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(ResultHandler resultHandler, long j, String str) {
            super(TwidCrypto.this, resultHandler);
            this.e = j;
            this.f = str;
        }

        @Override // com.twca.android.task.a
        public final void b() throws com.twca.android.crypto.a {
            int i;
            byte[] bArrA;
            TwidCrypto.o.info("hash, flags: {}, plainText: {}", Long.valueOf(this.e), this.f);
            TwidCrypto twidCrypto = TwidCrypto.this;
            String str = this.f;
            twidCrypto.getClass();
            String strA = TwidCrypto.a(str);
            if (TextUtils.isEmpty(strA)) {
                a((m) e0.INVALID_PARAM);
                return;
            }
            byte[] bArrC = com.twca.android.util.b.c(strA);
            int i2 = (int) this.e;
            int[] iArrB = com.twca.android.concurrent.b.b(4);
            int length = iArrB.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    i = 2;
                    break;
                }
                i = iArrB[i3];
                if (com.twca.twid.client.d0.a(i) == i2) {
                    break;
                } else {
                    i3++;
                }
            }
            int iA = com.twca.android.concurrent.b.a(i);
            if (iA == 0) {
                bArrA = com.twca.android.crypto.b.a(bArrC);
            } else if (iA == 2) {
                Provider provider = com.twca.android.crypto.b.f40a;
                try {
                    bArrA = MessageDigest.getInstance("SHA256").digest(bArrC);
                } catch (Exception e) {
                    throw new com.twca.android.crypto.a("doSha256 error", e);
                }
            } else if (iA != 3) {
                bArrA = com.twca.android.crypto.b.b(bArrC);
            } else {
                Provider provider2 = com.twca.android.crypto.b.f40a;
                try {
                    bArrA = MessageDigest.getInstance("SHA512").digest(bArrC);
                } catch (Exception e2) {
                    throw new com.twca.android.crypto.a("doSha256 error", e2);
                }
            }
            HashMap map = new HashMap();
            map.put("hash", com.twca.android.util.b.a(bArrA));
            TwidCrypto.this.l.a((com.twca.android.task.b<e0>) this.f41a, (com.twca.android.task.b<V>) e0.OK, (e0) map);
        }
    }

    public class n extends b0 {
        public final /* synthetic */ String e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(TwidCrypto twidCrypto, ResultHandler resultHandler, String str) {
            super(twidCrypto, resultHandler);
            this.e = str;
        }

        @Override // com.twca.android.task.a
        public final void b() {
            DataHolder.getInstance().setSharedData(this.e);
            a();
        }
    }

    public class o extends b0 {
        public o(TwidCrypto twidCrypto, ResultHandler resultHandler) {
            super(twidCrypto, resultHandler);
        }

        @Override // com.twca.android.task.a
        public final void b() {
            String sharedData = DataHolder.getInstance().getSharedData();
            HashMap map = new HashMap();
            map.put("data", sharedData);
            TwidCrypto.this.l.a((com.twca.android.task.b<e0>) this.f41a, (com.twca.android.task.b<V>) e0.OK, (e0) map);
        }
    }

    public class p implements a0 {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f117a;

        public p(Context context) {
            this.f117a = context;
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0042, code lost:
        
            if (((java.lang.Boolean) r1.b).booleanValue() != false) goto L6;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
        @Override // com.twca.twid.client.TwidCrypto.a0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final com.twca.twid.client.e0 a() throws java.lang.InterruptedException {
            /*
                r6 = this;
                com.twca.twid.client.TwidCrypto r5 = com.twca.twid.client.TwidCrypto.this
                android.content.Context r4 = r6.f117a
                if (r4 == 0) goto L14
                r5.getClass()
                java.lang.String r0 = "android.permission.READ_PHONE_STATE"
                int r0 = com.twca.twid.util.b.a(r4, r0)
                if (r0 != 0) goto L14
            L11:
                com.twca.twid.client.e0 r0 = com.twca.twid.client.e0.OK
            L13:
                return r0
            L14:
                com.twca.twid.client.TwidCrypto$OnRequestPermissionListener r0 = r5.n
                if (r0 != 0) goto L1b
            L18:
                com.twca.twid.client.e0 r0 = com.twca.twid.client.e0.PHONE_PERMISSION_NOT_GRANTED
                goto L13
            L1b:
                com.twca.android.task.d<com.twca.twid.client.e0> r0 = r5.l
                r0.getClass()
                java.lang.Thread r1 = java.lang.Thread.currentThread()
                android.os.HandlerThread r0 = r0.f42a
                if (r1 != r0) goto L45
                com.twca.android.task.d<com.twca.twid.client.e0> r3 = r5.l
                com.twca.twid.client.a0 r2 = new com.twca.twid.client.a0
                r2.<init>(r5, r4)
                r1 = 0
                r0 = 60
                com.twca.android.task.g r1 = r3.a(r1, r2, r0)
                E extends com.twca.android.task.e r0 = r1.f48a
                if (r0 != 0) goto L18
                T r0 = r1.b
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                if (r0 != 0) goto L11
                goto L18
            L45:
                java.lang.IllegalThreadStateException r1 = new java.lang.IllegalThreadStateException
                java.lang.String r0 = "Method must be called on TwidCryptoThread"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.twca.twid.client.TwidCrypto.p.a():com.twca.twid.client.e0");
        }
    }

    public class q extends b0 {
        public final /* synthetic */ String e;
        public final /* synthetic */ String f;
        public final /* synthetic */ long g;
        public final /* synthetic */ long h;
        public final /* synthetic */ ResultHandler i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(ResultHandler resultHandler, String str, String str2, long j, long j2, ResultHandler resultHandler2) {
            super(TwidCrypto.this, resultHandler);
            this.e = str;
            this.f = str2;
            this.g = j;
            this.h = j2;
            this.i = resultHandler2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.twca.android.task.a
        public final void b() throws InterruptedException, ParseException {
            Logger logger = TwidCrypto.o;
            logger.info("getCert: {}, {}, {}", this.e, this.f, Long.valueOf(this.g));
            TwidCrypto twidCrypto = TwidCrypto.this;
            String strB = null;
            twidCrypto.j = null;
            String str = this.e;
            String str2 = this.f;
            long j = this.g;
            long j2 = this.h;
            ResultHandler resultHandler = this.i;
            c0 c0VarA = TwidCrypto.a(twidCrypto, str, str2, j, j2, resultHandler instanceof z ? (z) resultHandler : null);
            E e = c0VarA.f48a;
            if (e != 0) {
                a((q) e);
                return;
            }
            try {
                com.twca.twid.cert.k kVar = TwidCrypto.this.d;
                long jLongValue = ((Long) ((Object[]) c0VarA.b)[1]).longValue();
                kVar.getClass();
                com.twca.twid.cert.k.e.debug("getCert without pin: certId= {}", Long.valueOf(jLongValue));
                com.twca.twid.data.entity.c cVarA = kVar.c.a(jLongValue, false);
                cVarA.K = null;
                cVarA.y = null;
                logger.info("cert: {}", cVarA);
                logger.info("getCert done");
                try {
                    strB = com.twca.android.util.b.b(com.twca.android.crypto.b.b(cVarA.z));
                } catch (com.twca.android.crypto.a e2) {
                    TwidCrypto.o.error("signPkcs7 calculate cert hash error: ", (Throwable) e2);
                }
                b.c cVar = new b.c();
                cVar.f127a.put("com", (String) ((Object[]) c0VarA.b)[2]);
                b.c cVarB = cVar.a(cVarA.c).f(cVarA.e).d(cVarA.d).e(cVarA.f).g(cVarA.g).b(cVarA.q).a(cVarA.r).a(com.twca.android.util.b.a(cVarA.z)).c(cVarA.u).b(strB);
                cVarB.f127a.put("errTry", String.valueOf(cVarA.A));
                a((q) cVarB);
            } catch (com.twca.twid.data.b unused) {
                a((q) e0.LOAD_CERT_ERROR);
            }
        }
    }

    public class r extends b0 {
        public final /* synthetic */ String e;
        public final /* synthetic */ String f;
        public final /* synthetic */ ResultHandler g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(ResultHandler resultHandler, String str, String str2, ResultHandler resultHandler2) {
            super(TwidCrypto.this, resultHandler);
            this.e = str;
            this.f = str2;
            this.g = resultHandler2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0044  */
        @Override // com.twca.android.task.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void b() throws java.lang.InterruptedException, java.text.ParseException {
            /*
                Method dump skipped, instructions count: 234
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.twca.twid.client.TwidCrypto.r.b():void");
        }
    }

    public class s extends b0 {
        public final /* synthetic */ String e;
        public final /* synthetic */ String f;
        public final /* synthetic */ String g;
        public final /* synthetic */ String h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(ResultHandler resultHandler, String str, String str2, String str3, String str4) {
            super(TwidCrypto.this, resultHandler);
            this.e = str;
            this.f = str2;
            this.g = str3;
            this.h = str4;
        }

        @Override // com.twca.android.task.a
        public final void b() throws com.twca.android.crypto.a {
            String strB;
            Logger logger = TwidCrypto.o;
            logger.info("ImportCert: {}, {}, {}, {}", this.e, this.f, this.g, this.h);
            TwidCrypto twidCrypto = TwidCrypto.this;
            String str = this.e;
            twidCrypto.getClass();
            String strA = TwidCrypto.a(str);
            TwidCrypto twidCrypto2 = TwidCrypto.this;
            String str2 = this.f;
            twidCrypto2.getClass();
            String strA2 = TwidCrypto.a(str2);
            TwidCrypto twidCrypto3 = TwidCrypto.this;
            String str3 = this.h;
            twidCrypto3.getClass();
            String strA3 = TwidCrypto.a(str3);
            TwidCrypto twidCrypto4 = TwidCrypto.this;
            String str4 = this.g;
            twidCrypto4.getClass();
            String strA4 = TwidCrypto.a(str4);
            if (TextUtils.isEmpty(strA) || TextUtils.isEmpty(strA2) || TextUtils.isEmpty(strA3)) {
                a((s) e0.INVALID_PARAM);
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
                            TwidCrypto twidCrypto5 = TwidCrypto.this;
                            com.twca.twid.cert.k kVar = twidCrypto5.d;
                            com.twca.twid.data.entity.j jVar = twidCrypto5.k;
                            long j = jVar != null ? jVar.f187a : 1L;
                            kVar.getClass();
                            try {
                                if (kVar.c.a(j, strA, strA2, strA5, false) != null) {
                                    try {
                                        TwidCrypto twidCrypto6 = TwidCrypto.this;
                                        com.twca.twid.cert.k kVar2 = twidCrypto6.d;
                                        com.twca.twid.data.entity.j jVar2 = twidCrypto6.k;
                                        long j2 = jVar2 != null ? jVar2.f187a : 1L;
                                        kVar2.getClass();
                                        Logger logger2 = com.twca.twid.cert.k.e;
                                        logger2.debug("checkTempKeyHasPwd: sn={}, ubn={}, userId={}, keyHash={}", Long.valueOf(j2), strA, strA2, strA5);
                                        com.twca.twid.data.entity.e eVarA = kVar2.c.a(j2, strA, strA2, strA5, false);
                                        logger2.trace("hasKeyPwd: {}", Boolean.valueOf(eVarA.e));
                                        boolean z = eVarA.e;
                                        if (TextUtils.isEmpty(strA4) && z) {
                                            a((s) e0.PASSWORD_INVALID);
                                        }
                                        TwidCrypto twidCrypto7 = TwidCrypto.this;
                                        com.twca.twid.cert.k kVar3 = twidCrypto7.d;
                                        com.twca.twid.data.entity.j jVar3 = twidCrypto7.k;
                                        if (!kVar3.a(strA, strA2, strA5, jVar3 != null ? jVar3.f187a : 1L, strA4)) {
                                            a((s) e0.PASSWORD_INVALID);
                                            return;
                                        }
                                        TwidCrypto twidCrypto8 = TwidCrypto.this;
                                        com.twca.twid.cert.b bVar = twidCrypto8.f;
                                        com.twca.twid.data.entity.j jVar4 = twidCrypto8.k;
                                        b.a aVarA = bVar.a(strA, strA2, strA3, jVar4 != null ? jVar4.f187a : 1L, strA4);
                                        logger.info("import MyWeb cert Complete");
                                        int iA = com.twca.android.concurrent.b.a(aVarA.f82a);
                                        if (iA != 0) {
                                            a((s) (iA != 3 ? iA != 4 ? iA != 5 ? iA != 6 ? iA != 7 ? e0.ERROR : e0.PHONE_PERMISSION_NOT_GRANTED : e0.STORE_CERT_ERROR : e0.INVALID_CERT : e0.IMPORT_CERT_ERROR : e0.LOAD_KEY_ERROR));
                                            return;
                                        }
                                        com.twca.twid.data.entity.c cVar = aVarA.b;
                                        try {
                                            strB = com.twca.android.util.b.b(com.twca.android.crypto.b.b(cVar.z));
                                        } catch (com.twca.android.crypto.a e) {
                                            TwidCrypto.o.error("cert import error: ", (Throwable) e);
                                            strB = null;
                                        }
                                        a((s) new b.C0049b().a(cVar.c).f(cVar.e).e(cVar.f).g(cVar.g).d(cVar.d).b(cVar.q).a(cVar.r).a(com.twca.android.util.b.a(cVar.z)).c(cVar.u).b(strB));
                                        return;
                                    } catch (com.twca.twid.data.b e2) {
                                        TwidCrypto.o.warn("ImportCert error", (Throwable) e2);
                                        a((s) e0.ERROR);
                                        return;
                                    }
                                }
                            } catch (com.twca.twid.data.b e3) {
                                com.twca.twid.cert.k.e.info("", (Throwable) e3);
                            }
                            a((s) e0.UNMATCHED_KEY);
                        } catch (Exception e4) {
                            throw new com.twca.android.crypto.a("doSha256 error", e4);
                        }
                    } catch (IOException e5) {
                        throw new com.twca.android.crypto.a(e5);
                    }
                } catch (IOException e6) {
                    throw new com.twca.android.crypto.a(e6);
                }
            } catch (com.twca.android.crypto.a unused) {
                a((s) e0.INVALID_CERT);
            }
        }
    }

    public class t extends b0 {
        public final /* synthetic */ String e;
        public final /* synthetic */ String f;
        public final /* synthetic */ Context g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(ResultHandler resultHandler, String str, String str2, Context context) {
            super(TwidCrypto.this, resultHandler);
            this.e = str;
            this.f = str2;
            this.g = context;
        }

        @Override // com.twca.android.task.a
        public final void b() {
            TwidCrypto.o.info("queryDeviceID: {}, {}", this.e, this.f);
            TwidCrypto twidCrypto = TwidCrypto.this;
            String str = this.e;
            twidCrypto.getClass();
            String strA = TwidCrypto.a(str);
            TwidCrypto twidCrypto2 = TwidCrypto.this;
            String str2 = this.f;
            twidCrypto2.getClass();
            String strA2 = TwidCrypto.a(str2);
            if (TextUtils.isEmpty(strA) || TextUtils.isEmpty(strA2)) {
                a((t) e0.INVALID_PARAM);
                return;
            }
            String strA3 = TwidCrypto.this.e.a(strA, strA2);
            if (strA3 == null) {
                a((t) e0.ERROR);
                return;
            }
            Context context = this.g;
            try {
                String str3 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
                HashMap map = new HashMap();
                TwidCrypto.this.c.d();
                map.put("deviceType", "GP");
                map.put("vendor", TwidCrypto.this.c.c());
                map.put("deviceId", strA3);
                map.put("appVersion", str3);
                map.put("osVersion", String.valueOf(Build.VERSION.RELEASE));
                TwidCrypto.this.c.f();
                map.put("brdId", null);
                map.put("bundleId", this.g.getPackageName());
                map.put("componentVersion", TwidCrypto.this.c.a());
                map.put("deviceModel", TwidBrowserClient.getDeviceName());
                TwidCrypto.this.l.a((com.twca.android.task.b<e0>) this.f41a, (com.twca.android.task.b<V>) e0.OK, (e0) map);
            } catch (PackageManager.NameNotFoundException e) {
                throw new IllegalStateException("Could not get package name: " + e);
            }
        }
    }

    public class u extends b0 {
        public final /* synthetic */ String e;
        public final /* synthetic */ String f;
        public final /* synthetic */ long g;
        public final /* synthetic */ long h;
        public final /* synthetic */ String i;
        public final /* synthetic */ ResultHandler j;
        public final /* synthetic */ Context k;

        public class a implements com.twca.android.task.c<com.twca.twid.data.entity.h, String> {
            public a() {
            }

            @Override // com.twca.android.task.c
            public final void a(Object obj, d.b.a aVar) {
                ((x) u.this.j).b((com.twca.twid.data.entity.h) obj, aVar);
            }
        }

        public class b implements com.twca.android.task.c<com.twca.twid.data.entity.h, Boolean> {
            public b() {
            }

            @Override // com.twca.android.task.c
            public final void a(Object obj, d.b.a aVar) {
                ((x) u.this.j).a((com.twca.twid.data.entity.h) obj, aVar);
            }
        }

        public class c implements com.twca.android.task.c<com.twca.twid.data.entity.h, Boolean> {
            public c() {
            }

            @Override // com.twca.android.task.c
            public final void a(Object obj, d.b.a aVar) {
                ((x) u.this.j).b(aVar);
            }
        }

        public class d implements com.twca.android.task.c<com.twca.twid.data.entity.h, Boolean> {
            public d() {
            }

            @Override // com.twca.android.task.c
            public final void a(Object obj, d.b.a aVar) {
                ((x) u.this.j).a(aVar);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(ResultHandler resultHandler, String str, String str2, long j, long j2, String str3, ResultHandler resultHandler2, Context context) {
            super(TwidCrypto.this, resultHandler);
            this.e = str;
            this.f = str2;
            this.g = j;
            this.h = j2;
            this.i = str3;
            this.j = resultHandler2;
            this.k = context;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:45:0x0129  */
        @Override // com.twca.android.task.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void b() throws java.lang.InterruptedException, java.text.ParseException, com.twca.twid.data.b {
            /*
                Method dump skipped, instructions count: 952
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.twca.twid.client.TwidCrypto.u.b():void");
        }
    }

    public class v extends b0 {
        public final /* synthetic */ String e;
        public final /* synthetic */ long f;
        public final /* synthetic */ FragmentActivity g;
        public final /* synthetic */ Fragment h;

        public class a extends BiometricPrompt.AuthenticationCallback {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ boolean f122a;
            public final /* synthetic */ byte[] b;
            public final /* synthetic */ Signature c;

            public a(boolean z, byte[] bArr, Signature signature) {
                this.f122a = z;
                this.b = bArr;
                this.c = signature;
            }

            @Override // androidx.biometric.BiometricPrompt.AuthenticationCallback
            public final void onAuthenticationError(int i, CharSequence charSequence) {
                v vVar;
                e0 e0Var;
                super.onAuthenticationError(i, charSequence);
                TwidCrypto.o.info("onAuthenticationError. errorCode: {}, errString: {}", Integer.valueOf(i), charSequence);
                if (i == 13 || i == 10) {
                    vVar = v.this;
                    e0Var = e0.OPERATION_CANCELED;
                } else {
                    vVar = v.this;
                    e0Var = e0.SIGN_ERROR;
                }
                vVar.a((v) e0Var);
            }

            @Override // androidx.biometric.BiometricPrompt.AuthenticationCallback
            public final void onAuthenticationFailed() {
                super.onAuthenticationFailed();
                TwidCrypto.o.info("onAuthenticationFailed.");
            }

            @Override // androidx.biometric.BiometricPrompt.AuthenticationCallback
            public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
                String strA;
                String strB;
                super.onAuthenticationSucceeded(authenticationResult);
                try {
                    if (this.f122a) {
                        com.twca.twid.cert.k kVar = TwidCrypto.this.d;
                        Signature signature = authenticationResult.getCryptoObject().getSignature();
                        byte[] bArr = this.b;
                        long j = v.this.f;
                        kVar.getClass();
                        strA = com.twca.twid.cert.k.a(signature, bArr, j);
                    } else {
                        v vVar = v.this;
                        com.twca.twid.cert.k kVar2 = TwidCrypto.this.d;
                        Signature signature2 = this.c;
                        byte[] bArr2 = this.b;
                        long j2 = vVar.f;
                        kVar2.getClass();
                        strA = com.twca.twid.cert.k.a(signature2, bArr2, j2);
                    }
                    TwidCrypto.o.info("sig_b64: {}", strA);
                    try {
                        strB = com.twca.android.util.b.b(com.twca.android.crypto.b.b(TwidCrypto.this.j.z));
                    } catch (com.twca.android.crypto.a e) {
                        TwidCrypto.o.error("signPkcs1 calculate cert hash error: ", (Throwable) e);
                        strB = null;
                    }
                    v.this.a((v) new b.e().h(strA).a(TwidCrypto.this.j.c).f(TwidCrypto.this.j.e).d(TwidCrypto.this.j.d).e(TwidCrypto.this.j.f).g(TwidCrypto.this.j.g).b(TwidCrypto.this.j.q).a(TwidCrypto.this.j.r).a(com.twca.android.util.b.a(TwidCrypto.this.j.z)).c(TwidCrypto.this.j.u).b(strB));
                } catch (Exception e2) {
                    TwidCrypto.o.error("sign pkcs1 with hardware error: ", (Throwable) e2);
                    v.this.a((v) e0.SIGN_ERROR);
                }
            }
        }

        public class b implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ BiometricPrompt f123a;
            public final /* synthetic */ BiometricPrompt.PromptInfo b;
            public final /* synthetic */ Signature c;

            public b(BiometricPrompt biometricPrompt, BiometricPrompt.PromptInfo promptInfo, Signature signature) {
                this.f123a = biometricPrompt;
                this.b = promptInfo;
                this.c = signature;
            }

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    this.f123a.authenticate(this.b, new BiometricPrompt.CryptoObject(this.c));
                } catch (Exception e) {
                    TwidCrypto.o.error("", (Throwable) e);
                    v.this.a((v) e0.SIGN_ERROR);
                }
            }
        }

        public class c implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ BiometricPrompt f124a;
            public final /* synthetic */ BiometricPrompt.PromptInfo b;

            public c(BiometricPrompt biometricPrompt, BiometricPrompt.PromptInfo promptInfo) {
                this.f124a = biometricPrompt;
                this.b = promptInfo;
            }

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    this.f124a.authenticate(this.b);
                } catch (Exception e) {
                    TwidCrypto.o.error("", (Throwable) e);
                    v.this.a((v) e0.SIGN_ERROR);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(ResultHandler resultHandler, String str, long j, FragmentActivity fragmentActivity, Fragment fragment) {
            super(TwidCrypto.this, resultHandler);
            this.e = str;
            this.f = j;
            this.g = fragmentActivity;
            this.h = fragment;
        }

        @Override // com.twca.android.task.a
        public final void b() throws UnsupportedEncodingException {
            byte[] bArrC;
            String strB;
            TwidCrypto.o.info("signPkcs1: {}", this.e);
            TwidCrypto twidCrypto = TwidCrypto.this;
            String str = this.e;
            twidCrypto.getClass();
            String strA = TwidCrypto.a(str);
            if (TextUtils.isEmpty(strA)) {
                a((v) e0.INVALID_PARAM);
                return;
            }
            if (TwidCrypto.this.j == null) {
                a((v) e0.SIGNER_NOT_SELECTED);
                return;
            }
            long j = this.f;
            if ((j & 1) == 1) {
                bArrC = com.twca.android.util.b.d(strA);
            } else if ((j & 2) == 2) {
                char[] cArr = com.twca.android.util.b.f50a;
                try {
                    bArrC = strA.getBytes("BIG5");
                } catch (UnsupportedEncodingException e) {
                    throw new AssertionError(e);
                }
            } else {
                bArrC = com.twca.android.util.b.c(strA);
            }
            TwidCrypto twidCrypto2 = TwidCrypto.this;
            com.twca.twid.data.entity.c cVar = twidCrypto2.j;
            if (cVar.I == 1) {
                try {
                    if (this.g == null) {
                        a((v) e0.INVALID_PARAM);
                        return;
                    }
                    HashMap mapA = com.twca.twid.util.a.a().a(this.f, TwidCrypto.this.j.J);
                    Signature signature = (Signature) mapA.get("signature");
                    boolean zBooleanValue = ((Boolean) mapA.get("isUserAuthenticationRequired")).booleanValue();
                    if (!TwidCrypto.a(TwidCrypto.this, this.g, zBooleanValue)) {
                        a((v) e0.BIOMETRIC_DEVICE_CHECK);
                        return;
                    }
                    a aVar = new a(zBooleanValue, bArrC, signature);
                    BiometricPrompt biometricPrompt = this.h != null ? new BiometricPrompt(this.h, aVar) : new BiometricPrompt(this.g, aVar);
                    if (zBooleanValue) {
                        HandlerCompat.createAsync(Looper.getMainLooper()).post(new b(biometricPrompt, new BiometricPrompt.PromptInfo.Builder().setTitle("確認您的身分以進行憑證作業").setNegativeButtonText("取消").setAllowedAuthenticators(15).build(), signature));
                        return;
                    } else {
                        HandlerCompat.createAsync(Looper.getMainLooper()).post(new c(biometricPrompt, new BiometricPrompt.PromptInfo.Builder().setTitle("確認您的身分以進行憑證作業").setAllowedAuthenticators(32768).build()));
                        return;
                    }
                } catch (com.twca.android.crypto.a | IllegalArgumentException e2) {
                    TwidCrypto.o.error("MakeCsr.GenKeyStep error: ", e2);
                    if (e2 instanceof com.twca.android.crypto.a) {
                        a((v) e0.a(e2.getMessage()));
                        return;
                    } else {
                        a((v) e0.SIGN_ERROR);
                        return;
                    }
                }
            }
            com.twca.twid.cert.k kVar = twidCrypto2.d;
            long j2 = this.f;
            kVar.getClass();
            Logger logger = com.twca.twid.cert.k.e;
            if (logger.isDebugEnabled()) {
                logger.debug("signPkcs1, cert: {}, flags: {}", cVar, Long.toHexString(j2));
            }
            boolean z = (j2 & 1024) == 1024;
            boolean z2 = !((j2 & 256) == 256);
            com.twca.twid.crypto.a aVar2 = new com.twca.twid.crypto.a();
            if ((j2 & PlaybackStateCompat.ACTION_PLAY_FROM_URI) == PlaybackStateCompat.ACTION_PLAY_FROM_URI) {
                aVar2.b = 1;
            } else {
                aVar2.b = 0;
            }
            String strB2 = null;
            try {
                String str2 = cVar.y;
                String str3 = cVar.K;
                Logger logger2 = com.twca.twid.crypto.f.f166a;
                byte[] bArrReverse = (byte[]) com.twca.twid.crypto.f.a(str2, str3, Arrays.asList(bArrC), aVar2).get(0);
                logger.debug("signPkcs1: signPkcs1 ok");
                if (z || z2) {
                    logger.info("littleEndian: {}, outputHex: {}", Boolean.valueOf(z), Boolean.valueOf(z2));
                    if (z) {
                        bArrReverse = org.spongycastle.util.Arrays.reverse(bArrReverse);
                    }
                    strB = z2 ? com.twca.android.util.b.b(bArrReverse) : com.twca.android.util.b.a(bArrReverse);
                } else {
                    strB = com.twca.android.util.b.a(bArrReverse);
                }
            } catch (com.twca.android.crypto.a e3) {
                com.twca.twid.cert.k.e.error("signPkcs1: ", (Throwable) e3);
                strB = null;
            }
            if (strB == null) {
                a((v) e0.SIGN_ERROR);
                return;
            }
            try {
                strB2 = com.twca.android.util.b.b(com.twca.android.crypto.b.b(TwidCrypto.this.j.z));
            } catch (com.twca.android.crypto.a e4) {
                TwidCrypto.o.error("signPkcs1 calculate cert hash error: ", (Throwable) e4);
            }
            a((v) new b.e().h(strB).a(TwidCrypto.this.j.c).f(TwidCrypto.this.j.e).d(TwidCrypto.this.j.d).e(TwidCrypto.this.j.f).g(TwidCrypto.this.j.g).b(TwidCrypto.this.j.q).a(TwidCrypto.this.j.r).a(com.twca.android.util.b.a(TwidCrypto.this.j.z)).c(TwidCrypto.this.j.u).b(strB2));
        }
    }

    public abstract class w<V> extends com.twca.android.task.a<Map<String, V>, e0> {
        public w(com.twca.android.task.b<Map<String, V>> bVar) {
            super(TwidCrypto.this.l, bVar);
        }

        public final <B extends com.twca.twid.client.b<B, V>, T extends com.twca.twid.client.b<B, V>> void a(T t) {
            TwidCrypto.this.l.a((com.twca.android.task.b<e0>) this.f41a, (com.twca.android.task.b<V>) e0.OK, (e0) t.f127a);
        }

        @Override // com.twca.android.task.a
        public final void c() {
            try {
                b();
            } catch (SecurityException e) {
                TwidCrypto.o.warn("", (Throwable) e);
                a((w<V>) e0.PHONE_PERMISSION_NOT_GRANTED);
            }
        }
    }

    public interface x {
        void a(d.b.a aVar);

        void a(com.twca.twid.data.entity.h hVar, d.b.a aVar);

        void b(d.b.a aVar);

        void b(com.twca.twid.data.entity.h hVar, d.b.a aVar);
    }

    public interface y {
        void a(com.twca.android.task.f<Pair<String, String>> fVar);
    }

    public interface z {
        void a(List list, d.b.a aVar);
    }

    @Inject
    public TwidCrypto(com.twca.twid.data.g gVar) {
        new HashSet();
        this.l = new com.twca.android.task.d<>(e0.OK, e0.ERROR, e0.OPERATION_CANCELED);
        this.i = gVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static c0 a(TwidCrypto twidCrypto, String str, String str2, long j2, long j3, z zVar) throws InterruptedException, ParseException {
        Date date;
        List listEmptyList;
        twidCrypto.getClass();
        String strA = a(str);
        String strA2 = a(str2);
        if (TextUtils.isEmpty(strA2)) {
            date = null;
        } else {
            try {
                int i2 = com.twca.twid.util.l.f203a;
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss", Locale.TAIWAN);
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Asia/Taipei"));
                date = simpleDateFormat.parse(strA2);
            } catch (ParseException e2) {
                o.warn("selectSignerEx parse date error: ", (Throwable) e2);
                return new c0(e0.INVALID_PARAM);
            }
        }
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(strA)) {
            try {
                for (String str3 : strA.split("//")) {
                    if (str3.length() > 0) {
                        arrayList.add(new com.twca.twid.data.a(str3));
                    }
                }
            } catch (ParseException e3) {
                o.warn("SelectSignerEx parse filter error: ", (Throwable) e3);
                return new c0(e0.INVALID_PARAM);
            }
        }
        com.twca.twid.cert.k kVar = twidCrypto.d;
        kVar.getClass();
        Logger logger = com.twca.twid.cert.k.e;
        if (logger.isDebugEnabled()) {
            logger.debug("selectCertsByFilters, validTo: {}, flags: {}, keyusage: {}", date, Long.toHexString(j2), Long.valueOf(j3));
        }
        long j4 = 4;
        boolean z2 = (j2 & 4) == 4;
        boolean z3 = (j2 & 8) == 8;
        boolean z4 = (j2 & 192) > 0;
        boolean z5 = (j2 & 160) > 0;
        try {
            ArrayList arrayListA = kVar.c.a(arrayList, !z3, date, z2);
            logger.debug("selectCertsByFilters, count: {}, orderByNta: {}, orderAsc: {}", Integer.valueOf(arrayListA.size()), Boolean.valueOf(z4), Boolean.valueOf(z5));
            Collections.sort(arrayListA, new com.twca.twid.cert.j(z4, z5));
            listEmptyList = arrayListA;
        } catch (com.twca.twid.data.b e4) {
            com.twca.twid.cert.k.e.error("selectCertsByFilters error", (Throwable) e4);
            listEmptyList = Collections.emptyList();
        }
        int size = listEmptyList.size();
        if (j3 != 0) {
            com.twca.twid.cert.k.e.debug("execute keyusage filter, request: {}", Long.valueOf(j3));
            ListIterator listIterator = listEmptyList.listIterator();
            while (listIterator.hasNext()) {
                com.twca.twid.data.entity.b bVar = (com.twca.twid.data.entity.b) listIterator.next();
                boolean z6 = ((j3 & 1) == 0 || (bVar.k & 1) == 0) ? false : true;
                if ((j3 & 2) != 0 && (bVar.k & 2) != 0) {
                    z6 = true;
                }
                if ((j3 & j4) != 0 && (bVar.k & j4) != 0) {
                    z6 = true;
                }
                if ((j3 & 8) != 0 && (bVar.k & 8) != 0) {
                    z6 = true;
                }
                if ((j3 & 16) != 0 && (16 & bVar.k) != 0) {
                    z6 = true;
                }
                if ((j3 & 32) != 0 && (32 & bVar.k) != 0) {
                    z6 = true;
                }
                if ((j3 & 64) != 0 && (64 & bVar.k) != 0) {
                    z6 = true;
                }
                if ((j3 & 128) != 0 && (128 & bVar.k) != 0) {
                    z6 = true;
                }
                if ((j3 & PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID) != 0 && (PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID & bVar.k) != 0) {
                    z6 = true;
                }
                if (!z6) {
                    listIterator.remove();
                }
                com.twca.twid.cert.k.e.debug("execute keyusage filter, info: {}, result: {}", Long.valueOf(bVar.k), Boolean.valueOf(z6));
                j4 = 4;
            }
            com.twca.twid.cert.k.e.debug("keyusage filter complete, countOri: {}, countAfterFilter: {}", Integer.valueOf(size), Integer.valueOf(listEmptyList.size()));
        }
        if (listEmptyList.size() == 0) {
            return new c0(e0.CERT_NOT_FOUND);
        }
        ArrayList arrayListA2 = twidCrypto.g.a(listEmptyList);
        boolean z7 = arrayListA2.size() > 1;
        if ((j2 & 3) != 3) {
            if ((j2 & 2) == 2) {
                z7 = false;
            } else if ((j2 & 1) == 1) {
                z7 = true;
            }
        }
        if (!z7 || zVar == null) {
            com.twca.twid.data.entity.h hVar = (com.twca.twid.data.entity.h) listEmptyList.get(0);
            o.debug("cert selected");
            return new c0(new Object[]{Boolean.FALSE, Long.valueOf(hVar.getId()), hVar.c()});
        }
        o.debug("call handler for cert selection");
        com.twca.android.task.g<R, E> gVarA = twidCrypto.l.a((com.twca.android.task.d<e0>) Collections.unmodifiableList(arrayListA2), (com.twca.android.task.c<com.twca.android.task.d<e0>, R>) new com.twca.twid.client.c0(zVar), 0);
        E e5 = gVarA.f48a;
        if (e5 != 0) {
            return new c0((e0) e5);
        }
        if (((Integer) gVarA.b).intValue() < 0 || ((Integer) gVarA.b).intValue() >= arrayListA2.size()) {
            return new c0(e0.ERROR);
        }
        com.twca.twid.data.entity.h hVar2 = (com.twca.twid.data.entity.h) arrayListA2.get(((Integer) gVarA.b).intValue());
        return new c0(new Object[]{Boolean.TRUE, Long.valueOf(hVar2.getId()), hVar2.c()});
    }

    public static String a(String str) {
        return (str == null || str.trim().equalsIgnoreCase("null")) ? "" : str;
    }

    public void certEncryptPkcs7(String str, String str2, long j2, ResultHandler resultHandler) {
        this.l.a(new i(resultHandler, str, str2));
    }

    public void changePin(String str, String str2, String str3, String str4, ResultHandler resultHandler) {
        this.l.a(new g(resultHandler, str, str2, str3, str4, resultHandler));
    }

    public void deleteCert(String str, String str2, ResultHandler resultHandler) throws InterruptedException {
        this.l.a(new h(resultHandler, str, str2));
    }

    public void destroy() {
        this.l.a();
    }

    public void getCert(String str, String str2, long j2, long j3, ResultHandler resultHandler) {
        this.l.a(new q(resultHandler, str, str2, j2, j3, resultHandler));
    }

    public void getCert(String str, String str2, long j2, ResultHandler resultHandler) {
        getCert(str, str2, j2, 0L, resultHandler);
    }

    public void getData(ResultHandler resultHandler) throws InterruptedException {
        this.l.a(new o(this, resultHandler));
    }

    public void getVersion(ResultHandler resultHandler) {
        this.l.a(new k(resultHandler));
    }

    public void hash(String str, long j2, ResultHandler resultHandler) {
        this.l.a(new m(resultHandler, j2, str));
    }

    public void importCert(Context context, String str, String str2, String str3, String str4, ResultHandler resultHandler) throws InterruptedException {
        this.l.a(new s(resultHandler, str, str2, str4, str3));
    }

    public boolean isDestroyed() {
        return this.l.b;
    }

    public void makeCSREx(Context context, int i2, String str, String str2, String str3, int i3, String str4, ResultHandler resultHandler) throws InterruptedException {
        this.l.a(new com.twca.twid.client.b0(this, resultHandler, i2, str, str2, str3, i3, str4, context, null));
    }

    public void queryDeviceID(Context context, String str, String str2, ResultHandler resultHandler) throws InterruptedException {
        this.l.a(new t(resultHandler, str, str2, context));
    }

    public void resetKey(ResultHandler resultHandler) throws InterruptedException {
        this.l.a(new f(resultHandler));
    }

    public void selectSignerEx(Context context, String str, String str2, String str3, long j2, long j3, ResultHandler resultHandler) {
        this.l.a(new u(resultHandler, str, str3, j2, j3, str2, resultHandler, context));
    }

    public void selectSignerEx(String str, String str2, String str3, long j2, ResultHandler resultHandler) {
        selectSignerEx(null, str, str2, str3, j2, 0L, resultHandler);
    }

    public void setData(String str, ResultHandler resultHandler) throws InterruptedException {
        this.l.a(new n(this, resultHandler, str));
    }

    public void setRequestPermissionListener(Context context, OnRequestPermissionListener onRequestPermissionListener) {
        this.n = onRequestPermissionListener;
        if (onRequestPermissionListener != null) {
            this.m = new p(context);
        }
    }

    public void signPkcs1(FragmentActivity fragmentActivity, Fragment fragment, String str, long j2, ResultHandler resultHandler) {
        this.l.a(new v(resultHandler, str, j2, fragmentActivity, fragment));
    }

    public void signPkcs1(String str, long j2, ResultHandler resultHandler) {
        signPkcs1(null, null, str, j2, resultHandler);
    }

    public void signPkcs1Batch(List<String> list, long j2, ResultHandler resultHandler) {
        this.l.a(new c(resultHandler, j2, list));
    }

    public void signPkcs1FromHash(String str, ResultHandler resultHandler) {
        this.l.a(new a(resultHandler, str));
    }

    public void signPkcs1FromHashBatch(List<String> list, ResultHandler resultHandler) {
        this.l.a(new d(resultHandler, list));
    }

    public void signPkcs7(FragmentActivity fragmentActivity, Fragment fragment, String str, long j2, ResultHandler resultHandler) {
        this.l.a(new b(resultHandler, str, j2, fragmentActivity, fragment));
    }

    public void signPkcs7(String str, long j2, ResultHandler resultHandler) {
        signPkcs7(null, null, str, j2, resultHandler);
    }

    public void signPkcs7Batch(List<String> list, long j2, ResultHandler resultHandler) {
        this.l.a(new e(resultHandler, j2, list));
    }

    public void symDecrypt(String str, String str2, String str3, long j2, ResultHandler resultHandler) {
        this.l.a(new l(resultHandler, str, str3, str2));
    }

    public void symEncrypt(String str, String str2, String str3, long j2, ResultHandler resultHandler) {
        this.l.a(new j(resultHandler, str, str3, str2));
    }

    public void webCAQueryState(String str, String str2, ResultHandler resultHandler) throws InterruptedException {
        this.l.a(new r(resultHandler, str, str2, resultHandler));
    }

    public void makeCSREx(FragmentActivity fragmentActivity, Fragment fragment, int i2, String str, String str2, String str3, int i3, String str4, ResultHandler resultHandler) throws InterruptedException {
        this.l.a(new com.twca.twid.client.b0(this, resultHandler, i2, str, str2, str3, i3, str4, fragmentActivity, fragment));
    }

    public static boolean a(TwidCrypto twidCrypto, Context context, boolean z2) {
        twidCrypto.getClass();
        if (((KeyguardManager) context.getSystemService("keyguard")).isDeviceSecure()) {
            BiometricManager biometricManagerFrom = BiometricManager.from(context);
            if (z2) {
                int iCanAuthenticate = biometricManagerFrom.canAuthenticate(15);
                if (iCanAuthenticate == 0) {
                    o.info("biometricCheck result: success.");
                } else if (iCanAuthenticate == 1) {
                    o.info("biometricCheck result: error hw unavailable.");
                } else if (iCanAuthenticate == 11) {
                    o.info("biometricCheck result: error none enrolled.");
                } else if (iCanAuthenticate != 12) {
                    o.info("default. {}", Integer.valueOf(iCanAuthenticate));
                } else {
                    o.info("biometricCheck result: error no hardware.");
                }
                if (iCanAuthenticate == 0) {
                    return true;
                }
            } else {
                int iCanAuthenticate2 = biometricManagerFrom.canAuthenticate(32768);
                if (iCanAuthenticate2 == 0) {
                    o.info("biometricCheck result: success.");
                } else if (iCanAuthenticate2 == 1) {
                    o.info("biometricCheck result: error hw unavailable.");
                } else if (iCanAuthenticate2 == 11) {
                    o.info("biometricCheck result: error none enrolled.");
                } else if (iCanAuthenticate2 != 12) {
                    o.info("default. {}", Integer.valueOf(iCanAuthenticate2));
                } else {
                    o.info("biometricCheck result: error no hardware.");
                }
                if (iCanAuthenticate2 == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public class g extends b0 {
        public final /* synthetic */ String e;
        public final /* synthetic */ String f;
        public final /* synthetic */ String g;
        public final /* synthetic */ String h;
        public final /* synthetic */ ResultHandler i;

        public class a implements com.twca.android.task.c<Void, Pair<String, String>> {
            public a() {
            }

            @Override // com.twca.android.task.c
            public final void a(Object obj, d.b.a aVar) {
                ((y) g.this.i).a(aVar);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(ResultHandler resultHandler, String str, String str2, String str3, String str4, ResultHandler resultHandler2) {
            super(TwidCrypto.this, resultHandler);
            this.e = str;
            this.f = str2;
            this.g = str3;
            this.h = str4;
            this.i = resultHandler2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.twca.android.task.a
        public final void b() throws InterruptedException {
            e0 e0Var;
            a0 a0Var;
            e0 e0VarA;
            TwidCrypto twidCrypto = TwidCrypto.this;
            String str = this.e;
            twidCrypto.getClass();
            String strA = TwidCrypto.a(str);
            TwidCrypto twidCrypto2 = TwidCrypto.this;
            String str2 = this.f;
            twidCrypto2.getClass();
            String strA2 = TwidCrypto.a(str2);
            TwidCrypto twidCrypto3 = TwidCrypto.this;
            String str3 = this.g;
            twidCrypto3.getClass();
            String strA3 = TwidCrypto.a(str3);
            TwidCrypto twidCrypto4 = TwidCrypto.this;
            String str4 = this.h;
            twidCrypto4.getClass();
            String strA4 = TwidCrypto.a(str4);
            if (TextUtils.isEmpty(strA) || TextUtils.isEmpty(strA2)) {
                e0Var = e0.INVALID_PARAM;
            } else {
                try {
                    long jLongValue = TwidCrypto.this.d.a(strA, strA2.toUpperCase()).longValue();
                    com.twca.twid.data.type.d dVarA = TwidCrypto.this.d.a(jLongValue);
                    com.twca.twid.data.type.d dVar = com.twca.twid.data.type.d.LOCKED;
                    if (dVarA == dVar) {
                        a((g) e0.KEY_LOCKED);
                        return;
                    }
                    com.twca.twid.data.type.d dVar2 = com.twca.twid.data.type.d.ERASED;
                    if (dVarA == dVar2) {
                        a((g) e0.KEY_ERASED);
                        return;
                    }
                    com.twca.twid.cert.k kVar = TwidCrypto.this.d;
                    kVar.getClass();
                    Logger logger = com.twca.twid.cert.k.e;
                    logger.debug("checkKeyHasPwd: certId= {}", Long.valueOf(jLongValue));
                    com.twca.twid.data.entity.c cVarA = kVar.c.a(jLongValue, false);
                    logger.trace("hasKeyPwd: {}", Boolean.valueOf(cVarA.w));
                    if (!cVarA.w) {
                        a((g) e0.CERT_NO_PASSWORD);
                        return;
                    }
                    if (TextUtils.isEmpty(strA3) || TextUtils.isEmpty(strA4)) {
                        TwidCrypto.o.debug("missing pwd");
                        if (!(this.i instanceof y)) {
                            a((g) e0.PASSWORD_INVALID);
                            return;
                        }
                        com.twca.android.task.g<R, E> gVarA = TwidCrypto.this.l.a((com.twca.android.task.d<e0>) null, new a(), 0);
                        E e = gVarA.f48a;
                        if (e != 0) {
                            a((g) e);
                            return;
                        }
                        T t = gVarA.b;
                        if (t == 0 || ((Pair) t).first == null || ((Pair) t).second == null) {
                            a((g) e0.ERROR);
                            return;
                        } else {
                            strA3 = (String) ((Pair) t).first;
                            strA4 = (String) ((Pair) t).second;
                        }
                    }
                    com.twca.twid.cert.k kVar2 = TwidCrypto.this.d;
                    kVar2.getClass();
                    logger.debug("isDeviceBound: certId= {}", Long.valueOf(jLongValue));
                    logger.debug("getDeviceBound: certId= {}", Long.valueOf(jLongValue));
                    if (kVar2.c.a(jLongValue, false).E > 0 && (a0Var = TwidCrypto.this.m) != null && (e0VarA = a0Var.a()) != e0.OK) {
                        a((g) e0VarA);
                        return;
                    }
                    com.twca.twid.cert.k kVar3 = TwidCrypto.this.d;
                    kVar3.getClass();
                    logger.debug("checkKeyPwd: certId= {}, forced= {}", Long.valueOf(jLongValue), Boolean.TRUE);
                    if (!kVar3.a(kVar3.c.a(jLongValue, true), strA3)) {
                        com.twca.twid.data.type.d dVarA2 = TwidCrypto.this.d.a(jLongValue);
                        a((g) (dVarA2 == dVar ? e0.KEY_LOCKED : dVarA2 == dVar2 ? e0.KEY_ERASED : e0.PASSWORD_INVALID));
                        return;
                    } else if (TwidCrypto.this.d.a(jLongValue, strA3, strA4)) {
                        a();
                        return;
                    } else {
                        a((g) e0.CHANGE_PASSWORD_ERROR);
                        return;
                    }
                } catch (com.twca.twid.data.b e2) {
                    TwidCrypto.o.info("", (Throwable) e2);
                    e0Var = e0.CERT_NOT_FOUND;
                }
            }
            a((g) e0Var);
        }
    }
}
