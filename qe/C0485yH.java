package qe;

import java.lang.reflect.Field;
import okhttp3.internal.framed.ErrorCode;

/* renamed from: qe.yH, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class C0485yH extends AbstractRunnableC0219Gv {
    public final /* synthetic */ int bU;
    public final /* synthetic */ C0494yc gU;
    public final /* synthetic */ ErrorCode kU;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0485yH(C0494yc c0494yc, String str, Object[] objArr, int i, ErrorCode errorCode) {
        super(str, objArr);
        this.gU = c0494yc;
        this.bU = i;
        this.kU = errorCode;
    }

    public static EnumC0349jf UU() {
        Object obj;
        int iUU = Xe.UU() ^ 430337635;
        int iUU2 = qd.UU();
        int i = (2129958689 | (-1520583210)) & ((~2129958689) | (~(-1520583210)));
        int i2 = ((~i) & iUU2) | ((~iUU2) & i);
        int iUU3 = qd.UU();
        String strBU = C0368kv.BU("wl6sp", (short) ((iUU3 | iUU) & ((~iUU3) | (~iUU))), (short) (qd.UU() ^ i2));
        int i3 = (1130052355 | 813768611) & ((~1130052355) | (~813768611));
        int i4 = (i3 | (-1943692918)) & ((~i3) | (~(-1943692918)));
        int iUU4 = Xe.UU();
        String strPU = QS.PU("\u0006c", (short) ((iUU4 | i4) & ((~iUU4) | (~i4))));
        try {
            Class<?> cls = Class.forName(strBU);
            Field field = 0 != 0 ? cls.getField(strPU) : cls.getDeclaredField(strPU);
            field.setAccessible(true);
            obj = field.get(null);
        } catch (Throwable th) {
            obj = null;
        }
        return (EnumC0349jf) obj;
    }

    private Object WXz(int i, Object... objArr) {
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 1:
                this.gU.ke.mnz(168781, Integer.valueOf(this.bU), this.kU);
                synchronized (this.gU) {
                    this.gU.iU.remove(Integer.valueOf(this.bU));
                }
                return null;
            default:
                return super.mnz(iUU, objArr);
        }
    }

    @Override // qe.AbstractRunnableC0219Gv
    public Object mnz(int i, Object... objArr) {
        return WXz(i, objArr);
    }
}
