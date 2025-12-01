package qe;

import java.io.IOException;
import java.nio.charset.Charset;
import okio.ByteString;

/* renamed from: qe.zS, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0509zS implements InterfaceC0353jw {
    public boolean UU;
    public final OV bU;
    public final C0431tL kU;

    public C0509zS(OV ov) {
        this(ov, new C0431tL());
    }

    public C0509zS(OV ov, C0431tL c0431tL) {
        if (ov != null) {
            this.kU = c0431tL;
            this.bU = ov;
            return;
        }
        int iUU = Xe.UU();
        short s = (short) ((iUU | (-8881)) & ((~iUU) | (~(-8881))));
        int[] iArr = new int["9495%&_{z\\*0&%".length()];
        Xr xr = new Xr("9495%&_{z\\*0&%");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s2 = s;
            int i2 = s;
            while (i2 != 0) {
                int i3 = s2 ^ i2;
                i2 = (s2 & i2) << 1;
                s2 = i3 == true ? 1 : 0;
            }
            int i4 = (s2 & i) + (s2 | i);
            while (iBj != 0) {
                int i5 = i4 ^ iBj;
                iBj = (i4 & iBj) << 1;
                i4 = i5;
            }
            iArr[i] = abstractC0283bUUU.kj(i4);
            i++;
        }
        throw new IllegalArgumentException(new String(iArr, 0, i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x015f  */
    /* JADX WARN: Type inference failed for: r0v273, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.Object dxz(int r16, java.lang.Object... r17) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 3072
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qe.C0509zS.dxz(int, java.lang.Object[]):java.lang.Object");
    }

    @Override // qe.InterfaceC0353jw
    public int BcU() throws IOException {
        return ((Integer) dxz(41488, new Object[0])).intValue();
    }

    @Override // qe.InterfaceC0353jw
    public long BvU(ByteString byteString) throws IOException {
        return ((Long) dxz(123889, byteString)).longValue();
    }

    @Override // qe.InterfaceC0353jw
    public byte[] DcU(long j) throws IOException {
        return (byte[]) dxz(340262, Long.valueOf(j));
    }

    @Override // qe.InterfaceC0353jw
    public String FcU(long j) throws IOException {
        return (String) dxz(26119, Long.valueOf(j));
    }

    @Override // qe.InterfaceC0353jw
    public long FvU(ByteString byteString, long j) throws IOException {
        return ((Long) dxz(293920, byteString, Long.valueOf(j))).longValue();
    }

    @Override // qe.InterfaceC0353jw
    public String GcU() throws IOException {
        return (String) dxz(5522, new Object[0]);
    }

    @Override // qe.InterfaceC0353jw
    public long GvU(ByteString byteString, long j) throws IOException {
        return ((Long) dxz(417525, byteString, Long.valueOf(j))).longValue();
    }

    @Override // qe.InterfaceC0353jw
    public long LcU(InterfaceC0372lV interfaceC0372lV) throws IOException {
        return ((Long) dxz(185789, interfaceC0372lV)).longValue();
    }

    @Override // qe.InterfaceC0353jw
    public void OcU(C0431tL c0431tL, long j) throws IOException {
        dxz(324849, c0431tL, Long.valueOf(j));
    }

    @Override // qe.InterfaceC0353jw
    public String RcU(long j, Charset charset) throws IOException {
        return (String) dxz(185810, Long.valueOf(j), charset);
    }

    @Override // qe.InterfaceC0353jw
    public long RvU(byte b) throws IOException {
        return ((Long) dxz(304261, Byte.valueOf(b))).longValue();
    }

    @Override // qe.InterfaceC0353jw
    public byte[] ScU() throws IOException {
        return (byte[]) dxz(93113, new Object[0]);
    }

    @Override // qe.InterfaceC0353jw
    public int TcU() throws IOException {
        return ((Integer) dxz(160067, new Object[0])).intValue();
    }

    @Override // qe.InterfaceC0353jw
    public boolean VvU() throws IOException {
        return ((Boolean) dxz(448474, new Object[0])).booleanValue();
    }

    @Override // qe.InterfaceC0353jw
    public long acU() throws IOException {
        return ((Long) dxz(129221, new Object[0])).longValue();
    }

    @Override // qe.OV, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        dxz(170794, new Object[0]);
    }

    @Override // qe.InterfaceC0353jw
    public ByteString hcU() throws IOException {
        return (ByteString) dxz(162193, new Object[0]);
    }

    @Override // qe.InterfaceC0353jw
    public void icU(long j) throws IOException {
        dxz(126165, Long.valueOf(j));
    }

    @Override // qe.InterfaceC0353jw
    public long lcU() throws IOException {
        return ((Long) dxz(121357, new Object[0])).longValue();
    }

    @Override // qe.InterfaceC0353jw
    public String mcU() throws IOException {
        return (String) dxz(471607, new Object[0]);
    }

    @Override // qe.InterfaceC0353jw, qe.OV
    public Object mnz(int i, Object... objArr) {
        return dxz(i, objArr);
    }

    @Override // qe.InterfaceC0353jw
    public long mvU(ByteString byteString) throws IOException {
        return ((Long) dxz(214147, byteString)).longValue();
    }

    @Override // qe.InterfaceC0353jw
    public String qcU() throws IOException {
        return (String) dxz(493212, new Object[0]);
    }

    @Override // qe.InterfaceC0353jw
    public void rCU(long j) throws IOException {
        dxz(297522, Long.valueOf(j));
    }

    @Override // qe.InterfaceC0353jw
    public int read(byte[] bArr) throws IOException {
        return ((Integer) dxz(117285, bArr)).intValue();
    }

    @Override // qe.InterfaceC0353jw
    public int read(byte[] bArr, int i, int i2) throws IOException {
        return ((Integer) dxz(369636, bArr, Integer.valueOf(i), Integer.valueOf(i2))).intValue();
    }

    @Override // qe.InterfaceC0353jw
    public byte readByte() throws IOException {
        return ((Byte) dxz(163644, new Object[0])).byteValue();
    }

    @Override // qe.InterfaceC0353jw
    public void readFully(byte[] bArr) throws IOException {
        dxz(282099, bArr);
    }

    @Override // qe.InterfaceC0353jw
    public int readInt() throws IOException {
        return ((Integer) dxz(107001, new Object[0])).intValue();
    }

    @Override // qe.InterfaceC0353jw
    public long readLong() throws IOException {
        return ((Long) dxz(163656, new Object[0])).longValue();
    }

    @Override // qe.InterfaceC0353jw
    public short readShort() throws IOException {
        return ((Short) dxz(467513, new Object[0])).shortValue();
    }

    @Override // qe.OV
    public C0472xV sCU() {
        return (C0472xV) dxz(210252, new Object[0]);
    }

    @Override // qe.InterfaceC0353jw
    public boolean tcU(long j) throws IOException {
        return ((Boolean) dxz(463149, Long.valueOf(j))).booleanValue();
    }

    public String toString() {
        return (String) dxz(463206, new Object[0]);
    }

    @Override // qe.InterfaceC0353jw
    public short ucU() throws IOException {
        return ((Short) dxz(82164, new Object[0])).shortValue();
    }

    @Override // qe.OV
    public long wcU(C0431tL c0431tL, long j) throws IOException {
        return ((Long) dxz(41088, c0431tL, Long.valueOf(j))).longValue();
    }

    @Override // qe.InterfaceC0353jw
    public long xcU() throws IOException {
        return ((Long) dxz(272888, new Object[0])).longValue();
    }

    @Override // qe.InterfaceC0353jw
    public String ycU(Charset charset) throws IOException {
        return (String) dxz(41142, charset);
    }

    @Override // qe.InterfaceC0353jw
    public long yvU(byte b, long j) throws IOException {
        return ((Long) dxz(267745, Byte.valueOf(b), Long.valueOf(j))).longValue();
    }

    @Override // qe.InterfaceC0353jw
    public ByteString zcU(long j) throws IOException {
        return (ByteString) dxz(494396, Long.valueOf(j));
    }
}
