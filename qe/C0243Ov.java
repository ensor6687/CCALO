package qe;

import java.io.FileNotFoundException;
import java.io.IOException;

/* renamed from: qe.Ov, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0243Ov {
    public final /* synthetic */ C0501yv KU;
    public boolean UU;
    public boolean bU;
    public final boolean[] gU;
    public final C0482xv kU;

    private C0243Ov(C0501yv c0501yv, C0482xv c0482xv) {
        this.KU = c0501yv;
        this.kU = c0482xv;
        this.gU = c0482xv.kU ? null : new boolean[c0501yv.XU];
    }

    public /* synthetic */ C0243Ov(C0501yv c0501yv, C0482xv c0482xv, RunnableC0251Qv runnableC0251Qv) {
        this(c0501yv, c0482xv);
    }

    private Object Vwz(int i, Object... objArr) {
        Object c0470xS = null;
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                synchronized (this.KU) {
                    C0501yv.jU(this.KU, this, false);
                }
                return c0470xS;
            case 2:
                synchronized (this.KU) {
                    if (!this.UU) {
                        try {
                            C0501yv.jU(this.KU, this, false);
                        } catch (IOException unused) {
                        }
                    }
                }
                return c0470xS;
            case 3:
                synchronized (this.KU) {
                    if (this.bU) {
                        C0501yv.jU(this.KU, this, false);
                        C0501yv.ke(this.KU, this.kU);
                    } else {
                        C0501yv.jU(this.KU, this, true);
                    }
                    this.UU = true;
                }
                return c0470xS;
            case 4:
                int iIntValue = ((Integer) objArr[0]).intValue();
                synchronized (this.KU) {
                    if (this.kU.bU != this) {
                        throw new IllegalStateException();
                    }
                    if (!this.kU.kU) {
                        this.gU[iIntValue] = true;
                    }
                    try {
                        c0470xS = new C0470xS(this, this.KU.IU.bCU(this.kU.vU[iIntValue]));
                    } catch (FileNotFoundException unused2) {
                        c0470xS = C0501yv.UZ;
                    }
                }
                return c0470xS;
            case 5:
                int iIntValue2 = ((Integer) objArr[0]).intValue();
                synchronized (this.KU) {
                    if (this.kU.bU != this) {
                        throw new IllegalStateException();
                    }
                    c0470xS = null;
                    if (this.kU.kU) {
                        try {
                            c0470xS = this.KU.IU.fCU(this.kU.PU[iIntValue2]);
                        } catch (FileNotFoundException unused3) {
                        }
                    }
                }
                return c0470xS;
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x01df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object rwz(int r9, java.lang.Object... r10) {
        /*
            Method dump skipped, instructions count: 528
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qe.C0243Ov.rwz(int, java.lang.Object[]):java.lang.Object");
    }

    public OV Mz(int i) throws IOException {
        return (OV) Vwz(365655, Integer.valueOf(i));
    }

    public void UQ() throws IOException {
        Vwz(216301, new Object[0]);
    }

    public InterfaceC0372lV Yz(int i) throws IOException {
        return (InterfaceC0372lV) Vwz(412004, Integer.valueOf(i));
    }

    public void bQ() throws IOException {
        Vwz(61803, new Object[0]);
    }

    public Object mnz(int i, Object... objArr) {
        return Vwz(i, objArr);
    }
}
