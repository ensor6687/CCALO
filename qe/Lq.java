package qe;

import androidx.core.view.PointerIconCompat;
import java.io.IOException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class Lq implements InterfaceC0450vW {
    public final /* synthetic */ HX UU;
    public final /* synthetic */ PX bU;

    public Lq(PX px, HX hx) {
        this.bU = px;
        this.UU = hx;
    }

    private Object bpz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 365:
                this.bU.mnz(509856, (PW) objArr[0], (IOException) objArr[1], this.UU);
                return null;
            case PointerIconCompat.TYPE_ZOOM_OUT /* 1019 */:
                PW pw = (PW) objArr[0];
                C0222Hv c0222Hv = (C0222Hv) objArr[1];
                if (c0222Hv.kU < 400 || c0222Hv.kU > 599) {
                    try {
                        this.bU.mnz(200857, pw, this.UU.ys(c0222Hv), this.UU);
                    } catch (Exception e) {
                        this.bU.mnz(391406, pw, e, this.UU);
                    }
                } else {
                    try {
                        this.bU.mnz(329606, pw, new RuntimeException(c0222Hv.VU.yS()), this.UU);
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                }
                return null;
            default:
                return null;
        }
    }

    public static String xU(String str, short s) {
        int[] iArr = new int[str.length()];
        Xr xr = new Xr(str);
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s2 = C0495yd.UU[i % C0495yd.UU.length];
            int i2 = (s & s) + (s | s);
            int i3 = i;
            while (i3 != 0) {
                int i4 = i2 ^ i3;
                i3 = (i2 & i3) << 1;
                i2 = i4;
            }
            int i5 = (s2 | i2) & ((~s2) | (~i2));
            while (iBj != 0) {
                int i6 = i5 ^ iBj;
                iBj = (i5 & iBj) << 1;
                i5 = i6;
            }
            iArr[i] = abstractC0283bUUU.kj(i5);
            i = (i & 1) + (i | 1);
        }
        return new String(iArr, 0, i);
    }

    @Override // qe.InterfaceC0450vW
    public void dcU(PW pw, C0222Hv c0222Hv) {
        bpz(21619, pw, c0222Hv);
    }

    @Override // qe.InterfaceC0450vW
    public Object mnz(int i, Object... objArr) {
        return bpz(i, objArr);
    }
}
