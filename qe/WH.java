package qe;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class WH extends AbstractC0237Lv {
    public final /* synthetic */ long bU;
    public final /* synthetic */ C0409qP gU;
    public final /* synthetic */ InterfaceC0353jw kU;

    public WH(C0409qP c0409qP, long j, InterfaceC0353jw interfaceC0353jw) {
        this.gU = c0409qP;
        this.bU = j;
        this.kU = interfaceC0353jw;
    }

    public static int[] XU(int i) {
        byte[] bArrVU = YT.VU();
        int iUU = oa.UU(bArrVU[i]);
        int iUU2 = oa.UU(bArrVU[4 + i]);
        int i2 = 8;
        int i3 = i;
        while (i2 != 0) {
            int i4 = i3 ^ i2;
            i2 = (i3 & i2) << 1;
            i3 = i4;
        }
        return new int[]{iUU, iUU2, oa.UU(bArrVU[i3]), oa.UU(bArrVU[(i & 12) + (i | 12)])};
    }

    private Object zGz(int i, Object... objArr) {
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 3:
                return Long.valueOf(this.bU);
            case 4:
                return this.gU;
            case 5:
                return this.kU;
            default:
                return super.mnz(iUU, objArr);
        }
    }

    @Override // qe.AbstractC0237Lv
    public Object mnz(int i, Object... objArr) {
        return zGz(i, objArr);
    }
}
