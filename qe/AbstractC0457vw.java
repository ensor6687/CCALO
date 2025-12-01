package qe;

import java.io.IOException;

/* renamed from: qe.vw, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public abstract class AbstractC0457vw implements OV {
    public boolean UU;
    public final C0395ow bU;
    public final /* synthetic */ C0238Lw kU;

    private AbstractC0457vw(C0238Lw c0238Lw) {
        this.kU = c0238Lw;
        this.bU = new C0395ow(c0238Lw.KU.sCU());
    }

    private Object quz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                boolean zBooleanValue = ((Boolean) objArr[0]).booleanValue();
                if (this.kU.UU == 6) {
                    return null;
                }
                if (this.kU.UU == 5) {
                    C0238Lw.vpz(195707, this.kU, this.bU);
                    this.kU.UU = 6;
                    if (this.kU.gU == null) {
                        return null;
                    }
                    this.kU.gU.mnz(298708, Boolean.valueOf((zBooleanValue || 1 != 0) && (!zBooleanValue || 1 == 0)), this.kU);
                    return null;
                }
                short sUU = (short) (Bf.UU() ^ (-14118));
                short sUU2 = (short) (Bf.UU() ^ (-5322));
                int[] iArr = new int["\\\\HZJ\u001e\u0003".length()];
                Xr xr = new Xr("\\\\HZJ\u001e\u0003");
                int i2 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    short s = sUU;
                    int i3 = i2;
                    while (i3 != 0) {
                        int i4 = s ^ i3;
                        i3 = (s & i3) << 1;
                        s = i4 == true ? 1 : 0;
                    }
                    while (iBj != 0) {
                        int i5 = s ^ iBj;
                        iBj = (s & iBj) << 1;
                        s = i5 == true ? 1 : 0;
                    }
                    iArr[i2] = abstractC0283bUUU.kj((s & sUU2) + (s | sUU2));
                    int i6 = 1;
                    while (i6 != 0) {
                        int i7 = i2 ^ i6;
                        i6 = (i2 & i6) << 1;
                        i2 = i7;
                    }
                }
                throw new IllegalStateException(new String(iArr, 0, i2) + this.kU.UU);
            case 4252:
                return this.bU;
            default:
                return null;
        }
    }

    @Override // qe.OV
    public Object mnz(int i, Object... objArr) {
        return quz(i, objArr);
    }

    @Override // qe.OV
    public C0472xV sCU() {
        return (C0472xV) quz(261752, new Object[0]);
    }

    public final void zfU(boolean z) throws IOException {
        quz(303851, Boolean.valueOf(z));
    }
}
