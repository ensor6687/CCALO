package qe;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* renamed from: qe.kT, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class ServiceConnectionC0361kT implements ServiceConnection {
    public static int UU = 0;

    private Object NTz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 3625:
                return null;
            case 3626:
            case 3627:
            default:
                return null;
            case 3628:
                return null;
        }
    }

    public static String XU(String str, short s, short s2) {
        int[] iArr = new int[str.length()];
        Xr xr = new Xr(str);
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[i] = abstractC0283bUUU.kj((abstractC0283bUUU.bj(iHm) - (s + i)) + s2);
            i++;
        }
        return new String(iArr, 0, i);
    }

    public static String gU(String str, short s) {
        int[] iArr = new int[str.length()];
        Xr xr = new Xr(str);
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s2] = abstractC0283bUUU.kj((s & s2) + (s | s2) + abstractC0283bUUU.bj(iHm));
            int i = 1;
            while (i != 0) {
                int i2 = s2 ^ i;
                i = (s2 & i) << 1;
                s2 = i2 == true ? 1 : 0;
            }
        }
        return new String(iArr, 0, s2);
    }

    public Object mnz(int i, Object... objArr) {
        return NTz(i, objArr);
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        NTz(142675, componentName, iBinder);
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        NTz(446528, componentName);
    }
}
