package qe;

import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* renamed from: qe.Kx, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class C0235Kx {
    public static final String[] BU;
    public static final String[] XU;
    public static final String[] uU;
    private static final String xU;
    public Set<String> KU;
    private boolean PU;
    public final URI QU;
    public String UU;
    public final String VU;
    public String bU;
    public List<String[]> gU;
    public List<C0389nx> kU;
    public final String vU;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v41, types: [int] */
    static {
        int iUU = C0478xe.UU();
        short s = (short) ((iUU | (-20180)) & ((~iUU) | (~(-20180))));
        int[] iArr = new int["pn".length()];
        Xr xr = new Xr("pn");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i2 = ((~i) & s) | ((~s) & i);
            while (iBj != 0) {
                int i3 = i2 ^ iBj;
                iBj = (i2 & iBj) << 1;
                i2 = i3;
            }
            iArr[i] = abstractC0283bUUU.kj(i2);
            i = (i & 1) + (i | 1);
        }
        xU = new String(iArr, 0, i);
        String[] strArr = new String[2];
        strArr[0] = C0290cX.uU(".YWVLIYMRP", (short) (C0478xe.UU() ^ (-29150)), (short) (C0478xe.UU() ^ (-27002)));
        int iUU2 = C0478xe.UU();
        short s2 = (short) (((~(-31161)) & iUU2) | ((~iUU2) & (-31161)));
        int[] iArr2 = new int["\u001d91=-13".length()];
        Xr xr2 = new Xr("\u001d91=-13");
        int i4 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            short s3 = s2;
            int i5 = s2;
            while (i5 != 0) {
                int i6 = s3 ^ i5;
                i5 = (s3 & i5) << 1;
                s3 = i6 == true ? 1 : 0;
            }
            iArr2[i4] = abstractC0283bUUU2.kj(iBj2 - ((s3 + s2) + i4));
            i4++;
        }
        String str = new String(iArr2, 0, i4);
        strArr[1] = str;
        XU = strArr;
        String[] strArr2 = new String[2];
        strArr2[0] = str;
        int iUU3 = C0333iU.UU();
        short s4 = (short) (((~3966) & iUU3) | ((~iUU3) & 3966));
        short sUU = (short) (C0333iU.UU() ^ 4196);
        int[] iArr3 = new int["\u001c\t\u0005\u0015\u0010\u0003\n\u0003\u0011".length()];
        Xr xr3 = new Xr("\u001c\t\u0005\u0015\u0010\u0003\n\u0003\u0011");
        short s5 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj3 = s4 + s5 + abstractC0283bUUU3.bj(iHm3);
            int i7 = sUU;
            while (i7 != 0) {
                int i8 = iBj3 ^ i7;
                i7 = (iBj3 & i7) << 1;
                iBj3 = i8;
            }
            iArr3[s5] = abstractC0283bUUU3.kj(iBj3);
            int i9 = 1;
            while (i9 != 0) {
                int i10 = s5 ^ i9;
                i9 = (s5 & i9) << 1;
                s5 = i10 == true ? 1 : 0;
            }
        }
        strArr2[1] = new String(iArr3, 0, s5);
        uU = strArr2;
        String[] strArr3 = new String[2];
        int iUU4 = qd.UU();
        short s6 = (short) ((iUU4 | (-31613)) & ((~iUU4) | (~(-31613))));
        int[] iArr4 = new int["@SR\u001dHWUGdYb]m'Qaoqhoo".length()];
        Xr xr4 = new Xr("@SR\u001dHWUGdYb]m'Qaoqhoo");
        short s7 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            int iBj4 = abstractC0283bUUU4.bj(iHm4);
            short s8 = s6;
            int i11 = s6;
            while (i11 != 0) {
                int i12 = s8 ^ i11;
                i11 = (s8 & i11) << 1;
                s8 = i12 == true ? 1 : 0;
            }
            iArr4[s7] = abstractC0283bUUU4.kj(iBj4 - (s8 + s7));
            s7 = (s7 & 1) + (s7 | 1);
        }
        strArr3[0] = new String(iArr4, 0, s7);
        int iUU5 = qd.UU();
        short s9 = (short) (((~(-10842)) & iUU5) | ((~iUU5) & (-10842)));
        int iUU6 = qd.UU();
        strArr3[1] = XW.jU("Q\u0018", s9, (short) (((~(-11466)) & iUU6) | ((~iUU6) & (-11466))));
        BU = strArr3;
    }

    public C0235Kx(C0235Kx c0235Kx) {
        this.PU = c0235Kx.PU;
        this.bU = c0235Kx.bU;
        this.vU = c0235Kx.vU;
        this.VU = c0235Kx.VU;
        this.QU = c0235Kx.QU;
        this.UU = c0235Kx.UU;
        this.KU = gU(c0235Kx.KU);
        this.kU = bU(c0235Kx.kU);
        this.gU = kU(c0235Kx.gU);
    }

    public C0235Kx(boolean z, String str, String str2, String str3) {
        String strQU;
        this.PU = z;
        this.bU = str;
        this.vU = str2;
        this.VU = str3;
        if (z) {
            int iUU = C0333iU.UU();
            short s = (short) (((~28996) & iUU) | ((~iUU) & 28996));
            int[] iArr = new int[".+,".length()];
            Xr xr = new Xr(".+,");
            int i = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                iArr[i] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (s ^ i));
                i++;
            }
            strQU = new String(iArr, 0, i);
        } else {
            int iUU2 = Bf.UU();
            short s2 = (short) (((~(-21023)) & iUU2) | ((~iUU2) & (-21023)));
            int iUU3 = Bf.UU();
            strQU = LK.qU("\u0016\b", s2, (short) ((iUU3 | (-25261)) & ((~iUU3) | (~(-25261)))));
        }
        Object[] objArr = {strQU, str2, str3};
        int iUU4 = ZK.UU();
        short s3 = (short) (((~21542) & iUU4) | ((~iUU4) & 21542));
        int iUU5 = ZK.UU();
        short s4 = (short) ((iUU5 | 32110) & ((~iUU5) | (~32110)));
        int[] iArr2 = new int["\u001bj2() o\"q".length()];
        Xr xr2 = new Xr("\u001bj2() o\"q");
        short s5 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            iArr2[s5] = abstractC0283bUUU2.kj((abstractC0283bUUU2.bj(iHm2) - ((s3 & s5) + (s3 | s5))) - s4);
            int i2 = 1;
            while (i2 != 0) {
                int i3 = s5 ^ i2;
                i2 = (s5 & i2) << 1;
                s5 = i3 == true ? 1 : 0;
            }
        }
        this.QU = URI.create(String.format(new String(iArr2, 0, s5), objArr));
    }

    private Object Spz(int i, Object... objArr) {
        boolean zContains;
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                C0389nx c0389nx = (C0389nx) objArr[0];
                if (c0389nx == null) {
                    return null;
                }
                synchronized (this) {
                    if (this.kU == null) {
                        this.kU = new ArrayList();
                    }
                    this.kU.add(c0389nx);
                }
                return null;
            case 2:
                String str = (String) objArr[0];
                String str2 = (String) objArr[1];
                if (str == null || str.length() == 0) {
                    return null;
                }
                if (str2 == null) {
                    str2 = "";
                }
                synchronized (this) {
                    if (this.gU == null) {
                        this.gU = new ArrayList();
                    }
                    this.gU.add(new String[]{str, str2});
                }
                return null;
            case 3:
                C0389nx c0389nx2 = (C0389nx) objArr[0];
                boolean zContains2 = false;
                if (c0389nx2 != null) {
                    synchronized (this) {
                        List<C0389nx> list = this.kU;
                        if (list != null) {
                            zContains2 = list.contains(c0389nx2);
                        }
                    }
                }
                return Boolean.valueOf(zContains2);
            case 4:
                String str3 = (String) objArr[0];
                boolean z = false;
                if (str3 != null) {
                    synchronized (this) {
                        List<C0389nx> list2 = this.kU;
                        if (list2 != null) {
                            Iterator<C0389nx> it2 = list2.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (it2.next().UU.equals(str3)) {
                                        z = true;
                                    }
                                }
                            }
                        }
                    }
                }
                return Boolean.valueOf(z);
            case 5:
                String str4 = (String) objArr[0];
                synchronized (this) {
                    Set<String> set = this.KU;
                    zContains = set == null ? false : set.contains(str4);
                }
                return Boolean.valueOf(zContains);
            case 6:
                C0389nx c0389nx3 = (C0389nx) objArr[0];
                if (c0389nx3 == null) {
                    return null;
                }
                synchronized (this) {
                    List<C0389nx> list3 = this.kU;
                    if (list3 == null) {
                        return null;
                    }
                    list3.remove(c0389nx3);
                    if (this.kU.size() == 0) {
                        this.kU = null;
                    }
                    return null;
                }
            case 7:
                String str5 = (String) objArr[0];
                if (str5 == null) {
                    return null;
                }
                synchronized (this) {
                    if (this.kU == null) {
                        return null;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (C0389nx c0389nx4 : this.kU) {
                        if (c0389nx4.UU.equals(str5)) {
                            arrayList.add(c0389nx4);
                        }
                    }
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        this.kU.remove((C0389nx) it3.next());
                    }
                    if (this.kU.size() == 0) {
                        this.kU = null;
                    }
                    return null;
                }
            case 8:
                String str6 = (String) objArr[0];
                if (str6 == null || str6.length() == 0) {
                    return null;
                }
                synchronized (this) {
                    if (this.gU == null) {
                        return null;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (String[] strArr : this.gU) {
                        if (strArr[0].equals(str6)) {
                            arrayList2.add(strArr);
                        }
                    }
                    Iterator it4 = arrayList2.iterator();
                    while (it4.hasNext()) {
                        this.gU.remove((String[]) it4.next());
                    }
                    if (this.gU.size() == 0) {
                        this.gU = null;
                    }
                    return null;
                }
            case 9:
                String str7 = (String) objArr[0];
                if (str7 == null) {
                    return null;
                }
                synchronized (this) {
                    Set<String> set2 = this.KU;
                    if (set2 == null) {
                        return null;
                    }
                    set2.remove(str7);
                    if (this.KU.size() == 0) {
                        this.KU = null;
                    }
                    return null;
                }
            case 10:
                String str8 = (String) objArr[0];
                synchronized (this) {
                    this.bU = str8;
                }
                return null;
            default:
                return null;
        }
    }

    private static List<C0389nx> bU(List<C0389nx> list) {
        return (List) ypz(30914, list);
    }

    private static Set<String> gU(Set<String> set) {
        return (Set) ypz(484116, set);
    }

    private static List<String[]> kU(List<String[]> list) {
        return (List) ypz(375965, list);
    }

    public static Object ypz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 14:
                List list = (List) objArr[0];
                if (list == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList(list.size());
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList.add(new C0389nx((C0389nx) it2.next()));
                }
                return arrayList;
            case 15:
                List<String[]> list2 = (List) objArr[0];
                if (list2 == null) {
                    return null;
                }
                ArrayList arrayList2 = new ArrayList(list2.size());
                for (String[] strArr : list2) {
                    arrayList2.add(new String[]{strArr[0], strArr[1]});
                }
                return arrayList2;
            case 16:
                Set set = (Set) objArr[0];
                if (set == null) {
                    return null;
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet(set.size());
                linkedHashSet.addAll(set);
                return linkedHashSet;
            case 17:
                String str = (String) objArr[0];
                boolean z = false;
                if (str != null && str.length() != 0) {
                    int length = str.length();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            z = true;
                        } else {
                            char cCharAt = str.charAt(i2);
                            if (cCharAt >= '!' && '~' >= cCharAt && !((Boolean) XT.uGz(324455, Character.valueOf(cCharAt))).booleanValue()) {
                                i2++;
                            }
                        }
                    }
                }
                return Boolean.valueOf(z);
            default:
                return null;
        }
    }

    public Object mnz(int i, Object... objArr) {
        return Spz(i, objArr);
    }
}
