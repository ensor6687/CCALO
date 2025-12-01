package qe;

/* renamed from: qe.gq, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class C0319gq implements InterfaceC0242Nx {
    public long UU;

    C0319gq() {
    }

    public static String KU(byte[] bArr) {
        int iUU = Xe.UU();
        int i = (710446844 | (-872323955)) & ((~710446844) | (~(-872323955)));
        char[] cArr = new char[((~i) & iUU) | ((~iUU) & i)];
        // fill-array-data instruction
        cArr[0] = '0';
        cArr[1] = '1';
        cArr[2] = '2';
        cArr[3] = '3';
        cArr[4] = '4';
        cArr[5] = '5';
        cArr[6] = '6';
        cArr[7] = '7';
        cArr[8] = '8';
        cArr[9] = '9';
        cArr[10] = 'a';
        cArr[11] = 'b';
        cArr[12] = 'c';
        cArr[13] = 'd';
        cArr[14] = 'e';
        cArr[15] = 'f';
        char[] cArr2 = new char[bArr.length * 2];
        for (int i2 = 0; i2 < bArr.length; i2 = (i2 & 1) + (i2 | 1)) {
            int i3 = bArr[i2] & 255;
            cArr2[i2 * 2] = cArr[i3 >>> 4];
            int i4 = i2 * 2;
            cArr2[(i4 & 1) + (i4 | 1)] = cArr[(i3 + 15) - (i3 | 15)];
        }
        return new String(cArr2);
    }

    private Object LRz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 414:
                long jMax = Math.max(this.UU + 1, 1L);
                this.UU = jMax;
                return (byte[]) C0293cx.vBz(468656, String.valueOf(jMax));
            default:
                return null;
        }
    }

    @Override // qe.InterfaceC0242Nx
    public Object mnz(int i, Object... objArr) {
        return LRz(i, objArr);
    }
}
