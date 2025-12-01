package qe;

import java.nio.ByteBuffer;
import java.util.List;

/* renamed from: qe.qV, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class C0410qV implements InterfaceC0411qW {
    C0410qV() {
    }

    public static ByteBuffer PU(ByteBuffer byteBuffer, int i, int i2) {
        if (i < 0) {
            StringBuilder sb = new StringBuilder();
            int iUU = Xe.UU();
            int i3 = ((~430340203) & iUU) | ((~iUU) & 430340203);
            int i4 = ((~1363655154) & 1948265963) | ((~1948265963) & 1363655154);
            throw new IllegalArgumentException(sb.append(ServiceConnectionC0361kT.XU("LN<NQ\u0018~", (short) (KK.UU() ^ i3), (short) (KK.UU() ^ (((~(-627562276)) & i4) | ((~i4) & (-627562276)))))).append(i).toString());
        }
        if (i2 >= i) {
            int iCapacity = byteBuffer.capacity();
            if (i2 > byteBuffer.capacity()) {
                StringBuilder sb2 = new StringBuilder();
                int iUU2 = qd.UU();
                int i5 = ((~609648683) & iUU2) | ((~iUU2) & 609648683);
                int iUU3 = C0333iU.UU();
                StringBuilder sbAppend = sb2.append(QS.PU("AI>x\u0016v96D45:DH\bl", (short) ((iUU3 | i5) & ((~iUU3) | (~i5))))).append(i2);
                int i6 = ((~(-1685072576)) & 1685081466) | ((~1685081466) & (-1685072576));
                int iUU4 = KK.UU();
                throw new IllegalArgumentException(sbAppend.append(Lq.xU("\u0011aq", (short) ((iUU4 | i6) & ((~iUU4) | (~i6))))).append(iCapacity).toString());
            }
            int iLimit = byteBuffer.limit();
            int iPosition = byteBuffer.position();
            try {
                byteBuffer.position(0);
                byteBuffer.limit(i2);
                byteBuffer.position(i);
                ByteBuffer byteBufferSlice = byteBuffer.slice();
                byteBufferSlice.order(byteBuffer.order());
                return byteBufferSlice;
            } finally {
                byteBuffer.position(0);
                byteBuffer.limit(iLimit);
                byteBuffer.position(iPosition);
            }
        }
        StringBuilder sb3 = new StringBuilder();
        int i7 = 1277748304 ^ 2126253113;
        int i8 = ((~(-848594240)) & i7) | ((~i7) & (-848594240));
        int i9 = ((~(-1098254385)) & 1098268300) | ((~1098268300) & (-1098254385));
        short sUU = (short) (Bf.UU() ^ i8);
        int iUU5 = Bf.UU();
        short s = (short) (((~i9) & iUU5) | ((~iUU5) & i9));
        int[] iArr = new int["]IX6@\u0013b^E;(iO".length()];
        Xr xr = new Xr("]IX6@\u0013b^E;(iO");
        int i10 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s2 = C0495yd.UU[i10 % C0495yd.UU.length];
            int i11 = i10 * s;
            int i12 = sUU;
            while (i12 != 0) {
                int i13 = i11 ^ i12;
                i12 = (i11 & i12) << 1;
                i11 = i13;
            }
            iArr[i10] = abstractC0283bUUU.kj(iBj - (((~i11) & s2) | ((~s2) & i11)));
            i10++;
        }
        StringBuilder sbAppend2 = sb3.append(new String(iArr, 0, i10)).append(i2);
        int iUU6 = GZ.UU();
        int i14 = 1592385461 ^ 1932436343;
        int i15 = (iUU6 | i14) & ((~iUU6) | (~i14));
        int iUU7 = ZK.UU();
        short s3 = (short) (((~i15) & iUU7) | ((~iUU7) & i15));
        int[] iArr2 = new int["A^C".length()];
        Xr xr2 = new Xr("A^C");
        int i16 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            short s4 = s3;
            int i17 = i16;
            while (i17 != 0) {
                int i18 = s4 ^ i17;
                i17 = (s4 & i17) << 1;
                s4 = i18 == true ? 1 : 0;
            }
            iArr2[i16] = abstractC0283bUUU2.kj(iBj2 - s4);
            i16 = (i16 & 1) + (i16 | 1);
        }
        throw new IllegalArgumentException(sbAppend2.append(new String(iArr2, 0, i16)).append(i).toString());
    }

    private Object crz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 364:
                break;
            case 2887:
                break;
        }
        return null;
    }

    public static Object hrz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 3:
                int iUU = qd.UU();
                short s = (short) (((~(-23508)) & iUU) | ((~iUU) & (-23508)));
                int iUU2 = qd.UU();
                return new zq(TL.JU("\u0006_T", s, (short) ((iUU2 | (-8621)) & ((~iUU2) | (~(-8621))))));
            default:
                return null;
        }
    }

    @Override // qe.InterfaceC0411qW
    public void ECU(C0508zP c0508zP, List<GW> list) {
        crz(263014, c0508zP, list);
    }

    @Override // qe.InterfaceC0411qW
    public List<GW> jvU(C0508zP c0508zP) {
        return (List) crz(111037, c0508zP);
    }

    @Override // qe.InterfaceC0411qW
    public Object mnz(int i, Object... objArr) {
        return crz(i, objArr);
    }
}
