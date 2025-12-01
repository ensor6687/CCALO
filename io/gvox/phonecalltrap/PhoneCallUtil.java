package io.gvox.phonecalltrap;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class PhoneCallUtil {
    public static String getStateMsg(int i) {
        if (i == 0) {
            return "IDLE";
        }
        if (i == 1) {
            return "RINGING";
        }
        if (i != 2) {
            return "";
        }
        return "OFFHOOK";
    }
}
