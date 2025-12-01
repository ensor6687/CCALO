package qe;

import com.ws.WebSocketClient.WebSocketException;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: qe.nx, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class C0389nx {
    public static final String kU;
    public final String UU;
    public final Map<String, String> bU;

    static {
        int iUU = qd.UU() ^ (((~2084847769) & 1477633507) | ((~1477633507) & 2084847769));
        int i = 1205465742 ^ 1205457140;
        int iUU2 = C0333iU.UU();
        short s = (short) ((iUU2 | iUU) & ((~iUU2) | (~iUU)));
        int iUU3 = C0333iU.UU();
        kU = TL.JU("i5]){!g8E\u0018>\t`@A\u001f=|", s, (short) (((~i) & iUU3) | ((~iUU3) & i)));
    }

    public C0389nx(String str) {
        if (!((Boolean) C0280ax.OBz(36054, str)).booleanValue()) {
            int iUU = C0333iU.UU();
            throw new IllegalArgumentException(ServiceConnectionC0361kT.gU("<\u0003t\u007fv7/w\u0001,yy}(h&{eoke smhai(", (short) ((iUU | 30089) & ((~iUU) | (~30089)))));
        }
        this.UU = str;
        this.bU = new LinkedHashMap();
    }

    public C0389nx(C0389nx c0389nx) {
        if (c0389nx == null) {
            int iUU = qd.UU();
            throw new IllegalArgumentException(C0520zr.VU("Cg1\u0014\u0019<n8\u0006\u0010\u001c&ERQ4@", (short) ((iUU | (-6313)) & ((~iUU) | (~(-6313))))));
        }
        this.UU = c0389nx.UU;
        this.bU = new LinkedHashMap(c0389nx.bU);
    }

    private Object XVz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                return Boolean.valueOf(this.bU.containsKey((String) objArr[0]));
            case 2:
                return this.bU.get((String) objArr[0]);
            case 3:
                return null;
            case 4856:
                StringBuilder sb = new StringBuilder(this.UU);
                for (Map.Entry<String, String> entry : this.bU.entrySet()) {
                    int iUU = Bf.UU();
                    sb.append(C0470xS.bU("J0", (short) ((iUU | (-3526)) & ((~iUU) | (~(-3526)))))).append(entry.getKey());
                    String value = entry.getValue();
                    if (value != null && value.length() != 0) {
                        int iUU2 = qd.UU();
                        short s = (short) ((iUU2 | (-25333)) & ((~iUU2) | (~(-25333))));
                        int iUU3 = qd.UU();
                        sb.append(XW.jU("C", s, (short) (((~(-22399)) & iUU3) | ((~iUU3) & (-22399))))).append(value);
                    }
                }
                return sb.toString();
            default:
                return null;
        }
    }

    public static Object xVz(int i, Object... objArr) {
        String str;
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 13:
                String str2 = (String) objArr[0];
                return C0317gZ.KU(".\".(\u001f,+\u0018\u001d\u001a`\u0017\u0017\u0017\u001c\u0010\"\u0012", (short) (Bf.UU() ^ (-15189))).equals(str2) ? new Iq(str2) : new C0389nx(str2);
            case 14:
                String[] strArr = (String[]) objArr[0];
                if (strArr.length != 2) {
                    return null;
                }
                return (String) C0220Gw.Zdz(175103, strArr[1]);
            case 15:
                String str3 = (String) objArr[0];
                if (str3 == null) {
                    return null;
                }
                String strTrim = str3.trim();
                int iUU = qd.UU();
                String[] strArrSplit = strTrim.split(C0300eb.QU("J`\u001a*Nd\u001e", (short) ((iUU | (-14813)) & ((~iUU) | (~(-14813))))));
                if (strArrSplit.length == 0) {
                    return null;
                }
                String str4 = strArrSplit[0];
                if (!((Boolean) C0280ax.OBz(36054, str4)).booleanValue()) {
                    return null;
                }
                C0389nx c0389nx = (C0389nx) xVz(128763, str4);
                for (int i2 = 1; i2 < strArrSplit.length; i2 = (i2 & 1) + (i2 | 1)) {
                    String str5 = strArrSplit[i2];
                    short sUU = (short) (Bf.UU() ^ (-23181));
                    short sUU2 = (short) (Bf.UU() ^ (-20404));
                    int[] iArr = new int["x\u000fDVt\u000b@".length()];
                    Xr xr = new Xr("x\u000fDVt\u000b@");
                    int i3 = 0;
                    while (xr.zm()) {
                        int iHm = xr.hm();
                        AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                        int iBj = abstractC0283bUUU.bj(iHm);
                        short s = sUU;
                        int i4 = i3;
                        while (i4 != 0) {
                            int i5 = s ^ i4;
                            i4 = (s & i4) << 1;
                            s = i5 == true ? 1 : 0;
                        }
                        iArr[i3] = abstractC0283bUUU.kj(((s & iBj) + (s | iBj)) - sUU2);
                        i3++;
                    }
                    String[] strArrSplit2 = str5.split(new String(iArr, 0, i3), 2);
                    if (strArrSplit2.length != 0 && strArrSplit2[0].length() != 0) {
                        String str6 = strArrSplit2[0];
                        if (((Boolean) C0280ax.OBz(36054, str6)).booleanValue() && ((str = (String) xVz(262664, strArrSplit2)) == null || ((Boolean) C0280ax.OBz(36054, str)).booleanValue())) {
                            if (!((Boolean) C0280ax.OBz(36054, str6)).booleanValue()) {
                                int iUU2 = KK.UU();
                                short s2 = (short) (((~(-15138)) & iUU2) | ((~iUU2) & (-15138)));
                                int iUU3 = KK.UU();
                                short s3 = (short) ((iUU3 | (-8126)) & ((~iUU3) | (~(-8126))));
                                int[] iArr2 = new int["r6/Bnf/8c115_ ]3\u001d'#\u001dW+% \u0019!_".length()];
                                Xr xr2 = new Xr("r6/Bnf/8c115_ ]3\u001d'#\u001dW+% \u0019!_");
                                int i6 = 0;
                                while (xr2.zm()) {
                                    int iHm2 = xr2.hm();
                                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                                    int iBj2 = abstractC0283bUUU2.bj(iHm2);
                                    int i7 = (s2 & i6) + (s2 | i6);
                                    while (iBj2 != 0) {
                                        int i8 = i7 ^ iBj2;
                                        iBj2 = (i7 & iBj2) << 1;
                                        i7 = i8;
                                    }
                                    iArr2[i6] = abstractC0283bUUU2.kj(i7 + s3);
                                    i6++;
                                }
                                throw new IllegalArgumentException(new String(iArr2, 0, i6));
                            }
                            if (str != null && !((Boolean) C0280ax.OBz(36054, str)).booleanValue()) {
                                int iUU4 = KK.UU();
                                short s4 = (short) ((iUU4 | (-8545)) & ((~iUU4) | (~(-8545))));
                                int[] iArr3 = new int["\u007fP<HRC\u0006\u007fJU\u0003RTZ\u0007I\t`LXVR\u000fd`]Xb#".length()];
                                Xr xr3 = new Xr("\u007fP<HRC\u0006\u007fJU\u0003RTZ\u0007I\t`LXVR\u000fd`]Xb#");
                                int i9 = 0;
                                while (xr3.zm()) {
                                    int iHm3 = xr3.hm();
                                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                                    int iBj3 = abstractC0283bUUU3.bj(iHm3);
                                    short s5 = s4;
                                    int i10 = s4;
                                    while (i10 != 0) {
                                        int i11 = s5 ^ i10;
                                        i10 = (s5 & i10) << 1;
                                        s5 = i11 == true ? 1 : 0;
                                    }
                                    int i12 = s4;
                                    while (i12 != 0) {
                                        int i13 = s5 ^ i12;
                                        i12 = (s5 & i12) << 1;
                                        s5 = i13 == true ? 1 : 0;
                                    }
                                    int i14 = i9;
                                    while (i14 != 0) {
                                        int i15 = s5 ^ i14;
                                        i14 = (s5 & i14) << 1;
                                        s5 = i15 == true ? 1 : 0;
                                    }
                                    iArr3[i9] = abstractC0283bUUU3.kj(iBj3 - s5);
                                    int i16 = 1;
                                    while (i16 != 0) {
                                        int i17 = i9 ^ i16;
                                        i16 = (i9 & i16) << 1;
                                        i9 = i17;
                                    }
                                }
                                throw new IllegalArgumentException(new String(iArr3, 0, i9));
                            }
                            c0389nx.bU.put(str6, str);
                        }
                    }
                }
                return c0389nx;
            default:
                return null;
        }
    }

    public Object mnz(int i, Object... objArr) {
        return XVz(i, objArr);
    }

    public String toString() {
        return (String) XVz(200556, new Object[0]);
    }

    public void xZU() throws WebSocketException {
        XVz(226603, new Object[0]);
    }
}
