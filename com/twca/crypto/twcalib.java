package com.twca.crypto;

import android.content.Context;
import android.util.Base64;
import android.util.Log;
import com.silkimen.http.HttpRequest;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPublicKey;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.TimeZone;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class twcalib extends JniComponent {
    public static boolean fLoad = false;
    public static String libName = "twcajniV10161U20250414";
    private static Date today = new Date();
    private static List<String> tradeHistory = new ArrayList();
    private static boolean verified = false;
    public static String verifyTokenCode = null;
    private HashMap<String, String> p7VerifyInfo;
    private String delimeter = ":";
    private String twcaPublicKey = "";
    private String twcaPrivateKey = "";
    public int TWCA_ERROR_GENKEY = 32769;
    public int TWCA_ERROR_CREATECSR = 32770;
    public int TWCA_ERROR_NOASSETSFILE = 36865;
    public int TWCA_ERROR_OTHER = 36866;
    public int TWCA_ERROR_WRITEFILE = 36867;
    public int TWCA_ERROR_LOADJNI = 36868;
    public final int TWCASystemTimeZone = 99;

    private native int MakePKCS10(byte[] var1, byte[] var2, byte[] var3, byte[] var4, byte[] var5, byte[] var6, byte[] var7, byte[] var8, int var9, String var10, String var11);

    public native int ChangePIN(String b64data, String oldPIN, String newPIN);

    public native int ImportCert(String b64Keydata, String UserPIN, String b64Cert, int retKeySetSize);

    public native int ImportCertEcc(String b64Keydata, String UserPIN, String b64Cert, int retKeySetSize);

    public native int LoadEccP12(String b64Keydata, String UserPIN);

    public native int LoadRSAKey(String b64Keydata, String UserPIN);

    public native int MakeCSREcc(String CN, String UserPIN);

    public native int MakeCSRc(int KeySize, String CN, String UserPIN);

    public native int PKCS1NoPaddingVerify(byte[] source, String base64Signature, String base64Cert);

    public native int PKCS1Sign(byte[] source);

    public native int PKCS1SignECDSA(byte[] source);

    public native int PKCS1SignFromHash(byte[] source);

    public native int PKCS1Verify(byte[] source, String base64Signature, String base64Cert);

    public native int PKCS7Sign(byte[] source, int flag);

    public native int PKCS7SignECDSA(byte[] source, int flag);

    public native int PKCS7VerifyAndDecrypt(byte[] cipher, String rootThumbs);

    public native int ParseX509Cert(String base64Cert);

    public native int ResetKey();

    public native byte[] aes256CBCEnc(byte[] plain, byte[] key, byte[] iv);

    public native int authentication(String authenB64);

    public native int generateSessionKey(String base64PublicKey);

    public native String getCN();

    public native String getCSR();

    public native String getCert();

    public native String getCertPolicyOID();

    public native byte[] getDecryptedPlain();

    public native int getHashType();

    public native String getHexSN();

    public native String getIssuer();

    public native String getKeySet();

    public native String getNotafter();

    public native String getNotbefore();

    public native String getP7Signature();

    public native String getSN();

    public native byte[] getSessionDecryptData();

    public native String getSessionEncryptData();

    public native String getSessionKey();

    public native String getSignature();

    public native String getSubject();

    public native String getVersion();

    public native int importSessionKey(String base64PrivateKey, String base64EncSessionKey);

    public native int parseEccCert(String base64Cert);

    public native int sessionDecrypt(String base64EncData);

    public native int sessionEncrypt(byte[] plain);

    public native int setHashType(int hashType);

    public native byte[] sha1(byte[] input);

    public native byte[] sha2(byte[] input, int is224);

    public int Load(Context context) {
        if (JniComponent.libraryFound) {
            return 0;
        }
        return this.TWCA_ERROR_LOADJNI;
    }

    public String getLibName() {
        return libName;
    }

    public int PKCS1Sign(String source) {
        return PKCS1Sign(source.getBytes());
    }

    public String getNotbeforeLocalTime(int timeZone) {
        return formateTimeToTimeZone(getNotbefore(), timeZone);
    }

    public String getNotafterLocalTime(int timeZone) {
        return formateTimeToTimeZone(getNotafter(), timeZone);
    }

    public int MakeCSR(int KeySize, String CN, String UserPIN) throws Exception {
        try {
            try {
                KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
                keyPairGenerator.initialize(KeySize);
                boolean z = false;
                RSAPrivateCrtKey rSAPrivateCrtKey = null;
                int i = 0;
                while (true) {
                    if (i >= 10) {
                        break;
                    }
                    KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
                    rSAPrivateCrtKey = (RSAPrivateCrtKey) keyPairGenerateKeyPair.getPrivate();
                    if (((RSAPublicKey) keyPairGenerateKeyPair.getPublic()).getModulus().bitLength() == KeySize) {
                        z = true;
                        break;
                    }
                    i++;
                }
                if (z) {
                    return MakePKCS10(rSAPrivateCrtKey.getModulus().toByteArray(), rSAPrivateCrtKey.getPublicExponent().toByteArray(), rSAPrivateCrtKey.getPrivateExponent().toByteArray(), rSAPrivateCrtKey.getPrimeP().toByteArray(), rSAPrivateCrtKey.getPrimeQ().toByteArray(), rSAPrivateCrtKey.getPrimeExponentP().toByteArray(), rSAPrivateCrtKey.getPrimeExponentQ().toByteArray(), rSAPrivateCrtKey.getCrtCoefficient().toByteArray(), KeySize, CN, UserPIN);
                }
                throw new Exception("Genkey retrys more than ten times");
            } catch (Exception e) {
                Log.d("TWCA", "MakeCSR Exception," + e.getMessage());
                return this.TWCA_ERROR_GENKEY;
            }
        } catch (Exception e2) {
            Log.d("TWCA", "MakeCSR Exception," + e2.getMessage());
            return this.TWCA_ERROR_CREATECSR;
        }
    }

    public int generateTwcaKeyPair(int KeySize) throws NoSuchAlgorithmException {
        try {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
            keyPairGenerator.initialize(KeySize);
            KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
            RSAPublicKey rSAPublicKey = (RSAPublicKey) keyPairGenerateKeyPair.getPublic();
            RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) keyPairGenerateKeyPair.getPrivate();
            String strMakePublicKey = makePublicKey(rSAPublicKey, 1);
            this.twcaPublicKey = strMakePublicKey;
            if ("".equals(strMakePublicKey)) {
                Log.d("TWCA", "makePublicKey Fail");
                return this.TWCA_ERROR_GENKEY;
            }
            String strMakePrivateKey = makePrivateKey(rSAPrivateCrtKey, 1);
            this.twcaPrivateKey = strMakePrivateKey;
            if (!"".equals(strMakePrivateKey)) {
                return 0;
            }
            Log.d("TWCA", "makePrivateKey Fail");
            return this.TWCA_ERROR_GENKEY;
        } catch (Exception e) {
            Log.e("TWCA", "generateTwcaKeyPair Exception", e);
            return this.TWCA_ERROR_GENKEY;
        }
    }

    public String getTwcaPublicKey() {
        return this.twcaPublicKey;
    }

    public String getTwcaPrivateKey() {
        return this.twcaPrivateKey;
    }

    private String makePublicKey(RSAPublicKey pubKey, int keyFormat) throws Exception {
        String strTrim;
        if (keyFormat == 0) {
            return new String(Base64.encode(pubKey.getEncoded(), 0), HttpRequest.CHARSET_UTF8).trim();
        }
        byte[] byteArray = pubKey.getModulus().toByteArray();
        byte[] byteArray2 = pubKey.getPublicExponent().toByteArray();
        String strTrim2 = new String(Base64.encode(byteArray, 0), HttpRequest.CHARSET_UTF8).trim();
        if (strTrim2 == null || "".equals(strTrim2) || (strTrim = new String(Base64.encode(byteArray2, 0), HttpRequest.CHARSET_UTF8).trim()) == null || "".equals(strTrim)) {
            return "";
        }
        return strTrim2 + this.delimeter + strTrim;
    }

    private String makePrivateKey(RSAPrivateCrtKey priKey, int keyFormat) throws Exception {
        if (keyFormat == 0) {
            return new String(Base64.encode(priKey.getEncoded(), 0), HttpRequest.CHARSET_UTF8).trim();
        }
        byte[] byteArray = priKey.getModulus().toByteArray();
        byte[] byteArray2 = priKey.getPublicExponent().toByteArray();
        byte[] byteArray3 = priKey.getPrivateExponent().toByteArray();
        byte[] byteArray4 = priKey.getPrimeP().toByteArray();
        byte[] byteArray5 = priKey.getPrimeQ().toByteArray();
        byte[] byteArray6 = priKey.getPrimeExponentP().toByteArray();
        byte[] byteArray7 = priKey.getPrimeExponentQ().toByteArray();
        byte[] byteArray8 = priKey.getCrtCoefficient().toByteArray();
        String str = new String(Base64.encode(byteArray, 0), HttpRequest.CHARSET_UTF8);
        if ("".equals(str)) {
            return "";
        }
        String str2 = new String(Base64.encode(byteArray2, 0), HttpRequest.CHARSET_UTF8);
        if ("".equals(str2)) {
            return "";
        }
        String str3 = new String(Base64.encode(byteArray3, 0), HttpRequest.CHARSET_UTF8);
        if ("".equals(str3)) {
            return "";
        }
        String str4 = new String(Base64.encode(byteArray4, 0), HttpRequest.CHARSET_UTF8);
        if ("".equals(str4)) {
            return "";
        }
        String str5 = new String(Base64.encode(byteArray5, 0), HttpRequest.CHARSET_UTF8);
        if ("".equals(str5)) {
            return "";
        }
        String str6 = new String(Base64.encode(byteArray6, 0), HttpRequest.CHARSET_UTF8);
        if ("".equals(str6)) {
            return "";
        }
        String str7 = new String(Base64.encode(byteArray7, 0), HttpRequest.CHARSET_UTF8);
        if ("".equals(str7)) {
            return "";
        }
        String str8 = new String(Base64.encode(byteArray8, 0), HttpRequest.CHARSET_UTF8);
        if ("".equals(str8)) {
            return "";
        }
        return str + this.delimeter + str2 + this.delimeter + str3 + this.delimeter + str4 + this.delimeter + str5 + this.delimeter + str6 + this.delimeter + str7 + this.delimeter + str8;
    }

    private String formateTimeToTimeZone(String timeString, int timeZone) throws Exception {
        try {
            if (Math.abs(timeZone) > 24 && timeZone != 99) {
                throw new Exception("Time Zone out of bounds");
            }
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss");
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            Date date = simpleDateFormat.parse(timeString);
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyyMMddHHmmss");
            if (timeZone == 99) {
                simpleDateFormat2.setTimeZone(TimeZone.getDefault());
            } else {
                simpleDateFormat2.setTimeZone(TimeZone.getTimeZone((timeZone >= 0 ? new StringBuilder("GMT+").append(timeZone) : new StringBuilder("GMT").append(timeZone)).toString()));
            }
            return simpleDateFormat2.format(date);
        } catch (Exception e) {
            Log.e("TWCA", "getLocalTime Exception", e);
            return "";
        }
    }
}
