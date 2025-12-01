package org.libsdl.app;

import android.app.Activity;
import android.os.Bundle;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class TipsActivity extends Activity {
    public static String LOG_TAG = "WebRTC";
    public static Runtime runtime = null;
    public static TipsActivity singleton = null;
    public static ConcurrentLinkedQueue<TipsLine> tipsLines = new ConcurrentLinkedQueue<>();
    private TipsView tipsView;

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (singleton != null) {
            finish();
            return;
        }
        singleton = this;
        TipsView tipsView = new TipsView(getBaseContext());
        this.tipsView = tipsView;
        tipsView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        setContentView(this.tipsView);
    }

    @Override // android.app.Activity
    public boolean onTouchEvent(MotionEvent motionEvent) throws JSONException {
        Log.e(LOG_TAG, "------------------------" + motionEvent.toString());
        SDLActivity.singleton.onTouch(null, motionEvent);
        return true;
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        singleton = null;
        tipsLines.clear();
        super.onDestroy();
    }
}
