package qe;

import java.lang.reflect.Field;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class YK implements InterfaceC0296dZ {
    private final int UU;

    /* JADX WARN: Type inference failed for: r0v21, types: [java.lang.Throwable] */
    public YK(short s, short s2) {
        int i = s << 16;
        int i2 = (i + s2) - (i & s2);
        int i3 = (1861811482 | (-1861802273)) & ((~1861811482) | (~(-1861802273)));
        int i4 = (215446886 | (-215431766)) & ((~215446886) | (~(-215431766)));
        int iUU = qd.UU();
        short s3 = (short) ((iUU | i3) & ((~iUU) | (~i3)));
        short sUU = (short) (qd.UU() ^ i4);
        int[] iArr = new int["1\u0005\u001c\u0016V".length()];
        Xr xr = new Xr("1\u0005\u001c\u0016V");
        short s4 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i5 = s4 * sUU;
            int i6 = ((~s3) & i5) | ((~i5) & s3);
            iArr[s4] = abstractC0283bUUU.kj((i6 & iBj) + (i6 | iBj));
            int i7 = 1;
            while (i7 != 0) {
                int i8 = s4 ^ i7;
                i7 = (s4 & i7) << 1;
                s4 = i8 == true ? 1 : 0;
            }
        }
        String str = new String(iArr, 0, s4);
        int i9 = ((~(-90671440)) & 90684389) | ((~90684389) & (-90671440));
        int iUU2 = Xe.UU();
        short s5 = (short) ((iUU2 | i9) & ((~iUU2) | (~i9)));
        int[] iArr2 = new int["X\u0002".length()];
        Xr xr2 = new Xr("X\u0002");
        short s6 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            iArr2[s6] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - (C0495yd.UU[s6 % C0495yd.UU.length] ^ ((s5 & s6) + (s5 | s6))));
            int i10 = 1;
            while (i10 != 0) {
                int i11 = s6 ^ i10;
                i10 = (s6 & i10) << 1;
                s6 = i11 == true ? 1 : 0;
            }
        }
        String str2 = new String(iArr2, 0, s6);
        Integer numValueOf = Integer.valueOf(i2);
        try {
            Class<?> cls = Class.forName(str);
            Field field = 0 != 0 ? cls.getField(str2) : cls.getDeclaredField(str2);
            field.setAccessible(true);
            field.set(this, numValueOf);
        } catch (Throwable th) {
        }
    }

    public static C0354jx KU() {
        return (C0354jx) ((C0354jx) new C0354jx().mnz(10315, true)).mnz(391416, 9);
    }
}
