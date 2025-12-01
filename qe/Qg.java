package qe;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class Qg {
    public int KU;
    private int[] PU;
    public int UU;
    public int bU;
    public int gU;
    public int kU;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v214, types: [int] */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r1v81 */
    public Qg(int i) throws Throwable {
        switch (i) {
            case 1:
                int[] iArr = {8};
                int iUU = GZ.UU();
                int i2 = (iUU | 768039535) & ((~iUU) | (~768039535));
                int i3 = ((1179924039 | 1160536096) & ((~1179924039) | (~1160536096))) ^ 58218099;
                int iUU2 = qd.UU() ^ (1295208795 ^ 1768263329);
                int i4 = ((~1194322053) & 763386450) | ((~763386450) & 1194322053);
                int i5 = (i4 | 1789899477) & ((~i4) | (~1789899477));
                int i6 = (1125927988 | (-1125935267)) & ((~1125927988) | (~(-1125935267)));
                int i7 = ((~640822248) & 1861048834) | ((~1861048834) & 640822248);
                int i8 = ((~(-1222602302)) & i7) | ((~i7) & (-1222602302));
                short sUU = (short) (Bf.UU() ^ i6);
                short sUU2 = (short) (Bf.UU() ^ i8);
                int[] iArr2 = new int["\u001b\u001e\u0001Iy".length()];
                Xr xr = new Xr("\u001b\u001e\u0001Iy");
                short s = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    int i9 = s * sUU2;
                    iArr2[s] = abstractC0283bUUU.kj(iBj - ((i9 | sUU) & ((~i9) | (~sUU))));
                    s = (s & 1) + (s | 1);
                }
                Class<?> cls = Class.forName(new String(iArr2, 0, s));
                int iUU3 = ZK.UU();
                Class<?>[] clsArr = new Class[((~1651575016) & iUU3) | ((~iUU3) & 1651575016)];
                clsArr[0] = Integer.TYPE;
                clsArr[1] = Integer.TYPE;
                clsArr[(((~1347052028) & 690714729) | ((~690714729) & 1347052028)) ^ 2036406679] = Integer.TYPE;
                clsArr[(((~180313440) & 422675239) | ((~422675239) & 180313440)) ^ 328130116] = Integer.TYPE;
                clsArr[(551349350 | 551349346) & ((~551349350) | (~551349346))] = int[].class;
                int i10 = (1868350833 | 829059798) & ((~1868350833) | (~829059798));
                Object[] objArr = new Object[(i10 | 1580644258) & ((~i10) | (~1580644258))];
                objArr[0] = Integer.valueOf(i2);
                objArr[1] = Integer.valueOf(i3);
                int iUU4 = KK.UU();
                int i11 = 54705791 ^ 356129813;
                objArr[((~i11) & iUU4) | ((~iUU4) & i11)] = Integer.valueOf(iUU2);
                objArr[GZ.UU() ^ (((~1681460935) & 1241404591) | ((~1241404591) & 1681460935))] = Integer.valueOf(i5);
                objArr[KK.UU() ^ (((~92213041) & 319270237) | ((~319270237) & 92213041))] = iArr;
                int i12 = 374663888 ^ 735054135;
                int i13 = ((~(-1032097191)) & i12) | ((~i12) & (-1032097191));
                int i14 = ((1540710663 | 816279174) & ((~1540710663) | (~816279174))) ^ (-1802636886);
                int iUU5 = Bf.UU();
                short s2 = (short) ((iUU5 | i13) & ((~iUU5) | (~i13)));
                int iUU6 = Bf.UU();
                Method declaredMethod = cls.getDeclaredMethod(C0368kv.BU("\r\u000e", s2, (short) (((~i14) & iUU6) | ((~iUU6) & i14))), clsArr);
                try {
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(this, objArr);
                    return;
                } catch (InvocationTargetException e) {
                    throw e.getCause();
                }
            case 2:
                int[] iArr3 = {9, 12};
                int iUU7 = C0333iU.UU() ^ (-953468950);
                int iUU8 = GZ.UU() ^ 768039550;
                int iUU9 = qd.UU();
                int i15 = (iUU9 | 609673205) & ((~iUU9) | (~609673205));
                int i16 = (761399374 | 1890340243) & ((~761399374) | (~1890340243));
                int i17 = ((~1573799390) & i16) | ((~i16) & 1573799390);
                int i18 = (1242904031 | 978047580) & ((~1242904031) | (~978047580));
                int i19 = ((~(-1885259293)) & i18) | ((~i18) & (-1885259293));
                int iUU10 = GZ.UU();
                int i20 = ((~(-768018152)) & iUU10) | ((~iUU10) & (-768018152));
                short sUU3 = (short) (Xe.UU() ^ i19);
                int iUU11 = Xe.UU();
                short s3 = (short) (((~i20) & iUU11) | ((~iUU11) & i20));
                int[] iArr4 = new int["\u001e:z\b\t".length()];
                Xr xr2 = new Xr("\u001e:z\b\t");
                short s4 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    int iBj2 = abstractC0283bUUU2.bj(iHm2);
                    short s5 = C0495yd.UU[s4 % C0495yd.UU.length];
                    int i21 = (sUU3 & sUU3) + (sUU3 | sUU3) + (s4 * s3);
                    iArr4[s4] = abstractC0283bUUU2.kj(((s5 | i21) & ((~s5) | (~i21))) + iBj2);
                    int i22 = 1;
                    while (i22 != 0) {
                        int i23 = s4 ^ i22;
                        i22 = (s4 & i22) << 1;
                        s4 = i23 == true ? 1 : 0;
                    }
                }
                Class<?> cls2 = Class.forName(new String(iArr4, 0, s4));
                int iUU12 = GZ.UU();
                int i24 = 1095902181 ^ 1821735307;
                Class<?>[] clsArr2 = new Class[(iUU12 | i24) & ((~iUU12) | (~i24))];
                clsArr2[0] = Integer.TYPE;
                clsArr2[1] = Integer.TYPE;
                clsArr2[1941748156 ^ 1941748158] = Integer.TYPE;
                clsArr2[(1686040962 | 1686040961) & ((~1686040962) | (~1686040961))] = Integer.TYPE;
                int iUU13 = qd.UU();
                int i25 = 1927892978 ^ 1455394827;
                clsArr2[(iUU13 | i25) & ((~iUU13) | (~i25))] = int[].class;
                Object[] objArr2 = new Object[1460564558 ^ 1460564555];
                objArr2[0] = Integer.valueOf(iUU7);
                objArr2[1] = Integer.valueOf(iUU8);
                objArr2[((~481405548) & 481405550) | ((~481405550) & 481405548)] = Integer.valueOf(i15);
                objArr2[(1917021933 | 1917021934) & ((~1917021933) | (~1917021934))] = Integer.valueOf(i17);
                int iUU14 = qd.UU();
                int i26 = 1762030015 ^ 1297133126;
                objArr2[(iUU14 | i26) & ((~iUU14) | (~i26))] = iArr3;
                Method declaredMethod2 = cls2.getDeclaredMethod(uq.vU("vu", (short) (Xe.UU() ^ (qd.UU() ^ (-609673111)))), clsArr2);
                try {
                    declaredMethod2.setAccessible(true);
                    declaredMethod2.invoke(this, objArr2);
                    return;
                } catch (InvocationTargetException e2) {
                    throw e2.getCause();
                }
            case 3:
                int[] iArr5 = {12, 16};
                int iUU15 = qd.UU();
                int i27 = (1147948778 | 1614450975) & ((~1147948778) | (~1614450975));
                int i28 = ((~i27) & iUU15) | ((~iUU15) & i27);
                int iUU16 = C0333iU.UU() ^ (1929930156 ^ (-1272753575));
                int iUU17 = Xe.UU();
                int i29 = 228479479 ^ (-339231842);
                int i30 = (iUU17 | i29) & ((~iUU17) | (~i29));
                int iUU18 = ZK.UU();
                int i31 = (iUU18 | 1651575022) & ((~iUU18) | (~1651575022));
                int iUU19 = qd.UU();
                int i32 = (2142000048 | 1543170526) & ((~2142000048) | (~1543170526));
                int i33 = (iUU19 | i32) & ((~iUU19) | (~i32));
                int iUU20 = C0478xe.UU() ^ 239401597;
                short sUU4 = (short) (ZK.UU() ^ i33);
                int iUU21 = ZK.UU();
                short s6 = (short) (((~iUU20) & iUU21) | ((~iUU21) & iUU20));
                int[] iArr6 = new int["\u0017\nQs\t".length()];
                Xr xr3 = new Xr("\u0017\nQs\t");
                short s7 = 0;
                while (xr3.zm()) {
                    int iHm3 = xr3.hm();
                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                    int iBj3 = abstractC0283bUUU3.bj(iHm3);
                    int i34 = sUU4 + s7;
                    int i35 = (i34 & iBj3) + (i34 | iBj3);
                    int i36 = s6;
                    while (i36 != 0) {
                        int i37 = i35 ^ i36;
                        i36 = (i35 & i36) << 1;
                        i35 = i37;
                    }
                    iArr6[s7] = abstractC0283bUUU3.kj(i35);
                    int i38 = 1;
                    while (i38 != 0) {
                        int i39 = s7 ^ i38;
                        i38 = (s7 & i38) << 1;
                        s7 = i39 == true ? 1 : 0;
                    }
                }
                Class<?> cls3 = Class.forName(new String(iArr6, 0, s7));
                int iUU22 = Bf.UU();
                Class<?>[] clsArr3 = new Class[(iUU22 | 1185733322) & ((~iUU22) | (~1185733322))];
                clsArr3[0] = Integer.TYPE;
                clsArr3[1] = Integer.TYPE;
                int i40 = 1457840132 ^ 1542600979;
                clsArr3[(i40 | 219601173) & ((~i40) | (~219601173))] = Integer.TYPE;
                clsArr3[(1041073236 | 1041073239) & ((~1041073236) | (~1041073239))] = Integer.TYPE;
                clsArr3[((1065258472 | 1707966888) & ((~1065258472) | (~1707966888))) ^ 1521683524] = int[].class;
                Object[] objArr3 = new Object[KK.UU() ^ (1284186394 ^ 1525908343)];
                objArr3[0] = Integer.valueOf(i28);
                objArr3[1] = Integer.valueOf(iUU16);
                objArr3[852098577 ^ 852098579] = Integer.valueOf(i30);
                int i41 = 955754748 ^ 975616962;
                objArr3[(i41 | 47256381) & ((~i41) | (~47256381))] = Integer.valueOf(i31);
                int iUU23 = Bf.UU();
                objArr3[((~1185733323) & iUU23) | ((~iUU23) & 1185733323)] = iArr5;
                Method declaredMethod3 = cls3.getDeclaredMethod(C0470xS.bU("tu", (short) (ZK.UU() ^ (ZK.UU() ^ 1651578403))), clsArr3);
                try {
                    declaredMethod3.setAccessible(true);
                    declaredMethod3.invoke(this, objArr3);
                    return;
                } catch (InvocationTargetException e3) {
                    throw e3.getCause();
                }
            default:
                int iUU24 = GZ.UU();
                int i42 = (1993518246 | (-1528138244)) & ((~1993518246) | (~(-1528138244)));
                throw new IllegalArgumentException(C0470xS.kU("^\u0005\u000ey\u0006\u0004\u007f<\u0012\u0018\u0010\u0006", (short) (qd.UU() ^ ((iUU24 | i42) & ((~iUU24) | (~i42))))));
        }
    }

    private void UU(int i, int i2, int i3, int i4, int... iArr) {
        this.gU = i;
        this.KU = i / 2;
        this.bU = i2;
        this.UU = i3;
        this.kU = i4;
        this.PU = iArr;
    }

    public static final boolean XU(RandomAccessFile randomAccessFile, long j) throws IOException {
        long jBU = Xe.bU();
        long j2 = (3685121408338553649L | (-2627917652153269948L)) & ((~3685121408338553649L) | (~(-2627917652153269948L)));
        long j3 = j - ((jBU | j2) & ((~jBU) | (~j2)));
        if (j3 < 0) {
            return false;
        }
        randomAccessFile.seek(j3);
        return randomAccessFile.readInt() == (C0333iU.UU() ^ (-1755303445));
    }

    public static long gU(ByteBuffer byteBuffer) {
        JL.VU(byteBuffer);
        return GH.KU(byteBuffer, byteBuffer.position() + 12);
    }

    public int[] Oa() {
        return Arrays.copyOf(this.PU, this.PU.length);
    }
}
