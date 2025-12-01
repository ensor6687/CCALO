package a;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public d f6a;
    public d b;
    public d c;
    public d d;

    public double a(float f, float f2, float f3, float f4, float f5) {
        double d = f;
        double d2 = 1.0d - d;
        return (f2 * d2 * d2 * d2) + (f3 * 3.0d * d2 * d2 * d) + (f4 * 3.0d * d2 * d * d) + (f5 * f * f * f);
    }
}
