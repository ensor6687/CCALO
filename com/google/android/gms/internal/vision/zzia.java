package com.google.android.gms.internal.vision;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: Add missing generic type declarations: [FieldDescriptorType] */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzia<FieldDescriptorType> extends zzhz<FieldDescriptorType, Object> {
    zzia(int i) {
        super(i, null);
    }

    @Override // com.google.android.gms.internal.vision.zzhz
    public final void zzci() {
        if (!isImmutable()) {
            for (int i = 0; i < zzgu(); i++) {
                Map.Entry<FieldDescriptorType, Object> entryZzbp = zzbp(i);
                if (((zzfr) entryZzbp.getKey()).zzeu()) {
                    entryZzbp.setValue(Collections.unmodifiableList((List) entryZzbp.getValue()));
                }
            }
            for (Map.Entry<FieldDescriptorType, Object> entry : zzgv()) {
                if (((zzfr) entry.getKey()).zzeu()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.zzci();
    }
}
