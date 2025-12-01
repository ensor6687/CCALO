package qe;

import okhttp3.TlsVersion;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class TW {
    public boolean UU;
    public boolean bU;
    public String[] gU;
    public String[] kU;

    public TW(C0473xW c0473xW) {
        this.bU = ((Boolean) C0473xW.dXz(72108, c0473xW)).booleanValue();
        this.kU = c0473xW.kU;
        this.gU = c0473xW.gU;
        this.UU = c0473xW.UU;
    }

    TW(boolean z) {
        this.bU = z;
    }

    public static C0354jx JU(byte[] bArr) {
        return (C0354jx) dmz(247210, bArr);
    }

    public static Object dmz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 10:
                return (C0354jx) ((C0354jx) C0359kN.FTz(247204, new Object[0])).mnz(288418, (byte[]) objArr[0]);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v38, types: [int] */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, qe.TW] */
    private Object hmz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                if (!this.bU) {
                    throw new IllegalStateException(ServiceConnectionC0361kT.XU("RT\u0006JQYRP^\radYeWf\u0014[ei\u0018\\f`]ordxu\"fsstlk}szz\u0001", (short) (GZ.UU() ^ 32446), (short) (GZ.UU() ^ 30128)));
                }
                this.kU = null;
                return this;
            case 2:
                if (this.bU) {
                    this.gU = null;
                    return this;
                }
                int iUU = ZK.UU();
                throw new IllegalStateException(TL.JU("A\u001b9<\u0002a\fq.$\u00038+\u0002\u0006\u00105\u0004gr\u0015$|W(~_qK]nK(\u007f\u0004QQ\u000e`O#", (short) (((~15529) & iUU) | ((~iUU) & 15529)), (short) (ZK.UU() ^ 27278)));
            case 3:
                return new C0473xW(this, null);
            case 4:
                String[] strArr = (String[]) objArr[0];
                if (!this.bU) {
                    throw new IllegalStateException(ServiceConnectionC0361kT.gU("00_\"'-$ ,X+,\u001f)\u0019&Q\u0017\u001f!M\u0010\u0018\u0010\u000b\u001b\u001c\f\u001e\u0019C\u0006\u0011\u000f\u000e\u0004\u0001\u0011\u0005\n\b\f", (short) (C0333iU.UU() ^ 19118)));
                }
                if (strArr.length != 0) {
                    this.kU = (String[]) strArr.clone();
                    return this;
                }
                int iUU2 = KK.UU();
                short s = (short) (((~(-11642)) & iUU2) | ((~iUU2) & (-11642)));
                int[] iArr = new int["\u0013\u0014\u001dEN\u0016PPYhq>J\f\u0002b&\r~v\u0007+KPmF,`=\u001c=a\u0004\u00108c\u0007".length()];
                Xr xr = new Xr("\u0013\u0014\u001dEN\u0016PPYhq>J\f\u0002b&\r~v\u0007+KPmF,`=\u001c=a\u0004\u00108c\u0007");
                short s2 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    short s3 = C0495yd.UU[s2 % C0495yd.UU.length];
                    int i2 = (s & s2) + (s | s2);
                    iArr[s2] = abstractC0283bUUU.kj(iBj - (((~i2) & s3) | ((~s3) & i2)));
                    s2 = (s2 & 1) + (s2 | 1);
                }
                throw new IllegalArgumentException(new String(iArr, 0, s2));
            case 5:
                boolean zBooleanValue = ((Boolean) objArr[0]).booleanValue();
                if (this.bU) {
                    this.UU = zBooleanValue;
                    return this;
                }
                short sUU = (short) (Bf.UU() ^ (-29818));
                int[] iArr2 = new int["\u0015\u0015Dwnt@\u0005\u0017\u0012\u0002\n\u000e\u0003\b\u0006\n5z\u0003\u00051s{sn~\u007fo\u0002|'itrqgdthmko".length()];
                Xr xr2 = new Xr("\u0015\u0015Dwnt@\u0005\u0017\u0012\u0002\n\u000e\u0003\b\u0006\n5z\u0003\u00051s{sn~\u007fo\u0002|'itrqgdthmko");
                int i3 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    int iBj2 = abstractC0283bUUU2.bj(iHm2);
                    int i4 = (sUU & sUU) + (sUU | sUU);
                    int i5 = i3;
                    while (i5 != 0) {
                        int i6 = i4 ^ i5;
                        i5 = (i4 & i5) << 1;
                        i4 = i6;
                    }
                    iArr2[i3] = abstractC0283bUUU2.kj((i4 & iBj2) + (i4 | iBj2));
                    i3++;
                }
                throw new IllegalStateException(new String(iArr2, 0, i3));
            case 6:
                String[] strArr2 = (String[]) objArr[0];
                if (this.bU) {
                    if (strArr2.length != 0) {
                        this.gU = (String[]) strArr2.clone();
                        return this;
                    }
                    int iUU3 = Xe.UU();
                    throw new IllegalArgumentException(C0300eb.QU("+]\bSKFWW\u0012`^T\u000eA8>yO=II>CA\u0002JS~PBMPs{mk", (short) ((iUU3 | (-25527)) & ((~iUU3) | (~(-25527))))));
                }
                int iUU4 = ZK.UU();
                short s4 = (short) (((~27931) & iUU4) | ((~iUU4) & 27931));
                short sUU2 = (short) (ZK.UU() ^ 24253);
                int[] iArr3 = new int["))X\f\u0003\tT*\u0018$$\u0019\u001e\u001c K\u0011\u0019\u001bG\n\u0012\n\u0005\u0015\u0016\u0006\u0018\u0013=\u007f\u000b\t\b}z\u000b~\u0004\u0002\u0006".length()];
                Xr xr3 = new Xr("))X\f\u0003\tT*\u0018$$\u0019\u001e\u001c K\u0011\u0019\u001bG\n\u0012\n\u0005\u0015\u0016\u0006\u0018\u0013=\u007f\u000b\t\b}z\u000b~\u0004\u0002\u0006");
                int i7 = 0;
                while (xr3.zm()) {
                    int iHm3 = xr3.hm();
                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                    int iBj3 = abstractC0283bUUU3.bj(iHm3);
                    int i8 = s4 + i7;
                    iArr3[i7] = abstractC0283bUUU3.kj(((i8 & iBj3) + (i8 | iBj3)) - sUU2);
                    i7++;
                }
                throw new IllegalStateException(new String(iArr3, 0, i7));
            case 7:
                TlsVersion[] tlsVersionArr = (TlsVersion[]) objArr[0];
                if (!this.bU) {
                    int iUU5 = Bf.UU();
                    throw new IllegalStateException(C0470xS.kU("\u001e Q\u0007\u007f\bU-\u001d+-$++1^&04b'1+(:=/C@l1>>?76H>EEK", (short) (((~(-16864)) & iUU5) | ((~iUU5) & (-16864)))));
                }
                String[] strArr3 = new String[tlsVersionArr.length];
                for (int i9 = 0; i9 < tlsVersionArr.length; i9 = (i9 & 1) + (i9 | 1)) {
                    strArr3[i9] = tlsVersionArr[i9].javaName;
                }
                return (TW) mnz(123606, strArr3);
            default:
                return null;
        }
    }

    public Object mnz(int i, Object... objArr) {
        return hmz(i, objArr);
    }
}
