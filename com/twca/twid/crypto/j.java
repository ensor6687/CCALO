package com.twca.twid.crypto;

import android.util.Base64;
import com.google.common.base.Ascii;
import com.silkimen.http.HttpRequest;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.spec.RSAPrivateCrtKeySpec;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public static u f170a = null;

    public static int a(int i, int i2) {
        long j = i + i2;
        if (j > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) j;
    }

    public static PrivateKey a(String str, String str2) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, com.twca.android.crypto.a, InvalidAlgorithmParameterException {
        if (f170a == null) {
            throw new IllegalStateException("missing native crypto lib");
        }
        byte[] bArr = new byte[24];
        int i = 0;
        System.arraycopy(com.twca.android.crypto.b.b(com.twca.android.util.b.d(str2)), 0, bArr, 0, 20);
        System.arraycopy(com.twca.android.util.b.d(f170a.b()), 0, bArr, 20, 4);
        byte[] bArrC = f170a.c();
        byte[] bArrDecode = Base64.decode(str, 0);
        int length = bArrDecode.length;
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, new String(Base64.decode("REVTZWRl", 0)));
            Cipher cipher = Cipher.getInstance(new String(Base64.decode("REVTZWRlL0NCQy9Ob1BhZGRpbmc=", 0)), com.twca.android.crypto.b.f40a);
            cipher.init(2, secretKeySpec, new IvParameterSpec(bArrC));
            byte[] bArrDoFinal = cipher.doFinal(bArrDecode, 0, length);
            String str3 = new String(bArrDoFinal, 0, 4, Charset.forName(HttpRequest.CHARSET_UTF8));
            if (!"TWCA".equals(str3)) {
                if (!"CATW".equals(str3)) {
                    throw new com.twca.android.crypto.a("Invalid KeySet header");
                }
                i = 5;
            }
            if (8 > bArrDoFinal.length) {
                throw new IllegalArgumentException("source out of bound");
            }
            long j = ((((bArrDoFinal[4] << Ascii.CAN) + (bArrDoFinal[5] << 16)) + (bArrDoFinal[6] << 8)) + bArrDoFinal[7]) / 8;
            int i2 = j > 2147483647L ? Integer.MAX_VALUE : (int) j;
            long j2 = i2 / 2;
            int i3 = j2 <= 2147483647L ? (int) j2 : Integer.MAX_VALUE;
            byte[] bArr2 = new byte[i2 + i];
            BigInteger bigIntegerA = com.twca.android.util.c.a(bArrDoFinal, 8, i + 4, bArr2);
            int i4 = i + 12;
            int iA = a(i2, i);
            BigInteger bigIntegerA2 = com.twca.android.util.c.a(bArrDoFinal, i4, iA, bArr2);
            int i5 = i4 + iA;
            int iA2 = a(i3, i);
            BigInteger bigIntegerA3 = com.twca.android.util.c.a(bArrDoFinal, i5, iA2, bArr2);
            int i6 = i5 + iA2;
            int iA3 = a(i3, i);
            BigInteger bigIntegerA4 = com.twca.android.util.c.a(bArrDoFinal, i6, iA3, bArr2);
            int i7 = i6 + iA3;
            int iA4 = a(i3, i);
            BigInteger bigIntegerA5 = com.twca.android.util.c.a(bArrDoFinal, i7, iA4, bArr2);
            int i8 = i7 + iA4;
            int iA5 = a(i3, i);
            BigInteger bigIntegerA6 = com.twca.android.util.c.a(bArrDoFinal, i8, iA5, bArr2);
            int i9 = i8 + iA5;
            int iA6 = a(i3, i);
            try {
                return KeyFactory.getInstance("RSA").generatePrivate(new RSAPrivateCrtKeySpec(bigIntegerA2, bigIntegerA, com.twca.android.util.c.a(bArrDoFinal, i9 + iA6, a(i2, i), bArr2), bigIntegerA3, bigIntegerA4, bigIntegerA5, bigIntegerA6, com.twca.android.util.c.a(bArrDoFinal, i9, iA6, bArr2)));
            } catch (Exception unused) {
                throw new com.twca.android.crypto.a("Invalid KeySet key parameters");
            }
        } catch (Exception e) {
            throw new com.twca.android.crypto.a("doDesDec error", e);
        }
    }
}
