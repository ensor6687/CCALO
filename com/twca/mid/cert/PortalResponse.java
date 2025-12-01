package com.twca.mid.cert;

import java.util.Map;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public interface PortalResponse extends com.twca.mid.core.d<com.twca.mid.core.f<Map<String, Object>>, Void> {
    @Override // com.twca.mid.core.d
    /* bridge */ /* synthetic */ default com.twca.mid.core.d andThen(com.twca.mid.core.d dVar) {
        return super.andThen(dVar);
    }

    @Override // com.twca.mid.core.d
    default Void apply(com.twca.mid.core.f<Map<String, Object>> fVar) {
        exec(fVar.f71a, fVar.b, null, fVar.c);
        return null;
    }

    @Override // com.twca.mid.core.d
    /* bridge */ /* synthetic */ default com.twca.mid.core.d compose(com.twca.mid.core.d dVar) {
        return super.compose(dVar);
    }

    void exec(String str, String str2, String str3, Map<String, Object> map);
}
