package qe;

import java.util.ArrayList;
import java.util.List;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class HW {

    /* renamed from: qe, reason: collision with root package name */
    public static long f255qe = 10000;
    public InterfaceC0314gV UU;
    public final List<LW> bU;

    public HW() {
        this.bU = new ArrayList();
    }

    public HW(DW dw) {
        ArrayList arrayList = new ArrayList();
        this.bU = arrayList;
        arrayList.addAll((List) DW.fhz(36056, dw));
        this.UU = dw.bU;
    }

    private Object Wdz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                String str = (String) objArr[0];
                String[] strArr = (String[]) objArr[1];
                if (str == null) {
                    int iUU = C0333iU.UU();
                    throw new IllegalArgumentException(ServiceConnectionC0361kT.gU("\u0005t\u0007\u0006u\u0002|-IH*w}sr", (short) ((iUU | 16656) & ((~iUU) | (~16656)))));
                }
                for (String str2 : strArr) {
                    this.bU.add(new LW(str, str2));
                }
                return this;
            case 2:
                return new DW(this, null);
            default:
                return null;
        }
    }

    public Object mnz(int i, Object... objArr) {
        return Wdz(i, objArr);
    }
}
