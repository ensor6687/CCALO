package com.twca.twid.crypto;

import com.google.android.gms.security.ProviderInstaller;
import com.twca.twid.TwidRuntimeException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.Security;
import java.security.Signature;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class b extends ThreadLocal<Signature> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PrivateKey f162a;
    public final /* synthetic */ a b;

    public b(PrivateKey privateKey, a aVar) {
        this.f162a = privateKey;
        this.b = aVar;
    }

    @Override // java.lang.ThreadLocal
    public final Signature initialValue() throws NoSuchAlgorithmException, InvalidKeyException, com.twca.android.crypto.a {
        try {
            PrivateKey privateKey = this.f162a;
            try {
                String str = this.b.b == 0 ? "SHA1WithRSA" : "SHA256WithRSA";
                Provider provider = Security.getProvider(ProviderInstaller.PROVIDER_NAME);
                if (provider == null) {
                    provider = f.d.f167a;
                }
                f.f166a.debug("jca signature provider: {}", provider);
                Signature signature = Signature.getInstance(str, provider);
                signature.initSign(privateKey);
                return signature;
            } catch (InvalidKeyException | NoSuchAlgorithmException e) {
                throw new com.twca.android.crypto.a("create signature error", e);
            }
        } catch (com.twca.android.crypto.a e2) {
            throw new TwidRuntimeException(e2);
        }
    }
}
