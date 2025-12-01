package com.twca.twid.util;

import android.content.Context;
import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyInfo;
import android.security.keystore.KeyPermanentlyInvalidatedException;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.util.Base64;
import com.google.android.gms.stats.CodePackage;
import com.silkimen.http.HttpRequest;
import com.twca.twid.client.e0;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.cert.CertificateException;
import java.security.spec.ECGenParameterSpec;
import java.util.HashMap;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class a {
    public static final Logger b = LoggerFactory.getLogger((Class<?>) a.class);
    public static final String c = "TWID-DeviceBound";
    public static final String d = "TWID-DeviceBound-2";
    public static final String[] e = {"TWID-DeviceBound", "TWID-DeviceBound-2"};
    public static a f = null;

    /* renamed from: a, reason: collision with root package name */
    public final KeyStore f194a;

    public a() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            this.f194a = keyStore;
            keyStore.load(null);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static a a() {
        if (f == null) {
            f = new a();
        }
        return f;
    }

    public static boolean b(String str) {
        b.info("do isKeyLabelValid[{}].", str);
        for (String str2 : e) {
            if (TextUtils.equals(str2, str)) {
                return false;
            }
        }
        return true;
    }

    public final String a(Context context, String str) throws Exception {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        a(context);
        try {
            Logger logger = b;
            String str2 = d;
            logger.info("decByDeviceBoundKey. alias: {} with AndroidVersion >= M", str2);
            SecretKey secretKey = ((KeyStore.SecretKeyEntry) this.f194a.getEntry(str2, null)).getSecretKey();
            Cipher cipher = Cipher.getInstance(new String(Base64.decode("QUVTL0dDTS9Ob1BhZGRpbmc=", 0)));
            String[] strArrSplit = str.split(",");
            cipher.init(2, secretKey, new GCMParameterSpec(Integer.valueOf(strArrSplit[0]).intValue(), Base64.decode(strArrSplit[1], 0)));
            return new String(cipher.doFinal(Base64.decode(strArrSplit[2], 0)));
        } catch (Exception e2) {
            b.error("", (Throwable) e2);
            throw e2;
        }
    }

    public final PublicKey a(String str) throws com.twca.android.crypto.a {
        try {
            if (!b(str)) {
                b.info("key label invalid");
                e0 e0Var = e0.OK;
                throw new com.twca.android.crypto.a(String.valueOf(5005));
            }
            if (this.f194a.containsAlias(str)) {
                return this.f194a.getCertificate(str).getPublicKey();
            }
            b.info("key already exist");
            e0 e0Var2 = e0.OK;
            throw new com.twca.android.crypto.a(String.valueOf(5060));
        } catch (com.twca.android.crypto.a e2) {
            throw e2;
        } catch (Exception e3) {
            b.error("", (Throwable) e3);
            e0 e0Var3 = e0.OK;
            throw new com.twca.android.crypto.a(String.valueOf(5060));
        }
    }

    public final PublicKey a(String str, boolean z) throws NoSuchAlgorithmException, com.twca.android.crypto.a, KeyStoreException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyInfo keyInfo;
        Logger logger;
        try {
            Logger logger2 = b;
            logger2.info("do generateEccCertKey[{}] isBio: {}.", str, Boolean.valueOf(z));
            if (!b(str)) {
                logger2.info("key label invalid");
                e0 e0Var = e0.OK;
                throw new com.twca.android.crypto.a(String.valueOf(5005));
            }
            if (this.f194a.containsAlias(str)) {
                logger2.info("key already exist");
                e0 e0Var2 = e0.OK;
                throw new com.twca.android.crypto.a(String.valueOf(5101));
            }
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("EC", "AndroidKeyStore");
            keyPairGenerator.initialize(new KeyGenParameterSpec.Builder(str, 12).setAlgorithmParameterSpec(new ECGenParameterSpec("secp256r1")).setDigests("SHA-256", "SHA-384", "SHA-512").setUserAuthenticationRequired(z).build());
            KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
            PrivateKey privateKey = keyPairGenerateKeyPair.getPrivate();
            try {
                keyInfo = (KeyInfo) KeyFactory.getInstance(privateKey.getAlgorithm(), "AndroidKeyStore").getKeySpec(privateKey, KeyInfo.class);
            } catch (Exception unused) {
                keyInfo = null;
            }
            if (keyInfo.isInsideSecureHardware()) {
                return keyPairGenerateKeyPair.getPublic();
            }
            try {
                logger = b;
                logger.info("do deleteCertKey[{}].", str);
            } catch (Exception e2) {
                b.error("", (Throwable) e2);
            }
            if (!b(str)) {
                logger.info("key label invalid");
                e0 e0Var3 = e0.OK;
                throw new com.twca.android.crypto.a(String.valueOf(5005));
            }
            if (this.f194a.containsAlias(str)) {
                this.f194a.deleteEntry(str);
            }
            logger2.info("device does not have hardware-backend support");
            e0 e0Var4 = e0.OK;
            throw new com.twca.android.crypto.a(String.valueOf(3009));
        } catch (com.twca.android.crypto.a e3) {
            throw e3;
        } catch (Exception e4) {
            b.error("", (Throwable) e4);
            e0 e0Var5 = e0.OK;
            throw new com.twca.android.crypto.a(String.valueOf(5077));
        }
    }

    public final void a(Context context) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        try {
            KeyStore keyStore = this.f194a;
            String str = d;
            if (keyStore.containsAlias(str)) {
                return;
            }
            Logger logger = b;
            logger.info("createNewKey. alias: {}", str);
            logger.info("createNewKey. alias: {} with AndroidVersion >= M", str);
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
            keyGenerator.init(new KeyGenParameterSpec.Builder(str, 3).setBlockModes(CodePackage.GCM, "CTR").setEncryptionPaddings("NoPadding", "PKCS7Padding").setKeySize(256).build());
            keyGenerator.generateKey();
            logger.info("createNewKey. alias: {} with AndroidVersion >= M done.", str);
        } catch (Exception e2) {
            b.error("", (Throwable) e2);
        }
    }

    public final String b(Context context, String str) throws Exception {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        a(context);
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                PrivateKey privateKey = (PrivateKey) this.f194a.getKey(c, null);
                Cipher cipher = Cipher.getInstance(new String(Base64.decode("UlNBL0VDQi9QS0NTMVBhZGRpbmc=", 0)));
                cipher.init(2, privateKey);
                return new String(cipher.doFinal(Base64.decode(str, 0)));
            }
            PrivateKey privateKey2 = ((KeyStore.PrivateKeyEntry) this.f194a.getEntry(c, null)).getPrivateKey();
            Cipher cipher2 = Cipher.getInstance(new String(Base64.decode("UlNBL0VDQi9QS0NTMVBhZGRpbmc=", 0)));
            cipher2.init(2, privateKey2);
            return new String(cipher2.doFinal(Base64.decode(str, 0)));
        } catch (Exception e2) {
            b.error("", (Throwable) e2);
            throw e2;
        }
    }

    public final String c(Context context, String str) throws Exception {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        a(context);
        try {
            Logger logger = b;
            String str2 = d;
            logger.info("encByDeviceBoundKey. alias: {} with AndroidVersion >= M", str2);
            SecretKey secretKey = ((KeyStore.SecretKeyEntry) this.f194a.getEntry(str2, null)).getSecretKey();
            Cipher cipher = Cipher.getInstance(new String(Base64.decode("QUVTL0dDTS9Ob1BhZGRpbmc=", 0)));
            cipher.init(1, secretKey);
            String strEncodeToString = Base64.encodeToString(cipher.doFinal(str.getBytes(HttpRequest.CHARSET_UTF8)), 0);
            GCMParameterSpec gCMParameterSpec = (GCMParameterSpec) cipher.getParameters().getParameterSpec(GCMParameterSpec.class);
            return gCMParameterSpec.getTLen() + "," + Base64.encodeToString(gCMParameterSpec.getIV(), 0) + "," + strEncodeToString;
        } catch (Exception e2) {
            b.error("", (Throwable) e2);
            throw e2;
        }
    }

    public final HashMap a(long j, String str) throws NoSuchAlgorithmException, InvalidKeyException, com.twca.android.crypto.a {
        try {
            Logger logger = b;
            logger.info("do prepareSignature[{}].", str);
            if (!b(str)) {
                logger.info("key label invalid");
                e0 e0Var = e0.OK;
                throw new com.twca.android.crypto.a(String.valueOf(5005));
            }
            if (!this.f194a.containsAlias(str)) {
                logger.info("key not found");
                e0 e0Var2 = e0.OK;
                throw new com.twca.android.crypto.a(String.valueOf(5060));
            }
            Signature signature = Signature.getInstance((j & PlaybackStateCompat.ACTION_PLAY_FROM_URI) == PlaybackStateCompat.ACTION_PLAY_FROM_URI ? "SHA256withECDSA" : "SHA1withECDSA");
            KeyInfo keyInfo = null;
            PrivateKey privateKey = (PrivateKey) this.f194a.getKey(str, null);
            signature.initSign(privateKey);
            try {
                keyInfo = (KeyInfo) KeyFactory.getInstance(privateKey.getAlgorithm(), "AndroidKeyStore").getKeySpec(privateKey, KeyInfo.class);
            } catch (Exception unused) {
            }
            HashMap map = new HashMap();
            map.put("signature", signature);
            map.put("isUserAuthenticationRequired", Boolean.valueOf(keyInfo.isUserAuthenticationRequired()));
            return map;
        } catch (com.twca.android.crypto.a e2) {
            throw e2;
        } catch (Exception e3) {
            b.error("", (Throwable) e3);
            if (e3 instanceof KeyPermanentlyInvalidatedException) {
                e0 e0Var3 = e0.OK;
                throw new com.twca.android.crypto.a(String.valueOf(5075));
            }
            e0 e0Var4 = e0.OK;
            throw new com.twca.android.crypto.a(String.valueOf(5061));
        }
    }
}
