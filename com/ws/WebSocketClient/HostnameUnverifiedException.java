package com.ws.WebSocketClient;

import javax.net.ssl.SSLSocket;
import qe.AbstractC0283bU;
import qe.Bf;
import qe.KK;
import qe.Xe;
import qe.Xr;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class HostnameUnverifiedException extends WebSocketException {
    private static final long serialVersionUID = 1;
    public final String mHostname;
    public final SSLSocket mSSLSocket;

    public HostnameUnverifiedException(SSLSocket sSLSocket, String str) {
        WebSocketError webSocketError = WebSocketError.HOSTNAME_UNVERIFIED;
        Object[] objArr = {stringifyPrincipal(sSLSocket), str};
        short sUU = (short) (KK.UU() ^ (-12685));
        int[] iArr = new int["j}y3uv\u0003\u0004wsunk}m'uk$wjf ocbn m\u0019\\f[h\u0014aae\u0010\\OaOS\n]PL\u0006J\\SGDTDB|DJMMF8C:szvDx".length()];
        Xr xr = new Xr("j}y3uv\u0003\u0004wsunk}m'uk$wjf ocbn m\u0019\\f[h\u0014aae\u0010\\OaOS\n]PL\u0006J\\SGDTDB|DJMMF8C:szvDx");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[i] = abstractC0283bUUU.kj((sUU & sUU) + (sUU | sUU) + i + abstractC0283bUUU.bj(iHm));
            int i2 = 1;
            while (i2 != 0) {
                int i3 = i ^ i2;
                i2 = (i & i2) << 1;
                i = i3;
            }
        }
        super(webSocketError, String.format(new String(iArr, 0, i), objArr));
        this.mSSLSocket = sSLSocket;
        this.mHostname = str;
    }

    private Object Scz(int i, Object... objArr) {
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 2:
                return this.mHostname;
            case 3:
                return this.mSSLSocket;
            default:
                return super.mnz(iUU, objArr);
        }
    }

    private static String stringifyPrincipal(SSLSocket sSLSocket) {
        return (String) ycz(391409, sSLSocket);
    }

    public static Object ycz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 9:
                SSLSocket sSLSocket = (SSLSocket) objArr[0];
                int iUU = Bf.UU();
                short s = (short) ((iUU | (-31569)) & ((~iUU) | (~(-31569))));
                int[] iArr = new int["\u0002\t\u0005R\u0007".length()];
                Xr xr = new Xr("\u0002\t\u0005R\u0007");
                int i2 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    iArr[i2] = abstractC0283bUUU.kj((((~i2) & s) | ((~s) & i2)) + abstractC0283bUUU.bj(iHm));
                    int i3 = 1;
                    while (i3 != 0) {
                        int i4 = i2 ^ i3;
                        i3 = (i2 & i3) << 1;
                        i2 = i4;
                    }
                }
                try {
                    return String.format(new String(iArr, 0, i2), sSLSocket.getSession().getPeerPrincipal().toString());
                } catch (Exception unused) {
                    return "";
                }
            default:
                return null;
        }
    }

    public String getHostname() {
        return (String) Scz(236902, new Object[0]);
    }

    public SSLSocket getSSLSocket() {
        return (SSLSocket) Scz(422303, new Object[0]);
    }

    @Override // com.ws.WebSocketClient.WebSocketException
    public Object mnz(int i, Object... objArr) {
        return Scz(i, objArr);
    }
}
