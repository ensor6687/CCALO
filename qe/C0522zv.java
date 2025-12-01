package qe;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.cert.CertificateException;
import java.util.List;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLProtocolException;
import javax.net.ssl.SSLSocket;

/* renamed from: qe.zv, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0522zv {
    public int UU = 0;
    public boolean bU;
    public final List<C0473xW> gU;
    public boolean kU;

    public C0522zv(List<C0473xW> list) {
        this.gU = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18, types: [int] */
    public static void QU(ByteBuffer byteBuffer) {
        if (byteBuffer.order() == ByteOrder.LITTLE_ENDIAN) {
            return;
        }
        int i = 18336000 ^ 1766859237;
        int i2 = (i | (-1749531581)) & ((~i) | (~(-1749531581)));
        int i3 = 1665821192 ^ 558410917;
        int i4 = ((~(-1107470306)) & i3) | ((~i3) & (-1107470306));
        int iUU = Bf.UU();
        short s = (short) ((iUU | i2) & ((~iUU) | (~i2)));
        short sUU = (short) (Bf.UU() ^ i4);
        int[] iArr = new int[" XTF$XJKKY\bKc_Q\r]aTVd\u0013ajik\u0018[_\u001bhfrslf\"hriohv".length()];
        Xr xr = new Xr(" XTF$XJKKY\bKc_Q\r]aTVd\u0013ajik\u0018[_\u001bhfrslf\"hriohv");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s2] = abstractC0283bUUU.kj((abstractC0283bUUU.bj(iHm) - (s + s2)) - sUU);
            s2 = (s2 & 1) + (s2 | 1);
        }
        throw new IllegalArgumentException(new String(iArr, 0, s2));
    }

    private Object rxz(int i, Object... objArr) {
        boolean z;
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                IOException iOException = (IOException) objArr[0];
                boolean z2 = true;
                this.bU = true;
                boolean z3 = false;
                if (this.kU && !(iOException instanceof ProtocolException) && !(iOException instanceof InterruptedIOException) && ((!((z = iOException instanceof SSLHandshakeException)) || !(iOException.getCause() instanceof CertificateException)) && !(iOException instanceof SSLPeerUnverifiedException))) {
                    if (!z && !(iOException instanceof SSLProtocolException)) {
                        z2 = false;
                    }
                    z3 = z2;
                }
                return Boolean.valueOf(z3);
            default:
                return null;
        }
    }

    public static Object uxz(int i, Object... objArr) {
        boolean z;
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 4:
                C0522zv c0522zv = (C0522zv) objArr[0];
                SSLSocket sSLSocket = (SSLSocket) objArr[1];
                int i2 = c0522zv.UU;
                while (true) {
                    if (i2 >= c0522zv.gU.size()) {
                        z = false;
                    } else if (((Boolean) c0522zv.gU.get(i2).mnz(293553, sSLSocket)).booleanValue()) {
                        z = true;
                    } else {
                        i2++;
                    }
                }
                return Boolean.valueOf(z);
            case 5:
                int iUU = ZK.UU();
                return new zq(QS.PU("SSYQ_O", (short) ((iUU | 14837) & ((~iUU) | (~14837)))));
            default:
                return null;
        }
    }

    public Object mnz(int i, Object... objArr) {
        return rxz(i, objArr);
    }
}
