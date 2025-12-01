package com.vidyo;

import android.content.Context;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BanubaHelpers.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002\u001a\u0018\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002\u001a\u0010\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\t"}, d2 = {"copyFile", "", "context", "Landroid/content/Context;", "path", "", "copyRecursive", "prepareBnbResources", "Lcom/vidyo/BnbResources;", "library_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class BanubaHelpersKt {
    public static final BnbResources prepareBnbResources(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File file = new File(context.getFilesDir(), "vidyo/bnb-resources");
        try {
            FilesKt.deleteRecursively(file);
            copyRecursive(context, "vidyo/bnb-resources");
            return new BnbResources(file, new File(file, "effects/blurred-background"), new File(file, "effects/virtual-background"));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private static final void copyRecursive(Context context, String str) throws IOException {
        String[] list = context.getAssets().list(str);
        if (list == null || list.length == 0) {
            copyFile(context, str);
            return;
        }
        new File(context.getFilesDir(), str).mkdirs();
        Iterator it2 = ArrayIteratorKt.iterator(list);
        while (it2.hasNext()) {
            String path = new File(str, (String) it2.next()).getPath();
            Intrinsics.checkNotNullExpressionValue(path, "File(path, file).path");
            copyRecursive(context, path);
        }
    }

    private static final void copyFile(Context context, String str) throws IOException {
        try {
            File file = new File(context.getFilesDir(), str);
            FileOutputStream fileOutputStreamOpen = context.getAssets().open(str);
            try {
                InputStream input = fileOutputStreamOpen;
                fileOutputStreamOpen = new FileOutputStream(file);
                try {
                    Intrinsics.checkNotNullExpressionValue(input, "input");
                    ByteStreamsKt.copyTo$default(input, fileOutputStreamOpen, 0, 2, null);
                    CloseableKt.closeFinally(fileOutputStreamOpen, null);
                    CloseableKt.closeFinally(fileOutputStreamOpen, null);
                } finally {
                }
            } finally {
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
