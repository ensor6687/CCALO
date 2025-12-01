package com.ibm.tw.gbs.ixtein.plugin;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.net.Uri;
import android.os.Environment;
import android.os.FileObserver;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.ibm.tw.gbs.ixtein.MainPlugin;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class z {
    public static final String[] h = {"_data", "datetaken", "date_added"};
    public static final String[] i = {"_data", "datetaken", "date_added", "width", "height"};
    public static final String[] j = {"screenshot", "screen_shot", "screen-shot", "screen shot", "screencapture", "screen_capture", "screen-capture", "screen capture", "screencap", "screen_cap", "screen-cap", "screen cap", "screenshots", ", "};
    public static final String[] k;
    public static Point l = null;
    public final Context b;
    public long c;
    public v d;
    public v e;
    public final ArrayList f;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f35a = new ArrayList();
    public final Handler g = new Handler(Looper.getMainLooper());

    static {
        StringBuilder sbAppend = new StringBuilder().append(Environment.getExternalStorageDirectory());
        String str = File.separator;
        k = new String[]{sbAppend.append(str).append(Environment.DIRECTORY_PICTURES).append(str).append("Screenshots").append(str).toString(), Environment.getExternalStorageDirectory() + str + Environment.DIRECTORY_DCIM + str + "Screenshots" + str};
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public z(android.content.Context r4) {
        /*
            r3 = this;
            r3.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r3.f35a = r0
            android.os.Handler r1 = new android.os.Handler
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            r1.<init>(r0)
            r3.g = r1
            if (r4 == 0) goto L71
            r3.b = r4
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r3.f = r0
            android.graphics.Point r0 = com.ibm.tw.gbs.ixtein.plugin.z.l
            if (r0 != 0) goto L6a
            android.graphics.Point r1 = new android.graphics.Point     // Catch: java.lang.Exception -> L39
            r1.<init>()     // Catch: java.lang.Exception -> L39
            java.lang.String r0 = "window"
            java.lang.Object r0 = r4.getSystemService(r0)     // Catch: java.lang.Exception -> L3c
            android.view.WindowManager r0 = (android.view.WindowManager) r0     // Catch: java.lang.Exception -> L3c
            android.view.Display r0 = r0.getDefaultDisplay()     // Catch: java.lang.Exception -> L3c
            r0.getRealSize(r1)     // Catch: java.lang.Exception -> L3c
            goto L40
        L39:
            r0 = move-exception
            r1 = 0
            goto L3d
        L3c:
            r0 = move-exception
        L3d:
            r0.printStackTrace()
        L40:
            com.ibm.tw.gbs.ixtein.plugin.z.l = r1
            java.lang.String r2 = "ScreenShotListenManager"
            if (r1 == 0) goto L6b
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "Screen Real Size: "
            r1.<init>(r0)
            android.graphics.Point r0 = com.ibm.tw.gbs.ixtein.plugin.z.l
            int r0 = r0.x
            java.lang.StringBuilder r1 = r1.append(r0)
            java.lang.String r0 = " * "
            java.lang.StringBuilder r1 = r1.append(r0)
            android.graphics.Point r0 = com.ibm.tw.gbs.ixtein.plugin.z.l
            int r0 = r0.y
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r0 = r0.toString()
            android.util.Log.d(r2, r0)
        L6a:
            return
        L6b:
            java.lang.String r0 = "Get screen real size failed."
            android.util.Log.w(r2, r0)
            goto L6a
        L71:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "The context must not be null."
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ibm.tw.gbs.ixtein.plugin.z.<init>(android.content.Context):void");
    }

    public static void a() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            throw new IllegalStateException("Call the method must be in main thread: " + ((stackTrace == null || stackTrace.length < 4) ? null : stackTrace[3].toString()));
        }
    }

    public static void b() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(NotificationCompat.CATEGORY_EVENT, "onScreenshot");
            MainPlugin.sendScreenshotEvent(jSONObject, true);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public final void c() {
        try {
            Log.i("ScreenShotListenManager", "stopListen start");
            a();
            if (this.d != null) {
                try {
                    this.b.getContentResolver().unregisterContentObserver(this.d);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                this.d = null;
            }
            if (this.e != null) {
                try {
                    this.b.getContentResolver().unregisterContentObserver(this.e);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                this.e = null;
            }
            this.c = 0L;
            this.f35a.clear();
            Iterator it2 = this.f.iterator();
            while (it2.hasNext()) {
                ((FileObserver) it2.next()).stopWatching();
            }
            Log.i("ScreenShotListenManager", "stopListen end");
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x009c A[Catch: Exception -> 0x0129, TryCatch #1 {Exception -> 0x0129, blocks: (B:19:0x0089, B:21:0x008f, B:24:0x009c, B:26:0x00a0, B:28:0x00a4, B:31:0x00aa, B:34:0x00af, B:37:0x00b6, B:40:0x00c2, B:43:0x00cb), top: B:68:0x0089, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x012d A[Catch: Exception -> 0x015c, TRY_LEAVE, TryCatch #0 {Exception -> 0x015c, blocks: (B:15:0x006f, B:60:0x012d, B:44:0x00ce, B:57:0x0125, B:56:0x0122, B:59:0x012a, B:19:0x0089, B:21:0x008f, B:24:0x009c, B:26:0x00a0, B:28:0x00a4, B:31:0x00aa, B:34:0x00af, B:37:0x00b6, B:40:0x00c2, B:43:0x00cb, B:45:0x00fc, B:48:0x0105, B:53:0x0113, B:54:0x011b), top: B:67:0x006f, inners: #1, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(android.net.Uri r17) {
        /*
            Method dump skipped, instructions count: 362
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ibm.tw.gbs.ixtein.plugin.z.a(android.net.Uri):void");
    }

    public final void a(Activity activity) {
        try {
            Log.i("ScreenShotListenManager", "startListen start");
            a();
            this.f35a.clear();
            this.c = System.currentTimeMillis();
            Uri uri = MediaStore.Images.Media.INTERNAL_CONTENT_URI;
            this.d = new v(this, uri, this.g, activity);
            Uri uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            this.e = new v(this, uri2, this.g, activity);
            this.b.getContentResolver().registerContentObserver(uri, false, this.d);
            this.b.getContentResolver().registerContentObserver(uri2, true, this.e);
            for (String str : k) {
                if (str != null && str.length() > 0) {
                    y yVar = new y(this, str, activity);
                    yVar.startWatching();
                    this.f.add(yVar);
                }
            }
            Log.i("ScreenShotListenManager", "startListen end");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
