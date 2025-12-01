package org.apache.cordova;

import org.json.JSONException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public interface ExposedJsApi {
    String exec(int i, String str, String str2, String str3, String str4) throws JSONException, IllegalAccessException;

    String retrieveJsMessages(int i, boolean z) throws IllegalAccessException;

    void setNativeToJsBridgeMode(int i, int i2) throws IllegalAccessException;
}
