package qe;

import android.widget.EditText;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class Yf extends Thread {
    public static byte BU = 0;
    public static byte PU = 1;
    public static byte QU = 2;
    public static byte VU = 2;
    public static byte XU = 3;
    public static byte uU = 4;
    public static byte vU = 1;
    public static byte xU = 3;
    int UU;
    long bU;
    String gU;
    String kU;

    public Yf(int i, String str, String str2) {
        this.UU = i;
        this.kU = str;
        this.gU = str2;
    }

    private void UU() throws Throwable {
        try {
            try {
                this.bU = Thread.currentThread().getId();
                this.UU = BX.UU(this.UU, this.bU);
                Method method = Class.forName(this.kU).getMethod(this.gU, new Class[0]);
                this.kU = "";
                this.gU = "";
                this.UU = BX.bU(this.UU, this.bU);
                method.invoke(null, new Object[0]);
            } catch (InvocationTargetException e) {
                TK.UU(e.getTargetException());
            } catch (Exception e2) {
            }
        } finally {
            this.UU = Qf.kU(this.UU, this.bU);
            Zd.PU(this.UU);
        }
    }

    public static void Xe(EditText editText) {
        VW.kU = editText;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws Throwable {
        UU();
    }
}
