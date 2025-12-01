package com.ibm.tw.gbs.ixtein.plugin;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.apache.cordova.LOG;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class r implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Method f29a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ String c;

    public r(Method method, Object obj, String str) {
        this.f29a = method;
        this.b = obj;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            this.f29a.invoke(this.b, this.c);
        } catch (Exception e) {
            LOG.e("ixtein", "Ionic setServerBasePath API Invocation failed with error : " + e.getMessage());
        }
    }
}
