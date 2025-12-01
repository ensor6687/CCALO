package com.twca.twid;

import org.slf4j.LoggerFactory;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class DataHolder {
    public static DataHolder b = null;

    /* renamed from: a, reason: collision with root package name */
    public String f79a;

    static {
        LoggerFactory.getLogger((Class<?>) DataHolder.class);
    }

    public static DataHolder getInstance() {
        if (b == null) {
            b = new DataHolder();
        }
        return b;
    }

    public String getSharedData() {
        return this.f79a;
    }

    public void setSharedData(String str) {
        this.f79a = str;
    }
}
