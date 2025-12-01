package org.libsdl.app;

import android.app.Activity;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class WaitingActivity extends Activity {
    static WebView mWebView = null;
    static WaitingActivity singleton = null;

    public class JsInterface {
        private JsInterface() {
        }

        @JavascriptInterface
        public void xchat(String str) {
            android.util.Log.e("WaitingActivity", "JavascriptInterface " + str);
            WaitingActivity.this.onBackPressed();
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_waiting);
        singleton = this;
        WebView webView = (WebView) findViewById(R.id.webView1);
        mWebView = webView;
        webView.addJavascriptInterface(new JsInterface(), "AndroidWebView");
        mWebView.setScrollBarStyle(0);
        mWebView.setHorizontalScrollBarEnabled(false);
        mWebView.setVerticalScrollBarEnabled(false);
        mWebView.getSettings().setJavaScriptEnabled(true);
        mWebView.getSettings().setUseWideViewPort(true);
        mWebView.getSettings().setLoadWithOverviewMode(true);
        mWebView.getSettings().setTextSize(WebSettings.TextSize.NORMAL);
        mWebView.loadUrl("file:///android_asset/waiting.html");
        mWebView.setOnLongClickListener(new View.OnLongClickListener() { // from class: org.libsdl.app.WaitingActivity.1
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                return true;
            }
        });
        mWebView.setOnTouchListener(new View.OnTouchListener() { // from class: org.libsdl.app.WaitingActivity.2
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return motionEvent.getAction() == 2;
            }
        });
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        singleton = null;
    }

    public static void closeWindow() {
        WaitingActivity waitingActivity = singleton;
        if (waitingActivity != null) {
            waitingActivity.finish();
            singleton = null;
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        android.util.Log.e("WaitingActivity", "onBackPressed");
        closeWindow();
        SDLActivity.closeWindow();
    }

    public static void execJavaScript(final String str) {
        if (singleton == null || mWebView == null || SDLActivity.parentActivity == null) {
            return;
        }
        singleton.runOnUiThread(new Runnable() { // from class: org.libsdl.app.WaitingActivity.3
            @Override // java.lang.Runnable
            public void run() {
                WaitingActivity.mWebView.loadUrl(str);
            }
        });
    }
}
