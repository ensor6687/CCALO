package qe;

import java.net.InetSocketAddress;
import java.net.Proxy;

/* renamed from: qe.hv, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0328hv {
    public final InetSocketAddress UU;
    public final Proxy bU;
    public final Xs kU;

    public C0328hv(Xs xs, Proxy proxy, InetSocketAddress inetSocketAddress) {
        if (xs == null) {
            int iUU = GZ.UU();
            throw new NullPointerException(C0470xS.UU("/34C7FGt\u0013\u0014wGOGH", (short) ((iUU | 21078) & ((~iUU) | (~21078)))));
        }
        if (proxy == null) {
            int iUU2 = C0478xe.UU();
            throw new NullPointerException(LX.pU("\u0017TUXH\b\u0018R_5\b:\u0004", (short) (((~(-2109)) & iUU2) | ((~iUU2) & (-2109))), (short) (C0478xe.UU() ^ (-29698))));
        }
        if (inetSocketAddress == null) {
            int iUU3 = Bf.UU();
            throw new NullPointerException(Lq.xU("-\u000b\u0004/U\u0016qb\u000fNszJL=3x%\f\u0002(T?4w", (short) (((~(-13388)) & iUU3) | ((~iUU3) & (-13388)))));
        }
        this.kU = xs;
        this.bU = proxy;
        this.UU = inetSocketAddress;
    }

    private Object ARz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1223:
                Object obj = objArr[0];
                boolean z = false;
                if (obj instanceof C0328hv) {
                    C0328hv c0328hv = (C0328hv) obj;
                    if (this.kU.equals(c0328hv.kU) && this.bU.equals(c0328hv.bU) && this.UU.equals(c0328hv.UU)) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case 2536:
                int iHashCode = (527 + this.kU.hashCode()) * 31;
                int iHashCode2 = this.bU.hashCode();
                while (iHashCode2 != 0) {
                    int i2 = iHashCode ^ iHashCode2;
                    iHashCode2 = (iHashCode & iHashCode2) << 1;
                    iHashCode = i2;
                }
                int i3 = iHashCode * 31;
                int iHashCode3 = this.UU.hashCode();
                while (iHashCode3 != 0) {
                    int i4 = i3 ^ iHashCode3;
                    iHashCode3 = (i3 & iHashCode3) << 1;
                    i3 = i4;
                }
                return Integer.valueOf(i3);
            default:
                return null;
        }
    }

    public static boolean UU() {
        return false;
    }

    public boolean equals(Object obj) {
        return ((Boolean) ARz(279323, obj)).booleanValue();
    }

    public int hashCode() {
        return ((Integer) ARz(502086, new Object[0])).intValue();
    }

    public Object mnz(int i, Object... objArr) {
        return ARz(i, objArr);
    }
}
