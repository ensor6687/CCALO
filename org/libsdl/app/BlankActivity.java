package org.libsdl.app;

import android.app.Activity;
import android.os.Bundle;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class BlankActivity extends Activity {
    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        Log.e("BlankActivity", "onCreate");
        super.onCreate(bundle);
        finish();
    }
}
