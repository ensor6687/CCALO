package com.twca.mid.parser;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public abstract class e<T> {

    /* renamed from: a, reason: collision with root package name */
    public T f77a;

    public com.twca.mid.core.c a(String str) {
        com.twca.mid.core.b.b("not allow to use default parser");
        return com.twca.mid.core.c.EXCEPTION_ERR;
    }

    public final String toString() {
        return "Parser{data='" + String.valueOf(this.f77a) + "'}";
    }
}
