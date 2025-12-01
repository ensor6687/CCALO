package com.google.firebase.installations;

import android.util.Log;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
class CrossProcessLock {
    private static final String TAG = "CrossProcessLock";
    private final FileChannel channel;
    private final FileLock lock;

    private CrossProcessLock(FileChannel fileChannel, FileLock fileLock) {
        this.channel = fileChannel;
        this.lock = fileLock;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x003c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static com.google.firebase.installations.CrossProcessLock acquire(android.content.Context r6, java.lang.String r7) throws java.io.IOException {
        /*
            r5 = 0
            java.io.File r2 = new java.io.File     // Catch: java.lang.Error -> L2a java.io.IOException -> L2c java.nio.channels.OverlappingFileLockException -> L2e
            java.io.File r0 = r6.getFilesDir()     // Catch: java.lang.Error -> L2a java.io.IOException -> L2c java.nio.channels.OverlappingFileLockException -> L2e
            r2.<init>(r0, r7)     // Catch: java.lang.Error -> L2a java.io.IOException -> L2c java.nio.channels.OverlappingFileLockException -> L2e
            java.io.RandomAccessFile r1 = new java.io.RandomAccessFile     // Catch: java.lang.Error -> L2a java.io.IOException -> L2c java.nio.channels.OverlappingFileLockException -> L2e
            java.lang.String r0 = "rw"
            r1.<init>(r2, r0)     // Catch: java.lang.Error -> L2a java.io.IOException -> L2c java.nio.channels.OverlappingFileLockException -> L2e
            java.nio.channels.FileChannel r4 = r1.getChannel()     // Catch: java.lang.Error -> L2a java.io.IOException -> L2c java.nio.channels.OverlappingFileLockException -> L2e
            java.nio.channels.FileLock r3 = r4.lock()     // Catch: java.lang.Error -> L23 java.io.IOException -> L25 java.nio.channels.OverlappingFileLockException -> L27
            com.google.firebase.installations.CrossProcessLock r0 = new com.google.firebase.installations.CrossProcessLock     // Catch: java.lang.Error -> L1f java.io.IOException -> L21 java.nio.channels.OverlappingFileLockException -> L32
            r0.<init>(r4, r3)     // Catch: java.lang.Error -> L1f java.io.IOException -> L21 java.nio.channels.OverlappingFileLockException -> L32
            return r0
        L1f:
            r2 = move-exception
            goto L33
        L21:
            r2 = move-exception
            goto L33
        L23:
            r2 = move-exception
            goto L28
        L25:
            r2 = move-exception
            goto L28
        L27:
            r2 = move-exception
        L28:
            r3 = r5
            goto L33
        L2a:
            r2 = move-exception
            goto L2f
        L2c:
            r2 = move-exception
            goto L2f
        L2e:
            r2 = move-exception
        L2f:
            r4 = r5
            r3 = r4
            goto L33
        L32:
            r2 = move-exception
        L33:
            java.lang.String r1 = "CrossProcessLock"
            java.lang.String r0 = "encountered error while creating and acquiring the lock, ignoring"
            android.util.Log.e(r1, r0, r2)
            if (r3 == 0) goto L3f
            r3.release()     // Catch: java.io.IOException -> L3f
        L3f:
            if (r4 == 0) goto L44
            r4.close()     // Catch: java.io.IOException -> L44
        L44:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.installations.CrossProcessLock.acquire(android.content.Context, java.lang.String):com.google.firebase.installations.CrossProcessLock");
    }

    void releaseAndClose() throws IOException {
        try {
            this.lock.release();
            this.channel.close();
        } catch (IOException e) {
            Log.e(TAG, "encountered error while releasing, ignoring", e);
        }
    }
}
