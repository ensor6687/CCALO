package qe;

import com.ws.WebSocketClient.OpeningHandshakeException;
import com.ws.WebSocketClient.WebSocketError;
import com.ws.WebSocketClient.WebSocketException;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: qe.sx, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class C0429sx {
    private static final String bU = QS.PU("\r\u000f\u0011\u001d\u0018\u001c\u0016\t\u007f\u0017\n\u0001\u0003z\u0001\u0003\u000f\u000bu\u0001{\t\u0006p\u0006v\u0002\u0002n\u0002\u007fso{ih", (short) (ZK.UU() ^ ((1251385269 | 1251386402) & ((~1251385269) | (~1251386402)))));
    public final C0425qx UU;

    public C0429sx(C0425qx c0425qx) {
        this.UU = c0425qx;
    }

    private Object Jrz(int i, Object... objArr) throws NumberFormatException {
        int i2;
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 4:
                Map map = (Map) objArr[0];
                int iUU = qd.UU();
                short s = (short) (((~(-30643)) & iUU) | ((~iUU) & (-30643)));
                int[] iArr = new int["$~oVF\u0012D\u0005tjyP2\u0018".length()];
                Xr xr = new Xr("$~oVF\u0012D\u0005tjyP2\u0018");
                int i3 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    short s2 = C0495yd.UU[i3 % C0495yd.UU.length];
                    int i4 = (s & i3) + (s | i3);
                    iArr[i3] = abstractC0283bUUU.kj(iBj - (((~i4) & s2) | ((~s2) & i4)));
                    i3++;
                }
                try {
                    i2 = Integer.parseInt((String) ((List) map.get(new String(iArr, 0, i3))).get(0));
                } catch (Exception unused) {
                    i2 = -1;
                }
                return Integer.valueOf(i2);
            default:
                return null;
        }
    }

    public static void QU(C0429sx c0429sx, C0503yx c0503yx, Map map, String str) throws WebSocketException {
        Wrz(463503, c0429sx, c0503yx, map, str);
    }

    private int UU(Map<String, List<String>> map) {
        return ((Integer) Jrz(303854, map)).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v120, types: [int] */
    /* JADX WARN: Type inference failed for: r0v64, types: [int] */
    /* JADX WARN: Type inference failed for: r0v87, types: [int] */
    public static Object Wrz(int i, Object... objArr) throws OpeningHandshakeException {
        String str;
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 3:
                C0503yx c0503yx = (C0503yx) objArr[1];
                Map map = (Map) objArr[2];
                String str2 = (String) objArr[3];
                int iUU = Xe.UU();
                List list = (List) map.get(Lq.xU("U\u0018F1\u001dp[\u0016\nz\u0007\u001dw(N\f9;\u007fN", (short) (((~(-9101)) & iUU) | ((~iUU) & (-9101)))));
                if (list == null) {
                    WebSocketError webSocketError = WebSocketError.NO_SEC_WEBSOCKET_ACCEPT_HEADER;
                    int iUU2 = ZK.UU();
                    short s = (short) ((iUU2 | 10827) & ((~iUU2) | (~10827)));
                    int iUU3 = ZK.UU();
                    throw new OpeningHandshakeException(webSocketError, TL.JU("h{#\u0001t\u00188e\u0013KpK7T\r%h\u00114b\u007f\\[q2c\u000e/WmR:ya\u001bk\\\u00012\u0001v7a\n\u001bFuK\u0006d#D0}8W{Lj\u00164eI\u0002VJx'M$H3d\u0014Af\u0017t", s, (short) ((iUU3 | 9106) & ((~iUU3) | (~9106)))), c0503yx, map);
                }
                String str3 = (String) list.get(0);
                StringBuilder sbAppend = new StringBuilder().append(str2);
                int iUU4 = ZK.UU();
                short s2 = (short) (((~9134) & iUU4) | ((~iUU4) & 9134));
                int iUU5 = ZK.UU();
                short s3 = (short) (((~28336) & iUU5) | ((~iUU5) & 28336));
                int[] iArr = new int["LT@fKkfP?gd\u000ba\u001eV2\b\u0015pj5E\fpi\"\u0005llv\u0011\u0013\u001c;\f\"".length()];
                Xr xr = new Xr("LT@fKkfP?gd\u000ba\u001eV2\b\u0015pj5E\fpi\"\u0005llv\u0011\u0013\u001c;\f\"");
                short s4 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    short s5 = C0495yd.UU[s4 % C0495yd.UU.length];
                    int i2 = s4 * s3;
                    int i3 = s2;
                    while (i3 != 0) {
                        int i4 = i2 ^ i3;
                        i3 = (i2 & i3) << 1;
                        i2 = i4;
                    }
                    iArr[s4] = abstractC0283bUUU.kj(iBj - (((~i2) & s5) | ((~s5) & i2)));
                    s4 = (s4 & 1) + (s4 | 1);
                }
                String string = sbAppend.append(new String(iArr, 0, s4)).toString();
                short sUU = (short) (qd.UU() ^ (-3336));
                int[] iArr2 = new int["3)#\u0010\u0015".length()];
                Xr xr2 = new Xr("3)#\u0010\u0015");
                int i5 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    int iBj2 = abstractC0283bUUU2.bj(iHm2);
                    short s6 = sUU;
                    int i6 = i5;
                    while (i6 != 0) {
                        int i7 = s6 ^ i6;
                        i6 = (s6 & i6) << 1;
                        s6 = i7 == true ? 1 : 0;
                    }
                    iArr2[i5] = abstractC0283bUUU2.kj(iBj2 - s6);
                    i5++;
                }
                try {
                    if (C0446vK.kU(MessageDigest.getInstance(new String(iArr2, 0, i5)).digest((byte[]) C0293cx.vBz(468656, string))).equals(str3)) {
                        return null;
                    }
                    WebSocketError webSocketError2 = WebSocketError.UNEXPECTED_SEC_WEBSOCKET_ACCEPT_HEADER;
                    int iUU6 = KK.UU();
                    short s7 = (short) ((iUU6 | (-22030)) & ((~iUU6) | (~(-22030))));
                    int iUU7 = KK.UU();
                    short s8 = (short) ((iUU7 | (-21885)) & ((~iUU7) | (~(-21885))));
                    int[] iArr3 = new int["\t\u001e\u001cW/\u001b'1\"].&`h\u0016)(r\u001e-+\u001d:/83C|\u0012569EJ}wA?<@BP~IT\u0002GMKLLZNX_\fS`^]\u0011f[Y\u0015[oh^]oaa\u001ennf0".length()];
                    Xr xr3 = new Xr("\t\u001e\u001cW/\u001b'1\"].&`h\u0016)(r\u001e-+\u001d:/83C|\u0012569EJ}wA?<@BP~IT\u0002GMKLLZNX_\fS`^]\u0011f[Y\u0015[oh^]oaa\u001ennf0");
                    int i8 = 0;
                    while (xr3.zm()) {
                        int iHm3 = xr3.hm();
                        AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                        int iBj3 = abstractC0283bUUU3.bj(iHm3);
                        short s9 = s7;
                        int i9 = i8;
                        while (i9 != 0) {
                            int i10 = s9 ^ i9;
                            i9 = (s9 & i9) << 1;
                            s9 = i10 == true ? 1 : 0;
                        }
                        iArr3[i8] = abstractC0283bUUU3.kj((iBj3 - s9) + s8);
                        i8++;
                    }
                    throw new OpeningHandshakeException(webSocketError2, new String(iArr3, 0, i8), c0503yx, map);
                } catch (Exception unused) {
                    return null;
                }
            case 4:
            default:
                return null;
            case 5:
                Map map2 = (Map) objArr[1];
                String str4 = (String) objArr[2];
                short sUU2 = (short) (ZK.UU() ^ 3982);
                int[] iArr4 = new int["H".length()];
                Xr xr4 = new Xr("H");
                short s10 = 0;
                while (xr4.zm()) {
                    int iHm4 = xr4.hm();
                    AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                    int iBj4 = abstractC0283bUUU4.bj(iHm4);
                    int i11 = (sUU2 & s10) + (sUU2 | s10);
                    while (iBj4 != 0) {
                        int i12 = i11 ^ iBj4;
                        iBj4 = (i11 & iBj4) << 1;
                        i11 = i12;
                    }
                    iArr4[s10] = abstractC0283bUUU4.kj(i11);
                    s10 = (s10 & 1) + (s10 | 1);
                }
                String[] strArrSplit = str4.split(new String(iArr4, 0, s10), 2);
                if (strArrSplit.length < 2) {
                    return null;
                }
                String strTrim = strArrSplit[0].trim();
                String strTrim2 = strArrSplit[1].trim();
                List arrayList = (List) map2.get(strTrim);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    map2.put(strTrim, arrayList);
                }
                arrayList.add(strTrim2);
                return null;
            case 6:
                C0429sx c0429sx = (C0429sx) objArr[0];
                Map<String, List<String>> map3 = (Map) objArr[1];
                C0396ox c0396ox = (C0396ox) objArr[2];
                int iUU8 = c0429sx.UU(map3);
                byte[] bArr = null;
                if (iUU8 <= 0) {
                    return null;
                }
                try {
                    byte[] bArr2 = new byte[iUU8];
                    c0396ox.IZ(bArr2, iUU8);
                    bArr = bArr2;
                    return bArr;
                } catch (Throwable unused2) {
                    return bArr;
                }
            case 7:
                C0429sx c0429sx2 = (C0429sx) objArr[0];
                C0503yx c0503yx2 = (C0503yx) objArr[1];
                Map map4 = (Map) objArr[2];
                short sUU3 = (short) (GZ.UU() ^ 20766);
                int[] iArr5 = new int[";LI\u0012;HD4OBIBP\b*KGKE8C?".length()];
                Xr xr5 = new Xr(";LI\u0012;HD4OBIBP\b*KGKE8C?");
                short s11 = 0;
                while (xr5.zm()) {
                    int iHm5 = xr5.hm();
                    AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                    int iBj5 = abstractC0283bUUU5.bj(iHm5);
                    short s12 = sUU3;
                    int i13 = sUU3;
                    while (i13 != 0) {
                        int i14 = s12 ^ i13;
                        i13 = (s12 & i13) << 1;
                        s12 = i14 == true ? 1 : 0;
                    }
                    iArr5[s11] = abstractC0283bUUU5.kj(s12 + s11 + iBj5);
                    s11 = (s11 & 1) + (s11 | 1);
                }
                List list2 = (List) map4.get(new String(iArr5, 0, s11));
                if (list2 == null || (str = (String) list2.get(0)) == null || str.length() == 0) {
                    return null;
                }
                if (!((Boolean) c0429sx2.UU.vU.mnz(103005, str)).booleanValue()) {
                    throw new OpeningHandshakeException(WebSocketError.UNSUPPORTED_PROTOCOL, C0300eb.QU("p\u0004\u0004=\t\n\n\u000e\u0004v\u0006\u00020r\u0002\u007f\u0001lw{mk*rr#zme\u001fUf h\u0016#\u001b\u000b*\u001d \u0019+b\u0001\"\"&\u001c\u000f\u001e\u001aH\u0010\u0010\u000b\t\t\u0019E\n\u0013B\u0010KO}PMGJHFG;9\nn", (short) (C0478xe.UU() ^ (-31003))) + str, c0503yx2, map4);
                }
                c0429sx2.UU.gU = str;
                return null;
        }
    }

    public static void gU(C0429sx c0429sx, Map map, String str) {
        Wrz(66955, c0429sx, map, str);
    }

    public static byte[] uU(C0429sx c0429sx, Map map, C0396ox c0396ox) {
        return (byte[]) Wrz(231756, c0429sx, map, c0396ox);
    }

    public static void vU(C0429sx c0429sx, C0503yx c0503yx, Map map) throws WebSocketException {
        Wrz(448057, c0429sx, c0503yx, map);
    }

    public Object mnz(int i, Object... objArr) {
        return Jrz(i, objArr);
    }
}
