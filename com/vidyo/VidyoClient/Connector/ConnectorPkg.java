package com.vidyo.VidyoClient.Connector;

import android.content.Context;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class ConnectorPkg {
    private static native boolean initializeNative();

    private static native void setApplicationUIContextNative(Context context);

    private static native boolean setExperimentalOptionsNative(String str);

    private static native void uninitializeNative();

    static {
        System.loadLibrary("VidyoClient");
    }

    public static boolean initialize() {
        return initializeNative();
    }

    public static void setApplicationUIContext(Context context) {
        setApplicationUIContextNative(context);
    }

    public static boolean setExperimentalOptions(String str) {
        return setExperimentalOptionsNative(str);
    }

    public static void uninitialize() {
        uninitializeNative();
    }
}
