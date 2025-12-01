package qe;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.Field;
import org.apache.commons.io.IOUtils;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class QZ extends RandomAccessFile {
    private byte[] KU;
    private int UU;
    private long bU;
    private long gU;
    private long kU;

    public QZ(File file) throws FileNotFoundException {
        this(file, 1326088436 ^ 1326096628);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public QZ(File file, int i) throws FileNotFoundException {
        int i2 = ((~(-830647236)) & 830647457) | ((~830647457) & (-830647236));
        int i3 = 179400073 ^ 199869924;
        int i4 = ((~(-22606840)) & i3) | ((~i3) & (-22606840));
        int iUU = Bf.UU();
        super(file, LX.pU(IOUtils.LINE_SEPARATOR_UNIX, (short) ((iUU | i2) & ((~iUU) | (~i2))), (short) (Bf.UU() ^ i4)));
        this.UU = -1;
        if (i > 0) {
            this.KU = new byte[i];
            return;
        }
        int i5 = ((~521418815) & 78916613) | ((~78916613) & 521418815);
        int i6 = (i5 | 463486124) & ((~i5) | (~463486124));
        int iUU2 = C0333iU.UU();
        short s = (short) ((iUU2 | i6) & ((~iUU2) | (~i6)));
        int[] iArr = new int["{0\"##1_4+=)d\u0002\u0004gx".length()];
        Xr xr = new Xr("{0\"##1_4+=)d\u0002\u0004gx");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s2] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - ((s & s2) + (s | s2)));
            int i7 = 1;
            while (i7 != 0) {
                int i8 = s2 ^ i7;
                i7 = (s2 & i7) << 1;
                s2 = i8 == true ? 1 : 0;
            }
        }
        throw new IllegalArgumentException(new String(iArr, 0, s2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v36, types: [int] */
    public static EnumC0349jf UU() {
        Object obj;
        int iUU = GZ.UU() ^ (1492655519 ^ (-1967073473));
        int iUU2 = Bf.UU();
        short s = (short) ((iUU2 | iUU) & ((~iUU2) | (~iUU)));
        short sUU = (short) (Bf.UU() ^ (603798522 ^ (-603812703)));
        int[] iArr = new int["\u001a\u000fX\u0016\u0013".length()];
        Xr xr = new Xr("\u001a\u000fX\u0016\u0013");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s2] = abstractC0283bUUU.kj((abstractC0283bUUU.bj(iHm) - ((s & s2) + (s | s2))) + sUU);
            s2 = (s2 & 1) + (s2 | 1);
        }
        String str = new String(iArr, 0, s2);
        int i = 1740229483 ^ 1740217978;
        int iUU3 = KK.UU();
        int i2 = (iUU3 | 377023486) & ((~iUU3) | (~377023486));
        int iUU4 = ZK.UU();
        short s3 = (short) (((~i) & iUU4) | ((~iUU4) & i));
        int iUU5 = ZK.UU();
        short s4 = (short) ((iUU5 | i2) & ((~iUU5) | (~i2)));
        int[] iArr2 = new int["\u0012\u0015".length()];
        Xr xr2 = new Xr("\u0012\u0015");
        short s5 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj = abstractC0283bUUU2.bj(iHm2);
            int i3 = (s5 * s4) ^ s3;
            iArr2[s5] = abstractC0283bUUU2.kj((i3 & iBj) + (i3 | iBj));
            int i4 = 1;
            while (i4 != 0) {
                int i5 = s5 ^ i4;
                i4 = (s5 & i4) << 1;
                s5 = i5 == true ? 1 : 0;
            }
        }
        String str2 = new String(iArr2, 0, s5);
        try {
            Class<?> cls = Class.forName(str);
            Field field = 0 != 0 ? cls.getField(str2) : cls.getDeclaredField(str2);
            field.setAccessible(true);
            obj = field.get(null);
        } catch (Throwable th) {
            obj = null;
        }
        return (EnumC0349jf) obj;
    }

    private void gU() throws IOException {
        seek(this.gU);
        this.UU = super.read(this.KU, 0, this.KU.length);
        this.bU = this.gU;
        this.kU = 0L;
    }

    public boolean MZ() {
        return this.KU != null;
    }

    @Override // java.io.RandomAccessFile, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        super.close();
        this.KU = null;
    }

    @Override // java.io.RandomAccessFile
    public long getFilePointer() throws IOException {
        return this.gU;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0038  */
    /* JADX WARN: Type inference failed for: r0v15, types: [int] */
    @Override // java.io.RandomAccessFile
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int read() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 189
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qe.QZ.read():int");
    }

    @Override // java.io.RandomAccessFile
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0075  */
    @Override // java.io.RandomAccessFile
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int read(byte[] r12, int r13, int r14) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 288
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qe.QZ.read(byte[], int, int):int");
    }

    @Override // java.io.RandomAccessFile
    public void seek(long j) throws IOException {
        super.seek(j);
        this.gU = j;
        this.kU = j - this.bU;
    }
}
