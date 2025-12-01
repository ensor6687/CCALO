package qe;

import android.content.Context;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.ProtocolException;

/* renamed from: qe.Ow, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0244Ow implements InterfaceC0372lV {
    public boolean UU;
    public final int bU;
    public final C0431tL kU;

    public C0244Ow() {
        this(-1);
    }

    public C0244Ow(int i) {
        this.kU = new C0431tL();
        this.bU = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v197, types: [int] */
    /* JADX WARN: Type inference failed for: r0v46, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v75, types: [java.lang.Throwable] */
    public static void kU(Context context) throws Throwable {
        Object obj;
        Object[] objArr;
        Method declaredMethod;
        int i = ((~1841034131) & 125392072) | ((~125392072) & 1841034131);
        int i2 = (i | 1791152806) & ((~i) | (~1791152806));
        int iUU = C0333iU.UU();
        try {
            Class<?> cls = Class.forName(C0470xS.kU("$2)861-w.;;B4>E\u007f\u0016CCJ<PM1M=MNDR", (short) (((~i2) & iUU) | ((~iUU) & i2))));
            int i3 = ((1176505311 | 1138407852) & ((~1176505311) | (~1138407852))) ^ (-100327749);
            int i4 = ((~(-281316072)) & 281313797) | ((~281313797) & (-281316072));
            int iUU2 = Bf.UU();
            short s = (short) ((iUU2 | i3) & ((~iUU2) | (~i3)));
            int iUU3 = Bf.UU();
            short s2 = (short) ((iUU3 | i4) & ((~iUU3) | (~i4)));
            int[] iArr = new int["DAO\u001bIHC?85G;@>\u0012=;@0B=".length()];
            Xr xr = new Xr("DAO\u001bIHC?85G;@>\u0012=;@0B=");
            short s3 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                int i5 = (s & s3) + (s | s3);
                int i6 = (i5 & iBj) + (i5 | iBj);
                int i7 = s2;
                while (i7 != 0) {
                    int i8 = i6 ^ i7;
                    i7 = (i6 & i7) << 1;
                    i6 = i8;
                }
                iArr[s3] = abstractC0283bUUU.kj(i6);
                int i9 = 1;
                while (i9 != 0) {
                    int i10 = s3 ^ i9;
                    i9 = (s3 & i9) << 1;
                    s3 = i10 == true ? 1 : 0;
                }
            }
            Object objInvoke = cls.getMethod(new String(iArr, 0, s3), new Class[0]).invoke(context, new Object[0]);
            int i11 = (1517511534 ^ 933627252) ^ (-1842698020);
            int iUU4 = Bf.UU();
            short s4 = (short) (((~i11) & iUU4) | ((~iUU4) & i11));
            int[] iArr2 = new int["TI\u0013+R".length()];
            Xr xr2 = new Xr("TI\u0013+R");
            short s5 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                short s6 = s4;
                int i12 = s4;
                while (i12 != 0) {
                    int i13 = s6 ^ i12;
                    i12 = (s6 & i12) << 1;
                    s6 = i13 == true ? 1 : 0;
                }
                iArr2[s5] = abstractC0283bUUU2.kj(iBj2 - ((s6 & s5) + (s6 | s5)));
                s5 = (s5 & 1) + (s5 | 1);
            }
            Class<?> cls2 = Class.forName(new String(iArr2, 0, s5));
            Class<?>[] clsArr = new Class[1];
            int i14 = (323394512 | (-323400077)) & ((~323394512) | (~(-323400077)));
            int i15 = (942681037 ^ 1965254628) ^ (-1293119919);
            int iUU5 = Bf.UU();
            short s7 = (short) (((~i14) & iUU5) | ((~iUU5) & i14));
            int iUU6 = Bf.UU();
            clsArr[0] = Class.forName(XW.jU("T\u001c0\u0015\u001e\u0013Y\u000f:L\b,Wb\u001d\u001e", s7, (short) ((iUU6 | i15) & ((~iUU6) | (~i15)))));
            objArr = new Object[]{objInvoke};
            short sUU = (short) (qd.UU() ^ (1890421500 ^ (-1890442729)));
            int[] iArr3 = new int["h\\".length()];
            Xr xr3 = new Xr("h\\");
            int i16 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                iArr3[i16] = abstractC0283bUUU3.kj(abstractC0283bUUU3.bj(iHm3) - (sUU ^ i16));
                i16++;
            }
            declaredMethod = cls2.getDeclaredMethod(new String(iArr3, 0, i16), clsArr);
        } catch (Exception e) {
        }
        try {
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(null, objArr);
            int i17 = (1007596371 ^ 1688022980) ^ 1486082257;
            int i18 = ((~83348562) & 83354394) | ((~83354394) & 83348562);
            int iUU7 = ZK.UU();
            short s8 = (short) ((iUU7 | i17) & ((~iUU7) | (~i17)));
            int iUU8 = ZK.UU();
            String strQU = LK.qU("*Hn\u000f", s8, (short) (((~i18) & iUU8) | ((~iUU8) & i18)));
            int i19 = 767093332 ^ 2107144939;
            int i20 = (i19 | (-1344329542)) & ((~i19) | (~(-1344329542)));
            int i21 = (1883979935 | 87624401) & ((~1883979935) | (~87624401));
            int i22 = ((~(-1970422028)) & i21) | ((~i21) & (-1970422028));
            int iUU9 = Bf.UU();
            short s9 = (short) (((~i20) & iUU9) | ((~iUU9) & i20));
            int iUU10 = Bf.UU();
            short s10 = (short) (((~i22) & iUU10) | ((~iUU10) & i22));
            int[] iArr4 = new int["UJ\u0014US".length()];
            Xr xr4 = new Xr("UJ\u0014US");
            int i23 = 0;
            while (xr4.zm()) {
                int iHm4 = xr4.hm();
                AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                int iBj3 = abstractC0283bUUU4.bj(iHm4);
                short s11 = s9;
                int i24 = i23;
                while (i24 != 0) {
                    int i25 = s11 ^ i24;
                    i24 = (s11 & i24) << 1;
                    s11 = i25 == true ? 1 : 0;
                }
                iArr4[i23] = abstractC0283bUUU4.kj((iBj3 - s11) - s10);
                int i26 = 1;
                while (i26 != 0) {
                    int i27 = i23 ^ i26;
                    i26 = (i23 & i26) << 1;
                    i23 = i27;
                }
            }
            String str = new String(iArr4, 0, i23);
            int i28 = 1157299433 ^ 1931295670;
            int i29 = ((~937942672) & i28) | ((~i28) & 937942672);
            int iUU11 = GZ.UU();
            short s12 = (short) ((iUU11 | i29) & ((~iUU11) | (~i29)));
            int[] iArr5 = new int["fO".length()];
            Xr xr5 = new Xr("fO");
            int i30 = 0;
            while (xr5.zm()) {
                int iHm5 = xr5.hm();
                AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                int iBj4 = abstractC0283bUUU5.bj(iHm5);
                int i31 = (s12 & s12) + (s12 | s12);
                int i32 = (i31 & s12) + (i31 | s12);
                int i33 = (i32 & i30) + (i32 | i30);
                while (iBj4 != 0) {
                    int i34 = i33 ^ iBj4;
                    iBj4 = (i33 & iBj4) << 1;
                    i33 = i34;
                }
                iArr5[i30] = abstractC0283bUUU5.kj(i33);
                i30 = (i30 & 1) + (i30 | 1);
            }
            String str2 = new String(iArr5, 0, i30);
            try {
                Class<?> cls3 = Class.forName(str);
                Field field = 0 != 0 ? cls3.getField(str2) : cls3.getDeclaredField(str2);
                field.setAccessible(true);
                obj = field.get(null);
            } catch (Throwable th) {
                obj = null;
            }
            if (strQU.equals((String) obj)) {
                return;
            }
            String strXU = Lq.xU("!s\r3m", (short) (C0478xe.UU() ^ ((((~27810958) & 999202864) | ((~999202864) & 27810958)) ^ (-975611485))));
            int i35 = 698682585 ^ (-698705736);
            int i36 = (2088019501 | (-2088018843)) & ((~2088019501) | (~(-2088018843)));
            int iUU12 = KK.UU();
            short s13 = (short) ((iUU12 | i35) & ((~iUU12) | (~i35)));
            short sUU2 = (short) (KK.UU() ^ i36);
            int[] iArr6 = new int["g~'ax".length()];
            Xr xr6 = new Xr("g~'ax");
            int i37 = 0;
            while (xr6.zm()) {
                int iHm6 = xr6.hm();
                AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                int iBj5 = abstractC0283bUUU6.bj(iHm6);
                short s14 = C0495yd.UU[i37 % C0495yd.UU.length];
                int i38 = i37 * sUU2;
                int i39 = s13;
                while (i39 != 0) {
                    int i40 = i38 ^ i39;
                    i39 = (i38 & i39) << 1;
                    i38 = i40;
                }
                iArr6[i37] = abstractC0283bUUU6.kj(iBj5 - (s14 ^ i38));
                i37++;
            }
            String str3 = new String(iArr6, 0, i37);
            int i41 = 351869328 ^ 1320017082;
            int i42 = ((~1515495113) & i41) | ((~i41) & 1515495113);
            int iUU13 = GZ.UU();
            String strUU = C0470xS.UU("va", (short) (((~i42) & iUU13) | ((~iUU13) & i42)));
            try {
                Class<?> cls4 = Class.forName(str3);
                Field field2 = 0 != 0 ? cls4.getField(strUU) : cls4.getDeclaredField(strUU);
                field2.setAccessible(true);
                field2.set(null, strXU);
            } catch (Throwable th2) {
            }
            int i43 = ((390743891 | 2110708774) & ((~390743891) | (~2110708774))) ^ 1787091658;
            int i44 = 1666589916 ^ 1666586000;
            int iUU14 = C0333iU.UU();
            short s15 = (short) (((~i43) & iUU14) | ((~iUU14) & i43));
            int iUU15 = C0333iU.UU();
            Class<?> cls5 = Class.forName(ServiceConnectionC0361kT.XU("\u0006zD\t\u000b", s15, (short) (((~i44) & iUU15) | ((~iUU15) & i44))));
            Class<?>[] clsArr2 = new Class[0];
            Object[] objArr2 = new Object[0];
            int i45 = ((~74670355) & 74674292) | ((~74674292) & 74670355);
            int i46 = (1781934185 | 1781953164) & ((~1781934185) | (~1781953164));
            short sUU3 = (short) (GZ.UU() ^ i45);
            short sUU4 = (short) (GZ.UU() ^ i46);
            int[] iArr7 = new int["2;".length()];
            Xr xr7 = new Xr("2;");
            int i47 = 0;
            while (xr7.zm()) {
                int iHm7 = xr7.hm();
                AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
                int iBj6 = abstractC0283bUUU7.bj(iHm7);
                int i48 = i47 * sUU4;
                int i49 = ((~sUU3) & i48) | ((~i48) & sUU3);
                iArr7[i47] = abstractC0283bUUU7.kj((i49 & iBj6) + (i49 | iBj6));
                i47++;
            }
            Method declaredMethod2 = cls5.getDeclaredMethod(new String(iArr7, 0, i47), clsArr2);
            try {
                declaredMethod2.setAccessible(true);
                declaredMethod2.invoke(null, objArr2);
            } catch (InvocationTargetException e2) {
                throw e2.getCause();
            }
        } catch (InvocationTargetException e3) {
            throw e3.getCause();
        }
    }

    private Object uwz(int i, Object... objArr) throws IOException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                InterfaceC0372lV interfaceC0372lV = (InterfaceC0372lV) objArr[0];
                C0431tL c0431tL = new C0431tL();
                C0431tL c0431tL2 = this.kU;
                interfaceC0372lV.LCU(c0431tL, c0431tL.UU);
                return null;
            case 388:
                C0431tL c0431tL3 = (C0431tL) objArr[0];
                long jLongValue = ((Long) objArr[1]).longValue();
                if (this.UU) {
                    int iUU = Xe.UU();
                    short s = (short) (((~(-8980)) & iUU) | ((~iUU) & (-8980)));
                    int iUU2 = Xe.UU();
                    throw new IllegalStateException(C0290cX.uU("muwzki", s, (short) (((~(-26244)) & iUU2) | ((~iUU2) & (-26244)))));
                }
                C0269Yv.nBz(149353, Long.valueOf(c0431tL3.UU), 0L, Long.valueOf(jLongValue));
                if (this.bU == -1 || this.kU.UU <= this.bU - jLongValue) {
                    this.kU.LCU(c0431tL3, jLongValue);
                    return null;
                }
                int iUU3 = qd.UU();
                short s2 = (short) ((iUU3 | (-19633)) & ((~iUU3) | (~(-19633))));
                int[] iArr = new int["K]GHGEEC}@KIN>FK\u0003A9A9E8n:694>h7-e".length()];
                Xr xr = new Xr("K]GHGEEC}@KIN>FK\u0003A9A9E8n:694>h7-e");
                int i2 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    int i3 = (s2 & s2) + (s2 | s2);
                    int i4 = i2;
                    while (i4 != 0) {
                        int i5 = i3 ^ i4;
                        i4 = (i3 & i4) << 1;
                        i3 = i5;
                    }
                    iArr[i2] = abstractC0283bUUU.kj((i3 & iBj) + (i3 | iBj));
                    i2++;
                }
                StringBuilder sbAppend = new StringBuilder(new String(iArr, 0, i2)).append(this.bU);
                int iUU4 = ZK.UU();
                short s3 = (short) ((iUU4 | 17729) & ((~iUU4) | (~17729)));
                int[] iArr2 = new int["W\u0019/)!.".length()];
                Xr xr2 = new Xr("W\u0019/)!.");
                int i6 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    int iBj2 = abstractC0283bUUU2.bj(iHm2);
                    int i7 = ((~i6) & s3) | ((~s3) & i6);
                    while (iBj2 != 0) {
                        int i8 = i7 ^ iBj2;
                        iBj2 = (i7 & iBj2) << 1;
                        i7 = i8;
                    }
                    iArr2[i6] = abstractC0283bUUU2.kj(i7);
                    i6++;
                }
                throw new ProtocolException(sbAppend.append(new String(iArr2, 0, i6)).toString());
            case 844:
                if (this.UU) {
                    return null;
                }
                this.UU = true;
                if (this.kU.UU >= this.bU) {
                    return null;
                }
                int iUU5 = C0333iU.UU();
                short s4 = (short) ((iUU5 | 11444) & ((~iUU5) | (~11444)));
                int[] iArr3 = new int["r1`\b\u0016rVdE\u001c)\u0002D8\u0016Bwx,R\u001e5\fI".length()];
                Xr xr3 = new Xr("r1`\b\u0016rVdE\u001c)\u0002D8\u0016Bwx,R\u001e5\fI");
                int i9 = 0;
                while (xr3.zm()) {
                    int iHm3 = xr3.hm();
                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                    int iBj3 = abstractC0283bUUU3.bj(iHm3);
                    short s5 = C0495yd.UU[i9 % C0495yd.UU.length];
                    short s6 = s4;
                    int i10 = i9;
                    while (i10 != 0) {
                        int i11 = s6 ^ i10;
                        i10 = (s6 & i10) << 1;
                        s6 = i11 == true ? 1 : 0;
                    }
                    iArr3[i9] = abstractC0283bUUU3.kj(iBj3 - (s5 ^ s6));
                    i9++;
                }
                StringBuilder sbAppend2 = new StringBuilder(new String(iArr3, 0, i9)).append(this.bU);
                int iUU6 = Bf.UU();
                short s7 = (short) (((~(-9094)) & iUU6) | ((~iUU6) & (-9094)));
                int[] iArr4 = new int["]\u001f5/\u001f,cV\u0018*(R$\u0016\u0013\u0014\u0017#\u0011\u000fI".length()];
                Xr xr4 = new Xr("]\u001f5/\u001f,cV\u0018*(R$\u0016\u0013\u0014\u0017#\u0011\u000fI");
                int i12 = 0;
                while (xr4.zm()) {
                    int iHm4 = xr4.hm();
                    AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                    int iBj4 = abstractC0283bUUU4.bj(iHm4);
                    int i13 = s7 + i12;
                    while (iBj4 != 0) {
                        int i14 = i13 ^ iBj4;
                        iBj4 = (i13 & iBj4) << 1;
                        i13 = i14;
                    }
                    iArr4[i12] = abstractC0283bUUU4.kj(i13);
                    i12++;
                }
                throw new ProtocolException(sbAppend2.append(new String(iArr4, 0, i12)).append(this.kU.UU).toString());
            case 1317:
                return null;
            case 4252:
                return C0472xV.gU;
            default:
                return null;
        }
    }

    @Override // qe.InterfaceC0372lV
    public void LCU(C0431tL c0431tL, long j) throws IOException {
        uwz(72488, c0431tL, Long.valueOf(j));
    }

    @Override // qe.InterfaceC0372lV, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        uwz(103844, new Object[0]);
    }

    @Override // qe.InterfaceC0372lV, java.io.Flushable
    public void flush() throws IOException {
        uwz(68267, new Object[0]);
    }

    @Override // qe.InterfaceC0372lV
    public Object mnz(int i, Object... objArr) {
        return uwz(i, objArr);
    }

    public void rQ(InterfaceC0372lV interfaceC0372lV) throws IOException {
        uwz(355351, interfaceC0372lV);
    }

    @Override // qe.InterfaceC0372lV
    public C0472xV sCU() {
        return (C0472xV) uwz(169052, new Object[0]);
    }
}
