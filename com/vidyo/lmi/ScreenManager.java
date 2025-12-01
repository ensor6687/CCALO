package com.vidyo.lmi;

import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.OrientationEventListener;
import com.adobe.phonegap.push.PushConstants;
import com.google.firebase.messaging.Constants;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ScreenManager.kt */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\b\b\u0000\u0018\u0000 12\u00020\u0001:\u0003123B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u001b\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\n2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0082 J\u001b\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\n2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0082 J\u001b\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\n2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0082 J\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\nJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001f\u001a\u00020\nH\u0002J\u0006\u0010 \u001a\u00020!J\u000e\u0010\"\u001a\u00020#2\u0006\u0010\u0019\u001a\u00020\nJ\u000e\u0010$\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\nJ\u000e\u0010%\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\nJ\u000e\u0010&\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\nJ\u000e\u0010'\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\nJ\u000e\u0010(\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\nJ\u000e\u0010)\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\nJ\u000e\u0010*\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\nJ\u000e\u0010+\u001a\u00020,2\u0006\u0010\u0019\u001a\u00020\nJ\u001b\u0010-\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\n2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0082 J\u0006\u0010.\u001a\u00020,J\u0006\u0010/\u001a\u00020\u0018J\b\u00100\u001a\u00020\u0018H\u0002R\u0016\u0010\u0007\u001a\n \b*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000b\u001a\u00060\fR\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R6\u0010\u000f\u001a(\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00110\u0011 \b*\u0014\u0012\u000e\b\u0001\u0012\n \b*\u0004\u0018\u00010\u00110\u0011\u0018\u00010\u00100\u0010X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0015\u001a\u00060\u0016R\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lcom/vidyo/lmi/ScreenManager;", "", "context", "Landroid/content/Context;", "pointerWrapper", "Ljava/nio/ByteBuffer;", "(Landroid/content/Context;Ljava/nio/ByteBuffer;)V", "appContext", "kotlin.jvm.PlatformType", "deviceRotation", "", "displayListener", "Lcom/vidyo/lmi/ScreenManager$InnerDisplayListener;", "displayManager", "Landroid/hardware/display/DisplayManager;", "displays", "", "Landroid/view/Display;", "[Landroid/view/Display;", "handler", "Landroid/os/Handler;", "orientationEventListener", "Lcom/vidyo/lmi/ScreenManager$InnerOrientationEventListener;", "displayAdded", "", "displayId", "displayChanged", "displayRemoved", "getDensity", "", "getDisplay", PushConstants.CHANNEL_ID, "getDisplayIds", "", "getName", "", "getRealHeight", "getRealWidth", "getRotation", "getWorkAreaHeight", "getWorkAreaWidth", "getXdpi", "getYdpi", "isDefaultDisplay", "", "rotationChanged", "start", "stop", "updateDisplays", "Companion", "InnerDisplayListener", "InnerOrientationEventListener", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class ScreenManager {
    private static final String TAG = "ScreenManager";
    private final Context appContext;
    private int deviceRotation;
    private final InnerDisplayListener displayListener;
    private final DisplayManager displayManager;
    private Display[] displays;
    private final Handler handler;
    private final InnerOrientationEventListener orientationEventListener;
    private final ByteBuffer pointerWrapper;

    /* JADX INFO: Access modifiers changed from: private */
    public final native void displayAdded(int displayId, ByteBuffer pointerWrapper);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void displayChanged(int displayId, ByteBuffer pointerWrapper);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void displayRemoved(int displayId, ByteBuffer pointerWrapper);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void rotationChanged(int displayId, ByteBuffer pointerWrapper);

    public final boolean isDefaultDisplay(int displayId) {
        return displayId == 0;
    }

    public ScreenManager(Context context, ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.pointerWrapper = byteBuffer;
        Context applicationContext = context.getApplicationContext();
        this.appContext = applicationContext;
        this.handler = new Handler(Looper.getMainLooper());
        this.displayListener = new InnerDisplayListener();
        this.orientationEventListener = new InnerOrientationEventListener();
        Object systemService = applicationContext.getSystemService(Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.display.DisplayManager");
        DisplayManager displayManager = (DisplayManager) systemService;
        this.displayManager = displayManager;
        this.displays = displayManager.getDisplays();
        updateDisplays();
        Log.d(TAG, "construct done in java");
    }

    public final boolean start() {
        Log.d(TAG, "LmiScreenManager started in java");
        this.orientationEventListener.enable();
        this.displayManager.registerDisplayListener(this.displayListener, this.handler);
        return true;
    }

    public final void stop() {
        Log.d(TAG, "LmiScreenManager stopped in java");
        this.orientationEventListener.disable();
        this.displayManager.unregisterDisplayListener(this.displayListener);
    }

    public final int[] getDisplayIds() {
        Display[] displays = this.displays;
        Intrinsics.checkNotNullExpressionValue(displays, "displays");
        Display[] displayArr = displays;
        ArrayList arrayList = new ArrayList(displayArr.length);
        for (Display display : displayArr) {
            arrayList.add(Integer.valueOf(display.getDisplayId()));
        }
        return CollectionsKt.toIntArray(arrayList);
    }

    public final String getName(int displayId) {
        Display display = getDisplay(displayId);
        String name = display != null ? display.getName() : null;
        return name == null ? "Null Screen" : name;
    }

    public final int getRotation(int displayId) {
        if (isDefaultDisplay(displayId)) {
            return this.deviceRotation;
        }
        return 0;
    }

    public final int getWorkAreaWidth(int displayId) {
        Display display = getDisplay(displayId);
        if (display != null) {
            return display.getWidth();
        }
        return 0;
    }

    public final int getWorkAreaHeight(int displayId) {
        Display display = getDisplay(displayId);
        if (display != null) {
            return display.getHeight();
        }
        return 0;
    }

    public final int getRealWidth(int displayId) {
        Display display = getDisplay(displayId);
        if (display == null) {
            return 0;
        }
        Point point = new Point();
        display.getRealSize(point);
        return point.x;
    }

    public final int getRealHeight(int displayId) {
        Display display = getDisplay(displayId);
        if (display == null) {
            return 0;
        }
        Point point = new Point();
        display.getRealSize(point);
        return point.y;
    }

    public final float getXdpi(int displayId) {
        Display display = getDisplay(displayId);
        if (display == null) {
            return 0.0f;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        display.getMetrics(displayMetrics);
        return displayMetrics.xdpi;
    }

    public final float getYdpi(int displayId) {
        Display display = getDisplay(displayId);
        if (display == null) {
            return 0.0f;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        display.getMetrics(displayMetrics);
        return displayMetrics.ydpi;
    }

    public final float getDensity(int displayId) {
        Display display = getDisplay(displayId);
        if (display == null) {
            return 0.0f;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        display.getMetrics(displayMetrics);
        return displayMetrics.density;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateDisplays() {
        this.displays = this.displayManager.getDisplays();
    }

    private final Display getDisplay(int id) {
        Display display;
        Display[] displays = this.displays;
        Intrinsics.checkNotNullExpressionValue(displays, "displays");
        Display[] displayArr = displays;
        int length = displayArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                display = null;
                break;
            }
            display = displayArr[i];
            if (display.getDisplayId() == id) {
                break;
            }
            i++;
        }
        return display;
    }

    /* compiled from: ScreenManager.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/vidyo/lmi/ScreenManager$InnerOrientationEventListener;", "Landroid/view/OrientationEventListener;", "(Lcom/vidyo/lmi/ScreenManager;)V", "onOrientationChanged", "", "orientation", "", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class InnerOrientationEventListener extends OrientationEventListener {
        public InnerOrientationEventListener() {
            super(ScreenManager.this.appContext, 3);
        }

        @Override // android.view.OrientationEventListener
        public void onOrientationChanged(int orientation) {
            int i = orientation != -1 ? (45 > orientation || orientation >= 146) ? (145 > orientation || orientation >= 226) ? (225 > orientation || orientation >= 316) ? 0 : 270 : 180 : 90 : -1;
            if (ScreenManager.this.deviceRotation != i) {
                ScreenManager.this.deviceRotation = i;
                Log.d(ScreenManager.TAG, "new rotation in java: rotation = " + i);
                ScreenManager.this.updateDisplays();
                ScreenManager screenManager = ScreenManager.this;
                screenManager.rotationChanged(0, screenManager.pointerWrapper);
            }
        }
    }

    /* compiled from: ScreenManager.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\t"}, d2 = {"Lcom/vidyo/lmi/ScreenManager$InnerDisplayListener;", "Landroid/hardware/display/DisplayManager$DisplayListener;", "(Lcom/vidyo/lmi/ScreenManager;)V", "onDisplayAdded", "", "displayId", "", "onDisplayChanged", "onDisplayRemoved", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class InnerDisplayListener implements DisplayManager.DisplayListener {
        public InnerDisplayListener() {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int displayId) {
            Log.d(ScreenManager.TAG, "display added in java");
            ScreenManager.this.updateDisplays();
            ScreenManager screenManager = ScreenManager.this;
            screenManager.displayAdded(displayId, screenManager.pointerWrapper);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int displayId) {
            Log.d(ScreenManager.TAG, "display changed in java");
            ScreenManager.this.updateDisplays();
            ScreenManager screenManager = ScreenManager.this;
            screenManager.displayChanged(displayId, screenManager.pointerWrapper);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int displayId) {
            Log.d(ScreenManager.TAG, "display removed in java");
            ScreenManager.this.updateDisplays();
            ScreenManager screenManager = ScreenManager.this;
            screenManager.displayRemoved(displayId, screenManager.pointerWrapper);
        }
    }
}
