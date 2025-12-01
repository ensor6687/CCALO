package com.twca.mid.cert;

import java.util.Map;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public interface o extends com.twca.android.task.b<Map<String, Object>>, com.twca.mid.core.d<com.twca.mid.core.f<Map<String, Object>>, Void> {
    @Override // com.twca.android.task.b
    default void onResult(String str, String str2, Map<String, Object> map) {
        apply(new com.twca.mid.core.f(str, str2, map));
    }
}
