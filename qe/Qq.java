package qe;

import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class Qq extends NX {
    public File KU;
    public C0409qP PU;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v28, types: [int] */
    /* JADX WARN: Type inference failed for: r0v35, types: [int] */
    public static void PU() {
        int i = 1246659429 ^ (-1246663268);
        int i2 = (355368648 | (-355365225)) & ((~355368648) | (~(-355365225)));
        int iUU = Xe.UU();
        short s = (short) ((iUU | i) & ((~iUU) | (~i)));
        int iUU2 = Xe.UU();
        short s2 = (short) ((iUU2 | i2) & ((~iUU2) | (~i2)));
        int[] iArr = new int[" \u0015^\t\r".length()];
        Xr xr = new Xr(" \u0015^\t\r");
        short s3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm) - ((s & s3) + (s | s3));
            iArr[s3] = abstractC0283bUUU.kj((iBj & s2) + (iBj | s2));
            s3 = (s3 & 1) + (s3 | 1);
        }
        String str = new String(iArr, 0, s3);
        int i3 = (686226439 | 686204816) & ((~686226439) | (~686204816));
        int iUU3 = GZ.UU() ^ (((~1111209961) & 1878844496) | ((~1878844496) & 1111209961));
        int iUU4 = ZK.UU();
        short s4 = (short) ((iUU4 | i3) & ((~iUU4) | (~i3)));
        short sUU = (short) (ZK.UU() ^ iUU3);
        int[] iArr2 = new int["3j".length()];
        Xr xr2 = new Xr("3j");
        short s5 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            int i4 = s5 * sUU;
            iArr2[s5] = abstractC0283bUUU2.kj((((~s4) & i4) | ((~i4) & s4)) + iBj2);
            s5 = (s5 & 1) + (s5 | 1);
        }
        Kq.kU(str, new String(iArr2, 0, s5));
    }

    private Object twz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                String str = (String) objArr[0];
                String str2 = (String) objArr[1];
                if (this.kU == null) {
                    this.kU = new LinkedHashMap();
                }
                this.kU.put(str, str2);
                return this;
            case 2:
                return (GX) new C0420qq(this.bU, this.UU, this.gU, this.kU, this.KU, this.PU).mnz(339901, new Object[0]);
            case 3:
                this.kU = (Map) objArr[0];
                return this;
            case 4:
                this.UU = objArr[0];
                return this;
            case 5:
                this.bU = (String) objArr[0];
                return this;
            case 6:
                this.KU = (File) objArr[0];
                return this;
            case 7:
                this.PU = (C0409qP) objArr[0];
                return this;
            default:
                return null;
        }
    }

    @Override // qe.NX
    public /* bridge */ /* synthetic */ NX jh(Map map) {
        return (NX) twz(463503, map);
    }

    @Override // qe.NX, qe.CX
    public Object mnz(int i, Object... objArr) {
        return twz(i, objArr);
    }
}
