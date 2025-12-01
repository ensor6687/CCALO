package qe;

/* renamed from: qe.zX, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public /* synthetic */ class C0513zX {
    public static Object Gxz(int i, Object... objArr) {
        char cCharAt;
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 2:
                String str = (String) objArr[0];
                int iIntValue = ((Integer) objArr[1]).intValue();
                while (iIntValue < str.length() && ((cCharAt = str.charAt(iIntValue)) == ' ' || cCharAt == '\t')) {
                    iIntValue++;
                }
                return Integer.valueOf(iIntValue);
            default:
                return null;
        }
    }

    public static void UU(String str) {
        Runtime.getRuntime().loadLibrary(str);
    }
}
