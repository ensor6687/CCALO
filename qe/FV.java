package qe;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class FV implements InterfaceC0210Bv {
    public final /* synthetic */ EW UU;

    FV(EW ew) {
        this.UU = ew;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v116, types: [int] */
    /* JADX WARN: Type inference failed for: r0v131, types: [int] */
    public static ApplicationInfo UU() throws Throwable {
        int iUU = C0333iU.UU() ^ (548759337 ^ 409071889);
        int iUU2 = Xe.UU() ^ ((466340814 | 40732910) & ((~466340814) | (~40732910)));
        int iUU3 = C0478xe.UU();
        short s = (short) (((~iUU) & iUU3) | ((~iUU3) & iUU));
        short sUU = (short) (C0478xe.UU() ^ iUU2);
        int[] iArr = new int["mb,Dk".length()];
        Xr xr = new Xr("mb,Dk");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm) - (s + s2);
            iArr[s2] = abstractC0283bUUU.kj((iBj & sUU) + (iBj | sUU));
            s2 = (s2 & 1) + (s2 | 1);
        }
        Object[] objArr = new Object[0];
        int iUU4 = C0478xe.UU();
        int i = 131219745 ^ (-160889119);
        int i2 = ((~i) & iUU4) | ((~iUU4) & i);
        int i3 = (1126464555 | (-1126443032)) & ((~1126464555) | (~(-1126443032)));
        int iUU5 = qd.UU();
        Method declaredMethod = Class.forName(new String(iArr, 0, s2)).getDeclaredMethod(TL.JU("[{", (short) (((~i2) & iUU5) | ((~iUU5) & i2)), (short) (qd.UU() ^ i3)), new Class[0]);
        try {
            declaredMethod.setAccessible(true);
            Context context = (Context) declaredMethod.invoke(null, objArr);
            int i4 = 1395344291 ^ 1057673934;
            int i5 = ((~(-1814140835)) & i4) | ((~i4) & (-1814140835));
            int iUU6 = Xe.UU();
            short s3 = (short) ((iUU6 | i5) & ((~iUU6) | (~i5)));
            int[] iArr2 = new int["Y\u001b=l7t]|s\u0011\u0010:|yqr?o\u0014d\u0017O3".length()];
            Xr xr2 = new Xr("Y\u001b=l7t]|s\u0011\u0010:|yqr?o\u0014d\u0017O3");
            int i6 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                short s4 = C0495yd.UU[i6 % C0495yd.UU.length];
                short s5 = s3;
                int i7 = i6;
                while (i7 != 0) {
                    int i8 = s5 ^ i7;
                    i7 = (s5 & i7) << 1;
                    s5 = i8 == true ? 1 : 0;
                }
                iArr2[i6] = abstractC0283bUUU2.kj(iBj2 - (s4 ^ s5));
                i6 = (i6 & 1) + (i6 | 1);
            }
            Class<?> cls = Class.forName(new String(iArr2, 0, i6));
            Class<?>[] clsArr = new Class[0];
            Object[] objArr2 = new Object[0];
            int i9 = (1368922929 | 1368935820) & ((~1368922929) | (~1368935820));
            int iUU7 = ZK.UU();
            short s6 = (short) (((~i9) & iUU7) | ((~iUU7) & i9));
            int[] iArr3 = new int["YVd?OPWLQN5HTFKHT".length()];
            Xr xr3 = new Xr("YVd?OPWLQN5HTFKHT");
            short s7 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                int iBj3 = abstractC0283bUUU3.bj(iHm3);
                int i10 = s6 + s7;
                iArr3[s7] = abstractC0283bUUU3.kj((i10 & iBj3) + (i10 | iBj3));
                s7 = (s7 & 1) + (s7 | 1);
            }
            Method method = cls.getMethod(new String(iArr3, 0, s7), clsArr);
            try {
                method.setAccessible(true);
                PackageManager packageManager = (PackageManager) method.invoke(context, objArr2);
                int i11 = ((~(-1578091694)) & 1578074199) | ((~1578074199) & (-1578091694));
                int iUU8 = C0478xe.UU();
                Object[] objArr3 = new Object[0];
                int i12 = (1092567042 | (-1092576123)) & ((~1092567042) | (~(-1092576123)));
                int iUU9 = Xe.UU();
                Method method2 = Class.forName(C0317gZ.KU("codqmf`)]hfk[ch!5`^cSe`", (short) ((iUU8 | i11) & ((~iUU8) | (~i11))))).getMethod(C0300eb.QU("\u0013\u0010\"|\u0011\u0012\u001d\u0012\u000b\bs\u0006\u0015\f", (short) ((iUU9 | i12) & ((~iUU9) | (~i12)))), new Class[0]);
                try {
                    method2.setAccessible(true);
                    String str = (String) method2.invoke(context, objArr3);
                    int i13 = 858991363 ^ 1710315848;
                    int i14 = (i13 | (-1455573020)) & ((~i13) | (~(-1455573020)));
                    int i15 = ((241359600 | 285110004) & ((~241359600) | (~285110004))) ^ (-513583405);
                    int iUU10 = Bf.UU();
                    short s8 = (short) (((~i14) & iUU10) | ((~iUU10) & i14));
                    int iUU11 = Bf.UU();
                    try {
                        Class<?> cls2 = Class.forName(C0290cX.uU("KWLYUNH\u0011EPNSCKP\tJF\u0006'78?496\u001d0<.30<", s8, (short) (((~i15) & iUU11) | ((~iUU11) & i15))));
                        Class<?>[] clsArr2 = new Class[((~1327598562) & 1327598560) | ((~1327598560) & 1327598562)];
                        clsArr2[0] = Class.forName(C0470xS.kU(":2H4\u0002A7E?\u0007-ONFLF", (short) (KK.UU() ^ (699709631 ^ (-699708644)))));
                        clsArr2[1] = Integer.TYPE;
                        Object[] objArr4 = new Object[1347192584 ^ 1347192586];
                        objArr4[0] = str;
                        objArr4[1] = 128;
                        int i16 = ((598045106 | 1871003769) & ((~598045106) | (~1871003769))) ^ (-1277174312);
                        int iUU12 = qd.UU();
                        Method method3 = cls2.getMethod(C0388nq.GU("pm{GutokdasgljDh_g", (short) (((~i16) & iUU12) | ((~iUU12) & i16)), (short) (qd.UU() ^ (222451454 ^ (-222431588)))), clsArr2);
                        try {
                            method3.setAccessible(true);
                            return (ApplicationInfo) method3.invoke(packageManager, objArr4);
                        } catch (InvocationTargetException e) {
                            throw e.getCause();
                        }
                    } catch (PackageManager.NameNotFoundException e2) {
                        return null;
                    }
                } catch (InvocationTargetException e3) {
                    throw e3.getCause();
                }
            } catch (InvocationTargetException e4) {
                throw e4.getCause();
            }
        } catch (InvocationTargetException e5) {
            throw e5.getCause();
        }
    }

    private Object zdz(int i, Object... objArr) throws IOException {
        C0243Ov c0243OvPU;
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 377:
                return EW.vU(this.UU, (C0222Hv) objArr[0]);
            case TypedValues.Cycle.TYPE_CURVE_FIT /* 401 */:
                HN hn = (HN) objArr[0];
                EW ew = this.UU;
                synchronized (ew) {
                    int i2 = ew.kU;
                    ew.kU = (i2 & 1) + (i2 | 1);
                    if (hn.bU != null) {
                        ew.bU++;
                    } else if (hn.UU != null) {
                        ew.UU++;
                    }
                }
                return null;
            case TypedValues.Cycle.TYPE_WAVE_PHASE /* 425 */:
                EW ew2 = this.UU;
                synchronized (ew2) {
                    ew2.UU++;
                }
                return null;
            case 739:
                C0222Hv c0222Hv = (C0222Hv) objArr[0];
                C0222Hv c0222Hv2 = (C0222Hv) objArr[1];
                EW ew3 = this.UU;
                Ys ys = new Ys(c0222Hv2);
                C0265Xv c0265Xv = ((GV) c0222Hv.VU).gU;
                try {
                    c0243OvPU = C0501yv.PU(c0265Xv.KU, c0265Xv.bU, c0265Xv.UU);
                    if (c0243OvPU == null) {
                        return null;
                    }
                    try {
                        ys.jq(c0243OvPU);
                        c0243OvPU.bQ();
                        return null;
                    } catch (IOException unused) {
                        if (c0243OvPU == null) {
                            return null;
                        }
                        try {
                            c0243OvPU.UQ();
                            return null;
                        } catch (IOException unused2) {
                            return null;
                        }
                    }
                } catch (IOException unused3) {
                    c0243OvPU = null;
                }
            case 2561:
                return (C0222Hv) this.UU.mnz(56654, (C0234Kv) objArr[0]);
            case 3772:
                EW.pU(this.UU, (C0234Kv) objArr[0]);
                return null;
            default:
                return null;
        }
    }

    @Override // qe.InterfaceC0210Bv
    public KN HcU(C0222Hv c0222Hv) throws IOException {
        return (KN) zdz(129127, c0222Hv);
    }

    @Override // qe.InterfaceC0210Bv
    public void cCU(C0222Hv c0222Hv, C0222Hv c0222Hv2) throws IOException {
        zdz(268539, c0222Hv, c0222Hv2);
    }

    @Override // qe.InterfaceC0210Bv
    public C0222Hv hvU(C0234Kv c0234Kv) throws IOException {
        return (C0222Hv) zdz(115861, c0234Kv);
    }

    @Override // qe.InterfaceC0210Bv
    public Object mnz(int i, Object... objArr) {
        return zdz(i, objArr);
    }

    @Override // qe.InterfaceC0210Bv
    public void pcU(C0234Kv c0234Kv) throws IOException {
        zdz(348822, c0234Kv);
    }
}
