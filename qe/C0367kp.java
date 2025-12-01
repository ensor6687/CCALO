package qe;

import android.os.Bundle;
import java.lang.reflect.Field;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* renamed from: qe.kp, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class C0367kp implements XK {
    public String UU;
    public int[] bU;

    /* JADX WARN: Type inference failed for: r0v20, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v37, types: [java.lang.Throwable] */
    public C0367kp(int[] iArr, String str) {
        int i = (2135733520 | 2135726459) & ((~2135733520) | (~2135726459));
        int iUU = Xe.UU();
        int i2 = 1304741644 ^ (-1415752233);
        int i3 = ((~i2) & iUU) | ((~iUU) & i2);
        int iUU2 = C0333iU.UU();
        short s = (short) (((~i) & iUU2) | ((~iUU2) & i));
        int iUU3 = C0333iU.UU();
        short s2 = (short) (((~i3) & iUU3) | ((~iUU3) & i3));
        int[] iArr2 = new int[")\u001cc $".length()];
        Xr xr = new Xr(")\u001cc $");
        short s3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i4 = (s & s3) + (s | s3);
            iArr2[s3] = abstractC0283bUUU.kj(((i4 & iBj) + (i4 | iBj)) - s2);
            int i5 = 1;
            while (i5 != 0) {
                int i6 = s3 ^ i5;
                i5 = (s3 & i5) << 1;
                s3 = i6 == true ? 1 : 0;
            }
        }
        String str2 = new String(iArr2, 0, s3);
        int iUU4 = Bf.UU();
        int i7 = 1297253510 ^ (-201222277);
        int i8 = ((~i7) & iUU4) | ((~iUU4) & i7);
        int iUU5 = C0478xe.UU();
        String strKU = C0470xS.kU("cW", (short) ((iUU5 | i8) & ((~iUU5) | (~i8))));
        try {
            Class<?> cls = Class.forName(str2);
            Field field = 1 != 0 ? cls.getField(strKU) : cls.getDeclaredField(strKU);
            field.setAccessible(true);
            field.set(this, iArr);
        } catch (Throwable th) {
        }
        int i9 = 704573680 ^ (-704563783);
        int iUU6 = C0478xe.UU();
        short s4 = (short) (((~i9) & iUU6) | ((~iUU6) & i9));
        short sUU = (short) (C0478xe.UU() ^ ((878280897 ^ 1615246528) ^ (-1411327376)));
        int[] iArr3 = new int["TG\u000fKO".length()];
        Xr xr2 = new Xr("TG\u000fKO");
        short s5 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            iArr3[s5] = abstractC0283bUUU2.kj(s4 + s5 + abstractC0283bUUU2.bj(iHm2) + sUU);
            int i10 = 1;
            while (i10 != 0) {
                int i11 = s5 ^ i10;
                i10 = (s5 & i10) << 1;
                s5 = i11 == true ? 1 : 0;
            }
        }
        String str3 = new String(iArr3, 0, s5);
        String strBU = C0470xS.bU("12", (short) (C0333iU.UU() ^ ((565486010 | 565503443) & ((~565486010) | (~565503443)))));
        try {
            Class<?> cls2 = Class.forName(str3);
            Field field2 = 1 != 0 ? cls2.getField(strBU) : cls2.getDeclaredField(strBU);
            field2.setAccessible(true);
            field2.set(this, str);
        } catch (Throwable th2) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v129, types: [int] */
    /* JADX WARN: Type inference failed for: r0v34, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v59, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v83, types: [java.lang.Throwable] */
    @Override // qe.XK
    public Bundle AcU() throws NoSuchAlgorithmException {
        Object obj;
        Object obj2;
        MessageDigest messageDigest = null;
        int i = ((~464518245) & 464497660) | ((~464497660) & 464518245);
        short sUU = (short) (GZ.UU() ^ (1222942726 ^ 1222935338));
        short sUU2 = (short) (GZ.UU() ^ i);
        int[] iArr = new int["\\i\u000e\t\u0015qO".length()];
        Xr xr = new Xr("\\i\u000e\t\u0015qO");
        short s = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s2 = C0495yd.UU[s % C0495yd.UU.length];
            short s3 = sUU;
            int i2 = sUU;
            while (i2 != 0) {
                int i3 = s3 ^ i2;
                i2 = (s3 & i2) << 1;
                s3 = i3 == true ? 1 : 0;
            }
            int i4 = s * sUU2;
            while (i4 != 0) {
                int i5 = s3 ^ i4;
                i4 = (s3 & i4) << 1;
                s3 = i5 == true ? 1 : 0;
            }
            iArr[s] = abstractC0283bUUU.kj((((~s3) & s2) | ((~s2) & s3)) + iBj);
            s = (s & 1) + (s | 1);
        }
        try {
            messageDigest = MessageDigest.getInstance(new String(iArr, 0, s));
        } catch (Exception e) {
        }
        int i6 = ((~(-904640123)) & 904637951) | ((~904637951) & (-904640123));
        int iUU = KK.UU();
        String strVU = uq.vU("\u0011\u0006K\n\u0014", (short) ((iUU | i6) & ((~iUU) | (~i6))));
        int i7 = 411511261 ^ 269293825;
        int i8 = (i7 | 143288160) & ((~i7) | (~143288160));
        int i9 = ((~1806399421) & 1848357914) | ((~1848357914) & 1806399421);
        int i10 = ((~92312478) & i9) | ((~i9) & 92312478);
        int iUU2 = ZK.UU();
        short s4 = (short) (((~i8) & iUU2) | ((~iUU2) & i8));
        short sUU3 = (short) (ZK.UU() ^ i10);
        int[] iArr2 = new int["fi".length()];
        Xr xr2 = new Xr("fi");
        int i11 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            iArr2[i11] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - ((i11 * sUU3) ^ s4));
            i11++;
        }
        String str = new String(iArr2, 0, i11);
        try {
            Class<?> cls = Class.forName(strVU);
            Field field = 1 != 0 ? cls.getField(str) : cls.getDeclaredField(str);
            field.setAccessible(true);
            obj = field.get(this);
        } catch (Throwable th) {
            obj = null;
        }
        Qf qf = new Qf((String) obj);
        int i12 = 981594479 ^ 1752595635;
        int i13 = ((~(-1391961178)) & i12) | ((~i12) & (-1391961178));
        int i14 = 1804821487 ^ 152863625;
        int i15 = ((~(-1653602502)) & i14) | ((~i14) & (-1653602502));
        int iUU3 = C0478xe.UU();
        short s5 = (short) (((~i13) & iUU3) | ((~iUU3) & i13));
        int iUU4 = C0478xe.UU();
        String strBU = C0368kv.BU("/$m,2", s5, (short) (((~i15) & iUU4) | ((~iUU4) & i15)));
        int i16 = ((1062982970 | 1921996389) & ((~1062982970) | (~1921996389))) ^ (-1305775847);
        int iUU5 = qd.UU();
        short s6 = (short) ((iUU5 | i16) & ((~iUU5) | (~i16)));
        int[] iArr3 = new int["\u001d\u000f".length()];
        Xr xr3 = new Xr("\u001d\u000f");
        int i17 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj2 = abstractC0283bUUU3.bj(iHm3);
            int i18 = (s6 & s6) + (s6 | s6);
            int i19 = (i18 & s6) + (i18 | s6);
            int i20 = i17;
            while (i20 != 0) {
                int i21 = i19 ^ i20;
                i20 = (i19 & i20) << 1;
                i19 = i21;
            }
            while (iBj2 != 0) {
                int i22 = i19 ^ iBj2;
                iBj2 = (i19 & iBj2) << 1;
                i19 = i22;
            }
            iArr3[i17] = abstractC0283bUUU3.kj(i19);
            int i23 = 1;
            while (i23 != 0) {
                int i24 = i17 ^ i23;
                i23 = (i17 & i23) << 1;
                i17 = i24;
            }
        }
        String str2 = new String(iArr3, 0, i17);
        try {
            Class<?> cls2 = Class.forName(strBU);
            Field field2 = 1 != 0 ? cls2.getField(str2) : cls2.getDeclaredField(str2);
            field2.setAccessible(true);
            obj2 = field2.get(this);
        } catch (Throwable th2) {
            obj2 = null;
        }
        try {
            Aq.XU(messageDigest, (int[]) obj2, qf);
        } catch (Exception e2) {
        }
        String string = qf.toString();
        int i25 = ((1114655661 | 594800980) & ((~1114655661) | (~594800980))) ^ 1627632379;
        int iUU6 = C0333iU.UU();
        String strXU = Lq.xU("\u0014bx\u0017\u0014", (short) ((iUU6 | i25) & ((~iUU6) | (~i25))));
        int i26 = (1987123683 | 6612988) & ((~1987123683) | (~6612988));
        int i27 = ((~1981123138) & i26) | ((~i26) & 1981123138);
        int i28 = ((1771536209 | 1215730921) & ((~1771536209) | (~1215730921))) ^ 568454714;
        short sUU4 = (short) (GZ.UU() ^ i27);
        short sUU5 = (short) (GZ.UU() ^ i28);
        int[] iArr4 = new int["h<".length()];
        Xr xr4 = new Xr("h<");
        int i29 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            int iBj3 = abstractC0283bUUU4.bj(iHm4);
            short s7 = C0495yd.UU[i29 % C0495yd.UU.length];
            int i30 = i29 * sUU5;
            int i31 = (i30 & sUU4) + (i30 | sUU4);
            iArr4[i29] = abstractC0283bUUU4.kj(iBj3 - ((s7 | i31) & ((~s7) | (~i31))));
            i29++;
        }
        String str3 = new String(iArr4, 0, i29);
        try {
            Class<?> cls3 = Class.forName(strXU);
            Field field3 = 1 != 0 ? cls3.getField(str3) : cls3.getDeclaredField(str3);
            field3.setAccessible(true);
            field3.set(this, string);
        } catch (Throwable th3) {
        }
        Bundle bundle = new Bundle();
        int i32 = (115412843 | (-115431020)) & ((~115412843) | (~(-115431020)));
        int iUU7 = KK.UU();
        bundle.putSerializable(C0470xS.UU("\u0013\u0007\u0016\u0019\u0011\u001a", (short) (((~i32) & iUU7) | ((~iUU7) & i32))), this);
        return bundle;
    }
}
