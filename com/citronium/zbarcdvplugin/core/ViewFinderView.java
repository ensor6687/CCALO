package com.citronium.zbarcdvplugin.core;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.InputDeviceCompat;
import com.adobe.phonegap.push.PushConstants;
import com.citronium.zbarcdvplugin.ScannerFragment;
import com.citronium.zbarcdvplugin.zbar.ZBarScannerView;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class ViewFinderView extends View {
    private static final long ANIMATION_DELAY = 800;
    private static final int[] SCANNER_ALPHA = {0, 64, 128, 192, 255, 192, 128, 64};
    private static final String TAG = "ViewFinderView";
    private String PACKAGE_NAME;
    private boolean flashStatus;
    private int height;
    private Activity mActivity;
    private Rect mFramingRect;
    private ZBarScannerView mZBarScannerView;
    private Rect outerRect;
    private String scanMode;
    private int scannerAlpha;
    private int width;
    private int x;
    private int y;

    private static int findDesiredDimensionInRange(float f, int i, int i2, int i3) {
        int i4 = (int) (f * i);
        return i4 < i2 ? i2 : i4 > i3 ? i3 : i4;
    }

    private void init(Context context) {
        this.PACKAGE_NAME = context.getPackageName();
    }

    public ViewFinderView(Context context, int i, int i2, int i3, int i4, String str) {
        super(context);
        this.flashStatus = false;
        this.outerRect = null;
        init(context);
        this.x = i;
        this.y = i2;
        this.width = i3;
        this.height = i4;
        this.scanMode = str;
    }

    public void setZBarScannerView(ZBarScannerView zBarScannerView) {
        this.mZBarScannerView = zBarScannerView;
    }

    public void setActivity(Activity activity) {
        this.mActivity = activity;
    }

    public ViewFinderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.flashStatus = false;
        this.outerRect = null;
        init(context);
    }

    public void setupViewFinder() {
        initFramingRect();
        invalidate();
    }

    public Rect getFramingRect() {
        return this.mFramingRect;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) throws Resources.NotFoundException {
        if (this.mFramingRect == null) {
            return;
        }
        if (ScannerFragment.SCAN_MODE_BAR.equals(this.scanMode)) {
            drawLaser(canvas);
        } else if (ScannerFragment.SCAN_MODE_NEW_QR.equals(this.scanMode)) {
            drawNewQRCode(canvas);
        } else {
            drawOuterMask(canvas);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if ((motionEvent.getAction() & 255) == 0 && ScannerFragment.SCAN_MODE_NEW_QR.equals(this.scanMode) && motionEvent.getX() > (this.width / 2) - 40 && motionEvent.getX() < (this.width / 2) + 40 && motionEvent.getY() > this.outerRect.bottom + 50 && motionEvent.getY() < this.outerRect.bottom + 130) {
            boolean z = !this.flashStatus;
            this.flashStatus = z;
            ZBarScannerView zBarScannerView = this.mZBarScannerView;
            if (zBarScannerView != null) {
                zBarScannerView.setFlash(z);
            }
            invalidate();
        }
        return true;
    }

    public void drawViewFinderMask(Canvas canvas, Rect rect, int i, int i2) {
        Paint paint = new Paint();
        paint.setColor(-12303292);
        paint.setAlpha(130);
        float f = i;
        canvas.drawRect(0.0f, 0.0f, f, rect.top, paint);
        float f2 = i2;
        canvas.drawRect(0.0f, rect.top, rect.left, f2, paint);
        canvas.drawRect(rect.left, rect.bottom, f, f2, paint);
        canvas.drawRect(rect.right, rect.top, f, rect.bottom, paint);
    }

    public void drawNewQRCode(Canvas canvas) throws Resources.NotFoundException {
        Point point = new Point();
        point.set(this.width, this.height);
        int scanAreaWidth = getScanAreaWidth(getContext(), point);
        getScanAreaHeight(getContext(), point);
        double d = scanAreaWidth;
        int i = (int) (0.08d * d);
        int i2 = (int) (0.12d * d);
        double d2 = d * 0.84d;
        Rect rect = new Rect(i, i2, (int) (i + d2), (int) (i2 + d2));
        this.outerRect = rect;
        drawViewFinderMask(canvas, rect, this.width, this.height);
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        paint.setStrokeWidth(10.0f);
        canvas.drawRoundRect(new RectF(this.outerRect.left, this.outerRect.top, this.outerRect.right, this.outerRect.bottom), 10.0f, 10.0f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        canvas.drawRect(this.outerRect.left + 100, this.outerRect.top, this.outerRect.right - 100, this.outerRect.top + 6, paint);
        canvas.drawRect(this.outerRect.left, this.outerRect.top + 100, this.outerRect.left + 6, this.outerRect.bottom - 100, paint);
        canvas.drawRect(this.outerRect.left + 100, this.outerRect.bottom - 6, this.outerRect.right - 100, this.outerRect.bottom, paint);
        canvas.drawRect(this.outerRect.right - 6, this.outerRect.top + 100, this.outerRect.right, this.outerRect.bottom - 100, paint);
        Paint paint2 = new Paint();
        paint2.setColor(-12303292);
        paint2.setAlpha(130);
        canvas.drawRect(this.outerRect.left + 100, this.outerRect.top - 5, this.outerRect.right - 100, this.outerRect.top + 5, paint2);
        canvas.drawRect(this.outerRect.left - 5, this.outerRect.top + 100, this.outerRect.left + 5, this.outerRect.bottom - 100, paint2);
        canvas.drawRect(this.outerRect.left + 100, this.outerRect.bottom - 5, this.outerRect.right - 100, this.outerRect.bottom + 5, paint2);
        canvas.drawRect(this.outerRect.right - 5, this.outerRect.top + 100, this.outerRect.right + 5, this.outerRect.bottom - 100, paint2);
        paint.setXfermode(null);
        paint.setStyle(Paint.Style.FILL);
        canvas.drawCircle(this.outerRect.left + 95, this.outerRect.top, 5.0f, paint);
        canvas.drawCircle(this.outerRect.right - 95, this.outerRect.top, 5.0f, paint);
        canvas.drawCircle(this.outerRect.left, this.outerRect.top + 95, 5.0f, paint);
        canvas.drawCircle(this.outerRect.left, this.outerRect.bottom - 95, 5.0f, paint);
        canvas.drawCircle(this.outerRect.left + 95, this.outerRect.bottom, 5.0f, paint);
        canvas.drawCircle(this.outerRect.right - 95, this.outerRect.bottom, 5.0f, paint);
        canvas.drawCircle(this.outerRect.right, this.outerRect.top + 95, 5.0f, paint);
        canvas.drawCircle(this.outerRect.right, this.outerRect.bottom - 95, 5.0f, paint);
        int resourceID = this.flashStatus ? getResourceID("flash_icon_on") : getResourceID("flash_icon_off");
        if (resourceID != 0) {
            Drawable drawable = getResources().getDrawable(resourceID);
            drawable.setBounds((this.width / 2) - 60, this.outerRect.bottom + 30, (this.width / 2) + 60, this.outerRect.bottom + 150);
            drawable.draw(canvas);
        }
    }

    private int getResourceID(String str) {
        Activity activity = this.mActivity;
        if (activity != null) {
            return activity.getResources().getIdentifier(str, PushConstants.DRAWABLE, this.mActivity.getPackageName());
        }
        return 0;
    }

    public void drawOuterMask(Canvas canvas) {
        Point point = new Point();
        point.set(this.width, this.height);
        int scanAreaWidth = getScanAreaWidth(getContext(), point);
        int scanAreaHeight = getScanAreaHeight(getContext(), point);
        int i = (point.x - scanAreaWidth) / 2;
        int i2 = (point.y - scanAreaHeight) / 2;
        Rect rect = new Rect((scanAreaWidth * 20) / 100, (point.y * 20) / 100, (scanAreaWidth * 80) / 100, (point.y * 80) / 100);
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(InputDeviceCompat.SOURCE_ANY);
        paint.setStrokeWidth(4.0f);
        canvas.drawRect(rect.left, rect.top, rect.left + 50, rect.top + 2, paint);
        canvas.drawRect(rect.left, rect.top, rect.left + 2, rect.top + 50, paint);
        canvas.drawRect(rect.left, rect.bottom - 2, rect.left + 50, rect.bottom, paint);
        canvas.drawRect(rect.left, rect.bottom - 50, rect.left + 2, rect.bottom, paint);
        canvas.drawRect(rect.right - 50, rect.top, rect.right, rect.top + 2, paint);
        canvas.drawRect(rect.right - 2, rect.top, rect.right, rect.top + 50, paint);
        canvas.drawRect(rect.right - 50, rect.bottom - 2, rect.right, rect.bottom, paint);
        canvas.drawRect(rect.right - 2, rect.bottom - 50, rect.right, rect.bottom, paint);
    }

    public void drawLaser(Canvas canvas) {
        Paint paint = new Paint();
        paint.setColor(SupportMenu.CATEGORY_MASK);
        paint.setStyle(Paint.Style.FILL);
        this.scannerAlpha = (this.scannerAlpha + 1) % SCANNER_ALPHA.length;
        Point point = new Point();
        point.set(this.width, this.height);
        int i = point.y / 2;
        canvas.drawRect(this.mFramingRect.left, i - 5, this.mFramingRect.right, i + 5, paint);
    }

    public synchronized void initFramingRect() {
        int i;
        int i2;
        int i3;
        Point point = new Point();
        point.set(this.width, this.height);
        int scanAreaWidth = getScanAreaWidth(getContext(), point);
        int scanAreaHeight = getScanAreaHeight(getContext(), point);
        int i4 = (point.x - scanAreaWidth) / 2;
        int i5 = (point.y - scanAreaHeight) / 2;
        if (ScannerFragment.SCAN_MODE_BAR.equals(this.scanMode)) {
            i2 = (point.y * 45) / 100;
            i3 = (point.y * 55) / 100;
            i = 0;
        } else {
            i = (scanAreaWidth * 15) / 100;
            scanAreaWidth = (scanAreaWidth * 85) / 100;
            i2 = (point.y * 30) / 100;
            i3 = (point.y * 70) / 100;
        }
        this.mFramingRect = new Rect(i, i2, scanAreaWidth, i3);
    }

    public static int getScanAreaWidth(Context context, Point point) {
        int screenOrientation = DisplayUtils.getScreenOrientation(context);
        double d = point.x;
        if (screenOrientation != 1) {
            d = (point.x * 2) / 3;
        }
        return (int) d;
    }

    public static int getScanAreaHeight(Context context, Point point) {
        return (int) ((DisplayUtils.getScreenOrientation(context) != 1 ? point.y : point.x) * 0.2d);
    }
}
