package qe;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class Hf {
    public final String UU;
    public final DZ bU;

    /* JADX WARN: Removed duplicated region for block: B:7:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public Hf(byte[] r7, boolean r8, boolean r9) throws java.io.IOException {
        /*
            r6 = this;
            r6.<init>()
            qe.LK r4 = new qe.LK
            r4.<init>(r7, r8, r9)
            int r5 = android.os.Build.VERSION.SDK_INT
            int r3 = qe.Xe.UU()
            r0 = 1125630617(0x4317c299, float:151.76015)
            r2 = -1521604371(0xffffffffa54e28ed, float:-1.7881518E-16)
            int r1 = ~r2
            r1 = r1 & r0
            int r0 = ~r0
            r0 = r0 & r2
            r1 = r1 | r0
            r3 = r3 ^ r1
            if (r5 == r3) goto L35
            int r5 = android.os.Build.VERSION.SDK_INT
            r0 = 227761208(0xd935c38, float:9.081775E-31)
            r1 = 2010942695(0x77dc8ce7, float:8.946587E33)
            int r3 = ~r1
            r3 = r3 & r0
            int r0 = ~r0
            r0 = r0 & r1
            r3 = r3 | r0
            r2 = 2052051145(0x7a4fd0c9, float:2.6976003E35)
            int r1 = ~r2
            r1 = r1 & r3
            int r0 = ~r3
            r0 = r0 & r2
            r1 = r1 | r0
            if (r5 != r1) goto L86
            if (r8 != 0) goto L86
        L35:
            r0 = 1
        L36:
            r3 = 0
            if (r0 == 0) goto L54
            int r1 = qe.ZK.UU()
            r0 = 1651574893(0x6271086d, float:1.1115681E21)
            r2 = r1 | r0
            int r1 = ~r1
            int r0 = ~r0
            r1 = r1 | r0
            r2 = r2 & r1
            byte[] r0 = new byte[r2]
            r4.read(r0)
            java.lang.String r0 = r6.bU(r0)
            r6.UU = r0
            r6.bU = r3
        L53:
            return
        L54:
            int r0 = qe.C0448vN.UU(r8)
            byte[] r0 = new byte[r0]
            r4.read(r0)
            if (r8 == 0) goto L7a
            int r0 = qe.C0333iU.UU()
            r2 = -953468940(0xffffffffc72b37f4, float:-43831.953)
            int r1 = ~r2
            r1 = r1 & r0
            int r0 = ~r0
            r0 = r0 & r2
            r1 = r1 | r0
        L6b:
            byte[] r1 = new byte[r1]
            r4.read(r1)
            qe.DZ r0 = new qe.DZ
            r0.<init>(r1, r8, r9)
            r6.bU = r0
            r6.UU = r3
            goto L53
        L7a:
            r0 = 542785208(0x205a3eb8, float:1.848607E-19)
            r2 = 542785204(0x205a3eb4, float:1.8486065E-19)
            int r1 = ~r2
            r1 = r1 & r0
            int r0 = ~r0
            r0 = r0 & r2
            r1 = r1 | r0
            goto L6b
        L86:
            r0 = 0
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: qe.Hf.<init>(byte[], boolean, boolean):void");
    }

    private String bU(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        boolean z = false;
        for (int i = 0; i < (C0333iU.UU() ^ (1987273448 ^ (-1319611004))); i++) {
            byte b = bArr[i];
            if (z) {
                if (b != 0) {
                    return null;
                }
            } else if (b == 0) {
                z = true;
            } else {
                if (!C0449vV.kU(b)) {
                    return null;
                }
                sb.append((int) b);
            }
        }
        if (z) {
            return sb.toString();
        }
        return null;
    }
}
