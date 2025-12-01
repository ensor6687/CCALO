package qe;

import android.content.Context;
import android.content.res.AssetManager;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import okhttp3.internal.framed.ErrorCode;

/* renamed from: qe.xH, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class C0467xH extends AbstractRunnableC0219Gv {
    public final /* synthetic */ boolean KU;
    public final /* synthetic */ int bU;
    public final /* synthetic */ C0494yc gU;
    public final /* synthetic */ List kU;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0467xH(C0494yc c0494yc, String str, Object[] objArr, int i, List list, boolean z) {
        super(str, objArr);
        this.gU = c0494yc;
        this.bU = i;
        this.kU = list;
        this.KU = z;
    }

    public static byte[] QU(int i) {
        int iUU = KK.UU();
        int i2 = ((~39053571) & 338381679) | ((~338381679) & 39053571);
        byte[] bArr = new byte[(iUU | i2) & ((~iUU) | (~i2))];
        bArr[0] = (byte) (i >> 24);
        bArr[1] = (byte) (i >> 16);
        bArr[((~2094388748) & 2094388750) | ((~2094388750) & 2094388748)] = (byte) (i >> 8);
        bArr[((~1495463643) & 1495463640) | ((~1495463640) & 1495463643)] = (byte) i;
        return bArr;
    }

    public static int UU(String str) {
        int i = (1768274856 ^ 1395617594) ^ 977993366;
        int iUU = C0333iU.UU() ^ (-953463392);
        int iUU2 = ZK.UU();
        int i2 = (Integer.parseInt(ServiceConnectionC0361kT.XU("WXY]", (short) (((~i) & iUU2) | ((~iUU2) & i)), (short) (ZK.UU() ^ iUU))) * 14) - 11;
        int i3 = 0;
        for (int i4 = 0; i4 < str.length(); i4++) {
            int i5 = i2 * i3;
            char cCharAt = str.charAt(i4);
            i3 = (i5 & cCharAt) + (i5 | cCharAt);
        }
        return i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v160, types: [int] */
    public static List bU(String[] strArr, File file, byte[] bArr, byte[] bArr2) throws Throwable {
        C0405qH.KU(file);
        ArrayList arrayList = new ArrayList();
        int iUU = GZ.UU();
        int i = ((~(-1837317659)) & 1078206641) | ((~1078206641) & (-1837317659));
        int i2 = (iUU | i) & ((~iUU) | (~i));
        int i3 = (407007710 | (-407006905)) & ((~407007710) | (~(-407006905)));
        int iUU2 = C0478xe.UU();
        Class<?> cls = Class.forName(TL.JU("<\u0007FDa", (short) (((~i2) & iUU2) | ((~iUU2) & i2)), (short) (C0478xe.UU() ^ i3)));
        Class<?>[] clsArr = new Class[0];
        Object[] objArr = new Object[0];
        int iUU3 = ZK.UU();
        int i4 = (iUU3 | 1651579158) & ((~iUU3) | (~1651579158));
        int iUU4 = C0333iU.UU();
        short s = (short) (((~i4) & iUU4) | ((~iUU4) & i4));
        int[] iArr = new int["9l".length()];
        Xr xr = new Xr("9l");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s2] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (C0495yd.UU[s2 % C0495yd.UU.length] ^ (s + s2)));
            int i5 = 1;
            while (i5 != 0) {
                int i6 = s2 ^ i5;
                i5 = (s2 & i5) << 1;
                s2 = i6 == true ? 1 : 0;
            }
        }
        Method declaredMethod = cls.getDeclaredMethod(new String(iArr, 0, s2), clsArr);
        try {
            declaredMethod.setAccessible(true);
            Context context = (Context) declaredMethod.invoke(null, objArr);
            int i7 = ((~657830651) & 2017056541) | ((~2017056541) & 657830651);
            int i8 = (i7 | (-1594630275)) & ((~i7) | (~(-1594630275)));
            Object[] objArr2 = new Object[0];
            int i9 = ((1910277545 | 1984370663) & ((~1910277545) | (~1984370663))) ^ 127664082;
            int iUU5 = GZ.UU();
            Method method = Class.forName(ServiceConnectionC0361kT.gU("/;0=92,t)427'/4l\u0001,*/\u001f1,", (short) (qd.UU() ^ i8))).getMethod(C0317gZ.KU("\u0018\u0015#n \u001f\u0010\u001e\u001c", (short) (((~i9) & iUU5) | ((~iUU5) & i9))), new Class[0]);
            try {
                method.setAccessible(true);
                AssetManager assetManager = (AssetManager) method.invoke(context, objArr2);
                for (String str : strArr) {
                    byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                    byte[] bArrCopyOf2 = Arrays.copyOf(bArr2, bArr2.length);
                    Tg.vU(bArrCopyOf, bArrCopyOf2, str);
                    StringBuilder sbAppend = new StringBuilder().append(str);
                    int i10 = (((~1564375533) & 1036757681) | ((~1036757681) & 1564375533)) ^ (-1626716839);
                    int iUU6 = C0478xe.UU();
                    File file2 = new File(file, sbAppend.append(C0300eb.QU("\tTFL", (short) ((iUU6 | i10) & ((~iUU6) | (~i10))))).toString());
                    arrayList.add(file2);
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(assetManager.open(str));
                    int i11 = ((~(-1998893279)) & 1998887752) | ((~1998887752) & (-1998893279));
                    int i12 = ((~(-982905172)) & 982894336) | ((~982894336) & (-982905172));
                    int iUU7 = KK.UU();
                    short s3 = (short) ((iUU7 | i11) & ((~iUU7) | (~i11)));
                    int iUU8 = KK.UU();
                    short s4 = (short) ((iUU8 | i12) & ((~iUU8) | (~i12)));
                    int[] iArr2 = new int[" \u0013Z\u0004\u0005".length()];
                    Xr xr2 = new Xr(" \u0013Z\u0004\u0005");
                    short s5 = 0;
                    while (xr2.zm()) {
                        int iHm2 = xr2.hm();
                        AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                        int iBj = abstractC0283bUUU2.bj(iHm2);
                        int i13 = s3 + s5;
                        iArr2[s5] = abstractC0283bUUU2.kj(((i13 & iBj) + (i13 | iBj)) - s4);
                        int i14 = 1;
                        while (i14 != 0) {
                            int i15 = s5 ^ i14;
                            i14 = (s5 & i14) << 1;
                            s5 = i15 == true ? 1 : 0;
                        }
                    }
                    Class<?> cls2 = Class.forName(new String(iArr2, 0, s5));
                    int i16 = (1046722514 | 647792201) & ((~1046722514) | (~647792201));
                    Class<?>[] clsArr2 = new Class[((~419377560) & i16) | ((~i16) & 419377560)];
                    int i17 = (578471177 ^ 2125297700) ^ 1557650016;
                    int iUU9 = GZ.UU();
                    short s6 = (short) (((~i17) & iUU9) | ((~iUU9) & i17));
                    int[] iArr3 = new int["NF\\H\u0016RY\u00195[^ddDfeYVc".length()];
                    Xr xr3 = new Xr("NF\\H\u0016RY\u00195[^ddDfeYVc");
                    int i18 = 0;
                    while (xr3.zm()) {
                        int iHm3 = xr3.hm();
                        AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                        s6 = s6;
                        int i19 = (s6 & s6) + (s6 | s6);
                        int i20 = (i19 & s6) + (i19 | s6);
                        iArr3[i18] = abstractC0283bUUU3.kj(abstractC0283bUUU3.bj(iHm3) - ((i20 & i18) + (i20 | i18)));
                        i18 = (i18 & 1) + (i18 | 1);
                    }
                    clsArr2[0] = Class.forName(new String(iArr3, 0, i18));
                    clsArr2[1] = byte[].class;
                    clsArr2[((~2101459908) & 2101459910) | ((~2101459910) & 2101459908)] = byte[].class;
                    Object[] objArr3 = new Object[((~2064250327) & 2064250324) | ((~2064250324) & 2064250327)];
                    objArr3[0] = bufferedInputStream;
                    objArr3[1] = bArrCopyOf;
                    int i21 = 1300850068 ^ 1595476713;
                    objArr3[(i21 | 311455615) & ((~i21) | (~311455615))] = bArrCopyOf2;
                    int i22 = ((1862230460 | 964138164) & ((~1862230460) | (~964138164))) ^ 1468585798;
                    int i23 = (1303723313 | 1303717474) & ((~1303723313) | (~1303717474));
                    int iUU10 = GZ.UU();
                    short s7 = (short) ((iUU10 | i22) & ((~iUU10) | (~i22)));
                    int iUU11 = GZ.UU();
                    Method declaredMethod2 = cls2.getDeclaredMethod(C0388nq.GU("\u0003\u0002", s7, (short) (((~i23) & iUU11) | ((~iUU11) & i23))), clsArr2);
                    try {
                        declaredMethod2.setAccessible(true);
                        InputStream inputStream = (InputStream) declaredMethod2.invoke(null, objArr3);
                        int i24 = 0;
                        boolean zVU = false;
                        while (i24 < ((74078378 | 74078377) & ((~74078378) | (~74078377))) && !zVU) {
                            i24++;
                            C0487yL.PU(inputStream, file2);
                            zVU = PZ.VU(file2);
                            if (!zVU) {
                                file2.delete();
                            }
                        }
                        if (!zVU) {
                            StringBuilder sb = new StringBuilder();
                            short sUU = (short) (qd.UU() ^ (472284595 ^ (-472255563)));
                            int[] iArr4 = new int["\u0004180)e57=i.>2/C5pL<Dt<@D>y".length()];
                            Xr xr4 = new Xr("\u0004180)e57=i.>2/C5pL<Dt<@D>y");
                            short s8 = 0;
                            while (xr4.zm()) {
                                int iHm4 = xr4.hm();
                                AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                                int iBj2 = abstractC0283bUUU4.bj(iHm4);
                                short s9 = sUU;
                                int i25 = sUU;
                                while (i25 != 0) {
                                    int i26 = s9 ^ i25;
                                    i25 = (s9 & i25) << 1;
                                    s9 = i26 == true ? 1 : 0;
                                }
                                iArr4[s8] = abstractC0283bUUU4.kj(iBj2 - ((s9 & s8) + (s9 | s8)));
                                s8 = (s8 & 1) + (s8 | 1);
                            }
                            StringBuilder sbAppend2 = sb.append(new String(iArr4, 0, s8)).append(file2.getAbsolutePath());
                            int i27 = (1594832151 | 635444875) & ((~1594832151) | (~635444875));
                            int i28 = (i27 | (-2062508907)) & ((~i27) | (~(-2062508907)));
                            int i29 = ((203107339 | 713847770) & ((~203107339) | (~713847770))) ^ (-647462459);
                            int iUU12 = Bf.UU();
                            StringBuilder sbAppend3 = sbAppend2.append(XW.jU("Yly~7\u0014q4\u0011", (short) (((~i28) & iUU12) | ((~iUU12) & i28)), (short) (Bf.UU() ^ i29))).append(str);
                            int i30 = ((~1018677021) & 507201406) | ((~507201406) & 1018677021);
                            int i31 = ((~579643023) & i30) | ((~i30) & 579643023);
                            int iUU13 = C0333iU.UU();
                            throw new IOException(sbAppend3.append(uq.vU("K", (short) ((iUU13 | i31) & ((~iUU13) | (~i31))))).toString());
                        }
                        file2.setWritable(false);
                    } catch (InvocationTargetException e) {
                        throw e.getCause();
                    }
                }
                return arrayList;
            } catch (InvocationTargetException e2) {
                throw e2.getCause();
            }
        } catch (InvocationTargetException e3) {
            throw e3.getCause();
        }
    }

    public static void gU(File file) throws IOException {
        if (file.exists()) {
            if (file.isDirectory()) {
                return;
            } else {
                file.delete();
            }
        }
        boolean zMkdir = file.mkdir();
        int iUU = C0333iU.UU();
        int i = (iUU | (-953458763)) & ((~iUU) | (~(-953458763)));
        int iUU2 = GZ.UU();
        int i2 = (49099269 | 791289083) & ((~49099269) | (~791289083));
        int i3 = ((~i2) & iUU2) | ((~iUU2) & i2);
        int iUU3 = GZ.UU();
        String strQU = LK.qU("]g\u00195E]B0B,\u0019AK`\u001d'96]v\u0015+\u000fj\tKg|';g\u0006\u0006", (short) (((~i) & iUU3) | ((~iUU3) & i)), (short) (GZ.UU() ^ i3));
        if (!zMkdir) {
            throw new IOException(strQU + file.getPath());
        }
        if (!file.isDirectory()) {
            throw new IOException(strQU + file.getPath());
        }
    }

    private Object suz(int i, Object... objArr) {
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 1:
                boolean zEcU = this.gU.ke.ecU(this.bU, this.kU, this.KU);
                if (zEcU) {
                    try {
                        this.gU.pU.YcU(this.bU, ErrorCode.CANCEL);
                    } catch (IOException unused) {
                    }
                }
                if (zEcU || this.KU) {
                    synchronized (this.gU) {
                        this.gU.iU.remove(Integer.valueOf(this.bU));
                    }
                }
                return null;
            default:
                return super.mnz(iUU, objArr);
        }
    }

    @Override // qe.AbstractRunnableC0219Gv
    public Object mnz(int i, Object... objArr) {
        return suz(i, objArr);
    }
}
