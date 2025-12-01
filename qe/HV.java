package qe;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.logging.Logger;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class HV {
    public static final Logger UU = Logger.getLogger(HV.class.getName());

    private HV() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v29, types: [int] */
    public static Object Jdz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 3:
                return UU;
            case 4:
                File file = (File) objArr[0];
                if (file != null) {
                    return (InterfaceC0372lV) Jdz(242058, new FileOutputStream(file, true));
                }
                int iUU = qd.UU();
                throw new IllegalArgumentException(QS.PU("+-/'`|{]+1'&", (short) ((iUU | (-14480)) & ((~iUU) | (~(-14480))))));
            case 5:
                InterfaceC0372lV interfaceC0372lV = (InterfaceC0372lV) objArr[0];
                if (interfaceC0372lV != null) {
                    return new ZS(interfaceC0372lV);
                }
                int iUU2 = C0478xe.UU();
                short s = (short) (((~(-31493)) & iUU2) | ((~iUU2) & (-31493)));
                int[] iArr = new int["o-Ba`*\u0010e\u0012hY?".length()];
                Xr xr = new Xr("o-Ba`*\u0010e\u0012hY?");
                short s2 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    short s3 = C0495yd.UU[s2 % C0495yd.UU.length];
                    short s4 = s;
                    int i2 = s;
                    while (i2 != 0) {
                        int i3 = s4 ^ i2;
                        i2 = (s4 & i2) << 1;
                        s4 = i3 == true ? 1 : 0;
                    }
                    int i4 = s4 + s2;
                    int i5 = ((~i4) & s3) | ((~s3) & i4);
                    iArr[s2] = abstractC0283bUUU.kj((i5 & iBj) + (i5 | iBj));
                    s2 = (s2 & 1) + (s2 | 1);
                }
                throw new IllegalArgumentException(new String(iArr, 0, s2));
            case 6:
                OV ov = (OV) objArr[0];
                if (ov != null) {
                    return new C0509zS(ov);
                }
                int iUU3 = GZ.UU();
                short s5 = (short) ((iUU3 | 17685) & ((~iUU3) | (~17685)));
                int iUU4 = GZ.UU();
                throw new IllegalArgumentException(LX.pU("1iz\u0010\u000bT\n\u0007k%#c\u001e!", s5, (short) ((iUU4 | 22788) & ((~iUU4) | (~22788)))));
            case 7:
                File file2 = (File) objArr[0];
                if (file2 != null) {
                    return (InterfaceC0372lV) Jdz(242058, new FileOutputStream(file2));
                }
                throw new IllegalArgumentException(C0470xS.UU("-15/j\t\nm=E=>", (short) (C0478xe.UU() ^ (-23556))));
            case 8:
                return (InterfaceC0372lV) Jdz(15459, (OutputStream) objArr[0], new C0472xV());
            case 9:
                OutputStream outputStream = (OutputStream) objArr[0];
                C0472xV c0472xV = (C0472xV) objArr[1];
                if (outputStream != null) {
                    if (c0472xV != null) {
                        return new KL(c0472xV, outputStream);
                    }
                    throw new IllegalArgumentException(ServiceConnectionC0361kT.XU("\u007fuzs~\u0006\u00062PQ5\u0005\r\u0005\u0006", (short) (Bf.UU() ^ (-1565)), (short) (Bf.UU() ^ (-15001))));
                }
                int iUU5 = C0333iU.UU();
                short s6 = (short) (((~28909) & iUU5) | ((~iUU5) & 28909));
                int iUU6 = C0333iU.UU();
                short s7 = (short) (((~22617) & iUU6) | ((~iUU6) & 22617));
                int[] iArr2 = new int["_oVmlX#YJ-\u0015".length()];
                Xr xr2 = new Xr("_oVmlX#YJ-\u0015");
                short s8 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    iArr2[s8] = abstractC0283bUUU2.kj(((s8 * s7) ^ s6) + abstractC0283bUUU2.bj(iHm2));
                    int i6 = 1;
                    while (i6 != 0) {
                        int i7 = s8 ^ i6;
                        i6 = (s8 & i6) << 1;
                        s8 = i7 == true ? 1 : 0;
                    }
                }
                throw new IllegalArgumentException(new String(iArr2, 0, s8));
            case 10:
                Socket socket = (Socket) objArr[0];
                if (socket == null) {
                    throw new IllegalArgumentException(C0520zr.VU("\u0005R\u0014\u0005\u000fh8]6Y\"\u0013ZX", (short) (GZ.UU() ^ 27590)));
                }
                YL yl = new YL(socket);
                return (InterfaceC0372lV) yl.mnz(46365, (InterfaceC0372lV) Jdz(15459, socket.getOutputStream(), yl));
            case 11:
            case 16:
            default:
                return null;
            case 12:
                File file3 = (File) objArr[0];
                if (file3 != null) {
                    return (OV) Jdz(200863, new FileInputStream(file3));
                }
                throw new IllegalArgumentException(C0317gZ.KU("*,.&_{z\\*0&%", (short) (Xe.UU() ^ (-26688))));
            case 13:
                return (OV) Jdz(15464, (InputStream) objArr[0], new C0472xV());
            case 14:
                InputStream inputStream = (InputStream) objArr[0];
                C0472xV c0472xV2 = (C0472xV) objArr[1];
                if (inputStream != null) {
                    if (c0472xV2 != null) {
                        return new WL(c0472xV2, inputStream);
                    }
                    int iUU7 = Bf.UU();
                    short s9 = (short) (((~(-13546)) & iUU7) | ((~iUU7) & (-13546)));
                    int[] iArr3 = new int["wmngnuq\u001eHI)x|tq".length()];
                    Xr xr3 = new Xr("wmngnuq\u001eHI)x|tq");
                    int i8 = 0;
                    while (xr3.zm()) {
                        int iHm3 = xr3.hm();
                        AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                        iArr3[i8] = abstractC0283bUUU3.kj((s9 ^ i8) + abstractC0283bUUU3.bj(iHm3));
                        i8++;
                    }
                    throw new IllegalArgumentException(new String(iArr3, 0, i8));
                }
                short sUU = (short) (qd.UU() ^ (-26325));
                short sUU2 = (short) (qd.UU() ^ (-20791));
                int[] iArr4 = new int["\u001d!QmlN\u001c\"\u0018\u0017".length()];
                Xr xr4 = new Xr("\u001d!QmlN\u001c\"\u0018\u0017");
                int i9 = 0;
                while (xr4.zm()) {
                    int iHm4 = xr4.hm();
                    AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                    int iBj2 = abstractC0283bUUU4.bj(iHm4);
                    short s10 = sUU;
                    int i10 = i9;
                    while (i10 != 0) {
                        int i11 = s10 ^ i10;
                        i10 = (s10 & i10) << 1;
                        s10 = i11 == true ? 1 : 0;
                    }
                    iArr4[i9] = abstractC0283bUUU4.kj(((s10 & iBj2) + (s10 | iBj2)) - sUU2);
                    i9 = (i9 & 1) + (i9 | 1);
                }
                throw new IllegalArgumentException(new String(iArr4, 0, i9));
            case 15:
                Socket socket2 = (Socket) objArr[0];
                if (socket2 != null) {
                    YL yl2 = new YL(socket2);
                    return (OV) yl2.mnz(20616, (OV) Jdz(15464, socket2.getInputStream(), yl2));
                }
                int iUU8 = Bf.UU();
                short s11 = (short) (((~(-23200)) & iUU8) | ((~iUU8) & (-23200)));
                int[] iArr5 = new int["\u0005\u0002v\u007fz\u000b7UV:\n\u0012\n\u000b".length()];
                Xr xr5 = new Xr("\u0005\u0002v\u007fz\u000b7UV:\n\u0012\n\u000b");
                int i12 = 0;
                while (xr5.zm()) {
                    int iHm5 = xr5.hm();
                    AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                    int iBj3 = abstractC0283bUUU5.bj(iHm5);
                    int i13 = (s11 & s11) + (s11 | s11);
                    int i14 = s11;
                    while (i14 != 0) {
                        int i15 = i13 ^ i14;
                        i14 = (i13 & i14) << 1;
                        i13 = i15;
                    }
                    iArr5[i12] = abstractC0283bUUU5.kj(iBj3 - ((i13 & i12) + (i13 | i12)));
                    i12 = (i12 & 1) + (i12 | 1);
                }
                throw new IllegalArgumentException(new String(iArr5, 0, i12));
            case 17:
                return new YL((Socket) objArr[0]);
        }
    }

    public static OV PU(Socket socket) throws IOException {
        return (OV) Jdz(329615, socket);
    }

    public static InterfaceC0372lV QU(File file) throws FileNotFoundException {
        return (InterfaceC0372lV) Jdz(478957, file);
    }

    public static InterfaceC0372lV VU(File file) throws FileNotFoundException {
        return (InterfaceC0372lV) Jdz(185404, file);
    }

    public static InterfaceC0229Jw bU(InterfaceC0372lV interfaceC0372lV) {
        return (InterfaceC0229Jw) Jdz(288405, interfaceC0372lV);
    }

    public static OV kU(File file) throws FileNotFoundException {
        return (OV) Jdz(159662, file);
    }

    public static InterfaceC0372lV sink(Path path, OpenOption... openOptionArr) throws IOException {
        if (path != null) {
            return (InterfaceC0372lV) Jdz(242058, Files.newOutputStream(path, openOptionArr));
        }
        throw new IllegalArgumentException(ServiceConnectionC0361kT.gU("\ny\f~5QP2\u007f\u0006{z", (short) (C0333iU.UU() ^ 3993)));
    }

    public static OV source(Path path, OpenOption... openOptionArr) throws IOException {
        if (path != null) {
            return (OV) Jdz(200863, Files.newInputStream(path, openOptionArr));
        }
        int iUU = qd.UU();
        short s = (short) ((iUU | (-21433)) & ((~iUU) | (~(-21433))));
        int iUU2 = qd.UU();
        short s2 = (short) (((~(-18169)) & iUU2) | ((~iUU2) & (-18169)));
        int[] iArr = new int["\u0004s\u0006x/KJ,y\u007fut".length()];
        Xr xr = new Xr("\u0004s\u0006x/KJ,y\u007fut");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s3 = s;
            int i2 = i;
            while (i2 != 0) {
                int i3 = s3 ^ i2;
                i2 = (s3 & i2) << 1;
                s3 = i3 == true ? 1 : 0;
            }
            iArr[i] = abstractC0283bUUU.kj(s3 + iBj + s2);
            int i4 = 1;
            while (i4 != 0) {
                int i5 = i ^ i4;
                i4 = (i & i4) << 1;
                i = i5;
            }
        }
        throw new IllegalArgumentException(new String(iArr, 0, i));
    }

    public static InterfaceC0372lV uU(Socket socket) throws IOException {
        return (InterfaceC0372lV) Jdz(406860, socket);
    }

    public static InterfaceC0353jw vU(OV ov) {
        return (InterfaceC0353jw) Jdz(303856, ov);
    }
}
