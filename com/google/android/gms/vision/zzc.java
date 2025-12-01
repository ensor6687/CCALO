package com.google.android.gms.vision;

import android.util.SparseArray;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzc {
    private static final Object lock = new Object();
    private static int zzau = 0;
    private SparseArray<Integer> zzav = new SparseArray<>();
    private SparseArray<Integer> zzaw = new SparseArray<>();

    public final int zzb(int i) {
        synchronized (lock) {
            Integer num = this.zzav.get(i);
            if (num != null) {
                return num.intValue();
            }
            int i2 = zzau;
            zzau = i2 + 1;
            this.zzav.append(i, Integer.valueOf(i2));
            this.zzaw.append(i2, Integer.valueOf(i));
            return i2;
        }
    }

    public final int zzc(int i) {
        int iIntValue;
        synchronized (lock) {
            iIntValue = this.zzaw.get(i).intValue();
        }
        return iIntValue;
    }
}
