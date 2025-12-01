package qe;

import java.lang.reflect.InvocationHandler;
import java.util.List;

/* renamed from: qe.pv, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class C0402pv implements InvocationHandler {
    public String UU;
    public boolean bU;
    private final List<String> kU;

    public C0402pv(List<String> list) {
        this.kU = list;
    }

    public static int KU(byte[] bArr) {
        byte[] bArrVU = YT.VU();
        int i = (613495013 | 356845176) & ((~613495013) | (~356845176));
        int iUU = oa.UU(bArrVU[(i | 835991099) & ((~i) | (~835991099))]);
        byte b = bArr[C0478xe.UU() ^ ((870926636 | 1034792932) & ((~870926636) | (~1034792932)))];
        byte b2 = bArr[(252691835 | 252691819) & ((~252691835) | (~252691819))];
        int i2 = (b | b2) & ((~b) | (~b2));
        byte b3 = bArr[C0333iU.UU() ^ (-953468931)];
        int i3 = (i2 | b3) & ((~i2) | (~b3));
        int iUU2 = C0478xe.UU();
        int i4 = 535633730 ^ 296352151;
        int i5 = i3 ^ bArr[((~i4) & iUU2) | ((~iUU2) & i4)];
        byte b4 = bArr[(653154114 | 653154129) & ((~653154114) | (~653154129))];
        return (-1) - (((-1) - iUU) | ((-1) - (((~b4) & i5) | ((~i5) & b4))));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0200  */
    /* JADX WARN: Type inference failed for: r0v60, types: [int] */
    /* JADX WARN: Type inference failed for: r0v81, types: [int] */
    @Override // java.lang.reflect.InvocationHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(java.lang.Object r18, java.lang.reflect.Method r19, java.lang.Object[] r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 527
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qe.C0402pv.invoke(java.lang.Object, java.lang.reflect.Method, java.lang.Object[]):java.lang.Object");
    }

    public abstract Object mnz(int i, Object... objArr);
}
