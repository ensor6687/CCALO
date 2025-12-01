package qe;

import java.io.IOException;
import okhttp3.internal.http.RouteException;

/* renamed from: qe.jN, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0344jN {
    public boolean KU;
    public boolean PU;
    public FN UU;
    public final C0373lW VU;
    public C0328hv bU;
    public C0483xw gU;
    public C0408qN kU;
    public final Xs vU;

    public C0344jN(C0373lW c0373lW, Xs xs) {
        this.VU = c0373lW;
        this.vU = xs;
        this.kU = new C0408qN(xs, (C0352jv) BTz(169963, new Object[0]));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0cf8  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x0e5f  */
    /* JADX WARN: Type inference failed for: r0v467, types: [int] */
    /* JADX WARN: Type inference failed for: r0v477, types: [int] */
    /* JADX WARN: Type inference failed for: r10v5, types: [javax.net.ssl.SSLSocket] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.Object BTz(int r28, java.lang.Object... r29) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 3958
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qe.C0344jN.BTz(int, java.lang.Object[]):java.lang.Object");
    }

    public static Object RTz(int i, Object... objArr) throws RouteException, IOException {
        C0483xw c0483xwBU;
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 14:
                C0344jN c0344jN = (C0344jN) objArr[0];
                int iIntValue = ((Integer) objArr[1]).intValue();
                int iIntValue2 = ((Integer) objArr[2]).intValue();
                int iIntValue3 = ((Integer) objArr[3]).intValue();
                boolean zBooleanValue = ((Boolean) objArr[4]).booleanValue();
                boolean zBooleanValue2 = ((Boolean) objArr[5]).booleanValue();
                while (true) {
                    c0483xwBU = c0344jN.bU(iIntValue, iIntValue2, iIntValue3, zBooleanValue);
                    synchronized (c0344jN.VU) {
                        if (c0483xwBU.kU != 0) {
                            if (!((Boolean) c0483xwBU.mnz(386255, Boolean.valueOf(zBooleanValue2))).booleanValue()) {
                                c0344jN.mnz(499553, new IOException());
                            }
                        }
                    }
                }
                return c0483xwBU;
            default:
                return null;
        }
    }

    private C0483xw bU(int i, int i2, int i3, boolean z) throws RouteException, IOException {
        return (C0483xw) BTz(97861, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Boolean.valueOf(z));
    }

    public static C0483xw kU(C0344jN c0344jN, int i, int i2, int i3, boolean z, boolean z2) throws RouteException, IOException {
        return (C0483xw) RTz(113314, c0344jN, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Boolean.valueOf(z), Boolean.valueOf(z2));
    }

    public Object mnz(int i, Object... objArr) {
        return BTz(i, objArr);
    }

    public String toString() {
        return (String) BTz(370506, new Object[0]);
    }
}
