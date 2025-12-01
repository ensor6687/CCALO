package com.ibm.tw.gbs.ixtein.plugin;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class k extends SecureRandom {

    /* renamed from: a, reason: collision with root package name */
    public final MessageDigest f23a;
    public byte[] b;

    public k() throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            this.f23a = messageDigest;
            this.b = messageDigest.digest();
        } catch (NoSuchAlgorithmException unused) {
            throw new RuntimeException("can't find SHA-1!");
        }
    }

    @Override // java.security.SecureRandom, java.util.Random
    public final void nextBytes(byte[] bArr) {
        this.f23a.update(this.b);
        int length = 0;
        while (length < bArr.length) {
            byte[] bArrDigest = this.f23a.digest();
            this.b = bArrDigest;
            System.arraycopy(bArrDigest, 0, bArr, length, bArr.length - length > bArrDigest.length ? bArrDigest.length : bArr.length - length);
            byte[] bArr2 = this.b;
            length += bArr2.length;
            this.f23a.update(bArr2);
        }
    }
}
