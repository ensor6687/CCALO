package qe;

import java.io.File;
import java.security.MessageDigest;
import java.util.Set;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class GU {
    public static boolean VU(File file, MessageDigest messageDigest, Set set) {
        messageDigest.reset();
        messageDigest.update((file.getName() + file.length()).getBytes());
        return set.contains(new XZ(messageDigest.digest()));
    }
}
