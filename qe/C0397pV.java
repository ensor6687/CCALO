package qe;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.List;

/* renamed from: qe.pV, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class C0397pV implements InterfaceC0347jW {
    C0397pV() {
    }

    private Object FVz(int i, Object... objArr) throws UnknownHostException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 381:
                String str = (String) objArr[0];
                if (str != null) {
                    return Arrays.asList(InetAddress.getAllByName(str));
                }
                int iUU = KK.UU();
                throw new UnknownHostException(C0520zr.VU("}?/\n\u0019O\u0002\u000f\u000fyy@`[+M", (short) ((iUU | (-19686)) & ((~iUU) | (~(-19686))))));
            default:
                return null;
        }
    }

    @Override // qe.InterfaceC0347jW
    public List<InetAddress> IvU(String str) throws UnknownHostException {
        return (List) FVz(412381, str);
    }

    @Override // qe.InterfaceC0347jW
    public Object mnz(int i, Object... objArr) {
        return FVz(i, objArr);
    }
}
