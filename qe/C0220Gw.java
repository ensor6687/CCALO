package qe;

import java.io.IOException;

/* renamed from: qe.Gw, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class C0220Gw implements InterfaceC0372lV {
    public final /* synthetic */ InterfaceC0372lV UU;
    public final /* synthetic */ C0403pw bU;

    public C0220Gw(C0403pw c0403pw, InterfaceC0372lV interfaceC0372lV) {
        this.bU = c0403pw;
        this.UU = interfaceC0372lV;
    }

    public static Object Zdz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 2:
                String str = (String) objArr[0];
                if (str == null) {
                    return null;
                }
                if (str.indexOf(92) < 0) {
                    return str;
                }
                int length = str.length();
                StringBuilder sb = new StringBuilder();
                int i2 = 0;
                boolean z = false;
                while (i2 < length) {
                    char cCharAt = str.charAt(i2);
                    if (cCharAt != '\\' || z) {
                        sb.append(cCharAt);
                        z = false;
                    } else {
                        z = true;
                    }
                    int i3 = 1;
                    while (i3 != 0) {
                        int i4 = i2 ^ i3;
                        i3 = (i2 & i3) << 1;
                        i2 = i4;
                    }
                }
                return sb.toString();
            case 3:
                String str2 = (String) objArr[0];
                if (str2 == null) {
                    return null;
                }
                int length2 = str2.length();
                if (length2 < 2 || str2.charAt(0) != '\"') {
                    return str2;
                }
                int i5 = length2 - 1;
                return str2.charAt(i5) != '\"' ? str2 : (String) Zdz(329602, str2.substring(1, i5));
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v31, types: [int] */
    private Object xdz(int i, Object... objArr) throws IOException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 388:
                C0431tL c0431tL = (C0431tL) objArr[0];
                long jLongValue = ((Long) objArr[1]).longValue();
                this.bU.mnz(391410, new Object[0]);
                try {
                    try {
                        this.UU.LCU(c0431tL, jLongValue);
                        this.bU.XKU(true);
                        return null;
                    } catch (IOException e) {
                        throw this.bU.lKU(e);
                    }
                } finally {
                }
            case 844:
                this.bU.mnz(128760, new Object[0]);
                try {
                    try {
                        this.UU.close();
                        this.bU.XKU(true);
                        return null;
                    } catch (IOException e2) {
                        throw this.bU.lKU(e2);
                    }
                } finally {
                }
            case 1317:
                this.bU.mnz(412010, new Object[0]);
                try {
                    try {
                        this.UU.flush();
                        this.bU.XKU(true);
                        return null;
                    } catch (IOException e3) {
                        throw this.bU.lKU(e3);
                    }
                } finally {
                }
            case 4252:
                return this.bU;
            case 4856:
                int iUU = Xe.UU();
                short s = (short) ((iUU | (-27782)) & ((~iUU) | (~(-27782))));
                int iUU2 = Xe.UU();
                short s2 = (short) ((iUU2 | (-428)) & ((~iUU2) | (~(-428))));
                int[] iArr = new int["2id^@\nD\u0019}\r\u0004G.D\u001f='(".length()];
                Xr xr = new Xr("2id^@\nD\u0019}\r\u0004G.D\u001f='(");
                short s3 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    int i2 = s3 * s2;
                    int i3 = (i2 | s) & ((~i2) | (~s));
                    while (iBj != 0) {
                        int i4 = i3 ^ iBj;
                        iBj = (i3 & iBj) << 1;
                        i3 = i4;
                    }
                    iArr[s3] = abstractC0283bUUU.kj(i3);
                    s3 = (s3 & 1) + (s3 | 1);
                }
                StringBuilder sbAppend = new StringBuilder(new String(iArr, 0, s3)).append(this.UU);
                int iUU3 = KK.UU();
                return sbAppend.append(C0520zr.VU("<", (short) ((iUU3 | (-3964)) & ((~iUU3) | (~(-3964)))))).toString();
            default:
                return null;
        }
    }

    @Override // qe.InterfaceC0372lV
    public void LCU(C0431tL c0431tL, long j) throws IOException {
        xdz(268188, c0431tL, Long.valueOf(j));
    }

    @Override // qe.InterfaceC0372lV, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        xdz(26594, new Object[0]);
    }

    @Override // qe.InterfaceC0372lV, java.io.Flushable
    public void flush() throws IOException {
        xdz(258817, new Object[0]);
    }

    @Override // qe.InterfaceC0372lV
    public Object mnz(int i, Object... objArr) {
        return xdz(i, objArr);
    }

    @Override // qe.InterfaceC0372lV
    public C0472xV sCU() {
        return (C0472xV) xdz(313252, new Object[0]);
    }

    public String toString() {
        return (String) xdz(488956, new Object[0]);
    }
}
