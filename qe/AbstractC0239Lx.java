package qe;

import java.util.Timer;

/* renamed from: qe.Lx, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public abstract class AbstractC0239Lx {
    public final String KU;
    public final C0425qx PU;
    public long UU;
    public Timer bU;
    public boolean gU;
    public InterfaceC0242Nx kU;

    public AbstractC0239Lx(C0425qx c0425qx, String str, InterfaceC0242Nx interfaceC0242Nx) {
        this.PU = c0425qx;
        this.KU = str;
        this.kU = interfaceC0242Nx;
    }

    private Object lwz(int i, Object... objArr) {
        long j;
        InterfaceC0242Nx interfaceC0242Nx;
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 2:
                synchronized (this) {
                    j = this.UU;
                }
                return Long.valueOf(j);
            case 3:
                synchronized (this) {
                    interfaceC0242Nx = this.kU;
                }
                return interfaceC0242Nx;
            case 4:
                long jLongValue = ((Long) objArr[0]).longValue();
                if (jLongValue < 0) {
                    jLongValue = 0;
                }
                synchronized (this) {
                    this.UU = jLongValue;
                }
                if (jLongValue == 0 || !((Boolean) this.PU.mnz(453223, new Object[0])).booleanValue()) {
                    return null;
                }
                synchronized (this) {
                    if (this.bU == null) {
                        this.bU = new Timer(this.KU);
                    }
                    if (!this.gU) {
                        this.gU = ((Boolean) XT.uGz(175104, this.bU, new C0224Hx(this, null), Long.valueOf(jLongValue))).booleanValue();
                    }
                }
                return null;
            case 5:
                InterfaceC0242Nx interfaceC0242Nx2 = (InterfaceC0242Nx) objArr[0];
                synchronized (this) {
                    this.kU = interfaceC0242Nx2;
                }
                return null;
            case 6:
                mnz(108154, Long.valueOf(((Long) mnz(494402, new Object[0])).longValue()));
                return null;
            case 7:
                synchronized (this) {
                    Timer timer = this.bU;
                    if (timer != null) {
                        this.gU = false;
                        timer.cancel();
                    }
                }
                return null;
            case 8:
            default:
                return null;
            case 9:
                InterfaceC0242Nx interfaceC0242Nx3 = this.kU;
                byte[] bArr = null;
                if (interfaceC0242Nx3 == null) {
                    return null;
                }
                try {
                    bArr = (byte[]) interfaceC0242Nx3.mnz(87964, new Object[0]);
                    return bArr;
                } catch (Throwable unused) {
                    return bArr;
                }
        }
    }

    public static Object zwz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 10:
                AbstractC0239Lx abstractC0239Lx = (AbstractC0239Lx) objArr[0];
                synchronized (abstractC0239Lx) {
                    if (abstractC0239Lx.UU == 0 || !((Boolean) abstractC0239Lx.PU.mnz(185423, new Object[0])).booleanValue()) {
                        abstractC0239Lx.gU = false;
                    } else {
                        abstractC0239Lx.gU = ((Boolean) XT.uGz(175104, abstractC0239Lx.bU, new C0224Hx(abstractC0239Lx, null), Long.valueOf(abstractC0239Lx.UU))).booleanValue();
                    }
                }
                return null;
            default:
                return null;
        }
    }

    public Object mnz(int i, Object... objArr) {
        return lwz(i, objArr);
    }
}
