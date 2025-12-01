package qe;

import android.widget.EditText;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public /* synthetic */ class VW {
    public static String gU = null;
    public static int bU = 42;
    public static int UU = 0;
    public static EditText kU = null;
    public static String KU = null;

    public static Object Dmz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 2:
                C0354jx c0354jx = new C0354jx();
                c0354jx.UU = 0;
                return c0354jx;
            default:
                return null;
        }
    }

    public static C0354jx gU() {
        return (C0354jx) Dmz(401702, new Object[0]);
    }

    public static long kU(byte[] bArr, int i) {
        long j = 0;
        int i2 = 0;
        while (true) {
            int iUU = qd.UU() ^ ((616228419 | 15481270) & ((~616228419) | (~15481270)));
            if (i2 >= iUU) {
                return j;
            }
            long j2 = j << iUU;
            int i3 = i;
            int i4 = i2;
            while (i4 != 0) {
                int i5 = i3 ^ i4;
                i4 = (i3 & i4) << 1;
                i3 = i5;
            }
            byte b = bArr[i3];
            j = (-1) - (((-1) - j2) & ((-1) - ((b + 255) - (b | 255))));
            i2 = (i2 & 1) + (i2 | 1);
        }
    }
}
