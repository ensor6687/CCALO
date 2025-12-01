package com.twca.mid.parser;

import android.text.TextUtils;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class d extends e<String> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.twca.mid.parser.e
    public final com.twca.mid.core.c a(String str) {
        if (TextUtils.isEmpty(str)) {
            return com.twca.mid.core.c.AAA_GET_TOKEN_ERR;
        }
        this.f77a = str;
        return com.twca.mid.core.c.SUCCESS;
    }
}
