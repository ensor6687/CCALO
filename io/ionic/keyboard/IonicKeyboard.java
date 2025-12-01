package io.ionic.keyboard;

import android.R;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import androidx.exifinterface.media.ExifInterface;
import com.adobe.phonegap.push.PushConstants;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaInterface;
import org.apache.cordova.CordovaPlugin;
import org.apache.cordova.CordovaWebView;
import org.apache.cordova.PluginResult;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class IonicKeyboard extends CordovaPlugin {
    private FrameLayout.LayoutParams frameLayoutParams;
    private View mChildOfContent;
    private int usableHeightPrevious;
    private int statusBarHeight = 0;
    private boolean hasVirtualNavigationBar = false;

    @Override // org.apache.cordova.CordovaPlugin
    public void initialize(CordovaInterface cordovaInterface, CordovaWebView cordovaWebView) {
        super.initialize(cordovaInterface, cordovaWebView);
    }

    @Override // org.apache.cordova.CordovaPlugin
    public boolean execute(String str, JSONArray jSONArray, final CallbackContext callbackContext) throws JSONException {
        if ("close".equals(str)) {
            this.f221cordova.getThreadPool().execute(new Runnable() { // from class: io.ionic.keyboard.IonicKeyboard.1
                @Override // java.lang.Runnable
                public void run() {
                    InputMethodManager inputMethodManager = (InputMethodManager) IonicKeyboard.this.f221cordova.getActivity().getSystemService("input_method");
                    View currentFocus = IonicKeyboard.this.f221cordova.getActivity().getCurrentFocus();
                    if (currentFocus == null) {
                        callbackContext.error("No current focus");
                    } else {
                        inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 2);
                        callbackContext.success();
                    }
                }
            });
            return true;
        }
        if ("show".equals(str)) {
            this.f221cordova.getThreadPool().execute(new Runnable() { // from class: io.ionic.keyboard.IonicKeyboard.2
                @Override // java.lang.Runnable
                public void run() {
                    ((InputMethodManager) IonicKeyboard.this.f221cordova.getActivity().getSystemService("input_method")).toggleSoftInput(0, 1);
                    callbackContext.success();
                }
            });
            return true;
        }
        if (!PushConstants.INITIALIZE.equals(str)) {
            return false;
        }
        this.f221cordova.getThreadPool().execute(new Runnable() { // from class: io.ionic.keyboard.IonicKeyboard.3
            @Override // java.lang.Runnable
            public void run() {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                IonicKeyboard.this.f221cordova.getActivity().getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
                final float f = displayMetrics.density;
                FrameLayout frameLayout = (FrameLayout) IonicKeyboard.this.f221cordova.getActivity().findViewById(R.id.content);
                final View rootView = IonicKeyboard.this.f221cordova.getActivity().getWindow().getDecorView().findViewById(R.id.content).getRootView();
                ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: io.ionic.keyboard.IonicKeyboard.3.1
                    int previousHeightDiff = 0;

                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public void onGlobalLayout() {
                        if (IonicKeyboard.this.preferences.getBoolean("resizeOnFullScreen", false)) {
                            possiblyResizeChildOfContent();
                        }
                        Rect rect = new Rect();
                        rootView.getWindowVisibleDisplayFrame(rect);
                        rootView.getRootView().getHeight();
                        int i = rect.bottom;
                        IonicKeyboard.this.f221cordova.getActivity().getWindowManager().getDefaultDisplay().getSize(new Point());
                        int i2 = (int) ((r0.y - i) / f);
                        if (i2 > 100 && i2 != this.previousHeightDiff) {
                            PluginResult pluginResult = new PluginResult(PluginResult.Status.OK, ExifInterface.LATITUDE_SOUTH + Integer.toString(i2));
                            pluginResult.setKeepCallback(true);
                            callbackContext.sendPluginResult(pluginResult);
                        } else {
                            int i3 = this.previousHeightDiff;
                            if (i2 != i3 && i3 - i2 > 100) {
                                PluginResult pluginResult2 = new PluginResult(PluginResult.Status.OK, "H");
                                pluginResult2.setKeepCallback(true);
                                callbackContext.sendPluginResult(pluginResult2);
                            }
                        }
                        this.previousHeightDiff = i2;
                    }

                    private void possiblyResizeChildOfContent() {
                        int iComputeUsableHeight = computeUsableHeight();
                        if (iComputeUsableHeight != IonicKeyboard.this.usableHeightPrevious) {
                            int height = IonicKeyboard.this.mChildOfContent.getRootView().getHeight();
                            int i = height - iComputeUsableHeight;
                            if (IonicKeyboard.this.isLayoutFullScreenAndStable()) {
                                if (i > height / 4) {
                                    IonicKeyboard.this.frameLayoutParams.height = (height - i) + IonicKeyboard.this.statusBarHeight;
                                } else {
                                    IonicKeyboard.this.frameLayoutParams.height = height - (IonicKeyboard.this.hasVirtualNavigationBar ? IonicKeyboard.this.getVirtualNavigationBarHeight() : 0);
                                }
                            } else {
                                IonicKeyboard.this.frameLayoutParams.height = -1;
                            }
                            IonicKeyboard.this.mChildOfContent.requestLayout();
                            IonicKeyboard.this.usableHeightPrevious = iComputeUsableHeight;
                        }
                    }

                    private int computeUsableHeight() {
                        Rect rect = new Rect();
                        IonicKeyboard.this.mChildOfContent.getWindowVisibleDisplayFrame(rect);
                        return rect.bottom - rect.top;
                    }
                };
                IonicKeyboard ionicKeyboard = IonicKeyboard.this;
                ionicKeyboard.statusBarHeight = ionicKeyboard.getStatusBarHeight();
                IonicKeyboard ionicKeyboard2 = IonicKeyboard.this;
                ionicKeyboard2.hasVirtualNavigationBar = ionicKeyboard2.hasVirtualNavigationBar();
                IonicKeyboard.this.mChildOfContent = frameLayout.getChildAt(0);
                rootView.getViewTreeObserver().addOnGlobalLayoutListener(onGlobalLayoutListener);
                IonicKeyboard ionicKeyboard3 = IonicKeyboard.this;
                ionicKeyboard3.frameLayoutParams = (FrameLayout.LayoutParams) ionicKeyboard3.mChildOfContent.getLayoutParams();
                PluginResult pluginResult = new PluginResult(PluginResult.Status.OK);
                pluginResult.setKeepCallback(true);
                callbackContext.sendPluginResult(pluginResult);
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getStatusBarHeight() {
        Rect rect = new Rect();
        this.f221cordova.getActivity().getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        return rect.top;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean hasVirtualNavigationBar() {
        Display defaultDisplay = this.f221cordova.getActivity().getWindowManager().getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getRealMetrics(displayMetrics);
        int i = displayMetrics.heightPixels;
        int i2 = displayMetrics.widthPixels;
        DisplayMetrics displayMetrics2 = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics2);
        return i2 - displayMetrics2.widthPixels > 0 || i - displayMetrics2.heightPixels > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getVirtualNavigationBarHeight() {
        Resources resources = this.f221cordova.getContext().getResources();
        int identifier = resources.getIdentifier("navigation_bar_height", "dimen", PushConstants.ANDROID);
        if (identifier > 0) {
            return resources.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isLayoutFullScreenAndStable() {
        return this.mChildOfContent.getWindowSystemUiVisibility() >= 1280;
    }
}
