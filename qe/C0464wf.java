package qe;

import java.lang.reflect.Member;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Map;

/* renamed from: qe.wf, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class C0464wf implements Enumeration {
    public ArrayList<String> UU;
    public Iterator<String> bU;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v25, types: [int] */
    public C0464wf() throws IllegalStateException, NoSuchFieldException, ClassNotFoundException, IllegalArgumentException {
        int i = (1426423309 | 1724111675) & ((~1426423309) | (~1724111675));
        int i2 = (i | (-868650055)) & ((~i) | (~(-868650055)));
        int i3 = (2006853539 | 493706764) & ((~2006853539) | (~493706764));
        int i4 = ((~(-1794317311)) & i3) | ((~i3) & (-1794317311));
        short sUU = (short) (Bf.UU() ^ i2);
        int iUU = Bf.UU();
        short s = (short) (((~i4) & iUU) | ((~iUU) & i4));
        int[] iArr = new int["3u;m\u0018Wn4\u0019%F(`Y\u0002|\u0013c)&\u0004'xNH]\u0012^[\u0014&\f)]\b".length()];
        Xr xr = new Xr("3u;m\u0018Wn4\u0019%F(`Y\u0002|\u0013c)&\u0004'xNH]\u0012^[\u0014&\f)]\b");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s3 = C0495yd.UU[s2 % C0495yd.UU.length];
            short s4 = sUU;
            int i5 = sUU;
            while (i5 != 0) {
                int i6 = s4 ^ i5;
                i5 = (s4 & i5) << 1;
                s4 = i6 == true ? 1 : 0;
            }
            int i7 = s2 * s;
            while (i7 != 0) {
                int i8 = s4 ^ i7;
                i7 = (s4 & i7) << 1;
                s4 = i8 == true ? 1 : 0;
            }
            int i9 = (s3 | s4) & ((~s3) | (~s4));
            iArr[s2] = abstractC0283bUUU.kj((i9 & iBj) + (i9 | iBj));
            s2 = (s2 & 1) + (s2 | 1);
        }
        JgU(new String(iArr, 0, s2));
    }

    public C0464wf(String str) throws IllegalStateException, NoSuchFieldException, ClassNotFoundException, IllegalArgumentException {
        JgU(str);
    }

    public static int UU() {
        byte[] bArrVU = YT.VU();
        int iUU = oa.UU(bArrVU[(732946341 ^ 1309004051) ^ 1705643556]) << 8;
        int iUU2 = oa.UU(bArrVU[(((~250309575) & 18951456) | ((~18951456) & 250309575)) ^ 264914547]);
        while (iUU2 != 0) {
            int i = iUU ^ iUU2;
            iUU2 = (iUU & iUU2) << 1;
            iUU = i;
        }
        return iUU;
    }

    public static void vU(YT yt, int[] iArr, YT yt2, C0248Px c0248Px, C0248Px c0248Px2) {
        while (true) {
            int iJl = c0248Px.jl(yt, iArr);
            if (iJl == 256) {
                return;
            }
            if (iJl < 0 || iJl > 255) {
                Xs.PGz(87552, Integer.valueOf(((Integer) LH.fpz(128753, yt, iArr, Integer.valueOf(iJl))).intValue()), Integer.valueOf(((Integer) YT.oGz(159665, yt, iArr, c0248Px2)).intValue()), yt2);
            } else {
                yt2.mnz(247203, Integer.valueOf(iJl));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v36, types: [int] */
    /* JADX WARN: Type inference failed for: r1v22, types: [java.lang.Object, java.lang.reflect.Field] */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    public void JgU(String str) throws IllegalStateException, NoSuchFieldException, ClassNotFoundException, IllegalArgumentException {
        ?? declaredField;
        this.UU = new ArrayList<>();
        try {
            Class<?> cls = Class.forName(str);
            short sUU = (short) (C0478xe.UU() ^ ((661476539 | (-661476110)) & ((~661476539) | (~(-661476110)))));
            int[] iArr = new int["?\u00159:3.*\u0014)9*2$\u0004\u001f+H?;>CL".length()];
            Xr xr = new Xr("?\u00159:3.*\u0014)9*2$\u0004\u001f+H?;>CL");
            int i = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                iArr[i] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (sUU ^ i));
                i++;
            }
            try {
                declaredField = cls.getDeclaredField(new String(iArr, 0, i));
            } catch (NoSuchFieldException e) {
                int i2 = ((~577036882) & 2083572714) | ((~2083572714) & 577036882);
                int i3 = (i2 | (-1582589796)) & ((~i2) | (~(-1582589796)));
                int i4 = (1238922342 | (-1238911540)) & ((~1238922342) | (~(-1238911540)));
                int iUU = Bf.UU();
                short s = (short) ((iUU | i3) & ((~iUU) | (~i3)));
                int iUU2 = Bf.UU();
                short s2 = (short) ((iUU2 | i4) & ((~iUU2) | (~i4)));
                int[] iArr2 = new int["-`L$q@%9\u001c\f\u00033eO\u0007V`;hP\u001c".length()];
                Xr xr2 = new Xr("-`L$q@%9\u001c\f\u00033eO\u0007V`;hP\u001c");
                short s3 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    iArr2[s3] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - ((s3 * s2) ^ s));
                    s3 = (s3 & 1) + (s3 | 1);
                }
                try {
                    declaredField = cls.getDeclaredField(new String(iArr2, 0, s3));
                } catch (NoSuchFieldException e2) {
                    throw new IllegalArgumentException();
                }
            }
            declaredField.setAccessible(true);
            Iterator it2 = ((Map) declaredField.get(declaredField)).keySet().iterator();
            while (it2.hasNext()) {
                this.UU.add(((Member) it2.next()).getDeclaringClass().getCanonicalName());
            }
        } catch (ClassNotFoundException e3) {
        } catch (Exception e4) {
            throw new IllegalStateException(e4.getMessage());
        }
        this.bU = this.UU.iterator();
    }

    @Override // java.util.Enumeration
    public boolean hasMoreElements() {
        return this.bU.hasNext();
    }

    @Override // java.util.Enumeration
    /* renamed from: ngU, reason: merged with bridge method [inline-methods] */
    public String nextElement() {
        return this.bU.next();
    }
}
