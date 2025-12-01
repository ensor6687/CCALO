package qe;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okio.ByteString;

/* renamed from: qe.bN, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class C0282bN {
    public int UU;
    public final InterfaceC0353jw bU;
    public final C0358kL kU;

    public C0282bN(InterfaceC0353jw interfaceC0353jw) {
        C0358kL c0358kL = new C0358kL(new TL(this, interfaceC0353jw), new ZN(this));
        this.kU = c0358kL;
        this.bU = (InterfaceC0353jw) HV.Jdz(303856, c0358kL);
    }

    private ByteString kU() throws IOException {
        return (ByteString) tBz(149353, new Object[0]);
    }

    private Object tBz(int i, Object... objArr) throws IOException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                int iIntValue = ((Integer) objArr[0]).intValue();
                int i2 = this.UU;
                while (iIntValue != 0) {
                    int i3 = i2 ^ iIntValue;
                    iIntValue = (i2 & iIntValue) << 1;
                    i2 = i3;
                }
                this.UU = i2;
                int i4 = this.bU.readInt();
                if (i4 < 0) {
                    short sUU = (short) (C0478xe.UU() ^ (-26165));
                    int[] iArr = new int["JPG;=I%;$4;CCn\nl{\u0005i".length()];
                    Xr xr = new Xr("JPG;=I%;$4;CCn\nl{\u0005i");
                    int i5 = 0;
                    while (xr.zm()) {
                        int iHm = xr.hm();
                        AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                        int iBj = abstractC0283bUUU.bj(iHm);
                        int i6 = sUU + sUU;
                        int i7 = (i6 & sUU) + (i6 | sUU);
                        int i8 = (i7 & i5) + (i7 | i5);
                        iArr[i5] = abstractC0283bUUU.kj((i8 & iBj) + (i8 | iBj));
                        int i9 = 1;
                        while (i9 != 0) {
                            int i10 = i5 ^ i9;
                            i9 = (i5 & i9) << 1;
                            i5 = i10;
                        }
                    }
                    throw new IOException(new String(iArr, 0, i5) + i4);
                }
                if (i4 > 1024) {
                    short sUU2 = (short) (Xe.UU() ^ (-32746));
                    int iUU = Xe.UU();
                    short s = (short) ((iUU | (-22757)) & ((~iUU) | (~(-22757))));
                    int[] iArr2 = new int["RZSIM[9Q<NWac\u00110\u0013%%(+2\u0019".length()];
                    Xr xr2 = new Xr("RZSIM[9Q<NWac\u00110\u0013%%(+2\u0019");
                    short s2 = 0;
                    while (xr2.zm()) {
                        int iHm2 = xr2.hm();
                        AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                        iArr2[s2] = abstractC0283bUUU2.kj((abstractC0283bUUU2.bj(iHm2) - ((sUU2 & s2) + (sUU2 | s2))) - s);
                        int i11 = 1;
                        while (i11 != 0) {
                            int i12 = s2 ^ i11;
                            i11 = (s2 & i11) << 1;
                            s2 = i12 == true ? 1 : 0;
                        }
                    }
                    throw new IOException(new String(iArr2, 0, s2) + i4);
                }
                ArrayList arrayList = new ArrayList(i4);
                for (int i13 = 0; i13 < i4; i13++) {
                    ByteString asciiLowercase = kU().toAsciiLowercase();
                    ByteString byteStringKU = kU();
                    if (asciiLowercase.size() == 0) {
                        short sUU3 = (short) (C0333iU.UU() ^ 2586);
                        int[] iArr3 = new int["aU^W\u001dcVh`\u001c67\u0017(".length()];
                        Xr xr3 = new Xr("aU^W\u001dcVh`\u001c67\u0017(");
                        int i14 = 0;
                        while (xr3.zm()) {
                            int iHm3 = xr3.hm();
                            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                            iArr3[i14] = abstractC0283bUUU3.kj(abstractC0283bUUU3.bj(iHm3) - (((~i14) & sUU3) | ((~sUU3) & i14)));
                            i14++;
                        }
                        throw new IOException(new String(iArr3, 0, i14));
                    }
                    arrayList.add(new C0355kC(asciiLowercase, byteStringKU));
                }
                if (this.UU <= 0) {
                    return arrayList;
                }
                this.kU.IeU();
                if (this.UU == 0) {
                    return arrayList;
                }
                int iUU2 = ZK.UU();
                throw new IOException(LK.qU("6\nMw?ym5T\u001bHL\u0018\u0019\f\u0005\u000b2I9f", (short) (((~6466) & iUU2) | ((~iUU2) & 6466)), (short) (ZK.UU() ^ 20139)) + this.UU);
            case 2:
            default:
                return null;
            case 3:
                return this.bU.zcU(this.bU.readInt());
        }
    }

    public List<C0355kC> Uj(int i) throws IOException {
        return (List) tBz(360501, Integer.valueOf(i));
    }

    public Object mnz(int i, Object... objArr) {
        return tBz(i, objArr);
    }
}
