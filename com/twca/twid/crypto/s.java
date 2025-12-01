package com.twca.twid.crypto;

import android.content.Context;
import com.silkimen.http.HttpRequest;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.Provider;
import javax.inject.Inject;
import javax.inject.Singleton;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class s implements r {
    public static final Logger i = LoggerFactory.getLogger((Class<?>) s.class);

    /* renamed from: a, reason: collision with root package name */
    public final Context f176a;
    public final u b;
    public final byte[] c;
    public final String d;
    public byte[] e;
    public byte[] f;
    public String g;
    public String h;

    @Inject
    public s(Context context, u uVar) throws UnsupportedEncodingException {
        this.f176a = context;
        this.b = uVar;
        try {
            byte[] bArrA = com.twca.android.crypto.b.a(uVar.a(), uVar.d());
            this.c = bArrA;
            this.d = com.twca.android.util.b.a(bArrA);
        } catch (com.twca.android.crypto.a e) {
            com.twca.twid.util.i.a(e);
            throw null;
        }
    }

    @Override // com.twca.twid.crypto.r
    public final String a(int i2) {
        return a(null, i2);
    }

    @Override // com.twca.twid.crypto.r
    public final String a(String str, int i2) throws Exception {
        int i3 = 0;
        if (i2 == 1) {
            if (this.e == null) {
                b(i2);
            }
            if (str == null) {
                return this.g;
            }
            try {
                byte[] bArr = this.e;
                Provider provider = com.twca.android.crypto.b.f40a;
                try {
                    byte[] bytes = str.getBytes(HttpRequest.CHARSET_UTF8);
                    try {
                        byte[] bArrDigest = MessageDigest.getInstance("SHA256").digest(bArr);
                        try {
                            byte[] bArrDigest2 = MessageDigest.getInstance("SHA256").digest(bytes);
                            byte[] bArr2 = new byte[32];
                            while (i3 < 32) {
                                bArr2[i3] = (byte) (bArrDigest[i3] ^ bArrDigest2[i3]);
                                i3++;
                            }
                            return com.twca.android.util.b.a(bArr2);
                        } catch (Exception e) {
                            throw new com.twca.android.crypto.a("doSha256 error", e);
                        }
                    } catch (Exception e2) {
                        throw new com.twca.android.crypto.a("doSha256 error", e2);
                    }
                } catch (UnsupportedEncodingException e3) {
                    throw new AssertionError(e3);
                }
            } catch (com.twca.android.crypto.a e4) {
                com.twca.twid.util.i.a(e4);
                throw null;
            }
        }
        if (i2 != 2) {
            throw new SecurityException("invalid deviceFeature version: " + i2);
        }
        if (this.f == null) {
            b(i2);
        }
        if (str == null) {
            return this.h;
        }
        try {
            byte[] bArr3 = this.f;
            Provider provider2 = com.twca.android.crypto.b.f40a;
            try {
                byte[] bytes2 = str.getBytes(HttpRequest.CHARSET_UTF8);
                try {
                    byte[] bArrDigest3 = MessageDigest.getInstance("SHA256").digest(bArr3);
                    try {
                        byte[] bArrDigest4 = MessageDigest.getInstance("SHA256").digest(bytes2);
                        byte[] bArr4 = new byte[32];
                        while (i3 < 32) {
                            bArr4[i3] = (byte) (bArrDigest3[i3] ^ bArrDigest4[i3]);
                            i3++;
                        }
                        return com.twca.android.util.b.a(bArr4);
                    } catch (Exception e5) {
                        throw new com.twca.android.crypto.a("doSha256 error", e5);
                    }
                } catch (Exception e6) {
                    throw new com.twca.android.crypto.a("doSha256 error", e6);
                }
            } catch (UnsupportedEncodingException e7) {
                throw new AssertionError(e7);
            }
        } catch (com.twca.android.crypto.a e8) {
            com.twca.twid.util.i.a(e8);
            throw null;
        }
    }

    @Override // com.twca.twid.crypto.r
    public final byte[] a() {
        return this.c;
    }

    @Override // com.twca.twid.crypto.r
    public final String b() {
        return a((String) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0059  */
    @Override // com.twca.twid.crypto.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean b(int r14) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 417
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.twca.twid.crypto.s.b(int):boolean");
    }

    @Override // com.twca.twid.crypto.r
    public final void c() {
    }

    @Override // com.twca.twid.crypto.r
    public final byte[] c(int i2) throws Exception {
        if (i2 == 1) {
            if (this.e == null) {
                b(i2);
            }
            return this.e;
        }
        if (i2 != 2) {
            throw new SecurityException("invalid deviceFeature version: " + i2);
        }
        if (this.f == null) {
            b(i2);
        }
        return this.f;
    }

    @Override // com.twca.twid.crypto.r
    public final void d() {
    }

    @Override // com.twca.twid.crypto.r
    public final String a(String str) throws com.twca.android.crypto.a, UnsupportedEncodingException {
        if (str == null) {
            return this.d;
        }
        try {
            byte[] bArr = this.c;
            Provider provider = com.twca.android.crypto.b.f40a;
            try {
                byte[] bytes = str.getBytes(HttpRequest.CHARSET_UTF8);
                try {
                    byte[] bArrDigest = MessageDigest.getInstance("SHA256").digest(bArr);
                    try {
                        byte[] bArrDigest2 = MessageDigest.getInstance("SHA256").digest(bytes);
                        byte[] bArr2 = new byte[32];
                        for (int i2 = 0; i2 < 32; i2++) {
                            bArr2[i2] = (byte) (bArrDigest[i2] ^ bArrDigest2[i2]);
                        }
                        return com.twca.android.util.b.a(bArr2);
                    } catch (Exception e) {
                        throw new com.twca.android.crypto.a("doSha256 error", e);
                    }
                } catch (Exception e2) {
                    throw new com.twca.android.crypto.a("doSha256 error", e2);
                }
            } catch (UnsupportedEncodingException e3) {
                throw new AssertionError(e3);
            }
        } catch (com.twca.android.crypto.a e4) {
            com.twca.twid.util.i.a(e4);
            throw null;
        }
    }
}
