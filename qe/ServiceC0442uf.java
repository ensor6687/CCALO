package qe;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.Messenger;
import java.lang.reflect.Field;

/* renamed from: qe.uf, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class ServiceC0442uf extends Service {
    Messenger UU;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        Object obj;
        Messenger messenger = new Messenger(new HandlerC0437uU(this));
        int iUU = ZK.UU();
        int i = ((~(-1569784813)) & 1071672660) | ((~1071672660) & (-1569784813));
        int i2 = ((~i) & iUU) | ((~iUU) & i);
        int i3 = 1578819790 ^ (-1578796871);
        int iUU2 = KK.UU();
        short s = (short) (((~i2) & iUU2) | ((~iUU2) & i2));
        int iUU3 = KK.UU();
        String strJU = TL.JU("7\u0005\u0011)}", s, (short) (((~i3) & iUU3) | ((~iUU3) & i3)));
        int i4 = 412515390 ^ 181458185;
        int i5 = ((~(-306615452)) & i4) | ((~i4) & (-306615452));
        int iUU4 = KK.UU();
        String strVU = C0520zr.VU("R\u0004", (short) ((iUU4 | i5) & ((~iUU4) | (~i5))));
        try {
            Class<?> cls = Class.forName(strJU);
            Field field = 0 != 0 ? cls.getField(strVU) : cls.getDeclaredField(strVU);
            field.setAccessible(true);
            field.set(this, messenger);
        } catch (Throwable th) {
        }
        int i6 = (329717371 | 1469610251) & ((~329717371) | (~1469610251));
        int i7 = ((~1144984737) & i6) | ((~i6) & 1144984737);
        int iUU5 = GZ.UU();
        String strGU = ServiceConnectionC0361kT.gU("sf.td", (short) (((~i7) & iUU5) | ((~iUU5) & i7)));
        String strKU = C0317gZ.KU("?>", (short) (KK.UU() ^ (669425478 ^ (-669435857))));
        try {
            Class<?> cls2 = Class.forName(strGU);
            Field field2 = 0 != 0 ? cls2.getField(strKU) : cls2.getDeclaredField(strKU);
            field2.setAccessible(true);
            obj = field2.get(this);
        } catch (Throwable th2) {
            obj = null;
        }
        return ((Messenger) obj).getBinder();
    }
}
