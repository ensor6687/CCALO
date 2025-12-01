package qe;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import okhttp3.Protocol;

/* renamed from: qe.xc, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class C0476xc {
    public String UU;
    public boolean VU;
    public Socket bU;
    public InterfaceC0229Jw gU;
    public InterfaceC0353jw vU;
    public AbstractC0263Xc KU = AbstractC0263Xc.UU;
    public Protocol kU = Protocol.SPDY_3;
    public InterfaceC0294dN PU = InterfaceC0294dN.UU;

    public C0476xc(boolean z) throws IOException {
        this.VU = z;
    }

    private Object mXz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                this.PU = (InterfaceC0294dN) objArr[0];
                return this;
            case 2:
                Socket socket = (Socket) objArr[0];
                return (C0476xc) mnz(391403, socket, ((InetSocketAddress) socket.getRemoteSocketAddress()).getHostName(), (InterfaceC0353jw) HV.Jdz(303856, HV.PU(socket)), (InterfaceC0229Jw) HV.Jdz(288405, HV.uU(socket)));
            case 3:
                Socket socket2 = (Socket) objArr[0];
                String str = (String) objArr[1];
                InterfaceC0353jw interfaceC0353jw = (InterfaceC0353jw) objArr[2];
                InterfaceC0229Jw interfaceC0229Jw = (InterfaceC0229Jw) objArr[3];
                this.bU = socket2;
                this.UU = str;
                this.vU = interfaceC0353jw;
                this.gU = interfaceC0229Jw;
                return this;
            default:
                return null;
        }
    }

    public C0476xc jKU(Socket socket) throws IOException {
        return (C0476xc) mXz(36052, socket);
    }

    public Object mnz(int i, Object... objArr) {
        return mXz(i, objArr);
    }
}
