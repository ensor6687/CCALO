package okio;

import java.io.IOException;
import java.io.OutputStream;
import qe.AbstractC0283bU;
import qe.C0431tL;
import qe.C0478xe;
import qe.C0495yd;
import qe.C0511zV;
import qe.XV;
import qe.Xr;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class SegmentedByteString extends ByteString {
    public final transient int[] directory;
    public final transient byte[][] segments;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v38, types: [int] */
    public SegmentedByteString(C0431tL c0431tL, int i) {
        super(null);
        XV.XGz(108154, Long.valueOf(c0431tL.UU), 0L, Long.valueOf(i));
        C0511zV c0511zV = c0431tL.bU;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            if (c0511zV.UU == c0511zV.bU) {
                int iUU = C0478xe.UU();
                short s = (short) (((~(-13636)) & iUU) | ((~iUU) & (-13636)));
                int iUU2 = C0478xe.UU();
                short s2 = (short) ((iUU2 | (-9335)) & ((~iUU2) | (~(-9335))));
                int[] iArr = new int["JoQZq^\u0001r'\u001ap\u0001#G\b>".length()];
                Xr xr = new Xr("JoQZq^\u0001r'\u001ap\u0001#G\b>");
                short s3 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    int i5 = C0495yd.UU[s3 % C0495yd.UU.length] ^ (((s & s) + (s | s)) + (s3 * s2));
                    iArr[s3] = abstractC0283bUUU.kj((i5 & iBj) + (i5 | iBj));
                    s3 = (s3 & 1) + (s3 | 1);
                }
                throw new AssertionError(new String(iArr, 0, s3));
            }
            int i6 = c0511zV.UU - c0511zV.bU;
            i3 = (i3 & i6) + (i3 | i6);
            int i7 = 1;
            while (i7 != 0) {
                int i8 = i4 ^ i7;
                i7 = (i4 & i7) << 1;
                i4 = i8;
            }
            c0511zV = c0511zV.kU;
        }
        this.segments = new byte[i4][];
        this.directory = new int[i4 * 2];
        C0511zV c0511zV2 = c0431tL.bU;
        int i9 = 0;
        while (i2 < i) {
            this.segments[i9] = c0511zV2.vU;
            int i10 = c0511zV2.UU - c0511zV2.bU;
            i2 = (i2 & i10) + (i2 | i10);
            int[] iArr2 = this.directory;
            iArr2[i9] = i2;
            int length = this.segments.length;
            int i11 = i9;
            while (i11 != 0) {
                int i12 = length ^ i11;
                i11 = (length & i11) << 1;
                length = i12;
            }
            iArr2[length] = c0511zV2.bU;
            c0511zV2.PU = true;
            i9 = (i9 & 1) + (i9 | 1);
            c0511zV2 = c0511zV2.kU;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0091  */
    /* JADX WARN: Type inference failed for: r0v145, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.Object Qhz(int r14, java.lang.Object... r15) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1114
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.SegmentedByteString.Qhz(int, java.lang.Object[]):java.lang.Object");
    }

    private int segment(int i) {
        return ((Integer) Qhz(504732, Integer.valueOf(i))).intValue();
    }

    private ByteString toByteString() {
        return (ByteString) Qhz(66983, new Object[0]);
    }

    private Object writeReplace() {
        return Qhz(133934, new Object[0]);
    }

    @Override // okio.ByteString
    public String base64() {
        return (String) Qhz(267801, new Object[0]);
    }

    @Override // okio.ByteString
    public String base64Url() {
        return (String) Qhz(453202, new Object[0]);
    }

    @Override // okio.ByteString
    public boolean equals(Object obj) {
        return ((Boolean) Qhz(397773, obj)).booleanValue();
    }

    @Override // okio.ByteString
    public byte getByte(int i) {
        return ((Byte) Qhz(46354, Integer.valueOf(i))).byteValue();
    }

    @Override // okio.ByteString
    public int hashCode() {
        return ((Integer) Qhz(105536, new Object[0])).intValue();
    }

    @Override // okio.ByteString
    public String hex() {
        return (String) Qhz(339905, new Object[0]);
    }

    @Override // okio.ByteString
    public ByteString md5() {
        return (ByteString) Qhz(267806, new Object[0]);
    }

    @Override // okio.ByteString
    public Object mnz(int i, Object... objArr) {
        return Qhz(i, objArr);
    }

    @Override // okio.ByteString
    public boolean rangeEquals(int i, ByteString byteString, int i2, int i3) {
        return ((Boolean) Qhz(61807, Integer.valueOf(i), byteString, Integer.valueOf(i2), Integer.valueOf(i3))).booleanValue();
    }

    @Override // okio.ByteString
    public boolean rangeEquals(int i, byte[] bArr, int i2, int i3) {
        return ((Boolean) Qhz(175108, Integer.valueOf(i), bArr, Integer.valueOf(i2), Integer.valueOf(i3))).booleanValue();
    }

    @Override // okio.ByteString
    public ByteString sha256() {
        return (ByteString) Qhz(20609, new Object[0]);
    }

    @Override // okio.ByteString
    public int size() {
        return ((Integer) Qhz(257510, new Object[0])).intValue();
    }

    @Override // okio.ByteString
    public ByteString substring(int i) {
        return (ByteString) Qhz(453211, Integer.valueOf(i));
    }

    @Override // okio.ByteString
    public ByteString substring(int i, int i2) {
        return (ByteString) Qhz(432612, Integer.valueOf(i), Integer.valueOf(i2));
    }

    @Override // okio.ByteString
    public ByteString toAsciiLowercase() {
        return (ByteString) Qhz(463513, new Object[0]);
    }

    @Override // okio.ByteString
    public ByteString toAsciiUppercase() {
        return (ByteString) Qhz(149364, new Object[0]);
    }

    @Override // okio.ByteString
    public byte[] toByteArray() {
        return (byte[]) Qhz(15, new Object[0]);
    }

    @Override // okio.ByteString
    public String toString() {
        return (String) Qhz(221156, new Object[0]);
    }

    @Override // okio.ByteString
    public String utf8() {
        return (String) Qhz(97866, new Object[0]);
    }

    @Override // okio.ByteString
    public void write(OutputStream outputStream) throws IOException {
        Qhz(159667, outputStream);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // okio.ByteString
    public void write(C0431tL c0431tL) throws IOException {
        Qhz(61818, c0431tL);
    }
}
