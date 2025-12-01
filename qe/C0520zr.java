package qe;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* renamed from: qe.zr, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class C0520zr {
    public final List<C0406qK> UU = new ArrayList();

    public C0520zr(byte[] bArr, int i, boolean z, boolean z2) throws IOException {
        LK lk = new LK(bArr, z, z2);
        for (int i2 = 0; i2 < i; i2++) {
            this.UU.add(new C0406qK(lk));
        }
    }

    public static String VU(String str, short s) {
        int[] iArr = new int[str.length()];
        Xr xr = new Xr(str);
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s2 = C0495yd.UU[i % C0495yd.UU.length];
            short s3 = s;
            int i2 = i;
            while (i2 != 0) {
                int i3 = s3 ^ i2;
                i2 = (s3 & i2) << 1;
                s3 = i3 == true ? 1 : 0;
            }
            iArr[i] = abstractC0283bUUU.kj(iBj - (s2 ^ s3));
            i++;
        }
        return new String(iArr, 0, i);
    }
}
