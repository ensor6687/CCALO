package qe;

import java.io.IOException;
import java.nio.ByteBuffer;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public /* synthetic */ class OW {
    public static Object Gwz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                return new Oq();
            default:
                return null;
        }
    }

    public static byte[] xU(ByteBuffer byteBuffer) throws IOException {
        int i = byteBuffer.getInt();
        if (i < 0) {
            int iUU = Bf.UU();
            int i2 = 794138084 ^ (-1777940487);
            int i3 = (iUU | i2) & ((~iUU) | (~i2));
            int iUU2 = C0478xe.UU();
            throw new IOException(C0470xS.UU("AY\\Wkao_\u001bhblfti", (short) (((~i3) & iUU2) | ((~iUU2) & i3))));
        }
        if (i <= byteBuffer.remaining()) {
            byte[] bArr = new byte[i];
            byteBuffer.get(bArr);
            return bArr;
        }
        StringBuilder sb = new StringBuilder();
        int i4 = (2109144547 | (-2109138674)) & ((~2109144547) | (~(-2109138674)));
        int iUU3 = qd.UU();
        StringBuilder sbAppend = sb.append(Lq.xU("G\u00117Q@\u0012mJ\"G\u001b0|\u0010\u0003`pk!\u000eR|\u0012HD{$R\b\u000beL kT\u001c\u0002Tp$\u0001F\u001c\u001d5kcHE)k-7CK", (short) ((iUU3 | i4) & ((~iUU3) | (~i4))))).append(i);
        int i5 = 92709909 ^ (-92706004);
        int i6 = (1133205172 ^ 1915370516) ^ (-832638609);
        int iUU4 = C0478xe.UU();
        short s = (short) (((~i5) & iUU4) | ((~iUU4) & i5));
        int iUU5 = C0478xe.UU();
        throw new IOException(sbAppend.append(LX.pU("~A\u001cPR},D'D>\u001ct", s, (short) ((iUU5 | i6) & ((~iUU5) | (~i6))))).append(byteBuffer.remaining()).toString());
    }
}
