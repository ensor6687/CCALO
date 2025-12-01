package qe;

import androidx.core.view.ViewCompat;
import java.nio.charset.Charset;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class XV {
    public static final Charset UU;

    static {
        int iUU = qd.UU();
        UU = Charset.forName(C0470xS.kU("\u0003\u0003u]i", (short) (((~(-30435)) & iUU) | ((~iUU) & (-30435)))));
    }

    private XV() {
    }

    public static Object XGz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 3:
                byte[] bArr = (byte[]) objArr[0];
                int iIntValue = ((Integer) objArr[1]).intValue();
                byte[] bArr2 = (byte[]) objArr[2];
                int iIntValue2 = ((Integer) objArr[3]).intValue();
                int iIntValue3 = ((Integer) objArr[4]).intValue();
                boolean z = false;
                int i2 = 0;
                while (true) {
                    if (i2 >= iIntValue3) {
                        z = true;
                    } else if (bArr[i2 + iIntValue] == bArr2[i2 + iIntValue2]) {
                        int i3 = 1;
                        while (i3 != 0) {
                            int i4 = i2 ^ i3;
                            i3 = (i2 & i3) << 1;
                            i2 = i4;
                        }
                    }
                }
                return Boolean.valueOf(z);
            case 4:
                long jLongValue = ((Long) objArr[0]).longValue();
                long jLongValue2 = ((Long) objArr[1]).longValue();
                long jLongValue3 = ((Long) objArr[2]).longValue();
                if ((jLongValue2 + jLongValue3) - (jLongValue2 & jLongValue3) >= 0 && jLongValue2 <= jLongValue && jLongValue - jLongValue2 >= jLongValue3) {
                    return null;
                }
                Object[] objArr2 = {Long.valueOf(jLongValue), Long.valueOf(jLongValue2), Long.valueOf(jLongValue3)};
                int iUU = C0333iU.UU();
                short s = (short) ((iUU | 28072) & ((~iUU) | (~28072)));
                int iUU2 = C0333iU.UU();
                short s2 = (short) (((~3976) & iUU2) | ((~iUU2) & 3976));
                int[] iArr = new int["$\u0019)\u0013iP\u001eI\u0018\u000e\r\u0019\n\u0018_F\u0014?\u0001\u0017\u0011\u0001]\t\u000e\u0006\u000bR9\u0007".length()];
                Xr xr = new Xr("$\u0019)\u0013iP\u001eI\u0018\u000e\r\u0019\n\u0018_F\u0014?\u0001\u0017\u0011\u0001]\t\u000e\u0006\u000bR9\u0007");
                int i5 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = (s & i5) + (s | i5) + abstractC0283bUUU.bj(iHm);
                    int i6 = s2;
                    while (i6 != 0) {
                        int i7 = iBj ^ i6;
                        i6 = (iBj & i6) << 1;
                        iBj = i7;
                    }
                    iArr[i5] = abstractC0283bUUU.kj(iBj);
                    i5++;
                }
                throw new ArrayIndexOutOfBoundsException(String.format(new String(iArr, 0, i5), objArr2));
            case 5:
                int iIntValue4 = ((Integer) objArr[0]).intValue();
                int i8 = ((-1) - (((-1) - ViewCompat.MEASURED_STATE_MASK) | ((-1) - iIntValue4))) >>> 24;
                int i9 = ((16711680 + iIntValue4) - (16711680 | iIntValue4)) >>> 8;
                return Integer.valueOf((-1) - (((-1) - ((iIntValue4 & 255) << 24)) & ((-1) - ((-1) - (((-1) - ((i8 + i9) - (i8 & i9))) & ((-1) - ((65280 & iIntValue4) << 8)))))));
            case 6:
                long jLongValue4 = ((Long) objArr[0]).longValue();
                long j = ((-1) - (((-1) - ((-1) - (((-1) - ((-1) - (((-1) - (((-1) - (((-1) - (-72057594037927936L)) | ((-1) - jLongValue4))) >>> 56)) & ((-1) - (((71776119061217280L + jLongValue4) - (71776119061217280L | jLongValue4)) >>> 40))))) & ((-1) - (((-1) - (((-1) - 280375465082880L) | ((-1) - jLongValue4))) >>> 24))))) & ((-1) - (((1095216660480L + jLongValue4) - (1095216660480L | jLongValue4)) >>> 8)))) | (((4278190080L + jLongValue4) - (4278190080L | jLongValue4)) << 8) | (((16711680 + jLongValue4) - (16711680 | jLongValue4)) << 24);
                long j2 = (65280 & jLongValue4) << 40;
                return Long.valueOf((-1) - (((-1) - (((-1) - (((-1) - jLongValue4) | ((-1) - 255))) << 56)) & ((-1) - ((j + j2) - (j & j2)))));
            case 7:
                short sShortValue = ((Short) objArr[0]).shortValue();
                return Short.valueOf((short) ((-1) - (((-1) - (((sShortValue + 255) - (sShortValue | 255)) << 8)) & ((-1) - (((65280 + sShortValue) - (65280 | sShortValue)) >>> 8)))));
            case 8:
                throw ((Throwable) objArr[0]);
            default:
                return null;
        }
    }
}
