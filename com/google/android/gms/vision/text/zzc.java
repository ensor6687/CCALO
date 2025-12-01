package com.google.android.gms.vision.text;

import android.graphics.Point;
import android.graphics.Rect;
import com.google.android.gms.internal.vision.zzy;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzc {
    static Rect zza(Text text) {
        int iMin = Integer.MAX_VALUE;
        int iMax = Integer.MIN_VALUE;
        int iMin2 = Integer.MAX_VALUE;
        int iMax2 = Integer.MIN_VALUE;
        for (Point point : text.getCornerPoints()) {
            iMin = Math.min(iMin, point.x);
            iMax2 = Math.max(iMax2, point.x);
            iMin2 = Math.min(iMin2, point.y);
            iMax = Math.max(iMax, point.y);
        }
        return new Rect(iMin, iMin2, iMax2, iMax);
    }

    static Point[] zza(zzy zzyVar) {
        Point[] pointArr = new Point[4];
        double dSin = Math.sin(Math.toRadians(zzyVar.zzfb));
        double dCos = Math.cos(Math.toRadians(zzyVar.zzfb));
        pointArr[0] = new Point(zzyVar.left, zzyVar.top);
        pointArr[1] = new Point((int) (zzyVar.left + (zzyVar.width * dCos)), (int) (zzyVar.top + (zzyVar.width * dSin)));
        pointArr[2] = new Point((int) (pointArr[1].x - (zzyVar.height * dSin)), (int) (pointArr[1].y + (zzyVar.height * dCos)));
        pointArr[3] = new Point(pointArr[0].x + (pointArr[2].x - pointArr[1].x), pointArr[0].y + (pointArr[2].y - pointArr[1].y));
        return pointArr;
    }
}
