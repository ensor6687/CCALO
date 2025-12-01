package org.spongycastle.jce.provider;

import java.security.InvalidAlgorithmParameterException;
import java.security.cert.CertPathBuilderException;
import java.security.cert.CertPathBuilderResult;
import java.security.cert.CertPathBuilderSpi;
import java.security.cert.CertPathParameters;
import java.security.cert.PKIXBuilderParameters;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import org.spongycastle.jcajce.PKIXCertStore;
import org.spongycastle.jcajce.PKIXCertStoreSelector;
import org.spongycastle.jcajce.PKIXExtendedBuilderParameters;
import org.spongycastle.jcajce.PKIXExtendedParameters;
import org.spongycastle.jce.exception.ExtCertPathBuilderException;
import org.spongycastle.x509.ExtendedPKIXBuilderParameters;
import org.spongycastle.x509.ExtendedPKIXParameters;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class PKIXCertPathBuilderSpi extends CertPathBuilderSpi {
    private Exception certPathException;

    @Override // java.security.cert.CertPathBuilderSpi
    public CertPathBuilderResult engineBuild(CertPathParameters certPathParameters) throws CertPathBuilderException, AnnotatedException, InvalidAlgorithmParameterException {
        PKIXExtendedBuilderParameters pKIXExtendedBuilderParametersBuild;
        Exception exc;
        PKIXExtendedBuilderParameters.Builder builder;
        if (certPathParameters instanceof PKIXBuilderParameters) {
            PKIXBuilderParameters pKIXBuilderParameters = (PKIXBuilderParameters) certPathParameters;
            PKIXExtendedParameters.Builder builder2 = new PKIXExtendedParameters.Builder(pKIXBuilderParameters);
            if (certPathParameters instanceof ExtendedPKIXParameters) {
                ExtendedPKIXBuilderParameters extendedPKIXBuilderParameters = (ExtendedPKIXBuilderParameters) certPathParameters;
                Iterator it2 = extendedPKIXBuilderParameters.getAdditionalStores().iterator();
                while (it2.hasNext()) {
                    builder2.addCertificateStore((PKIXCertStore) it2.next());
                }
                builder = new PKIXExtendedBuilderParameters.Builder(builder2.build());
                builder.addExcludedCerts(extendedPKIXBuilderParameters.getExcludedCerts());
                builder.setMaxPathLength(extendedPKIXBuilderParameters.getMaxPathLength());
            } else {
                builder = new PKIXExtendedBuilderParameters.Builder(pKIXBuilderParameters);
            }
            pKIXExtendedBuilderParametersBuild = builder.build();
        } else if (certPathParameters instanceof PKIXExtendedBuilderParameters) {
            pKIXExtendedBuilderParametersBuild = (PKIXExtendedBuilderParameters) certPathParameters;
        } else {
            throw new InvalidAlgorithmParameterException("Parameters must be an instance of " + PKIXBuilderParameters.class.getName() + " or " + PKIXExtendedBuilderParameters.class.getName() + ".");
        }
        ArrayList arrayList = new ArrayList();
        PKIXCertStoreSelector targetConstraints = pKIXExtendedBuilderParametersBuild.getBaseParameters().getTargetConstraints();
        try {
            Collection collectionFindCertificates = CertPathValidatorUtilities.findCertificates(targetConstraints, pKIXExtendedBuilderParametersBuild.getBaseParameters().getCertificateStores());
            collectionFindCertificates.addAll(CertPathValidatorUtilities.findCertificates(targetConstraints, pKIXExtendedBuilderParametersBuild.getBaseParameters().getCertStores()));
            if (collectionFindCertificates.isEmpty()) {
                throw new CertPathBuilderException("No certificate found matching targetContraints.");
            }
            Iterator it3 = collectionFindCertificates.iterator();
            CertPathBuilderResult certPathBuilderResultBuild = null;
            while (it3.hasNext() && certPathBuilderResultBuild == null) {
                certPathBuilderResultBuild = build((X509Certificate) it3.next(), pKIXExtendedBuilderParametersBuild, arrayList);
            }
            if (certPathBuilderResultBuild == null && (exc = this.certPathException) != null) {
                if (exc instanceof AnnotatedException) {
                    throw new CertPathBuilderException(this.certPathException.getMessage(), this.certPathException.getCause());
                }
                throw new CertPathBuilderException("Possible certificate chain could not be validated.", this.certPathException);
            }
            if (certPathBuilderResultBuild == null && this.certPathException == null) {
                throw new CertPathBuilderException("Unable to find certificate chain.");
            }
            return certPathBuilderResultBuild;
        } catch (AnnotatedException e) {
            throw new ExtCertPathBuilderException("Error finding target certificate.", e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected java.security.cert.CertPathBuilderResult build(java.security.cert.X509Certificate r7, org.spongycastle.jcajce.PKIXExtendedBuilderParameters r8, java.util.List r9) throws org.spongycastle.jce.provider.AnnotatedException {
        /*
            r6 = this;
            boolean r0 = r9.contains(r7)
            r5 = 0
            if (r0 == 0) goto L8
            return r5
        L8:
            java.util.Set r0 = r8.getExcludedCerts()
            boolean r0 = r0.contains(r7)
            if (r0 == 0) goto L13
            return r5
        L13:
            int r1 = r8.getMaxPathLength()
            r0 = -1
            if (r1 == r0) goto L27
            int r0 = r9.size()
            int r1 = r0 + (-1)
            int r0 = r8.getMaxPathLength()
            if (r1 <= r0) goto L27
            return r5
        L27:
            r9.add(r7)
            org.spongycastle.jcajce.provider.asymmetric.x509.CertificateFactory r3 = new org.spongycastle.jcajce.provider.asymmetric.x509.CertificateFactory     // Catch: java.lang.Exception -> Lf5
            r3.<init>()     // Catch: java.lang.Exception -> Lf5
            org.spongycastle.jce.provider.PKIXCertPathValidatorSpi r2 = new org.spongycastle.jce.provider.PKIXCertPathValidatorSpi     // Catch: java.lang.Exception -> Lf5
            r2.<init>()     // Catch: java.lang.Exception -> Lf5
            org.spongycastle.jcajce.PKIXExtendedParameters r0 = r8.getBaseParameters()     // Catch: org.spongycastle.jce.provider.AnnotatedException -> Lec
            java.util.Set r1 = r0.getTrustAnchors()     // Catch: org.spongycastle.jce.provider.AnnotatedException -> Lec
            org.spongycastle.jcajce.PKIXExtendedParameters r0 = r8.getBaseParameters()     // Catch: org.spongycastle.jce.provider.AnnotatedException -> Lec
            java.lang.String r0 = r0.getSigProvider()     // Catch: org.spongycastle.jce.provider.AnnotatedException -> Lec
            boolean r0 = org.spongycastle.jce.provider.CertPathValidatorUtilities.isIssuerTrustAnchor(r7, r1, r0)     // Catch: org.spongycastle.jce.provider.AnnotatedException -> Lec
            if (r0 == 0) goto L78
            java.security.cert.CertPath r4 = r3.engineGenerateCertPath(r9)     // Catch: java.lang.Exception -> L6f org.spongycastle.jce.provider.AnnotatedException -> Lec
            java.security.cert.CertPathValidatorResult r0 = r2.engineValidate(r4, r8)     // Catch: java.lang.Exception -> L66 org.spongycastle.jce.provider.AnnotatedException -> Lec
            java.security.cert.PKIXCertPathValidatorResult r0 = (java.security.cert.PKIXCertPathValidatorResult) r0     // Catch: java.lang.Exception -> L66 org.spongycastle.jce.provider.AnnotatedException -> Lec
            java.security.cert.PKIXCertPathBuilderResult r3 = new java.security.cert.PKIXCertPathBuilderResult     // Catch: org.spongycastle.jce.provider.AnnotatedException -> Lec
            java.security.cert.TrustAnchor r2 = r0.getTrustAnchor()     // Catch: org.spongycastle.jce.provider.AnnotatedException -> Lec
            java.security.cert.PolicyNode r1 = r0.getPolicyTree()     // Catch: org.spongycastle.jce.provider.AnnotatedException -> Lec
            java.security.PublicKey r0 = r0.getPublicKey()     // Catch: org.spongycastle.jce.provider.AnnotatedException -> Lec
            r3.<init>(r4, r2, r1, r0)     // Catch: org.spongycastle.jce.provider.AnnotatedException -> Lec
            return r3
        L66:
            r2 = move-exception
            org.spongycastle.jce.provider.AnnotatedException r1 = new org.spongycastle.jce.provider.AnnotatedException     // Catch: org.spongycastle.jce.provider.AnnotatedException -> Lec
            java.lang.String r0 = "Certification path could not be validated."
            r1.<init>(r0, r2)     // Catch: org.spongycastle.jce.provider.AnnotatedException -> Lec
            throw r1     // Catch: org.spongycastle.jce.provider.AnnotatedException -> Lec
        L6f:
            r2 = move-exception
            org.spongycastle.jce.provider.AnnotatedException r1 = new org.spongycastle.jce.provider.AnnotatedException     // Catch: org.spongycastle.jce.provider.AnnotatedException -> Lec
            java.lang.String r0 = "Certification path could not be constructed from certificate list."
            r1.<init>(r0, r2)     // Catch: org.spongycastle.jce.provider.AnnotatedException -> Lec
            throw r1     // Catch: org.spongycastle.jce.provider.AnnotatedException -> Lec
        L78:
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: org.spongycastle.jce.provider.AnnotatedException -> Lec
            r2.<init>()     // Catch: org.spongycastle.jce.provider.AnnotatedException -> Lec
            org.spongycastle.jcajce.PKIXExtendedParameters r0 = r8.getBaseParameters()     // Catch: org.spongycastle.jce.provider.AnnotatedException -> Lec
            java.util.List r0 = r0.getCertificateStores()     // Catch: org.spongycastle.jce.provider.AnnotatedException -> Lec
            r2.addAll(r0)     // Catch: org.spongycastle.jce.provider.AnnotatedException -> Lec
            org.spongycastle.asn1.ASN1ObjectIdentifier r0 = org.spongycastle.asn1.x509.Extension.issuerAlternativeName     // Catch: java.security.cert.CertificateParsingException -> Le3 org.spongycastle.jce.provider.AnnotatedException -> Lec
            java.lang.String r0 = r0.getId()     // Catch: java.security.cert.CertificateParsingException -> Le3 org.spongycastle.jce.provider.AnnotatedException -> Lec
            byte[] r1 = r7.getExtensionValue(r0)     // Catch: java.security.cert.CertificateParsingException -> Le3 org.spongycastle.jce.provider.AnnotatedException -> Lec
            org.spongycastle.jcajce.PKIXExtendedParameters r0 = r8.getBaseParameters()     // Catch: java.security.cert.CertificateParsingException -> Le3 org.spongycastle.jce.provider.AnnotatedException -> Lec
            java.util.Map r0 = r0.getNamedCertificateStoreMap()     // Catch: java.security.cert.CertificateParsingException -> Le3 org.spongycastle.jce.provider.AnnotatedException -> Lec
            java.util.List r0 = org.spongycastle.jce.provider.CertPathValidatorUtilities.getAdditionalStoresFromAltNames(r1, r0)     // Catch: java.security.cert.CertificateParsingException -> Le3 org.spongycastle.jce.provider.AnnotatedException -> Lec
            r2.addAll(r0)     // Catch: java.security.cert.CertificateParsingException -> Le3 org.spongycastle.jce.provider.AnnotatedException -> Lec
            java.util.HashSet r1 = new java.util.HashSet     // Catch: org.spongycastle.jce.provider.AnnotatedException -> Lec
            r1.<init>()     // Catch: org.spongycastle.jce.provider.AnnotatedException -> Lec
            org.spongycastle.jcajce.PKIXExtendedParameters r0 = r8.getBaseParameters()     // Catch: org.spongycastle.jce.provider.AnnotatedException -> Lda
            java.util.List r0 = r0.getCertStores()     // Catch: org.spongycastle.jce.provider.AnnotatedException -> Lda
            java.util.Collection r0 = org.spongycastle.jce.provider.CertPathValidatorUtilities.findIssuerCerts(r7, r0, r2)     // Catch: org.spongycastle.jce.provider.AnnotatedException -> Lda
            r1.addAll(r0)     // Catch: org.spongycastle.jce.provider.AnnotatedException -> Lda
            boolean r0 = r1.isEmpty()     // Catch: org.spongycastle.jce.provider.AnnotatedException -> Lec
            if (r0 != 0) goto Ld2
            java.util.Iterator r1 = r1.iterator()     // Catch: org.spongycastle.jce.provider.AnnotatedException -> Lec
        Lbf:
            boolean r0 = r1.hasNext()     // Catch: org.spongycastle.jce.provider.AnnotatedException -> Lec
            if (r0 == 0) goto Lef
            if (r5 != 0) goto Lef
            java.lang.Object r0 = r1.next()     // Catch: org.spongycastle.jce.provider.AnnotatedException -> Lec
            java.security.cert.X509Certificate r0 = (java.security.cert.X509Certificate) r0     // Catch: org.spongycastle.jce.provider.AnnotatedException -> Lec
            java.security.cert.CertPathBuilderResult r5 = r6.build(r0, r8, r9)     // Catch: org.spongycastle.jce.provider.AnnotatedException -> Lec
            goto Lbf
        Ld2:
            org.spongycastle.jce.provider.AnnotatedException r1 = new org.spongycastle.jce.provider.AnnotatedException     // Catch: org.spongycastle.jce.provider.AnnotatedException -> Lec
            java.lang.String r0 = "No issuer certificate for certificate in certification path found."
            r1.<init>(r0)     // Catch: org.spongycastle.jce.provider.AnnotatedException -> Lec
            throw r1     // Catch: org.spongycastle.jce.provider.AnnotatedException -> Lec
        Lda:
            r2 = move-exception
            org.spongycastle.jce.provider.AnnotatedException r1 = new org.spongycastle.jce.provider.AnnotatedException     // Catch: org.spongycastle.jce.provider.AnnotatedException -> Lec
            java.lang.String r0 = "Cannot find issuer certificate for certificate in certification path."
            r1.<init>(r0, r2)     // Catch: org.spongycastle.jce.provider.AnnotatedException -> Lec
            throw r1     // Catch: org.spongycastle.jce.provider.AnnotatedException -> Lec
        Le3:
            r2 = move-exception
            org.spongycastle.jce.provider.AnnotatedException r1 = new org.spongycastle.jce.provider.AnnotatedException     // Catch: org.spongycastle.jce.provider.AnnotatedException -> Lec
            java.lang.String r0 = "No additional X.509 stores can be added from certificate locations."
            r1.<init>(r0, r2)     // Catch: org.spongycastle.jce.provider.AnnotatedException -> Lec
            throw r1     // Catch: org.spongycastle.jce.provider.AnnotatedException -> Lec
        Lec:
            r0 = move-exception
            r6.certPathException = r0
        Lef:
            if (r5 != 0) goto Lf4
            r9.remove(r7)
        Lf4:
            return r5
        Lf5:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r0 = "Exception creating support classes."
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.spongycastle.jce.provider.PKIXCertPathBuilderSpi.build(java.security.cert.X509Certificate, org.spongycastle.jcajce.PKIXExtendedBuilderParameters, java.util.List):java.security.cert.CertPathBuilderResult");
    }
}
