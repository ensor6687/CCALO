package qe;

import java.net.MalformedURLException;
import java.net.UnknownHostException;
import javax.net.ssl.SSLSocket;

/* renamed from: qe.oV, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class C0390oV extends AbstractC0217Fv {
    C0390oV() {
    }

    private Object qVz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                break;
            case 2:
                break;
            case 3:
                ((C0473xW) objArr[0]).mnz(72101, (SSLSocket) objArr[1], Boolean.valueOf(((Boolean) objArr[2]).booleanValue()));
                break;
            case 5:
                ((C0356kH) ((PW) objArr[0])).mnz(278101, (InterfaceC0450vW) objArr[1], Boolean.valueOf(((Boolean) objArr[2]).booleanValue()));
                break;
            case 10:
                ((C0373lW) objArr[0]).mnz(154507, (C0483xw) objArr[1]);
                break;
            case 12:
                C0288bv c0288bv = (C0288bv) objArr[0];
                c0288bv.XU = (InterfaceC0210Bv) objArr[1];
                c0288bv.BU = null;
                break;
        }
        return null;
    }

    @Override // qe.AbstractC0217Fv
    public C0508zP jf(String str) throws MalformedURLException, UnknownHostException {
        return (C0508zP) qVz(169958, str);
    }

    @Override // qe.AbstractC0217Fv
    public Object mnz(int i, Object... objArr) {
        return qVz(i, objArr);
    }
}
