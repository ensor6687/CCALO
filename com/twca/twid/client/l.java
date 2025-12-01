package com.twca.twid.client;

import android.content.Context;
import android.view.View;
import com.twca.android.task.d;
import com.twca.twid.util.h;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class l extends h.b {
    public final /* synthetic */ Context b;
    public final /* synthetic */ com.twca.android.task.f c;

    public l(Context context, d.b.a aVar) {
        this.b = context;
        this.c = aVar;
    }

    @Override // com.twca.twid.util.h.b
    public final void a(int i, View view) {
        d.b.a aVar;
        Boolean bool;
        com.twca.twid.util.j.a(this.b, view);
        if (i == -1) {
            com.twca.android.task.f fVar = this.c;
            bool = Boolean.TRUE;
            aVar = (d.b.a) fVar;
        } else {
            aVar = (d.b.a) this.c;
            bool = null;
        }
        aVar.a(bool);
    }
}
