package de.appplant.cordova.plugin.notification;

import android.R;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.StrictMode;
import android.util.Log;
import androidx.webkit.ProxyConfig;
import com.adobe.phonegap.push.PushConstants;
import com.google.common.net.HttpHeaders;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.UUID;
import net.lingala.zip4j.util.InternalZipConstants;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
class AssetUtil {
    private static final String DEFAULT_SOUND = "res://platform_default";
    private static final String STORAGE_FOLDER = "/localnotification";
    private final Context context;

    private AssetUtil(Context context) {
        this.context = context;
    }

    static AssetUtil getInstance(Context context) {
        return new AssetUtil(context);
    }

    Uri parseSound(String str) {
        if (str == null || str.isEmpty()) {
            return Uri.EMPTY;
        }
        if (str.equalsIgnoreCase(DEFAULT_SOUND)) {
            return RingtoneManager.getDefaultUri(2);
        }
        return parse(str);
    }

    Uri parse(String str) {
        if (str.startsWith("res:")) {
            return getUriForResourcePath(str);
        }
        if (str.startsWith("file:///")) {
            return getUriFromPath(str);
        }
        if (str.startsWith("file://")) {
            return getUriFromAsset(str);
        }
        if (str.startsWith(ProxyConfig.MATCH_HTTP)) {
            return getUriFromRemote(str);
        }
        return Uri.EMPTY;
    }

    private Uri getUriFromPath(String str) {
        File file = new File(str.replaceFirst("file://", ""));
        if (!file.exists()) {
            Log.e("Asset", "File not found: " + file.getAbsolutePath());
            return Uri.EMPTY;
        }
        return Uri.fromFile(file);
    }

    private Uri getUriFromAsset(String str) throws IOException {
        String strReplaceFirst = str.replaceFirst("file:/", "www");
        File tmpFile = getTmpFile(strReplaceFirst.substring(strReplaceFirst.lastIndexOf(47) + 1));
        if (tmpFile == null) {
            Log.e("Asset", "Missing external cache dir");
            return Uri.EMPTY;
        }
        try {
            AssetManager assets = this.context.getAssets();
            FileOutputStream fileOutputStream = new FileOutputStream(tmpFile);
            copyFile(assets.open(strReplaceFirst), fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            return Uri.fromFile(tmpFile);
        } catch (Exception e) {
            Log.e("Asset", "File not found: assets/" + strReplaceFirst);
            e.printStackTrace();
            return Uri.EMPTY;
        }
    }

    private Uri getUriForResourcePath(String str) throws IOException {
        String strReplaceFirst = str.replaceFirst("res://", "");
        int resIdForDrawable = getResIdForDrawable(strReplaceFirst);
        File tmpFile = getTmpFile();
        if (resIdForDrawable == 0) {
            Log.e("Asset", "File not found: " + strReplaceFirst);
            return Uri.EMPTY;
        }
        if (tmpFile == null) {
            Log.e("Asset", "Missing external cache dir");
            return Uri.EMPTY;
        }
        try {
            Resources resources = this.context.getResources();
            FileOutputStream fileOutputStream = new FileOutputStream(tmpFile);
            copyFile(resources.openRawResource(resIdForDrawable), fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            return Uri.fromFile(tmpFile);
        } catch (Exception e) {
            e.printStackTrace();
            return Uri.EMPTY;
        }
    }

    private Uri getUriFromRemote(String str) throws IOException {
        File tmpFile = getTmpFile();
        if (tmpFile == null) {
            Log.e("Asset", "Missing external cache dir");
            return Uri.EMPTY;
        }
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().permitAll().build());
            httpURLConnection.setRequestProperty(HttpHeaders.CONNECTION, "close");
            httpURLConnection.setConnectTimeout(5000);
            httpURLConnection.connect();
            InputStream inputStream = httpURLConnection.getInputStream();
            FileOutputStream fileOutputStream = new FileOutputStream(tmpFile);
            copyFile(inputStream, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            return Uri.fromFile(tmpFile);
        } catch (FileNotFoundException e) {
            Log.e("Asset", "Failed to create new File from HTTP Content");
            e.printStackTrace();
            return Uri.EMPTY;
        } catch (MalformedURLException e2) {
            Log.e("Asset", "Incorrect URL");
            e2.printStackTrace();
            return Uri.EMPTY;
        } catch (IOException e3) {
            Log.e("Asset", "No Input can be created from http Stream");
            e3.printStackTrace();
            return Uri.EMPTY;
        }
    }

    private void copyFile(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[1024];
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, i);
            }
        }
    }

    int getResIdForDrawable(String str) {
        int resIdForDrawable = getResIdForDrawable(getPkgName(), str);
        return resIdForDrawable == 0 ? getResIdForDrawable(PushConstants.ANDROID, str) : resIdForDrawable;
    }

    int getResIdForDrawable(String str, String str2) {
        try {
            return ((Integer) Class.forName(str + ".R$drawable").getDeclaredField(getBaseName(str2)).get(Integer.class)).intValue();
        } catch (Exception unused) {
            return 0;
        }
    }

    Bitmap getIconFromDrawable(String str) {
        Resources resources = this.context.getResources();
        int resIdForDrawable = getResIdForDrawable(getPkgName(), str);
        if (resIdForDrawable == 0) {
            resIdForDrawable = getResIdForDrawable(PushConstants.ANDROID, str);
        }
        if (resIdForDrawable == 0) {
            resIdForDrawable = R.drawable.screen_background_dark_transparent;
        }
        return BitmapFactory.decodeResource(resources, resIdForDrawable);
    }

    Bitmap getIconFromUri(Uri uri) throws IOException {
        return BitmapFactory.decodeStream(this.context.getContentResolver().openInputStream(uri));
    }

    private String getBaseName(String str) {
        String strSubstring = str.contains(InternalZipConstants.ZIP_FILE_SEPARATOR) ? str.substring(str.lastIndexOf(47) + 1) : str;
        return str.contains(".") ? strSubstring.substring(0, strSubstring.lastIndexOf(46)) : strSubstring;
    }

    private File getTmpFile() {
        return getTmpFile(UUID.randomUUID().toString());
    }

    private File getTmpFile(String str) {
        File externalCacheDir = this.context.getExternalCacheDir();
        if (externalCacheDir == null) {
            Log.e("Asset", "Missing external cache dir");
            return null;
        }
        String str2 = externalCacheDir.toString() + STORAGE_FOLDER;
        new File(str2).mkdir();
        return new File(str2, str);
    }

    private String getPkgName() {
        return this.context.getPackageName();
    }
}
