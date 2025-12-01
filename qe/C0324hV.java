package qe;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: qe.hV, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class C0324hV extends InputStream {
    public final /* synthetic */ C0509zS UU;

    public C0324hV(C0509zS c0509zS) {
        this.UU = c0509zS;
    }

    private Object ERz(int i, Object... objArr) throws IOException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 682:
                if (this.UU.UU) {
                    throw new IOException(QS.PU("KSUXIG", (short) (GZ.UU() ^ 21891)));
                }
                return Integer.valueOf((int) Math.min(this.UU.kU.UU, 2147483647L));
            case 844:
                this.UU.close();
                return null;
            case 3982:
                if (!this.UU.UU) {
                    return Integer.valueOf((this.UU.kU.UU == 0 && this.UU.bU.wcU(this.UU.kU, PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH) == -1) ? -1 : (-1) - (((-1) - this.UU.kU.readByte()) | ((-1) - 255)));
                }
                short sUU = (short) (ZK.UU() ^ 4386);
                int[] iArr = new int["]?Dg1\u0006".length()];
                Xr xr = new Xr("]?Dg1\u0006");
                int i2 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    short s = C0495yd.UU[i2 % C0495yd.UU.length];
                    short s2 = sUU;
                    int i3 = sUU;
                    while (i3 != 0) {
                        int i4 = s2 ^ i3;
                        i3 = (s2 & i3) << 1;
                        s2 = i4 == true ? 1 : 0;
                    }
                    int i5 = (s2 & i2) + (s2 | i2);
                    iArr[i2] = abstractC0283bUUU.kj(((s | i5) & ((~s) | (~i5))) + iBj);
                    i2++;
                }
                throw new IOException(new String(iArr, 0, i2));
            case 3986:
                byte[] bArr = (byte[]) objArr[0];
                int iIntValue = ((Integer) objArr[1]).intValue();
                int iIntValue2 = ((Integer) objArr[2]).intValue();
                if (!this.UU.UU) {
                    XV.XGz(108154, Long.valueOf(bArr.length), Long.valueOf(iIntValue), Long.valueOf(iIntValue2));
                    return Integer.valueOf((this.UU.kU.UU == 0 && this.UU.bU.wcU(this.UU.kU, PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH) == -1) ? -1 : this.UU.kU.read(bArr, iIntValue, iIntValue2));
                }
                short sUU2 = (short) (qd.UU() ^ (-27161));
                int iUU = qd.UU();
                throw new IOException(LX.pU("\u0013\u001b\u000b\u001dhc", sUU2, (short) ((iUU | (-20172)) & ((~iUU) | (~(-20172))))));
            case 4856:
                StringBuilder sbAppend = new StringBuilder().append(this.UU);
                int iUU2 = C0478xe.UU();
                short s3 = (short) ((iUU2 | (-1999)) & ((~iUU2) | (~(-1999))));
                int[] iArr2 = new int["b\u001f%(..\u000e0/# -hj".length()];
                Xr xr2 = new Xr("b\u001f%(..\u000e0/# -hj");
                int i6 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    int iBj2 = abstractC0283bUUU2.bj(iHm2);
                    short s4 = s3;
                    int i7 = i6;
                    while (i7 != 0) {
                        int i8 = s4 ^ i7;
                        i7 = (s4 & i7) << 1;
                        s4 = i8 == true ? 1 : 0;
                    }
                    iArr2[i6] = abstractC0283bUUU2.kj(iBj2 - s4);
                    int i9 = 1;
                    while (i9 != 0) {
                        int i10 = i6 ^ i9;
                        i9 = (i6 & i9) << 1;
                        i6 = i10;
                    }
                }
                return sbAppend.append(new String(iArr2, 0, i6)).toString();
            default:
                return null;
        }
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return ((Integer) ERz(356032, new Object[0])).intValue();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        ERz(371644, new Object[0]);
    }

    public Object mnz(int i, Object... objArr) {
        return ERz(i, objArr);
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        return ((Integer) ERz(106982, new Object[0])).intValue();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        return ((Integer) ERz(91536, bArr, Integer.valueOf(i), Integer.valueOf(i2))).intValue();
    }

    public String toString() {
        return (String) ERz(478656, new Object[0]);
    }
}
