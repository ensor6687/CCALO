package com.ibm.tw.gbs.ixtein.plugin;

import android.app.Activity;
import android.content.Context;
import android.os.AsyncTask;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.PluginResult;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class h extends AsyncTask {

    /* renamed from: a, reason: collision with root package name */
    public final Context f22a;
    public final CallbackContext b;
    public final /* synthetic */ i c;

    public h(i iVar, Activity activity, CallbackContext callbackContext) {
        this.c = iVar;
        this.f22a = activity;
        this.b = callbackContext;
    }

    public final void a(String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(NotificationCompat.CATEGORY_EVENT, "directUpdateOnFinish");
            jSONObject.put(NotificationCompat.CATEGORY_STATUS, str);
            a(this.b, jSONObject);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x03b1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x03ac A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x03ce A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x03c9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x03c4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:143:? A[SYNTHETIC] */
    @Override // android.os.AsyncTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object doInBackground(java.lang.Object[] r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 978
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ibm.tw.gbs.ixtein.plugin.h.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    public final void a(long j, long j2) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(NotificationCompat.CATEGORY_EVENT, "directUpdateOnProgress");
            jSONObject.put(NotificationCompat.CATEGORY_STATUS, "0");
            jSONObject.put("totalSize", j);
            jSONObject.put("completedSize", j2);
            a(this.b, jSONObject);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public final void a(long j) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(NotificationCompat.CATEGORY_EVENT, "directUpdateOnStart");
            jSONObject.put("totalSize", j);
            a(this.b, jSONObject);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public static void a(HttpsURLConnection httpsURLConnection) throws NoSuchAlgorithmException, KeyManagementException {
        TrustManager[] trustManagerArr = {new f()};
        SSLContext sSLContext = SSLContext.getInstance("SSL");
        sSLContext.init(null, trustManagerArr, new SecureRandom());
        httpsURLConnection.setSSLSocketFactory(sSLContext.getSocketFactory());
        httpsURLConnection.setHostnameVerifier(new g());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a5 A[PHI: r0 r2
  0x00a5: PHI (r0v15 java.lang.String) = (r0v9 java.lang.String), (r0v24 java.lang.String) binds: [B:25:0x009e, B:28:0x00a3] A[DONT_GENERATE, DONT_INLINE]
  0x00a5: PHI (r2v4 java.io.InputStream) = (r2v1 java.io.InputStream), (r2v5 java.io.InputStream) binds: [B:25:0x009e, B:28:0x00a3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00bd  */
    /* JADX WARN: Type inference failed for: r4v0, types: [android.content.res.AssetManager] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final byte[] a() throws java.lang.Throwable {
        /*
            r5 = this;
            com.ibm.tw.gbs.ixtein.plugin.i r0 = r5.c
            org.apache.cordova.CordovaInterface r0 = r0.f21a
            android.content.Context r0 = r0.getContext()
            android.app.Activity r0 = (android.app.Activity) r0
            android.content.res.AssetManager r4 = r0.getAssets()
            r2 = 0
            java.lang.String r0 = "www"
            java.lang.String[] r0 = r4.list(r0)     // Catch: java.lang.Throwable -> L94 java.lang.Exception -> L97
            java.util.List r1 = java.util.Arrays.asList(r0)     // Catch: java.lang.Throwable -> L94 java.lang.Exception -> L97
            java.lang.String r0 = "settings.json"
            boolean r0 = r1.contains(r0)     // Catch: java.lang.Throwable -> L94 java.lang.Exception -> L97
            java.lang.String r3 = "token"
            if (r0 == 0) goto L24
            goto L7e
        L24:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L94 java.lang.Exception -> L97
            r1.<init>()     // Catch: java.lang.Throwable -> L94 java.lang.Exception -> L97
            com.ibm.tw.gbs.ixtein.plugin.i r0 = r5.c     // Catch: java.lang.Throwable -> L94 java.lang.Exception -> L97
            org.apache.cordova.CordovaInterface r0 = r0.f21a     // Catch: java.lang.Throwable -> L94 java.lang.Exception -> L97
            android.content.Context r0 = r0.getContext()     // Catch: java.lang.Throwable -> L94 java.lang.Exception -> L97
            android.app.Activity r0 = (android.app.Activity) r0     // Catch: java.lang.Throwable -> L94 java.lang.Exception -> L97
            java.io.File r0 = r0.getNoBackupFilesDir()     // Catch: java.lang.Throwable -> L94 java.lang.Exception -> L97
            java.lang.String r0 = r0.getAbsolutePath()     // Catch: java.lang.Throwable -> L94 java.lang.Exception -> L97
            java.lang.StringBuilder r1 = r1.append(r0)     // Catch: java.lang.Throwable -> L94 java.lang.Exception -> L97
            java.lang.String r0 = "/www/settings.json"
            java.lang.StringBuilder r0 = r1.append(r0)     // Catch: java.lang.Throwable -> L94 java.lang.Exception -> L97
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L94 java.lang.Exception -> L97
            java.io.File r1 = new java.io.File     // Catch: java.lang.Throwable -> L94 java.lang.Exception -> L97
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L94 java.lang.Exception -> L97
            boolean r0 = r1.exists()     // Catch: java.lang.Throwable -> L94 java.lang.Exception -> L97
            if (r0 == 0) goto L67
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L94 java.lang.Exception -> L97
            r4.<init>(r1)     // Catch: java.lang.Throwable -> L94 java.lang.Exception -> L97
            java.lang.String r1 = com.ibm.tw.gbs.ixtein.plugin.j.b(r4)     // Catch: java.lang.Exception -> L92 java.lang.Throwable -> Lba
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L92 java.lang.Throwable -> Lba
            r0.<init>(r1)     // Catch: java.lang.Exception -> L92 java.lang.Throwable -> Lba
            java.lang.String r0 = r0.getString(r3)     // Catch: java.lang.Exception -> L92 java.lang.Throwable -> Lba
            goto La2
        L67:
            com.ibm.tw.gbs.ixtein.plugin.i r0 = r5.c     // Catch: java.lang.Throwable -> L94 java.lang.Exception -> L97
            org.apache.cordova.CordovaInterface r0 = r0.f21a     // Catch: java.lang.Throwable -> L94 java.lang.Exception -> L97
            android.content.Context r0 = r0.getContext()     // Catch: java.lang.Throwable -> L94 java.lang.Exception -> L97
            android.app.Activity r0 = (android.app.Activity) r0     // Catch: java.lang.Throwable -> L94 java.lang.Exception -> L97
            org.json.JSONObject r0 = com.ibm.tw.gbs.ixtein.plugin.AbstractC0095b.b(r0)     // Catch: java.lang.Throwable -> L94 java.lang.Exception -> L97
            if (r0 == 0) goto L7c
            java.lang.String r0 = r0.optString(r3)     // Catch: java.lang.Throwable -> L94 java.lang.Exception -> L97
            goto La1
        L7c:
            r0 = r2
            goto La3
        L7e:
            java.lang.String r0 = "www/settings.json"
            java.io.InputStream r4 = r4.open(r0)     // Catch: java.lang.Throwable -> L94 java.lang.Exception -> L97
            java.lang.String r1 = com.ibm.tw.gbs.ixtein.plugin.j.b(r4)     // Catch: java.lang.Exception -> L92 java.lang.Throwable -> Lba
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L92 java.lang.Throwable -> Lba
            r0.<init>(r1)     // Catch: java.lang.Exception -> L92 java.lang.Throwable -> Lba
            java.lang.String r0 = r0.getString(r3)     // Catch: java.lang.Exception -> L92 java.lang.Throwable -> Lba
            goto La2
        L92:
            r0 = move-exception
            goto L99
        L94:
            r0 = move-exception
            r4 = r2
            goto Lbb
        L97:
            r0 = move-exception
            r4 = r2
        L99:
            r0.printStackTrace()     // Catch: java.lang.Throwable -> Lba
            if (r4 == 0) goto La9
            r0 = r2
            r2 = r4
            goto La5
        La1:
            r4 = r2
        La2:
            r2 = r4
        La3:
            if (r2 == 0) goto La8
        La5:
            r2.close()
        La8:
            r2 = r0
        La9:
            java.lang.String r0 = "SHA-256"
            java.security.MessageDigest r1 = java.security.MessageDigest.getInstance(r0)
            java.nio.charset.Charset r0 = java.nio.charset.StandardCharsets.UTF_8
            byte[] r0 = r2.getBytes(r0)
            byte[] r0 = r1.digest(r0)
            return r0
        Lba:
            r0 = move-exception
        Lbb:
            if (r4 == 0) goto Lc0
            r4.close()
        Lc0:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ibm.tw.gbs.ixtein.plugin.h.a():byte[]");
    }

    public static void a(CallbackContext callbackContext, JSONObject jSONObject) {
        if (callbackContext == null) {
            Log.d("MainPlugin", "###CALLBACK: callbackContent is null");
            return;
        }
        Log.d("MainPlugin", "###CALLBACK: " + callbackContext.getCallbackId());
        PluginResult pluginResult = new PluginResult(PluginResult.Status.OK, jSONObject);
        pluginResult.setKeepCallback(true);
        callbackContext.sendPluginResult(pluginResult);
    }
}
