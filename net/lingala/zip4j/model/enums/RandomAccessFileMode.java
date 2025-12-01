package net.lingala.zip4j.model.enums;

import com.nimbusds.jose.jwk.JWKParameterNames;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public enum RandomAccessFileMode {
    READ(JWKParameterNames.RSA_OTHER_PRIMES__PRIME_FACTOR),
    WRITE("rw");

    private String value;

    RandomAccessFileMode(String str) {
        this.value = str;
    }

    public String getValue() {
        return this.value;
    }
}
