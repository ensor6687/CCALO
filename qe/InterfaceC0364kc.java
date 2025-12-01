package qe;

import java.io.IOException;
import java.util.List;
import okhttp3.internal.framed.ErrorCode;
import okhttp3.internal.framed.HeadersMode;

/* renamed from: qe.kc, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public interface InterfaceC0364kc {
    void CCU(int i, long j);

    void VcU(int i, int i2, List<C0355kC> list) throws IOException;

    void YcU(int i, ErrorCode errorCode);

    void fvU(boolean z, int i, InterfaceC0353jw interfaceC0353jw, int i2) throws IOException;

    Object mnz(int i, Object... objArr);

    void uvU(boolean z, boolean z2, int i, int i2, List<C0355kC> list, HeadersMode headersMode);

    void vcU(boolean z, int i, int i2);
}
