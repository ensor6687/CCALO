package qe;

import java.nio.charset.Charset;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: qe.qP, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0409qP {
    private static final String KU;
    private static final String PU;
    public static final Pattern VU;
    public static final Pattern vU;
    public final String UU;
    public final String bU;
    public final String gU;
    public final String kU;

    static {
        short sUU = (short) (C0333iU.UU() ^ 31668);
        int[] iArr = new int["\u001a\u0006<%Hb(#\u001a\t\u0019h\u0012\u0014+\b<]\u0016l1\u001bojgbC\bF\u0004[".length()];
        Xr xr = new Xr("\u001a\u0006<%Hb(#\u001a\t\u0019h\u0012\u0014+\b<]\u0016l1\u001bojgbC\bF\u0004[");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s = C0495yd.UU[i % C0495yd.UU.length];
            short s2 = sUU;
            int i2 = i;
            while (i2 != 0) {
                int i3 = s2 ^ i2;
                i2 = (s2 & i2) << 1;
                s2 = i3 == true ? 1 : 0;
            }
            iArr[i] = abstractC0283bUUU.kj(iBj - ((s | s2) & ((~s) | (~s2))));
            int i4 = 1;
            while (i4 != 0) {
                int i5 = i ^ i4;
                i4 = (i & i4) << 1;
                i = i5;
            }
        }
        PU = new String(iArr, 0, i);
        int iUU = C0478xe.UU();
        short s3 = (short) ((iUU | (-8167)) & ((~iUU) | (~(-8167))));
        int[] iArr2 = new int["6;mo2l86.".length()];
        Xr xr2 = new Xr("6;mo2l86.");
        int i6 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            int i7 = s3 + i6;
            while (iBj2 != 0) {
                int i8 = i7 ^ iBj2;
                iBj2 = (i7 & iBj2) << 1;
                i7 = i8;
            }
            iArr2[i6] = abstractC0283bUUU2.kj(i7);
            i6++;
        }
        KU = new String(iArr2, 0, i6);
        int iUU2 = KK.UU();
        short s4 = (short) (((~(-6825)) & iUU2) | ((~iUU2) & (-6825)));
        int[] iArr3 = new int["\u000b=B\rY\u001f\n6\u000b\u0007\u0012\u0005wxxxxxzz|,,,FFFF$pmrj\u001d\"l9~i\u0016jfqdWXXXXXZZ\\\f\f\f&&&&\u0004PM".length()];
        Xr xr3 = new Xr("\u000b=B\rY\u001f\n6\u000b\u0007\u0012\u0005wxxxxxzz|,,,FFFF$pmrj\u001d\"l9~i\u0016jfqdWXXXXXZZ\\\f\f\f&&&&\u0004PM");
        int i9 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj3 = abstractC0283bUUU3.bj(iHm3);
            int i10 = s4 + s4;
            int i11 = i9;
            while (i11 != 0) {
                int i12 = i10 ^ i11;
                i11 = (i10 & i11) << 1;
                i10 = i12;
            }
            iArr3[i9] = abstractC0283bUUU3.kj((i10 & iBj3) + (i10 | iBj3));
            i9 = (i9 & 1) + (i9 | 1);
        }
        VU = Pattern.compile(new String(iArr3, 0, i9));
        int iUU3 = qd.UU();
        vU = Pattern.compile(C0300eb.QU("\u00179Q\t\u007f\u0018\u0014\u0003?F\u0013a!\u000e<\u0013x\u0006zojlnpz~\u0001\u0005.02N8:<\u001cbavb\u0003~m\"!m<\u0004X\u0007][`UJMWY[]Y[_\u0011{}\u001a\u001c\u0016\u0018wFM\"HO{\u007fD\u000166081H", (short) ((iUU3 | (-3146)) & ((~iUU3) | (~(-3146))))));
    }

    private C0409qP(String str, String str2, String str3, String str4) {
        this.bU = str;
        this.gU = str2;
        this.kU = str3;
        this.UU = str4;
    }

    private Object IVz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                String str = this.UU;
                if (str != null) {
                    return Charset.forName(str);
                }
                return null;
            case 2:
                return this.gU;
            case 1223:
                Object obj = objArr[0];
                return Boolean.valueOf((obj instanceof C0409qP) && ((C0409qP) obj).bU.equals(this.bU));
            case 2536:
                return Integer.valueOf(this.bU.hashCode());
            case 4856:
                return this.bU;
            default:
                return null;
        }
    }

    public static Object gVz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 5:
                String str = (String) objArr[0];
                Matcher matcher = VU.matcher(str);
                if (!matcher.lookingAt()) {
                    return null;
                }
                String lowerCase = matcher.group(1).toLowerCase(Locale.US);
                String lowerCase2 = matcher.group(2).toLowerCase(Locale.US);
                Matcher matcher2 = vU.matcher(str);
                String str2 = null;
                for (int iEnd = matcher.end(); iEnd < str.length(); iEnd = matcher2.end()) {
                    matcher2.region(iEnd, str.length());
                    if (!matcher2.lookingAt()) {
                        return null;
                    }
                    String strGroup = matcher2.group(1);
                    if (strGroup != null) {
                        short sUU = (short) (Bf.UU() ^ (-32657));
                        int iUU = Bf.UU();
                        if (strGroup.equalsIgnoreCase(C0290cX.uU("FJBRRCQ", sUU, (short) (((~(-28437)) & iUU) | ((~iUU) & (-28437)))))) {
                            String strGroup2 = matcher2.group(2) != null ? matcher2.group(2) : matcher2.group(3);
                            if (str2 != null && !strGroup2.equalsIgnoreCase(str2)) {
                                int iUU2 = KK.UU();
                                short s = (short) ((iUU2 | (-2465)) & ((~iUU2) | (~(-2465))));
                                int[] iArr = new int["o\u0019\u0011\u001a\u0010\u0018\u0015\u000fJ\u0010\u0016\u0014\u0015\u0015#\u0017!(T\u0019\u001f\u0019+- 00w^".length()];
                                Xr xr = new Xr("o\u0019\u0011\u001a\u0010\u0018\u0015\u000fJ\u0010\u0016\u0014\u0015\u0015#\u0017!(T\u0019\u001f\u0019+- 00w^");
                                int i2 = 0;
                                while (xr.zm()) {
                                    int iHm = xr.hm();
                                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                                    int iBj = abstractC0283bUUU.bj(iHm);
                                    int i3 = (s & s) + (s | s) + s;
                                    int i4 = i2;
                                    while (i4 != 0) {
                                        int i5 = i3 ^ i4;
                                        i4 = (i3 & i4) << 1;
                                        i3 = i5;
                                    }
                                    iArr[i2] = abstractC0283bUUU.kj(iBj - i3);
                                    i2 = (i2 & 1) + (i2 | 1);
                                }
                                throw new IllegalArgumentException(new String(iArr, 0, i2) + str);
                            }
                            str2 = strGroup2;
                        } else {
                            continue;
                        }
                    }
                }
                return new C0409qP(str, lowerCase, lowerCase2, str2);
            default:
                return null;
        }
    }

    public boolean equals(Object obj) {
        return ((Boolean) IVz(413223, obj)).booleanValue();
    }

    public int hashCode() {
        return ((Integer) IVz(393936, new Object[0])).intValue();
    }

    public Object mnz(int i, Object... objArr) {
        return IVz(i, objArr);
    }

    public String toString() {
        return (String) IVz(504406, new Object[0]);
    }
}
