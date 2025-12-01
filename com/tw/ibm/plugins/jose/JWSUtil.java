package com.tw.ibm.plugins.jose;

import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.JWSHeader;
import com.nimbusds.jose.JWSObject;
import com.nimbusds.jose.Payload;
import com.nimbusds.jose.crypto.RSASSASigner;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class JWSUtil {
    public static String generateJWS(String str) throws Exception {
        RSASSASigner rSASSASigner = new RSASSASigner(KeyStoreUtil.getPrivateKey());
        JWSObject jWSObject = new JWSObject(new JWSHeader(JWSAlgorithm.RS256), new Payload(str));
        jWSObject.sign(rSASSASigner);
        return jWSObject.serialize();
    }
}
