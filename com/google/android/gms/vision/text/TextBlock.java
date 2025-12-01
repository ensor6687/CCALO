package com.google.android.gms.vision.text;

import android.graphics.Point;
import android.graphics.Rect;
import android.util.SparseArray;
import com.google.android.gms.internal.vision.zzae;
import com.google.android.gms.internal.vision.zzy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.commons.io.IOUtils;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class TextBlock implements Text {
    private Point[] cornerPoints;
    private zzae[] zzev;
    private List<Line> zzew;
    private String zzex;
    private Rect zzey;

    TextBlock(SparseArray<zzae> sparseArray) {
        this.zzev = new zzae[sparseArray.size()];
        int i = 0;
        while (true) {
            zzae[] zzaeVarArr = this.zzev;
            if (i >= zzaeVarArr.length) {
                return;
            }
            zzaeVarArr[i] = sparseArray.valueAt(i);
            i++;
        }
    }

    @Override // com.google.android.gms.vision.text.Text
    public Rect getBoundingBox() {
        if (this.zzey == null) {
            this.zzey = zzc.zza(this);
        }
        return this.zzey;
    }

    @Override // com.google.android.gms.vision.text.Text
    public List<? extends Text> getComponents() {
        if (this.zzev.length == 0) {
            return new ArrayList(0);
        }
        if (this.zzew == null) {
            this.zzew = new ArrayList(this.zzev.length);
            for (zzae zzaeVar : this.zzev) {
                this.zzew.add(new Line(zzaeVar));
            }
        }
        return this.zzew;
    }

    @Override // com.google.android.gms.vision.text.Text
    public Point[] getCornerPoints() {
        zzae[] zzaeVarArr;
        TextBlock textBlock = this;
        if (textBlock.cornerPoints == null) {
            char c = 0;
            if (textBlock.zzev.length == 0) {
                textBlock.cornerPoints = new Point[0];
            } else {
                int iMax = Integer.MIN_VALUE;
                int iMin = Integer.MAX_VALUE;
                int i = 0;
                int iMin2 = Integer.MAX_VALUE;
                int iMax2 = Integer.MIN_VALUE;
                while (true) {
                    zzaeVarArr = textBlock.zzev;
                    if (i >= zzaeVarArr.length) {
                        break;
                    }
                    zzy zzyVar = zzaeVarArr[i].zzfd;
                    zzy zzyVar2 = textBlock.zzev[c].zzfd;
                    int i2 = -zzyVar2.left;
                    int i3 = -zzyVar2.top;
                    double dSin = Math.sin(Math.toRadians(zzyVar2.zzfb));
                    double dCos = Math.cos(Math.toRadians(zzyVar2.zzfb));
                    Point[] pointArr = new Point[4];
                    Point point = new Point(zzyVar.left, zzyVar.top);
                    pointArr[c] = point;
                    point.offset(i2, i3);
                    int i4 = (int) ((pointArr[c].x * dCos) + (pointArr[c].y * dSin));
                    int i5 = (int) (((-pointArr[0].x) * dSin) + (pointArr[0].y * dCos));
                    pointArr[0].x = i4;
                    pointArr[0].y = i5;
                    pointArr[1] = new Point(zzyVar.width + i4, i5);
                    pointArr[2] = new Point(zzyVar.width + i4, zzyVar.height + i5);
                    pointArr[3] = new Point(i4, i5 + zzyVar.height);
                    for (int i6 = 0; i6 < 4; i6++) {
                        Point point2 = pointArr[i6];
                        iMin = Math.min(iMin, point2.x);
                        iMax = Math.max(iMax, point2.x);
                        iMin2 = Math.min(iMin2, point2.y);
                        iMax2 = Math.max(iMax2, point2.y);
                    }
                    i++;
                    c = 0;
                    textBlock = this;
                }
                zzy zzyVar3 = zzaeVarArr[c].zzfd;
                int i7 = zzyVar3.left;
                int i8 = zzyVar3.top;
                double dSin2 = Math.sin(Math.toRadians(zzyVar3.zzfb));
                double dCos2 = Math.cos(Math.toRadians(zzyVar3.zzfb));
                Point[] pointArr2 = {new Point(iMin, iMin2), new Point(iMax, iMin2), new Point(iMax, iMax2), new Point(iMin, iMax2)};
                for (int i9 = 0; i9 < 4; i9++) {
                    pointArr2[i9].x = (int) ((pointArr2[i9].x * dCos2) - (pointArr2[i9].y * dSin2));
                    pointArr2[i9].y = (int) ((pointArr2[i9].x * dSin2) + (pointArr2[i9].y * dCos2));
                    pointArr2[i9].offset(i7, i8);
                }
                textBlock = this;
                textBlock.cornerPoints = pointArr2;
            }
        }
        return textBlock.cornerPoints;
    }

    public String getLanguage() {
        String str = this.zzex;
        if (str != null) {
            return str;
        }
        HashMap map = new HashMap();
        for (zzae zzaeVar : this.zzev) {
            map.put(zzaeVar.zzex, Integer.valueOf((map.containsKey(zzaeVar.zzex) ? ((Integer) map.get(zzaeVar.zzex)).intValue() : 0) + 1));
        }
        String str2 = (String) ((Map.Entry) Collections.max(map.entrySet(), new zza(this))).getKey();
        this.zzex = str2;
        if (str2 == null || str2.isEmpty()) {
            this.zzex = "und";
        }
        return this.zzex;
    }

    @Override // com.google.android.gms.vision.text.Text
    public String getValue() {
        if (this.zzev.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(this.zzev[0].zzfg);
        for (int i = 1; i < this.zzev.length; i++) {
            sb.append(IOUtils.LINE_SEPARATOR_UNIX);
            sb.append(this.zzev[i].zzfg);
        }
        return sb.toString();
    }
}
