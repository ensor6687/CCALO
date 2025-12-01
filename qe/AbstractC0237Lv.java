package qe;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;

/* renamed from: qe.Lv, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public abstract class AbstractC0237Lv implements Closeable {
    public Reader UU;

    private Object Ipz(int i, Object... objArr) throws IOException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                return (InputStream) ((InterfaceC0353jw) mnz(195705, new Object[0])).mnz(436571, new Object[0]);
            case 2:
                Reader reader = this.UU;
                if (reader != null) {
                    return reader;
                }
                InputStreamReader inputStreamReader = new InputStreamReader((InputStream) mnz(484101, new Object[0]), (Charset) Ipz(417158, new Object[0]));
                this.UU = inputStreamReader;
                return inputStreamReader;
            case 6:
                long jLongValue = ((Long) mnz(242053, new Object[0])).longValue();
                if (jLongValue > 2147483647L) {
                    int iUU = C0333iU.UU();
                    throw new IOException(QS.PU("p\u000e\u001a\u0019\u0019\u001dG\t\u001b\u000b\n\b\u0014@\u0005\r\u0012\u0006\u000e\u007f9z\u0007z\u000f4y\u0002\u00040r}{\u0001px}(skskwj; ", (short) (((~5060) & iUU) | ((~iUU) & 5060))) + jLongValue);
                }
                InterfaceC0353jw interfaceC0353jw = (InterfaceC0353jw) mnz(386255, new Object[0]);
                try {
                    byte[] bArrScU = interfaceC0353jw.ScU();
                    C0269Yv.nBz(36055, interfaceC0353jw);
                    if (jLongValue == -1 || jLongValue == bArrScU.length) {
                        return new String(bArrScU, ((Charset) Ipz(417158, new Object[0])).name());
                    }
                    int iUU2 = Xe.UU();
                    short s = (short) (((~(-28838)) & iUU2) | ((~iUU2) & (-28838)));
                    short sUU = (short) (Xe.UU() ^ (-17800));
                    int[] iArr = new int["\u0005229+5<u\u00160:4B7o2@7sHJI=:GzHBLFTI\u0002GMXGNZNO".length()];
                    Xr xr = new Xr("\u0005229+5<u\u00160:4B7o2@7sHJI=:GzHBLFTI\u0002GMXGNZNO");
                    int i2 = 0;
                    while (xr.zm()) {
                        int iHm = xr.hm();
                        AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                        int iBj = abstractC0283bUUU.bj(iHm);
                        short s2 = s;
                        int i3 = i2;
                        while (i3 != 0) {
                            int i4 = s2 ^ i3;
                            i3 = (s2 & i3) << 1;
                            s2 = i4 == true ? 1 : 0;
                        }
                        iArr[i2] = abstractC0283bUUU.kj((iBj - s2) - sUU);
                        i2++;
                    }
                    throw new IOException(new String(iArr, 0, i2));
                } catch (Throwable th) {
                    C0269Yv.nBz(36055, interfaceC0353jw);
                    throw th;
                }
            case 8:
                C0409qP c0409qP = (C0409qP) mnz(484104, new Object[0]);
                if (c0409qP == null) {
                    return C0269Yv.UU;
                }
                Charset charset = C0269Yv.UU;
                String str = c0409qP.UU;
                return str != null ? Charset.forName(str) : charset;
            case 844:
                C0269Yv.nBz(36055, (InterfaceC0353jw) mnz(66955, new Object[0]));
                return null;
            default:
                return null;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        Ipz(371644, new Object[0]);
    }

    public Object mnz(int i, Object... objArr) {
        return Ipz(i, objArr);
    }

    public final String yS() throws IOException {
        return (String) Ipz(334756, new Object[0]);
    }
}
