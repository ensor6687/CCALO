package qe;

import android.util.Pair;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: qe.yx, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class C0503yx {
    public final int UU;
    public final String bU;
    public final String gU;
    public final String kU;

    public C0503yx(String str) {
        short sUU = (short) (Xe.UU() ^ (-18645));
        int[] iArr = new int["\u001a$".length()];
        Xr xr = new Xr("\u001a$");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i2 = (sUU & i) + (sUU | i);
            iArr[i] = abstractC0283bUUU.kj((i2 & iBj) + (i2 | iBj));
            i++;
        }
        String[] strArrSplit = str.split(new String(iArr, 0, i), 3);
        if (strArrSplit.length < 2) {
            throw new IllegalArgumentException();
        }
        this.bU = strArrSplit[0];
        this.UU = Integer.parseInt(strArrSplit[1]);
        this.kU = strArrSplit.length == 3 ? strArrSplit[2] : null;
        this.gU = str;
    }

    private Object AXz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                return this.bU;
            case 2:
                return this.kU;
            case 4856:
                return this.gU;
            default:
                return null;
        }
    }

    public static Object KXz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 4:
                return new Dq();
            default:
                return null;
        }
    }

    public static Pair kU(RandomAccessFile randomAccessFile, long j) throws C0291ck, IOException {
        if (j < (6984435969212677860L ^ 6984435969212677828L)) {
            StringBuilder sb = new StringBuilder();
            int i = 1734312731 ^ 1734317935;
            int iUU = ZK.UU();
            throw new C0291ck(sb.append(C0470xS.bU("fvrH\u001e\u001a\u001bL!\u001c\u0011\u001d\u001eR\u001a$(Vx\t\u0005Z\u000f&%-)/)b\u000615*3vi%\u0015\u001dm\u00125?FE5Au\u001bAK?>PLPX\u007fPHIWJZ!\b", (short) ((iUU | i) & ((~iUU) | (~i))))).append(j).toString());
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(C0478xe.UU() ^ (1517171291 ^ 1412093060));
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        randomAccessFile.seek(j - byteBufferAllocate.capacity());
        randomAccessFile.readFully(byteBufferAllocate.array(), byteBufferAllocate.arrayOffset(), byteBufferAllocate.capacity());
        int i2 = ((~1548021322) & 281778985) | ((~281778985) & 1548021322);
        long j2 = byteBufferAllocate.getLong((i2 | 1284470123) & ((~i2) | (~1284470123)));
        long jBU = Xe.bU();
        long j3 = 3949726519228881774L ^ (-138280421375778482L);
        if (j2 != ((jBU | j3) & ((~jBU) | (~j3))) || byteBufferAllocate.getLong((1500781336 | 1500781320) & ((~1500781336) | (~1500781320))) != (((~6479460020574756452L) & 7773084195833475622L) | ((~7773084195833475622L) & 6479460020574756452L))) {
            int i3 = 1335745475 ^ 1726809096;
            int i4 = ((~695243230) & i3) | ((~i3) & 695243230);
            int i5 = 339431306 ^ 339421396;
            int iUU2 = GZ.UU();
            short s = (short) (((~i4) & iUU2) | ((~iUU2) & i4));
            int iUU3 = GZ.UU();
            short s2 = (short) (((~i5) & iUU3) | ((~iUU3) & i5));
            int[] iArr = new int["v\u0017FftnBt\n\u0007\r\u0007\u000b\u0003:[\u0005\u0007y\u00014uww\u007f\u0002s-fTZ)Kltyvdn!Dhpb_oikq".length()];
            Xr xr = new Xr("v\u0017FftnBt\n\u0007\r\u0007\u000b\u0003:[\u0005\u0007y\u00014uww\u007f\u0002s-fTZ)Kltyvdn!Dhpb_oikq");
            short s3 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                int i6 = s + s3;
                int i7 = (i6 & iBj) + (i6 | iBj);
                iArr[s3] = abstractC0283bUUU.kj((i7 & s2) + (i7 | s2));
                int i8 = 1;
                while (i8 != 0) {
                    int i9 = s3 ^ i8;
                    i8 = (s3 & i8) << 1;
                    s3 = i9 == true ? 1 : 0;
                }
            }
            throw new C0291ck(new String(iArr, 0, s3));
        }
        long j4 = byteBufferAllocate.getLong(0);
        if (j4 >= byteBufferAllocate.capacity() && j4 <= ((4475664678402628846L | 4475664677531837209L) & ((~4475664678402628846L) | (~4475664677531837209L)))) {
            long j5 = (6401736214376138874L | 3286723506426782941L) & ((~6401736214376138874L) | (~3286723506426782941L));
            long j6 = (j5 | 8451920279488851119L) & ((~j5) | (~8451920279488851119L));
            int i10 = (int) ((j6 & j4) + (j6 | j4));
            long j7 = j - i10;
            if (j7 < 0) {
                StringBuilder sb2 = new StringBuilder();
                int iUU4 = C0478xe.UU() ^ (-239379958);
                int iUU5 = ZK.UU();
                int i11 = (iUU5 | (-1651585932)) & ((~iUU5) | (~(-1651585932)));
                short sUU = (short) (qd.UU() ^ iUU4);
                int iUU6 = qd.UU();
                throw new C0291ck(sb2.append(C0290cX.uU("drl@r\b\u0005\u000b\u0005\t\u00018Y\u0003\u0005w~2\u0001vu\u0002r\u0001+y~|'uk$ucogd8\u001d", sUU, (short) ((iUU6 | i11) & ((~iUU6) | (~i11))))).append(j7).toString());
            }
            ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(i10);
            byteBufferAllocate2.order(ByteOrder.LITTLE_ENDIAN);
            randomAccessFile.seek(j7);
            randomAccessFile.readFully(byteBufferAllocate2.array(), byteBufferAllocate2.arrayOffset(), byteBufferAllocate2.capacity());
            long j8 = byteBufferAllocate2.getLong(0);
            if (j8 == j4) {
                return Pair.create(byteBufferAllocate2, Long.valueOf(j7));
            }
            StringBuilder sb3 = new StringBuilder();
            int i12 = ((~78700576) & 224128770) | ((~224128770) & 78700576);
            int i13 = ((~(-166400399)) & i12) | ((~i12) & (-166400399));
            int iUU7 = Bf.UU();
            StringBuilder sbAppend = sb3.append(C0317gZ.KU("\u0019'!t'<9?9=5l\u000e79,3f9.>(5`)-]%!\u001c\u001e\u001e*V\u0017#\u0018R\u0018 \u001f#\u0013\u001fK\u000f\u0019H\u0016\u0016\u001aD\u0011\u0004\u0016\u0004\bX=", (short) (((~i13) & iUU7) | ((~iUU7) & i13)))).append(j8);
            int i14 = ((~152135515) & 1150413634) | ((~1150413634) & 152135515);
            int i15 = (i14 | (-1300267425)) & ((~i14) | (~(-1300267425)));
            int iUU8 = C0478xe.UU();
            throw new C0291ck(sbAppend.append(C0300eb.QU("uMGt", (short) ((iUU8 | i15) & ((~iUU8) | (~i15))))).append(j4).toString());
        }
        StringBuilder sb4 = new StringBuilder();
        int iUU9 = Bf.UU();
        int i16 = ((~(-1074792587)) & 113037218) | ((~113037218) & (-1074792587));
        int i17 = ((~i16) & iUU9) | ((~iUU9) & i16);
        int iUU10 = qd.UU();
        short s4 = (short) (((~i17) & iUU10) | ((~iUU10) & i17));
        int[] iArr2 = new int["fvrH|\u0014\u0013\u001b\u0017\u001d\u0017Ps\u001f#\u0018!V+\"4 [,33_0(b6&4.-\u0003i".length()];
        Xr xr2 = new Xr("fvrH|\u0014\u0013\u001b\u0017\u001d\u0017Ps\u001f#\u0018!V+\"4 [,33_0(b6&4.-\u0003i");
        int i18 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            int i19 = (s4 & s4) + (s4 | s4);
            int i20 = s4;
            while (i20 != 0) {
                int i21 = i19 ^ i20;
                i20 = (i19 & i20) << 1;
                i19 = i21;
            }
            int i22 = i18;
            while (i22 != 0) {
                int i23 = i19 ^ i22;
                i22 = (i19 & i22) << 1;
                i19 = i23;
            }
            iArr2[i18] = abstractC0283bUUU2.kj(iBj2 - i19);
            int i24 = 1;
            while (i24 != 0) {
                int i25 = i18 ^ i24;
                i24 = (i18 & i24) << 1;
                i18 = i25;
            }
        }
        throw new C0291ck(sb4.append(new String(iArr2, 0, i18)).append(j4).toString());
    }

    public Object mnz(int i, Object... objArr) {
        return AXz(i, objArr);
    }

    public String toString() {
        return (String) AXz(10006, new Object[0]);
    }
}
