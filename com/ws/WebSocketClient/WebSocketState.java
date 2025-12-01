package com.ws.WebSocketClient;

import qe.AbstractC0283bU;
import qe.C0478xe;
import qe.C0495yd;
import qe.GZ;
import qe.KK;
import qe.ServiceConnectionC0361kT;
import qe.Xe;
import qe.Xr;
import qe.qd;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class WebSocketState {
    public static final /* synthetic */ WebSocketState[] $VALUES;
    public static final WebSocketState CLOSED;
    public static final WebSocketState CLOSING;
    public static final WebSocketState CONNECTING;
    public static final WebSocketState CREATED;
    public static final WebSocketState OPEN;

    private static /* synthetic */ WebSocketState[] $values() {
        return (WebSocketState[]) Ycz(499551, new Object[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v60, types: [int] */
    static {
        short sUU = (short) (KK.UU() ^ (-23331));
        int[] iArr = new int[">r\u001a<\u001aW ".length()];
        Xr xr = new Xr(">r\u001a<\u001aW ");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s = C0495yd.UU[i % C0495yd.UU.length];
            int i2 = sUU + sUU;
            int i3 = (i2 & i) + (i2 | i);
            iArr[i] = abstractC0283bUUU.kj(((s | i3) & ((~s) | (~i3))) + iBj);
            i = (i & 1) + (i | 1);
        }
        CREATED = new WebSocketState(new String(iArr, 0, i), 0);
        int iUU = GZ.UU();
        short s2 = (short) (((~14908) & iUU) | ((~iUU) & 14908));
        short sUU2 = (short) (GZ.UU() ^ 16213);
        int[] iArr2 = new int["\\ Y\u0010T\u0001bHx\u0017".length()];
        Xr xr2 = new Xr("\\ Y\u0010T\u0001bHx\u0017");
        short s3 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            short s4 = C0495yd.UU[s3 % C0495yd.UU.length];
            int i4 = (s3 * sUU2) + s2;
            iArr2[s3] = abstractC0283bUUU2.kj(iBj2 - (((~i4) & s4) | ((~s4) & i4)));
            s3 = (s3 & 1) + (s3 | 1);
        }
        CONNECTING = new WebSocketState(new String(iArr2, 0, s3), 1);
        int iUU2 = KK.UU();
        short s5 = (short) (((~(-16656)) & iUU2) | ((~iUU2) & (-16656)));
        int[] iArr3 = new int["!#\u0019#".length()];
        Xr xr3 = new Xr("!#\u0019#");
        int i5 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj3 = abstractC0283bUUU3.bj(iHm3);
            short s6 = s5;
            int i6 = i5;
            while (i6 != 0) {
                int i7 = s6 ^ i6;
                i6 = (s6 & i6) << 1;
                s6 = i7 == true ? 1 : 0;
            }
            iArr3[i5] = abstractC0283bUUU3.kj(iBj3 - s6);
            i5 = (i5 & 1) + (i5 | 1);
        }
        OPEN = new WebSocketState(new String(iArr3, 0, i5), 2);
        int iUU3 = qd.UU();
        short s7 = (short) (((~(-16924)) & iUU3) | ((~iUU3) & (-16924)));
        int iUU4 = qd.UU();
        CLOSING = new WebSocketState(ServiceConnectionC0361kT.XU("2<@E<B<", s7, (short) (((~(-22783)) & iUU4) | ((~iUU4) & (-22783)))), 3);
        short sUU3 = (short) (C0478xe.UU() ^ (-12155));
        short sUU4 = (short) (C0478xe.UU() ^ (-29787));
        int[] iArr4 = new int["\u0014tllmj".length()];
        Xr xr4 = new Xr("\u0014tllmj");
        short s8 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            int iBj4 = abstractC0283bUUU4.bj(iHm4);
            int i8 = s8 * sUU4;
            int i9 = ((~sUU3) & i8) | ((~i8) & sUU3);
            while (iBj4 != 0) {
                int i10 = i9 ^ iBj4;
                iBj4 = (i9 & iBj4) << 1;
                i9 = i10;
            }
            iArr4[s8] = abstractC0283bUUU4.kj(i9);
            int i11 = 1;
            while (i11 != 0) {
                int i12 = s8 ^ i11;
                i11 = (s8 & i11) << 1;
                s8 = i12 == true ? 1 : 0;
            }
        }
        CLOSED = new WebSocketState(new String(iArr4, 0, s8), 4);
        $VALUES = $values();
    }

    private WebSocketState(String str, int i) {
    }

    public static Object Ycz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                return new WebSocketState[]{CREATED, CONNECTING, OPEN, CLOSING, CLOSED};
            case 2:
            case 3:
            default:
                return null;
            case 4:
                return (WebSocketState) Enum.valueOf(WebSocketState.class, (String) objArr[0]);
            case 5:
                return (WebSocketState[]) $VALUES.clone();
        }
    }

    public static WebSocketState valueOf(String str) {
        return (WebSocketState) Ycz(185404, str);
    }

    public static WebSocketState[] values() {
        return (WebSocketState[]) Ycz(339905, new Object[0]);
    }
}
