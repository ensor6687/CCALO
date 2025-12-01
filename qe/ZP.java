package qe;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class ZP {
    public final String[] UU;

    private ZP(YW yw) {
        this.UU = (String[]) yw.UU.toArray(new String[yw.UU.size()]);
    }

    public /* synthetic */ ZP(YW yw, C0391oW c0391oW) {
        this(yw);
    }

    public ZP(String[] strArr) {
        this.UU = strArr;
    }

    private Object XBz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                return (String) RunnableC0510zT.wxz(478952, this.UU, (String) objArr[0]);
            case 2:
                String str = (String) mnz(15451, (String) objArr[0]);
                if (str != null) {
                    return (Date) QN.Fwz(422304, str);
                }
                return null;
            case 3:
                TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
                int length = this.UU.length / 2;
                for (int i2 = 0; i2 < length; i2 = (i2 & 1) + (i2 | 1)) {
                    treeSet.add(this.UU[i2 * 2]);
                }
                return Collections.unmodifiableSet(treeSet);
            case 4:
                YW yw = new YW();
                Collections.addAll(yw.UU, this.UU);
                return yw;
            case 5:
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                int length2 = this.UU.length / 2;
                int i3 = 0;
                while (i3 < length2) {
                    String str2 = this.UU[i3 * 2];
                    List arrayList = (List) linkedHashMap.get(str2);
                    if (arrayList == null) {
                        arrayList = new ArrayList(2);
                        linkedHashMap.put(str2, arrayList);
                    }
                    arrayList.add((String) mnz(303856, Integer.valueOf(i3)));
                    int i4 = 1;
                    while (i4 != 0) {
                        int i5 = i3 ^ i4;
                        i4 = (i3 & i4) << 1;
                        i3 = i5;
                    }
                }
                return linkedHashMap;
            case 6:
                int iIntValue = ((Integer) objArr[0]).intValue() * 2;
                return this.UU[(iIntValue & 1) + (iIntValue | 1)];
            case 7:
                String str3 = (String) objArr[0];
                int length3 = this.UU.length / 2;
                ArrayList arrayList2 = null;
                for (int i6 = 0; i6 < length3; i6 = (i6 & 1) + (i6 | 1)) {
                    if (str3.equalsIgnoreCase(this.UU[i6 * 2])) {
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList(2);
                        }
                        arrayList2.add((String) mnz(339906, Integer.valueOf(i6)));
                    }
                }
                return arrayList2 != null ? Collections.unmodifiableList(arrayList2) : Collections.emptyList();
            case 4856:
                StringBuilder sb = new StringBuilder();
                int length4 = this.UU.length / 2;
                for (int i7 = 0; i7 < length4; i7++) {
                    StringBuilder sbAppend = sb.append(this.UU[i7 * 2]);
                    int iUU = C0333iU.UU();
                    StringBuilder sbAppend2 = sbAppend.append(C0300eb.QU("aH", (short) (((~29095) & iUU) | ((~iUU) & 29095)))).append((String) mnz(123606, Integer.valueOf(i7)));
                    short sUU = (short) (ZK.UU() ^ 6458);
                    int iUU2 = ZK.UU();
                    short s = (short) ((iUU2 | 11099) & ((~iUU2) | (~11099)));
                    int[] iArr = new int["\r".length()];
                    Xr xr = new Xr("\r");
                    int i8 = 0;
                    while (xr.zm()) {
                        int iHm = xr.hm();
                        AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                        int iBj = abstractC0283bUUU.bj(iHm);
                        short s2 = sUU;
                        int i9 = i8;
                        while (i9 != 0) {
                            int i10 = s2 ^ i9;
                            i9 = (s2 & i9) << 1;
                            s2 = i10 == true ? 1 : 0;
                        }
                        iArr[i8] = abstractC0283bUUU.kj((s2 + iBj) - s);
                        i8++;
                    }
                    sbAppend2.append(new String(iArr, 0, i8));
                }
                return sb.toString();
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v31, types: [int] */
    public static Object xBz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 11:
                String[] strArr = (String[]) objArr[0];
                if (strArr == null || strArr.length % 2 != 0) {
                    throw new IllegalArgumentException(C0317gZ.KU("@ri]ZjZX\u0013S]dT`[M_SWO\u0007NJEGGS\u007fM?JANy:F;uK5?G6C", (short) (Bf.UU() ^ (-26775))));
                }
                String[] strArr2 = (String[]) strArr.clone();
                int i2 = 0;
                while (i2 < strArr2.length) {
                    String str = strArr2[i2];
                    if (str == null) {
                        int iUU = KK.UU();
                        short s = (short) (((~(-30260)) & iUU) | ((~iUU) & (-30260)));
                        int iUU2 = KK.UU();
                        short s2 = (short) ((iUU2 | (-25363)) & ((~iUU2) | (~(-25363))));
                        int[] iArr = new int["L\u001a\u0005\u0017\u000f\u000bzV\u0011\u001e\u001aIAt/`Z\u0004AW\u0006t".length()];
                        Xr xr = new Xr("L\u001a\u0005\u0017\u000f\u000bzV\u0011\u001e\u001aIAt/`Z\u0004AW\u0006t");
                        short s3 = 0;
                        while (xr.zm()) {
                            int iHm = xr.hm();
                            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                            iArr[s3] = abstractC0283bUUU.kj(((s3 * s2) ^ s) + abstractC0283bUUU.bj(iHm));
                            int i3 = 1;
                            while (i3 != 0) {
                                int i4 = s3 ^ i3;
                                i3 = (s3 & i3) << 1;
                                s3 = i4 == true ? 1 : 0;
                            }
                        }
                        throw new IllegalArgumentException(new String(iArr, 0, s3));
                    }
                    strArr2[i2] = str.trim();
                    int i5 = 1;
                    while (i5 != 0) {
                        int i6 = i2 ^ i5;
                        i5 = (i2 & i5) << 1;
                        i2 = i6;
                    }
                }
                for (int i7 = 0; i7 < strArr2.length; i7 += 2) {
                    String str2 = strArr2[i7];
                    int i8 = 1;
                    int i9 = i7;
                    while (i8 != 0) {
                        int i10 = i9 ^ i8;
                        i8 = (i9 & i8) << 1;
                        i9 = i10;
                    }
                    String str3 = strArr2[i9];
                    if (str2.length() == 0 || str2.indexOf(0) != -1 || str3.indexOf(0) != -1) {
                        int iUU3 = Bf.UU();
                        short s4 = (short) ((iUU3 | (-433)) & ((~iUU3) | (~(-433))));
                        int[] iArr2 = new int["\u001f\u0010\u0019Hi\u0001fXy9z]\u000f|\u0004#r8f".length()];
                        Xr xr2 = new Xr("\u001f\u0010\u0019Hi\u0001fXy9z]\u000f|\u0004#r8f");
                        short s5 = 0;
                        while (xr2.zm()) {
                            int iHm2 = xr2.hm();
                            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                            iArr2[s5] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - (C0495yd.UU[s5 % C0495yd.UU.length] ^ (s4 + s5)));
                            s5 = (s5 & 1) + (s5 | 1);
                        }
                        StringBuilder sbAppend = new StringBuilder(new String(iArr2, 0, s5)).append(str2);
                        int iUU4 = Xe.UU();
                        throw new IllegalArgumentException(sbAppend.append(ServiceConnectionC0361kT.gU("\\A", (short) ((iUU4 | (-28666)) & ((~iUU4) | (~(-28666)))))).append(str3).toString());
                    }
                }
                return new ZP(strArr2);
            default:
                return null;
        }
    }

    public List<String> UJ(String str) {
        return (List) XBz(412007, str);
    }

    public Set<String> ZJ() {
        return (Set) XBz(92703, new Object[0]);
    }

    public Map<String, List<String>> eJ() {
        return (Map) XBz(175105, new Object[0]);
    }

    public Object mnz(int i, Object... objArr) {
        return XBz(i, objArr);
    }

    public String toString() {
        return (String) XBz(458056, new Object[0]);
    }
}
