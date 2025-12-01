package com.twca.twid.client;

import android.webkit.ValueCallback;
import com.twca.android.task.d;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class z implements ValueCallback<Boolean> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.twca.android.task.f f153a;
    public final /* synthetic */ a0 b;

    public z(a0 a0Var, d.b.a aVar) {
        this.b = a0Var;
        this.f153a = aVar;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Boolean bool) {
        Boolean bool2 = bool;
        if (bool2 == null || (bool2.booleanValue() && com.twca.twid.util.b.a(this.b.f126a, "android.permission.READ_PHONE_STATE") != 0)) {
            bool2 = Boolean.FALSE;
        }
        ((d.b.a) this.f153a).a(bool2);
    }
}
