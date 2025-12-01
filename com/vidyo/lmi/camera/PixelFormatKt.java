package com.vidyo.lmi.camera;

import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PixelFormat.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0005\u001a\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002H\u0000\u001a\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u0003H\u0000\"\u001a\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"pixelFormatMap", "", "", "", "pixelFormatFromString", "format", "pixelFormatToString", "formatInt", "library_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class PixelFormatKt {
    private static final Map<String, Integer> pixelFormatMap = MapsKt.mapOf(TuplesKt.to("JPEG", 256), TuplesKt.to("NV16", 16), TuplesKt.to("NV21", 17), TuplesKt.to("YUY2", 20), TuplesKt.to("YV12", 842094169), TuplesKt.to("I420", 35), TuplesKt.to("I422", 39), TuplesKt.to("I444", 40), TuplesKt.to("PRGB", 41), TuplesKt.to("PRGA", 42));

    public static final String pixelFormatToString(int i) {
        Object next;
        Iterator<T> it2 = pixelFormatMap.entrySet().iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            if (((Number) ((Map.Entry) next).getValue()).intValue() == i) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (String) entry.getKey();
        }
        return null;
    }

    public static final int pixelFormatFromString(String format) {
        Intrinsics.checkNotNullParameter(format, "format");
        Integer num = pixelFormatMap.get(format);
        if (num != null) {
            return num.intValue();
        }
        return 35;
    }
}
