package qe;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import okhttp3.internal.framed.ErrorCode;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class BH extends AbstractRunnableC0219Gv {
    public final /* synthetic */ JH bU;
    public final /* synthetic */ ZC kU;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BH(JH jh, String str, Object[] objArr, ZC zc) {
        super(str, objArr);
        this.bU = jh;
        this.kU = zc;
    }

    private Object Jhz(int i, Object... objArr) {
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 1:
                try {
                    this.bU.kU.Ze.qy(this.kU);
                } catch (IOException e) {
                    Logger logger = AbstractC0217Fv.bU;
                    Level level = Level.INFO;
                    short sUU = (short) (C0478xe.UU() ^ (-15568));
                    int iUU2 = C0478xe.UU();
                    logger.log(level, TL.JU("\u0003F5?65\u0012F42)%5\"&%s\u0010-5=.5,(S2,25<8;{BJKx", sUU, (short) (((~(-20106)) & iUU2) | ((~iUU2) & (-20106)))) + this.bU.kU.jU, (Throwable) e);
                    try {
                        this.kU.gn(ErrorCode.PROTOCOL_ERROR);
                    } catch (IOException unused) {
                    }
                }
                return null;
            default:
                return super.mnz(iUU, objArr);
        }
    }

    public static Object Whz(int i, Object... objArr) throws NumberFormatException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 3:
                String str = (String) objArr[0];
                int iIntValue = ((Integer) objArr[1]).intValue();
                try {
                    long j = Long.parseLong(str);
                    if (j > 2147483647L) {
                        iIntValue = Integer.MAX_VALUE;
                    } else if (j < 0) {
                        iIntValue = 0;
                    } else {
                        iIntValue = (int) j;
                    }
                } catch (NumberFormatException unused) {
                }
                return Integer.valueOf(iIntValue);
            case 4:
            default:
                return null;
            case 5:
                String str2 = (String) objArr[0];
                int iIntValue2 = ((Integer) objArr[1]).intValue();
                String str3 = (String) objArr[2];
                while (iIntValue2 < str2.length() && str3.indexOf(str2.charAt(iIntValue2)) == -1) {
                    int i2 = 1;
                    while (i2 != 0) {
                        int i3 = iIntValue2 ^ i2;
                        i2 = (iIntValue2 & i2) << 1;
                        iIntValue2 = i3;
                    }
                }
                return Integer.valueOf(iIntValue2);
        }
    }

    @Override // qe.AbstractRunnableC0219Gv
    public Object mnz(int i, Object... objArr) {
        return Jhz(i, objArr);
    }
}
