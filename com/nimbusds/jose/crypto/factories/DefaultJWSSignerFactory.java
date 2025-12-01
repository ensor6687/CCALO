package com.nimbusds.jose.crypto.factories;

import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.crypto.ECDSASigner;
import com.nimbusds.jose.crypto.Ed25519Signer;
import com.nimbusds.jose.crypto.MACSigner;
import com.nimbusds.jose.crypto.RSASSASigner;
import com.nimbusds.jose.jca.JCAContext;
import com.nimbusds.jose.produce.JWSSignerFactory;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class DefaultJWSSignerFactory implements JWSSignerFactory {
    public static final Set<JWSAlgorithm> SUPPORTED_ALGORITHMS;
    private final JCAContext jcaContext = new JCAContext();

    static {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(MACSigner.SUPPORTED_ALGORITHMS);
        linkedHashSet.addAll(RSASSASigner.SUPPORTED_ALGORITHMS);
        linkedHashSet.addAll(ECDSASigner.SUPPORTED_ALGORITHMS);
        linkedHashSet.addAll(Ed25519Signer.SUPPORTED_ALGORITHMS);
        SUPPORTED_ALGORITHMS = Collections.unmodifiableSet(linkedHashSet);
    }

    @Override // com.nimbusds.jose.JWSProvider
    public Set<JWSAlgorithm> supportedJWSAlgorithms() {
        return SUPPORTED_ALGORITHMS;
    }

    @Override // com.nimbusds.jose.jca.JCAAware
    public JCAContext getJCAContext() {
        return this.jcaContext;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0063  */
    @Override // com.nimbusds.jose.produce.JWSSignerFactory
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.nimbusds.jose.JWSSigner createJWSSigner(com.nimbusds.jose.jwk.JWK r4) throws com.nimbusds.jose.JOSEException {
        /*
            r3 = this;
            boolean r0 = r4.isPrivate()
            if (r0 == 0) goto L8b
            com.nimbusds.jose.jwk.KeyUse r0 = r4.getKeyUse()
            if (r0 == 0) goto L18
            com.nimbusds.jose.jwk.KeyUse r1 = com.nimbusds.jose.jwk.KeyUse.SIGNATURE
            com.nimbusds.jose.jwk.KeyUse r0 = r4.getKeyUse()
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L83
        L18:
            boolean r0 = r4 instanceof com.nimbusds.jose.jwk.OctetSequenceKey
            if (r0 == 0) goto L3e
            com.nimbusds.jose.crypto.MACSigner r2 = new com.nimbusds.jose.crypto.MACSigner
            com.nimbusds.jose.jwk.OctetSequenceKey r4 = (com.nimbusds.jose.jwk.OctetSequenceKey) r4
            r2.<init>(r4)
        L23:
            com.nimbusds.jose.jca.JCAContext r1 = r2.getJCAContext()
            com.nimbusds.jose.jca.JCAContext r0 = r3.jcaContext
            java.security.SecureRandom r0 = r0.getSecureRandom()
            r1.setSecureRandom(r0)
            com.nimbusds.jose.jca.JCAContext r1 = r2.getJCAContext()
            com.nimbusds.jose.jca.JCAContext r0 = r3.jcaContext
            java.security.Provider r0 = r0.getProvider()
            r1.setProvider(r0)
            return r2
        L3e:
            boolean r0 = r4 instanceof com.nimbusds.jose.jwk.RSAKey
            if (r0 == 0) goto L4a
            com.nimbusds.jose.crypto.RSASSASigner r2 = new com.nimbusds.jose.crypto.RSASSASigner
            com.nimbusds.jose.jwk.RSAKey r4 = (com.nimbusds.jose.jwk.RSAKey) r4
            r2.<init>(r4)
            goto L23
        L4a:
            boolean r0 = r4 instanceof com.nimbusds.jose.jwk.ECKey
            if (r0 == 0) goto L63
            java.util.Set<com.nimbusds.jose.jwk.Curve> r2 = com.nimbusds.jose.crypto.ECDSASigner.SUPPORTED_CURVES
            r1 = r4
            com.nimbusds.jose.jwk.ECKey r1 = (com.nimbusds.jose.jwk.ECKey) r1
            com.nimbusds.jose.jwk.Curve r0 = r1.getCurve()
            boolean r0 = r2.contains(r0)
            if (r0 == 0) goto L63
            com.nimbusds.jose.crypto.ECDSASigner r2 = new com.nimbusds.jose.crypto.ECDSASigner
            r2.<init>(r1)
            goto L23
        L63:
            boolean r0 = r4 instanceof com.nimbusds.jose.jwk.OctetKeyPair
            if (r0 == 0) goto L7b
            java.util.Set<com.nimbusds.jose.jwk.Curve> r1 = com.nimbusds.jose.crypto.Ed25519Signer.SUPPORTED_CURVES
            com.nimbusds.jose.jwk.OctetKeyPair r4 = (com.nimbusds.jose.jwk.OctetKeyPair) r4
            com.nimbusds.jose.jwk.Curve r0 = r4.getCurve()
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L7b
            com.nimbusds.jose.crypto.Ed25519Signer r2 = new com.nimbusds.jose.crypto.Ed25519Signer
            r2.<init>(r4)
            goto L23
        L7b:
            com.nimbusds.jose.JOSEException r1 = new com.nimbusds.jose.JOSEException
            java.lang.String r0 = "Unsupported JWK type and / or curve"
            r1.<init>(r0)
            throw r1
        L83:
            com.nimbusds.jose.jwk.JWKException r1 = new com.nimbusds.jose.jwk.JWKException
            java.lang.String r0 = "The JWK use must be sig (signature) or unspecified"
            r1.<init>(r0)
            throw r1
        L8b:
            com.nimbusds.jose.jwk.JWKException r0 = com.nimbusds.jose.jwk.JWKException.expectedPrivate()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.nimbusds.jose.crypto.factories.DefaultJWSSignerFactory.createJWSSigner(com.nimbusds.jose.jwk.JWK):com.nimbusds.jose.JWSSigner");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007b  */
    @Override // com.nimbusds.jose.produce.JWSSignerFactory
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.nimbusds.jose.JWSSigner createJWSSigner(com.nimbusds.jose.jwk.JWK r4, com.nimbusds.jose.JWSAlgorithm r5) throws com.nimbusds.jose.JOSEException {
        /*
            r3 = this;
            boolean r0 = r4.isPrivate()
            if (r0 == 0) goto Lab
            com.nimbusds.jose.jwk.KeyUse r0 = r4.getKeyUse()
            if (r0 == 0) goto L18
            com.nimbusds.jose.jwk.KeyUse r1 = com.nimbusds.jose.jwk.KeyUse.SIGNATURE
            com.nimbusds.jose.jwk.KeyUse r0 = r4.getKeyUse()
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto La3
        L18:
            java.util.Set<com.nimbusds.jose.JWSAlgorithm> r0 = com.nimbusds.jose.crypto.MACSigner.SUPPORTED_ALGORITHMS
            boolean r0 = r0.contains(r5)
            if (r0 == 0) goto L46
            boolean r0 = r4 instanceof com.nimbusds.jose.jwk.OctetSequenceKey
            if (r0 == 0) goto L46
            com.nimbusds.jose.crypto.MACSigner r2 = new com.nimbusds.jose.crypto.MACSigner
            com.nimbusds.jose.jwk.OctetSequenceKey r4 = (com.nimbusds.jose.jwk.OctetSequenceKey) r4
            r2.<init>(r4)
        L2b:
            com.nimbusds.jose.jca.JCAContext r1 = r2.getJCAContext()
            com.nimbusds.jose.jca.JCAContext r0 = r3.jcaContext
            java.security.SecureRandom r0 = r0.getSecureRandom()
            r1.setSecureRandom(r0)
            com.nimbusds.jose.jca.JCAContext r1 = r2.getJCAContext()
            com.nimbusds.jose.jca.JCAContext r0 = r3.jcaContext
            java.security.Provider r0 = r0.getProvider()
            r1.setProvider(r0)
            return r2
        L46:
            java.util.Set<com.nimbusds.jose.JWSAlgorithm> r0 = com.nimbusds.jose.crypto.RSASSASigner.SUPPORTED_ALGORITHMS
            boolean r0 = r0.contains(r5)
            if (r0 == 0) goto L5a
            boolean r0 = r4 instanceof com.nimbusds.jose.jwk.RSAKey
            if (r0 == 0) goto L5a
            com.nimbusds.jose.crypto.RSASSASigner r2 = new com.nimbusds.jose.crypto.RSASSASigner
            com.nimbusds.jose.jwk.RSAKey r4 = (com.nimbusds.jose.jwk.RSAKey) r4
            r2.<init>(r4)
            goto L2b
        L5a:
            java.util.Set<com.nimbusds.jose.JWSAlgorithm> r0 = com.nimbusds.jose.crypto.ECDSASigner.SUPPORTED_ALGORITHMS
            boolean r0 = r0.contains(r5)
            if (r0 == 0) goto L7b
            boolean r0 = r4 instanceof com.nimbusds.jose.jwk.ECKey
            if (r0 == 0) goto L7b
            java.util.Set<com.nimbusds.jose.jwk.Curve> r2 = com.nimbusds.jose.crypto.ECDSASigner.SUPPORTED_CURVES
            r1 = r4
            com.nimbusds.jose.jwk.ECKey r1 = (com.nimbusds.jose.jwk.ECKey) r1
            com.nimbusds.jose.jwk.Curve r0 = r1.getCurve()
            boolean r0 = r2.contains(r0)
            if (r0 == 0) goto L7b
            com.nimbusds.jose.crypto.ECDSASigner r2 = new com.nimbusds.jose.crypto.ECDSASigner
            r2.<init>(r1)
            goto L2b
        L7b:
            java.util.Set<com.nimbusds.jose.JWSAlgorithm> r0 = com.nimbusds.jose.crypto.Ed25519Signer.SUPPORTED_ALGORITHMS
            boolean r0 = r0.contains(r5)
            if (r0 == 0) goto L9b
            boolean r0 = r4 instanceof com.nimbusds.jose.jwk.OctetKeyPair
            if (r0 == 0) goto L9b
            java.util.Set<com.nimbusds.jose.jwk.Curve> r1 = com.nimbusds.jose.crypto.Ed25519Signer.SUPPORTED_CURVES
            com.nimbusds.jose.jwk.OctetKeyPair r4 = (com.nimbusds.jose.jwk.OctetKeyPair) r4
            com.nimbusds.jose.jwk.Curve r0 = r4.getCurve()
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L9b
            com.nimbusds.jose.crypto.Ed25519Signer r2 = new com.nimbusds.jose.crypto.Ed25519Signer
            r2.<init>(r4)
            goto L2b
        L9b:
            com.nimbusds.jose.JOSEException r1 = new com.nimbusds.jose.JOSEException
            java.lang.String r0 = "Unsupported JWK type, JWK curve and / or JWS algorithm"
            r1.<init>(r0)
            throw r1
        La3:
            com.nimbusds.jose.jwk.JWKException r1 = new com.nimbusds.jose.jwk.JWKException
            java.lang.String r0 = "The JWK use must be sig (signature) or unspecified"
            r1.<init>(r0)
            throw r1
        Lab:
            com.nimbusds.jose.jwk.JWKException r0 = com.nimbusds.jose.jwk.JWKException.expectedPrivate()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.nimbusds.jose.crypto.factories.DefaultJWSSignerFactory.createJWSSigner(com.nimbusds.jose.jwk.JWK, com.nimbusds.jose.JWSAlgorithm):com.nimbusds.jose.JWSSigner");
    }
}
