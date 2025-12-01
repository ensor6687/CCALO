package okhttp3.internal.http;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import qe.AbstractC0283bU;
import qe.KK;
import qe.Xe;
import qe.Xr;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class RouteException extends Exception {
    public static final Method addSuppressedExceptionMethod;
    public IOException lastException;

    static {
        Method declaredMethod;
        short sUU = (short) (KK.UU() ^ (-31115));
        int[] iArr = new int["{\u007f|l\u0014\u0010\r\u0010\b\u0017\u0014\u0007\u000b".length()];
        Xr xr = new Xr("{\u007f|l\u0014\u0010\r\u0010\b\u0017\u0014\u0007\u000b");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[i] = abstractC0283bUUU.kj((((~i) & sUU) | ((~sUU) & i)) + abstractC0283bUUU.bj(iHm));
            int i2 = 1;
            while (i2 != 0) {
                int i3 = i ^ i2;
                i2 = (i & i2) << 1;
                i = i3;
            }
        }
        try {
            declaredMethod = Throwable.class.getDeclaredMethod(new String(iArr, 0, i), Throwable.class);
        } catch (Exception unused) {
            declaredMethod = null;
        }
        addSuppressedExceptionMethod = declaredMethod;
    }

    public RouteException(IOException iOException) {
        super(iOException);
        this.lastException = iOException;
    }

    private void addSuppressedIfPossible(IOException iOException, IOException iOException2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        xhz(396555, iOException, iOException2);
    }

    private Object xhz(int i, Object... objArr) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                IOException iOException = (IOException) objArr[0];
                IOException iOException2 = this.lastException;
                Method method = addSuppressedExceptionMethod;
                if (method != null) {
                    try {
                        method.invoke(iOException, iOException2);
                    } catch (IllegalAccessException | InvocationTargetException unused) {
                    }
                }
                this.lastException = iOException;
                break;
            case 5:
                IOException iOException3 = (IOException) objArr[0];
                IOException iOException4 = (IOException) objArr[1];
                Method method2 = addSuppressedExceptionMethod;
                if (method2 != null) {
                    try {
                        method2.invoke(iOException3, iOException4);
                        break;
                    } catch (IllegalAccessException | InvocationTargetException unused2) {
                        return null;
                    }
                }
                break;
        }
        return null;
    }

    public void addConnectException(IOException iOException) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        xhz(97851, iOException);
    }

    public IOException getLastConnectException() {
        return (IOException) xhz(118452, new Object[0]);
    }

    public Object mnz(int i, Object... objArr) {
        return xhz(i, objArr);
    }
}
