package com.twca.android.util;

import java.io.Closeable;
import java.io.IOException;
import java.math.BigInteger;
import java.util.Arrays;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class c {
    public static BigInteger a(byte[] bArr, int i, int i2, byte[] bArr2) {
        if (bArr2.length < i2) {
            throw new IllegalArgumentException("buffer out of bound");
        }
        Arrays.fill(bArr2, (byte) 0);
        System.arraycopy(bArr, i, bArr2, bArr2.length - i2, i2);
        return new BigInteger(bArr2);
    }

    public static void a(Closeable... closeableArr) throws IOException {
        for (Closeable closeable : closeableArr) {
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (IOException unused) {
                }
            }
        }
    }
}
