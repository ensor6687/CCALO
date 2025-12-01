package androidx.camera.extensions.internal.sessionprocessor;

import android.media.Image;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public interface ImageReference {
    boolean decrement();

    Image get();

    boolean increment();
}
