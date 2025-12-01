package qe;

import java.util.List;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class uq implements InterfaceC0411qW, InterfaceC0326hX {
    public SX UU;

    public uq(SX sx) {
        if (sx == null) {
            int iUU = Xe.UU();
            RunnableC0316gX.eRz(324452, C0520zr.VU("(\f]1_\u0007!a\u001a|u\u000e~v\u0018'\u001d$pDD\u0013/}N!~\f", (short) ((iUU | (-25666)) & ((~iUU) | (~(-25666))))), new Object[0]);
        }
        this.UU = sx;
    }

    private Object cuz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 364:
                this.UU.YPU((C0508zP) objArr[0], (List) objArr[1]);
                break;
            case 2887:
                break;
            case 5149:
                break;
        }
        return null;
    }

    public static String vU(String str, short s) {
        int[] iArr = new int[str.length()];
        Xr xr = new Xr(str);
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[i] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - ((s | i) & ((~s) | (~i))));
            i++;
        }
        return new String(iArr, 0, i);
    }

    @Override // qe.InterfaceC0411qW
    public void ECU(C0508zP c0508zP, List<GW> list) {
        cuz(448414, c0508zP, list);
    }

    @Override // qe.InterfaceC0411qW
    public List<GW> jvU(C0508zP c0508zP) {
        return (List) cuz(420037, c0508zP);
    }

    @Override // qe.InterfaceC0411qW
    public Object mnz(int i, Object... objArr) {
        return cuz(i, objArr);
    }
}
