package qe;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: qe.gX, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class RunnableC0316gX implements Runnable {
    public final /* synthetic */ Exception UU;
    public final /* synthetic */ HX bU;
    final /* synthetic */ PX gU;
    public final /* synthetic */ PW kU;

    public RunnableC0316gX(PX px, HX hx, PW pw, Exception exc) {
        this.gU = px;
        this.bU = hx;
        this.kU = pw;
        this.UU = exc;
    }

    private Object CRz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 4235:
                this.bU.mnz(499552, this.kU, this.UU);
                HX hx = this.bU;
                break;
        }
        return null;
    }

    public static Object eRz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 2:
                throw new IllegalArgumentException(String.format((String) objArr[0], (Object[]) objArr[1]));
            case 3:
                C0399pX c0399pX = (C0399pX) objArr[0];
                C0399pX c0399pX2 = (C0399pX) objArr[1];
                int i2 = c0399pX.bU;
                int i3 = c0399pX.UU;
                int i4 = c0399pX2.bU;
                int i5 = c0399pX2.UU;
                return Integer.valueOf((i2 <= i4 || i3 <= i5) ? 1 : Math.max(Math.round(i2 / i4), Math.round(i3 / i5)));
            default:
                return null;
        }
    }

    public static boolean kU() throws Throwable {
        int iUU = KK.UU();
        int i = ((~377023792) & iUU) | ((~iUU) & 377023792);
        Object[] objArr = new Object[0];
        int i2 = ((~1114944450) & 712190538) | ((~712190538) & 1114944450);
        int i3 = ((~(-1745352724)) & i2) | ((~i2) & (-1745352724));
        Method declaredMethod = Class.forName(C0300eb.QU(",!f\u0001%", (short) (ZK.UU() ^ i))).getDeclaredMethod(C0290cX.uU("n\ba\u0002xW", (short) (C0478xe.UU() ^ ((1862800819 ^ 1206298116) ^ (-686736939))), (short) (C0478xe.UU() ^ i3)), new Class[0]);
        try {
            declaredMethod.setAccessible(true);
            return ((Boolean) declaredMethod.invoke(null, objArr)).booleanValue();
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    public Object mnz(int i, Object... objArr) {
        return CRz(i, objArr);
    }

    @Override // java.lang.Runnable
    public void run() {
        CRz(411085, new Object[0]);
    }
}
