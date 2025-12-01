package org.libsdl.app;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;

/* compiled from: TipsActivity.java */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
class TipsView extends View {
    public TipsView(Context context) {
        super(context);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        try {
            super.onDraw(canvas);
            getWindowVisibleDisplayFrame(new Rect());
        } catch (Exception e) {
            e.printStackTrace();
            Log.e("TipsView", e.toString());
        }
    }
}
