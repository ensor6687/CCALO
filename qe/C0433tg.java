package qe;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: qe.tg, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class C0433tg implements Enumeration {
    public HashSet<String> UU;
    public Iterator<String> bU;

    public C0433tg() throws IOException {
        int iUU = Xe.UU();
        int i = ((~1727668692) & 2136742386) | ((~2136742386) & 1727668692);
        int i2 = (iUU | i) & ((~iUU) | (~i));
        int iUU2 = qd.UU();
        short s = (short) (((~i2) & iUU2) | ((~iUU2) & i2));
        int[] iArr = new int["\u0004DEA4~B392y7*8:".length()];
        Xr xr = new Xr("\u0004DEA4~B392y7*8:");
        int i3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int i4 = (s & s) + (s | s);
            iArr[i3] = abstractC0283bUUU.kj((i4 & i3) + (i4 | i3) + abstractC0283bUUU.bj(iHm));
            int i5 = 1;
            while (i5 != 0) {
                int i6 = i3 ^ i5;
                i5 = (i3 & i5) << 1;
                i3 = i6;
            }
        }
        ndU(new File(new String(iArr, 0, i3)));
    }

    public C0433tg(String str) {
        JdU(str);
    }

    public static boolean Ke(String str) {
        int i = (1425945503 | 157677262) & ((~1425945503) | (~157677262));
        int i2 = ((~1570478616) & i) | ((~i) & 1570478616);
        int iUU = C0333iU.UU();
        short s = (short) (((~i2) & iUU) | ((~iUU) & i2));
        int[] iArr = new int["DE".length()];
        Xr xr = new Xr("DE");
        int i3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i4 = (s | i3) & ((~s) | (~i3));
            while (iBj != 0) {
                int i5 = i4 ^ iBj;
                iBj = (i4 & iBj) << 1;
                i4 = i5;
            }
            iArr[i3] = abstractC0283bUUU.kj(i4);
            i3++;
        }
        String str2 = new String(iArr, 0, i3);
        char cCharAt = str2.charAt(0);
        int i6 = ((~19714710) & 2061461875) | ((~2061461875) & 19714710);
        if (cCharAt != (((~2079570926) & i6) | ((~i6) & 2079570926))) {
            return false;
        }
        char[] charArray = str2.toCharArray();
        int i7 = 0;
        int length = charArray.length;
        int i8 = 0;
        while (i8 < length) {
            char c = charArray[i8];
            i7 = ((~c) & i7) | ((~i7) & c);
            int i9 = 1;
            while (i9 != 0) {
                int i10 = i8 ^ i9;
                i9 = (i8 & i9) << 1;
                i8 = i10;
            }
        }
        return i7 == 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [int] */
    public void JdU(String str) {
        this.UU = new HashSet<>();
        int i = ((~368527492) & 103459618) | ((~103459618) & 368527492);
        int i2 = (i | (-333314746)) & ((~i) | (~(-333314746)));
        int i3 = ((194540954 | 1523469071) & ((~194540954) | (~1523469071))) ^ (-1364612596);
        int iUU = Xe.UU();
        short s = (short) (((~i2) & iUU) | ((~iUU) & i2));
        short sUU = (short) (Xe.UU() ^ i3);
        int[] iArr = new int[":O\u001b7H".length()];
        Xr xr = new Xr(":O\u001b7H");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i4 = s + s2;
            while (iBj != 0) {
                int i5 = i4 ^ iBj;
                iBj = (i4 & iBj) << 1;
                i4 = i5;
            }
            iArr[s2] = abstractC0283bUUU.kj(i4 - sUU);
            s2 = (s2 & 1) + (s2 | 1);
        }
        for (String str2 : str.split(new String(iArr, 0, s2))) {
            jdU(str2);
        }
        this.bU = this.UU.iterator();
    }

    @Override // java.util.Enumeration
    public boolean hasMoreElements() {
        return this.bU.hasNext();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x01b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void jdU(java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 501
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qe.C0433tg.jdU(java.lang.String):void");
    }

    public void ndU(File file) throws IOException {
        if (file == null) {
            throw new FileNotFoundException();
        }
        this.UU = new HashSet<>();
        FileReader fileReader = new FileReader(file);
        try {
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        bufferedReader.close();
                        fileReader.close();
                        this.bU = this.UU.iterator();
                        return;
                    }
                    jdU(line);
                } finally {
                }
            }
        } catch (Throwable th) {
            try {
                fileReader.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // java.util.Enumeration
    /* renamed from: pdU, reason: merged with bridge method [inline-methods] */
    public String nextElement() {
        return this.bU.next();
    }
}
