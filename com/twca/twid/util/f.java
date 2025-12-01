package com.twca.twid.util;

import android.content.DialogInterface;
import com.twca.twid.util.h;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class f implements DialogInterface.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h.a f197a;
    public final /* synthetic */ DialogInterface.OnClickListener b;

    public f(h.a aVar, DialogInterface.OnClickListener onClickListener) {
        this.f197a = aVar;
        this.b = onClickListener;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        h.a aVar = this.f197a;
        if (aVar.f200a) {
            return;
        }
        aVar.f200a = true;
        dialogInterface.dismiss();
        DialogInterface.OnClickListener onClickListener = this.b;
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, i);
        }
    }
}
