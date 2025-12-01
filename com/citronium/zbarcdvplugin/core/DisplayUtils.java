package com.citronium.zbarcdvplugin.core;

import android.content.Context;
import android.graphics.Point;
import android.view.Display;
import android.view.WindowManager;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class DisplayUtils {
    private int height;
    private int startX;
    private int startY;
    private boolean useScreenHeight;
    private boolean useScreenWidth;
    private int width;

    public static Point getScreenResolution(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getSize(point);
        return point;
    }

    public static int getScreenOrientation(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        if (defaultDisplay.getWidth() == defaultDisplay.getHeight()) {
            return 3;
        }
        return defaultDisplay.getWidth() < defaultDisplay.getHeight() ? 1 : 2;
    }

    public void setStartX(int i) {
        this.startX = i;
    }

    public int getStartX() {
        return this.startX;
    }

    public void setStartY(int i) {
        this.startY = i;
    }

    public int getStartY() {
        return this.startY;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    public int getWidth() {
        return this.width;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public int getHeight() {
        return this.height;
    }

    public void setUseScreenWidth(boolean z) {
        this.useScreenWidth = z;
    }

    public boolean isUseScreenWidth() {
        return this.useScreenWidth;
    }

    public void setUseScreenHeight(boolean z) {
        this.useScreenHeight = z;
    }

    public boolean isUseScreenHeight() {
        return this.useScreenHeight;
    }
}
