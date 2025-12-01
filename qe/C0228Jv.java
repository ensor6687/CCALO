package qe;

import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import okhttp3.Protocol;

/* renamed from: qe.Jv, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class C0228Jv {
    public static final C0228Jv UU = (C0228Jv) wpz(319310, new Object[0]);

    public static <T> T UU(Object obj, Class<T> cls, String str) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        Object objUU;
        for (Class<?> superclass = obj.getClass(); superclass != Object.class; superclass = superclass.getSuperclass()) {
            try {
                Field declaredField = superclass.getDeclaredField(str);
                declaredField.setAccessible(true);
                Object obj2 = declaredField.get(obj);
                if (obj2 != null && cls.isInstance(obj2)) {
                    return cls.cast(obj2);
                }
                return null;
            } catch (IllegalAccessException unused) {
                throw new AssertionError();
            } catch (NoSuchFieldException unused2) {
            }
        }
        int iUU = GZ.UU();
        short s = (short) (((~21304) & iUU) | ((~iUU) & 21304));
        short sUU = (short) (GZ.UU() ^ 1966);
        int[] iArr = new int["HJRLOJ^P".length()];
        Xr xr = new Xr("HJRLOJ^P");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm) - ((s & s2) + (s | s2));
            int i = sUU;
            while (i != 0) {
                int i2 = iBj ^ i;
                i = (iBj & i) << 1;
                iBj = i2;
            }
            iArr[s2] = abstractC0283bUUU.kj(iBj);
            int i3 = 1;
            while (i3 != 0) {
                int i4 = s2 ^ i3;
                i3 = (s2 & i3) << 1;
                s2 = i4 == true ? 1 : 0;
            }
        }
        String str2 = new String(iArr, 0, s2);
        if (str.equals(str2) || (objUU = UU(obj, Object.class, str2)) == null) {
            return null;
        }
        return (T) UU(objUU, cls, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v43, types: [int] */
    private Object ppz(int i, Object... objArr) throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException, IOException, IllegalArgumentException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                break;
            case 2:
                break;
            case 3:
                ((Socket) objArr[0]).connect((InetSocketAddress) objArr[1], ((Integer) objArr[2]).intValue());
                break;
            case 4:
                break;
            case 5:
                System.out.println((String) objArr[0]);
                break;
            case 6:
                SSLSocketFactory sSLSocketFactory = (SSLSocketFactory) objArr[0];
                short sUU = (short) (KK.UU() ^ (-14233));
                short sUU2 = (short) (KK.UU() ^ (-2288));
                int[] iArr = new int["\u000f~jl\u007f\u0005%-\u0015N/7\u0016Q4\u007f\u000f7iP*)\u000e~\";\n)3)G".length()];
                Xr xr = new Xr("\u000f~jl\u007f\u0005%-\u0015N/7\u0016Q4\u007f\u000f7iP*)\u000e~\";\n)3)G");
                short s = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    int i2 = s * sUU2;
                    iArr[s] = abstractC0283bUUU.kj(((i2 | sUU) & ((~i2) | (~sUU))) + iBj);
                    s = (s & 1) + (s | 1);
                }
                try {
                    Class<?> cls = Class.forName(new String(iArr, 0, s));
                    int iUU = GZ.UU();
                    Object objUU = UU(sSLSocketFactory, cls, C0520zr.VU("w7f\u000b\u0012Ge", (short) ((iUU | 26224) & ((~iUU) | (~26224)))));
                    if (objUU != null) {
                        int iUU2 = C0333iU.UU();
                        break;
                    } else {
                        break;
                    }
                } catch (ClassNotFoundException unused) {
                    return null;
                }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v67, types: [int] */
    public static Object wpz(int i, Object... objArr) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        Class<?> cls;
        C0423qv c0423qv;
        C0423qv c0423qv2;
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 10:
                int iUU = Bf.UU();
                try {
                    try {
                        cls = Class.forName(C0317gZ.KU(":EB\u00024@5B>71y:<0u*537&4:03k\u0010\u000f\u0007\n\u001a*\u0018#\u001a(\u0018$$x\u001c\u001e\u0019", (short) (((~(-12700)) & iUU) | ((~iUU) & (-12700)))));
                    } catch (ClassNotFoundException unused) {
                        int iUU2 = KK.UU();
                        try {
                            Class<?> cls2 = Class.forName(uq.vU("eg[!_\\d`npa)lfts_\u0013EOZW\u0016(:=:", (short) (((~(-31909)) & iUU2) | ((~iUU2) & (-31909)))));
                            short sUU = (short) (qd.UU() ^ (-4211));
                            int iUU3 = qd.UU();
                            Class<?> cls3 = Class.forName(LK.qU("A_QV\u000bEME\t\u000b9\u0001yq}:<O\u007f\bJCAQ\u0019\u001c\u0017)R1-1`z8@", sUU, (short) (((~(-5806)) & iUU3) | ((~iUU3) & (-5806)))));
                            short sUU2 = (short) (ZK.UU() ^ 18727);
                            short sUU3 = (short) (ZK.UU() ^ 22105);
                            int[] iArr = new int["15+r+*42:>1z84DEK\u00015AFE\u0006\u001a&+*\u0001!KIFPW4WU]QMO]".length()];
                            Xr xr = new Xr("15+r+*42:>1z84DEK\u00015AFE\u0006\u001a&+*\u0001!KIFPW4WU]QMO]");
                            int i2 = 0;
                            while (xr.zm()) {
                                int iHm = xr.hm();
                                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                                int iBj = abstractC0283bUUU.bj(iHm);
                                short s = sUU2;
                                int i3 = i2;
                                while (i3 != 0) {
                                    int i4 = s ^ i3;
                                    i3 = (s & i3) << 1;
                                    s = i4 == true ? 1 : 0;
                                }
                                iArr[i2] = abstractC0283bUUU.kj((iBj - s) - sUU3);
                                int i5 = 1;
                                while (i5 != 0) {
                                    int i6 = i2 ^ i5;
                                    i5 = (i2 & i5) << 1;
                                    i2 = i6;
                                }
                            }
                            Class<?> cls4 = Class.forName(new String(iArr, 0, i2));
                            int iUU4 = C0333iU.UU();
                            Class<?> cls5 = Class.forName(QS.PU("dfZ VS[W]_P\u0018SM[Z^\u0012DNQN\r\u001f),)},=IL:F#D@F822>", (short) (((~25327) & iUU4) | ((~iUU4) & 25327))));
                            int iUU5 = Xe.UU();
                            short s2 = (short) ((iUU5 | (-2363)) & ((~iUU5) | (~(-2363))));
                            int[] iArr2 = new int["5`O".length()];
                            Xr xr2 = new Xr("5`O");
                            int i7 = 0;
                            while (xr2.zm()) {
                                int iHm2 = xr2.hm();
                                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                                short s3 = C0495yd.UU[i7 % C0495yd.UU.length];
                                int i8 = s2 + s2;
                                int i9 = i7;
                                while (i9 != 0) {
                                    int i10 = i8 ^ i9;
                                    i9 = (i8 & i9) << 1;
                                    i8 = i10;
                                }
                                iArr2[i7] = abstractC0283bUUU2.kj(((s3 | i8) & ((~s3) | (~i8))) + iBj2);
                                i7 = (i7 & 1) + (i7 | 1);
                            }
                            Method method = cls2.getMethod(new String(iArr2, 0, i7), SSLSocket.class, cls3);
                            int iUU6 = ZK.UU();
                            short s4 = (short) (((~6067) & iUU6) | ((~iUU6) & 6067));
                            short sUU4 = (short) (ZK.UU() ^ 26224);
                            int[] iArr3 = new int["\u00056s".length()];
                            Xr xr3 = new Xr("\u00056s");
                            short s5 = 0;
                            while (xr3.zm()) {
                                int iHm3 = xr3.hm();
                                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                                int iBj3 = abstractC0283bUUU3.bj(iHm3);
                                short s6 = C0495yd.UU[s5 % C0495yd.UU.length];
                                int i11 = s5 * sUU4;
                                int i12 = s4;
                                while (i12 != 0) {
                                    int i13 = i11 ^ i12;
                                    i12 = (i11 & i12) << 1;
                                    i11 = i13;
                                }
                                iArr3[s5] = abstractC0283bUUU3.kj(iBj3 - (((~i11) & s6) | ((~s6) & i11)));
                                s5 = (s5 & 1) + (s5 | 1);
                            }
                            Method method2 = cls2.getMethod(new String(iArr3, 0, s5), SSLSocket.class);
                            int iUU7 = Bf.UU();
                            short s7 = (short) (((~(-32390)) & iUU7) | ((~iUU7) & (-32390)));
                            int[] iArr4 = new int["`T]`hX".length()];
                            Xr xr4 = new Xr("`T]`hX");
                            int i14 = 0;
                            while (xr4.zm()) {
                                int iHm4 = xr4.hm();
                                AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                                int iBj4 = abstractC0283bUUU4.bj(iHm4);
                                short s8 = s7;
                                int i15 = i14;
                                while (i15 != 0) {
                                    int i16 = s8 ^ i15;
                                    i15 = (s8 & i15) << 1;
                                    s8 = i16 == true ? 1 : 0;
                                }
                                iArr4[i14] = abstractC0283bUUU4.kj(iBj4 - s8);
                                i14 = (i14 & 1) + (i14 | 1);
                            }
                            return new C0459wH(method, method2, cls2.getMethod(new String(iArr4, 0, i14), SSLSocket.class), cls4, cls5);
                        } catch (ClassNotFoundException | NoSuchMethodException unused2) {
                            return new C0228Jv();
                        }
                    }
                } catch (ClassNotFoundException unused3) {
                    int iUU8 = KK.UU();
                    short s9 = (short) (((~(-31658)) & iUU8) | ((~iUU8) & (-31658)));
                    int[] iArr5 = new int["df^$Zh\\]ea-fbrpqs}5~wm\u007f8}~~\u0005ztx\u0005C~\u000b\n~Fnmil\u0001\u0011\u0003\u000e\t\u0017\u000b\u0017\u001bo\u0017\u0019\u0018".length()];
                    Xr xr5 = new Xr("df^$Zh\\]ea-fbrpqs}5~wm\u007f8}~~\u0005ztx\u0005C~\u000b\n~Fnmil\u0001\u0011\u0003\u000e\t\u0017\u000b\u0017\u001bo\u0017\u0019\u0018");
                    int i17 = 0;
                    while (xr5.zm()) {
                        int iHm5 = xr5.hm();
                        AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                        int iBj5 = abstractC0283bUUU5.bj(iHm5);
                        int i18 = s9 ^ i17;
                        iArr5[i17] = abstractC0283bUUU5.kj((i18 & iBj5) + (i18 | iBj5));
                        i17++;
                    }
                    cls = Class.forName(new String(iArr5, 0, i17));
                }
                int iUU9 = C0478xe.UU();
                short s10 = (short) ((iUU9 | (-29534)) & ((~iUU9) | (~(-29534))));
                int iUU10 = C0478xe.UU();
                C0423qv c0423qv3 = new C0423qv(null, C0290cX.uU("B3A!>/\u001c-:9.31\u0016*#*#1/", s10, (short) ((iUU10 | (-7240)) & ((~iUU10) | (~(-7240))))), Boolean.TYPE);
                int iUU11 = C0333iU.UU();
                C0423qv c0423qv4 = new C0423qv(null, C0470xS.kU("zm}Rz\u007f\u0002|p}v", (short) ((iUU11 | 3341) & ((~iUU11) | (~3341)))), String.class);
                int iUU12 = KK.UU();
                short s11 = (short) ((iUU12 | (-2805)) & ((~iUU12) | (~(-2805))));
                int iUU13 = KK.UU();
                short s12 = (short) ((iUU13 | (-18882)) & ((~iUU13) | (~(-18882))));
                int[] iArr6 = new int["O[P]YRL\u0015TJX\u00110FTVMOG".length()];
                Xr xr6 = new Xr("O[P]YRL\u0015TJX\u00110FTVMOG");
                short s13 = 0;
                while (xr6.zm()) {
                    int iHm6 = xr6.hm();
                    AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                    int iBj6 = abstractC0283bUUU6.bj(iHm6);
                    int i19 = (s11 & s13) + (s11 | s13);
                    while (iBj6 != 0) {
                        int i20 = i19 ^ iBj6;
                        iBj6 = (i19 & iBj6) << 1;
                        i19 = i20;
                    }
                    iArr6[s13] = abstractC0283bUUU6.kj(i19 + s12);
                    int i21 = 1;
                    while (i21 != 0) {
                        int i22 = s13 ^ i21;
                        i21 = (s13 & i21) << 1;
                        s13 = i22 == true ? 1 : 0;
                    }
                }
                try {
                    Class.forName(new String(iArr6, 0, s13));
                    int iUU14 = GZ.UU();
                    c0423qv = new C0423qv(byte[].class, C0470xS.bU("sr\u0003P|\u0002\u0001fy\u0002{z\r~~k\u000f\r\u0013\u000f\u0004\u0011\u000f", (short) (((~22401) & iUU14) | ((~iUU14) & 22401))), new Class[0]);
                    try {
                        short sUU5 = (short) (qd.UU() ^ (-16716));
                        int iUU15 = qd.UU();
                        c0423qv2 = new C0423qv(null, XW.jU("YJ\u0011!q}\u001fb{LW*$J\u0012W", sUU5, (short) ((iUU15 | (-27542)) & ((~iUU15) | (~(-27542))))), byte[].class);
                    } catch (ClassNotFoundException unused4) {
                        c0423qv2 = null;
                        return new VH(cls, c0423qv3, c0423qv4, c0423qv, c0423qv2);
                    }
                } catch (ClassNotFoundException unused5) {
                    c0423qv = null;
                }
                return new VH(cls, c0423qv3, c0423qv4, c0423qv, c0423qv2);
            case 11:
                return UU;
            default:
                return null;
        }
    }

    public void ZC(SSLSocket sSLSocket, String str, List<Protocol> list) throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException, IOException, IllegalArgumentException {
        ppz(339902, sSLSocket, str, list);
    }

    public Object mnz(int i, Object... objArr) {
        return ppz(i, objArr);
    }

    public void yc(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        ppz(494403, socket, inetSocketAddress, Integer.valueOf(i));
    }
}
