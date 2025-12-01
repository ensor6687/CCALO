package com.ibm.tw.gbs.ixtein.plugin;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.AssetManager;
import android.net.Uri;
import android.util.Log;
import com.google.android.gms.common.internal.ImagesContract;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import net.lingala.zip4j.util.InternalZipConstants;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.PluginResult;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class i extends AbstractC0096c {
    public static boolean a(File file, File file2) throws IOException {
        boolean zExists;
        FileInputStream fileInputStream;
        if (!file.isDirectory()) {
            return false;
        }
        if (!file2.exists()) {
            file2.mkdirs();
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return false;
        }
        for (File file3 : fileArrListFiles) {
            File file4 = new File(file2, file3.getName());
            if (!file3.isDirectory()) {
                try {
                    fileInputStream = new FileInputStream(file3);
                } catch (FileNotFoundException | IOException e) {
                    Log.e("IXTEIN", "copyFolder: ", e);
                    zExists = false;
                }
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file4);
                    try {
                        byte[] bArr = new byte[8192];
                        while (true) {
                            int i = fileInputStream.read(bArr);
                            if (i == -1) {
                                break;
                            }
                            fileOutputStream.write(bArr, 0, i);
                        }
                        fileOutputStream.flush();
                        zExists = new File(file2.toURI()).exists();
                        fileOutputStream.close();
                        fileInputStream.close();
                        if (!zExists) {
                            return false;
                        }
                    } catch (Throwable th) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            } else if (!a(file3, file4)) {
                return false;
            }
        }
        return true;
    }

    public final void b() {
        AssetManager assets = ((Activity) this.f21a.getContext()).getAssets();
        try {
            if (Arrays.asList(assets.list("www")).contains("settings.json")) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                a("www", assets);
                Log.d("IXTEIN", "sync assets to directupdate cost: " + (System.currentTimeMillis() - jCurrentTimeMillis));
            } else {
                String str = ((Activity) this.f21a.getContext()).getNoBackupFilesDir().getAbsolutePath() + "/www";
                Log.d("IXTEIN", "getAppVersionInfo from getNoBackupFilesDir: " + str);
                File file = new File(str);
                if (file.exists()) {
                    a(file, new File(((Activity) this.f21a.getContext()).getFilesDir().getAbsolutePath() + "/directupdate/www"));
                } else {
                    Log.e("IXTEIN", "getAppVersionInfo from getNoBackupFilesDir mfppathf not exists ");
                }
            }
            try {
                a(true);
            } catch (Exception e) {
                Log.e("IXTEIN", "recreate: ", e);
            }
        } catch (IOException e2) {
            Log.e("IXTEIN", "I/O Exception", e2);
        }
    }

    public static void a(File file) {
        if (!file.isDirectory()) {
            Log.d("IXTEIN", "deleting file: " + file.getAbsolutePath());
            file.delete();
            return;
        }
        for (String str : file.list()) {
            a(new File(file, str));
        }
    }

    public final void a(String str, AssetManager assetManager) throws IOException {
        String[] list = assetManager.list(str);
        if (list.length == 0) {
            try {
                InputStream inputStreamOpen = ((Activity) this.f21a.getContext()).getAssets().open(str);
                String str2 = ((Activity) this.f21a.getContext()).getFilesDir().getAbsolutePath() + "/directupdate/" + str;
                Log.d("IXTEIN", "copyFile, from = " + str + " ### to ### " + str2);
                FileOutputStream fileOutputStream = new FileOutputStream(str2);
                byte[] bArr = new byte[8192];
                while (true) {
                    int i = inputStreamOpen.read(bArr);
                    if (i == -1) {
                        fileOutputStream.flush();
                        inputStreamOpen.close();
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        return;
                    }
                    fileOutputStream.write(bArr, 0, i);
                }
            } catch (Exception e) {
                Log.e("IXTEIN", e.getMessage());
            }
        } else {
            File file = new File(((Activity) this.f21a.getContext()).getFilesDir().getAbsolutePath() + "/directupdate/" + str);
            if (!file.exists()) {
                file.mkdirs();
            }
            for (String str3 : list) {
                a(str + InternalZipConstants.ZIP_FILE_SEPARATOR + str3, assetManager);
            }
        }
    }

    @Override // com.ibm.tw.gbs.ixtein.plugin.AbstractC0096c
    public final void a(JSONArray jSONArray, CallbackContext callbackContext) throws Throwable {
        String string;
        String string2;
        try {
            String string3 = jSONArray.get(0).toString();
            Activity activity = (Activity) this.f21a.getContext();
            if ("getCurrentWebContentVersion".equals(string3)) {
                Log.d("IXTEIN", "##$## execute direct update task : GET_CURRENT_WEB_CONTENT_VERSION");
                a(callbackContext, activity);
            } else {
                try {
                    if ("doUpdateWebContent".equals(string3)) {
                        Log.d("IXTEIN", "##$## execute direct update task : UPDATE_WEB_CONTENT");
                        JSONObject jSONObject = jSONArray.getJSONObject(1);
                        String string4 = jSONObject.getString("application");
                        String string5 = jSONObject.getString(ImagesContract.URL);
                        String string6 = jSONObject.getString("version");
                        String string7 = jSONObject.getString("detailVersion");
                        try {
                            string = jSONObject.getString("token");
                            string2 = jSONObject.getString("newVersion");
                        } catch (Exception e) {
                            e = e;
                        }
                        try {
                            String string8 = jSONObject.getString("newDetailVersion");
                            String string9 = jSONObject.getString("accessToken");
                            String string10 = jSONObject.getString("directUpdateCustomizeProgress");
                            String string11 = a().getString("directUpdateTimeoutSec", "");
                            if (string11 == null || string11.isEmpty() || !string11.matches("^[0-9]+$")) {
                                string11 = "60";
                            }
                            if (!(string10 == null || string10.trim().isEmpty())) {
                                "Y".equalsIgnoreCase(string10);
                            }
                            Log.d("IXTEIN", "##$## application = " + string4);
                            Log.d("IXTEIN", "##$## url = " + string5);
                            Log.d("IXTEIN", "##$## version = " + string6);
                            Log.d("IXTEIN", "##$## detailVersion = " + string7);
                            Log.d("IXTEIN", "##$## newVersion = " + string2);
                            Log.d("IXTEIN", "##$## newDetailVersion = " + string8);
                            Log.d("IXTEIN", "##$## directUpdateTimeoutSec = ".concat(string11));
                            new h(this, activity, callbackContext).execute(string5, string6, string7, string, string2, string8, string4, string9, string11);
                        } catch (Exception e2) {
                            e = e2;
                            Log.e("IXTEIN", e.getMessage());
                            callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.OK, e.getMessage()));
                        }
                    } else if ("openAppStore".equals(string3)) {
                        Log.d("IXTEIN", "##$## execute direct update task : OPEN_STORE");
                        activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(jSONArray.getString(1))));
                    }
                } catch (Exception e3) {
                    e = e3;
                }
            }
        } catch (Exception e4) {
            e = e4;
        }
    }

    public static void a(ZipFile zipFile, File file) throws IOException {
        ZipEntry zipEntryNextElement;
        try {
            Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
            while (enumerationEntries.hasMoreElements()) {
                try {
                    zipEntryNextElement = enumerationEntries.nextElement();
                } catch (Exception e) {
                    e.printStackTrace();
                }
                if (zipEntryNextElement == null) {
                    break;
                }
                Log.d("IXTEIN", "### read zip content " + zipEntryNextElement.getName());
                File file2 = new File(file, zipEntryNextElement.getName());
                if (!file2.getCanonicalPath().startsWith(file.getCanonicalPath())) {
                    Log.i("IXTEIN", "target file not start with root dir. " + zipEntryNextElement.getName());
                    throw new SecurityException("Entry is outside of the  root dir: " + zipEntryNextElement.getName());
                }
                if (zipEntryNextElement.isDirectory()) {
                    file2.mkdirs();
                } else {
                    byte[] bArr = new byte[4096];
                    file2.getParentFile().mkdirs();
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file2));
                    InputStream inputStream = zipFile.getInputStream(zipEntryNextElement);
                    while (true) {
                        int i = inputStream.read(bArr);
                        if (i == -1) {
                            break;
                        } else {
                            bufferedOutputStream.write(bArr, 0, i);
                        }
                    }
                    bufferedOutputStream.close();
                }
            }
        } finally {
            zipFile.close();
        }
    }

    public final void a(Activity activity, String str) throws Throwable {
        ZipFile zipFile = new ZipFile(str);
        Log.d("IXTEIN", "### zipFile size = " + zipFile.size());
        try {
            try {
                String str2 = activity.getFilesDir().getAbsolutePath() + "/directupdate/www";
                File file = new File(str2);
                Log.d("IXTEIN", "### extractDirectUpdateZipFile, directUpdateFolder = " + str2);
                ZipEntry entry = zipFile.getEntry("update.json");
                File file2 = new File(j.a(activity.getFilesDir().getAbsolutePath(), "/directupdate/"));
                Log.d("IXTEIN", "### read update Json");
                if (entry != null) {
                    if (!file.exists()) {
                        Log.d("IXTEIN", "### directUpdateFolder not exists");
                        b();
                    }
                    Log.d("IXTEIN", "### update Json not null");
                    String strB = j.b(zipFile.getInputStream(entry));
                    if (!"".equals(strB)) {
                        Log.d("IXTEIN", "### update Json content not null");
                        JSONArray jSONArray = new JSONArray(strB);
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i);
                            String string = jSONObject.getString("action");
                            String string2 = jSONObject.getString("fileName");
                            Log.d("IXTEIN", "### fileName = " + string2 + ", action = " + string);
                            String strA = j.a(activity.getFilesDir().getAbsolutePath(), "/directupdate/", string2);
                            if (!new File(strA).getCanonicalPath().startsWith(file2.getCanonicalPath())) {
                                Log.i("IXTEIN", "target file not start with root dir. " + strA);
                                throw new SecurityException("Entry is outside of the  root dir: " + strA);
                            }
                            if ("delete".equals(string)) {
                                File file3 = new File(strA);
                                if (file3.exists()) {
                                    file3.delete();
                                }
                            } else {
                                ZipEntry entry2 = zipFile.getEntry(string2);
                                j.a(strA);
                                FileOutputStream fileOutputStream = new FileOutputStream(strA);
                                Log.d("IXTEIN", "### sync file from " + string2 + ", to " + strA);
                                InputStream inputStream = zipFile.getInputStream(entry2);
                                byte[] bArr = new byte[8192];
                                while (true) {
                                    int i2 = inputStream.read(bArr);
                                    if (i2 == -1) {
                                        break;
                                    } else {
                                        fileOutputStream.write(bArr, 0, i2);
                                    }
                                }
                                fileOutputStream.flush();
                                inputStream.close();
                                fileOutputStream.close();
                            }
                        }
                    }
                } else {
                    String strA2 = j.a(activity.getFilesDir().getAbsolutePath(), "/directupdate/");
                    File file4 = new File(strA2);
                    if (file4.exists() && file4.isDirectory()) {
                        a(file4);
                    }
                    file4.mkdir();
                    a(zipFile, new File(strA2));
                }
                try {
                    a(true);
                } catch (Exception e) {
                    try {
                        Log.e("IXTEIN", "recreate: ", e);
                    } catch (Exception e2) {
                        e = e2;
                        Log.e("DIRECT_UPDATE", e.getLocalizedMessage());
                        throw e;
                    }
                }
                zipFile.close();
                new File(str).delete();
            } catch (Exception e3) {
                e = e3;
            } catch (Throwable th) {
                th = th;
                zipFile.close();
                new File(str).delete();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            zipFile.close();
            new File(str).delete();
            throw th;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:56|4|(1:6)(1:10)|7|(1:24)(10:13|(11:15|(1:17)(1:18)|19|(1:21)|(2:29|(1:(1:36))(2:32|(1:34)(0)))(1:28)|54|37|(1:41)|42|43|60)(1:(1:23))|26|(0)(0)|54|37|(0)|42|43|60)|25|26|(0)(0)|54|37|(0)|42|43|60) */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00f4, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00f5, code lost:
    
        android.util.Log.e("IXTEIN", r0.getMessage());
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b2 A[Catch: NameNotFoundException -> 0x0178, IOException -> 0x0188, TryCatch #5 {NameNotFoundException -> 0x0178, IOException -> 0x0188, blocks: (B:4:0x0034, B:6:0x006c, B:7:0x0070, B:13:0x0087, B:15:0x008e, B:19:0x0098, B:41:0x00fe, B:42:0x0108, B:39:0x00f5, B:29:0x00b2, B:32:0x00ba, B:23:0x00a1, B:24:0x00a8, B:37:0x00c4), top: B:56:0x0034, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00fe A[Catch: NameNotFoundException -> 0x0178, IOException -> 0x0188, TryCatch #5 {NameNotFoundException -> 0x0178, IOException -> 0x0188, blocks: (B:4:0x0034, B:6:0x006c, B:7:0x0070, B:13:0x0087, B:15:0x008e, B:19:0x0098, B:41:0x00fe, B:42:0x0108, B:39:0x00f5, B:29:0x00b2, B:32:0x00ba, B:23:0x00a1, B:24:0x00a8, B:37:0x00c4), top: B:56:0x0034, inners: #4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(org.apache.cordova.CallbackContext r26, android.app.Activity r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 425
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ibm.tw.gbs.ixtein.plugin.i.a(org.apache.cordova.CallbackContext, android.app.Activity):void");
    }

    @Override // com.ibm.tw.gbs.ixtein.plugin.AbstractC0096c
    public final SharedPreferences a() {
        Activity activity = (Activity) this.f21a.getContext();
        return activity.getApplicationContext().getSharedPreferences(activity.getClass().getSimpleName(), 0);
    }

    public final void a(Activity activity) {
        String str = activity.getFilesDir().getAbsolutePath() + "/directupdate/www";
        File file = new File(str);
        Log.d("IXTEIN", "###$## recreate directUpdateFolder = " + str);
        try {
            a(false);
        } catch (Exception e) {
            Log.e("IXTEIN", "recreate: ", e);
        }
        if (file.exists()) {
            a(file);
        }
        b();
    }
}
