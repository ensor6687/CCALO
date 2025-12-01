package qe;

import java.util.ArrayList;
import java.util.List;

/* renamed from: qe.tW, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0432tW {
    public final List<String> UU = new ArrayList();
    public final List<String> bU = new ArrayList();

    private Object Drz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                String str = (String) objArr[0];
                String str2 = (String) objArr[1];
                List<String> list = this.UU;
                int iUU = ZK.UU();
                short s = (short) (((~11355) & iUU) | ((~iUU) & 11355));
                int iUU2 = ZK.UU();
                list.add((String) C0508zP.cxz(463529, str, ServiceConnectionC0361kT.XU("\u007f\u0003\t\u001d\u001f!#%(DGILhkk\u001fM1\u0016\u001a\u0016\u001a\u001f!%x", s, (short) ((iUU2 | 1769) & ((~iUU2) | (~1769)))), true, false, true, true));
                List<String> list2 = this.bU;
                int iUU3 = GZ.UU();
                short s2 = (short) (((~18128) & iUU3) | ((~iUU3) & 18128));
                int iUU4 = GZ.UU();
                list2.add((String) C0508zP.cxz(463529, str2, TL.JU("+R\fDs\u001aNt1q(M}>t\u0019\u0005gn\b)X\u007f9d\u001d\u0014", s2, (short) ((iUU4 | 23626) & ((~iUU4) | (~23626)))), true, false, true, true));
                return this;
            default:
                return null;
        }
    }

    public static void UU(int i) {
        if (i > (2146221232 ^ 2146221135) || i < (C0333iU.UU() ^ (-953468946))) {
            throw new IllegalArgumentException();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v25, types: [int] */
    public static void vU() {
        int i = (934233477 | 391885639) & ((~934233477) | (~391885639));
        int i2 = ((~(-552910888)) & i) | ((~i) & (-552910888));
        int i3 = (1525529700 | (-1525543272)) & ((~1525529700) | (~(-1525543272)));
        int iUU = C0478xe.UU();
        short s = (short) ((iUU | i2) & ((~iUU) | (~i2)));
        int iUU2 = C0478xe.UU();
        String strPU = LX.pU("!MY\u0017\\&\u0017F#\u001cBH{T$\u0014V\u000f]nF}]p4\u000bgPKCRX\u001d", s, (short) (((~i3) & iUU2) | ((~iUU2) & i3)));
        int i4 = ((1423711091 | 692933234) & ((~1423711091) | (~692933234))) ^ (-2106664845);
        int iUU3 = Bf.UU();
        short s2 = (short) (((~i4) & iUU3) | ((~iUU3) & i4));
        int[] iArr = new int["H<KHOM?B+NDJHLII".length()];
        Xr xr = new Xr("H<KHOM?B+NDJHLII");
        short s3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s3] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (s2 + s3));
            s3 = (s3 & 1) + (s3 | 1);
        }
        Kq.kU(strPU, new String(iArr, 0, s3));
    }

    public Object mnz(int i, Object... objArr) {
        return Drz(i, objArr);
    }

    public C0432tW qdU(String str, String str2) {
        return (C0432tW) Drz(231751, str, str2);
    }
}
