package com.citronium.zbarcdvplugin.zbar;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.hardware.Camera;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.FrameLayout;
import com.citronium.zbarcdvplugin.ScannerFragment;
import com.citronium.zbarcdvplugin.core.BarcodeScannerView;
import com.citronium.zbarcdvplugin.core.CameraPreview;
import com.citronium.zbarcdvplugin.core.DisplayUtils;
import com.citronium.zbarcdvplugin.core.ViewFinderView;
import com.silkimen.http.HttpRequest;
import java.io.UnsupportedEncodingException;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import net.sourceforge.zbar.Image;
import net.sourceforge.zbar.ImageScanner;
import net.sourceforge.zbar.Symbol;
import net.sourceforge.zbar.SymbolSet;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class ZBarScannerView extends BarcodeScannerView {
    private boolean isScanPaused;
    private Activity mActivity;
    private List<BarcodeFormat> mFormats;
    private ResultHandler mResultHandler;
    private ImageScanner mScanner;

    public interface ResultHandler {
        void cancel(String str);

        void handleResult(Result result);
    }

    public void addCustomLayout() {
    }

    static {
        System.loadLibrary("iconv");
    }

    public ZBarScannerView(Context context, int i, int i2, int i3, int i4, String str, Activity activity) throws IllegalArgumentException {
        super(context, i, i2, i3, i4, str);
        this.isScanPaused = false;
        if (this.mViewFinderView != null) {
            this.mViewFinderView.setActivity(activity);
            this.mViewFinderView.setZBarScannerView(this);
        }
        this.mActivity = activity;
        setupScanner();
    }

    public ZBarScannerView(Context context, AttributeSet attributeSet) throws IllegalArgumentException {
        super(context, attributeSet);
        this.isScanPaused = false;
        setupScanner();
    }

    public void setFormats(List<BarcodeFormat> list) throws IllegalArgumentException {
        this.mFormats = list;
        setupScanner();
    }

    public void setResultHandler(ResultHandler resultHandler) {
        this.mResultHandler = resultHandler;
    }

    public Collection<BarcodeFormat> getFormats() {
        List<BarcodeFormat> list = this.mFormats;
        return list == null ? BarcodeFormat.ALL_FORMATS : list;
    }

    public void setupScanner() throws IllegalArgumentException {
        ImageScanner imageScanner = new ImageScanner();
        this.mScanner = imageScanner;
        imageScanner.setConfig(0, 256, 1);
        this.mScanner.setConfig(0, 257, 1);
        this.mScanner.setConfig(0, 0, 0);
        Iterator<BarcodeFormat> it2 = getFormats().iterator();
        while (it2.hasNext()) {
            this.mScanner.setConfig(it2.next().getId(), 0, 1);
        }
    }

    @Override // com.citronium.zbarcdvplugin.core.BarcodeScannerView
    public void setupLayout() {
        this.mPreview = new CameraPreview(getContext(), getFrameX(), getFrameY(), getFrameWidth(), getFrameHeight());
        this.mViewFinderView = new ViewFinderView(getContext(), getFrameX(), getFrameY(), getFrameWidth(), getFrameHeight(), this.scanMode);
        this.mViewFinderView.setZBarScannerView(this);
        if (this.mActivity != null) {
            this.mViewFinderView.setActivity(this.mActivity);
        }
        if (getFrameWidth() > getFrameHeight()) {
            setLayoutParams(new FrameLayout.LayoutParams(getFrameWidth(), getFrameWidth()));
        } else {
            setLayoutParams(new FrameLayout.LayoutParams(getFrameWidth(), getFrameHeight()));
        }
        addView(this.mPreview);
        addView(this.mViewFinderView);
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) {
        boolean z = DisplayUtils.getScreenOrientation(getContext()) == 1;
        try {
            Camera.Size previewSize = camera.getParameters().getPreviewSize();
            int i = previewSize.width;
            int i2 = previewSize.height;
            Rect framingRectInPreview = z ? getFramingRectInPreview(i2, i) : getFramingRectInPreview(i, i2);
            if (z) {
                byte[] bArr2 = new byte[bArr.length];
                for (int i3 = 0; i3 < i2; i3++) {
                    for (int i4 = 0; i4 < i; i4++) {
                        bArr2[(((i4 * i2) + i2) - i3) - 1] = bArr[(i3 * i) + i4];
                    }
                }
                bArr = bArr2;
                i = i2;
                i2 = i;
            }
            Image image = new Image(i, i2, "Y800");
            image.setData(bArr);
            if (ScannerFragment.SCAN_MODE_BAR.equals(this.scanMode)) {
                image.setCrop(framingRectInPreview.left, framingRectInPreview.top, framingRectInPreview.width(), framingRectInPreview.height());
            }
            if ((this.isScanPaused ? 0 : this.mScanner.scanImage(image)) != 0 && this.mResultHandler != null) {
                SymbolSet results = this.mScanner.getResults();
                Result result = new Result();
                Iterator<Symbol> it2 = results.iterator();
                if (it2.hasNext()) {
                    Symbol next = it2.next();
                    String data = next.getData();
                    if (data == null) {
                        data = null;
                    } else {
                        try {
                            data = new String(data.getBytes("sjis"), HttpRequest.CHARSET_UTF8);
                        } catch (UnsupportedEncodingException e) {
                            e.printStackTrace();
                        }
                    }
                    if (data.indexOf(65533) >= 0) {
                        data = next.getData();
                    }
                    result.setContents(data);
                    result.setBarcodeFormat(BarcodeFormat.getFormatById(next.getType()));
                }
                this.mResultHandler.handleResult(result);
                setPauseScan(true);
            }
            if (camera == null || !this.mPreview.isPreviewing()) {
                return;
            }
            camera.setOneShotPreviewCallback(this);
        } catch (Exception unused) {
            Log.e("ZBar", "Failed to get camera parameters");
        }
    }

    public void setScanMode(String str) {
        this.scanMode = str;
    }

    public String getScanMode() {
        return this.scanMode;
    }

    public void setPauseScan(boolean z) {
        this.isScanPaused = z;
    }

    public boolean isScanPaused() {
        return this.isScanPaused;
    }

    public void removeViewFinderView() {
        removeView(this.mViewFinderView);
    }

    public void addViewFinderView() {
        if (this.mViewFinderView.getParent() == null) {
            addView(this.mViewFinderView);
        }
    }
}
