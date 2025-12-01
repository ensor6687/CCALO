package com.twca.mid.parser;

import android.text.TextUtils;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class a extends e<String> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r1v2 */
    @Override // com.twca.mid.parser.e
    public final com.twca.mid.core.c a(String str) {
        String str2;
        String[] strArrSplit = str.split(",");
        int length = strArrSplit.length;
        ?? r1 = 0;
        int i = 0;
        if (length > 0) {
            String[] strArrSplit2 = strArrSplit[0].split("=");
            str2 = strArrSplit2.length > 1 ? strArrSplit2[1] : strArrSplit2[0];
            i = 1;
        } else {
            str2 = null;
        }
        if (i < length) {
            Object[] objArr = strArrSplit[i];
            i++;
        }
        if (i < length) {
            r1 = strArrSplit[i];
            i++;
        }
        if (i < length) {
            Object[] objArr2 = strArrSplit[i];
        }
        if (!"000".equals(str2) || TextUtils.isEmpty(r1)) {
            return com.twca.mid.core.c.AAA_GET_TOKEN_ERR;
        }
        this.f77a = r1;
        return com.twca.mid.core.c.SUCCESS;
    }
}
