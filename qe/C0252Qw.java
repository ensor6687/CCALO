package qe;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.ProtocolException;

/* renamed from: qe.Qw, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class C0252Qw implements QP {
    public static int VU = 2048;
    public int UU;
    public final int bU;
    public final /* synthetic */ C0469xN gU;
    public final C0234Kv kU;

    public C0252Qw(C0469xN c0469xN, int i, C0234Kv c0234Kv) {
        this.gU = c0469xN;
        this.bU = i;
        this.kU = c0234Kv;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v124, types: [int] */
    private Object Kwz(int i, Object... objArr) throws IOException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 358:
                C0234Kv c0234Kv = (C0234Kv) objArr[0];
                this.UU++;
                int i2 = this.bU;
                int iUU = ZK.UU();
                short s = (short) (((~31771) & iUU) | ((~iUU) & 31771));
                short sUU = (short) (ZK.UU() ^ 15083);
                int[] iArr = new int["\u0017enmo\u001c`_kl!rushkll13+q\u0006or\u0005}\f3\u0004\u0004y|".length()];
                Xr xr = new Xr("\u0017enmo\u001c`_kl!rushkll13+q\u0006or\u0005}\f3\u0004\u0004y|");
                int i3 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    short s2 = s;
                    int i4 = i3;
                    while (i4 != 0) {
                        int i5 = s2 ^ i4;
                        i4 = (s2 & i4) << 1;
                        s2 = i5 == true ? 1 : 0;
                    }
                    int i6 = iBj - s2;
                    int i7 = sUU;
                    while (i7 != 0) {
                        int i8 = i6 ^ i7;
                        i7 = (i6 & i7) << 1;
                        i6 = i8;
                    }
                    iArr[i3] = abstractC0283bUUU.kj(i6);
                    i3++;
                }
                String str = new String(iArr, 0, i3);
                int iUU2 = Bf.UU();
                short s3 = (short) ((iUU2 | (-5876)) & ((~iUU2) | (~(-5876))));
                int iUU3 = Bf.UU();
                short s4 = (short) (((~(-21638)) & iUU3) | ((~iUU3) & (-21638)));
                int[] iArr2 = new int["Ci'Hf\n0\u0013r(\r,Nm Is\r?K".length()];
                Xr xr2 = new Xr("Ci'Hf\n0\u0013r(\r,Nm Is\r?K");
                short s5 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    int iBj2 = abstractC0283bUUU2.bj(iHm2);
                    int i9 = s5 * s4;
                    iArr2[s5] = abstractC0283bUUU2.kj((((~s3) & i9) | ((~i9) & s3)) + iBj2);
                    s5 = (s5 & 1) + (s5 | 1);
                }
                String str2 = new String(iArr2, 0, s5);
                if (i2 > 0) {
                    InterfaceC0488yP interfaceC0488yP = this.gU.XU.VU.get(this.bU - 1);
                    Xs xs = ((C0328hv) kvU().mnz(510242, new Object[0])).kU;
                    if (!c0234Kv.KU.kU.equals(xs.XU.kU) || c0234Kv.KU.UU != xs.XU.UU) {
                        StringBuilder sbAppend = new StringBuilder(str2).append(interfaceC0488yP);
                        int iUU4 = ZK.UU();
                        throw new IllegalStateException(sbAppend.append(C0520zr.VU("WVP&\u007f~eoD\u0001\u0007qp\u0018\n+\u001cs\b\u001aV? -at<4e\bUJk\u001bb", (short) (((~10526) & iUU4) | ((~iUU4) & 10526)))).toString());
                    }
                    if (this.UU > 1) {
                        throw new IllegalStateException(str2 + interfaceC0488yP + str);
                    }
                }
                if (this.bU < this.gU.XU.VU.size()) {
                    C0252Qw c0252Qw = new C0252Qw(this.gU, this.bU + 1, c0234Kv);
                    InterfaceC0488yP interfaceC0488yP2 = this.gU.XU.VU.get(this.bU);
                    C0222Hv c0222HvPvU = interfaceC0488yP2.pvU(c0252Qw);
                    if (c0252Qw.UU != 1) {
                        throw new IllegalStateException(str2 + interfaceC0488yP2 + str);
                    }
                    if (c0222HvPvU != null) {
                        return c0222HvPvU;
                    }
                    StringBuilder sbAppend2 = new StringBuilder(str2).append(interfaceC0488yP2);
                    int iUU5 = C0333iU.UU();
                    throw new NullPointerException(sbAppend2.append(ServiceConnectionC0361kT.gU("\u000e_Q__[VLJ\u0005RXNM", (short) (((~1731) & iUU5) | ((~iUU5) & 1731)))).toString());
                }
                this.gU.bU.xCU(c0234Kv);
                this.gU.VU = c0234Kv;
                if (((Boolean) this.gU.mnz(427456, c0234Kv)).booleanValue() && c0234Kv.kU != null) {
                    InterfaceC0229Jw interfaceC0229JwBU = HV.bU(this.gU.bU.dvU(c0234Kv, c0234Kv.kU.Zl()));
                    c0234Kv.kU.Kl(interfaceC0229JwBU);
                    interfaceC0229JwBU.close();
                }
                C0222Hv c0222HvGU = C0469xN.gU(this.gU);
                int i10 = c0222HvGU.kU;
                if ((i10 != 204 && i10 != 205) || ((Long) c0222HvGU.VU.mnz(272953, new Object[0])).longValue() <= 0) {
                    return c0222HvGU;
                }
                int iUU6 = ZK.UU();
                short s6 = (short) ((iUU6 | 30744) & ((~iUU6) | (~30744)));
                int[] iArr3 = new int["\u0017\"!\u001cj".length()];
                Xr xr3 = new Xr("\u0017\"!\u001cj");
                int i11 = 0;
                while (xr3.zm()) {
                    int iHm3 = xr3.hm();
                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                    int i12 = (s6 & s6) + (s6 | s6);
                    iArr3[i11] = abstractC0283bUUU3.kj((i12 & i11) + (i12 | i11) + abstractC0283bUUU3.bj(iHm3));
                    int i13 = 1;
                    while (i13 != 0) {
                        int i14 = i11 ^ i13;
                        i13 = (i11 & i13) << 1;
                        i11 = i14;
                    }
                }
                StringBuilder sbAppend3 = new StringBuilder(new String(iArr3, 0, i11)).append(i10);
                int iUU7 = Bf.UU();
                throw new ProtocolException(sbAppend3.append(C0300eb.QU("R\u001a\u0016\u0018N\u001c \u001eW$\u0012\u001e\u0016Ek\u0017\u0011\u0016\n\u0012\u0013Jl\u0005\t\u0001\u0011\u0004P5", (short) (((~(-8435)) & iUU7) | ((~iUU7) & (-8435))))).append(((Long) c0222HvGU.VU.mnz(396553, new Object[0])).longValue()).toString());
            case 380:
                return this.kU;
            case 2896:
                return (C0483xw) this.gU.uU.mnz(15452, new Object[0]);
            default:
                return null;
        }
    }

    public static byte[] UU(long j, int i) throws Throwable {
        int iUU = C0478xe.UU();
        int i2 = ((~(-239380310)) & iUU) | ((~iUU) & (-239380310));
        int i3 = (1416454379 ^ 922067790) ^ (-1654174563);
        int iUU2 = C0478xe.UU();
        short s = (short) ((iUU2 | i2) & ((~iUU2) | (~i2)));
        int iUU3 = C0478xe.UU();
        Class<?> cls = Class.forName(LX.pU("Nd_\u001e\r", s, (short) ((iUU3 | i3) & ((~iUU3) | (~i3)))));
        Class<?>[] clsArr = new Class[GZ.UU() ^ (835421267 ^ 470605370)];
        clsArr[0] = Long.TYPE;
        clsArr[1] = Integer.TYPE;
        int i4 = (1805308896 | 746878593) & ((~1805308896) | (~746878593));
        Object[] objArr = new Object[(i4 | 1193190755) & ((~i4) | (~1193190755))];
        objArr[0] = Long.valueOf(j);
        objArr[1] = Integer.valueOf(i);
        int iUU4 = GZ.UU() ^ (-768029775);
        int iUU5 = qd.UU();
        short s2 = (short) (((~iUU4) & iUU5) | ((~iUU5) & iUU4));
        int[] iArr = new int["\u000f-89\f".length()];
        Xr xr = new Xr("\u000f-89\f");
        int i5 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[i5] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (s2 + i5));
            i5++;
        }
        Method declaredMethod = cls.getDeclaredMethod(new String(iArr, 0, i5), clsArr);
        try {
            declaredMethod.setAccessible(true);
            return (byte[]) declaredMethod.invoke(null, objArr);
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    @Override // qe.QP
    public C0222Hv CcU(C0234Kv c0234Kv) throws IOException {
        return (C0222Hv) Kwz(103358, c0234Kv);
    }

    @Override // qe.QP
    public C0234Kv IcU() {
        return (C0234Kv) Kwz(190930, new Object[0]);
    }

    @Override // qe.QP
    public InterfaceC0512zW kvU() {
        return (InterfaceC0512zW) Kwz(250096, new Object[0]);
    }

    @Override // qe.QP
    public Object mnz(int i, Object... objArr) {
        return Kwz(i, objArr);
    }
}
