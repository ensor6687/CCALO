package com.google.android.gms.internal.vision;

import java.util.Iterator;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzit implements Iterator<String> {
    private final /* synthetic */ zzir zzaax;
    private Iterator<String> zzaay;

    zzit(zzir zzirVar) {
        this.zzaax = zzirVar;
        this.zzaay = zzirVar.zzaau.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzaay.hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ String next() {
        return this.zzaay.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
