package qe;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public abstract class HX<T> {
    public static HX bU = new Tq();
    public Type UU;

    public HX() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        if (genericSuperclass instanceof ParameterizedType) {
            this.UU = ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0];
        }
    }

    private Object Pdz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                return this.UU;
            case 2:
            case 3:
            case 4:
            default:
                return null;
            case 5:
                this.UU = (Type) objArr[0];
                return null;
        }
    }

    public abstract void gW(PW pw, T t);

    public Object mnz(int i, Object... objArr) {
        return Pdz(i, objArr);
    }

    public abstract T ys(C0222Hv c0222Hv) throws Exception;
}
