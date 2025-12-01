package qe;

import java.util.Iterator;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class wg implements Iterable, Iterator {
    private int UU = 0;
    private A[] bU;

    public wg(A[] aArr) {
        this.bU = null;
        this.bU = aArr;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.UU < this.bU.length;
    }

    @Override // java.lang.Iterable
    public Iterator<A> iterator() {
        return this;
    }

    @Override // java.util.Iterator
    public A next() {
        int i = this.UU;
        this.UU++;
        return this.bU[i];
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }
}
