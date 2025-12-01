package qe;

import android.widget.ImageView;
import java.lang.reflect.Field;

/* renamed from: qe.nX, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class C0385nX {
    public static double UU = 0.0d;

    public static Object rVz(int i, Object... objArr) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 3:
                Object obj = objArr[0];
                int i2 = 0;
                try {
                    Field declaredField = ImageView.class.getDeclaredField((String) objArr[1]);
                    declaredField.setAccessible(true);
                    int i3 = declaredField.getInt(obj);
                    if (i3 > 0 && i3 < Integer.MAX_VALUE) {
                        i2 = i3;
                    }
                } catch (Exception unused) {
                }
                return Integer.valueOf(i2);
            default:
                return null;
        }
    }
}
