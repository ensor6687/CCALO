package com.google.android.gms.internal.vision;

import com.google.android.gms.internal.vision.zzec;
import com.google.android.gms.internal.vision.zzed;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public abstract class zzed<MessageType extends zzec<MessageType, BuilderType>, BuilderType extends zzed<MessageType, BuilderType>> implements zzhg {
    protected abstract BuilderType zza(MessageType messagetype);

    @Override // com.google.android.gms.internal.vision.zzhg
    public final /* synthetic */ zzhg zza(zzhf zzhfVar) {
        if (zzfb().getClass().isInstance(zzhfVar)) {
            return zza((zzed<MessageType, BuilderType>) zzhfVar);
        }
        throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
    }

    @Override // 
    /* renamed from: zzcg, reason: merged with bridge method [inline-methods] */
    public abstract BuilderType clone();
}
