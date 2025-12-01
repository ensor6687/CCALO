package qe;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class VL extends AbstractC0436tw {
    public final /* synthetic */ BV bU;
    public final /* synthetic */ C0243Ov gU;
    final /* synthetic */ EW kU;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VL(BV bv, InterfaceC0372lV interfaceC0372lV, EW ew, C0243Ov c0243Ov) {
        super(interfaceC0372lV);
        this.bU = bv;
        this.kU = ew;
        this.gU = c0243Ov;
    }

    private Object Cmz(int i, Object... objArr) throws IOException {
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 844:
                synchronized (this.bU.KU) {
                    if (!this.bU.kU) {
                        this.bU.kU = true;
                        this.bU.KU.KU++;
                        super.close();
                        this.gU.bQ();
                    }
                }
                return null;
            default:
                return super.mnz(iUU, objArr);
        }
    }

    public static String KU(String str) {
        StringBuilder sb = new StringBuilder();
        try {
            FileReader fileReader = new FileReader(str);
            try {
                BufferedReader bufferedReader = new BufferedReader(fileReader);
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        sb.append(line);
                        int i = (2027787358 | 1693137539) & ((~2027787358) | (~1693137539));
                        int i2 = ((~(-473362477)) & i) | ((~i) & (-473362477));
                        int i3 = ((~(-1427048639)) & 1427070139) | ((~1427070139) & (-1427048639));
                        int iUU = KK.UU();
                        short s = (short) ((iUU | i2) & ((~iUU) | (~i2)));
                        int iUU2 = KK.UU();
                        sb.append(C0388nq.GU("w", s, (short) (((~i3) & iUU2) | ((~iUU2) & i3))));
                    } finally {
                    }
                }
                bufferedReader.close();
                fileReader.close();
            } finally {
            }
        } catch (Throwable th) {
        }
        return sb.toString();
    }

    public static String[] QU(String str) throws IOException {
        ArrayList arrayList = new ArrayList();
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(str));
            try {
                for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                    arrayList.add(new String(line.getBytes(), StandardCharsets.UTF_8));
                }
                bufferedReader.close();
                arrayList.trimToSize();
                String[] strArr = new String[arrayList.size()];
                arrayList.toArray(strArr);
                return strArr;
            } finally {
            }
        } catch (Exception e) {
            return null;
        }
    }

    @Override // qe.AbstractC0436tw, qe.InterfaceC0372lV, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        Cmz(16294, new Object[0]);
    }

    @Override // qe.AbstractC0436tw, qe.InterfaceC0372lV
    public Object mnz(int i, Object... objArr) {
        return Cmz(i, objArr);
    }
}
