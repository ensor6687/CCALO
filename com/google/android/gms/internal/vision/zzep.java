package com.google.android.gms.internal.vision;

import java.util.NoSuchElementException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzep implements zzeu {
    private final int limit;
    private int position = 0;
    private final /* synthetic */ zzeo zzsa;

    zzep(zzeo zzeoVar) {
        this.zzsa = zzeoVar;
        this.limit = zzeoVar.size();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.position < this.limit;
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Byte next() {
        return Byte.valueOf(nextByte());
    }

    @Override // com.google.android.gms.internal.vision.zzeu
    public final byte nextByte() {
        try {
            zzeo zzeoVar = this.zzsa;
            int i = this.position;
            this.position = i + 1;
            return zzeoVar.zzai(i);
        } catch (IndexOutOfBoundsException e) {
            throw new NoSuchElementException(e.getMessage());
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
