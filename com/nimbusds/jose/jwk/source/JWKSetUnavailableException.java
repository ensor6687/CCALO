package com.nimbusds.jose.jwk.source;

import com.nimbusds.jose.KeySourceException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class JWKSetUnavailableException extends KeySourceException {
    private static final long serialVersionUID = 1;

    public JWKSetUnavailableException(String str) {
        super(str);
    }

    public JWKSetUnavailableException(String str, Throwable th) {
        super(str, th);
    }
}
