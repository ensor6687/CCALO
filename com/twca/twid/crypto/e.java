package com.twca.twid.crypto;

import java.util.concurrent.Callable;
import org.spongycastle.cert.X509CertificateHolder;
import org.spongycastle.operator.ContentSigner;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class e implements Callable<byte[]> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ThreadLocal f165a;
    public final /* synthetic */ X509CertificateHolder b;
    public final /* synthetic */ byte[] c;
    public final /* synthetic */ a d;

    public e(d dVar, X509CertificateHolder x509CertificateHolder, byte[] bArr, a aVar) {
        this.f165a = dVar;
        this.b = x509CertificateHolder;
        this.c = bArr;
        this.d = aVar;
    }

    @Override // java.util.concurrent.Callable
    public final byte[] call() throws com.twca.android.crypto.a {
        try {
            return f.a((ContentSigner) this.f165a.get(), this.b, this.c, this.d);
        } catch (RuntimeException e) {
            if (e.getCause() == null || !(e.getCause() instanceof com.twca.android.crypto.a)) {
                throw e;
            }
            throw ((com.twca.android.crypto.a) e.getCause());
        }
    }
}
