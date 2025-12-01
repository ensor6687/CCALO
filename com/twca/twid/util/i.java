package com.twca.twid.util;

import com.twca.twid.TwidRuntimeException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class i {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(com.twca.android.crypto.a aVar) {
        if (!(aVar instanceof RuntimeException)) {
            throw new TwidRuntimeException(aVar);
        }
        throw ((RuntimeException) aVar);
    }
}
