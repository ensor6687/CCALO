package qe;

import android.text.TextUtils;
import java.io.IOException;

/* renamed from: qe.mq, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class C0383mq implements InterfaceC0488yP {
    public static final String kU;
    public String UU;
    public boolean bU;

    static {
        int i = ((~1435364510) & 768501855) | ((~768501855) & 1435364510);
        int i2 = ((~(-2017698358)) & i) | ((~i) & (-2017698358));
        int i3 = ((~(-1879688267)) & 1879685625) | ((~1879685625) & (-1879688267));
        int iUU = C0478xe.UU();
        short s = (short) (((~i2) & iUU) | ((~iUU) & i2));
        short sUU = (short) (C0478xe.UU() ^ i3);
        int[] iArr = new int["\u001c>h<\u001bqp5s\u001c[".length()];
        Xr xr = new Xr("\u001c>h<\u001bqp5s\u001c[");
        int i4 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s2 = C0495yd.UU[i4 % C0495yd.UU.length];
            int i5 = i4 * sUU;
            int i6 = (i5 & s) + (i5 | s);
            iArr[i4] = abstractC0283bUUU.kj(iBj - ((s2 | i6) & ((~s2) | (~i6))));
            i4++;
        }
        kU = new String(iArr, 0, i4);
    }

    public C0383mq(String str) {
        this(str, false);
    }

    public C0383mq(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            int iUU = C0478xe.UU();
            str = C0470xS.UU("y\u0017t\"# \u0006&\u001c (", (short) ((iUU | (-7336)) & ((~iUU) | (~(-7336)))));
        }
        this.bU = z;
        this.UU = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0546  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0433  */
    /* JADX WARN: Type inference failed for: r0v54, types: [int] */
    /* JADX WARN: Type inference failed for: r0v68, types: [int] */
    /* JADX WARN: Type inference failed for: r15v0, types: [qe.mq] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.Object BVz(int r16, java.lang.Object... r17) {
        /*
            Method dump skipped, instructions count: 1440
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qe.C0383mq.BVz(int, java.lang.Object[]):java.lang.Object");
    }

    @Override // qe.InterfaceC0488yP
    public Object mnz(int i, Object... objArr) {
        return BVz(i, objArr);
    }

    @Override // qe.InterfaceC0488yP
    public C0222Hv pvU(QP qp) throws IOException {
        return (C0222Hv) BVz(86360, qp);
    }
}
