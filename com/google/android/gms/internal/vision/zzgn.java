package com.google.android.gms.internal.vision;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzgn extends zzef<String> implements zzgo, RandomAccess {
    private static final zzgn zzyk;
    private static final zzgo zzyl;
    private final List<Object> zzym;

    static {
        zzgn zzgnVar = new zzgn();
        zzyk = zzgnVar;
        zzgnVar.zzci();
        zzyl = zzgnVar;
    }

    public zzgn() {
        this(10);
    }

    public zzgn(int i) {
        this((ArrayList<Object>) new ArrayList(i));
    }

    private zzgn(ArrayList<Object> arrayList) {
        this.zzym = arrayList;
    }

    private static String zzh(Object obj) {
        return obj instanceof String ? (String) obj : obj instanceof zzeo ? ((zzeo) obj).zzdk() : zzga.zzj((byte[]) obj);
    }

    @Override // com.google.android.gms.internal.vision.zzef, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        zzcj();
        this.zzym.add(i, (String) obj);
        this.modCount++;
    }

    @Override // com.google.android.gms.internal.vision.zzef, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection<? extends String> collection) {
        zzcj();
        if (collection instanceof zzgo) {
            collection = ((zzgo) collection).zzft();
        }
        boolean zAddAll = this.zzym.addAll(i, collection);
        this.modCount++;
        return zAddAll;
    }

    @Override // com.google.android.gms.internal.vision.zzef, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends String> collection) {
        return addAll(size(), collection);
    }

    @Override // com.google.android.gms.internal.vision.zzef, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        zzcj();
        this.zzym.clear();
        this.modCount++;
    }

    @Override // com.google.android.gms.internal.vision.zzef, java.util.AbstractList, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        Object obj = this.zzym.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof zzeo) {
            zzeo zzeoVar = (zzeo) obj;
            String strZzdk = zzeoVar.zzdk();
            if (zzeoVar.zzdl()) {
                this.zzym.set(i, strZzdk);
            }
            return strZzdk;
        }
        byte[] bArr = (byte[]) obj;
        String strZzj = zzga.zzj(bArr);
        if (zzga.zzi(bArr)) {
            this.zzym.set(i, strZzj);
        }
        return strZzj;
    }

    @Override // com.google.android.gms.internal.vision.zzgo
    public final Object getRaw(int i) {
        return this.zzym.get(i);
    }

    @Override // com.google.android.gms.internal.vision.zzef, java.util.AbstractList, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.android.gms.internal.vision.zzef, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        zzcj();
        Object objRemove = this.zzym.remove(i);
        this.modCount++;
        return zzh(objRemove);
    }

    @Override // com.google.android.gms.internal.vision.zzef, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean remove(Object obj) {
        return super.remove(obj);
    }

    @Override // com.google.android.gms.internal.vision.zzef, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean removeAll(Collection collection) {
        return super.removeAll(collection);
    }

    @Override // com.google.android.gms.internal.vision.zzef, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean retainAll(Collection collection) {
        return super.retainAll(collection);
    }

    @Override // com.google.android.gms.internal.vision.zzef, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        zzcj();
        return zzh(this.zzym.set(i, (String) obj));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzym.size();
    }

    @Override // com.google.android.gms.internal.vision.zzge
    public final /* synthetic */ zzge zzah(int i) {
        if (i < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(this.zzym);
        return new zzgn((ArrayList<Object>) arrayList);
    }

    @Override // com.google.android.gms.internal.vision.zzgo
    public final void zzc(zzeo zzeoVar) {
        zzcj();
        this.zzym.add(zzeoVar);
        this.modCount++;
    }

    @Override // com.google.android.gms.internal.vision.zzef, com.google.android.gms.internal.vision.zzge
    public final /* bridge */ /* synthetic */ boolean zzch() {
        return super.zzch();
    }

    @Override // com.google.android.gms.internal.vision.zzgo
    public final List<?> zzft() {
        return Collections.unmodifiableList(this.zzym);
    }

    @Override // com.google.android.gms.internal.vision.zzgo
    public final zzgo zzfu() {
        return zzch() ? new zzir(this) : this;
    }
}
