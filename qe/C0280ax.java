package qe;

import javax.net.SocketFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;

/* renamed from: qe.ax, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class C0280ax {
    public SocketFactory UU;
    public SSLContext bU;
    public SSLSocketFactory kU;

    C0280ax() {
    }

    public static Object OBz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 4:
                String str = (String) objArr[0];
                boolean z = false;
                if (str != null && str.length() != 0) {
                    int length = str.length();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            z = true;
                        } else if (!((Boolean) XT.uGz(324455, Character.valueOf(str.charAt(i2)))).booleanValue()) {
                            i2 = (i2 & 1) + (i2 | 1);
                        }
                    }
                }
                return Boolean.valueOf(z);
            default:
                return null;
        }
    }

    private Object yBz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                if (!((Boolean) objArr[0]).booleanValue()) {
                    SocketFactory socketFactory = this.UU;
                    return socketFactory != null ? socketFactory : SocketFactory.getDefault();
                }
                SSLContext sSLContext = this.bU;
                if (sSLContext != null) {
                    return sSLContext.getSocketFactory();
                }
                SSLSocketFactory sSLSocketFactory = this.kU;
                return sSLSocketFactory != null ? sSLSocketFactory : SSLSocketFactory.getDefault();
            default:
                return null;
        }
    }

    public Object mnz(int i, Object... objArr) {
        return yBz(i, objArr);
    }
}
