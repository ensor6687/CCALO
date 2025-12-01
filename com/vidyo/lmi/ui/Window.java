package com.vidyo.lmi.ui;

import android.app.Activity;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.Log;
import android.view.TextureView;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.app.NotificationCompat;
import com.adobe.phonegap.push.PushConstants;
import com.nimbusds.jose.jwk.JWKParameterNames;
import com.vidyo.lmi.Scheduler;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* compiled from: Window.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b!\b\u0007\u0018\u0000 92\u00020\u0001:\u00029:B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J0\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0012H\u0002J\u0010\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0002J\n\u0010\u001b\u001a\u0004\u0018\u00010\nH\u0016J)\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0012H\u0082 J(\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0012H\u0002J\u0019\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0082 J\u0018\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\t\u0010 \u001a\u00020\u000eH\u0082 J\b\u0010!\u001a\u00020\u000eH\u0002J\u0019\u0010\"\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0082 J\u0018\u0010#\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J)\u0010$\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u00122\u0006\u0010&\u001a\u00020\u00122\u0006\u0010'\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u0012H\u0082 J(\u0010)\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u00122\u0006\u0010&\u001a\u00020\u00122\u0006\u0010'\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u0012H\u0002J0\u0010*\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010,\u001a\u00020\u00122\u0006\u0010-\u001a\u00020\u0012H\u0014J\b\u0010.\u001a\u00020\u000eH\u0002J2\u0010/\u001a\u00020\u000e2\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0012H\u0002J(\u00100\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0012H\u0002J \u00101\u001a\u00020\u000e2\b\u00102\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012J\u0016\u00101\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012J\u0010\u00103\u001a\u00020\u000e2\u0006\u00104\u001a\u00020\u0012H\u0002J\b\u00105\u001a\u00020\u000eH\u0002J(\u00106\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\f\u00107\u001a\u00020\u0012*\u00020\u001aH\u0002J\f\u00107\u001a\u00020\u0012*\u00020\u0012H\u0002J\f\u00108\u001a\u00020\u0012*\u00020\u001aH\u0002J\f\u00108\u001a\u00020\u0012*\u00020\u0012H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lcom/vidyo/lmi/ui/Window;", "Landroid/view/TextureView;", "context", "Landroid/content/Context;", "nativePtr", "", "(Landroid/content/Context;J)V", "released", "", "virtualSurfaceTexture", "Landroid/graphics/SurfaceTexture;", "virtualSurfaceTextureIdCounter", "Ljava/util/concurrent/atomic/AtomicInteger;", "addViewOnUiThread", "", "parent", "Landroid/view/ViewGroup;", "width", "", "height", "left", "top", "dispatchTouchEvent", NotificationCompat.CATEGORY_EVENT, "Landroid/view/MotionEvent;", "getPixelDensity", "", "getSurfaceTexture", "notifyLayoutChanged", "notifyLayoutChangedGuarded", "notifySurfaceTextureAvailable", "notifySurfaceTextureAvailableGuarded", "notifySurfaceTextureDestroyed", "notifySurfaceTextureDestroyedGuarded", "notifySurfaceTextureSizeChanged", "notifySurfaceTextureSizeChangedGuarded", "notifyTouchEvent", PushConstants.CHANNEL_ID, "type", "x", JWKParameterNames.ELLIPTIC_CURVE_Y_COORDINATE, "notifyTouchEventGuarded", "onLayout", "changed", "right", "bottom", "removeViewOnUiThread", "setContentViewOnUiThread", "setPositionOnUiThread", "setVirtualSurfaceTexture", "texture", "setVisibilityOnUiThread", "flag", "stopCallbacks", "updateLayoutParams", "dp2px", "px2dp", "Companion", "SurfaceTextureListener", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class Window extends TextureView {
    private static final int LMI_TOUCH_STATE_MOVE = 1;
    private static final int LMI_TOUCH_STATE_START = 0;
    private static final int LMI_TOUCH_STATE_STOP = 2;
    private static final String TAG = "Window";
    private final long nativePtr;
    private boolean released;
    private SurfaceTexture virtualSurfaceTexture;
    private final AtomicInteger virtualSurfaceTextureIdCounter;

    private final native void notifyLayoutChanged(int width, int height, int left, int top);

    private final native void notifySurfaceTextureAvailable(int width, int height);

    private final native void notifySurfaceTextureDestroyed();

    private final native void notifySurfaceTextureSizeChanged(int width, int height);

    private final native void notifyTouchEvent(int id, int type, int x, int y);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Window(Context context, long j) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.nativePtr = j;
        this.virtualSurfaceTextureIdCounter = new AtomicInteger();
        setId(TextureView.generateViewId());
        setVisibility(8);
        setSurfaceTextureListener(new SurfaceTextureListener());
        Log.d(TAG, "Constructed in Java");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifySurfaceTextureAvailableGuarded(int width, int height) {
        if (this.released) {
            return;
        }
        Log.d(TAG, "notifySurfaceTextureAvailable: size = " + width + "x" + height);
        notifySurfaceTextureAvailable(width, height);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifySurfaceTextureDestroyedGuarded() {
        if (this.released) {
            return;
        }
        Log.d(TAG, "notifySurfaceTextureDestroyed");
        notifySurfaceTextureDestroyed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifySurfaceTextureSizeChangedGuarded(int width, int height) {
        if (this.released) {
            return;
        }
        Log.d(TAG, "notifySurfaceTextureSizeChanged: size = " + width + "x" + height);
        notifySurfaceTextureSizeChanged(width, height);
    }

    private final void notifyLayoutChangedGuarded(int width, int height, int left, int top) {
        if (this.released) {
            return;
        }
        Log.d(TAG, "notifyLayoutChanged: position = " + left + "x" + top + ", size = " + width + "x" + height);
        notifyLayoutChanged(width, height, left, top);
    }

    private final void notifyTouchEventGuarded(int id, int type, int x, int y) {
        if (this.released) {
            return;
        }
        notifyTouchEvent(id, type, x, y);
    }

    @Override // android.view.TextureView
    public SurfaceTexture getSurfaceTexture() {
        SurfaceTexture surfaceTexture = this.virtualSurfaceTexture;
        return surfaceTexture == null ? super.getSurfaceTexture() : surfaceTexture;
    }

    @Override // android.view.View
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        super.onLayout(changed, left, top, right, bottom);
        int iPx2dp = px2dp(left);
        int iPx2dp2 = px2dp(top);
        int iPx2dp3 = px2dp(right - left);
        int iPx2dp4 = px2dp(bottom - top);
        Log.d(TAG, "Layout changed: position = " + iPx2dp + "," + iPx2dp2 + ", size = " + iPx2dp3 + "x" + iPx2dp4);
        notifyLayoutChangedGuarded(iPx2dp3, iPx2dp4, iPx2dp, iPx2dp2);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0055  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r8) {
        /*
            r7 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            int r1 = r8.getActionMasked()
            r5 = 0
            r4 = 1
            if (r1 == 0) goto L55
            r6 = 2
            if (r1 == r4) goto L39
            if (r1 == r6) goto L19
            r0 = 5
            if (r1 == r0) goto L55
            r0 = 6
            if (r1 == r0) goto L39
        L18:
            return r4
        L19:
            int r3 = r8.getPointerCount()
        L1d:
            if (r5 >= r3) goto L18
            int r2 = r8.getPointerId(r5)
            float r0 = r8.getX(r5)
            int r1 = r7.px2dp(r0)
            float r0 = r8.getY(r5)
            int r0 = r7.px2dp(r0)
            r7.notifyTouchEventGuarded(r2, r4, r1, r0)
            int r5 = r5 + 1
            goto L1d
        L39:
            int r3 = r8.getActionIndex()
            int r2 = r8.getPointerId(r3)
            float r0 = r8.getX(r3)
            int r1 = r7.px2dp(r0)
            float r0 = r8.getY(r3)
            int r0 = r7.px2dp(r0)
            r7.notifyTouchEventGuarded(r2, r6, r1, r0)
            goto L18
        L55:
            int r3 = r8.getActionIndex()
            int r2 = r8.getPointerId(r3)
            float r0 = r8.getX(r3)
            int r1 = r7.px2dp(r0)
            float r0 = r8.getY(r3)
            int r0 = r7.px2dp(r0)
            r7.notifyTouchEventGuarded(r2, r5, r1, r0)
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vidyo.lmi.ui.Window.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setVirtualSurfaceTexture(SurfaceTexture texture, final int width, final int height) {
        Log.d(TAG, "setVirtualSurfaceTexture: width = " + width + ", height = " + height + ", texture = " + texture);
        this.virtualSurfaceTexture = texture;
        if (texture == null) {
            Scheduler.INSTANCE.runOnMainThread(new Runnable() { // from class: com.vidyo.lmi.ui.Window$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    Window.setVirtualSurfaceTexture$lambda$0(this.f$0);
                }
            });
        } else {
            Scheduler.INSTANCE.runOnMainThread(new Runnable() { // from class: com.vidyo.lmi.ui.Window$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    Window.setVirtualSurfaceTexture$lambda$1(this.f$0, width, height);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setVirtualSurfaceTexture$lambda$0(Window this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.notifySurfaceTextureDestroyedGuarded();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setVirtualSurfaceTexture$lambda$1(Window this$0, int i, int i2) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.notifySurfaceTextureAvailableGuarded(this$0.px2dp(i), this$0.px2dp(i2));
        this$0.notifySurfaceTextureSizeChangedGuarded(this$0.px2dp(i), this$0.px2dp(i2));
    }

    public final void setVirtualSurfaceTexture(int width, int height) {
        setVirtualSurfaceTexture(new SurfaceTexture(this.virtualSurfaceTextureIdCounter.incrementAndGet()), width, height);
    }

    private final int dp2px(int i) {
        return dp2px(i);
    }

    private final int dp2px(float f) {
        return MathKt.roundToInt(f * getPixelDensity());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int px2dp(int i) {
        return px2dp(i);
    }

    private final int px2dp(float f) {
        return MathKt.roundToInt(f / getPixelDensity());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateLayoutParams(int left, int top, int width, int height) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.topMargin = dp2px(top);
                marginLayoutParams.leftMargin = dp2px(left);
            }
            layoutParams.width = dp2px(width);
            layoutParams.height = dp2px(height);
        } else {
            layoutParams = null;
        }
        setLayoutParams(layoutParams);
    }

    private final float getPixelDensity() {
        return RangesKt.coerceAtLeast(getResources().getDisplayMetrics().density, 0.75f);
    }

    private final void stopCallbacks() {
        Log.d(TAG, "stopCallbacks");
        this.released = true;
        setSurfaceTextureListener(null);
    }

    private final void setContentViewOnUiThread(final Context context, final int width, final int height, final int left, final int top) {
        if (context instanceof Activity) {
            Scheduler.INSTANCE.runOnMainThreadBlocking(new Function0<Unit>() { // from class: com.vidyo.lmi.ui.Window.setContentViewOnUiThread.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    ((Activity) context).setContentView(this);
                    this.updateLayoutParams(left, top, width, height);
                }
            });
        }
    }

    private final void addViewOnUiThread(final ViewGroup parent, final int width, final int height, final int left, final int top) {
        Scheduler.INSTANCE.runOnMainThreadBlocking(new Function0<Unit>() { // from class: com.vidyo.lmi.ui.Window.addViewOnUiThread.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                parent.addView(this);
                this.updateLayoutParams(left, top, width, height);
            }
        });
    }

    private final void setVisibilityOnUiThread(final int flag) {
        Scheduler.INSTANCE.runOnMainThreadBlocking(new Function0<Unit>() { // from class: com.vidyo.lmi.ui.Window.setVisibilityOnUiThread.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Window.this.setVisibility(flag);
            }
        });
    }

    private final void setPositionOnUiThread(final int width, final int height, final int left, final int top) {
        Scheduler.INSTANCE.runOnMainThreadBlocking(new Function0<Unit>() { // from class: com.vidyo.lmi.ui.Window.setPositionOnUiThread.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Window.this.updateLayoutParams(left, top, width, height);
            }
        });
    }

    private final void removeViewOnUiThread() {
        ViewParent parent = getParent();
        final ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup == null) {
            return;
        }
        Scheduler.INSTANCE.runOnMainThreadBlocking(new Function0<Unit>() { // from class: com.vidyo.lmi.ui.Window.removeViewOnUiThread.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                viewGroup.removeView(this);
            }
        });
    }

    /* compiled from: Window.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J \u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u000e"}, d2 = {"Lcom/vidyo/lmi/ui/Window$SurfaceTextureListener;", "Landroid/view/TextureView$SurfaceTextureListener;", "(Lcom/vidyo/lmi/ui/Window;)V", "onSurfaceTextureAvailable", "", "surface", "Landroid/graphics/SurfaceTexture;", "width", "", "height", "onSurfaceTextureDestroyed", "", "onSurfaceTextureSizeChanged", "onSurfaceTextureUpdated", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class SurfaceTextureListener implements TextureView.SurfaceTextureListener {
        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surface) {
            Intrinsics.checkNotNullParameter(surface, "surface");
        }

        public SurfaceTextureListener() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surface, int width, int height) {
            Intrinsics.checkNotNullParameter(surface, "surface");
            Window window = Window.this;
            window.notifySurfaceTextureAvailableGuarded(window.px2dp(width), Window.this.px2dp(height));
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int width, int height) {
            Intrinsics.checkNotNullParameter(surface, "surface");
            Window window = Window.this;
            window.notifySurfaceTextureSizeChangedGuarded(window.px2dp(width), Window.this.px2dp(height));
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
            Intrinsics.checkNotNullParameter(surface, "surface");
            Window.this.notifySurfaceTextureDestroyedGuarded();
            return true;
        }
    }
}
