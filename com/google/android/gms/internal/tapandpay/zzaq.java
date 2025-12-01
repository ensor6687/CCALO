package com.google.android.gms.internal.tapandpay;

/* compiled from: com.google.android.gms:play-services-tapandpay@@17.0.1 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
final class zzaq<E> extends zzam<E> {
    private final zzan<E> zza;

    zzaq(zzan<E> zzanVar, int i) {
        super(zzanVar.size(), i);
        this.zza = zzanVar;
    }

    @Override // com.google.android.gms.internal.tapandpay.zzam
    protected final E zza(int i) {
        return this.zza.get(i);
    }
}
