package com.google.android.gms.common.internal;

import java.util.concurrent.ConcurrentHashMap;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
@Deprecated
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class LibraryVersion {
    private static final GmsLogger zza = new GmsLogger("LibraryVersion", "");
    private static final LibraryVersion zzb = new LibraryVersion();
    private final ConcurrentHashMap zzc = new ConcurrentHashMap();

    protected LibraryVersion() {
    }

    public static LibraryVersion getInstance() {
        return zzb;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0087  */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    @java.lang.Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String getVersion(java.lang.String r9) throws java.lang.Throwable {
        /*
            r8 = this;
            java.lang.String r4 = "LibraryVersion"
            java.lang.String r5 = "Failed to get app version for libraryName: "
            java.lang.String r0 = "Please provide a valid libraryName"
            com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r9, r0)
            java.util.concurrent.ConcurrentHashMap r0 = r8.zzc
            boolean r0 = r0.containsKey(r9)
            if (r0 == 0) goto L1a
            java.util.concurrent.ConcurrentHashMap r0 = r8.zzc
            java.lang.Object r0 = r0.get(r9)
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L1a:
            java.util.Properties r2 = new java.util.Properties
            r2.<init>()
            r3 = 0
            java.lang.String r1 = "/%s.properties"
            java.lang.Object[] r0 = new java.lang.Object[]{r9}     // Catch: java.io.IOException -> L6b java.lang.Throwable -> L96
            java.lang.String r1 = java.lang.String.format(r1, r0)     // Catch: java.io.IOException -> L6b java.lang.Throwable -> L96
            java.lang.Class<com.google.android.gms.common.internal.LibraryVersion> r0 = com.google.android.gms.common.internal.LibraryVersion.class
            java.io.InputStream r6 = r0.getResourceAsStream(r1)     // Catch: java.io.IOException -> L6b java.lang.Throwable -> L96
            if (r6 == 0) goto L55
            r2.load(r6)     // Catch: java.io.IOException -> L67 java.lang.Throwable -> L98
            java.lang.String r0 = "version"
            java.lang.String r3 = r2.getProperty(r0, r3)     // Catch: java.io.IOException -> L67 java.lang.Throwable -> L98
            com.google.android.gms.common.internal.GmsLogger r2 = com.google.android.gms.common.internal.LibraryVersion.zza     // Catch: java.io.IOException -> L67 java.lang.Throwable -> L98
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L67 java.lang.Throwable -> L98
            r1.<init>()     // Catch: java.io.IOException -> L67 java.lang.Throwable -> L98
            r1.append(r9)     // Catch: java.io.IOException -> L67 java.lang.Throwable -> L98
            java.lang.String r0 = " version is "
            r1.append(r0)     // Catch: java.io.IOException -> L67 java.lang.Throwable -> L98
            r1.append(r3)     // Catch: java.io.IOException -> L67 java.lang.Throwable -> L98
            java.lang.String r0 = r1.toString()     // Catch: java.io.IOException -> L67 java.lang.Throwable -> L98
            r2.v(r4, r0)     // Catch: java.io.IOException -> L67 java.lang.Throwable -> L98
            goto L80
        L55:
            com.google.android.gms.common.internal.GmsLogger r1 = com.google.android.gms.common.internal.LibraryVersion.zza     // Catch: java.io.IOException -> L67 java.lang.Throwable -> L98
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L67 java.lang.Throwable -> L98
            r0.<init>(r5)     // Catch: java.io.IOException -> L67 java.lang.Throwable -> L98
            r0.append(r9)     // Catch: java.io.IOException -> L67 java.lang.Throwable -> L98
            java.lang.String r0 = r0.toString()     // Catch: java.io.IOException -> L67 java.lang.Throwable -> L98
            r1.w(r4, r0)     // Catch: java.io.IOException -> L67 java.lang.Throwable -> L98
            goto L80
        L67:
            r2 = move-exception
            r7 = r3
            r3 = r6
            goto L6d
        L6b:
            r2 = move-exception
            r7 = r3
        L6d:
            com.google.android.gms.common.internal.GmsLogger r1 = com.google.android.gms.common.internal.LibraryVersion.zza     // Catch: java.lang.Throwable -> L96
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L96
            r0.<init>(r5)     // Catch: java.lang.Throwable -> L96
            r0.append(r9)     // Catch: java.lang.Throwable -> L96
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L96
            r1.e(r4, r0, r2)     // Catch: java.lang.Throwable -> L96
            r6 = r3
            r3 = r7
        L80:
            if (r6 == 0) goto L85
            com.google.android.gms.common.util.IOUtils.closeQuietly(r6)
        L85:
            if (r3 != 0) goto L90
            com.google.android.gms.common.internal.GmsLogger r1 = com.google.android.gms.common.internal.LibraryVersion.zza
            java.lang.String r0 = ".properties file is dropped during release process. Failure to read app version is expected during Google internal testing where locally-built libraries are used"
            r1.d(r4, r0)
            java.lang.String r3 = "UNKNOWN"
        L90:
            java.util.concurrent.ConcurrentHashMap r0 = r8.zzc
            r0.put(r9, r3)
            return r3
        L96:
            r0 = move-exception
            goto L9a
        L98:
            r0 = move-exception
            r3 = r6
        L9a:
            if (r3 == 0) goto L9f
            com.google.android.gms.common.util.IOUtils.closeQuietly(r3)
        L9f:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.LibraryVersion.getVersion(java.lang.String):java.lang.String");
    }
}
