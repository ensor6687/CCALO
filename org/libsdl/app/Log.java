package org.libsdl.app;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class Log {
    public static void e(String str, String str2) {
        SDLActivity.VidyoMobileWriteLog(1, String.format("[vidyo][%s] %s", str, str2));
    }

    public static void i(String str, String str2) {
        SDLActivity.VidyoMobileWriteLog(0, String.format("[vidyo][%s] %s", str, str2));
    }
}
