package qe;

import java.io.IOException;

/* renamed from: qe.jH, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0341jH implements InterfaceC0372lV {
    private static final long KU = 16384;
    static final /* synthetic */ boolean PU = false;
    public boolean UU;
    public boolean bU;
    public final /* synthetic */ ZC gU;
    public final C0431tL kU = new C0431tL();

    C0341jH(ZC zc) {
        this.gU = zc;
    }

    private void UU(boolean z) throws InterruptedException, IOException {
        mTz(494403, Boolean.valueOf(z));
    }

    private Object mTz(int i, Object... objArr) throws InterruptedException, IOException {
        long jMin;
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 3:
                boolean zBooleanValue = ((Boolean) objArr[0]).booleanValue();
                synchronized (this.gU) {
                    this.gU.xU.mnz(463510, new Object[0]);
                    while (this.gU.UU <= 0 && !this.bU && !this.UU && this.gU.gU == null) {
                        try {
                            ZC.VU(this.gU);
                        } finally {
                        }
                    }
                    this.gU.xU.RKU();
                    ZC.mBz(324468, this.gU);
                    jMin = Math.min(this.gU.UU, this.kU.UU);
                    this.gU.UU -= jMin;
                }
                this.gU.xU.mnz(139060, new Object[0]);
                try {
                    this.gU.XU.tsU(this.gU.PU, zBooleanValue && jMin == this.kU.UU, this.kU, jMin);
                    return null;
                } finally {
                }
            case 388:
                this.kU.LCU((C0431tL) objArr[0], ((Long) objArr[1]).longValue());
                while (this.kU.UU >= 16384) {
                    UU(false);
                }
                return null;
            case 844:
                synchronized (this.gU) {
                    if (!this.UU) {
                        if (!this.gU.KU.bU) {
                            if (this.kU.UU > 0) {
                                while (this.kU.UU > 0) {
                                    UU(true);
                                }
                            } else {
                                this.gU.XU.tsU(this.gU.PU, true, null, 0L);
                            }
                        }
                        synchronized (this.gU) {
                            this.UU = true;
                        }
                        this.gU.XU.qsU();
                        ZC.mBz(149366, this.gU);
                    }
                }
                return null;
            case 1317:
                synchronized (this.gU) {
                    ZC.mBz(324468, this.gU);
                }
                while (this.kU.UU > 0) {
                    UU(false);
                    this.gU.XU.qsU();
                }
                return null;
            case 4252:
                return this.gU.xU;
            default:
                return null;
        }
    }

    @Override // qe.InterfaceC0372lV
    public void LCU(C0431tL c0431tL, long j) throws InterruptedException, IOException {
        mTz(165188, c0431tL, Long.valueOf(j));
    }

    @Override // qe.InterfaceC0372lV, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws InterruptedException, IOException {
        mTz(242894, new Object[0]);
    }

    @Override // qe.InterfaceC0372lV, java.io.Flushable
    public void flush() throws InterruptedException, IOException {
        mTz(207317, new Object[0]);
    }

    @Override // qe.InterfaceC0372lV
    public Object mnz(int i, Object... objArr) {
        return mTz(i, objArr);
    }

    @Override // qe.InterfaceC0372lV
    public C0472xV sCU() {
        return (C0472xV) mTz(194802, new Object[0]);
    }
}
