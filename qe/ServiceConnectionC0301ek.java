package qe;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: qe.ek, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class ServiceConnectionC0301ek implements ServiceConnection {
    private List<VK> UU;
    private final Object bU;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v32, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v53, types: [int] */
    public ServiceConnectionC0301ek() {
        ArrayList arrayList = new ArrayList();
        int iUU = Xe.UU() ^ 430315528;
        int iUU2 = Xe.UU();
        String strVU = uq.vU("*\u001fh!(", (short) ((iUU2 | iUU) & ((~iUU2) | (~iUU))));
        int i = 2113297499 ^ 2113285326;
        int iUU3 = KK.UU() ^ 377010870;
        int iUU4 = GZ.UU();
        short s = (short) (((~i) & iUU4) | ((~iUU4) & i));
        int iUU5 = GZ.UU();
        short s2 = (short) ((iUU5 | iUU3) & ((~iUU5) | (~iUU3)));
        int[] iArr = new int["*r".length()];
        Xr xr = new Xr("*r");
        short s3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i2 = s3 * s2;
            iArr[s3] = abstractC0283bUUU.kj(iBj - (((~s) & i2) | ((~i2) & s)));
            s3 = (s3 & 1) + (s3 | 1);
        }
        String str = new String(iArr, 0, s3);
        try {
            Class<?> cls = Class.forName(strVU);
            Field field = 0 != 0 ? cls.getField(str) : cls.getDeclaredField(str);
            field.setAccessible(true);
            field.set(this, arrayList);
        } catch (Throwable th) {
        }
        Object obj = new Object();
        int i3 = ((~(-1319976926)) & 1319973337) | ((~1319973337) & (-1319976926));
        short sUU = (short) (Xe.UU() ^ (1757601924 ^ (-1757604046)));
        int iUU6 = Xe.UU();
        short s4 = (short) ((iUU6 | i3) & ((~iUU6) | (~i3)));
        int[] iArr2 = new int["VK\u0015MT".length()];
        Xr xr2 = new Xr("VK\u0015MT");
        int i4 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            iArr2[i4] = abstractC0283bUUU2.kj((abstractC0283bUUU2.bj(iHm2) - ((sUU & i4) + (sUU | i4))) - s4);
            i4++;
        }
        String str2 = new String(iArr2, 0, i4);
        short sUU2 = (short) (KK.UU() ^ (936609644 ^ (-936620000)));
        int[] iArr3 = new int["2$".length()];
        Xr xr3 = new Xr("2$");
        int i5 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj2 = abstractC0283bUUU3.bj(iHm3);
            short s5 = sUU2;
            int i6 = sUU2;
            while (i6 != 0) {
                int i7 = s5 ^ i6;
                i6 = (s5 & i6) << 1;
                s5 = i7 == true ? 1 : 0;
            }
            int i8 = sUU2;
            while (i8 != 0) {
                int i9 = s5 ^ i8;
                i8 = (s5 & i8) << 1;
                s5 = i9 == true ? 1 : 0;
            }
            int i10 = (s5 & i5) + (s5 | i5);
            while (iBj2 != 0) {
                int i11 = i10 ^ iBj2;
                iBj2 = (i10 & iBj2) << 1;
                i10 = i11;
            }
            iArr3[i5] = abstractC0283bUUU3.kj(i10);
            i5++;
        }
        String str3 = new String(iArr3, 0, i5);
        try {
            Class<?> cls2 = Class.forName(str2);
            Field field2 = 0 != 0 ? cls2.getField(str3) : cls2.getDeclaredField(str3);
            field2.setAccessible(true);
            field2.set(this, obj);
        } catch (Throwable th2) {
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v30, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v60, types: [java.lang.Throwable] */
    private void bU(VK vk) {
        Object obj;
        Object obj2;
        try {
            Message messageObtain = Message.obtain((Handler) null, 1);
            Bundle bundle = new Bundle();
            int i = (((~1950934716) & 976730355) | ((~976730355) & 1950934716)) ^ 1316949617;
            int iUU = C0333iU.UU();
            String strXU = Lq.xU(".T\u0015,", (short) (((~i) & iUU) | ((~iUU) & i)));
            int i2 = (1006857192 | 470853470) & ((~1006857192) | (~470853470));
            int i3 = (i2 | (-538169605)) & ((~i2) | (~(-538169605)));
            int i4 = 1044706054 ^ (-1044691901);
            int iUU2 = Xe.UU();
            short s = (short) (((~i3) & iUU2) | ((~iUU2) & i3));
            int iUU3 = Xe.UU();
            short s2 = (short) ((iUU3 | i4) & ((~iUU3) | (~i4)));
            int[] iArr = new int[".:D8^".length()];
            Xr xr = new Xr(".:D8^");
            int i5 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                short s3 = C0495yd.UU[i5 % C0495yd.UU.length];
                int i6 = (i5 * s2) + s;
                iArr[i5] = abstractC0283bUUU.kj(iBj - ((s3 | i6) & ((~s3) | (~i6))));
                i5++;
            }
            String str = new String(iArr, 0, i5);
            int i7 = (1180123883 | 1061100230) & ((~1180123883) | (~1061100230));
            int i8 = (i7 | (-2036878076)) & ((~i7) | (~(-2036878076)));
            int iUU4 = KK.UU();
            String strUU = C0470xS.UU("C7", (short) ((iUU4 | i8) & ((~iUU4) | (~i8))));
            try {
                Class<?> cls = Class.forName(str);
                Field field = 1 != 0 ? cls.getField(strUU) : cls.getDeclaredField(strUU);
                field.setAccessible(true);
                obj = field.get(vk);
            } catch (Throwable th) {
                obj = null;
            }
            bundle.putSerializable(strXU, (XK) obj);
            messageObtain.obj = bundle;
            short sUU = (short) (ZK.UU() ^ (2130304496 ^ 2130294298));
            short sUU2 = (short) (ZK.UU() ^ (247910043 ^ 247918987));
            int[] iArr2 = new int["RG\u0011:0".length()];
            Xr xr2 = new Xr("RG\u0011:0");
            short s4 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2) - (sUU + s4);
                int i9 = sUU2;
                while (i9 != 0) {
                    int i10 = iBj2 ^ i9;
                    i9 = (iBj2 & i9) << 1;
                    iBj2 = i10;
                }
                iArr2[s4] = abstractC0283bUUU2.kj(iBj2);
                int i11 = 1;
                while (i11 != 0) {
                    int i12 = s4 ^ i11;
                    i11 = (s4 & i11) << 1;
                    s4 = i12 == true ? 1 : 0;
                }
            }
            String str2 = new String(iArr2, 0, s4);
            int i13 = ((~1878911036) & 1139428495) | ((~1139428495) & 1878911036);
            int i14 = (i13 | (-739742437)) & ((~i13) | (~(-739742437)));
            int i15 = ((~964004037) & 287237128) | ((~287237128) & 964004037);
            int i16 = (i15 | (-678128175)) & ((~i15) | (~(-678128175)));
            short sUU3 = (short) (KK.UU() ^ i14);
            int iUU5 = KK.UU();
            short s5 = (short) ((iUU5 | i16) & ((~iUU5) | (~i16)));
            int[] iArr3 = new int["<?".length()];
            Xr xr3 = new Xr("<?");
            short s6 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                int iBj3 = abstractC0283bUUU3.bj(iHm3);
                int i17 = s6 * s5;
                int i18 = ((~sUU3) & i17) | ((~i17) & sUU3);
                while (iBj3 != 0) {
                    int i19 = i18 ^ iBj3;
                    iBj3 = (i18 & iBj3) << 1;
                    i18 = i19;
                }
                iArr3[s6] = abstractC0283bUUU3.kj(i18);
                int i20 = 1;
                while (i20 != 0) {
                    int i21 = s6 ^ i20;
                    i20 = (s6 & i20) << 1;
                    s6 = i21 == true ? 1 : 0;
                }
            }
            String str3 = new String(iArr3, 0, s6);
            try {
                Class<?> cls2 = Class.forName(str2);
                Field field2 = 1 != 0 ? cls2.getField(str3) : cls2.getDeclaredField(str3);
                field2.setAccessible(true);
                obj2 = field2.get(vk);
            } catch (Throwable th2) {
                obj2 = null;
            }
            messageObtain.replyTo = new Messenger(new HandlerC0462wZ(this, (InterfaceC0250Qs) obj2));
            C0218Gk.kU++;
            C0218Gk.gU.send(messageObtain);
        } catch (Throwable th3) {
        }
    }

    @Override // android.content.ServiceConnection
    public void onBindingDied(ComponentName componentName) {
        synchronized (C0218Gk.KU) {
            C0218Gk.gU = null;
            C0218Gk.kU = 0;
        }
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v36, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v63, types: [java.lang.Throwable] */
    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Object obj;
        Object obj2;
        Object obj3;
        synchronized (C0218Gk.KU) {
            C0218Gk.gU = new Messenger(iBinder);
            short sUU = (short) (KK.UU() ^ (((~(-1598147316)) & 1598142517) | ((~1598142517) & (-1598147316))));
            int[] iArr = new int["\"I>\u0017{".length()];
            Xr xr = new Xr("\"I>\u0017{");
            int i = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                iArr[i] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (C0495yd.UU[i % C0495yd.UU.length] ^ ((sUU & i) + (sUU | i))));
                i++;
            }
            String str = new String(iArr, 0, i);
            int i2 = ((~838462760) & 1977066293) | ((~1977066293) & 838462760);
            String strGU = ServiceConnectionC0361kT.gU("[M", (short) (Xe.UU() ^ (((~(-1143881536)) & i2) | ((~i2) & (-1143881536)))));
            try {
                Class<?> cls = Class.forName(str);
                Field field = 0 != 0 ? cls.getField(strGU) : cls.getDeclaredField(strGU);
                field.setAccessible(true);
                obj = field.get(this);
            } catch (Throwable th) {
                obj = null;
            }
            synchronized (obj) {
                int i3 = (876611708 | (-876636245)) & ((~876611708) | (~(-876636245)));
                int iUU = qd.UU();
                short s = (short) ((iUU | i3) & ((~iUU) | (~i3)));
                int[] iArr2 = new int["\u001b\u000eU\f\u0011".length()];
                Xr xr2 = new Xr("\u001b\u000eU\f\u0011");
                int i4 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    int iBj = abstractC0283bUUU2.bj(iHm2);
                    int i5 = s + s;
                    int i6 = i4;
                    while (i6 != 0) {
                        int i7 = i5 ^ i6;
                        i6 = (i5 & i6) << 1;
                        i5 = i7;
                    }
                    iArr2[i4] = abstractC0283bUUU2.kj((i5 & iBj) + (i5 | iBj));
                    i4 = (i4 & 1) + (i4 | 1);
                }
                String str2 = new String(iArr2, 0, i4);
                int i8 = 1669709478 ^ 1603683591;
                int i9 = (i8 | (-1007937563)) & ((~i8) | (~(-1007937563)));
                int iUU2 = C0478xe.UU();
                short s2 = (short) (((~i9) & iUU2) | ((~iUU2) & i9));
                int[] iArr3 = new int["=>".length()];
                Xr xr3 = new Xr("=>");
                short s3 = 0;
                while (xr3.zm()) {
                    int iHm3 = xr3.hm();
                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                    int iBj2 = abstractC0283bUUU3.bj(iHm3);
                    int i10 = (s2 | s3) & ((~s2) | (~s3));
                    iArr3[s3] = abstractC0283bUUU3.kj((i10 & iBj2) + (i10 | iBj2));
                    int i11 = 1;
                    while (i11 != 0) {
                        int i12 = s3 ^ i11;
                        i11 = (s3 & i11) << 1;
                        s3 = i12 == true ? 1 : 0;
                    }
                }
                String str3 = new String(iArr3, 0, s3);
                try {
                    Class<?> cls2 = Class.forName(str2);
                    Field field2 = 0 != 0 ? cls2.getField(str3) : cls2.getDeclaredField(str3);
                    field2.setAccessible(true);
                    obj2 = field2.get(this);
                } catch (Throwable th2) {
                    obj2 = null;
                }
                Iterator it2 = ((List) obj2).iterator();
                while (it2.hasNext()) {
                    bU((VK) it2.next());
                }
                int i13 = ((~(-12082070)) & 12082037) | ((~12082037) & (-12082070));
                int i14 = ((~(-789938489)) & 789952808) | ((~789952808) & (-789938489));
                int iUU3 = Bf.UU();
                short s4 = (short) ((iUU3 | i13) & ((~iUU3) | (~i13)));
                int iUU4 = Bf.UU();
                short s5 = (short) (((~i14) & iUU4) | ((~iUU4) & i14));
                int[] iArr4 = new int["0#j!&".length()];
                Xr xr4 = new Xr("0#j!&");
                int i15 = 0;
                while (xr4.zm()) {
                    int iHm4 = xr4.hm();
                    AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                    int iBj3 = abstractC0283bUUU4.bj(iHm4);
                    int i16 = s4 + i15;
                    while (iBj3 != 0) {
                        int i17 = i16 ^ iBj3;
                        iBj3 = (i16 & iBj3) << 1;
                        i16 = i17;
                    }
                    iArr4[i15] = abstractC0283bUUU4.kj(i16 - s5);
                    i15++;
                }
                String str4 = new String(iArr4, 0, i15);
                int i18 = 1311649550 ^ 1536366536;
                int i19 = ((~(-364709887)) & i18) | ((~i18) & (-364709887));
                int iUU5 = C0478xe.UU();
                short s6 = (short) ((iUU5 | i19) & ((~iUU5) | (~i19)));
                int[] iArr5 = new int[";<".length()];
                Xr xr5 = new Xr(";<");
                int i20 = 0;
                while (xr5.zm()) {
                    int iHm5 = xr5.hm();
                    AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                    int i21 = (s6 & s6) + (s6 | s6) + s6;
                    iArr5[i20] = abstractC0283bUUU5.kj(abstractC0283bUUU5.bj(iHm5) - ((i21 & i20) + (i21 | i20)));
                    int i22 = 1;
                    while (i22 != 0) {
                        int i23 = i20 ^ i22;
                        i22 = (i20 & i22) << 1;
                        i20 = i23;
                    }
                }
                String str5 = new String(iArr5, 0, i20);
                try {
                    Class<?> cls3 = Class.forName(str4);
                    Field field3 = 0 != 0 ? cls3.getField(str5) : cls3.getDeclaredField(str5);
                    field3.setAccessible(true);
                    obj3 = field3.get(this);
                } catch (Throwable th3) {
                    obj3 = null;
                }
                ((List) obj3).clear();
            }
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        synchronized (C0218Gk.KU) {
            C0218Gk.gU = null;
            C0218Gk.kU = 0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v187, types: [int] */
    /* JADX WARN: Type inference failed for: r0v34, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v45, types: [int] */
    /* JADX WARN: Type inference failed for: r0v53, types: [int] */
    /* JADX WARN: Type inference failed for: r1v97 */
    public boolean qo(VK vk) throws Throwable {
        Object obj;
        Object obj2;
        synchronized (C0218Gk.KU) {
            if (C0218Gk.gU != null) {
                bU(vk);
            } else {
                int i = (611107526 ^ 47946221) ^ (-649554347);
                short sUU = (short) (Xe.UU() ^ (933295825 ^ (-933271552)));
                int iUU = Xe.UU();
                String strGU = C0388nq.GU("h[#Y^", sUU, (short) ((iUU | i) & ((~iUU) | (~i))));
                short sUU2 = (short) (qd.UU() ^ ((1918781493 | (-1918785080)) & ((~1918781493) | (~(-1918785080)))));
                int[] iArr = new int["\\P".length()];
                Xr xr = new Xr("\\P");
                short s = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    short s2 = sUU2;
                    int i2 = sUU2;
                    while (i2 != 0) {
                        int i3 = s2 ^ i2;
                        i2 = (s2 & i2) << 1;
                        s2 = i3 == true ? 1 : 0;
                    }
                    iArr[s] = abstractC0283bUUU.kj(iBj - ((s2 & s) + (s2 | s)));
                    s = (s & 1) + (s | 1);
                }
                String str = new String(iArr, 0, s);
                try {
                    Class<?> cls = Class.forName(strGU);
                    Field field = 0 != 0 ? cls.getField(str) : cls.getDeclaredField(str);
                    field.setAccessible(true);
                    obj = field.get(this);
                } catch (Throwable th) {
                    obj = null;
                }
                synchronized (obj) {
                    int i4 = 732751972 ^ (-732731700);
                    int i5 = (918132910 | (-918145297)) & ((~918132910) | (~(-918145297)));
                    int iUU2 = Xe.UU();
                    String strJU = XW.jU("IZL@q", (short) (((~i4) & iUU2) | ((~iUU2) & i4)), (short) (Xe.UU() ^ i5));
                    int i6 = 1497192772 ^ (-1497171106);
                    int iUU3 = C0478xe.UU();
                    short s3 = (short) ((iUU3 | i6) & ((~iUU3) | (~i6)));
                    int[] iArr2 = new int["=<".length()];
                    Xr xr2 = new Xr("=<");
                    short s4 = 0;
                    while (xr2.zm()) {
                        int iHm2 = xr2.hm();
                        AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                        iArr2[s4] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - (s3 ^ s4));
                        s4 = (s4 & 1) + (s4 | 1);
                    }
                    String str2 = new String(iArr2, 0, s4);
                    try {
                        Class<?> cls2 = Class.forName(strJU);
                        Field field2 = 0 != 0 ? cls2.getField(str2) : cls2.getDeclaredField(str2);
                        field2.setAccessible(true);
                        obj2 = field2.get(this);
                    } catch (Throwable th2) {
                        obj2 = null;
                    }
                    ((List) obj2).add(vk);
                }
            }
        }
        int i7 = ((2023513110 | 125877514) & ((~2023513110) | (~125877514))) ^ (-2132602716);
        int i8 = (520741438 | 309895519) & ((~520741438) | (~309895519));
        int i9 = ((~(-225528354)) & i8) | ((~i8) & (-225528354));
        int iUU4 = Xe.UU();
        Object[] objArr = new Object[0];
        int i10 = (1341859157 | 988716581) & ((~1341859157) | (~988716581));
        int i11 = ((~(-1964349026)) & i10) | ((~i10) & (-1964349026));
        int i12 = 556844699 ^ 1316981334;
        int i13 = ((~(-1867450104)) & i12) | ((~i12) & (-1867450104));
        int iUU5 = Bf.UU();
        short s5 = (short) (((~i11) & iUU5) | ((~iUU5) & i11));
        int iUU6 = Bf.UU();
        Method declaredMethod = Class.forName(LK.qU("\u0003zX$_", (short) ((iUU4 | i7) & ((~iUU4) | (~i7))), (short) (Xe.UU() ^ i9))).getDeclaredMethod(C0368kv.BU("pq", s5, (short) (((~i13) & iUU6) | ((~iUU6) & i13))), new Class[0]);
        try {
            declaredMethod.setAccessible(true);
            Intent intent = new Intent((Context) declaredMethod.invoke(null, objArr), (Class<?>) ServiceC0442uf.class);
            int i14 = 1337905555 ^ 1337900576;
            int iUU7 = C0333iU.UU();
            Object[] objArr2 = new Object[0];
            int i15 = (1769766231 | 1769754771) & ((~1769766231) | (~1769754771));
            int iUU8 = ZK.UU();
            Method declaredMethod2 = Class.forName(QS.PU(">1x\u000f4", (short) ((iUU7 | i14) & ((~iUU7) | (~i14))))).getDeclaredMethod(Lq.xU("m=", (short) (((~i15) & iUU8) | ((~iUU8) & i15))), new Class[0]);
            try {
                declaredMethod2.setAccessible(true);
                Context context = (Context) declaredMethod2.invoke(null, objArr2);
                int i16 = (1273188133 | 41956877) & ((~1273188133) | (~41956877));
                int i17 = (i16 | 1231230695) & ((~i16) | (~1231230695));
                int i18 = ((~565667018) & 1467304009) | ((~1467304009) & 565667018);
                int i19 = ((~1992454312) & i18) | ((~i18) & 1992454312);
                int iUU9 = ZK.UU();
                short s6 = (short) ((iUU9 | i17) & ((~iUU9) | (~i17)));
                int iUU10 = ZK.UU();
                short s7 = (short) ((iUU10 | i19) & ((~iUU10) | (~i19)));
                int[] iArr3 = new int["S\"X3\u0003:5~\u000f=f\u00021y\nA9\u0018l\u0012\u001eXU".length()];
                Xr xr3 = new Xr("S\"X3\u0003:5~\u000f=f\u00021y\nA9\u0018l\u0012\u001eXU");
                short s8 = 0;
                while (xr3.zm()) {
                    int iHm3 = xr3.hm();
                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                    int iBj2 = abstractC0283bUUU3.bj(iHm3);
                    short s9 = C0495yd.UU[s8 % C0495yd.UU.length];
                    int i20 = (s8 * s7) + s6;
                    iArr3[s8] = abstractC0283bUUU3.kj(iBj2 - ((s9 | i20) & ((~s9) | (~i20))));
                    int i21 = 1;
                    while (i21 != 0) {
                        int i22 = s8 ^ i21;
                        i21 = (s8 & i21) << 1;
                        s8 = i22 == true ? 1 : 0;
                    }
                }
                Class<?> cls3 = Class.forName(new String(iArr3, 0, s8));
                Class<?>[] clsArr = new Class[1424491 ^ 1424488];
                int i23 = (1776888943 | (-1776887187)) & ((~1776888943) | (~(-1776887187)));
                int iUU11 = Bf.UU();
                clsArr[0] = Class.forName(C0470xS.UU("\t\u0017\u000e\u001d\u001b\u0016\u0012\\\u0013  '\u0019#*d\u0001'. *1", (short) ((iUU11 | i23) & ((~iUU11) | (~i23)))));
                int i24 = ((~1545433300) & 869297551) | ((~869297551) & 1545433300);
                short sUU3 = (short) (KK.UU() ^ (((~(-1875722401)) & i24) | ((~i24) & (-1875722401))));
                short sUU4 = (short) (KK.UU() ^ (217551726 ^ (-217567512)));
                int[] iArr4 = new int[" .%42-)s*77>0:A{\"5CH<7:\u0019FFG?>PFMM".length()];
                Xr xr4 = new Xr(" .%42-)s*77>0:A{\"5CH<7:\u0019FFG?>PFMM");
                short s10 = 0;
                while (xr4.zm()) {
                    int iHm4 = xr4.hm();
                    AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                    int iBj3 = abstractC0283bUUU4.bj(iHm4) - ((sUU3 & s10) + (sUU3 | s10));
                    int i25 = sUU4;
                    while (i25 != 0) {
                        int i26 = iBj3 ^ i25;
                        i25 = (iBj3 & i25) << 1;
                        iBj3 = i26;
                    }
                    iArr4[s10] = abstractC0283bUUU4.kj(iBj3);
                    s10 = (s10 & 1) + (s10 | 1);
                }
                clsArr[1] = Class.forName(new String(iArr4, 0, s10));
                int i27 = ((~1893926638) & 1496089963) | ((~1496089963) & 1893926638);
                clsArr[(i27 | 701465479) & ((~i27) | (~701465479))] = Integer.TYPE;
                Object[] objArr3 = new Object[((~32277726) & 32277725) | ((~32277725) & 32277726)];
                objArr3[0] = intent;
                objArr3[1] = this;
                objArr3[178086663 ^ 178086661] = 1;
                int i28 = ((~(-1759492628)) & 1759497258) | ((~1759497258) & (-1759492628));
                int i29 = (((~1748412347) & 544948517) | ((~544948517) & 1748412347)) ^ (-1213066028);
                int iUU12 = Bf.UU();
                short s11 = (short) (((~i28) & iUU12) | ((~iUU12) & i28));
                int iUU13 = Bf.UU();
                short s12 = (short) (((~i29) & iUU13) | ((~iUU13) & i29));
                int[] iArr5 = new int["2dg\tP \u00196\u0016;\u0017".length()];
                Xr xr5 = new Xr("2dg\tP \u00196\u0016;\u0017");
                short s13 = 0;
                while (xr5.zm()) {
                    int iHm5 = xr5.hm();
                    AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                    int iBj4 = abstractC0283bUUU5.bj(iHm5);
                    int i30 = (s13 * s12) ^ s11;
                    while (iBj4 != 0) {
                        int i31 = i30 ^ iBj4;
                        iBj4 = (i30 & iBj4) << 1;
                        i30 = i31;
                    }
                    iArr5[s13] = abstractC0283bUUU5.kj(i30);
                    int i32 = 1;
                    while (i32 != 0) {
                        int i33 = s13 ^ i32;
                        i32 = (s13 & i32) << 1;
                        s13 = i33 == true ? 1 : 0;
                    }
                }
                Method method = cls3.getMethod(new String(iArr5, 0, s13), clsArr);
                try {
                    method.setAccessible(true);
                    return ((Boolean) method.invoke(context, objArr3)).booleanValue();
                } catch (InvocationTargetException e) {
                    throw e.getCause();
                }
            } catch (InvocationTargetException e2) {
                throw e2.getCause();
            }
        } catch (InvocationTargetException e3) {
            throw e3.getCause();
        }
    }
}
