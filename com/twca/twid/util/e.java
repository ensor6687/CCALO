package com.twca.twid.util;

import android.content.DialogInterface;
import com.twca.twid.util.h;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class e implements DialogInterface.OnDismissListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h.a f196a;
    public final /* synthetic */ DialogInterface.OnDismissListener b;

    public e(h.a aVar, DialogInterface.OnDismissListener onDismissListener) {
        this.f196a = aVar;
        this.b = onDismissListener;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        h.a aVar = this.f196a;
        if (aVar.f200a) {
            return;
        }
        aVar.f200a = true;
        DialogInterface.OnDismissListener onDismissListener = this.b;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }
}
