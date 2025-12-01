package qe;

import android.os.Build;

/* renamed from: qe.vN, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public /* synthetic */ class C0448vN {
    public static int UU(boolean z) {
        int i = 515640899 ^ 1184771587;
        int i2 = (i | 1478631519) & ((~i) | (~1478631519));
        int i3 = 612764150 ^ 612764119;
        if (z) {
            int i4 = 1459362787 ^ 1459362371;
            return Build.VERSION.SDK_INT >= i3 ? i4 : Build.VERSION.SDK_INT >= i2 ? Bf.UU() ^ 1185733503 : Build.VERSION.SDK_INT >= (((~1693085878) & 1693085868) | ((~1693085868) & 1693085878)) ? i4 : ((978380152 | 787929007) & ((~978380152) | (~787929007))) ^ 346436479;
        }
        if (Build.VERSION.SDK_INT >= i3) {
            int i5 = (1198417295 | 441380873) & ((~1198417295) | (~441380873));
            return ((~1562416378) & i5) | ((~i5) & 1562416378);
        }
        if (Build.VERSION.SDK_INT >= i2) {
            return ((~1433147574) & 1433147698) | ((~1433147698) & 1433147574);
        }
        int i6 = (351678842 | 914445734) & ((~351678842) | (~914445734));
        return ((~578250152) & i6) | ((~i6) & 578250152);
    }
}
