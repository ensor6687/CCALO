package com.ws.WebSocketClient;

import qe.AbstractC0283bU;
import qe.Bf;
import qe.C0368kv;
import qe.GZ;
import qe.KK;
import qe.XW;
import qe.Xe;
import qe.Xr;
import qe.ZK;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class ThreadType {
    public static final /* synthetic */ ThreadType[] $VALUES;
    public static final ThreadType CONNECT_THREAD;
    public static final ThreadType FINISH_THREAD;
    public static final ThreadType READING_THREAD;
    public static final ThreadType WRITING_THREAD;

    private static /* synthetic */ ThreadType[] $values() {
        return (ThreadType[]) Ecz(242051, new Object[0]);
    }

    static {
        int iUU = GZ.UU();
        READING_THREAD = new ThreadType(XW.jU("oqf\u000bu\u001aTZE2\u0011cj\u0006", (short) ((iUU | 9949) & ((~iUU) | (~9949))), (short) (GZ.UU() ^ 21465)), 0);
        short sUU = (short) (KK.UU() ^ (-6346));
        int[] iArr = new int["A=1=/5+D6+2&\u001f#".length()];
        Xr xr = new Xr("A=1=/5+D6+2&\u001f#");
        short s = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (sUU ^ s));
            int i = 1;
            while (i != 0) {
                int i2 = s ^ i;
                i = (s & i) << 1;
                s = i2 == true ? 1 : 0;
            }
        }
        WRITING_THREAD = new ThreadType(new String(iArr, 0, s), 1);
        int iUU2 = ZK.UU();
        short s2 = (short) (((~28381) & iUU2) | ((~iUU2) & 28381));
        int iUU3 = ZK.UU();
        short s3 = (short) (((~6225) & iUU3) | ((~iUU3) & 6225));
        int[] iArr2 = new int["AJ&{OK1\u001aoY@)\u0002\u0003".length()];
        Xr xr2 = new Xr("AJ&{OK1\u001aoY@)\u0002\u0003");
        short s4 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj = abstractC0283bUUU2.bj(iHm2);
            int i3 = s4 * s3;
            iArr2[s4] = abstractC0283bUUU2.kj(iBj - (((~s2) & i3) | ((~i3) & s2)));
            int i4 = 1;
            while (i4 != 0) {
                int i5 = s4 ^ i4;
                i4 = (s4 & i4) << 1;
                s4 = i5 == true ? 1 : 0;
            }
        }
        CONNECT_THREAD = new ThreadType(new String(iArr2, 0, s4), 2);
        short sUU2 = (short) (Bf.UU() ^ (-21849));
        int iUU4 = Bf.UU();
        FINISH_THREAD = new ThreadType(C0368kv.BU("\u001f#)%0&>4)4(%)", sUU2, (short) ((iUU4 | (-22821)) & ((~iUU4) | (~(-22821))))), 3);
        $VALUES = $values();
    }

    private ThreadType(String str, int i) {
    }

    public static Object Ecz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                return new ThreadType[]{READING_THREAD, WRITING_THREAD, CONNECT_THREAD, FINISH_THREAD};
            case 2:
            case 3:
            default:
                return null;
            case 4:
                return (ThreadType) Enum.valueOf(ThreadType.class, (String) objArr[0]);
            case 5:
                return (ThreadType[]) $VALUES.clone();
        }
    }

    public static ThreadType valueOf(String str) {
        return (ThreadType) Ecz(345054, str);
    }

    public static ThreadType[] values() {
        return (ThreadType[]) Ecz(61805, new Object[0]);
    }
}
