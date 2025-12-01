package org.libsdl.app;

import android.graphics.Point;

/* compiled from: TipsActivity.java */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
class TipsLine {
    public int blue;
    public int green;
    public Point p1;
    public Point p2;
    public int red;
    public int type;
    public int width;

    public TipsLine(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        this.p1 = new Point(i, i2);
        this.p2 = new Point(i3, i4);
        this.width = i5;
        this.type = i6;
        this.red = i7;
        this.green = i8;
        this.blue = i9;
    }
}
