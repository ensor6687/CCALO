package qe;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.ProtocolException;
import java.util.List;

/* renamed from: qe.Hw, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0223Hw implements InterfaceC0372lV {
    public long UU;
    public boolean bU;
    public final /* synthetic */ C0238Lw gU;
    public final C0395ow kU;

    private C0223Hw(C0238Lw c0238Lw, long j) {
        this.gU = c0238Lw;
        this.kU = new C0395ow(c0238Lw.kU.sCU());
        this.UU = j;
    }

    public static Object Mdz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 4:
                C0511zV c0511zV = (C0511zV) objArr[0];
                if (c0511zV.kU != null || c0511zV.gU != null) {
                    throw new IllegalArgumentException();
                }
                if (!c0511zV.PU) {
                    synchronized (QV.class) {
                        long j = C0477xd.bU;
                        long j2 = PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
                        long j3 = j;
                        long j4 = 2048;
                        while (j4 != 0) {
                            long j5 = j3 ^ j4;
                            j4 = (j3 & j4) << 1;
                            j3 = j5;
                        }
                        if (j3 <= PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) {
                            while (j2 != 0) {
                                long j6 = j ^ j2;
                                j2 = (j & j2) << 1;
                                j = j6;
                            }
                            C0477xd.bU = j;
                            c0511zV.kU = C0477xd.kU;
                            c0511zV.UU = 0;
                            c0511zV.bU = 0;
                            C0477xd.kU = c0511zV;
                        }
                    }
                }
                return null;
            default:
                return null;
        }
    }

    public static List UU(RandomAccessFile randomAccessFile) {
        C0414qb c0414qbVU;
        int iUU = GZ.UU();
        int i = (1348869613 | (-1913508026)) & ((~1348869613) | (~(-1913508026)));
        try {
            c0414qbVU = JT.vU(randomAccessFile, (iUU | i) & ((~iUU) | (~i)));
        } catch (C0291ck e) {
            int i2 = ((~1012777349) & 1219156111) | ((~1219156111) & 1012777349);
            c0414qbVU = JT.vU(randomAccessFile, ((~100572688) & i2) | ((~i2) & 100572688));
        }
        return HandlerC0437uU.gU(c0414qbVU);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v45, types: [int] */
    private Object edz(int i, Object... objArr) throws IOException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 388:
                C0431tL c0431tL = (C0431tL) objArr[0];
                long jLongValue = ((Long) objArr[1]).longValue();
                if (this.bU) {
                    short sUU = (short) (ZK.UU() ^ 10754);
                    int[] iArr = new int["xSX\u0005\u0017j".length()];
                    Xr xr = new Xr("xSX\u0005\u0017j");
                    int i2 = 0;
                    while (xr.zm()) {
                        int iHm = xr.hm();
                        AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                        int iBj = abstractC0283bUUU.bj(iHm);
                        int i3 = C0495yd.UU[i2 % C0495yd.UU.length] ^ (((sUU & sUU) + (sUU | sUU)) + i2);
                        iArr[i2] = abstractC0283bUUU.kj((i3 & iBj) + (i3 | iBj));
                        i2 = (i2 & 1) + (i2 | 1);
                    }
                    throw new IllegalStateException(new String(iArr, 0, i2));
                }
                C0269Yv.nBz(149353, Long.valueOf(c0431tL.UU), 0L, Long.valueOf(jLongValue));
                if (jLongValue <= this.UU) {
                    this.gU.kU.LCU(c0431tL, jLongValue);
                    this.UU -= jLongValue;
                    return null;
                }
                int iUU = Bf.UU();
                short s = (short) (((~(-19613)) & iUU) | ((~iUU) & (-19613)));
                short sUU2 = (short) (Bf.UU() ^ (-17520));
                int[] iArr2 = new int["\n\u001e\u0017\r\f\u001e\u0010\u0010L".length()];
                Xr xr2 = new Xr("\n\u001e\u0017\r\f\u001e\u0010\u0010L");
                short s2 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    iArr2[s2] = abstractC0283bUUU2.kj((abstractC0283bUUU2.bj(iHm2) - ((s & s2) + (s | s2))) - sUU2);
                    s2 = (s2 & 1) + (s2 | 1);
                }
                StringBuilder sbAppend = new StringBuilder(new String(iArr2, 0, s2)).append(this.UU);
                int iUU2 = C0478xe.UU();
                short s3 = (short) ((iUU2 | (-21460)) & ((~iUU2) | (~(-21460))));
                int[] iArr3 = new int["\u001a[qk[h\u0014Uge\u0010aSPQT`NL\u0007".length()];
                Xr xr3 = new Xr("\u001a[qk[h\u0014Uge\u0010aSPQT`NL\u0007");
                int i4 = 0;
                while (xr3.zm()) {
                    int iHm3 = xr3.hm();
                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                    int iBj2 = abstractC0283bUUU3.bj(iHm3);
                    short s4 = s3;
                    int i5 = s3;
                    while (i5 != 0) {
                        int i6 = s4 ^ i5;
                        i5 = (s4 & i5) << 1;
                        s4 = i6 == true ? 1 : 0;
                    }
                    int i7 = s3;
                    while (i7 != 0) {
                        int i8 = s4 ^ i7;
                        i7 = (s4 & i7) << 1;
                        s4 = i8 == true ? 1 : 0;
                    }
                    int i9 = (s4 & i4) + (s4 | i4);
                    iArr3[i4] = abstractC0283bUUU3.kj((i9 & iBj2) + (i9 | iBj2));
                    i4++;
                }
                throw new ProtocolException(sbAppend.append(new String(iArr3, 0, i4)).append(jLongValue).toString());
            case 844:
                if (this.bU) {
                    return null;
                }
                this.bU = true;
                if (this.UU <= 0) {
                    C0238Lw.vpz(195707, this.gU, this.kU);
                    this.gU.UU = 3;
                    return null;
                }
                int iUU3 = GZ.UU();
                short s5 = (short) (((~15800) & iUU3) | ((~iUU3) & 15800));
                int iUU4 = GZ.UU();
                throw new ProtocolException(LK.qU("\u001a@k\u0017C)\\\u0006+Z\n\u0005&H|\u0001\u0011v\u0003w..^c", s5, (short) ((iUU4 | 25516) & ((~iUU4) | (~25516)))));
            case 1317:
                if (this.bU) {
                    return null;
                }
                this.gU.kU.flush();
                return null;
            case 4252:
                return this.kU;
            default:
                return null;
        }
    }

    @Override // qe.InterfaceC0372lV
    public void LCU(C0431tL c0431tL, long j) throws IOException {
        edz(396938, c0431tL, Long.valueOf(j));
    }

    @Override // qe.InterfaceC0372lV, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        edz(484944, new Object[0]);
    }

    @Override // qe.InterfaceC0372lV, java.io.Flushable
    public void flush() throws IOException {
        edz(475117, new Object[0]);
    }

    @Override // qe.InterfaceC0372lV
    public Object mnz(int i, Object... objArr) {
        return edz(i, objArr);
    }

    @Override // qe.InterfaceC0372lV
    public C0472xV sCU() {
        return (C0472xV) edz(86652, new Object[0]);
    }
}
