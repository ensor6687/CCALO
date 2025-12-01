package androidx.tracing;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class TraceApi29Impl {
    private TraceApi29Impl() {
    }

    public static void beginAsyncSection(String str, int i) {
        android.os.Trace.beginAsyncSection(str, i);
    }

    public static void endAsyncSection(String str, int i) {
        android.os.Trace.endAsyncSection(str, i);
    }

    public static void setCounter(String str, int i) {
        android.os.Trace.setCounter(str, i);
    }
}
