package com.google.android.gms.internal.vision;

import java.util.Arrays;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzjv {
    final int tag;
    final byte[] zzse;

    zzjv(int i, byte[] bArr) {
        this.tag = i;
        this.zzse = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzjv)) {
            return false;
        }
        zzjv zzjvVar = (zzjv) obj;
        return this.tag == zzjvVar.tag && Arrays.equals(this.zzse, zzjvVar.zzse);
    }

    public final int hashCode() {
        return ((this.tag + 527) * 31) + Arrays.hashCode(this.zzse);
    }
}
