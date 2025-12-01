package qe;

import com.nimbusds.jose.jwk.JWKParameterNames;
import java.io.IOException;

/* renamed from: qe.tw, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public abstract class AbstractC0436tw implements InterfaceC0372lV {
    public final InterfaceC0372lV UU;

    public AbstractC0436tw(InterfaceC0372lV interfaceC0372lV) {
        if (interfaceC0372lV != null) {
            this.UU = interfaceC0372lV;
            return;
        }
        short sUU = (short) (Bf.UU() ^ (-23401));
        int iUU = Bf.UU();
        short s = (short) (((~(-511)) & iUU) | ((~iUU) & (-511)));
        int[] iArr = new int["SU]WZUi[\u001756\u001aiqij".length()];
        Xr xr = new Xr("SU]WZUi[\u001756\u001aiqij");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s2 = sUU;
            int i2 = i;
            while (i2 != 0) {
                int i3 = s2 ^ i2;
                i2 = (s2 & i2) << 1;
                s2 = i3 == true ? 1 : 0;
            }
            iArr[i] = abstractC0283bUUU.kj((iBj - s2) - s);
            int i4 = 1;
            while (i4 != 0) {
                int i5 = i ^ i4;
                i4 = (i & i4) << 1;
                i = i5;
            }
        }
        throw new IllegalArgumentException(new String(iArr, 0, i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v32, types: [int] */
    private Object orz(int i, Object... objArr) throws IOException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                return this.UU;
            case 388:
                this.UU.LCU((C0431tL) objArr[0], ((Long) objArr[1]).longValue());
                return null;
            case 844:
                this.UU.close();
                return null;
            case 1317:
                this.UU.flush();
                return null;
            case 4252:
                return this.UU.sCU();
            case 4856:
                StringBuilder sbAppend = new StringBuilder().append(getClass().getSimpleName());
                int iUU = GZ.UU();
                short s = (short) (((~21052) & iUU) | ((~iUU) & 21052));
                int[] iArr = new int[JWKParameterNames.RSA_FIRST_PRIME_FACTOR.length()];
                Xr xr = new Xr(JWKParameterNames.RSA_FIRST_PRIME_FACTOR);
                int i2 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    int i3 = (s & s) + (s | s);
                    int i4 = (i3 & s) + (i3 | s);
                    int i5 = i2;
                    while (i5 != 0) {
                        int i6 = i4 ^ i5;
                        i5 = (i4 & i5) << 1;
                        i4 = i6;
                    }
                    iArr[i2] = abstractC0283bUUU.kj(i4 + iBj);
                    int i7 = 1;
                    while (i7 != 0) {
                        int i8 = i2 ^ i7;
                        i7 = (i2 & i7) << 1;
                        i2 = i8;
                    }
                }
                StringBuilder sbAppend2 = sbAppend.append(new String(iArr, 0, i2)).append(this.UU.toString());
                short sUU = (short) (qd.UU() ^ (-15606));
                int[] iArr2 = new int["F".length()];
                Xr xr2 = new Xr("F");
                short s2 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    int iBj2 = abstractC0283bUUU2.bj(iHm2);
                    short s3 = C0495yd.UU[s2 % C0495yd.UU.length];
                    short s4 = sUU;
                    int i9 = sUU;
                    while (i9 != 0) {
                        int i10 = s4 ^ i9;
                        i9 = (s4 & i9) << 1;
                        s4 = i10 == true ? 1 : 0;
                    }
                    int i11 = s4 + s2;
                    int i12 = (s3 | i11) & ((~s3) | (~i11));
                    iArr2[s2] = abstractC0283bUUU2.kj((i12 & iBj2) + (i12 | iBj2));
                    s2 = (s2 & 1) + (s2 | 1);
                }
                return sbAppend2.append(new String(iArr2, 0, s2)).toString();
            default:
                return null;
        }
    }

    @Override // qe.InterfaceC0372lV
    public void LCU(C0431tL c0431tL, long j) throws IOException {
        orz(345438, c0431tL, Long.valueOf(j));
    }

    @Override // qe.InterfaceC0372lV, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        orz(284094, new Object[0]);
    }

    @Override // qe.InterfaceC0372lV, java.io.Flushable
    public void flush() throws IOException {
        orz(315467, new Object[0]);
    }

    @Override // qe.InterfaceC0372lV
    public Object mnz(int i, Object... objArr) {
        return orz(i, objArr);
    }

    @Override // qe.InterfaceC0372lV
    public C0472xV sCU() {
        return (C0472xV) orz(302952, new Object[0]);
    }

    public String toString() {
        return (String) orz(154206, new Object[0]);
    }
}
