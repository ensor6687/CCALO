package qe;

import java.io.IOException;

/* renamed from: qe.iq, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class C0339iq extends AbstractC0436tw {
    public long bU;
    public final /* synthetic */ Fq kU;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0339iq(Fq fq, InterfaceC0372lV interfaceC0372lV) {
        super(interfaceC0372lV);
        this.kU = fq;
        this.bU = 0L;
    }

    public static boolean iU(int i) {
        for (int i2 = 0; i2 < i % 10; i2 = (i2 & 4) + (i2 | 4)) {
            if (i2 == i || i == C0368kv.bU.length()) {
                return true;
            }
        }
        return false;
    }

    private Object zTz(int i, Object... objArr) throws IOException {
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 388:
                C0431tL c0431tL = (C0431tL) objArr[0];
                long jLongValue = ((Long) objArr[1]).longValue();
                super.LCU(c0431tL, jLongValue);
                this.bU += jLongValue;
                this.kU.kU.mnz(18339, Long.valueOf(this.bU), Long.valueOf(this.kU.Zl()));
                return null;
            default:
                return super.mnz(iUU, objArr);
        }
    }

    @Override // qe.AbstractC0436tw, qe.InterfaceC0372lV
    public void LCU(C0431tL c0431tL, long j) throws IOException {
        zTz(407238, c0431tL, Long.valueOf(j));
    }

    @Override // qe.AbstractC0436tw, qe.InterfaceC0372lV
    public Object mnz(int i, Object... objArr) {
        return zTz(i, objArr);
    }
}
