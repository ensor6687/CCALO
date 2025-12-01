package androidx.camera.extensions.internal;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class VersionName {
    private static final VersionName CURRENT = new VersionName("1.2.0");
    private final Version mVersion;

    public static VersionName getCurrentVersion() {
        return CURRENT;
    }

    public Version getVersion() {
        return this.mVersion;
    }

    public VersionName(String str) {
        this.mVersion = Version.parse(str);
    }

    VersionName(int i, int i2, int i3, String str) {
        this.mVersion = Version.create(i, i2, i3, str);
    }

    public String toVersionString() {
        return this.mVersion.toString();
    }
}
