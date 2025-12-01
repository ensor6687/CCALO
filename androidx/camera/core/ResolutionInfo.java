package androidx.camera.core;

import android.graphics.Rect;
import android.util.Size;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public abstract class ResolutionInfo {
    public abstract Rect getCropRect();

    public abstract Size getResolution();

    public abstract int getRotationDegrees();

    static ResolutionInfo create(Size size, Rect rect, int i) {
        return new AutoValue_ResolutionInfo(size, rect, i);
    }

    ResolutionInfo() {
    }
}
