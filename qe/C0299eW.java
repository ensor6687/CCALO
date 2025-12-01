package qe;

/* renamed from: qe.eW, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public /* synthetic */ class C0299eW {
    public static int UU = 0;

    public static int KU(int i, int i2, int i3) {
        int i4 = (-1) - (((-1) - i) | ((-1) - i2));
        int i5 = ~i;
        return (-1) - (((-1) - i4) & ((-1) - ((i5 + i3) - (i5 | i3))));
    }

    public static Object RRz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 3:
                C0409qP c0409qP = (C0409qP) objArr[0];
                byte[] bArr = (byte[]) objArr[1];
                int length = bArr.length;
                if (bArr == null) {
                    throw new NullPointerException(C0470xS.kU("\u0018%%,\u001e(/[yz^.6./", (short) (Xe.UU() ^ (-20803))));
                }
                C0269Yv.nBz(149353, Long.valueOf(bArr.length), Long.valueOf(0), Long.valueOf(length));
                return new C0311gH(c0409qP, length, bArr, 0);
            default:
                return null;
        }
    }
}
