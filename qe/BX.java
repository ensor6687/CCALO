package qe;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class BX implements Runnable {
    public final /* synthetic */ long UU;
    public final /* synthetic */ long bU;
    public final /* synthetic */ C0401pq kU;

    public BX(C0401pq c0401pq, long j, long j2) {
        this.kU = c0401pq;
        this.UU = j;
        this.bU = j2;
    }

    private Object Fhz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 4235:
                HX hx = this.kU.UU;
                float f = (this.UU * 1.0f) / this.bU;
                break;
        }
        return null;
    }

    public static int UU(int i, long j) {
        int i2 = i << 7;
        int i3 = 1536868594 ^ 1763201603;
        return i2 ^ ((i3 | (-1042991120)) & ((~i3) | (~(-1042991120))));
    }

    public static int bU(int i, long j) throws Throwable {
        long jBU = Xe.bU();
        long j2 = ((~(-7780850728101019594L)) & 8982202717605391016L) | ((~8982202717605391016L) & (-7780850728101019594L));
        int i2 = ((938319402 | 937779805) & ((~938319402) | (~937779805))) ^ ((int) ((-1) - (((-1) - (((~j2) & jBU) | ((~jBU) & j2))) | ((-1) - j))));
        int iUU = Xe.UU();
        int i3 = (iUU | 430324241) & ((~iUU) | (~430324241));
        int iUU2 = C0478xe.UU() ^ (-239388783);
        short sUU = (short) (qd.UU() ^ i3);
        int iUU3 = qd.UU();
        String strQU = LK.qU("ejD\u001a", sUU, (short) ((iUU3 | iUU2) & ((~iUU3) | (~iUU2))));
        int i4 = ((~849291004) & 1173862000) | ((~1173862000) & 849291004);
        int i5 = (-1) - (((-1) - Integer.parseInt(strQU, (i4 | 2003341468) & ((~i4) | (~2003341468)))) | ((-1) - 15));
        int i6 = ((~457348764) & 457343241) | ((~457343241) & 457348764);
        int i7 = (1415691781 | 1415680327) & ((~1415691781) | (~1415680327));
        int iUU4 = GZ.UU();
        short s = (short) (((~i6) & iUU4) | ((~iUU4) & i6));
        int iUU5 = GZ.UU();
        int i8 = Integer.parseInt(C0368kv.BU("qjflu", s, (short) (((~i7) & iUU5) | ((~iUU5) & i7))), (i5 & 1) + (i5 | 1)) >> 18;
        int i9 = i2 * i2;
        int i10 = (i9 & i2) + (i9 | i2);
        int i11 = i8 * i2 * (i2 << 2);
        while (i11 != 0) {
            int i12 = i10 ^ i11;
            i11 = (i10 & i11) << 1;
            i10 = i12;
        }
        int i13 = (i2 << 2) * (i2 << i8);
        int i14 = (i10 & i13) + (i10 | i13);
        int i15 = ((~(-1217739730)) & 1217738860) | ((~1217738860) & (-1217739730));
        int iUU6 = Bf.UU();
        short s2 = (short) (((~i15) & iUU6) | ((~iUU6) & i15));
        int[] iArr = new int["aT\u001cGP".length()];
        Xr xr = new Xr("aT\u001cGP");
        int i16 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s3 = s2;
            int i17 = s2;
            while (i17 != 0) {
                int i18 = s3 ^ i17;
                i17 = (s3 & i17) << 1;
                s3 = i18 == true ? 1 : 0;
            }
            int i19 = s3 + s2;
            int i20 = (i19 & i16) + (i19 | i16);
            iArr[i16] = abstractC0283bUUU.kj((i20 & iBj) + (i20 | iBj));
            i16++;
        }
        Class<?> cls = Class.forName(new String(iArr, 0, i16));
        Class<?>[] clsArr = {Integer.TYPE};
        Object[] objArr = {Integer.valueOf(i14)};
        int iUU7 = GZ.UU();
        int i21 = 810506586 ^ (-495477381);
        short sUU2 = (short) (Xe.UU() ^ ((iUU7 | i21) & ((~iUU7) | (~i21))));
        int[] iArr2 = new int["+{".length()];
        Xr xr2 = new Xr("+{");
        int i22 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            short s4 = C0495yd.UU[i22 % C0495yd.UU.length];
            int i23 = (sUU2 & sUU2) + (sUU2 | sUU2) + i22;
            int i24 = (s4 | i23) & ((~s4) | (~i23));
            while (iBj2 != 0) {
                int i25 = i24 ^ iBj2;
                iBj2 = (i24 & iBj2) << 1;
                i24 = i25;
            }
            iArr2[i22] = abstractC0283bUUU2.kj(i24);
            i22++;
        }
        Method declaredMethod = cls.getDeclaredMethod(new String(iArr2, 0, i22), clsArr);
        try {
            declaredMethod.setAccessible(true);
            int iIntValue = ((Integer) declaredMethod.invoke(null, objArr)).intValue();
            return (i | iIntValue) & ((~i) | (~iIntValue));
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    public Object mnz(int i, Object... objArr) {
        return Fhz(i, objArr);
    }

    @Override // java.lang.Runnable
    public void run() {
        Fhz(71185, new Object[0]);
    }
}
