package com.nimbusds.jose;

import java.util.Iterator;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
class HeaderValidation {
    static void ensureDisjoint(Header header, UnprotectedHeader unprotectedHeader) throws IllegalHeaderException {
        if (header != null && unprotectedHeader != null) {
            Iterator<String> it2 = unprotectedHeader.getIncludedParams().iterator();
            while (it2.hasNext()) {
                if (header.getIncludedParams().contains(it2.next())) {
                    throw new IllegalHeaderException("The parameters in the protected header and the unprotected header must be disjoint");
                }
            }
        }
    }

    private HeaderValidation() {
    }
}
