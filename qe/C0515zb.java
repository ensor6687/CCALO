package qe;

import java.io.IOException;

/* renamed from: qe.zb, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class C0515zb extends C0493yZ {
    private final long xU;

    public C0515zb(C0241Nk c0241Nk) throws IOException {
        super(c0241Nk.PU);
        this.xU = c0241Nk.bU;
    }

    public long asU(String str) throws IOException {
        long jHsU = hsU(str);
        if (jHsU == 0) {
            return 0L;
        }
        long j = this.xU;
        while (jHsU != 0) {
            long j2 = j ^ jHsU;
            jHsU = (j & jHsU) << 1;
            j = j2;
        }
        return j;
    }
}
