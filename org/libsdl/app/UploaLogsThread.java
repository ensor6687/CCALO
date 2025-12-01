package org.libsdl.app;

import java.io.File;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class UploaLogsThread extends Thread {
    public static String LOG_TAG = "WebRTC";
    public boolean DELETE_FILE = false;
    public String FILE_NAME = "/sdcard/egoo/VidyoMobile.log";

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
    }

    public boolean uploadFile(File file) {
        return false;
    }
}
