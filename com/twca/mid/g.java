package com.twca.mid;

import android.util.Base64;
import android.util.Log;
import com.twca.twid.crypto.v;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.spongycastle.util.encoders.Hex;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public Map<String, a> f74a = Collections.emptyMap();
    public String b;
    public String[] c;
    public int d;
    public int e;
    public String f;
    public final String g;
    public final String h;
    public final String i;
    public byte[] j;
    public byte[] k;

    public g(String str, String str2, String str3) {
        this.i = str;
        this.g = str2;
        this.h = str3;
    }

    public final com.twca.mid.core.c a() throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] bArrB = new v().b(Hex.decode("7b94cbfe04e2f7d12bb3428d9cec735fb619f2e4e5d6a8200923bd91d2c33611"));
        byte[] bArr = new byte[bArrB.length];
        this.j = bArr;
        System.arraycopy(bArrB, 0, bArr, 0, bArrB.length);
        byte[] bArr2 = this.j;
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, new SecretKeySpec(bArr2, "AES"), new IvParameterSpec(bArr2));
            this.k = cipher.doFinal(Base64.decode(this.h, 0));
            return com.twca.mid.core.c.SUCCESS;
        } catch (Exception e) {
            String str = "decrypt session key failed: " + e.toString();
            if (6 >= com.twca.mid.core.b.c) {
                if (com.twca.mid.core.b.f68a) {
                    Log.e("b", str);
                }
                com.twca.mid.core.b.c("[WTF]", str);
            }
            return com.twca.mid.core.c.AAA_PARSE_PROFILE_ERR;
        }
    }

    public final String toString() {
        return "SessionInfo{aaaInfo=" + this.f74a + ", apId='" + this.b + "', caCert=" + Arrays.toString(this.c) + ", debug=" + this.d + ", interventionType=" + this.e + ", midUrl='" + this.f + "', reqSeq='" + this.g + "', rawSessKey='" + this.h + "', profile='" + this.i + "'}";
    }
}
