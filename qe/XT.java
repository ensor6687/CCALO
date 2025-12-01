package qe;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final /* synthetic */ class XT {
    public static int UU = 0;

    public static C0241Nk UU(String str) throws IOException {
        C0241Nk c0241Nk;
        int i = (1043422084 | (-1043404768)) & ((~1043422084) | (~(-1043404768)));
        int iUU = Xe.UU();
        FileReader fileReader = new FileReader(new File(Lq.xU(";-!}\u0011*z\u001cNL\u0013/R[v", (short) ((iUU | i) & ((~iUU) | (~i))))));
        try {
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        bufferedReader.close();
                        fileReader.close();
                        int i2 = ((~1492026917) & 259436638) | ((~259436638) & 1492026917);
                        int i3 = ((~1469610278) & i2) | ((~i2) & 1469610278);
                        int i4 = ((~68097391) & 68116910) | ((~68116910) & 68097391);
                        int iUU2 = ZK.UU();
                        throw new IOException(LX.pU("\u0007oa#Xr=x%\u001b,pm\\uNI2?\u000ec\u001a\",)", (short) (((~i3) & iUU2) | ((~iUU2) & i3)), (short) (ZK.UU() ^ i4)));
                    }
                    try {
                        c0241Nk = new C0241Nk(line);
                    } catch (Throwable th) {
                    }
                    if (new File(c0241Nk.PU).getName().equals(str) && (c0241Nk.VU || (c0241Nk.VU && c0241Nk.vU))) {
                        break;
                    }
                } finally {
                }
            }
            bufferedReader.close();
            fileReader.close();
            return c0241Nk;
        } catch (Throwable th2) {
            try {
                fileReader.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0047 A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object uGz(int r3, java.lang.Object... r4) {
        /*
            r2 = 0
            r1 = -430309761(0xffffffffe659fe7f, float:-2.5736204E23)
            int r0 = qe.Xe.UU()
            r1 = r1 ^ r0
            int r3 = r3 % r1
            switch(r3) {
                case 4: goto L49;
                case 5: goto Le;
                default: goto Ld;
            }
        Ld:
            return r2
        Le:
            r0 = 0
            r0 = r4[r0]
            java.lang.Character r0 = (java.lang.Character) r0
            char r1 = r0.charValue()
            r0 = 9
            if (r1 == r0) goto L47
            r0 = 32
            if (r1 == r0) goto L47
            r0 = 34
            if (r1 == r0) goto L47
            r0 = 44
            if (r1 == r0) goto L47
            r0 = 47
            if (r1 == r0) goto L47
            r0 = 123(0x7b, float:1.72E-43)
            if (r1 == r0) goto L47
            r0 = 125(0x7d, float:1.75E-43)
            if (r1 == r0) goto L47
            r0 = 40
            if (r1 == r0) goto L47
            r0 = 41
            if (r1 == r0) goto L47
            switch(r1) {
                case 58: goto L47;
                case 59: goto L47;
                case 60: goto L47;
                case 61: goto L47;
                case 62: goto L47;
                case 63: goto L47;
                case 64: goto L47;
                default: goto L3e;
            }
        L3e:
            switch(r1) {
                case 91: goto L47;
                case 92: goto L47;
                case 93: goto L47;
                default: goto L41;
            }
        L41:
            r0 = 0
        L42:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            goto L67
        L47:
            r0 = 1
            goto L42
        L49:
            r0 = 0
            r3 = r4[r0]
            java.util.Timer r3 = (java.util.Timer) r3
            r0 = 1
            r2 = r4[r0]
            qe.Hx r2 = (qe.C0224Hx) r2
            r0 = 2
            r0 = r4[r0]
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r3.schedule(r2, r0)     // Catch: java.lang.RuntimeException -> L60
            goto L62
        L60:
            r0 = 0
            goto L63
        L62:
            r0 = 1
        L63:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L67:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: qe.XT.uGz(int, java.lang.Object[]):java.lang.Object");
    }
}
