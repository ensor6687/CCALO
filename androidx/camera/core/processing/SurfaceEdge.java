package androidx.camera.core.processing;

import java.util.List;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public abstract class SurfaceEdge {
    public abstract List<SettableSurface> getSurfaces();

    public static SurfaceEdge create(List<SettableSurface> list) {
        return new AutoValue_SurfaceEdge(list);
    }
}
