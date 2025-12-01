package qe;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.List;
import okhttp3.internal.framed.ErrorCode;

/* renamed from: qe.lH, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class C0370lH extends AbstractRunnableC0219Gv {
    public final /* synthetic */ int bU;
    public final /* synthetic */ C0494yc gU;
    public final /* synthetic */ List kU;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0370lH(C0494yc c0494yc, String str, Object[] objArr, int i, List list) {
        super(str, objArr);
        this.gU = c0494yc;
        this.bU = i;
        this.kU = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [int] */
    public static boolean KU(int i) throws IOException {
        try {
            Socket socket = new Socket();
            try {
                socket.bind(new InetSocketAddress(InetAddress.getLocalHost(), i));
                socket.close();
                return false;
            } finally {
            }
        } catch (IOException e) {
            String message = e.getMessage();
            short sUU = (short) (KK.UU() ^ (((~(-1653249639)) & 1653262350) | ((~1653262350) & (-1653249639))));
            int[] iArr = new int["pv)\u007f~q".length()];
            Xr xr = new Xr("pv)\u007f~q");
            short s = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                iArr[s] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - ((sUU & s) + (sUU | s)));
                s = (s & 1) + (s | 1);
            }
            return message.contains(new String(iArr, 0, s));
        }
    }

    public static Object bTz(int i, Object... objArr) {
        char cCharAt;
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 4:
                String str = (String) objArr[0];
                int iIntValue = ((Integer) objArr[1]).intValue();
                int iIntValue2 = ((Integer) objArr[2]).intValue();
                int i2 = -1;
                if (iIntValue2 - iIntValue >= 2 && (((cCharAt = str.charAt(iIntValue)) >= 'a' && cCharAt <= 'z') || (cCharAt >= 'A' && cCharAt <= 'Z'))) {
                    while (true) {
                        int i3 = 1;
                        while (i3 != 0) {
                            int i4 = iIntValue ^ i3;
                            i3 = (iIntValue & i3) << 1;
                            iIntValue = i4;
                        }
                        if (iIntValue < iIntValue2) {
                            char cCharAt2 = str.charAt(iIntValue);
                            if (cCharAt2 < 'a' || cCharAt2 > 'z') {
                                if (cCharAt2 < 'A' || cCharAt2 > 'Z') {
                                    if (cCharAt2 < '0' || cCharAt2 > '9') {
                                        if (cCharAt2 != '+' && cCharAt2 != '-' && cCharAt2 != '.') {
                                            if (cCharAt2 == ':') {
                                                i2 = iIntValue;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return Integer.valueOf(i2);
            default:
                return null;
        }
    }

    private Object sTz(int i, Object... objArr) {
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 1:
                if (this.gU.ke.bcU(this.bU, this.kU)) {
                    try {
                        this.gU.pU.YcU(this.bU, ErrorCode.CANCEL);
                        synchronized (this.gU) {
                            this.gU.iU.remove(Integer.valueOf(this.bU));
                        }
                    } catch (IOException unused) {
                    }
                }
                return null;
            default:
                return super.mnz(iUU, objArr);
        }
    }

    @Override // qe.AbstractRunnableC0219Gv
    public Object mnz(int i, Object... objArr) {
        return sTz(i, objArr);
    }
}
