package qe;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Arrays;
import org.apache.commons.io.FilenameUtils;

/* renamed from: qe.xv, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0482xv {
    public final long[] KU;
    public final File[] PU;
    public long UU;
    public final /* synthetic */ C0501yv VU;
    public C0243Ov bU;
    public final String gU;
    public boolean kU;
    public final File[] vU;

    private C0482xv(C0501yv c0501yv, String str) {
        this.VU = c0501yv;
        this.gU = str;
        this.KU = new long[c0501yv.XU];
        this.PU = new File[c0501yv.XU];
        this.vU = new File[c0501yv.XU];
        StringBuilder sbAppend = new StringBuilder(str).append(FilenameUtils.EXTENSION_SEPARATOR);
        int length = sbAppend.length();
        for (int i = 0; i < c0501yv.XU; i = (i & 1) + (i | 1)) {
            sbAppend.append(i);
            this.PU[i] = new File(c0501yv.uU, sbAppend.toString());
            int iUU = ZK.UU();
            short s = (short) ((iUU | 3999) & ((~iUU) | (~3999)));
            int iUU2 = ZK.UU();
            sbAppend.append(TL.JU("-#C\u0016", s, (short) (((~8683) & iUU2) | ((~iUU2) & 8683))));
            this.vU[i] = new File(c0501yv.uU, sbAppend.toString());
            sbAppend.setLength(length);
        }
    }

    public /* synthetic */ C0482xv(C0501yv c0501yv, String str, RunnableC0251Qv runnableC0251Qv) {
        this(c0501yv, str);
    }

    public static Object XXz(int i, Object... objArr) throws IOException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 5:
                throw new IOException(C0520zr.VU("s<Et-\\*4M\rF3l|e\bMVR\u0013X:K\u001c\u001a", (short) (KK.UU() ^ (-24852))) + Arrays.toString((String[]) objArr[1]));
            default:
                return null;
        }
    }

    public static IOException kU(C0482xv c0482xv, String[] strArr) throws IOException {
        return (IOException) XXz(200855, c0482xv, strArr);
    }

    private Object uXz(int i, Object... objArr) throws IOException {
        OV ov;
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                if (!Thread.holdsLock(this.VU)) {
                    throw new AssertionError();
                }
                OV[] ovArr = new OV[this.VU.XU];
                long[] jArr = (long[]) this.KU.clone();
                int i2 = 0;
                int i3 = 0;
                while (i3 < this.VU.XU) {
                    try {
                        ovArr[i3] = this.VU.IU.fCU(this.PU[i3]);
                        int i4 = 1;
                        while (i4 != 0) {
                            int i5 = i3 ^ i4;
                            i4 = (i3 & i4) << 1;
                            i3 = i5;
                        }
                    } catch (FileNotFoundException unused) {
                        while (i2 < this.VU.XU && (ov = ovArr[i2]) != null) {
                            C0269Yv.nBz(36055, ov);
                            int i6 = 1;
                            while (i6 != 0) {
                                int i7 = i2 ^ i6;
                                i6 = (i2 & i6) << 1;
                                i2 = i7;
                            }
                        }
                        return null;
                    }
                }
                return new C0265Xv(this.VU, this.gU, this.UU, ovArr, jArr, null);
            case 2:
                InterfaceC0229Jw interfaceC0229Jw = (InterfaceC0229Jw) objArr[0];
                for (long j : this.KU) {
                    interfaceC0229Jw.DCU(32).hCU(j);
                }
                return null;
            default:
                return null;
        }
    }

    public void ZsU(InterfaceC0229Jw interfaceC0229Jw) throws IOException {
        uXz(458352, interfaceC0229Jw);
    }

    public Object mnz(int i, Object... objArr) {
        return uXz(i, objArr);
    }
}
