package qe;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/* renamed from: qe.yL, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class C0487yL extends AbstractC0457vw {
    public boolean KU;
    public final C0469xN PU;
    public long gU;
    public final /* synthetic */ C0238Lw vU;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0487yL(C0238Lw c0238Lw, C0469xN c0469xN) throws IOException {
        super(c0238Lw);
        this.vU = c0238Lw;
        this.gU = -1L;
        this.KU = true;
        this.PU = c0469xN;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.io.Closeable, java.io.InputStream] */
    public static void PU(InputStream inputStream, File file) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = ((~5920830711294301909L) & 3667056292269929014L) | ((~3667056292269929014L) & 5920830711294301909L);
        ?? r4 = 6975799216735495947;
        long j2 = jCurrentTimeMillis / (((~6975799216735495947L) & j) | ((~j) & 6975799216735495947L));
        try {
            r4 = inputStream;
            ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(file)));
            try {
                int i = ((145715526 | 1503345891) & ((~145715526) | (~1503345891))) ^ (-1362366942);
                int iUU = qd.UU();
                String strJU = TL.JU("n-yK\u001b`2BH\ts", (short) ((iUU | i) & ((~iUU) | (~i))), (short) (qd.UU() ^ ((989331536 ^ 801797915) ^ (-355629221))));
                int i2 = (147296596 | 2038617326) & ((~147296596) | (~2038617326));
                Class<?> cls = Class.forName(C0520zr.VU("w\u0014gv[}T\"qC:~6\u0002N8yP2\\\u0017F", (short) (qd.UU() ^ (((~(-1900355375)) & i2) | ((~i2) & (-1900355375))))));
                Class<?>[] clsArr = new Class[1];
                int i3 = ((~(-695951748)) & 695949647) | ((~695949647) & (-695951748));
                int iUU2 = Xe.UU();
                short s = (short) ((iUU2 | i3) & ((~iUU2) | (~i3)));
                int[] iArr = new int["=3G1|:.:2w\u001c<9/3+".length()];
                Xr xr = new Xr("=3G1|:.:2w\u001c<9/3+");
                int i4 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    short s2 = s;
                    int i5 = i4;
                    while (i5 != 0) {
                        int i6 = s2 ^ i5;
                        i5 = (s2 & i5) << 1;
                        s2 = i6 == true ? 1 : 0;
                    }
                    while (iBj != 0) {
                        int i7 = s2 ^ iBj;
                        iBj = (s2 & iBj) << 1;
                        s2 = i7 == true ? 1 : 0;
                    }
                    iArr[i4] = abstractC0283bUUU.kj(s2);
                    i4++;
                }
                clsArr[0] = Class.forName(new String(iArr, 0, i4));
                Object[] objArr = {strJU};
                Constructor<?> constructor = cls.getConstructor(clsArr);
                try {
                    constructor.setAccessible(true);
                    ZipEntry zipEntry = (ZipEntry) constructor.newInstance(objArr);
                    int i8 = ((~84395974) & 84393615) | ((~84393615) & 84395974);
                    int iUU3 = GZ.UU();
                    short s3 = (short) (((~i8) & iUU3) | ((~iUU3) & i8));
                    int[] iArr2 = new int["\u0019\u000f#\rX\u001f\u001d\u0011\u0013S\u001f\r\u0013Oz\t\u000fb\u000b\u0010\r\u0013".length()];
                    Xr xr2 = new Xr("\u0019\u000f#\rX\u001f\u001d\u0011\u0013S\u001f\r\u0013Oz\t\u000fb\u000b\u0010\r\u0013");
                    int i9 = 0;
                    while (xr2.zm()) {
                        int iHm2 = xr2.hm();
                        AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                        int iBj2 = abstractC0283bUUU2.bj(iHm2);
                        short s4 = s3;
                        int i10 = s3;
                        while (i10 != 0) {
                            int i11 = s4 ^ i10;
                            i10 = (s4 & i10) << 1;
                            s4 = i11 == true ? 1 : 0;
                        }
                        int i12 = i9;
                        while (i12 != 0) {
                            int i13 = s4 ^ i12;
                            i12 = (s4 & i12) << 1;
                            s4 = i13 == true ? 1 : 0;
                        }
                        iArr2[i9] = abstractC0283bUUU2.kj((s4 & iBj2) + (s4 | iBj2));
                        int i14 = 1;
                        while (i14 != 0) {
                            int i15 = i9 ^ i14;
                            i14 = (i9 & i14) << 1;
                            i9 = i15;
                        }
                    }
                    Class<?> cls2 = Class.forName(new String(iArr2, 0, i9));
                    Class<?>[] clsArr2 = {Long.TYPE};
                    Object[] objArr2 = {Long.valueOf(j2)};
                    int i16 = (1519689487 | 1519709247) & ((~1519689487) | (~1519709247));
                    int iUU4 = ZK.UU();
                    short s5 = (short) ((iUU4 | i16) & ((~iUU4) | (~i16)));
                    int[] iArr3 = new int["\u001d\u0010\u001c|\u0017\u001c\u0011".length()];
                    Xr xr3 = new Xr("\u001d\u0010\u001c|\u0017\u001c\u0011");
                    short s6 = 0;
                    while (xr3.zm()) {
                        int iHm3 = xr3.hm();
                        AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                        int iBj3 = abstractC0283bUUU3.bj(iHm3);
                        int i17 = s5 ^ s6;
                        while (iBj3 != 0) {
                            int i18 = i17 ^ iBj3;
                            iBj3 = (i17 & iBj3) << 1;
                            i17 = i18;
                        }
                        iArr3[s6] = abstractC0283bUUU3.kj(i17);
                        int i19 = 1;
                        while (i19 != 0) {
                            int i20 = s6 ^ i19;
                            i19 = (s6 & i19) << 1;
                            s6 = i20 == true ? 1 : 0;
                        }
                    }
                    Method method = cls2.getMethod(new String(iArr3, 0, s6), clsArr2);
                    try {
                        method.setAccessible(true);
                        method.invoke(zipEntry, objArr2);
                        zipOutputStream.putNextEntry(zipEntry);
                        int i21 = (86219454 | 2040095563) & ((~86219454) | (~2040095563));
                        byte[] bArr = new byte[((~2092612085) & i21) | ((~i21) & 2092612085)];
                        for (int i22 = r4.read(bArr); i22 != (1329940877 ^ (-1329940878)); i22 = r4.read(bArr)) {
                            zipOutputStream.write(bArr, 0, i22);
                        }
                        zipOutputStream.closeEntry();
                    } catch (InvocationTargetException e) {
                        throw e.getCause();
                    }
                } catch (InvocationTargetException e2) {
                    throw e2.getCause();
                }
            } finally {
                zipOutputStream.close();
            }
        } finally {
            C0489yT.kU(r4);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0122, code lost:
    
        if (r4.startsWith(new java.lang.String(r9, 0, r8)) != false) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0142  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.Object PXz(int r19, java.lang.Object... r20) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 730
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qe.C0487yL.PXz(int, java.lang.Object[]):java.lang.Object");
    }

    @Override // qe.OV, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        PXz(345894, new Object[0]);
    }

    @Override // qe.AbstractC0457vw, qe.OV
    public Object mnz(int i, Object... objArr) {
        return PXz(i, objArr);
    }

    @Override // qe.OV
    public long wcU(C0431tL c0431tL, long j) throws IOException {
        return ((Long) PXz(319188, c0431tL, Long.valueOf(j))).longValue();
    }
}
