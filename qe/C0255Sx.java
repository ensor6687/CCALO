package qe;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.net.Socket;

/* renamed from: qe.Sx, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class C0255Sx {
    private static final String KU;
    public final int UU;
    public final String bU;
    public final C0330hx gU;
    public final Socket kU;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [int] */
    static {
        int i = 1039524714 ^ (-1039499308);
        int iUU = KK.UU() ^ ((265937796 | (-430007283)) & ((~265937796) | (~(-430007283))));
        int iUU2 = KK.UU();
        short s = (short) (((~i) & iUU2) | ((~iUU2) & i));
        short sUU = (short) (KK.UU() ^ iUU);
        int[] iArr = new int["a\u0011".length()];
        Xr xr = new Xr("a\u0011");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s2] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (C0495yd.UU[s2 % C0495yd.UU.length] ^ ((s2 * sUU) + s)));
            s2 = (s2 & 1) + (s2 | 1);
        }
        KU = new String(iArr, 0, s2);
    }

    public C0255Sx(Socket socket, String str, int i, C0330hx c0330hx) {
        this.kU = socket;
        this.bU = str;
        this.UU = i;
        this.gU = c0330hx;
    }

    public static void KU(C0255Sx c0255Sx, InputStream inputStream) throws IOException {
        lmz(375953, c0255Sx, inputStream);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v23, types: [int] */
    public static Object lmz(int i, Object... objArr) throws IOException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 3:
                InputStream inputStream = (InputStream) objArr[1];
                while (true) {
                    int i2 = 0;
                    while (true) {
                        int i3 = inputStream.read();
                        if (i3 == -1) {
                            int iUU = qd.UU();
                            short s = (short) (((~(-20926)) & iUU) | ((~iUU) & (-20926)));
                            int iUU2 = qd.UU();
                            throw new EOFException(ServiceConnectionC0361kT.XU("EZX\u0014Zd[\u0018h`\u001bpec\u001fsuther&mzxw+\u0001us/\u0001\u0004\u0002\f\u000e5\n|\u000b\u0010\u007f\u000e<\u0015\u007f\u0013@\u0014\b\u0005\b\u000e\f\fH\u001f\u0019\u0011%\u001e\u0014\u0013%\u0017\u0017 .c", s, (short) ((iUU2 | (-6848)) & ((~iUU2) | (~(-6848))))));
                        }
                        if (i3 == 10) {
                            if (i2 == 0) {
                            }
                        } else if (i3 != 13) {
                            i2 = (i2 & 1) + (i2 | 1);
                        } else {
                            int i4 = inputStream.read();
                            if (i4 == -1) {
                                int iUU3 = Bf.UU();
                                short s2 = (short) ((iUU3 | (-24044)) & ((~iUU3) | (~(-24044))));
                                int[] iArr = new int["#86q8B9uF>xNCA|QSRFCP\u0004KXVU\t^SQ\r^a_ik\u0013gZhm]k\u001ar]p\u001eqebekii&|vn\u0003{qp\u0003tt}\f3u{\u000b|\u000b9{;\u007f~\u0011\u0012\n\u0003\n\tD\u0018\f\u001c\u001e\u001c\u0019Y".length()];
                                Xr xr = new Xr("#86q8B9uF>xNCA|QSRFCP\u0004KXVU\t^SQ\r^a_ik\u0013gZhm]k\u001ar]p\u001eqebekii&|vn\u0003{qp\u0003tt}\f3u{\u000b|\u000b9{;\u007f~\u0011\u0012\n\u0003\n\tD\u0018\f\u001c\u001e\u001c\u0019Y");
                                short s3 = 0;
                                while (xr.zm()) {
                                    int iHm = xr.hm();
                                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                                    iArr[s3] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (s2 + s3));
                                    s3 = (s3 & 1) + (s3 | 1);
                                }
                                throw new EOFException(new String(iArr, 0, s3));
                            }
                            if (i4 != 10) {
                                i2 = (i2 & 2) + (i2 | 2);
                            } else if (i2 == 0) {
                            }
                        }
                    }
                }
                return null;
            default:
                return null;
        }
    }
}
