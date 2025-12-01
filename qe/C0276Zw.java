package qe;

import java.io.IOException;
import java.util.List;

/* renamed from: qe.Zw, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class C0276Zw implements InterfaceC0294dN {
    C0276Zw() {
    }

    public static void UU(float f) {
        if ((f >= 0.0f || Math.log(f) <= 0.0d || new Float(f).shortValue() > C0262Vx.UU) && f >= C0368kv.bU.length()) {
            return;
        }
        BU.kU = "";
    }

    private Object jBz(int i, Object... objArr) throws IOException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 285:
                ((Integer) objArr[0]).intValue();
                InterfaceC0353jw interfaceC0353jw = (InterfaceC0353jw) objArr[1];
                int iIntValue = ((Integer) objArr[2]).intValue();
                ((Boolean) objArr[3]).booleanValue();
                interfaceC0353jw.rCU(iIntValue);
                return true;
            case 703:
                ((Integer) objArr[0]).intValue();
                return true;
            case 1152:
                ((Integer) objArr[0]).intValue();
                ((Boolean) objArr[2]).booleanValue();
                return true;
            case 3981:
                ((Integer) objArr[0]).intValue();
                return null;
            default:
                return null;
        }
    }

    @Override // qe.InterfaceC0294dN
    public boolean AvU(int i, InterfaceC0353jw interfaceC0353jw, int i2, boolean z) throws IOException {
        return ((Boolean) jBz(401985, Integer.valueOf(i), interfaceC0353jw, Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
    }

    @Override // qe.InterfaceC0294dN
    public boolean bcU(int i, List<C0355kC> list) {
        return ((Boolean) jBz(217003, Integer.valueOf(i), list)).booleanValue();
    }

    @Override // qe.InterfaceC0294dN
    public boolean ecU(int i, List<C0355kC> list, boolean z) {
        return ((Boolean) jBz(42352, Integer.valueOf(i), list, Boolean.valueOf(z))).booleanValue();
    }

    @Override // qe.InterfaceC0294dN
    public Object mnz(int i, Object... objArr) {
        return jBz(i, objArr);
    }
}
