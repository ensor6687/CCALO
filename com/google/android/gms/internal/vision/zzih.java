package com.google.android.gms.internal.vision;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzih<K, V> implements Iterator<Map.Entry<K, V>> {
    private int pos;
    private Iterator<Map.Entry<K, V>> zzaak;
    private final /* synthetic */ zzhz zzaal;
    private boolean zzaap;

    private zzih(zzhz zzhzVar) {
        this.zzaal = zzhzVar;
        this.pos = -1;
    }

    /* synthetic */ zzih(zzhz zzhzVar, zzia zziaVar) {
        this(zzhzVar);
    }

    private final Iterator<Map.Entry<K, V>> zzgz() {
        if (this.zzaak == null) {
            this.zzaak = this.zzaal.zzaag.entrySet().iterator();
        }
        return this.zzaak;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.pos + 1 < this.zzaal.zzaaf.size() || (!this.zzaal.zzaag.isEmpty() && zzgz().hasNext());
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        this.zzaap = true;
        int i = this.pos + 1;
        this.pos = i;
        return i < this.zzaal.zzaaf.size() ? (Map.Entry) this.zzaal.zzaaf.get(this.pos) : zzgz().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.zzaap) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.zzaap = false;
        this.zzaal.zzgx();
        if (this.pos >= this.zzaal.zzaaf.size()) {
            zzgz().remove();
            return;
        }
        zzhz zzhzVar = this.zzaal;
        int i = this.pos;
        this.pos = i - 1;
        zzhzVar.zzbq(i);
    }
}
