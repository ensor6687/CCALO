package org.apache.cordova;

import android.util.Pair;
import android.util.SparseArray;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class CallbackMap {
    public int currentCallbackId = 0;
    public SparseArray<Pair<CordovaPlugin, Integer>> callbacks = new SparseArray<>();

    public synchronized Pair<CordovaPlugin, Integer> getAndRemoveCallback(int i) {
        Pair<CordovaPlugin, Integer> pair;
        pair = this.callbacks.get(i);
        this.callbacks.remove(i);
        return pair;
    }

    public synchronized int registerCallback(CordovaPlugin cordovaPlugin, int i) {
        int i2;
        i2 = this.currentCallbackId;
        this.currentCallbackId = (i2 & 1) + (1 | i2);
        this.callbacks.put(i2, new Pair<>(cordovaPlugin, Integer.valueOf(i)));
        return i2;
    }
}
