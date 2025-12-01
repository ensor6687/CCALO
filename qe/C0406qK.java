package qe;

import java.io.IOException;
import java.lang.reflect.Field;

/* renamed from: qe.qK, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class C0406qK {
    public static ServiceConnectionC0301ek kU = null;
    public final int UU;
    public final long bU;

    /* JADX WARN: Type inference failed for: r0v19, types: [java.lang.Throwable] */
    static {
        int iUU = Bf.UU();
        int i = (iUU | 1185735661) & ((~iUU) | (~1185735661));
        int iUU2 = C0478xe.UU();
        int i2 = (iUU2 | 239389542) & ((~iUU2) | (~239389542));
        int iUU3 = ZK.UU();
        short s = (short) (((~i) & iUU3) | ((~iUU3) & i));
        int iUU4 = ZK.UU();
        short s2 = (short) ((iUU4 | i2) & ((~iUU4) | (~i2)));
        int[] iArr = new int["\u000b\u000e\u0002ED".length()];
        Xr xr = new Xr("\u000b\u000e\u0002ED");
        short s3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s4 = C0495yd.UU[s3 % C0495yd.UU.length];
            int i3 = s + s;
            int i4 = s3 * s2;
            int i5 = (i3 & i4) + (i3 | i4);
            int i6 = (s4 | i5) & ((~s4) | (~i5));
            while (iBj != 0) {
                int i7 = i6 ^ iBj;
                iBj = (i6 & iBj) << 1;
                i6 = i7;
            }
            iArr[s3] = abstractC0283bUUU.kj(i6);
            int i8 = 1;
            while (i8 != 0) {
                int i9 = s3 ^ i8;
                i8 = (s3 & i8) << 1;
                s3 = i9 == true ? 1 : 0;
            }
        }
        String str = new String(iArr, 0, s3);
        int i10 = 1290779708 ^ 1377197791;
        int i11 = (i10 | (-519692284)) & ((~i10) | (~(-519692284)));
        int iUU5 = C0478xe.UU();
        String strVU = uq.vU("T?", (short) (((~i11) & iUU5) | ((~iUU5) & i11)));
        try {
            Class<?> cls = Class.forName(str);
            Field field = 0 != 0 ? cls.getField(strVU) : cls.getDeclaredField(strVU);
            field.setAccessible(true);
            field.set(null, null);
        } catch (Throwable th) {
        }
    }

    public C0406qK(LK lk) throws IOException {
        this.UU = lk.RZ();
        if (lk.qZ()) {
            lk.uZ();
            lk.uZ();
            lk.BZ();
            this.bU = lk.yZ();
            lk.mZ();
            return;
        }
        this.bU = lk.yZ();
        lk.RZ();
        lk.uZ();
        lk.uZ();
        lk.BZ();
    }

    public static int PU(byte[] bArr) {
        byte[] bArrVU = YT.VU();
        int iUU = C0478xe.UU();
        int i = 119415099 ^ 156944222;
        int iUU2 = oa.UU(bArrVU[(iUU | i) & ((~iUU) | (~i))]);
        byte b = bArr[C0478xe.UU() ^ 239396557];
        byte b2 = bArr[1733146307 ^ 1733146312];
        int i2 = ((~b2) & b) | ((~b) & b2);
        int i3 = 1247524627 ^ 1599942332;
        int i4 = (i2 ^ bArr[(i3 | 352754083) & ((~i3) | (~352754083))]) ^ bArr[C0478xe.UU() ^ 239396554];
        int iUU3 = C0478xe.UU();
        byte b3 = bArr[(iUU3 | 239396553) & ((~iUU3) | (~239396553))];
        int i5 = ((~b3) & i4) | ((~i4) & b3);
        return (iUU2 + i5) - (iUU2 | i5);
    }

    public static int[] UU(int i, int i2) {
        int[] iArr = new int[i];
        for (int i3 = 0; i3 < i; i3 = (i3 & 1) + (i3 | 1)) {
            iArr[i3] = i2;
        }
        return iArr;
    }

    public static int[] bU(int[] iArr, int i) {
        int[] iArr2 = new int[i + 1];
        for (int i2 = 0; i2 < iArr.length; i2 = (i2 & 1) + (i2 | 1)) {
            int i3 = iArr[i2];
            iArr2[i3] = iArr2[i3] + 1;
        }
        return iArr2;
    }
}
