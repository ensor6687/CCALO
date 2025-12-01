package com.twca.twid.crypto;

import android.os.SystemClock;
import android.support.v4.media.session.PlaybackStateCompat;
import com.google.android.gms.security.ProviderInstaller;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.security.Security;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.spongycastle.asn1.ASN1EncodableVector;
import org.spongycastle.asn1.ASN1Integer;
import org.spongycastle.asn1.ASN1ObjectIdentifier;
import org.spongycastle.asn1.ASN1OutputStream;
import org.spongycastle.asn1.ASN1Sequence;
import org.spongycastle.asn1.DERBitString;
import org.spongycastle.asn1.DEROctetString;
import org.spongycastle.asn1.DERSet;
import org.spongycastle.asn1.pkcs.CertificationRequest;
import org.spongycastle.asn1.pkcs.CertificationRequestInfo;
import org.spongycastle.asn1.pkcs.ContentInfo;
import org.spongycastle.asn1.pkcs.IssuerAndSerialNumber;
import org.spongycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.spongycastle.asn1.pkcs.SignedData;
import org.spongycastle.asn1.pkcs.SignerInfo;
import org.spongycastle.asn1.x500.RDN;
import org.spongycastle.asn1.x500.X500NameBuilder;
import org.spongycastle.asn1.x500.style.BCStyle;
import org.spongycastle.asn1.x500.style.IETFUtils;
import org.spongycastle.asn1.x509.AlgorithmIdentifier;
import org.spongycastle.asn1.x509.DisplayText;
import org.spongycastle.asn1.x509.Extension;
import org.spongycastle.asn1.x509.PolicyInformation;
import org.spongycastle.asn1.x509.PolicyQualifierId;
import org.spongycastle.asn1.x509.PolicyQualifierInfo;
import org.spongycastle.asn1.x509.SubjectPublicKeyInfo;
import org.spongycastle.asn1.x509.UserNotice;
import org.spongycastle.cert.X509CertificateHolder;
import org.spongycastle.cert.jcajce.JcaX509CertificateHolder;
import org.spongycastle.cms.CMSException;
import org.spongycastle.cms.CMSProcessableByteArray;
import org.spongycastle.cms.CMSSignedDataGenerator;
import org.spongycastle.cms.jcajce.JcaSignerInfoGeneratorBuilder;
import org.spongycastle.operator.ContentSigner;
import org.spongycastle.operator.OperatorCreationException;
import org.spongycastle.operator.jcajce.JcaContentSignerBuilder;
import org.spongycastle.operator.jcajce.JcaDigestCalculatorProviderBuilder;
import org.spongycastle.x509.extension.X509ExtensionUtil;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final Logger f166a;
    public static final Pattern b;
    public static final ExecutorService c;
    public static final g d;
    public static k e = null;

    static {
        Logger logger = LoggerFactory.getLogger((Class<?>) f.class);
        f166a = logger;
        b = Pattern.compile("(\\d+)\\.(\\d+)\\.(\\d+)\\.(\\d+)");
        e = null;
        if (g.b == null) {
            g.b = new g();
        }
        d = g.b;
        int iA = com.twca.twid.util.l.a() - 1;
        if (iA <= 0) {
            iA = 1;
        }
        logger.info("parallelism: {}", Integer.valueOf(iA));
        c = iA > 1 ? Executors.newFixedThreadPool(iA) : null;
    }

    public static i a(int i, String str, String str2) {
        k kVar = e;
        if (kVar != null) {
            return kVar.a(i, str, str2);
        }
        throw new IllegalStateException("缺少TWCA行動安控元件");
    }

    public static String a(X509Certificate x509Certificate) throws com.twca.android.crypto.a {
        DisplayText explicitText;
        byte[] extensionValue = x509Certificate.getExtensionValue(Extension.certificatePolicies.getId());
        if (extensionValue == null) {
            return null;
        }
        try {
            ASN1Sequence aSN1Sequence = ASN1Sequence.getInstance(X509ExtensionUtil.fromExtensionValue(extensionValue));
            for (int i = 0; i < aSN1Sequence.size(); i++) {
                ASN1Sequence policyQualifiers = PolicyInformation.getInstance(aSN1Sequence.getObjectAt(i)).getPolicyQualifiers();
                for (int i2 = 0; i2 < policyQualifiers.size(); i2++) {
                    PolicyQualifierInfo policyQualifierInfo = PolicyQualifierInfo.getInstance(policyQualifiers.getObjectAt(i2));
                    if (PolicyQualifierId.id_qt_unotice.equals(policyQualifierInfo.getPolicyQualifierId()) && (explicitText = UserNotice.getInstance(ASN1Sequence.getInstance(policyQualifierInfo.getQualifier())).getExplicitText()) != null) {
                        Matcher matcher = b.matcher(explicitText.getString());
                        if (matcher.find()) {
                            return matcher.group(1);
                        }
                    }
                }
            }
            return null;
        } catch (IOException e2) {
            throw new com.twca.android.crypto.a("parse certificate policies error", e2);
        }
    }

    public static X509Certificate a(byte[] bArr) {
        try {
            Iterator<? extends Certificate> it2 = CertificateFactory.getInstance("X.509", d.f167a).generateCertificates(new ByteArrayInputStream(bArr)).iterator();
            if (it2.hasNext()) {
                return (X509Certificate) it2.next();
            }
            return null;
        } catch (CertificateException e2) {
            throw new com.twca.android.crypto.a(e2);
        }
    }

    public static CertificationRequest a(CertificationRequestInfo certificationRequestInfo, byte[] bArr) {
        return new CertificationRequest(certificationRequestInfo, new AlgorithmIdentifier(new ASN1ObjectIdentifier("1.2.840.10045.4.3.2")), new DERBitString(bArr));
    }

    public static CertificationRequestInfo a(String str, PublicKey publicKey) {
        return new CertificationRequestInfo(new X500NameBuilder().addRDN(new ASN1ObjectIdentifier("2.5.4.3"), str).build(), SubjectPublicKeyInfo.getInstance(publicKey.getEncoded()), new DERSet());
    }

    public static byte[] a(CertificationRequestInfo certificationRequestInfo) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        try {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    new ASN1OutputStream(byteArrayOutputStream).writeObject(certificationRequestInfo);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    com.twca.android.util.c.a(byteArrayOutputStream);
                    return byteArray;
                } catch (IOException unused) {
                    throw new com.twca.android.crypto.a("prepare csr sign data error.");
                } catch (Throwable th) {
                    th = th;
                    com.twca.android.util.c.a(byteArrayOutputStream);
                    throw th;
                }
            } catch (IOException unused2) {
            }
        } catch (Throwable th2) {
            th = th2;
            byteArrayOutputStream = null;
        }
    }

    public static Long b(byte[] bArr) {
        boolean[] keyUsage = a(bArr).getKeyUsage();
        if (keyUsage == null) {
            return null;
        }
        long j = keyUsage[0] ? 128L : 0L;
        if (keyUsage[1]) {
            j |= 64;
        }
        if (keyUsage[2]) {
            j |= 32;
        }
        if (keyUsage[3]) {
            j |= 16;
        }
        if (keyUsage[4]) {
            j |= 8;
        }
        if (keyUsage[5]) {
            j |= 4;
        }
        if (keyUsage[6]) {
            j |= 2;
        }
        if (keyUsage[7]) {
            j |= 1;
        }
        if (keyUsage[8]) {
            j |= PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID;
        }
        return Long.valueOf(j);
    }

    public static String b(String str) {
        if (str.startsWith("C=")) {
            return str;
        }
        String[] strArrSplit = str.split("(?<!\\\\),");
        StringBuilder sb = new StringBuilder(str.length());
        for (int length = strArrSplit.length - 1; length >= 0; length--) {
            if (length != strArrSplit.length - 1) {
                sb.append(',');
            }
            sb.append(strArrSplit[length]);
        }
        return sb.toString();
    }

    public static h a(String str) throws com.twca.android.crypto.a {
        try {
            X509Certificate x509CertificateA = a(com.twca.android.util.b.a(str));
            if (x509CertificateA == null) {
                throw new com.twca.android.crypto.a("Invalid cert data");
            }
            h hVar = new h();
            try {
                String string = x509CertificateA.getSerialNumber().toString(16);
                if (string.length() % 2 == 1) {
                    string = "0".concat(string);
                }
                hVar.b = string;
                JcaX509CertificateHolder jcaX509CertificateHolder = new JcaX509CertificateHolder(x509CertificateA);
                RDN[] rDNs = jcaX509CertificateHolder.getSubject().getRDNs(BCStyle.CN);
                hVar.f168a = rDNs.length > 0 ? IETFUtils.valueToString(rDNs[0].getFirst().getValue()) : null;
                hVar.e = b(jcaX509CertificateHolder.getIssuer().toString());
                hVar.f = b(jcaX509CertificateHolder.getSubject().toString());
                hVar.c = x509CertificateA.getNotBefore();
                hVar.d = x509CertificateA.getNotAfter();
                hVar.g = a(x509CertificateA);
                return hVar;
            } catch (Exception e2) {
                throw new com.twca.android.crypto.a("Cert field unavailable: ", e2);
            }
        } catch (IllegalArgumentException e3) {
            throw new com.twca.android.crypto.a("Invalid Base64 data", e3);
        }
    }

    public static ArrayList a(String str, String str2, List list, a aVar) throws BadPaddingException, NoSuchPaddingException, InterruptedException, IllegalBlockSizeException, NoSuchAlgorithmException, SignatureException, InvalidKeyException, com.twca.android.crypto.a, InvalidAlgorithmParameterException {
        long jElapsedRealtime;
        Logger logger = f166a;
        if (logger.isDebugEnabled()) {
            logger.debug("start sign pkcs1");
            jElapsedRealtime = SystemClock.elapsedRealtime();
        } else {
            jElapsedRealtime = 0;
        }
        PrivateKey privateKeyA = j.a(str, str2);
        ArrayList arrayList = new ArrayList(Collections.nCopies(list.size(), null));
        int i = 0;
        if (c != null && list.size() >= 4) {
            logger.debug("parallel sign of size: {}", Integer.valueOf(list.size()));
            b bVar = new b(privateKeyA, aVar);
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < list.size(); i2++) {
                arrayList2.add(new c(bVar, (byte[]) list.get(i2)));
            }
            try {
                List listInvokeAll = c.invokeAll(arrayList2);
                while (i < listInvokeAll.size()) {
                    arrayList.set(i, (byte[]) ((Future) listInvokeAll.get(i)).get());
                    i++;
                }
            } catch (InterruptedException e2) {
                throw new com.twca.android.crypto.a("sign pkcs1 interrupted", e2);
            } catch (ExecutionException e3) {
                if (e3.getCause() == null || !(e3.getCause() instanceof com.twca.android.crypto.a)) {
                    throw new com.twca.android.crypto.a("sign pkcs1 error", e3);
                }
                throw ((com.twca.android.crypto.a) e3.getCause());
            }
        } else {
            try {
                String str3 = aVar.b == 0 ? "SHA1WithRSA" : "SHA256WithRSA";
                Provider provider = Security.getProvider(ProviderInstaller.PROVIDER_NAME);
                if (provider == null) {
                    provider = d.f167a;
                }
                logger.debug("jca signature provider: {}", provider);
                Signature signature = Signature.getInstance(str3, provider);
                signature.initSign(privateKeyA);
                while (i < list.size()) {
                    try {
                        signature.update((byte[]) list.get(i));
                        arrayList.set(i, signature.sign());
                        i++;
                    } catch (SignatureException e4) {
                        throw new com.twca.android.crypto.a("sign pkcs1 error", e4);
                    }
                }
            } catch (InvalidKeyException | NoSuchAlgorithmException e5) {
                throw new com.twca.android.crypto.a("create signature error", e5);
            }
        }
        Logger logger2 = f166a;
        if (logger2.isDebugEnabled()) {
            logger2.debug("end sign pkcs1: {} ms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        }
        return arrayList;
    }

    public static ArrayList a(String str, String str2, byte[] bArr, List list, a aVar) throws BadPaddingException, NoSuchPaddingException, InterruptedException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, com.twca.android.crypto.a, InvalidAlgorithmParameterException {
        long jElapsedRealtime;
        Logger logger = f166a;
        if (logger.isDebugEnabled()) {
            logger.debug("start sign pkcs7");
            jElapsedRealtime = SystemClock.elapsedRealtime();
        } else {
            jElapsedRealtime = 0;
        }
        PrivateKey privateKeyA = j.a(str, str2);
        try {
            X509CertificateHolder x509CertificateHolder = new X509CertificateHolder(a(bArr).getEncoded());
            ArrayList arrayList = new ArrayList(Collections.nCopies(list.size(), null));
            int i = 0;
            if (c != null && list.size() >= 4) {
                logger.debug("parallel sign of size: {}", Integer.valueOf(list.size()));
                d dVar = new d(privateKeyA, aVar);
                ArrayList arrayList2 = new ArrayList();
                for (int i2 = 0; i2 < list.size(); i2++) {
                    arrayList2.add(new e(dVar, x509CertificateHolder, (byte[]) list.get(i2), aVar));
                }
                try {
                    List listInvokeAll = c.invokeAll(arrayList2);
                    while (i < listInvokeAll.size()) {
                        arrayList.set(i, (byte[]) ((Future) listInvokeAll.get(i)).get());
                        i++;
                    }
                } catch (InterruptedException e2) {
                    throw new com.twca.android.crypto.a("sign pkcs7 interrupted", e2);
                } catch (ExecutionException e3) {
                    if (e3.getCause() == null || !(e3.getCause() instanceof com.twca.android.crypto.a)) {
                        throw new com.twca.android.crypto.a("sign pkcs7 error", e3);
                    }
                    throw ((com.twca.android.crypto.a) e3.getCause());
                }
            } else {
                try {
                    String str3 = aVar.b == 0 ? "SHA1WithRSA" : "SHA256WithRSA";
                    Provider provider = Security.getProvider(ProviderInstaller.PROVIDER_NAME);
                    if (provider == null) {
                        provider = d.f167a;
                    }
                    logger.debug("content signer provider: {}", provider);
                    ContentSigner contentSignerBuild = new JcaContentSignerBuilder(str3).setProvider(provider).build(privateKeyA);
                    while (i < list.size()) {
                        arrayList.set(i, a(contentSignerBuild, x509CertificateHolder, (byte[]) list.get(i), aVar));
                        i++;
                    }
                } catch (OperatorCreationException e4) {
                    throw new com.twca.android.crypto.a("sign pkcs7 error", e4);
                }
            }
            Logger logger2 = f166a;
            if (logger2.isDebugEnabled()) {
                logger2.debug("end sign pkcs7: {} ms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
            return arrayList;
        } catch (IOException | CertificateEncodingException e5) {
            throw new com.twca.android.crypto.a("sign pkcs7 error", e5);
        }
    }

    public static byte[] a(ContentSigner contentSigner, X509CertificateHolder x509CertificateHolder, byte[] bArr, a aVar) throws com.twca.android.crypto.a {
        try {
            Provider provider = Security.getProvider(ProviderInstaller.PROVIDER_NAME);
            if (provider == null) {
                provider = d.f167a;
            }
            CMSProcessableByteArray cMSProcessableByteArray = new CMSProcessableByteArray(bArr);
            CMSSignedDataGenerator cMSSignedDataGenerator = new CMSSignedDataGenerator();
            cMSSignedDataGenerator.addSignerInfoGenerator(new JcaSignerInfoGeneratorBuilder(new JcaDigestCalculatorProviderBuilder().setProvider(provider).build()).setDirectSignature(true).build(contentSigner, x509CertificateHolder));
            cMSSignedDataGenerator.addCertificate(x509CertificateHolder);
            return cMSSignedDataGenerator.generate(cMSProcessableByteArray, !aVar.f161a).toASN1Structure().getEncoded("DER");
        } catch (IOException | CMSException | OperatorCreationException e2) {
            throw new com.twca.android.crypto.a("sign pkcs7 error", e2);
        }
    }

    public static byte[] a(Signature signature, byte[] bArr, byte[] bArr2, a aVar) throws SignatureException, com.twca.android.crypto.a {
        long jElapsedRealtime;
        Logger logger = f166a;
        long jElapsedRealtime2 = 0;
        if (logger.isDebugEnabled()) {
            logger.debug("start signPkcs7HW");
            jElapsedRealtime = SystemClock.elapsedRealtime();
        } else {
            jElapsedRealtime = 0;
        }
        try {
            X509Certificate x509CertificateA = a(bArr);
            if (logger.isDebugEnabled()) {
                logger.debug("start signHW");
                jElapsedRealtime2 = SystemClock.elapsedRealtime();
            }
            try {
                signature.update(bArr2);
                byte[] bArrSign = signature.sign();
                logger.info("signHW: {}", com.twca.android.util.b.b(bArrSign));
                if (logger.isDebugEnabled()) {
                    logger.debug("end signHW: {} ms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime2));
                }
                DEROctetString dEROctetString = new DEROctetString(bArrSign);
                org.spongycastle.asn1.x509.Certificate certificate = org.spongycastle.asn1.x509.Certificate.getInstance(x509CertificateA.getEncoded());
                SignerInfo signerInfo = new SignerInfo(new ASN1Integer(1L), new IssuerAndSerialNumber(certificate.getIssuer(), certificate.getSerialNumber().getValue()), new AlgorithmIdentifier(new ASN1ObjectIdentifier("2.16.840.1.101.3.4.2.1")), null, new AlgorithmIdentifier(new ASN1ObjectIdentifier("1.2.840.10045.4.3.2")), dEROctetString, null);
                ContentInfo contentInfo = new ContentInfo(PKCSObjectIdentifiers.data, aVar.f161a ? null : new DEROctetString(bArr2));
                ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector();
                aSN1EncodableVector.add(certificate);
                ASN1EncodableVector aSN1EncodableVector2 = new ASN1EncodableVector();
                aSN1EncodableVector2.add(new AlgorithmIdentifier(new ASN1ObjectIdentifier("2.16.840.1.101.3.4.2.1")));
                ASN1EncodableVector aSN1EncodableVector3 = new ASN1EncodableVector();
                aSN1EncodableVector3.add(signerInfo);
                byte[] encoded = new ContentInfo(PKCSObjectIdentifiers.signedData, new SignedData(new ASN1Integer(1L), new DERSet(aSN1EncodableVector2), contentInfo, new DERSet(aSN1EncodableVector), null, new DERSet(aSN1EncodableVector3))).getEncoded();
                if (logger.isDebugEnabled()) {
                    logger.debug("end signPkcs7HW: {} ms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
                }
                return encoded;
            } catch (SignatureException e2) {
                throw new com.twca.android.crypto.a("signHW error", e2);
            }
        } catch (Exception e3) {
            throw new com.twca.android.crypto.a("signPkcs7HW error (packP7)", e3);
        }
    }
}
