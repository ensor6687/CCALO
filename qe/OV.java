package qe;

import java.io.Closeable;
import java.io.IOException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public interface OV extends Closeable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close() throws IOException;

    Object mnz(int i, Object... objArr);

    C0472xV sCU();

    long wcU(C0431tL c0431tL, long j) throws IOException;
}
