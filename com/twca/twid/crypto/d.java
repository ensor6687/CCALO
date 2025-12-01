package com.twca.twid.crypto;

import com.google.android.gms.security.ProviderInstaller;
import com.twca.twid.TwidRuntimeException;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.Security;
import org.spongycastle.operator.ContentSigner;
import org.spongycastle.operator.OperatorCreationException;
import org.spongycastle.operator.jcajce.JcaContentSignerBuilder;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class d extends ThreadLocal<ContentSigner> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PrivateKey f164a;
    public final /* synthetic */ a b;

    public d(PrivateKey privateKey, a aVar) {
        this.f164a = privateKey;
        this.b = aVar;
    }

    @Override // java.lang.ThreadLocal
    public final ContentSigner initialValue() throws com.twca.android.crypto.a {
        try {
            PrivateKey privateKey = this.f164a;
            try {
                String str = this.b.b == 0 ? "SHA1WithRSA" : "SHA256WithRSA";
                Provider provider = Security.getProvider(ProviderInstaller.PROVIDER_NAME);
                if (provider == null) {
                    provider = f.d.f167a;
                }
                f.f166a.debug("content signer provider: {}", provider);
                return new JcaContentSignerBuilder(str).setProvider(provider).build(privateKey);
            } catch (OperatorCreationException e) {
                throw new com.twca.android.crypto.a("sign pkcs7 error", e);
            }
        } catch (com.twca.android.crypto.a e2) {
            throw new TwidRuntimeException(e2);
        }
    }
}
