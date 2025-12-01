package org.spongycastle.crypto.tls;

import java.security.SecureRandom;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
class TlsServerContextImpl extends AbstractTlsContext implements TlsServerContext {
    @Override // org.spongycastle.crypto.tls.TlsContext
    public boolean isServer() {
        return true;
    }

    TlsServerContextImpl(SecureRandom secureRandom, SecurityParameters securityParameters) {
        super(secureRandom, securityParameters);
    }
}
