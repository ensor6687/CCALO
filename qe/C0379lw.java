package qe;

import java.nio.ByteBuffer;

/* renamed from: qe.lw, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0379lw extends AbstractC0237Lv {
    public final ZP bU;
    public final InterfaceC0353jw kU;

    public C0379lw(ZP zp, InterfaceC0353jw interfaceC0353jw) {
        this.bU = zp;
        this.kU = interfaceC0353jw;
    }

    public static int UU(ByteBuffer byteBuffer) {
        JL.VU(byteBuffer);
        int iCapacity = byteBuffer.capacity();
        int i = 1026874969 ^ (-1026874970);
        if (iCapacity < ((1475240246 | 1475240224) & ((~1475240246) | (~1475240224)))) {
            return i;
        }
        int iUU = qd.UU();
        int iMin = Math.min(iCapacity - 22, ((~609624066) & iUU) | ((~iUU) & 609624066));
        int i2 = iCapacity - 22;
        for (int i3 = 0; i3 <= iMin; i3++) {
            int i4 = i2 - i3;
            if (byteBuffer.getInt(i4) == ((195826095 | 229202687) & ((~195826095) | (~229202687))) && GH.bU(byteBuffer, (i4 & 20) + (20 | i4)) == i3) {
                return i4;
            }
        }
        return i;
    }

    private Object dVz(int i, Object... objArr) {
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 3:
                return Long.valueOf(((Long) BN.Phz(391403, this.bU)).longValue());
            case 4:
                ZP zp = this.bU;
                int iUU2 = C0333iU.UU();
                short s = (short) ((iUU2 | 11649) & ((~iUU2) | (~11649)));
                int iUU3 = C0333iU.UU();
                String str = (String) zp.mnz(365651, C0290cX.uU("1\\Z_OW\\\u0014:^TH", s, (short) ((iUU3 | 17991) & ((~iUU3) | (~17991)))));
                if (str != null) {
                    return (C0409qP) C0409qP.gVz(355355, str);
                }
                return null;
            case 5:
                return this.kU;
            default:
                return super.mnz(iUU, objArr);
        }
    }

    @Override // qe.AbstractC0237Lv
    public Object mnz(int i, Object... objArr) {
        return dVz(i, objArr);
    }
}
