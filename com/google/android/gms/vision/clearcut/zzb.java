package com.google.android.gms.vision.clearcut;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzb {
    private final Object lock = new Object();
    private long zzbv = Long.MIN_VALUE;
    private final long zzbu = Math.round(30000.0d);

    public zzb(double d) {
    }

    public final boolean tryAcquire() {
        synchronized (this.lock) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (this.zzbv + this.zzbu > jCurrentTimeMillis) {
                return false;
            }
            this.zzbv = jCurrentTimeMillis;
            return true;
        }
    }
}
