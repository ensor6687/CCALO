package androidx.camera.core.processing;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public interface Node<I, O> {
    void release();

    O transform(I i);
}
