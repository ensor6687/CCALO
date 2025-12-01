package com.twca.twid.util;

import android.content.DialogInterface;
import com.twca.twid.util.h;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class g implements DialogInterface.OnDismissListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h.a f198a;
    public final /* synthetic */ DialogInterface.OnClickListener b;

    public g(h.a aVar, DialogInterface.OnClickListener onClickListener) {
        this.f198a = aVar;
        this.b = onClickListener;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        h.a aVar = this.f198a;
        if (aVar.f200a) {
            return;
        }
        aVar.f200a = true;
        DialogInterface.OnClickListener onClickListener = this.b;
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, -3);
        }
    }
}
