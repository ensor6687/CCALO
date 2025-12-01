package com.twca.mid.core;

import java.io.Serializable;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class f<T> implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public String f71a;
    public String b;
    public T c;

    public f(c cVar) {
        this.f71a = cVar.a();
        this.b = cVar.b();
        this.c = null;
    }

    public f(String str, String str2, T t) {
        this.f71a = str;
        this.b = str2;
        this.c = t;
    }

    public final c a() {
        c cVar;
        String str = this.f71a;
        c[] cVarArrValues = c.values();
        int length = cVarArrValues.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                cVar = null;
                break;
            }
            cVar = cVarArrValues[i];
            if (cVar.a().equals(str)) {
                break;
            }
            i++;
        }
        if (cVar != null) {
            return cVar;
        }
        String str2 = this.f71a;
        String str3 = this.b;
        c cVar2 = c.SDK_COMBINED_ERRNO;
        cVar2.f69a = new String(str2);
        cVar2.b = new String(str3);
        return cVar2;
    }

    public final String toString() {
        return "ResultBean{code=" + this.f71a + ", msg=" + this.b + ", data=" + String.valueOf(this.c) + '}';
    }
}
