package qe;

import com.ws.WebSocketClient.HostnameUnverifiedException;
import com.ws.WebSocketClient.WebSocketError;
import com.ws.WebSocketClient.WebSocketException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.List;
import java.util.Map;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* renamed from: qe.Ox, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class C0245Ox {
    public final SSLSocketFactory KU;
    public final JT PU;
    public Socket UU;
    public final int bU;
    public final String gU;
    public final int kU;
    public final C0255Sx vU;

    public C0245Ox(Socket socket, JT jt, int i) {
        this(socket, jt, i, null, null, null, 0);
    }

    public C0245Ox(Socket socket, JT jt, int i, C0255Sx c0255Sx, SSLSocketFactory sSLSocketFactory, String str, int i2) {
        this.UU = socket;
        this.PU = jt;
        this.bU = i;
        this.vU = c0255Sx;
        this.KU = sSLSocketFactory;
        this.gU = str;
        this.kU = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v147, types: [int] */
    /* JADX WARN: Type inference failed for: r0v179, types: [int] */
    /* JADX WARN: Type inference failed for: r0v217, types: [int] */
    public static Object Xwz(int i, Object... objArr) throws WebSocketException, IOException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 3:
                C0245Ox c0245Ox = (C0245Ox) objArr[0];
                try {
                    C0255Sx c0255Sx = c0245Ox.vU;
                    Object[] objArr2 = {c0255Sx.bU, Integer.valueOf(c0255Sx.UU)};
                    int iUU = qd.UU();
                    String str = String.format(Lq.xU("OU@H\u0003", (short) ((iUU | (-2962)) & ((~iUU) | (~(-2962))))), objArr2);
                    StringBuilder sb = new StringBuilder();
                    int iUU2 = Bf.UU();
                    short s = (short) (((~(-17107)) & iUU2) | ((~iUU2) & (-17107)));
                    short sUU = (short) (Bf.UU() ^ (-26820));
                    int[] iArr = new int["vA\u00070#5GG".length()];
                    Xr xr = new Xr("vA\u00070#5GG");
                    int i2 = 0;
                    while (xr.zm()) {
                        int iHm = xr.hm();
                        AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                        iArr[i2] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (C0495yd.UU[i2 % C0495yd.UU.length] ^ ((i2 * sUU) + s)));
                        i2++;
                    }
                    StringBuilder sbAppend = sb.append(new String(iArr, 0, i2)).append(str);
                    int iUU3 = KK.UU();
                    StringBuilder sbAppend2 = sbAppend.append(C0470xS.UU("t\u001e+,)\t\f\n\u000ejh(PUW\u001e\u0005", (short) (((~(-26442)) & iUU3) | ((~iUU3) & (-26442))))).append(str);
                    int iUU4 = C0478xe.UU();
                    short s2 = (short) ((iUU4 | (-23352)) & ((~iUU4) | (~(-23352))));
                    int iUU5 = C0478xe.UU();
                    short s3 = (short) (((~(-26332)) & iUU5) | ((~iUU5) & (-26332)));
                    int[] iArr2 = new int["<:".length()];
                    Xr xr2 = new Xr("<:");
                    short s4 = 0;
                    while (xr2.zm()) {
                        int iHm2 = xr2.hm();
                        AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                        iArr2[s4] = abstractC0283bUUU2.kj((abstractC0283bUUU2.bj(iHm2) - (s2 + s4)) + s3);
                        s4 = (s4 & 1) + (s4 | 1);
                    }
                    String str2 = new String(iArr2, 0, s4);
                    StringBuilder sbAppend3 = sbAppend2.append(str2);
                    for (Map.Entry<String, List<String>> entry : c0255Sx.gU.PU.entrySet()) {
                        String key = entry.getKey();
                        for (String str3 : entry.getValue()) {
                            if (str3 == null) {
                                str3 = "";
                            }
                            StringBuilder sbAppend4 = sbAppend3.append(key);
                            int iUU6 = KK.UU();
                            short s5 = (short) ((iUU6 | (-20775)) & ((~iUU6) | (~(-20775))));
                            int iUU7 = KK.UU();
                            short s6 = (short) ((iUU7 | (-7239)) & ((~iUU7) | (~(-7239))));
                            int[] iArr3 = new int["o$".length()];
                            Xr xr3 = new Xr("o$");
                            int i3 = 0;
                            while (xr3.zm()) {
                                int iHm3 = xr3.hm();
                                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                                int iBj = abstractC0283bUUU3.bj(iHm3);
                                int i4 = i3 * s6;
                                iArr3[i3] = abstractC0283bUUU3.kj((((~s5) & i4) | ((~i4) & s5)) + iBj);
                                i3++;
                            }
                            StringBuilder sbAppend5 = sbAppend4.append(new String(iArr3, 0, i3)).append(str3);
                            short sUU2 = (short) (qd.UU() ^ (-7418));
                            int[] iArr4 = new int["\u00031".length()];
                            Xr xr4 = new Xr("\u00031");
                            short s7 = 0;
                            while (xr4.zm()) {
                                int iHm4 = xr4.hm();
                                AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                                int iBj2 = abstractC0283bUUU4.bj(iHm4);
                                short s8 = C0495yd.UU[s7 % C0495yd.UU.length];
                                int i5 = (sUU2 & s7) + (sUU2 | s7);
                                iArr4[s7] = abstractC0283bUUU4.kj(iBj2 - (((~i5) & s8) | ((~s8) & i5)));
                                int i6 = 1;
                                while (i6 != 0) {
                                    int i7 = s7 ^ i6;
                                    i6 = (s7 & i6) << 1;
                                    s7 = i7 == true ? 1 : 0;
                                }
                            }
                            sbAppend5.append(new String(iArr4, 0, s7));
                        }
                    }
                    String str4 = c0255Sx.gU.kU;
                    if (str4 != null && str4.length() != 0) {
                        String str5 = c0255Sx.gU.gU;
                        if (str5 == null) {
                            str5 = "";
                        }
                        short sUU3 = (short) (C0333iU.UU() ^ 25565);
                        int[] iArr5 = new int["J\u0018]G\u0015".length()];
                        Xr xr5 = new Xr("J\u0018]G\u0015");
                        short s9 = 0;
                        while (xr5.zm()) {
                            int iHm5 = xr5.hm();
                            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                            iArr5[s9] = abstractC0283bUUU5.kj(sUU3 + s9 + abstractC0283bUUU5.bj(iHm5));
                            s9 = (s9 & 1) + (s9 | 1);
                        }
                        String str6 = String.format(new String(iArr5, 0, s9), str4, str5);
                        int iUU8 = C0333iU.UU();
                        StringBuilder sbAppend6 = sbAppend3.append(C0317gZ.KU("\u001895==o\u000364'-/%5\u001b-!&$nSt\u0013$\u0019\u0012M", (short) (((~24704) & iUU8) | ((~iUU8) & 24704)))).append(C0273Zp.bU(str6));
                        short sUU4 = (short) (qd.UU() ^ (-4715));
                        int[] iArr6 = new int["?;".length()];
                        Xr xr6 = new Xr("?;");
                        int i8 = 0;
                        while (xr6.zm()) {
                            int iHm6 = xr6.hm();
                            AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                            int iBj3 = abstractC0283bUUU6.bj(iHm6);
                            int i9 = ((~i8) & sUU4) | ((~sUU4) & i8);
                            while (iBj3 != 0) {
                                int i10 = i9 ^ iBj3;
                                iBj3 = (i9 & iBj3) << 1;
                                i9 = i10;
                            }
                            iArr6[i8] = abstractC0283bUUU6.kj(i9);
                            int i11 = 1;
                            while (i11 != 0) {
                                int i12 = i8 ^ i11;
                                i11 = (i8 & i11) << 1;
                                i8 = i12;
                            }
                        }
                        sbAppend6.append(new String(iArr6, 0, i8));
                    }
                    byte[] bArr = (byte[]) C0293cx.vBz(468656, sbAppend3.append(str2).toString());
                    OutputStream outputStream = c0255Sx.kU.getOutputStream();
                    outputStream.write(bArr);
                    outputStream.flush();
                    InputStream inputStream = c0255Sx.kU.getInputStream();
                    int iUU9 = C0478xe.UU();
                    short s10 = (short) (((~(-32052)) & iUU9) | ((~iUU9) & (-32052)));
                    short sUU5 = (short) (C0478xe.UU() ^ (-32423));
                    int[] iArr7 = new int["om^DN".length()];
                    Xr xr7 = new Xr("om^DN");
                    short s11 = 0;
                    while (xr7.zm()) {
                        int iHm7 = xr7.hm();
                        AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
                        int iBj4 = abstractC0283bUUU7.bj(iHm7);
                        int i13 = s10 + s11;
                        while (iBj4 != 0) {
                            int i14 = i13 ^ iBj4;
                            iBj4 = (i13 & iBj4) << 1;
                            i13 = i14;
                        }
                        iArr7[s11] = abstractC0283bUUU7.kj(i13 - sUU5);
                        s11 = (s11 & 1) + (s11 | 1);
                    }
                    String strGU = C0293cx.gU(inputStream, new String(iArr7, 0, s11));
                    if (strGU == null || strGU.length() == 0) {
                        short sUU6 = (short) (C0333iU.UU() ^ 2166);
                        int[] iArr8 = new int["\u0006\u0019\u0015N \u0012\u001f\u001b\u0019\u0017\u001b\fE\u000b\u0016\u0012\u000f@\u0014\u0007\u0003<\f\r\t\u0011\u00116\ty\u0006\tv\u0003/r|q~*ww{&hsqvbim\u001e^\u001cnnZlli\u0015`\\`V\u001e".length()];
                        Xr xr8 = new Xr("\u0006\u0019\u0015N \u0012\u001f\u001b\u0019\u0017\u001b\fE\u000b\u0016\u0012\u000f@\u0014\u0007\u0003<\f\r\t\u0011\u00116\ty\u0006\tv\u0003/r|q~*ww{&hsqvbim\u001e^\u001cnnZlli\u0015`\\`V\u001e");
                        int i15 = 0;
                        while (xr8.zm()) {
                            int iHm8 = xr8.hm();
                            AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
                            int iBj5 = abstractC0283bUUU8.bj(iHm8);
                            int i16 = sUU6 + sUU6 + sUU6;
                            int i17 = i15;
                            while (i17 != 0) {
                                int i18 = i16 ^ i17;
                                i17 = (i16 & i17) << 1;
                                i16 = i18;
                            }
                            iArr8[i15] = abstractC0283bUUU8.kj((i16 & iBj5) + (i16 | iBj5));
                            int i19 = 1;
                            while (i19 != 0) {
                                int i20 = i15 ^ i19;
                                i19 = (i15 & i19) << 1;
                                i15 = i20;
                            }
                        }
                        throw new IOException(new String(iArr8, 0, i15));
                    }
                    int iUU10 = ZK.UU();
                    short s12 = (short) ((iUU10 | 19054) & ((~iUU10) | (~19054)));
                    int[] iArr9 = new int[";G".length()];
                    Xr xr9 = new Xr(";G");
                    int i21 = 0;
                    while (xr9.zm()) {
                        int iHm9 = xr9.hm();
                        AbstractC0283bU abstractC0283bUUU9 = AbstractC0283bU.UU(iHm9);
                        int iBj6 = abstractC0283bUUU9.bj(iHm9);
                        short s13 = s12;
                        int i22 = s12;
                        while (i22 != 0) {
                            int i23 = s13 ^ i22;
                            i22 = (s13 & i22) << 1;
                            s13 = i23 == true ? 1 : 0;
                        }
                        int i24 = s13 + s12;
                        int i25 = i21;
                        while (i25 != 0) {
                            int i26 = i24 ^ i25;
                            i25 = (i24 & i25) << 1;
                            i24 = i26;
                        }
                        iArr9[i21] = abstractC0283bUUU9.kj(iBj6 - i24);
                        i21 = (i21 & 1) + (i21 | 1);
                    }
                    String[] strArrSplit = strGU.split(new String(iArr9, 0, i21), 3);
                    if (strArrSplit.length < 2) {
                        int iUU11 = Xe.UU();
                        throw new IOException(C0368kv.BU("dyw3\b\nw\f\u000e\r:\b\u0006\f\u0004?\n\u0010B\u0018\r\u000bF\u001a\u000e\u001d\u001b\u001b\u001b!\u0014O\u0017$\"!T*\u001f\u001dX*-+57^3&49)7e0;h,,09Gn6@D@5IJ<<\u0007y/DB}RTBVXW\u0005RPVN\nT_'\u000e", (short) ((iUU11 | (-25932)) & ((~iUU11) | (~(-25932)))), (short) (Xe.UU() ^ (-29589))) + strGU);
                    }
                    String str7 = strArrSplit[1];
                    int iUU12 = Xe.UU();
                    short s14 = (short) ((iUU12 | (-5659)) & ((~iUU12) | (~(-5659))));
                    int iUU13 = Xe.UU();
                    if (!C0388nq.GU("\u0013\u0010\u000f", s14, (short) (((~(-16760)) & iUU13) | ((~iUU13) & (-16760)))).equals(str7)) {
                        short sUU7 = (short) (qd.UU() ^ (-24423));
                        int iUU14 = qd.UU();
                        short s15 = (short) (((~(-16649)) & iUU14) | ((~iUU14) & (-16649)));
                        int[] iArr10 = new int["9\u0014SX>\u00065R&j\u0019'\u0006\u0003FK'rf\u0006\fOL)nC@\n[f\u001b xO\u000bS\u00187ir\u007f\u001b\u001bb>I.LP(j$A9AUTml<:K\u0019]q,\u0012\u0005\u0016`\u001a\u001e\u0002AI\u000f\u0013`1xwC\u0010So/ns\tZPK296Tc\u001bp<H?NS'h%9\u0012b\u000b".length()];
                        Xr xr10 = new Xr("9\u0014SX>\u00065R&j\u0019'\u0006\u0003FK'rf\u0006\fOL)nC@\n[f\u001b xO\u000bS\u00187ir\u007f\u001b\u001bb>I.LP(j$A9AUTml<:K\u0019]q,\u0012\u0005\u0016`\u001a\u001e\u0002AI\u000f\u0013`1xwC\u0010So/ns\tZPK296Tc\u001bp<H?NS'h%9\u0012b\u000b");
                        int i27 = 0;
                        while (xr10.zm()) {
                            int iHm10 = xr10.hm();
                            AbstractC0283bU abstractC0283bUUU10 = AbstractC0283bU.UU(iHm10);
                            int iBj7 = abstractC0283bUUU10.bj(iHm10);
                            int i28 = i27 * s15;
                            iArr10[i27] = abstractC0283bUUU10.kj(iBj7 - (((~sUU7) & i28) | ((~i28) & sUU7)));
                            i27++;
                        }
                        throw new IOException(new String(iArr10, 0, i27) + strGU);
                    }
                    C0255Sx.KU(c0255Sx, inputStream);
                    SSLSocketFactory sSLSocketFactory = c0245Ox.KU;
                    if (sSLSocketFactory != null) {
                        try {
                            Socket socketCreateSocket = sSLSocketFactory.createSocket(c0245Ox.UU, c0245Ox.gU, c0245Ox.kU, true);
                            c0245Ox.UU = socketCreateSocket;
                            try {
                                ((SSLSocket) socketCreateSocket).startHandshake();
                                Socket socket = c0245Ox.UU;
                                if (socket instanceof SSLSocket) {
                                    kU(c0245Ox, (SSLSocket) socket, c0245Ox.vU.bU);
                                }
                            } catch (IOException e) {
                                Object[] objArr3 = {c0245Ox.PU, e.getMessage()};
                                int iUU15 = GZ.UU();
                                short s16 = (short) (((~5651) & iUU15) | ((~iUU15) & 5651));
                                int[] iArr11 = new int["wxrG\u0011\u000b\u0019\u0010 \u0016\u0010\u001b\u0016Q*\u001d)\u001eV,!\u001fZ\u0013\" \u0012/$-(8d+5,994:AmvtDzr:6?C==\u0014z\u0001P".length()];
                                Xr xr11 = new Xr("wxrG\u0011\u000b\u0019\u0010 \u0016\u0010\u001b\u0016Q*\u001d)\u001eV,!\u001fZ\u0013\" \u0012/$-(8d+5,994:AmvtDzr:6?C==\u0014z\u0001P");
                                int i29 = 0;
                                while (xr11.zm()) {
                                    int iHm11 = xr11.hm();
                                    AbstractC0283bU abstractC0283bUUU11 = AbstractC0283bU.UU(iHm11);
                                    int iBj8 = abstractC0283bUUU11.bj(iHm11);
                                    int i30 = s16 + s16;
                                    int i31 = i29;
                                    while (i31 != 0) {
                                        int i32 = i30 ^ i31;
                                        i31 = (i30 & i31) << 1;
                                        i30 = i32;
                                    }
                                    iArr11[i29] = abstractC0283bUUU11.kj(iBj8 - i30);
                                    int i33 = 1;
                                    while (i33 != 0) {
                                        int i34 = i29 ^ i33;
                                        i33 = (i29 & i33) << 1;
                                        i29 = i34;
                                    }
                                }
                                throw new WebSocketException(WebSocketError.SSL_HANDSHAKE_ERROR, String.format(new String(iArr11, 0, i29), objArr3), e);
                            }
                        } catch (IOException e2) {
                            throw new WebSocketException(WebSocketError.SOCKET_OVERLAY_ERROR, XW.jU("}C@2T\"5Wu\f@ORz]W.x\u001b|[p$nX\u0002pE78Dc~ \u0005Pj0", (short) (ZK.UU() ^ 15185), (short) (ZK.UU() ^ 4133)) + e2.getMessage(), e2);
                        }
                    }
                    return null;
                } catch (IOException e3) {
                    throw new WebSocketException(WebSocketError.PROXY_HANDSHAKE_ERROR, String.format(uq.vU("=UeZdXT]b\u001cvgm`\u001bnmi'vso{{-\u007ft\u0001\u007fm}*|xJ~p64;IAC\u0018x|N", (short) (Xe.UU() ^ (-21244))), c0245Ox.PU, e3.getMessage()), e3);
                }
            case 4:
                SSLSocket sSLSocket = (SSLSocket) objArr[1];
                String str8 = (String) objArr[2];
                if (!C0213Cx.kU.verify(str8, sSLSocket.getSession())) {
                    throw new HostnameUnverifiedException(sSLSocket, str8);
                }
                return null;
            default:
                return null;
        }
    }

    public static void bU(C0245Ox c0245Ox) throws WebSocketException {
        Xwz(504703, c0245Ox);
    }

    public static void kU(C0245Ox c0245Ox, SSLSocket sSLSocket, String str) throws HostnameUnverifiedException {
        Xwz(257504, c0245Ox, sSLSocket, str);
    }
}
