package com.vidyo.VidyoClient.Device;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class CameraPreset {
    public int index;
    public String name = "";

    public boolean equals(Object obj) {
        if (!(obj instanceof CameraPreset)) {
            return false;
        }
        CameraPreset cameraPreset = (CameraPreset) obj;
        return this.index == cameraPreset.index && this.name.equals(cameraPreset.name);
    }
}
