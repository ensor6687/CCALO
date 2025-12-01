package com.citronium.zbarcdvplugin;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.citronium.zbarcdvplugin.zbar.Result;
import com.citronium.zbarcdvplugin.zbar.ZBarScannerView;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.PluginResult;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class ScannerFragment extends Fragment implements ZBarScannerView.ResultHandler {
    public static String CODE = "code";
    public static int REQUEST_CODE = 1;
    public static String SCAN_MODE = "scan_mode";
    public static String SCAN_MODE_BAR = "bar_code";
    public static String SCAN_MODE_NEW_QR = "new_qr_code";
    public static String SCAN_MODE_QR = "qr_code";
    private CallbackContext cbContext;
    private int height;
    private boolean inBackground = false;
    private Activity mActivity;
    private ZBarScannerView mScannerView;
    private String scanMode;
    private int width;
    private int x;
    private int y;

    @Override // com.citronium.zbarcdvplugin.zbar.ZBarScannerView.ResultHandler
    public void cancel(String str) {
    }

    public ScannerFragment(Activity activity) {
        this.mActivity = activity;
    }

    @Override // android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // android.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        createScannerView();
    }

    private void createScannerView() {
        this.mScannerView = new ZBarScannerView(getActivity().getApplicationContext(), getX(), getY(), getWidth(), getHeight(), this.scanMode, this.mActivity);
        Log.d("TAG", "-- fragment on attach: " + this.scanMode);
        this.mScannerView.startCamera();
    }

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Log.d("EBMW", "--- on create view");
        if (this.mScannerView == null) {
            Log.d("EBMW", "mScannerView is null, re-create");
            createScannerView();
        }
        FrameLayout frameLayout = new FrameLayout(getActivity().getApplicationContext());
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(getWidth(), getHeight(), 48));
        frameLayout.setX(getX());
        frameLayout.setY(getY());
        frameLayout.addView(this.mScannerView);
        return frameLayout;
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        Log.d("TAG", "--- on resume");
        this.mScannerView.setResultHandler(this);
    }

    @Override // android.app.Fragment
    public void onPause() {
        super.onPause();
        Log.d("TAG", "--- on pause");
        this.inBackground = true;
    }

    @Override // com.citronium.zbarcdvplugin.zbar.ZBarScannerView.ResultHandler
    public void handleResult(Result result) {
        pauseScanner();
        Log.v("scan", result.getContents());
        Log.v("scan", result.getBarcodeFormat().getName());
        PluginResult pluginResult = new PluginResult(PluginResult.Status.OK, result.getContents());
        pluginResult.setKeepCallback(true);
        this.cbContext.sendPluginResult(pluginResult);
    }

    public void stopScanner() {
        this.mScannerView.stopCamera();
    }

    public void reStartScanner() {
        ZBarScannerView zBarScannerView = this.mScannerView;
        if (zBarScannerView == null || !zBarScannerView.isScanPaused()) {
            return;
        }
        this.mScannerView.setPauseScan(false);
        this.mScannerView.setResultHandler(this);
        getActivity().runOnUiThread(new Runnable() { // from class: com.citronium.zbarcdvplugin.ScannerFragment.1
            @Override // java.lang.Runnable
            public void run() {
                ScannerFragment.this.mScannerView.addViewFinderView();
            }
        });
    }

    public void pauseScanner() {
        getActivity().runOnUiThread(new Runnable() { // from class: com.citronium.zbarcdvplugin.ScannerFragment.2
            @Override // java.lang.Runnable
            public void run() {
                ScannerFragment.this.mScannerView.setPauseScan(true);
                ScannerFragment.this.mScannerView.removeViewFinderView();
            }
        });
    }

    public boolean isInBackground() {
        return this.inBackground;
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

    public void setX(int i) {
        this.x = i;
    }

    public int getX() {
        return this.x;
    }

    public void setY(int i) {
        this.y = i;
    }

    public int getY() {
        return this.y;
    }

    public void setScanMode(String str) {
        this.scanMode = str;
    }

    public String getScanMode() {
        return this.scanMode;
    }

    public void setCallbackContext(CallbackContext callbackContext) {
        this.cbContext = callbackContext;
    }

    public boolean flashAvailable() {
        return this.mScannerView.checkFlash();
    }

    public void flashOn() {
        this.mScannerView.setFlash(true);
    }

    public void flashOff() {
        this.mScannerView.setFlash(false);
    }
}
