package qe;

import java.nio.ByteBuffer;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: qe.jv, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0352jv {
    public final Set<C0328hv> UU = new LinkedHashSet();

    public static long UU(ByteBuffer byteBuffer, long j) throws C0291ck {
        long jKU = C0445vH.kU(byteBuffer);
        if (jKU <= j) {
            if (jKU + Qg.gU(byteBuffer) == j) {
                return jKU;
            }
            int iUU = C0333iU.UU();
            throw new C0291ck(C0300eb.QU("\u0011\u0001\u0005Uu\u0019\u001f&!\u0011\u0019Mn\u0015\u001b\u000f*<48<c*5^.,2Z%&'{{}v\u0007x|\u000b.u{yvz\u007fn\u000bG\u0007\u001fBh\u000f\u0006>\u000f\u0003=]\u0001\u0007\u000ehX`\u00156\\bVQc[_c", (short) (qd.UU() ^ (((~953480192) & iUU) | ((~iUU) & 953480192)))));
        }
        StringBuilder sb = new StringBuilder();
        int iUU2 = C0333iU.UU();
        int i = ((~(-953459959)) & iUU2) | ((~iUU2) & (-953459959));
        int iUU3 = KK.UU() ^ (((~1430129973) & 1128698380) | ((~1128698380) & 1430129973));
        int iUU4 = C0333iU.UU();
        StringBuilder sbAppend = sb.append(C0290cX.uU("lZ`/Qrz\u007f|jt'Jnvheuoqw\u001dka`l]k\u0016dig\u0012`V\u000f`NZRO#\b", (short) ((iUU4 | i) & ((~iUU4) | (~i))), (short) (C0333iU.UU() ^ iUU3))).append(jKU);
        int i2 = ((~804945834) & 491994008) | ((~491994008) & 804945834);
        int i3 = ((~(-849937819)) & i2) | ((~i2) & (-849937819));
        int iUU5 = KK.UU();
        short s = (short) ((iUU5 | i3) & ((~iUU5) | (~i3)));
        int[] iArr = new int["\u0016\tD4<\r3]T\u0011aY\u00148[elk[g\u001cAgqedvrv~&vno}p\u0001G.".length()];
        Xr xr = new Xr("\u0016\tD4<\r3]T\u0011aY\u00148[elk[g\u001cAgqedvrv~&vno}p\u0001G.");
        int i4 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i5 = s + s;
            int i6 = s;
            while (i6 != 0) {
                int i7 = i5 ^ i6;
                i6 = (i5 & i6) << 1;
                i5 = i7;
            }
            iArr[i4] = abstractC0283bUUU.kj(iBj - ((i5 & i4) + (i5 | i4)));
            i4++;
        }
        throw new C0291ck(sbAppend.append(new String(iArr, 0, i4)).append(j).toString());
    }

    public static Object ZTz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 3:
                return new zq(C0317gZ.KU("gWiW[", (short) (C0478xe.UU() ^ (-2742))));
            default:
                return null;
        }
    }

    private Object xTz(int i, Object... objArr) {
        int size;
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                synchronized (this) {
                    size = this.UU.size();
                }
                return Integer.valueOf(size);
            default:
                return null;
        }
    }

    public Object mnz(int i, Object... objArr) {
        return xTz(i, objArr);
    }
}
