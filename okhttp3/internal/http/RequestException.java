package okhttp3.internal.http;

import java.io.IOException;
import qe.Xe;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class RequestException extends Exception {
    public RequestException(IOException iOException) {
        super(iOException);
    }

    private Object Xhz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                return (IOException) super.getCause();
            case 1550:
                return getCause();
            default:
                return null;
        }
    }

    @Override // java.lang.Throwable
    public IOException getCause() {
        return (IOException) Xhz(463501, new Object[0]);
    }

    @Override // java.lang.Throwable
    public /* bridge */ /* synthetic */ Throwable getCause() {
        return (Throwable) Xhz(336300, new Object[0]);
    }

    public Object mnz(int i, Object... objArr) {
        return Xhz(i, objArr);
    }
}
