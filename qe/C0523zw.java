package qe;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* renamed from: qe.zw, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class C0523zw implements OV {
    final /* synthetic */ C0469xN KU;
    public boolean UU;
    public final /* synthetic */ InterfaceC0229Jw bU;
    public final /* synthetic */ InterfaceC0353jw gU;
    public final /* synthetic */ KN kU;

    public C0523zw(C0469xN c0469xN, InterfaceC0353jw interfaceC0353jw, KN kn, InterfaceC0229Jw interfaceC0229Jw) {
        this.KU = c0469xN;
        this.gU = interfaceC0353jw;
        this.kU = kn;
        this.bU = interfaceC0229Jw;
    }

    private Object Xxz(int i, Object... objArr) throws IOException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 844:
                if (!this.UU && !((Boolean) C0269Yv.nBz(139062, this, 100, TimeUnit.MILLISECONDS)).booleanValue()) {
                    this.UU = true;
                    this.kU.mnz(435164, new Object[0]);
                }
                this.gU.close();
                return null;
            case 4252:
                return this.gU.sCU();
            case 5038:
                C0431tL c0431tL = (C0431tL) objArr[0];
                try {
                    long jWcU = this.gU.wcU(c0431tL, ((Long) objArr[1]).longValue());
                    if (jWcU == -1) {
                        if (!this.UU) {
                            this.UU = true;
                            this.bU.close();
                        }
                        jWcU = -1;
                    } else {
                        this.bU.vvU();
                    }
                    return Long.valueOf(jWcU);
                } catch (IOException e) {
                    if (!this.UU) {
                        this.UU = true;
                        this.kU.mnz(378514, new Object[0]);
                    }
                    throw e;
                }
            default:
                return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x018e, code lost:
    
        if (r3 == 16) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0190, code lost:
    
        if (r2 != (-1)) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0194, code lost:
    
        r1 = r3 - r2;
        java.lang.System.arraycopy(r6, r2, r6, 16 - r1, r1);
        java.util.Arrays.fill(r6, r2, (16 - r3) + r2, (byte) 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x01a6, code lost:
    
        return java.net.InetAddress.getByAddress(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01ac, code lost:
    
        throw new java.lang.AssertionError();
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:?, code lost:
    
        return null;
     */
    /* JADX WARN: Removed duplicated region for block: B:45:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01a6 A[ADDED_TO_REGION, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object xxz(int r19, java.lang.Object... r20) {
        /*
            Method dump skipped, instructions count: 436
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qe.C0523zw.xxz(int, java.lang.Object[]):java.lang.Object");
    }

    @Override // qe.OV, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        Xxz(325294, new Object[0]);
    }

    @Override // qe.OV
    public Object mnz(int i, Object... objArr) {
        return Xxz(i, objArr);
    }

    @Override // qe.OV
    public C0472xV sCU() {
        return (C0472xV) Xxz(143302, new Object[0]);
    }

    @Override // qe.OV
    public long wcU(C0431tL c0431tL, long j) throws IOException {
        return ((Long) Xxz(15338, c0431tL, Long.valueOf(j))).longValue();
    }
}
