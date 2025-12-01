package org.pushandplay.cordova.apprate;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.review.ReviewInfo;
import com.google.android.play.core.review.ReviewManager;
import com.google.android.play.core.review.ReviewManagerFactory;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaPlugin;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class AppRate extends CordovaPlugin {
    public static final String TAG = "AppRate";
    public static final Object semaphore = new Object();
    private ReviewManager manager;

    @Override // org.apache.cordova.CordovaPlugin
    protected void pluginInitialize() {
        try {
            this.manager = ReviewManagerFactory.create(this.f221cordova.getActivity());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // org.apache.cordova.CordovaPlugin
    public boolean execute(String str, JSONArray jSONArray, CallbackContext callbackContext) throws JSONException, PackageManager.NameNotFoundException {
        try {
            PackageManager packageManager = this.f221cordova.getActivity().getPackageManager();
            if (str.equals("getAppVersion")) {
                callbackContext.success(packageManager.getPackageInfo(this.f221cordova.getActivity().getPackageName(), 0).versionName);
                return true;
            }
            if (str.equals("getAppTitle")) {
                ApplicationInfo applicationInfo = packageManager.getApplicationInfo(this.f221cordova.getActivity().getApplicationContext().getApplicationInfo().packageName, 0);
                callbackContext.success((String) (applicationInfo != null ? packageManager.getApplicationLabel(applicationInfo) : "Unknown"));
                return true;
            }
            if (!"launchAndroidReview".equals(str)) {
                return false;
            }
            this.manager.requestReviewFlow().addOnCompleteListener(new OnCompleteListener() { // from class: org.pushandplay.cordova.apprate.AppRate$$ExternalSyntheticLambda1
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    this.f$0.lambda$execute$1(task);
                }
            });
            callbackContext.success("");
            return true;
        } catch (Exception e) {
            Log.e(TAG, "Exception: ", e);
            callbackContext.success("N/A");
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$execute$1(final Task task) {
        Log.i(TAG, "requestReviewFlow: " + task.isComplete());
        if (task.isSuccessful()) {
            this.manager.launchReviewFlow(this.f221cordova.getActivity(), (ReviewInfo) task.getResult()).addOnCompleteListener(new OnCompleteListener() { // from class: org.pushandplay.cordova.apprate.AppRate$$ExternalSyntheticLambda0
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task2) {
                    Log.i(AppRate.TAG, "--> launchReviewFlow addOnCompleteListener: " + task.isComplete());
                }
            });
        } else {
            Log.e(TAG, "launchReviewFlow complete failed: ", task.getException());
        }
    }
}
