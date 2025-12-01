package com.twca.android.crypto;

import android.util.Base64;
import com.silkimen.http.HttpRequest;
import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.SecureRandom;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final Provider f40a;

    static {
        new String(Base64.decode("UEJLREYyV2l0aEhtYWNTSEEx", 0));
        int length = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz".toCharArray().length;
        try {
            f40a = (Provider) Class.forName("org.spongycastle.jce.provider.BouncyCastleProvider").newInstance();
        } catch (Exception e) {
            System.err.println("error accessing SC provider's name. e: " + e.toString());
        }
    }

    public static String a(byte[] bArr, byte[] bArr2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, a, InvalidAlgorithmParameterException {
        byte[] bArr3 = new byte[16];
        System.arraycopy(bArr2, 0, bArr3, 0, 16);
        int length = bArr2.length - 16;
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, new String(Base64.decode("QUVT", 0)));
            Cipher cipher = Cipher.getInstance(new String(Base64.decode("QUVTL0NUUi9Ob1BhZGRpbmc=", 0)), f40a);
            cipher.init(2, secretKeySpec, new IvParameterSpec(bArr3));
            try {
                return new String(cipher.doFinal(bArr2, 16, length), HttpRequest.CHARSET_UTF8);
            } catch (UnsupportedEncodingException e) {
                throw new AssertionError(e);
            }
        } catch (Exception e2) {
            throw new a("doAesDec error", e2);
        }
    }

    public static byte[] a(byte[] bArr) throws a {
        try {
            return MessageDigest.getInstance(new String(Base64.decode("TUQ1", 0))).digest(bArr);
        } catch (Exception e) {
            throw new a("doSha1 error", e);
        }
    }

    public static byte[] a(byte[] bArr, byte[] bArr2, byte[] bArr3, int i) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, a, InvalidAlgorithmParameterException {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, new String(Base64.decode("REVTZWRl", 0)));
            Cipher cipher = Cipher.getInstance(new String(Base64.decode("REVTZWRlL0NCQy9QS0NTNVBhZGRpbmc=", 0)), f40a);
            cipher.init(2, secretKeySpec, new IvParameterSpec(bArr2));
            return cipher.doFinal(bArr3, 0, i);
        } catch (Exception e) {
            throw new a("doDesDec error", e);
        }
    }

    public static byte[] b(byte[] bArr) throws a {
        try {
            return MessageDigest.getInstance(new String(Base64.decode("U0hBMQ==", 0))).digest(bArr);
        } catch (Exception e) {
            throw new a("doSha1 error", e);
        }
    }

    public static byte[] b(byte[] bArr, byte[] bArr2) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, a, InvalidAlgorithmParameterException {
        byte[] bArr3 = new byte[16];
        new SecureRandom().nextBytes(bArr3);
        int length = bArr2.length;
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, new String(Base64.decode("QUVT", 0)));
            Cipher cipher = Cipher.getInstance(new String(Base64.decode("QUVTL0NUUi9Ob1BhZGRpbmc=", 0)), f40a);
            cipher.init(1, secretKeySpec, new IvParameterSpec(bArr3));
            byte[] bArrDoFinal = cipher.doFinal(bArr2, 0, length);
            byte[] bArr4 = new byte[bArrDoFinal.length + 16];
            System.arraycopy(bArr3, 0, bArr4, 0, 16);
            System.arraycopy(bArrDoFinal, 0, bArr4, 16, bArrDoFinal.length);
            return bArr4;
        } catch (Exception e) {
            throw new a("doAesEnc error", e);
        }
    }

    public static byte[] b(byte[] bArr, byte[] bArr2, byte[] bArr3, int i) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, a, InvalidAlgorithmParameterException {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, new String(Base64.decode("REVTZWRl", 0)));
            Cipher cipher = Cipher.getInstance(new String(Base64.decode("REVTZWRlL0NCQy9QS0NTNVBhZGRpbmc=", 0)), f40a);
            cipher.init(1, secretKeySpec, new IvParameterSpec(bArr2));
            return cipher.doFinal(bArr3, 0, i);
        } catch (Exception e) {
            throw new a("doAesEnc error", e);
        }
    }

    public static byte[] a(String str, String str2) throws a, UnsupportedEncodingException {
        try {
            byte[] bytes = str.getBytes(HttpRequest.CHARSET_UTF8);
            byte[] bytes2 = str2.getBytes(HttpRequest.CHARSET_UTF8);
            try {
                byte[] bArrDigest = MessageDigest.getInstance("SHA256").digest(bytes);
                try {
                    byte[] bArrDigest2 = MessageDigest.getInstance("SHA256").digest(bytes2);
                    byte[] bArr = new byte[32];
                    for (int i = 0; i < 32; i++) {
                        bArr[i] = (byte) (bArrDigest[i] ^ bArrDigest2[i]);
                    }
                    return bArr;
                } catch (Exception e) {
                    throw new a("doSha256 error", e);
                }
            } catch (Exception e2) {
                throw new a("doSha256 error", e2);
            }
        } catch (UnsupportedEncodingException e3) {
            throw new AssertionError(e3);
        }
    }
}
