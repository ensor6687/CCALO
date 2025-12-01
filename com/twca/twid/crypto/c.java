package com.twca.twid.crypto;

import java.security.Signature;
import java.security.SignatureException;
import java.util.concurrent.Callable;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class c implements Callable<byte[]> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ThreadLocal f163a;
    public final /* synthetic */ byte[] b;

    public c(b bVar, byte[] bArr) {
        this.f163a = bVar;
        this.b = bArr;
    }

    @Override // java.util.concurrent.Callable
    public final byte[] call() throws SignatureException, com.twca.android.crypto.a {
        try {
            Signature signature = (Signature) this.f163a.get();
            signature.update(this.b);
            return signature.sign();
        } catch (RuntimeException e) {
            if (e.getCause() == null || !(e.getCause() instanceof com.twca.android.crypto.a)) {
                throw e;
            }
            throw ((com.twca.android.crypto.a) e.getCause());
        }
    }
}
