package com.twca.crypto2;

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
import java.util.TimeZone;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class twcalib extends a {
    public static boolean fLoad = false;
    public static String verifyTokenCode = null;

    /* renamed from: a, reason: collision with root package name */
    public final String f51a = "TWCA_MoblieCrypto";
    public final String b = ":";
    public String c = "";
    public String d = "";
    public int TWCA_ERROR_GENKEY = 32769;
    public int TWCA_ERROR_CREATECSR = 32770;
    public int TWCA_ERROR_NOASSETSFILE = 36865;
    public int TWCA_ERROR_OTHER = 36866;
    public int TWCA_ERROR_WRITEFILE = 36867;
    public int TWCA_ERROR_LOADJNI = 36868;
    public final int TWCASystemTimeZone = 99;

    static {
        new Date();
        new ArrayList();
    }

    private native int MakePKCS10(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6, byte[] bArr7, byte[] bArr8, int i, String str, String str2);

    public static String a(String str, int i) throws Exception {
        TimeZone timeZone;
        try {
            if (Math.abs(i) > 24 && i != 99) {
                throw new Exception("Time Zone out of bounds");
            }
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss");
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            Date date = simpleDateFormat.parse(str);
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyyMMddHHmmss");
            if (i == 99) {
                timeZone = TimeZone.getDefault();
            } else {
                timeZone = TimeZone.getTimeZone((i >= 0 ? new StringBuilder("GMT+") : new StringBuilder("GMT")).append(i).toString());
            }
            simpleDateFormat2.setTimeZone(timeZone);
            return simpleDateFormat2.format(date);
        } catch (Exception e) {
            Log.e("TWCA", "getLocalTime Exception", e);
            return "";
        }
    }

    public native int ChangePIN(String str, String str2, String str3);

    public native int ImportCert(String str, String str2, String str3, int i);

    public native int ImportCertEcc(String str, String str2, String str3, int i);

    public int Load(Context context) {
        if (a.libraryFound) {
            return 0;
        }
        return this.TWCA_ERROR_LOADJNI;
    }

    public native int LoadEccP12(String str, String str2);

    public native int LoadRSAKey(String str, String str2);

    public int MakeCSR(int i, String str, String str2) throws Exception {
        try {
            try {
                KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
                keyPairGenerator.initialize(i);
                boolean z = false;
                RSAPrivateCrtKey rSAPrivateCrtKey = null;
                int i2 = 0;
                while (true) {
                    if (i2 >= 10) {
                        break;
                    }
                    KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
                    rSAPrivateCrtKey = (RSAPrivateCrtKey) keyPairGenerateKeyPair.getPrivate();
                    if (((RSAPublicKey) keyPairGenerateKeyPair.getPublic()).getModulus().bitLength() == i) {
                        z = true;
                        break;
                    }
                    i2++;
                }
                if (z) {
                    return MakePKCS10(rSAPrivateCrtKey.getModulus().toByteArray(), rSAPrivateCrtKey.getPublicExponent().toByteArray(), rSAPrivateCrtKey.getPrivateExponent().toByteArray(), rSAPrivateCrtKey.getPrimeP().toByteArray(), rSAPrivateCrtKey.getPrimeQ().toByteArray(), rSAPrivateCrtKey.getPrimeExponentP().toByteArray(), rSAPrivateCrtKey.getPrimeExponentQ().toByteArray(), rSAPrivateCrtKey.getCrtCoefficient().toByteArray(), i, str, str2);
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

    public native int MakeCSREcc(String str, String str2);

    public native int MakeCSRc(int i, String str, String str2);

    public native int PKCS1NoPaddingVerify(byte[] bArr, String str, String str2);

    public int PKCS1Sign(String str) {
        return PKCS1Sign(str.getBytes());
    }

    public native int PKCS1Sign(byte[] bArr);

    public native int PKCS1SignECDSA(byte[] bArr);

    public native int PKCS1SignFromHash(byte[] bArr);

    public native int PKCS1Verify(byte[] bArr, String str, String str2);

    public native int PKCS7Sign(byte[] bArr, int i);

    public native int PKCS7SignECDSA(byte[] bArr, int i);

    public native int PKCS7VerifyAndDecrypt(byte[] bArr, String str);

    public native int ParseX509Cert(String str);

    public native int ResetKey();

    public final String a(RSAPrivateCrtKey rSAPrivateCrtKey) {
        byte[] byteArray = rSAPrivateCrtKey.getModulus().toByteArray();
        byte[] byteArray2 = rSAPrivateCrtKey.getPublicExponent().toByteArray();
        byte[] byteArray3 = rSAPrivateCrtKey.getPrivateExponent().toByteArray();
        byte[] byteArray4 = rSAPrivateCrtKey.getPrimeP().toByteArray();
        byte[] byteArray5 = rSAPrivateCrtKey.getPrimeQ().toByteArray();
        byte[] byteArray6 = rSAPrivateCrtKey.getPrimeExponentP().toByteArray();
        byte[] byteArray7 = rSAPrivateCrtKey.getPrimeExponentQ().toByteArray();
        byte[] byteArray8 = rSAPrivateCrtKey.getCrtCoefficient().toByteArray();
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
        return "".equals(str8) ? "" : str + this.b + str2 + this.b + str3 + this.b + str4 + this.b + str5 + this.b + str6 + this.b + str7 + this.b + str8;
    }

    public final String a(RSAPublicKey rSAPublicKey) {
        String strTrim;
        byte[] byteArray = rSAPublicKey.getModulus().toByteArray();
        byte[] byteArray2 = rSAPublicKey.getPublicExponent().toByteArray();
        String strTrim2 = new String(Base64.encode(byteArray, 0), HttpRequest.CHARSET_UTF8).trim();
        return (strTrim2 == null || "".equals(strTrim2) || (strTrim = new String(Base64.encode(byteArray2, 0), HttpRequest.CHARSET_UTF8).trim()) == null || "".equals(strTrim)) ? "" : strTrim2 + this.b + strTrim;
    }

    public native int authentication(String str);

    public native int generateSessionKey(String str);

    public int generateTwcaKeyPair(int i) throws NoSuchAlgorithmException {
        try {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
            keyPairGenerator.initialize(i);
            KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
            RSAPublicKey rSAPublicKey = (RSAPublicKey) keyPairGenerateKeyPair.getPublic();
            RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) keyPairGenerateKeyPair.getPrivate();
            String strA = a(rSAPublicKey);
            this.c = strA;
            if ("".equals(strA)) {
                Log.d("TWCA", "makePublicKey Fail");
                return this.TWCA_ERROR_GENKEY;
            }
            String strA2 = a(rSAPrivateCrtKey);
            this.d = strA2;
            if (!"".equals(strA2)) {
                return 0;
            }
            Log.d("TWCA", "makePrivateKey Fail");
            return this.TWCA_ERROR_GENKEY;
        } catch (Exception e) {
            Log.e("TWCA", "generateTwcaKeyPair Exception", e);
            return this.TWCA_ERROR_GENKEY;
        }
    }

    public native String getCN();

    public native String getCSR();

    public native String getCert();

    public native String getCertPolicyOID();

    public native byte[] getDecryptedPlain();

    public native int getHashType();

    public native String getHexSN();

    public native String getIssuer();

    public native String getKeySet();

    public String getLibName() {
        return this.f51a;
    }

    public native String getNotafter();

    public String getNotafterLocalTime(int i) {
        return a(getNotafter(), i);
    }

    public native String getNotbefore();

    public String getNotbeforeLocalTime(int i) {
        return a(getNotbefore(), i);
    }

    public native String getP7Signature();

    public native String getSN();

    public native byte[] getSessionDecryptData();

    public native String getSessionEncryptData();

    public native String getSessionKey();

    public native String getSignature();

    public native String getSubject();

    public String getTwcaPrivateKey() {
        return this.d;
    }

    public String getTwcaPublicKey() {
        return this.c;
    }

    public native String getVersion();

    public native int importSessionKey(String str, String str2);

    public native int parseEccCert(String str);

    public native int sessionDecrypt(String str);

    public native int sessionEncrypt(byte[] bArr);

    public native int setHashType(int i);

    public native byte[] sha1(byte[] bArr);

    public native byte[] sha2(byte[] bArr, int i);
}
