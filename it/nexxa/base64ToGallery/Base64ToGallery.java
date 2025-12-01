package it.nexxa.base64ToGallery;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Base64;
import android.util.Log;
import androidx.core.os.BuildCompat;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Calendar;
import java.util.Objects;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaPlugin;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class Base64ToGallery extends CordovaPlugin {
    public static final String EMPTY_STR = "";

    @Override // org.apache.cordova.CordovaPlugin
    public boolean execute(String str, JSONArray jSONArray, CallbackContext callbackContext) throws JSONException, IOException {
        String strOptString = jSONArray.optString(0);
        String strOptString2 = jSONArray.optString(1);
        boolean zOptBoolean = jSONArray.optBoolean(2);
        if (strOptString.equals("")) {
            callbackContext.error("invalidData");
        }
        byte[] bArrDecode = Base64.decode(strOptString, 0);
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
        if (bitmapDecodeByteArray == null) {
            callbackContext.error("invalidData");
        } else {
            savePhoto(bitmapDecodeByteArray, strOptString2, callbackContext, zOptBoolean);
            callbackContext.success("created");
        }
        return true;
    }

    private void savePhoto(Bitmap bitmap, String str, CallbackContext callbackContext, boolean z) throws IOException {
        OutputStream outputStreamOpenOutputStream;
        OutputStream outputStream = null;
        try {
            try {
                Calendar calendar = Calendar.getInstance();
                String str2 = str + ("" + calendar.get(1) + calendar.get(2) + calendar.get(5) + calendar.get(11) + calendar.get(12) + calendar.get(13));
                if (BuildCompat.isAtLeastQ()) {
                    ContentResolver contentResolver = this.f221cordova.getActivity().getContentResolver();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("_display_name", str2 + ".jpg");
                    contentValues.put("mime_type", "image/jpg");
                    outputStreamOpenOutputStream = contentResolver.openOutputStream((Uri) Objects.requireNonNull(contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues)));
                } else {
                    File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES).toString(), str2 + ".jpg");
                    if (z) {
                        scanPhoto(file);
                    }
                    outputStreamOpenOutputStream = new FileOutputStream(file);
                }
                outputStream = outputStreamOpenOutputStream;
                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, outputStream);
                ((OutputStream) Objects.requireNonNull(outputStream)).close();
            } catch (Exception e) {
                Log.e("Base64ToGallery", "An exception occured while saving image: " + e.toString());
                callbackContext.error("failed");
                if (outputStream == null) {
                    return;
                }
            }
            if (outputStream != null) {
                try {
                    outputStream.close();
                } catch (Exception unused) {
                }
            }
        } catch (Throwable th) {
            if (outputStream != null) {
                try {
                    outputStream.close();
                } catch (Exception unused2) {
                }
            }
            throw th;
        }
    }

    private void scanPhoto(File file) {
        Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
        intent.setData(Uri.fromFile(file));
        this.f221cordova.getActivity().sendBroadcast(intent);
    }
}
