package qe;

import java.io.IOException;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import okhttp3.internal.http.RequestException;
import okhttp3.internal.http.RouteException;

/* renamed from: qe.xN, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0469xN {
    public static final AbstractC0237Lv IU = new C0329hw();
    public static final int jU = 20;
    public final boolean BU;
    public final C0222Hv GU;
    public final boolean JU;
    public C0222Hv KU;
    public InterfaceC0229Jw PU;
    public InterfaceC0372lV QU;
    public long UU = -1;
    public C0234Kv VU;
    public final YV XU;
    public FN bU;
    public C0222Hv gU;
    public HN kU;
    public final boolean pU;
    public final C0234Kv qU;
    public final C0344jN uU;
    public KN vU;
    public boolean xU;

    public C0469xN(YV yv, C0234Kv c0234Kv, boolean z, boolean z2, boolean z3, C0344jN c0344jN, C0244Ow c0244Ow, C0222Hv c0222Hv) {
        SSLSocketFactory sSLSocketFactory;
        HostnameVerifier hostnameVerifier;
        DW dw;
        C0344jN c0344jN2 = c0344jN;
        this.XU = yv;
        this.qU = c0234Kv;
        this.BU = z;
        this.pU = z2;
        this.JU = z3;
        if (c0344jN2 == null) {
            C0373lW c0373lW = yv.IU;
            if (((Boolean) c0234Kv.mnz(437753, new Object[0])).booleanValue()) {
                sSLSocketFactory = (SSLSocketFactory) yv.mnz(87554, new Object[0]);
                hostnameVerifier = yv.XU;
                dw = yv.GU;
            } else {
                sSLSocketFactory = null;
                hostnameVerifier = null;
                dw = null;
            }
            c0344jN2 = new C0344jN(c0373lW, new Xs(c0234Kv.KU.kU, c0234Kv.KU.UU, yv.jU, yv.xU, sSLSocketFactory, hostnameVerifier, dw, yv.Ze, yv.gU, yv.QU, yv.PU, yv.KU));
        }
        this.uU = c0344jN2;
        this.QU = c0244Ow;
        this.GU = c0222Hv;
    }

    private void BU() throws IOException {
        buz(41219, new Object[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0295  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object Iuz(int r9, java.lang.Object... r10) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 682
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qe.C0469xN.Iuz(int, java.lang.Object[]):java.lang.Object");
    }

    private C0222Hv KU(C0222Hv c0222Hv) throws IOException {
        return (C0222Hv) buz(133921, c0222Hv);
    }

    private static C0222Hv PU(C0222Hv c0222Hv) {
        return (C0222Hv) Iuz(345070, c0222Hv);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0a9d  */
    /* JADX WARN: Type inference failed for: r0v141, types: [int] */
    /* JADX WARN: Type inference failed for: r0v604, types: [int] */
    /* JADX WARN: Type inference failed for: r0v779, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.Object buz(int r19, java.lang.Object... r20) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 4766
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qe.C0469xN.buz(int, java.lang.Object[]):java.lang.Object");
    }

    public static C0222Hv gU(C0469xN c0469xN) throws IOException {
        return (C0222Hv) Iuz(103022, c0469xN);
    }

    private C0222Hv vU(KN kn, C0222Hv c0222Hv) throws IOException {
        return (C0222Hv) buz(236917, kn, c0222Hv);
    }

    public C0234Kv MgU() throws IOException {
        return (C0234Kv) buz(489252, new Object[0]);
    }

    public void dKU() throws RequestException, RouteException, IOException {
        buz(72113, new Object[0]);
    }

    public void gKU(ZP zp) throws IOException {
        buz(221458, zp);
    }

    public void kKU() throws IOException {
        buz(339907, new Object[0]);
    }

    public Object mnz(int i, Object... objArr) {
        return buz(i, objArr);
    }

    public void rKU() throws IOException {
        buz(278111, new Object[0]);
    }
}
