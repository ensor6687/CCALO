package qe;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class QH extends AbstractRunnableC0219Gv {
    public final /* synthetic */ C0494yc KU;
    public final /* synthetic */ boolean PU;
    public final /* synthetic */ int bU;
    public final /* synthetic */ C0359kN gU;
    public final /* synthetic */ int kU;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QH(C0494yc c0494yc, String str, Object[] objArr, boolean z, int i, int i2, C0359kN c0359kN) {
        super(str, objArr);
        this.KU = c0494yc;
        this.PU = z;
        this.bU = i;
        this.kU = i2;
        this.gU = c0359kN;
    }

    public static boolean XU() throws Throwable {
        int iUU = KK.UU();
        int i = ((~(-1908583784)) & 1740269230) | ((~1740269230) & (-1908583784));
        int i2 = ((~i) & iUU) | ((~iUU) & i);
        int iUU2 = Bf.UU();
        Class<?> cls = Class.forName(Lq.xU("\u001b41\u0018\u0005", (short) (((~i2) & iUU2) | ((~iUU2) & i2))));
        Class<?>[] clsArr = new Class[0];
        Object[] objArr = new Object[0];
        int iUU3 = ZK.UU() ^ (((~(-1972206622)) & 402412015) | ((~402412015) & (-1972206622)));
        int iUU4 = KK.UU() ^ (1457102758 ^ (-1084316744));
        short sUU = (short) (C0478xe.UU() ^ iUU3);
        int iUU5 = C0478xe.UU();
        short s = (short) ((iUU5 | iUU4) & ((~iUU5) | (~iUU4)));
        int[] iArr = new int["vR".length()];
        Xr xr = new Xr("vR");
        int i3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s2 = C0495yd.UU[i3 % C0495yd.UU.length];
            int i4 = i3 * s;
            int i5 = (i4 & sUU) + (i4 | sUU);
            iArr[i3] = abstractC0283bUUU.kj(iBj - (((~i5) & s2) | ((~s2) & i5)));
            i3++;
        }
        Method declaredMethod = cls.getDeclaredMethod(new String(iArr, 0, i3), clsArr);
        try {
            declaredMethod.setAccessible(true);
            return ((Boolean) declaredMethod.invoke(null, objArr)).booleanValue();
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    private Object ewz(int i, Object... objArr) {
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 1:
                try {
                    C0494yc.Qe(this.KU, this.PU, this.bU, this.kU, this.gU);
                } catch (IOException unused) {
                }
                return null;
            default:
                return super.mnz(iUU, objArr);
        }
    }

    @Override // qe.AbstractRunnableC0219Gv
    public Object mnz(int i, Object... objArr) {
        return ewz(i, objArr);
    }
}
