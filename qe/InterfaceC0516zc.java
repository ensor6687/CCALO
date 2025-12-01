package qe;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import okhttp3.internal.framed.ErrorCode;

/* renamed from: qe.zc, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public interface InterfaceC0516zc extends Closeable {
    void CCU(int i, long j) throws IOException;

    void KCU(boolean z, boolean z2, int i, int i2, List<C0355kC> list) throws IOException;

    void MPU(C0305fN c0305fN) throws IOException;

    void TvU(int i, ErrorCode errorCode, byte[] bArr) throws IOException;

    void VcU(int i, int i2, List<C0355kC> list) throws IOException;

    void XvU(int i, List<C0355kC> list) throws IOException;

    void YcU(int i, ErrorCode errorCode) throws IOException;

    void eCU(C0305fN c0305fN) throws IOException;

    void flush() throws IOException;

    void gCU(boolean z, int i, List<C0355kC> list) throws IOException;

    void gvU(boolean z, int i, C0431tL c0431tL, int i2) throws IOException;

    Object mnz(int i, Object... objArr);

    void rvU() throws IOException;

    void vcU(boolean z, int i, int i2) throws IOException;
}
