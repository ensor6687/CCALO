package qe;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.net.InetAddress;
import java.net.Socket;

/* renamed from: qe.oW, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public /* synthetic */ class C0391oW {
    public static Boolean UU = null;

    public static Object QVz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                ZP zp = (ZP) objArr[0];
                AbstractC0246Pv abstractC0246Pv = (AbstractC0246Pv) objArr[1];
                if (abstractC0246Pv == null) {
                    int iUU = Xe.UU();
                    throw new NullPointerException(C0290cX.uU("\u001c(\u001c0UqpR &\u001c\u001b", (short) (((~(-3879)) & iUU) | ((~iUU) & (-3879))), (short) (Xe.UU() ^ (-1567))));
                }
                if (zp != null) {
                    int iUU2 = KK.UU();
                    if (((String) zp.mnz(288401, C0520zr.VU("\fj\u0016>\\(\u0014+\u0017JAZ", (short) ((iUU2 | (-18054)) & ((~iUU2) | (~(-18054))))))) != null) {
                        int iUU3 = Bf.UU();
                        short s = (short) (((~(-1422)) & iUU3) | ((~iUU3) & (-1422)));
                        int[] iArr = new int["Vndvma^n^\\\u0017^ZUWWc*\u000f1\\Z_OW\\\u0014:^TH".length()];
                        Xr xr = new Xr("Vndvma^n^\\\u0017^ZUWWc*\u000f1\\Z_OW\\\u0014:^TH");
                        int i2 = 0;
                        while (xr.zm()) {
                            int iHm = xr.hm();
                            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                            int iBj = abstractC0283bUUU.bj(iHm);
                            int i3 = s + i2;
                            while (iBj != 0) {
                                int i4 = i3 ^ iBj;
                                iBj = (i3 & iBj) << 1;
                                i3 = i4;
                            }
                            iArr[i2] = abstractC0283bUUU.kj(i3);
                            i2++;
                        }
                        throw new IllegalArgumentException(new String(iArr, 0, i2));
                    }
                }
                if (zp != null) {
                    int iUU4 = Bf.UU();
                    if (((String) zp.mnz(298701, C0317gZ.KU("\r86;+38o\u000e&.&2%", (short) ((iUU4 | (-18802)) & ((~iUU4) | (~(-18802))))))) != null) {
                        throw new IllegalArgumentException(C0300eb.QU("s\u000e\u0002\u0016\u000b\u0001{\u000e{{4}wttv!iLp\u001a\u001a\u001d\u000f\u0015\u001cQq\b\u0012\b\u0016f", (short) (GZ.UU() ^ 29306)));
                    }
                }
                return new C0275Zv(zp, abstractC0246Pv);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v68, types: [int] */
    public static boolean vU(int i) throws IOException {
        boolean z = false;
        try {
            Socket socket = new Socket(InetAddress.getLocalHost(), i);
            try {
                socket.setTcpNoDelay(true);
                PrintStream printStream = new PrintStream(socket.getOutputStream());
                printStream.write(0);
                int i2 = ((~1045788218) & 1045765611) | ((~1045765611) & 1045788218);
                int iUU = GZ.UU();
                printStream.print(C0470xS.kU("\u001c11&ki", (short) ((iUU | i2) & ((~iUU) | (~i2)))));
                BufferedInputStream bufferedInputStream = new BufferedInputStream(socket.getInputStream());
                byte[] bArr = new byte[((~1071860352) & 1071858304) | ((~1071858304) & 1071860352)];
                socket.setSoTimeout((1352619495 | 1352619501) & ((~1352619495) | (~1352619501)));
                if (bufferedInputStream.read(bArr) > 0) {
                    String str = new String(bArr);
                    int i3 = 1618695599 ^ 2067995940;
                    int i4 = (i3 | 456670153) & ((~i3) | (~456670153));
                    int i5 = ((~1975154723) & 235715689) | ((~235715689) & 1975154723);
                    int i6 = ((~2075575673) & i5) | ((~i5) & 2075575673);
                    int iUU2 = C0333iU.UU();
                    short s = (short) (((~i4) & iUU2) | ((~iUU2) & i4));
                    int iUU3 = C0333iU.UU();
                    short s2 = (short) ((iUU3 | i6) & ((~iUU3) | (~i6)));
                    int[] iArr = new int["L>B<9I97\u00126HC3?:,6\t)553=0163~\"\u001f1.9\u001c'&!\u001e\u00192%\u0019\u0011\u007f".length()];
                    Xr xr = new Xr("L>B<9I97\u00126HC3?:,6\t)553=0163~\"\u001f1.9\u001c'&!\u001e\u00192%\u0019\u0011\u007f");
                    short s3 = 0;
                    while (xr.zm()) {
                        int iHm = xr.hm();
                        AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                        int iBj = abstractC0283bUUU.bj(iHm);
                        int i7 = (s & s3) + (s | s3);
                        while (iBj != 0) {
                            int i8 = i7 ^ iBj;
                            iBj = (i7 & iBj) << 1;
                            i7 = i8;
                        }
                        iArr[s3] = abstractC0283bUUU.kj((i7 & s2) + (i7 | s2));
                        s3 = (s3 & 1) + (s3 | 1);
                    }
                    if (str.startsWith(new String(iArr, 0, s3))) {
                        short sUU = (short) (KK.UU() ^ ((817857637 | (-817885152)) & ((~817857637) | (~(-817885152)))));
                        int[] iArr2 = new int["u\u000b\u000b\u007fXz\t\u000b\u000b\u0017\f\u000f\u0016\u0015bstuvwxyz{|}~\u007f\u0001\u0002\u0003\u0004\u0005b`".length()];
                        Xr xr2 = new Xr("u\u000b\u000b\u007fXz\t\u000b\u000b\u0017\f\u000f\u0016\u0015bstuvwxyz{|}~\u007f\u0001\u0002\u0003\u0004\u0005b`");
                        int i9 = 0;
                        while (xr2.zm()) {
                            int iHm2 = xr2.hm();
                            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                            int iBj2 = abstractC0283bUUU2.bj(iHm2);
                            short s4 = sUU;
                            int i10 = sUU;
                            while (i10 != 0) {
                                int i11 = s4 ^ i10;
                                i10 = (s4 & i10) << 1;
                                s4 = i11 == true ? 1 : 0;
                            }
                            int i12 = i9;
                            while (i12 != 0) {
                                int i13 = s4 ^ i12;
                                i12 = (s4 & i12) << 1;
                                s4 = i13 == true ? 1 : 0;
                            }
                            iArr2[i9] = abstractC0283bUUU2.kj(iBj2 - s4);
                            i9 = (i9 & 1) + (i9 | 1);
                        }
                        printStream.print(new String(iArr2, 0, i9));
                        if (bufferedInputStream.read(bArr) > 0) {
                            String str2 = new String(bArr);
                            int i14 = 1684400260 ^ (-1684395299);
                            int i15 = (1030940301 | (-1030934950)) & ((~1030940301) | (~(-1030934950)));
                            int iUU4 = Bf.UU();
                            short s5 = (short) (((~i14) & iUU4) | ((~iUU4) & i14));
                            int iUU5 = Bf.UU();
                            if (str2.startsWith(XW.jU("@6", s5, (short) ((iUU5 | i15) & ((~iUU5) | (~i15)))))) {
                                z = true;
                            }
                        }
                    }
                }
                socket.close();
            } finally {
            }
        } catch (IOException e) {
        }
        return z;
    }
}
