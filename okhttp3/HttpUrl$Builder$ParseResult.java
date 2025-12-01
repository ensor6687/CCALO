package okhttp3;

import qe.AbstractC0283bU;
import qe.Bf;
import qe.C0470xS;
import qe.C0495yd;
import qe.GZ;
import qe.KK;
import qe.Xe;
import qe.Xr;
import qe.qd;
import qe.uq;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class HttpUrl$Builder$ParseResult {
    public static final /* synthetic */ HttpUrl$Builder$ParseResult[] $VALUES;
    public static final HttpUrl$Builder$ParseResult INVALID_HOST;
    public static final HttpUrl$Builder$ParseResult INVALID_PORT;
    public static final HttpUrl$Builder$ParseResult MISSING_SCHEME;
    public static final HttpUrl$Builder$ParseResult SUCCESS;
    public static final HttpUrl$Builder$ParseResult UNSUPPORTED_SCHEME;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v44, types: [int] */
    static {
        int iUU = Xe.UU();
        short s = (short) (((~(-6909)) & iUU) | ((~iUU) & (-6909)));
        int[] iArr = new int["VYHIL[\\".length()];
        Xr xr = new Xr("VYHIL[\\");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i2 = s + s;
            int i3 = s;
            while (i3 != 0) {
                int i4 = i2 ^ i3;
                i3 = (i2 & i3) << 1;
                i2 = i4;
            }
            int i5 = i;
            while (i5 != 0) {
                int i6 = i2 ^ i5;
                i5 = (i2 & i5) << 1;
                i2 = i6;
            }
            iArr[i] = abstractC0283bUUU.kj(iBj - i2);
            i++;
        }
        HttpUrl$Builder$ParseResult httpUrl$Builder$ParseResult = new HttpUrl$Builder$ParseResult(new String(iArr, 0, i), 0);
        SUCCESS = httpUrl$Builder$ParseResult;
        int iUU2 = Bf.UU();
        short s2 = (short) (((~(-5154)) & iUU2) | ((~iUU2) & (-5154)));
        int iUU3 = Bf.UU();
        short s3 = (short) ((iUU3 | (-7539)) & ((~iUU3) | (~(-7539))));
        int[] iArr2 = new int["&!*)\u001e\"\u001a1$\u0013\u0017\u0013\u001a\u0011".length()];
        Xr xr2 = new Xr("&!*)\u001e\"\u001a1$\u0013\u0017\u0013\u001a\u0011");
        int i7 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            short s4 = s2;
            int i8 = i7;
            while (i8 != 0) {
                int i9 = s4 ^ i8;
                i8 = (s4 & i8) << 1;
                s4 = i9 == true ? 1 : 0;
            }
            while (iBj2 != 0) {
                int i10 = s4 ^ iBj2;
                iBj2 = (s4 & iBj2) << 1;
                s4 = i10 == true ? 1 : 0;
            }
            iArr2[i7] = abstractC0283bUUU2.kj(s4 + s3);
            i7 = (i7 & 1) + (i7 | 1);
        }
        HttpUrl$Builder$ParseResult httpUrl$Builder$ParseResult2 = new HttpUrl$Builder$ParseResult(new String(iArr2, 0, i7), 1);
        MISSING_SCHEME = httpUrl$Builder$ParseResult2;
        HttpUrl$Builder$ParseResult httpUrl$Builder$ParseResult3 = new HttpUrl$Builder$ParseResult(C0470xS.bU("-'-0,--14&&B7(.,5.", (short) (qd.UU() ^ (-16425))), 2);
        UNSUPPORTED_SCHEME = httpUrl$Builder$ParseResult3;
        int iUU4 = GZ.UU();
        short s5 = (short) (((~27570) & iUU4) | ((~iUU4) & 27570));
        short sUU = (short) (GZ.UU() ^ 6781);
        int[] iArr3 = new int["NkW\u0005_D\u000b*\f\u001frx".length()];
        Xr xr3 = new Xr("NkW\u0005_D\u000b*\f\u001frx");
        short s6 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj3 = abstractC0283bUUU3.bj(iHm3);
            short s7 = C0495yd.UU[s6 % C0495yd.UU.length];
            int i11 = (s5 & s5) + (s5 | s5);
            int i12 = s6 * sUU;
            while (i12 != 0) {
                int i13 = i11 ^ i12;
                i12 = (i11 & i12) << 1;
                i11 = i13;
            }
            int i14 = s7 ^ i11;
            iArr3[s6] = abstractC0283bUUU3.kj((i14 & iBj3) + (i14 | iBj3));
            s6 = (s6 & 1) + (s6 | 1);
        }
        HttpUrl$Builder$ParseResult httpUrl$Builder$ParseResult4 = new HttpUrl$Builder$ParseResult(new String(iArr3, 0, s6), 3);
        INVALID_PORT = httpUrl$Builder$ParseResult4;
        HttpUrl$Builder$ParseResult httpUrl$Builder$ParseResult5 = new HttpUrl$Builder$ParseResult(uq.vU("y\u007f\u0005p\u0001~v\u0013pxy{", (short) (KK.UU() ^ (-26414))), 4);
        INVALID_HOST = httpUrl$Builder$ParseResult5;
        $VALUES = new HttpUrl$Builder$ParseResult[]{httpUrl$Builder$ParseResult, httpUrl$Builder$ParseResult2, httpUrl$Builder$ParseResult3, httpUrl$Builder$ParseResult4, httpUrl$Builder$ParseResult5};
    }

    private HttpUrl$Builder$ParseResult(String str, int i) {
    }

    public static Object phz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 3:
                return (HttpUrl$Builder$ParseResult) Enum.valueOf(HttpUrl$Builder$ParseResult.class, (String) objArr[0]);
            case 4:
                return (HttpUrl$Builder$ParseResult[]) $VALUES.clone();
            default:
                return null;
        }
    }

    public static HttpUrl$Builder$ParseResult valueOf(String str) {
        return (HttpUrl$Builder$ParseResult) phz(448053, str);
    }

    public static HttpUrl$Builder$ParseResult[] values() {
        return (HttpUrl$Builder$ParseResult[]) phz(154504, new Object[0]);
    }
}
