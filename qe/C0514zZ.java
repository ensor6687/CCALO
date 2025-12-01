package qe;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

/* renamed from: qe.zZ, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class C0514zZ extends QZ {
    private boolean UU;
    private boolean bU;

    public C0514zZ(File file) throws FileNotFoundException {
        super(file);
        this.bU = false;
        this.UU = false;
    }

    public C0514zZ(File file, int i) throws FileNotFoundException {
        super(file, i);
        this.bU = false;
        this.UU = false;
    }

    public static C0376lq PU() {
        return new C0376lq();
    }

    private int UU(int i) {
        return (-1) - (((-1) - (kU((short) i) << 16)) & ((-1) - (kU((short) (i >>> 16)) & (1006931507 ^ 1006924236))));
    }

    private long bU(long j) {
        long jUU = UU((int) j);
        int iUU = GZ.UU();
        int i = 1751215661 ^ 1168520294;
        int i2 = (iUU | i) & ((~iUU) | (~i));
        long j2 = jUU << i2;
        long jUU2 = UU((int) (j >>> i2));
        long jBU = GZ.bU();
        return (-1) - (((-1) - j2) & ((-1) - ((-1) - (((-1) - jUU2) | ((-1) - ((jBU | (-1584477942376258156L)) & ((~jBU) | (~(-1584477942376258156L)))))))));
    }

    private short kU(short s) {
        return (short) ((s << 8) | ((-1) - (((-1) - (s >>> 8)) | ((-1) - 255))));
    }

    public int Eb() throws IOException {
        int i = read();
        int i2 = i << 0;
        int i3 = read() << 8;
        int i4 = (i2 + i3) - (i2 & i3);
        int i5 = read() << 16;
        int i6 = ((i4 + i5) - (i4 & i5)) | (read() << 24);
        return this.bU ? UU(i6) : i6;
    }

    public void Qb(boolean z) {
        this.UU = z;
    }

    public long Ub() throws IOException {
        if (this.UU) {
            return eb();
        }
        long jEb = Eb();
        long j = (6051454124121505526L | 7566662785601047783L) & ((~6051454124121505526L) | (~7566662785601047783L));
        return jEb & (((~4249492322187824622L) & j) | ((~j) & 4249492322187824622L));
    }

    public boolean Xb() {
        return this.UU;
    }

    public byte YZ() throws IOException {
        return (byte) read();
    }

    public long eb() throws IOException {
        int i = (-1) - (((-1) - (read() << 0)) & ((-1) - (read() << 8)));
        int i2 = read() << 16;
        int i3 = (-1) - (((-1) - ((i + i2) - (i & i2))) & ((-1) - (read() << 24)));
        long j = ((-1) - (((-1) - (read() << 0)) & ((-1) - (read() << 8)))) | (read() << 16) | (read() << 24);
        int iUU = qd.UU();
        long j2 = j << ((iUU | 609673181) & ((~iUU) | (~609673181)));
        long j3 = (6728568112242680759L | 8575832964471205855L) & ((~6728568112242680759L) | (~8575832964471205855L));
        long j4 = i3 & (((~3054522090765235095L) & j3) | ((~j3) & 3054522090765235095L));
        long j5 = (j2 + j4) - (j2 & j4);
        return this.bU ? bU(j5) : j5;
    }

    public short fb() throws IOException {
        short s = (short) ((-1) - (((-1) - (read() << 0)) & ((-1) - (read() << 8))));
        return this.bU ? kU(s) : s;
    }

    public byte[] ub(int i) throws IOException {
        byte[] bArr = new byte[i];
        int i2 = read(bArr);
        if (i2 == i) {
            return bArr;
        }
        int i3 = 606586512 ^ 530432809;
        StringBuilder sbAppend = new StringBuilder().append(QS.PU("o\"\u0019\r\n\u001a\n\bB", (short) (Xe.UU() ^ ((i3 | (-1002057042)) & ((~i3) | (~(-1002057042))))))).append(i);
        int i4 = (1054429229 | (-1054409945)) & ((~1054429229) | (~(-1054409945)));
        int iUU = KK.UU();
        short s = (short) (((~i4) & iUU) | ((~iUU) & i4));
        int[] iArr = new int["605\r\u0016hQEc<CL".length()];
        Xr xr = new Xr("605\r\u0016hQEc<CL");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s3 = C0495yd.UU[s2 % C0495yd.UU.length];
            short s4 = s;
            int i5 = s;
            while (i5 != 0) {
                int i6 = s4 ^ i5;
                i5 = (s4 & i5) << 1;
                s4 = i6 == true ? 1 : 0;
            }
            int i7 = s3 ^ ((s4 & s2) + (s4 | s2));
            iArr[s2] = abstractC0283bUUU.kj((i7 & iBj) + (i7 | iBj));
            int i8 = 1;
            while (i8 != 0) {
                int i9 = s2 ^ i8;
                i8 = (s2 & i8) << 1;
                s2 = i9 == true ? 1 : 0;
            }
        }
        throw new IOException(sbAppend.append(new String(iArr, 0, s2)).append(i2).toString());
    }

    public boolean xb() {
        return this.bU;
    }

    public void zb(boolean z) {
        this.bU = z;
    }
}
