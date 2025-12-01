package qe;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class KH extends AbstractC0246Pv {
    public final /* synthetic */ File UU;
    public final /* synthetic */ C0409qP bU;

    public KH(C0409qP c0409qP, File file) {
        this.bU = c0409qP;
        this.UU = file;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v26, types: [int] */
    public static EnumC0349jf UU() {
        Object obj;
        int iUU = KK.UU();
        int i = ((~377022788) & iUU) | ((~iUU) & 377022788);
        int iUU2 = C0333iU.UU();
        short s = (short) (((~i) & iUU2) | ((~iUU2) & i));
        int[] iArr = new int["zm5pk".length()];
        Xr xr = new Xr("zm5pk");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s3 = s;
            int i2 = s;
            while (i2 != 0) {
                int i3 = s3 ^ i2;
                i2 = (s3 & i2) << 1;
                s3 = i3 == true ? 1 : 0;
            }
            iArr[s2] = abstractC0283bUUU.kj(s3 + s2 + iBj);
            s2 = (s2 & 1) + (s2 | 1);
        }
        String str = new String(iArr, 0, s2);
        int iUU3 = C0333iU.UU();
        int i4 = ((~475168076) & 612802636) | ((~612802636) & 475168076);
        String strQU = C0300eb.QU("BH", (short) (Xe.UU() ^ ((iUU3 | i4) & ((~iUU3) | (~i4)))));
        try {
            Class<?> cls = Class.forName(str);
            Field field = 0 != 0 ? cls.getField(strQU) : cls.getDeclaredField(strQU);
            field.setAccessible(true);
            obj = field.get(null);
        } catch (Throwable th) {
            obj = null;
        }
        return (EnumC0349jf) obj;
    }

    private Object upz(int i, Object... objArr) {
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 1:
                return Long.valueOf(this.UU.length());
            case 2:
                return this.bU;
            case 3:
                InterfaceC0229Jw interfaceC0229Jw = (InterfaceC0229Jw) objArr[0];
                OV ovKU = null;
                try {
                    ovKU = HV.kU(this.UU);
                    interfaceC0229Jw.SCU(ovKU);
                    return null;
                } finally {
                    C0269Yv.IU(ovKU);
                }
            default:
                return super.mnz(iUU, objArr);
        }
    }

    @Override // qe.AbstractC0246Pv
    public void Kl(InterfaceC0229Jw interfaceC0229Jw) throws IOException {
        upz(56653, interfaceC0229Jw);
    }

    @Override // qe.AbstractC0246Pv
    public long Zl() {
        return ((Long) upz(324451, new Object[0])).longValue();
    }

    @Override // qe.AbstractC0246Pv
    public Object mnz(int i, Object... objArr) {
        return upz(i, objArr);
    }
}
