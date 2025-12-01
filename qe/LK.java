package qe;

import java.io.ByteArrayInputStream;
import java.io.IOException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class LK extends ByteArrayInputStream {
    private boolean UU;
    private boolean bU;

    public LK(byte[] bArr, boolean z, boolean z2) {
        super(bArr);
        this.bU = false;
        this.UU = false;
        this.UU = z;
        this.bU = z2;
    }

    private int UU(int i) {
        int iKU = kU((short) i) << 16;
        short sKU = kU((short) (i >>> 16));
        int i2 = ((~1714508) & 1110686459) | ((~1110686459) & 1714508);
        int i3 = ((~1110010952) & i2) | ((~i2) & 1110010952);
        int i4 = (sKU + i3) - (sKU | i3);
        return (iKU + i4) - (iKU & i4);
    }

    private long bU(long j) {
        long jUU = UU((int) j);
        int iUU = C0478xe.UU();
        int i = (iUU | 239396583) & ((~iUU) | (~239396583));
        long j2 = jUU << i;
        long jUU2 = UU((int) (j >>> i));
        long j3 = ((~(-5957713454257156378L)) & 5957713454257156377L) | ((~5957713454257156377L) & (-5957713454257156378L));
        return j2 | ((jUU2 + j3) - (jUU2 | j3));
    }

    private short kU(short s) {
        int i = s << 8;
        int i2 = (s >>> 8) & 255;
        return (short) ((i + i2) - (i & i2));
    }

    public static String qU(String str, short s, short s2) {
        int[] iArr = new int[str.length()];
        Xr xr = new Xr(str);
        short s3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i = s3 * s2;
            iArr[s3] = abstractC0283bUUU.kj(iBj - (((~s) & i) | ((~i) & s)));
            int i2 = 1;
            while (i2 != 0) {
                int i3 = s3 ^ i2;
                i2 = (s3 & i2) << 1;
                s3 = i3 == true ? 1 : 0;
            }
        }
        return new String(iArr, 0, s3);
    }

    public short BZ() throws IOException {
        short s = (short) ((read() << 0) | (read() << 8));
        return this.bU ? kU(s) : s;
    }

    public int RZ() throws IOException {
        int i = (read() << 0) | (read() << 8) | (read() << 16);
        int i2 = read() << 24;
        int i3 = (i + i2) - (i & i2);
        return this.bU ? UU(i3) : i3;
    }

    public long mZ() throws IOException {
        int i = (read() << 0) | (read() << 8) | (read() << 16);
        int i2 = read() << 24;
        int i3 = (i + i2) - (i & i2);
        int i4 = read() << 0;
        int i5 = read() << 8;
        int i6 = (i4 + i5) - (i4 & i5);
        int i7 = read() << 16;
        int i8 = (i6 + i7) - (i6 & i7);
        int i9 = read() << 24;
        long j = (i8 + i9) - (i8 & i9);
        int iUU = ZK.UU();
        int i10 = (48531996 | 1620411089) & ((~48531996) | (~1620411089));
        long j2 = (-1) - (((-1) - (j << (((~i10) & iUU) | ((~iUU) & i10)))) & ((-1) - ((-1) - (((-1) - i3) | ((-1) - (638186823486985202L ^ 638186820189367309L))))));
        return this.bU ? bU(j2) : j2;
    }

    public boolean qZ() {
        return this.UU;
    }

    public byte uZ() throws IOException {
        return (byte) read();
    }

    public long yZ() throws IOException {
        if (this.UU) {
            return mZ();
        }
        long jRZ = RZ();
        long jKU = Bf.kU();
        long j = 4464942122977123161L ^ (-3068145433451037079L);
        long j2 = ((~j) & jKU) | ((~jKU) & j);
        return (jRZ + j2) - (jRZ | j2);
    }
}
