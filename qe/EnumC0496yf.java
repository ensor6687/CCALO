package qe;

import java.lang.reflect.Field;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* renamed from: qe.yf, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class EnumC0496yf {
    public static final EnumC0496yf KU = null;
    public static final EnumC0496yf PU = null;
    public static final EnumC0496yf QU = null;
    public static final EnumC0496yf VU = null;
    private static final /* synthetic */ EnumC0496yf[] bU;
    public static final EnumC0496yf gU = null;
    public static final EnumC0496yf kU = null;
    public static final EnumC0496yf vU = null;
    private int UU;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v129, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v160, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v195, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v228, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v28, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v283, types: [int] */
    /* JADX WARN: Type inference failed for: r0v310, types: [int] */
    /* JADX WARN: Type inference failed for: r0v63, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v89, types: [java.lang.Throwable] */
    static {
        int iUU = ZK.UU();
        int i = ((~(-1651583138)) & iUU) | ((~iUU) & (-1651583138));
        int iUU2 = C0478xe.UU() ^ (294961878 ^ (-533752747));
        int iUU3 = qd.UU();
        short s = (short) ((iUU3 | i) & ((~iUU3) | (~i)));
        int iUU4 = qd.UU();
        short s2 = (short) (((~iUU2) & iUU4) | ((~iUU4) & iUU2));
        int[] iArr = new int["\nwQJ\u0017\u000b\u0001\\C\u0007\r[f51\u0001mU0\u0019\u0002hL6\u0013\u0002`:1\u0006\u0007".length()];
        Xr xr = new Xr("\nwQJ\u0017\u000b\u0001\\C\u0007\r[f51\u0001mU0\u0019\u0002hL6\u0013\u0002`:1\u0006\u0007");
        short s3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i2 = s3 * s2;
            iArr[s3] = abstractC0283bUUU.kj((((~s) & i2) | ((~i2) & s)) + iBj);
            s3 = (s3 & 1) + (s3 | 1);
        }
        EnumC0496yf enumC0496yf = new EnumC0496yf(new String(iArr, 0, s3), 0, 1);
        int iUU5 = Bf.UU() ^ (2005968395 ^ (-826020207));
        int iUU6 = Xe.UU();
        short s4 = (short) ((iUU6 | iUU5) & ((~iUU6) | (~iUU5)));
        int[] iArr2 = new int["\u0018;s\u001ex".length()];
        Xr xr2 = new Xr("\u0018;s\u001ex");
        int i3 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            short s5 = C0495yd.UU[i3 % C0495yd.UU.length];
            short s6 = s4;
            int i4 = i3;
            while (i4 != 0) {
                int i5 = s6 ^ i4;
                i4 = (s6 & i4) << 1;
                s6 = i5 == true ? 1 : 0;
            }
            iArr2[i3] = abstractC0283bUUU2.kj(iBj2 - ((s5 | s6) & ((~s5) | (~s6))));
            int i6 = 1;
            while (i6 != 0) {
                int i7 = i3 ^ i6;
                i6 = (i3 & i6) << 1;
                i3 = i7;
            }
        }
        String str = new String(iArr2, 0, i3);
        int i8 = (232858227 | 303682723) & ((~232858227) | (~303682723));
        short sUU = (short) (qd.UU() ^ ((i8 | (-536400743)) & ((~i8) | (~(-536400743)))));
        int[] iArr3 = new int["\u0011\u0015".length()];
        Xr xr3 = new Xr("\u0011\u0015");
        int i9 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj3 = abstractC0283bUUU3.bj(iHm3);
            int i10 = (sUU & i9) + (sUU | i9);
            while (iBj3 != 0) {
                int i11 = i10 ^ iBj3;
                iBj3 = (i10 & iBj3) << 1;
                i10 = i11;
            }
            iArr3[i9] = abstractC0283bUUU3.kj(i10);
            i9++;
        }
        String str2 = new String(iArr3, 0, i9);
        try {
            Class<?> cls = Class.forName(str);
            Field field = 0 != 0 ? cls.getField(str2) : cls.getDeclaredField(str2);
            field.setAccessible(true);
            field.set(null, enumC0496yf);
        } catch (Throwable th) {
        }
        short sUU2 = (short) (Xe.UU() ^ ((371729508 | (-371722956)) & ((~371729508) | (~(-371722956)))));
        int[] iArr4 = new int["\b~|\u007fpn\tpvup\u0004ugruhpfjbyZhgitW[WT[".length()];
        Xr xr4 = new Xr("\b~|\u007fpn\tpvup\u0004ugruhpfjbyZhgitW[WT[");
        int i12 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            iArr4[i12] = abstractC0283bUUU4.kj((sUU2 & sUU2) + (sUU2 | sUU2) + i12 + abstractC0283bUUU4.bj(iHm4));
            i12++;
        }
        String str3 = new String(iArr4, 0, i12);
        int i13 = (((~51251698) & 105512676) | ((~105512676) & 51251698)) ^ 88602388;
        EnumC0496yf enumC0496yf2 = new EnumC0496yf(str3, 1, i13);
        int i14 = ((~2034526378) & 841131980) | ((~841131980) & 2034526378);
        short sUU3 = (short) (qd.UU() ^ (((~(-1265038324)) & i14) | ((~i14) & (-1265038324))));
        int[] iArr5 = new int["!\u0016_,\u001a".length()];
        Xr xr5 = new Xr("!\u0016_,\u001a");
        short s7 = 0;
        while (xr5.zm()) {
            int iHm5 = xr5.hm();
            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
            int iBj4 = abstractC0283bUUU5.bj(iHm5);
            int i15 = sUU3 ^ s7;
            iArr5[s7] = abstractC0283bUUU5.kj((i15 & iBj4) + (i15 | iBj4));
            s7 = (s7 & 1) + (s7 | 1);
        }
        String str4 = new String(iArr5, 0, s7);
        int i16 = ((~(-390028022)) & 390009647) | ((~390009647) & (-390028022));
        int i17 = (949574791 ^ 849143845) ^ (-168160209);
        int iUU7 = qd.UU();
        short s8 = (short) (((~i16) & iUU7) | ((~iUU7) & i16));
        int iUU8 = qd.UU();
        short s9 = (short) ((iUU8 | i17) & ((~iUU8) | (~i17)));
        int[] iArr6 = new int[":\u0018".length()];
        Xr xr6 = new Xr(":\u0018");
        short s10 = 0;
        while (xr6.zm()) {
            int iHm6 = xr6.hm();
            AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
            int iBj5 = abstractC0283bUUU6.bj(iHm6);
            int i18 = s8 + s10;
            while (iBj5 != 0) {
                int i19 = i18 ^ iBj5;
                iBj5 = (i18 & iBj5) << 1;
                i18 = i19;
            }
            iArr6[s10] = abstractC0283bUUU6.kj(i18 - s9);
            int i20 = 1;
            while (i20 != 0) {
                int i21 = s10 ^ i20;
                i20 = (s10 & i20) << 1;
                s10 = i21 == true ? 1 : 0;
            }
        }
        String str5 = new String(iArr6, 0, s10);
        try {
            Class<?> cls2 = Class.forName(str4);
            Field field2 = 0 != 0 ? cls2.getField(str5) : cls2.getDeclaredField(str5);
            field2.setAccessible(true);
            field2.set(null, enumC0496yf2);
        } catch (Throwable th2) {
        }
        short sUU4 = (short) (qd.UU() ^ (1823810712 ^ (-1823824545)));
        int[] iArr7 = new int["@99>11M7?@=RH6H>=MY>DBAJ".length()];
        Xr xr7 = new Xr("@99>11M7?@=RH6H>=MY>DBAJ");
        int i22 = 0;
        while (xr7.zm()) {
            int iHm7 = xr7.hm();
            AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
            int iBj6 = abstractC0283bUUU7.bj(iHm7);
            short s11 = sUU4;
            int i23 = sUU4;
            while (i23 != 0) {
                int i24 = s11 ^ i23;
                i23 = (s11 & i23) << 1;
                s11 = i24 == true ? 1 : 0;
            }
            int i25 = (s11 & sUU4) + (s11 | sUU4);
            int i26 = i22;
            while (i26 != 0) {
                int i27 = i25 ^ i26;
                i26 = (i25 & i26) << 1;
                i25 = i27;
            }
            iArr7[i22] = abstractC0283bUUU7.kj(iBj6 - i25);
            i22++;
        }
        String str6 = new String(iArr7, 0, i22);
        int i28 = ((~418068707) & 418068704) | ((~418068704) & 418068707);
        EnumC0496yf enumC0496yf3 = new EnumC0496yf(str6, i13, i28);
        int i29 = 1489541587 ^ (-1489564635);
        int i30 = (1106815699 | (-1106826608)) & ((~1106815699) | (~(-1106826608)));
        int iUU9 = C0478xe.UU();
        short s12 = (short) (((~i29) & iUU9) | ((~iUU9) & i29));
        int iUU10 = C0478xe.UU();
        String strGU = C0388nq.GU("\u0006x@\u000bv", s12, (short) ((iUU10 | i30) & ((~iUU10) | (~i30))));
        int i31 = 1138196245 ^ 1373805245;
        int i32 = ((~(-305522624)) & i31) | ((~i31) & (-305522624));
        int iUU11 = Xe.UU();
        String strBU = C0470xS.bU("GG", (short) (((~i32) & iUU11) | ((~iUU11) & i32)));
        try {
            Class<?> cls3 = Class.forName(strGU);
            Field field3 = 0 != 0 ? cls3.getField(strBU) : cls3.getDeclaredField(strBU);
            field3.setAccessible(true);
            field3.set(null, enumC0496yf3);
        } catch (Throwable th3) {
        }
        int i33 = (1519380720 | 414753873) & ((~1519380720) | (~414753873));
        int i34 = ((~(-1110912882)) & i33) | ((~i33) & (-1110912882));
        int i35 = 278418806 ^ 551284689;
        int i36 = ((~(-809741566)) & i35) | ((~i35) & (-809741566));
        short sUU5 = (short) (C0478xe.UU() ^ i34);
        short sUU6 = (short) (C0478xe.UU() ^ i36);
        int[] iArr8 = new int["\u001aE\"\f@\u0003\u0019=-z'6\u001f\u000ev\\G:\u0013T\u00039l".length()];
        Xr xr8 = new Xr("\u001aE\"\f@\u0003\u0019=-z'6\u001f\u000ev\\G:\u0013T\u00039l");
        short s13 = 0;
        while (xr8.zm()) {
            int iHm8 = xr8.hm();
            AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
            int iBj7 = abstractC0283bUUU8.bj(iHm8);
            short s14 = C0495yd.UU[s13 % C0495yd.UU.length];
            short s15 = sUU5;
            int i37 = sUU5;
            while (i37 != 0) {
                int i38 = s15 ^ i37;
                i37 = (s15 & i37) << 1;
                s15 = i38 == true ? 1 : 0;
            }
            int i39 = s15 + (s13 * sUU6);
            iArr8[s13] = abstractC0283bUUU8.kj(((s14 | i39) & ((~s14) | (~i39))) + iBj7);
            int i40 = 1;
            while (i40 != 0) {
                int i41 = s13 ^ i40;
                i40 = (s13 & i40) << 1;
                s13 = i41 == true ? 1 : 0;
            }
        }
        EnumC0496yf enumC0496yf4 = new EnumC0496yf(new String(iArr8, 0, s13), i28, (1278295130 | 1278295121) & ((~1278295130) | (~1278295121)));
        int i42 = (196598237 | 1781722328) & ((~196598237) | (~1781722328));
        short sUU7 = (short) (Bf.UU() ^ ((i42 | (-1636124448)) & ((~i42) | (~(-1636124448)))));
        int[] iArr9 = new int["K@\u0006RD".length()];
        Xr xr9 = new Xr("K@\u0006RD");
        int i43 = 0;
        while (xr9.zm()) {
            int iHm9 = xr9.hm();
            AbstractC0283bU abstractC0283bUUU9 = AbstractC0283bU.UU(iHm9);
            iArr9[i43] = abstractC0283bUUU9.kj(abstractC0283bUUU9.bj(iHm9) - (((~i43) & sUU7) | ((~sUU7) & i43)));
            i43 = (i43 & 1) + (i43 | 1);
        }
        String str7 = new String(iArr9, 0, i43);
        int i44 = (241539896 | 595842714) & ((~241539896) | (~595842714));
        int i45 = ((~770076779) & i44) | ((~i44) & 770076779);
        int i46 = 293321055 ^ 1222582273;
        int i47 = (i46 | 1503973504) & ((~i46) | (~1503973504));
        int iUU12 = ZK.UU();
        short s16 = (short) (((~i45) & iUU12) | ((~iUU12) & i45));
        int iUU13 = ZK.UU();
        String strQU = LK.qU("`V", s16, (short) (((~i47) & iUU13) | ((~iUU13) & i47)));
        try {
            Class<?> cls4 = Class.forName(str7);
            Field field4 = 0 != 0 ? cls4.getField(strQU) : cls4.getDeclaredField(strQU);
            field4.setAccessible(true);
            field4.set(null, enumC0496yf4);
        } catch (Throwable th4) {
        }
        int i48 = 300286557 ^ 300286553;
        int i49 = ((~1707969651) & 1707969660) | ((~1707969660) & 1707969651);
        int i50 = 1695522387 ^ 271021898;
        int i51 = (i50 | 1965616073) & ((~i50) | (~1965616073));
        int i52 = (((~1063523755) & 1980320259) | ((~1980320259) & 1063523755)) ^ 1231888028;
        short sUU8 = (short) (C0333iU.UU() ^ i51);
        short sUU9 = (short) (C0333iU.UU() ^ i52);
        int[] iArr10 = new int["G8@A>S;H8E>QJNH]ORFUHRHKfKQONW".length()];
        Xr xr10 = new Xr("G8@A>S;H8E>QJNH]ORFUHRHKfKQONW");
        short s17 = 0;
        while (xr10.zm()) {
            int iHm10 = xr10.hm();
            AbstractC0283bU abstractC0283bUUU10 = AbstractC0283bU.UU(iHm10);
            iArr10[s17] = abstractC0283bUUU10.kj((abstractC0283bUUU10.bj(iHm10) - ((sUU8 & s17) + (sUU8 | s17))) - sUU9);
            int i53 = 1;
            while (i53 != 0) {
                int i54 = s17 ^ i53;
                i53 = (s17 & i53) << 1;
                s17 = i54 == true ? 1 : 0;
            }
        }
        EnumC0496yf enumC0496yf5 = new EnumC0496yf(new String(iArr10, 0, s17), i48, i49);
        int i55 = 411820710 ^ 1419851364;
        String strPU = QS.PU("SF\u000eXD", (short) (qd.UU() ^ ((i55 | (-1277860206)) & ((~i55) | (~(-1277860206))))));
        int i56 = 1258275883 ^ 591706388;
        String strXU = Lq.xU("\u001aV", (short) (qd.UU() ^ (((~(-1773872992)) & i56) | ((~i56) & (-1773872992)))));
        try {
            Class<?> cls5 = Class.forName(strPU);
            Field field5 = 0 != 0 ? cls5.getField(strXU) : cls5.getDeclaredField(strXU);
            field5.setAccessible(true);
            field5.set(null, enumC0496yf5);
        } catch (Throwable th5) {
        }
        int i57 = 1254015258 ^ 1316796994;
        int i58 = ((~79854429) & i57) | ((~i57) & 79854429);
        int i59 = 2049951480 ^ 2049951465;
        int i60 = ((~283771569) & 1830430775) | ((~1830430775) & 283771569);
        int i61 = ((~(-2112890082)) & i60) | ((~i60) & (-2112890082));
        int i62 = 1808175690 ^ (-1808177571);
        int iUU14 = Bf.UU();
        short s18 = (short) ((iUU14 | i61) & ((~iUU14) | (~i61)));
        int iUU15 = Bf.UU();
        short s19 = (short) (((~i62) & iUU15) | ((~iUU15) & i62));
        int[] iArr11 = new int["\u0001uL\u001d\"\txl\u0010\u001c;4:a^\u0001S*k481W\u0014i F\u001d<".length()];
        Xr xr11 = new Xr("\u0001uL\u001d\"\txl\u0010\u001c;4:a^\u0001S*k481W\u0014i F\u001d<");
        short s20 = 0;
        while (xr11.zm()) {
            int iHm11 = xr11.hm();
            AbstractC0283bU abstractC0283bUUU11 = AbstractC0283bU.UU(iHm11);
            int i63 = s20 * s19;
            iArr11[s20] = abstractC0283bUUU11.kj(abstractC0283bUUU11.bj(iHm11) - (C0495yd.UU[s20 % C0495yd.UU.length] ^ ((i63 & s18) + (i63 | s18))));
            int i64 = 1;
            while (i64 != 0) {
                int i65 = s20 ^ i64;
                i64 = (s20 & i64) << 1;
                s20 = i65 == true ? 1 : 0;
            }
        }
        EnumC0496yf enumC0496yf6 = new EnumC0496yf(new String(iArr11, 0, s20), i58, i59);
        int i66 = (857559583 ^ 2034524546) ^ 1247370594;
        int iUU16 = C0333iU.UU();
        String strUU = C0470xS.UU("8-vC1", (short) ((iUU16 | i66) & ((~iUU16) | (~i66))));
        int i67 = ((~(-1444902830)) & 1444894262) | ((~1444894262) & (-1444902830));
        int i68 = 534414247 ^ 204990115;
        int i69 = (i68 | (-334323873)) & ((~i68) | (~(-334323873)));
        int iUU17 = Bf.UU();
        short s21 = (short) ((iUU17 | i67) & ((~iUU17) | (~i67)));
        int iUU18 = Bf.UU();
        String strXU2 = ServiceConnectionC0361kT.XU("F5", s21, (short) ((iUU18 | i69) & ((~iUU18) | (~i69))));
        try {
            Class<?> cls6 = Class.forName(strUU);
            Field field6 = 0 != 0 ? cls6.getField(strXU2) : cls6.getDeclaredField(strXU2);
            field6.setAccessible(true);
            field6.set(null, enumC0496yf6);
        } catch (Throwable th6) {
        }
        int i70 = (143231282 | 1414158790) & ((~143231282) | (~1414158790));
        int i71 = ((~(-1556335687)) & i70) | ((~i70) & (-1556335687));
        int i72 = (((~961141089) & 708425598) | ((~708425598) & 961141089)) ^ (-326112946);
        int iUU19 = C0478xe.UU();
        short s22 = (short) (((~i71) & iUU19) | ((~iUU19) & i71));
        int iUU20 = C0478xe.UU();
        EnumC0496yf enumC0496yf7 = new EnumC0496yf(TL.JU("7m\u001a@s\u0015\u0015gm!GZ\u0004MT\u0017\u000fJ|\u0016@ef7=n(#g\u0014#R", s22, (short) (((~i72) & iUU20) | ((~iUU20) & i72))), (660576833 | 660576839) & ((~660576833) | (~660576839)), (1691551588 ^ 2056544286) ^ 507996009);
        int i73 = ((~(-1046365066)) & 1046364519) | ((~1046364519) & (-1046365066));
        int iUU21 = Bf.UU();
        String strVU = C0520zr.VU(" ;\u0002-r", (short) (((~i73) & iUU21) | ((~iUU21) & i73)));
        String strGU2 = ServiceConnectionC0361kT.gU("H1", (short) (C0478xe.UU() ^ ((924848665 | (-924866909)) & ((~924848665) | (~(-924866909))))));
        try {
            Class<?> cls7 = Class.forName(strVU);
            Field field7 = 0 != 0 ? cls7.getField(strGU2) : cls7.getDeclaredField(strGU2);
            field7.setAccessible(true);
            field7.set(null, enumC0496yf7);
        } catch (Throwable th7) {
        }
        bU = kU();
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
    private EnumC0496yf(String str, int i, int i2) {
        int i3 = 415099792 ^ (-415074179);
        int iUU = C0478xe.UU();
        short s = (short) ((iUU | i3) & ((~iUU) | (~i3)));
        int[] iArr = new int["E8\u007fJ6".length()];
        Xr xr = new Xr("E8\u007fJ6");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s3 = s;
            int i4 = s;
            while (i4 != 0) {
                int i5 = s3 ^ i4;
                i4 = (s3 & i4) << 1;
                s3 = i5 == true ? 1 : 0;
            }
            int i6 = (s3 & s2) + (s3 | s2);
            while (iBj != 0) {
                int i7 = i6 ^ iBj;
                iBj = (i6 & iBj) << 1;
                i6 = i7;
            }
            iArr[s2] = abstractC0283bUUU.kj(i6);
            int i8 = 1;
            while (i8 != 0) {
                int i9 = s2 ^ i8;
                i8 = (s2 & i8) << 1;
                s2 = i9 == true ? 1 : 0;
            }
        }
        String str2 = new String(iArr, 0, s2);
        int iUU2 = GZ.UU();
        int i10 = 1715486773 ^ (-1267140493);
        short sUU = (short) (Xe.UU() ^ ((iUU2 | i10) & ((~iUU2) | (~i10))));
        int[] iArr2 = new int["xw".length()];
        Xr xr2 = new Xr("xw");
        int i11 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            int i12 = ((~i11) & sUU) | ((~sUU) & i11);
            while (iBj2 != 0) {
                int i13 = i12 ^ iBj2;
                iBj2 = (i12 & iBj2) << 1;
                i12 = i13;
            }
            iArr2[i11] = abstractC0283bUUU2.kj(i12);
            int i14 = 1;
            while (i14 != 0) {
                int i15 = i11 ^ i14;
                i14 = (i11 & i14) << 1;
                i11 = i15;
            }
        }
        String str3 = new String(iArr2, 0, i11);
        Integer numValueOf = Integer.valueOf(i2);
        try {
            Class<?> cls = Class.forName(str2);
            Field field = 0 != 0 ? cls.getField(str3) : cls.getDeclaredField(str3);
            field.setAccessible(true);
            field.set(this, numValueOf);
        } catch (Throwable th) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v113, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v139, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v159, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v18, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v194, types: [int] */
    /* JADX WARN: Type inference failed for: r0v204, types: [int] */
    /* JADX WARN: Type inference failed for: r0v38, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v62, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v90, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v99 */
    private static /* synthetic */ EnumC0496yf[] kU() {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        EnumC0496yf[] enumC0496yfArr = new EnumC0496yf[(1352632806 | 1352632801) & ((~1352632806) | (~1352632801))];
        int i = (909120263 | 909145410) & ((~909120263) | (~909145410));
        int iUU = GZ.UU();
        String strQU = C0300eb.QU("J=\tSC", (short) (((~i) & iUU) | ((~iUU) & i)));
        int iUU2 = Bf.UU() ^ (-1185730262);
        int i2 = (920717135 | 1900774342) & ((~920717135) | (~1900774342));
        String strUU = C0290cX.uU("ae", (short) (qd.UU() ^ iUU2), (short) (qd.UU() ^ ((i2 | (-1202379547)) & ((~i2) | (~(-1202379547))))));
        try {
            Class<?> cls = Class.forName(strQU);
            Field field = 0 != 0 ? cls.getField(strUU) : cls.getDeclaredField(strUU);
            field.setAccessible(true);
            obj = field.get(null);
        } catch (Throwable th) {
            obj = null;
        }
        enumC0496yfArr[0] = (EnumC0496yf) obj;
        short sUU = (short) (ZK.UU() ^ ((1745766652 ^ 1403068365) ^ 1001328896));
        int[] iArr = new int["bW!m[".length()];
        Xr xr = new Xr("bW!m[");
        int i3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i4 = sUU + sUU + sUU;
            int i5 = i3;
            while (i5 != 0) {
                int i6 = i4 ^ i5;
                i5 = (i4 & i5) << 1;
                i4 = i6;
            }
            iArr[i3] = abstractC0283bUUU.kj(iBj - i4);
            i3++;
        }
        String str = new String(iArr, 0, i3);
        int i7 = (2092173314 | (-2092196282)) & ((~2092173314) | (~(-2092196282)));
        int i8 = 2085131235 ^ 1855801341;
        int i9 = ((~(-316005064)) & i8) | ((~i8) & (-316005064));
        int iUU3 = Bf.UU();
        short s = (short) (((~i7) & iUU3) | ((~iUU3) & i7));
        int iUU4 = Bf.UU();
        String strGU = C0388nq.GU("\u0010m", s, (short) ((iUU4 | i9) & ((~iUU4) | (~i9))));
        try {
            Class<?> cls2 = Class.forName(str);
            Field field2 = 0 != 0 ? cls2.getField(strGU) : cls2.getDeclaredField(strGU);
            field2.setAccessible(true);
            obj2 = field2.get(null);
        } catch (Throwable th2) {
            obj2 = null;
        }
        enumC0496yfArr[1] = (EnumC0496yf) obj2;
        int i10 = ((~241149119) & 1513159607) | ((~1513159607) & 241149119);
        short sUU2 = (short) (ZK.UU() ^ ((i10 | 1416589222) & ((~i10) | (~1416589222))));
        int[] iArr2 = new int["ZO\u0019eS".length()];
        Xr xr2 = new Xr("ZO\u0019eS");
        int i11 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int i12 = (sUU2 & sUU2) + (sUU2 | sUU2);
            iArr2[i11] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - ((i12 & i11) + (i12 | i11)));
            int i13 = 1;
            while (i13 != 0) {
                int i14 = i11 ^ i13;
                i13 = (i11 & i13) << 1;
                i11 = i14;
            }
        }
        String str2 = new String(iArr2, 0, i11);
        int i15 = ((~(-967130070)) & 967128831) | ((~967128831) & (-967130070));
        short sUU3 = (short) (Bf.UU() ^ ((1873267211 ^ 1632640822) ^ (-251122439)));
        short sUU4 = (short) (Bf.UU() ^ i15);
        int[] iArr3 = new int["3\u0017".length()];
        Xr xr3 = new Xr("3\u0017");
        short s2 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj2 = abstractC0283bUUU3.bj(iHm3);
            short s3 = C0495yd.UU[s2 % C0495yd.UU.length];
            int i16 = sUU3 + sUU3;
            int i17 = s2 * sUU4;
            while (i17 != 0) {
                int i18 = i16 ^ i17;
                i17 = (i16 & i17) << 1;
                i16 = i18;
            }
            int i19 = s3 ^ i16;
            while (iBj2 != 0) {
                int i20 = i19 ^ iBj2;
                iBj2 = (i19 & iBj2) << 1;
                i19 = i20;
            }
            iArr3[s2] = abstractC0283bUUU3.kj(i19);
            s2 = (s2 & 1) + (s2 | 1);
        }
        String str3 = new String(iArr3, 0, s2);
        try {
            Class<?> cls3 = Class.forName(str2);
            Field field3 = 0 != 0 ? cls3.getField(str3) : cls3.getDeclaredField(str3);
            field3.setAccessible(true);
            obj3 = field3.get(null);
        } catch (Throwable th3) {
            obj3 = null;
        }
        enumC0496yfArr[((~359002914) & 359002912) | ((~359002912) & 359002914)] = (EnumC0496yf) obj3;
        int i21 = ((~1355415662) & 157906698) | ((~157906698) & 1355415662);
        int i22 = (i21 | 1503877630) & ((~i21) | (~1503877630));
        int iUU5 = C0333iU.UU();
        short s4 = (short) (((~i22) & iUU5) | ((~iUU5) & i22));
        int[] iArr4 = new int["\u001b\u0010U\"\f".length()];
        Xr xr4 = new Xr("\u001b\u0010U\"\f");
        short s5 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            iArr4[s5] = abstractC0283bUUU4.kj(abstractC0283bUUU4.bj(iHm4) - (s4 ^ s5));
            s5 = (s5 & 1) + (s5 | 1);
        }
        String str4 = new String(iArr4, 0, s5);
        int i23 = ((~762385186) & 762382420) | ((~762382420) & 762385186);
        int i24 = (496140189 | 496137504) & ((~496140189) | (~496137504));
        short sUU5 = (short) (GZ.UU() ^ i23);
        int iUU6 = GZ.UU();
        short s6 = (short) (((~i24) & iUU6) | ((~iUU6) & i24));
        int[] iArr5 = new int["qD".length()];
        Xr xr5 = new Xr("qD");
        int i25 = 0;
        while (xr5.zm()) {
            int iHm5 = xr5.hm();
            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
            int iBj3 = abstractC0283bUUU5.bj(iHm5);
            int i26 = i25 * s6;
            iArr5[i25] = abstractC0283bUUU5.kj(iBj3 - ((i26 | sUU5) & ((~i26) | (~sUU5))));
            i25++;
        }
        String str5 = new String(iArr5, 0, i25);
        try {
            Class<?> cls4 = Class.forName(str4);
            Field field4 = 0 != 0 ? cls4.getField(str5) : cls4.getDeclaredField(str5);
            field4.setAccessible(true);
            obj4 = field4.get(null);
        } catch (Throwable th4) {
            obj4 = null;
        }
        int i27 = 1458619112 ^ 47133076;
        enumC0496yfArr[((~1413477247) & i27) | ((~i27) & 1413477247)] = (EnumC0496yf) obj4;
        int i28 = ((~2011894788) & 2011890505) | ((~2011890505) & 2011894788);
        int i29 = ((~1562893094) & 1562889440) | ((~1562889440) & 1562893094);
        short sUU6 = (short) (ZK.UU() ^ i28);
        int iUU7 = ZK.UU();
        short s7 = (short) (((~i29) & iUU7) | ((~iUU7) & i29));
        int[] iArr6 = new int[";0yF4".length()];
        Xr xr6 = new Xr(";0yF4");
        short s8 = 0;
        while (xr6.zm()) {
            int iHm6 = xr6.hm();
            AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
            iArr6[s8] = abstractC0283bUUU6.kj((abstractC0283bUUU6.bj(iHm6) - ((sUU6 & s8) + (sUU6 | s8))) - s7);
            int i30 = 1;
            while (i30 != 0) {
                int i31 = s8 ^ i30;
                i30 = (s8 & i30) << 1;
                s8 = i31 == true ? 1 : 0;
            }
        }
        String str6 = new String(iArr6, 0, s8);
        int i32 = (1871911836 | 1871911334) & ((~1871911836) | (~1871911334));
        int iUU8 = ZK.UU();
        String strPU = QS.PU("\u0005\u000e", (short) ((iUU8 | i32) & ((~iUU8) | (~i32))));
        try {
            Class<?> cls5 = Class.forName(str6);
            Field field5 = 0 != 0 ? cls5.getField(strPU) : cls5.getDeclaredField(strPU);
            field5.setAccessible(true);
            obj5 = field5.get(null);
        } catch (Throwable th5) {
            obj5 = null;
        }
        int i33 = (1396345605 | 1197587534) & ((~1396345605) | (~1197587534));
        enumC0496yfArr[((~341522255) & i33) | ((~i33) & 341522255)] = (EnumC0496yf) obj5;
        int i34 = (358977492 ^ 292884416) ^ (-68199174);
        int iUU9 = C0478xe.UU();
        short s9 = (short) (((~i34) & iUU9) | ((~iUU9) & i34));
        int[] iArr7 = new int["5q\u000e<b".length()];
        Xr xr7 = new Xr("5q\u000e<b");
        int i35 = 0;
        while (xr7.zm()) {
            int iHm7 = xr7.hm();
            AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
            int iBj4 = abstractC0283bUUU7.bj(iHm7);
            short s10 = C0495yd.UU[i35 % C0495yd.UU.length];
            int i36 = (s9 & s9) + (s9 | s9);
            int i37 = i35;
            while (i37 != 0) {
                int i38 = i36 ^ i37;
                i37 = (i36 & i37) << 1;
                i36 = i38;
            }
            iArr7[i35] = abstractC0283bUUU7.kj((s10 ^ i36) + iBj4);
            i35 = (i35 & 1) + (i35 | 1);
        }
        String str7 = new String(iArr7, 0, i35);
        int i39 = ((~747102039) & 1697101071) | ((~1697101071) & 747102039);
        int i40 = (i39 | 1235235424) & ((~i39) | (~1235235424));
        int i41 = (1626147974 | 1626175849) & ((~1626147974) | (~1626175849));
        short sUU7 = (short) (ZK.UU() ^ i40);
        int iUU10 = ZK.UU();
        String strPU2 = LX.pU("_x", sUU7, (short) (((~i41) & iUU10) | ((~iUU10) & i41)));
        try {
            Class<?> cls6 = Class.forName(str7);
            Field field6 = 0 != 0 ? cls6.getField(strPU2) : cls6.getDeclaredField(strPU2);
            field6.setAccessible(true);
            obj6 = field6.get(null);
        } catch (Throwable th6) {
            obj6 = null;
        }
        enumC0496yfArr[643953798 ^ 643953795] = (EnumC0496yf) obj6;
        int i42 = 1474081141 ^ (-1474077566);
        int iUU11 = KK.UU();
        String strUU2 = C0470xS.UU("1&o<*", (short) (((~i42) & iUU11) | ((~iUU11) & i42)));
        int i43 = (1635076565 | 1635078577) & ((~1635076565) | (~1635078577));
        int i44 = ((~2103106800) & 1465852252) | ((~1465852252) & 2103106800);
        int i45 = ((~705035181) & i44) | ((~i44) & 705035181);
        int iUU12 = ZK.UU();
        String strXU = ServiceConnectionC0361kT.XU("\fv", (short) (((~i43) & iUU12) | ((~iUU12) & i43)), (short) (ZK.UU() ^ i45));
        try {
            Class<?> cls7 = Class.forName(strUU2);
            Field field7 = 0 != 0 ? cls7.getField(strXU) : cls7.getDeclaredField(strXU);
            field7.setAccessible(true);
            obj7 = field7.get(null);
        } catch (Throwable th7) {
            obj7 = null;
        }
        int i46 = 2104017843 ^ 198649710;
        enumC0496yfArr[((~1992287451) & i46) | ((~i46) & 1992287451)] = (EnumC0496yf) obj7;
        return enumC0496yfArr;
    }

    /* JADX WARN: Type inference failed for: r0v21, types: [java.lang.Throwable] */
    @Override // java.lang.Enum
    public String toString() {
        Object obj;
        int iUU = C0478xe.UU() ^ (518615461 ^ (-279818166));
        int i = ((~(-687253553)) & 687257439) | ((~687257439) & (-687253553));
        int iUU2 = Bf.UU();
        short s = (short) ((iUU2 | iUU) & ((~iUU2) | (~iUU)));
        int iUU3 = Bf.UU();
        short s2 = (short) (((~i) & iUU3) | ((~iUU3) & i));
        int[] iArr = new int["#\u0016](\u0014".length()];
        Xr xr = new Xr("#\u0016](\u0014");
        int i2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s3 = s;
            int i3 = i2;
            while (i3 != 0) {
                int i4 = s3 ^ i3;
                i3 = (s3 & i3) << 1;
                s3 = i4 == true ? 1 : 0;
            }
            while (iBj != 0) {
                int i5 = s3 ^ iBj;
                iBj = (s3 & iBj) << 1;
                s3 = i5 == true ? 1 : 0;
            }
            iArr[i2] = abstractC0283bUUU.kj(s3 - s2);
            i2++;
        }
        String str = new String(iArr, 0, i2);
        int iUU4 = KK.UU();
        int i6 = ((~377017875) & iUU4) | ((~iUU4) & 377017875);
        int iUU5 = ZK.UU();
        short s4 = (short) (((~i6) & iUU5) | ((~iUU5) & i6));
        int[] iArr2 = new int["\t\n".length()];
        Xr xr2 = new Xr("\t\n");
        int i7 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            int i8 = s4 + s4;
            int i9 = (i8 & s4) + (i8 | s4);
            iArr2[i7] = abstractC0283bUUU2.kj(iBj2 - ((i9 & i7) + (i9 | i7)));
            i7++;
        }
        String str2 = new String(iArr2, 0, i7);
        try {
            Class<?> cls = Class.forName(str);
            Field field = 0 != 0 ? cls.getField(str2) : cls.getDeclaredField(str2);
            field.setAccessible(true);
            obj = field.get(this);
        } catch (Throwable th) {
            obj = null;
        }
        return Integer.toString(((Integer) obj).intValue());
    }
}
