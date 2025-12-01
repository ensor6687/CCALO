package okio;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.security.NoSuchAlgorithmException;
import qe.AbstractC0283bU;
import qe.Bf;
import qe.C0333iU;
import qe.C0431tL;
import qe.C0470xS;
import qe.C0478xe;
import qe.C0495yd;
import qe.GZ;
import qe.LK;
import qe.LX;
import qe.QS;
import qe.ServiceConnectionC0361kT;
import qe.Tg;
import qe.XV;
import qe.XW;
import qe.Xe;
import qe.Xr;
import qe.ZK;
import qe.qd;
import qe.uq;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class ByteString implements Serializable, Comparable<ByteString> {
    private static final long serialVersionUID = 1;
    public final byte[] data;
    public transient int hashCode;
    public transient String utf8;
    public static final char[] HEX_DIGITS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final ByteString EMPTY = of(new byte[0]);

    public ByteString(byte[] bArr) {
        this.data = bArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ca  */
    /* JADX WARN: Type inference failed for: r0v92, types: [int] */
    /* JADX WARN: Type inference failed for: r6v10, types: [qe.tL] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.Object Zhz(int r14, java.lang.Object... r15) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.security.NoSuchAlgorithmException, java.io.IOException, java.lang.IllegalArgumentException, java.lang.CloneNotSupportedException {
        /*
            Method dump skipped, instructions count: 1654
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.ByteString.Zhz(int, java.lang.Object[]):java.lang.Object");
    }

    public static ByteString decodeBase64(String str) {
        return (ByteString) qhz(448071, str);
    }

    public static ByteString decodeHex(String str) {
        return (ByteString) qhz(293572, str);
    }

    private static int decodeHexDigit(char c) throws IOException, CloneNotSupportedException {
        return ((Integer) qhz(262673, Character.valueOf(c))).intValue();
    }

    private ByteString digest(String str) throws IllegalAccessException, NoSuchFieldException, NoSuchAlgorithmException, IOException, IllegalArgumentException, CloneNotSupportedException {
        return (ByteString) Zhz(252374, str);
    }

    public static ByteString encodeUtf8(String str) {
        return (ByteString) qhz(216325, str);
    }

    public static ByteString of(byte... bArr) throws IOException, CloneNotSupportedException {
        return (ByteString) qhz(46376, bArr);
    }

    public static ByteString of(byte[] bArr, int i, int i2) {
        return (ByteString) qhz(25777, bArr, Integer.valueOf(i), Integer.valueOf(i2));
    }

    public static Object qhz(int i, Object... objArr) throws IOException, CloneNotSupportedException {
        int i2;
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 21:
                String str = (String) objArr[0];
                if (str != null) {
                    byte[] bArrGU = Tg.gU(str);
                    if (bArrGU != null) {
                        return new ByteString(bArrGU);
                    }
                    return null;
                }
                int iUU = qd.UU();
                short s = (short) (((~(-9760)) & iUU) | ((~iUU) & (-9760)));
                int iUU2 = qd.UU();
                throw new IllegalArgumentException(XW.jU("\u0010]\t\b+^^2t\u007f2]\r[", s, (short) ((iUU2 | (-2188)) & ((~iUU2) | (~(-2188))))));
            case 22:
                String str2 = (String) objArr[0];
                if (str2 == null) {
                    int iUU3 = ZK.UU();
                    short s2 = (short) (((~28955) & iUU3) | ((~iUU3) & 28955));
                    int iUU4 = ZK.UU();
                    throw new IllegalArgumentException(LK.qU("Tjv+A^*u\u0006\u001a\u0013", s2, (short) ((iUU4 | 30446) & ((~iUU4) | (~30446)))));
                }
                if (str2.length() % 2 != 0) {
                    throw new IllegalArgumentException(uq.vU("4LBTSGDT<:t<@RxKc`VZZ,\u0011", (short) (Xe.UU() ^ (-3126))) + str2);
                }
                int length = str2.length() / 2;
                byte[] bArr = new byte[length];
                for (int i3 = 0; i3 < length; i3 = (i3 & 1) + (i3 | 1)) {
                    int i4 = i3 * 2;
                    int iDecodeHexDigit = decodeHexDigit(str2.charAt(i4)) << 4;
                    int iDecodeHexDigit2 = decodeHexDigit(str2.charAt((i4 & 1) + (i4 | 1)));
                    while (iDecodeHexDigit2 != 0) {
                        int i5 = iDecodeHexDigit ^ iDecodeHexDigit2;
                        iDecodeHexDigit2 = (iDecodeHexDigit & iDecodeHexDigit2) << 1;
                        iDecodeHexDigit = i5;
                    }
                    bArr[i3] = (byte) iDecodeHexDigit;
                }
                return of(bArr);
            case 23:
                char cCharValue = ((Character) objArr[0]).charValue();
                if (cCharValue >= '0' && cCharValue <= '9') {
                    i2 = cCharValue - '0';
                } else if (cCharValue >= 'a' && cCharValue <= 'f') {
                    int i6 = -87;
                    i2 = cCharValue;
                    while (i6 != 0) {
                        int i7 = i2 ^ i6;
                        i6 = (i2 & i6) << 1;
                        i2 = i7;
                    }
                } else {
                    if (cCharValue < 'A' || cCharValue > 'F') {
                        int iUU5 = GZ.UU();
                        short s3 = (short) ((iUU5 | 9964) & ((~iUU5) | (~9964)));
                        short sUU = (short) (GZ.UU() ^ 13226);
                        int[] iArr = new int["m\b\u007f\u0014\r\u0003\u0002\u0014\u0006\u0006B\f\n\u001eF\f\u0012\u0011\u0014 fM".length()];
                        Xr xr = new Xr("m\b\u007f\u0014\r\u0003\u0002\u0014\u0006\u0006B\f\n\u001eF\f\u0012\u0011\u0014 fM");
                        int i8 = 0;
                        while (xr.zm()) {
                            int iHm = xr.hm();
                            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                            iArr[i8] = abstractC0283bUUU.kj((abstractC0283bUUU.bj(iHm) - ((s3 & i8) + (s3 | i8))) - sUU);
                            i8++;
                        }
                        throw new IllegalArgumentException(new String(iArr, 0, i8) + cCharValue);
                    }
                    i2 = (cCharValue & 65481) + (cCharValue | 65481);
                }
                return Integer.valueOf(i2);
            case 24:
            default:
                return null;
            case 25:
                String str3 = (String) objArr[0];
                if (str3 == null) {
                    throw new IllegalArgumentException(QS.PU("W\u0003\u001f\u001e\u007fMSIH", (short) (C0333iU.UU() ^ 11339)));
                }
                ByteString byteString = new ByteString(str3.getBytes(XV.UU));
                byteString.utf8 = str3;
                return byteString;
            case 26:
                byte[] bArr2 = (byte[]) objArr[0];
                if (bArr2 != null) {
                    return new ByteString((byte[]) bArr2.clone());
                }
                int iUU6 = qd.UU();
                short s4 = (short) (((~(-8842)) & iUU6) | ((~iUU6) & (-8842)));
                int[] iArr2 = new int["D\u000fe8\tKm\u0002\u0004l;_".length()];
                Xr xr2 = new Xr("D\u000fe8\tKm\u0002\u0004l;_");
                short s5 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    int iBj = abstractC0283bUUU2.bj(iHm2);
                    short s6 = C0495yd.UU[s5 % C0495yd.UU.length];
                    short s7 = s4;
                    int i9 = s4;
                    while (i9 != 0) {
                        int i10 = s7 ^ i9;
                        i9 = (s7 & i9) << 1;
                        s7 = i10 == true ? 1 : 0;
                    }
                    int i11 = (s7 & s5) + (s7 | s5);
                    int i12 = (s6 | i11) & ((~s6) | (~i11));
                    iArr2[s5] = abstractC0283bUUU2.kj((i12 & iBj) + (i12 | iBj));
                    int i13 = 1;
                    while (i13 != 0) {
                        int i14 = s5 ^ i13;
                        i13 = (s5 & i13) << 1;
                        s5 = i14 == true ? 1 : 0;
                    }
                }
                throw new IllegalArgumentException(new String(iArr2, 0, s5));
            case 27:
                byte[] bArr3 = (byte[]) objArr[0];
                int iIntValue = ((Integer) objArr[1]).intValue();
                int iIntValue2 = ((Integer) objArr[2]).intValue();
                if (bArr3 != null) {
                    XV.XGz(108154, Long.valueOf(bArr3.length), Long.valueOf(iIntValue), Long.valueOf(iIntValue2));
                    byte[] bArr4 = new byte[iIntValue2];
                    System.arraycopy(bArr3, iIntValue, bArr4, 0, iIntValue2);
                    return new ByteString(bArr4);
                }
                int iUU7 = GZ.UU();
                short s8 = (short) (((~16203) & iUU7) | ((~iUU7) & 16203));
                int iUU8 = GZ.UU();
                throw new IllegalArgumentException(LX.pU("P4\u001d\b5q\u0019p}\"I~", s8, (short) ((iUU8 | 19720) & ((~iUU8) | (~19720)))));
            case 28:
                InputStream inputStream = (InputStream) objArr[0];
                int iIntValue3 = ((Integer) objArr[1]).intValue();
                if (inputStream == null) {
                    int iUU9 = Bf.UU();
                    throw new IllegalArgumentException(ServiceConnectionC0361kT.XU("06h\u0007\bk;C;<", (short) ((iUU9 | (-23794)) & ((~iUU9) | (~(-23794)))), (short) (Bf.UU() ^ (-8536))));
                }
                if (iIntValue3 < 0) {
                    int iUU10 = C0478xe.UU();
                    throw new IllegalArgumentException(C0470xS.UU("t\r\tzY\u0007\u000e\b\u000f;X=NY@", (short) (((~(-8998)) & iUU10) | ((~iUU10) & (-8998)))) + iIntValue3);
                }
                byte[] bArr5 = new byte[iIntValue3];
                int i15 = 0;
                while (i15 < iIntValue3) {
                    int i16 = inputStream.read(bArr5, i15, iIntValue3 - i15);
                    if (i16 == -1) {
                        throw new EOFException();
                    }
                    while (i16 != 0) {
                        int i17 = i15 ^ i16;
                        i16 = (i15 & i16) << 1;
                        i15 = i17;
                    }
                }
                return new ByteString(bArr5);
        }
    }

    public static ByteString read(InputStream inputStream, int i) throws IOException {
        return (ByteString) qhz(61828, inputStream, Integer.valueOf(i));
    }

    private void readObject(ObjectInputStream objectInputStream) throws IllegalAccessException, NoSuchFieldException, NoSuchAlgorithmException, IOException, IllegalArgumentException, CloneNotSupportedException {
        Zhz(36079, objectInputStream);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IllegalAccessException, NoSuchFieldException, NoSuchAlgorithmException, IOException, IllegalArgumentException, CloneNotSupportedException {
        Zhz(103030, objectOutputStream);
    }

    public String base64() {
        return (String) Zhz(375951, new Object[0]);
    }

    public String base64Url() {
        return (String) Zhz(87552, new Object[0]);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(ByteString byteString) {
        return ((Integer) Zhz(438618, byteString)).intValue();
    }

    /* renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(ByteString byteString) {
        return ((Integer) Zhz(3, byteString)).intValue();
    }

    public boolean equals(Object obj) {
        return ((Boolean) Zhz(325673, obj)).booleanValue();
    }

    public byte getByte(int i) throws IllegalAccessException, NoSuchFieldException, NoSuchAlgorithmException, IOException, IllegalArgumentException, CloneNotSupportedException {
        return ((Byte) Zhz(242054, Integer.valueOf(i))).byteValue();
    }

    public int hashCode() throws IllegalAccessException, NoSuchFieldException, NoSuchAlgorithmException, IOException, IllegalArgumentException, CloneNotSupportedException {
        return ((Integer) Zhz(105536, new Object[0])).intValue();
    }

    public String hex() {
        return (String) Zhz(463505, new Object[0]);
    }

    public ByteString md5() {
        return (ByteString) Zhz(128756, new Object[0]);
    }

    public Object mnz(int i, Object... objArr) {
        return Zhz(i, objArr);
    }

    public boolean rangeEquals(int i, ByteString byteString, int i2, int i3) {
        return ((Boolean) Zhz(272957, Integer.valueOf(i), byteString, Integer.valueOf(i2), Integer.valueOf(i3))).booleanValue();
    }

    public boolean rangeEquals(int i, byte[] bArr, int i2, int i3) {
        return ((Boolean) Zhz(381108, Integer.valueOf(i), bArr, Integer.valueOf(i2), Integer.valueOf(i3))).booleanValue();
    }

    public ByteString sha256() {
        return (ByteString) Zhz(61809, new Object[0]);
    }

    public int size() {
        return ((Integer) Zhz(10, new Object[0])).intValue();
    }

    public ByteString substring(int i) {
        return (ByteString) Zhz(139061, Integer.valueOf(i));
    }

    public ByteString substring(int i, int i2) throws IllegalAccessException, NoSuchFieldException, NoSuchAlgorithmException, IOException, IllegalArgumentException, CloneNotSupportedException {
        return (ByteString) Zhz(144212, Integer.valueOf(i), Integer.valueOf(i2));
    }

    public ByteString toAsciiLowercase() {
        return (ByteString) Zhz(185413, new Object[0]);
    }

    public ByteString toAsciiUppercase() {
        return (ByteString) Zhz(381114, new Object[0]);
    }

    public byte[] toByteArray() {
        return (byte[]) Zhz(267815, new Object[0]);
    }

    public String toString() {
        return (String) Zhz(282956, new Object[0]);
    }

    public String utf8() {
        return (String) Zhz(319316, new Object[0]);
    }

    public void write(OutputStream outputStream) throws IllegalAccessException, NoSuchFieldException, NoSuchAlgorithmException, IOException, IllegalArgumentException, CloneNotSupportedException {
        Zhz(272967, outputStream);
    }

    public void write(C0431tL c0431tL) {
        Zhz(61818, c0431tL);
    }
}
