package com.cyph.cordova;

import android.content.ContentResolver;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.util.Base64;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaPlugin;
import org.apache.cordova.PluginResult;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class Chooser extends CordovaPlugin {
    private static final String ACTION_OPEN = "getFile";
    private static final int PICK_FILE_REQUEST = 1;
    private static final String TAG = "Chooser";
    private CallbackContext callback;
    private Boolean includeData;

    public static byte[] getBytesFromInputStream(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[65535];
        while (true) {
            int i = inputStream.read(bArr);
            if (i != -1) {
                byteArrayOutputStream.write(bArr, 0, i);
            } else {
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    public static String getDisplayName(ContentResolver contentResolver, Uri uri) {
        Cursor cursorQuery = contentResolver.query(uri, new String[]{"_display_name"}, null, null, null);
        if (cursorQuery != null) {
            try {
                if (cursorQuery.moveToFirst()) {
                    return cursorQuery.getString(0);
                }
                return "File";
            } finally {
                cursorQuery.close();
            }
        }
        return "File";
    }

    public void chooseFile(CallbackContext callbackContext, String str, Boolean bool) {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.setType("*/*");
        if (!str.equals("*/*")) {
            intent.putExtra("android.intent.extra.MIME_TYPES", str.split(","));
        }
        intent.addCategory("android.intent.category.OPENABLE");
        intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", false);
        intent.putExtra("android.intent.extra.LOCAL_ONLY", true);
        this.includeData = bool;
        this.f221cordova.startActivityForResult(this, Intent.createChooser(intent, "Select File"), 1);
        PluginResult pluginResult = new PluginResult(PluginResult.Status.NO_RESULT);
        pluginResult.setKeepCallback(true);
        this.callback = callbackContext;
        callbackContext.sendPluginResult(pluginResult);
    }

    @Override // org.apache.cordova.CordovaPlugin
    public boolean execute(String str, JSONArray jSONArray, CallbackContext callbackContext) {
        try {
            if (str.equals(ACTION_OPEN)) {
                chooseFile(callbackContext, jSONArray.getString(0), Boolean.valueOf(jSONArray.getBoolean(1)));
                return true;
            }
        } catch (JSONException e) {
            this.callback.error("Execute failed: " + e.toString());
        }
        return false;
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void onActivityResult(int i, int i2, Intent intent) throws JSONException {
        if (i == 1) {
            try {
                CallbackContext callbackContext = this.callback;
                if (callbackContext != null) {
                    if (i2 != -1) {
                        if (i2 == 0) {
                            callbackContext.success("RESULT_CANCELED");
                            return;
                        } else {
                            callbackContext.error(i2);
                            return;
                        }
                    }
                    Uri data = intent.getData();
                    if (data != null) {
                        ContentResolver contentResolver = this.f221cordova.getActivity().getContentResolver();
                        String displayName = getDisplayName(contentResolver, data);
                        String type = contentResolver.getType(data);
                        if (type == null || type.isEmpty()) {
                            type = "application/octet-stream";
                        }
                        String strEncodeToString = "";
                        if (this.includeData.booleanValue()) {
                            strEncodeToString = Base64.encodeToString(getBytesFromInputStream(contentResolver.openInputStream(data)), 0);
                        }
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("data", strEncodeToString);
                        jSONObject.put("mediaType", type);
                        jSONObject.put(AppMeasurementSdk.ConditionalUserProperty.NAME, displayName);
                        jSONObject.put("uri", data.toString());
                        this.callback.success(jSONObject.toString());
                        return;
                    }
                    this.callback.error("File URI was null.");
                }
            } catch (Exception e) {
                this.callback.error("Failed to read file: " + e.toString());
            }
        }
    }
}
