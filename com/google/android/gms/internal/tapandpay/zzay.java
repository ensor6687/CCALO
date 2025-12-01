package com.google.android.gms.internal.tapandpay;

import java.util.Iterator;

/* compiled from: com.google.android.gms:play-services-tapandpay@@17.0.1 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzay<E> extends zzas<E> {
    private final transient E zza;
    private transient int zzb;

    zzay(E e) {
        this.zza = (E) zzak.zza(e);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    zzay(E e, int i) {
        this.zza = e;
        this.zzb = i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.zza.equals(obj);
    }

    @Override // com.google.android.gms.internal.tapandpay.zzao
    /* renamed from: zzb */
    public final zzax<E> iterator() {
        return new zzar(this.zza);
    }

    @Override // com.google.android.gms.internal.tapandpay.zzas
    final zzan<E> zzg() {
        return zzan.zza(this.zza);
    }

    @Override // com.google.android.gms.internal.tapandpay.zzao
    final int zzb(Object[] objArr, int i) {
        objArr[0] = this.zza;
        return 1;
    }

    @Override // com.google.android.gms.internal.tapandpay.zzas, java.util.Collection, java.util.Set
    public final int hashCode() {
        int i = this.zzb;
        if (i != 0) {
            return i;
        }
        int iHashCode = this.zza.hashCode();
        this.zzb = iHashCode;
        return iHashCode;
    }

    @Override // com.google.android.gms.internal.tapandpay.zzas
    final boolean zza() {
        return this.zzb != 0;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        String string = this.zza.toString();
        return new StringBuilder(String.valueOf(string).length() + 2).append('[').append(string).append(']').toString();
    }

    @Override // com.google.android.gms.internal.tapandpay.zzas, com.google.android.gms.internal.tapandpay.zzao, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final /* synthetic */ Iterator iterator() {
        return iterator();
    }
}
