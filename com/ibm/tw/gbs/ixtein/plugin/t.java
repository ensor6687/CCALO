package com.ibm.tw.gbs.ixtein.plugin;

import com.google.common.base.Ascii;
import java.io.ByteArrayOutputStream;
import java.security.Security;
import net.lingala.zip4j.crypto.PBKDF2.BinTools;
import org.bouncycastle.crypto.encodings.PKCS1Encoding;
import org.bouncycastle.crypto.engines.RSAEngine;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.crypto.util.PublicKeyFactory;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public abstract class t {
    public static String a(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            sb.append("" + BinTools.hex.charAt((b >> 4) & 15) + BinTools.hex.charAt(b & Ascii.SI));
        }
        return sb.toString();
    }

    public static String a(String str, String str2) {
        Security.addProvider(new BouncyCastleProvider());
        AsymmetricKeyParameter asymmetricKeyParameterCreateKey = PublicKeyFactory.createKey(a(str2));
        PKCS1Encoding pKCS1Encoding = new PKCS1Encoding(new RSAEngine());
        pKCS1Encoding.init(true, asymmetricKeyParameterCreateKey);
        byte[] bytes = str.getBytes();
        return a(pKCS1Encoding.processBlock(bytes, 0, bytes.length));
    }

    public static byte[] a(String str) {
        if (str == null || str == "") {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int length = str.length() / 2;
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            byteArrayOutputStream.write(Integer.parseInt(str.substring(i2, i2 + 2), 16));
        }
        return byteArrayOutputStream.toByteArray();
    }
}
