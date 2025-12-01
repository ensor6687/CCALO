package org.libsdl.app;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.hardware.Camera;
import android.media.projection.MediaProjectionManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.Environment;
import androidx.core.app.ActivityCompat;
import java.io.File;
import java.io.IOException;
import java.util.UUID;
import net.lingala.zip4j.util.InternalZipConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class PermissionActivity extends Activity {
    private static String LOG_TAG = "PermissionActivity";
    public static boolean audioRecording = false;
    public static boolean networkState = false;
    private static String permissionsRequested = "";
    public static boolean screenRecording = false;
    private static PermissionActivity singleton = null;
    public static boolean storageWrting = false;
    public static boolean videoRecording = false;

    private static boolean checkAudioRecording() {
        return false;
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            singleton = this;
            String str = "";
            if (permissionsRequested.contains("audio")) {
                str = "android.permission.RECORD_AUDIO android.permission.MODIFY_AUDIO_SETTINGS ";
            }
            if (permissionsRequested.contains("video")) {
                str = str + "android.permission.CAMERA ";
            }
            if (permissionsRequested.contains("network")) {
                str = (str + "android.permission.INTERNET ") + "android.permission.ACCESS_NETWORK_STATE ";
            }
            if (permissionsRequested.contains("storage")) {
                str = (str + "android.permission.READ_EXTERNAL_STORAGE ") + "android.permission.WRITE_EXTERNAL_STORAGE ";
            }
            if (str.length() > 0) {
                ActivityCompat.requestPermissions(this, str.split(" "), 1);
            } else if (permissionsRequested.contains("screen")) {
                checkScreenRecording();
            }
            if (permissionsRequested.contains("screen")) {
                checkScreenRecording();
            }
        } catch (Exception e) {
            Log.e(LOG_TAG, e.toString());
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        singleton = null;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        try {
            if (permissionsRequested.contains("screen")) {
                checkScreenRecording();
            } else {
                onActivityResult(0, 0, null);
            }
        } catch (Exception e) {
            Log.e(LOG_TAG, e.toString());
        }
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) throws JSONException {
        try {
            Log.e(LOG_TAG, "onActivityResult");
            if (permissionsRequested.contains("audio")) {
                audioRecording = checkAudioRecording();
            }
            if (permissionsRequested.contains("video")) {
                videoRecording = checkVideoRecording();
            }
            if (permissionsRequested.contains("screen")) {
                screenRecording = intent != null;
            }
            if (permissionsRequested.contains("storage")) {
                storageWrting = checkStorageWrting();
            }
            if (permissionsRequested.contains("network")) {
                boolean zCheckNetworking = checkNetworking();
                networkState = zCheckNetworking;
                if (zCheckNetworking) {
                    networkState = checkNetworkState();
                }
            }
            Log.e(LOG_TAG, "AudioRecording  = " + audioRecording);
            Log.e(LOG_TAG, "VideoRecording  = " + videoRecording);
            Log.e(LOG_TAG, "ScreenRecording = " + screenRecording);
            Log.e(LOG_TAG, "StorageWrting   = " + storageWrting);
            Log.e(LOG_TAG, "networkState    = " + networkState);
            if (SDLActivity.callEventListener != null) {
                JSONObject jSONObject = new JSONObject("{}");
                jSONObject.put("msgtype", "EventPermissionsRequested");
                jSONObject.put("audio", audioRecording ? 1 : 0);
                jSONObject.put("video", videoRecording ? 1 : 0);
                jSONObject.put("screen", screenRecording ? 1 : 0);
                jSONObject.put("storage", storageWrting ? 1 : 0);
                jSONObject.put("network", networkState ? 1 : 0);
                SDLActivity.callEventListener.onMessage(jSONObject.toString());
            }
            finish();
        } catch (Exception e) {
            Log.e(LOG_TAG, e.toString());
        }
    }

    private static void checkScreenRecording() {
        try {
            singleton.startActivityForResult(((MediaProjectionManager) singleton.getSystemService("media_projection")).createScreenCaptureIntent(), 0);
        } catch (Exception e) {
            Log.e(LOG_TAG, e.toString());
        }
    }

    private static boolean checkVideoRecording() {
        boolean z = false;
        try {
            Camera cameraOpen = Camera.open();
            if (cameraOpen == null) {
                return false;
            }
            z = true;
            cameraOpen.release();
            return true;
        } catch (Exception e) {
            Log.e(LOG_TAG, e.toString());
            return z;
        }
    }

    private static boolean checkStorageWrting() throws IOException {
        try {
            File file = new File(Environment.getExternalStorageDirectory().getAbsolutePath() + InternalZipConstants.ZIP_FILE_SEPARATOR + UUID.randomUUID().toString() + ".db");
            file.getParentFile().mkdirs();
            file.createNewFile();
            file.delete();
            return true;
        } catch (Exception e) {
            Log.e(LOG_TAG, e.toString());
            return false;
        }
    }

    public static boolean checkNetworking() {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) singleton.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                return activeNetworkInfo.isAvailable();
            }
            return false;
        } catch (Exception e) {
            Log.e(LOG_TAG, e.toString());
            return false;
        }
    }

    public static boolean checkNetworkState() {
        try {
            return Runtime.getRuntime().exec("ping -w 1 baidu.com").waitFor() == 0;
        } catch (Exception e) {
            Log.e(LOG_TAG, e.toString());
            return false;
        }
    }

    public static void RequestPermissions(Activity activity, String str) {
        try {
            permissionsRequested = str;
            Intent intent = new Intent();
            intent.setClass(activity, PermissionActivity.class);
            PendingIntent.getActivity(activity, 0, intent, 0).send();
        } catch (Exception e) {
            Log.e(LOG_TAG, e.toString());
        }
    }
}
