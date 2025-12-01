package com.ibm.tw.gbs.ixtein.plugin;

import android.app.Activity;
import android.content.res.AssetManager;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Arrays;
import org.json.JSONObject;

/* renamed from: com.ibm.tw.gbs.ixtein.plugin.b, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public abstract class AbstractC0095b {
    public static JSONObject a(Activity activity) throws Throwable {
        InputStream inputStreamOpen;
        AssetManager assets;
        String str;
        InputStream inputStream = null;
        try {
            assets = activity.getAssets();
        } catch (Exception e) {
            e = e;
            inputStreamOpen = null;
        } catch (Throwable th) {
            th = th;
            j.a(inputStream);
            throw th;
        }
        try {
            try {
                if (Arrays.asList(assets.list("www")).contains("settings.json")) {
                    inputStreamOpen = assets.open("www/settings.json");
                    str = "getAppVersionInfo from getAssets";
                } else {
                    String str2 = activity.getNoBackupFilesDir().getAbsolutePath() + "/www/settings.json";
                    Log.d("IXTEIN", "getAppVersionInfo from getNoBackupFilesDir: " + str2);
                    File file = new File(str2);
                    if (file.exists()) {
                        inputStreamOpen = new FileInputStream(file);
                        JSONObject jSONObject = new JSONObject(j.b(inputStreamOpen));
                        j.a(inputStreamOpen);
                        return jSONObject;
                    }
                    str = "getAppVersionInfo from getNoBackupFilesDir mfppathf not exists ";
                    inputStreamOpen = null;
                }
                Log.d("IXTEIN", str);
                JSONObject jSONObject2 = new JSONObject(j.b(inputStreamOpen));
                j.a(inputStreamOpen);
                return jSONObject2;
            } catch (Throwable th2) {
                th = th2;
                inputStream = inputStreamOpen;
                j.a(inputStream);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            e.printStackTrace();
            j.a(inputStreamOpen);
            return null;
        }
    }

    public static JSONObject b(Activity activity) throws Throwable {
        FileInputStream fileInputStreamA;
        String strB;
        File file = new File(activity.getFilesDir().getAbsolutePath() + "/directupdate/www/settings.json");
        if (file.exists()) {
            try {
                try {
                    Charset.defaultCharset();
                    try {
                        fileInputStreamA = j.a(file);
                    } catch (Exception e) {
                        e = e;
                        fileInputStreamA = null;
                    } catch (Throwable th) {
                        th = th;
                        fileInputStreamA = null;
                        j.a(fileInputStreamA);
                        throw th;
                    }
                    try {
                        strB = j.b(fileInputStreamA);
                        j.a(fileInputStreamA);
                    } catch (Exception e2) {
                        e = e2;
                        e.printStackTrace();
                        j.a(fileInputStreamA);
                        strB = "";
                        return new JSONObject(strB);
                    }
                    return new JSONObject(strB);
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return null;
    }
}
