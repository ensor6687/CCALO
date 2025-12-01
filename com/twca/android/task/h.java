package com.twca.android.task;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class h<V> implements b<Object> {

    /* renamed from: a, reason: collision with root package name */
    public final b<V> f49a;

    public h(b<V> bVar) {
        this.f49a = bVar;
    }

    @Override // com.twca.android.task.b
    public void onResult(String str, String str2, V v) {
        this.f49a.onResult(str, str2, v);
    }
}
