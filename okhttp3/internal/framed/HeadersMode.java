package okhttp3.internal.framed;

import qe.AbstractC0283bU;
import qe.C0290cX;
import qe.C0300eb;
import qe.C0317gZ;
import qe.C0478xe;
import qe.Xe;
import qe.Xr;
import qe.ZK;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class HeadersMode {
    public static final /* synthetic */ HeadersMode[] $VALUES;
    public static final HeadersMode HTTP_20_HEADERS;
    public static final HeadersMode SPDY_HEADERS;
    public static final HeadersMode SPDY_REPLY;
    public static final HeadersMode SPDY_SYN_STREAM;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v28, types: [int] */
    static {
        int iUU = ZK.UU();
        HeadersMode headersMode = new HeadersMode(C0317gZ.KU("PL?SXKPDTGGD61<", (short) ((iUU | 31668) & ((~iUU) | (~31668)))), 0);
        SPDY_SYN_STREAM = headersMode;
        int iUU2 = C0478xe.UU();
        HeadersMode headersMode2 = new HeadersMode(C0300eb.QU("nl]s~rbno}", (short) (((~(-21110)) & iUU2) | ((~iUU2) & (-21110)))), 1);
        SPDY_REPLY = headersMode2;
        short sUU = (short) (Xe.UU() ^ (-3102));
        int iUU3 = Xe.UU();
        HeadersMode headersMode3 = new HeadersMode(C0290cX.uU("\u001b\u0017\n\u001e#\u000b\u0007\u0002\u0004\u0004\u0010\u0010", sUU, (short) (((~(-4056)) & iUU3) | ((~iUU3) & (-4056)))), 2);
        SPDY_HEADERS = headersMode3;
        int iUU4 = Xe.UU();
        short s = (short) ((iUU4 | (-10256)) & ((~iUU4) | (~(-10256))));
        int[] iArr = new int["o|}z\u000b^]\u000ewurvx\u0007\t".length()];
        Xr xr = new Xr("o|}z\u000b^]\u000ewurvx\u0007\t");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s3 = s;
            int i = s;
            while (i != 0) {
                int i2 = s3 ^ i;
                i = (s3 & i) << 1;
                s3 = i2 == true ? 1 : 0;
            }
            int i3 = s;
            while (i3 != 0) {
                int i4 = s3 ^ i3;
                i3 = (s3 & i3) << 1;
                s3 = i4 == true ? 1 : 0;
            }
            iArr[s2] = abstractC0283bUUU.kj(iBj - ((s3 & s2) + (s3 | s2)));
            s2 = (s2 & 1) + (s2 | 1);
        }
        HeadersMode headersMode4 = new HeadersMode(new String(iArr, 0, s2), 3);
        HTTP_20_HEADERS = headersMode4;
        $VALUES = new HeadersMode[]{headersMode, headersMode2, headersMode3, headersMode4};
    }

    private HeadersMode(String str, int i) {
    }

    private Object rhz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                return Boolean.valueOf(this == SPDY_HEADERS);
            case 2:
                return Boolean.valueOf(this == SPDY_REPLY);
            case 3:
                return Boolean.valueOf(this == SPDY_REPLY || this == SPDY_HEADERS);
            case 4:
                return Boolean.valueOf(this == SPDY_SYN_STREAM);
            default:
                return null;
        }
    }

    public static Object uhz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 7:
                return (HeadersMode) Enum.valueOf(HeadersMode.class, (String) objArr[0]);
            case 8:
                return (HeadersMode[]) $VALUES.clone();
            default:
                return null;
        }
    }

    public static HeadersMode valueOf(String str) {
        return (HeadersMode) uhz(118457, str);
    }

    public static HeadersMode[] values() {
        return (HeadersMode[]) uhz(417158, new Object[0]);
    }

    public boolean failIfHeadersAbsent() {
        return ((Boolean) rhz(329601, new Object[0])).booleanValue();
    }

    public boolean failIfHeadersPresent() {
        return ((Boolean) rhz(139052, new Object[0])).booleanValue();
    }

    public boolean failIfStreamAbsent() {
        return ((Boolean) rhz(473803, new Object[0])).booleanValue();
    }

    public boolean failIfStreamPresent() {
        return ((Boolean) rhz(432604, new Object[0])).booleanValue();
    }

    public Object mnz(int i, Object... objArr) {
        return rhz(i, objArr);
    }
}
