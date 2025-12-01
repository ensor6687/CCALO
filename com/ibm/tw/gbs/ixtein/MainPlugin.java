package com.ibm.tw.gbs.ixtein;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.ibm.tw.gbs.ixtein.plugin.AbstractC0095b;
import com.ibm.tw.gbs.ixtein.plugin.AbstractC0096c;
import com.ibm.tw.gbs.ixtein.plugin.C;
import com.ibm.tw.gbs.ixtein.plugin.C0094a;
import com.ibm.tw.gbs.ixtein.plugin.d;
import com.ibm.tw.gbs.ixtein.plugin.e;
import com.ibm.tw.gbs.ixtein.plugin.i;
import com.ibm.tw.gbs.ixtein.plugin.q;
import com.ibm.tw.gbs.ixtein.plugin.s;
import com.ibm.tw.gbs.ixtein.plugin.z;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import kotlinx.coroutines.DebugKt;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.ConfigXmlParser;
import org.apache.cordova.CordovaInterface;
import org.apache.cordova.CordovaPlugin;
import org.apache.cordova.CordovaWebView;
import org.apache.cordova.LOG;
import org.apache.cordova.PluginResult;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class MainPlugin extends CordovaPlugin {
    public static final String PROTECTED_SCREENSHOT = "protectedScreenshot";
    public static CallbackContext b = null;

    /* renamed from: a, reason: collision with root package name */
    public z f16a;

    public static HashMap a(Resources resources, int i) throws XmlPullParserException, Resources.NotFoundException, IOException {
        XmlResourceParser xml = resources.getXml(i);
        HashMap map = new HashMap();
        while (true) {
            try {
                xml.next();
                if (xml.getEventType() == 1) {
                    break;
                }
                String attributeValue = xml.getAttributeValue(null, AppMeasurementSdk.ConditionalUserProperty.NAME);
                if (attributeValue != null) {
                    map.put(attributeValue, xml.getAttributeValue(null, "value"));
                }
            } catch (XmlPullParserException | Exception e) {
                Log.e("XML", e.toString());
            }
        }
        return map;
    }

    public static void clearScreenshotContext() {
        sendScreenshotEvent(new JSONObject(), false);
        b = null;
    }

    public static void sendScreenshotEvent(JSONObject jSONObject, boolean z) {
        if (b == null) {
            Log.d("MainPlugin", "###CALLBACK: callbackContent is null");
            return;
        }
        Log.d("MainPlugin", "###CALLBACK: " + b.getCallbackId());
        PluginResult pluginResult = new PluginResult(PluginResult.Status.OK, jSONObject);
        pluginResult.setKeepCallback(z);
        b.sendPluginResult(pluginResult);
    }

    @Override // org.apache.cordova.CordovaPlugin
    public boolean execute(String str, JSONArray jSONArray, CallbackContext callbackContext) {
        AbstractC0096c c0094a;
        if (str.equals("main")) {
            Log.d("MainPlugin", "enter main task");
            c0094a = new q();
        } else if (str.equals("device")) {
            Log.d("MainPlugin", "enter device task");
            c0094a = new e();
        } else if (str.equals("directupdate")) {
            Log.d("MainPlugin", "enter directupdate task");
            c0094a = new i();
        } else if (str.equals("security")) {
            Log.d("MainPlugin", "enter security task");
            c0094a = new C();
        } else if ("reloadWebview".equals(str)) {
            c0094a = new s();
        } else {
            if ("onScreenshot".equals(str)) {
                b = callbackContext;
                return true;
            }
            if ("actionSender".equals(str)) {
                Log.d("MainPlugin", "enter actionsender task");
                c0094a = new C0094a();
            } else {
                c0094a = null;
            }
        }
        Context context = this.f221cordova.getContext();
        c0094a.d = a(context.getResources(), context.getResources().getIdentifier("config", "xml", context.getPackageName()));
        c0094a.f21a = this.f221cordova;
        c0094a.b = this.webView;
        c0094a.c = this.preferences;
        c0094a.a(jSONArray, callbackContext);
        return true;
    }

    public Activity getCordovaActivity() {
        return (Activity) this.f221cordova.getContext();
    }

    public String getMainPageUrl() throws IOException {
        Log.d("MainPlugin", "############################## enter MainActivity");
        File file = new File(this.f221cordova.getContext().getFilesDir().getAbsolutePath() + "/directupdate/www/index.html");
        boolean z = false;
        boolean z2 = getUpdateSharePreferences().getBoolean("moveDirectUpdateOk", false);
        if (file.exists() && z2) {
            z = true;
        }
        if (getUpdateSharePreferences().getString("version", "0.0").equals(this.preferences.getString("androidVersion", "")) && z) {
            try {
                try {
                    if (AbstractC0095b.b(getCordovaActivity()).getString("detailVersion").compareTo(AbstractC0095b.a(getCordovaActivity()).getString("detailVersion")) > 0) {
                        String str = "file://" + file.getAbsolutePath();
                        Log.d("MainPlugin", "change launchUrl to " + str);
                        return str;
                    }
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
            } catch (JSONException e2) {
                throw new RuntimeException(e2);
            }
        }
        try {
            String[] list = this.f221cordova.getContext().getAssets().list("www");
            if (!Arrays.asList(list).contains("settings.json")) {
                if (!Arrays.asList(list).contains("ixtein_pack.zip.001")) {
                    if (!z) {
                        return "file://" + (getCordovaActivity().getNoBackupFilesDir().getAbsolutePath() + "/www/index.html");
                    }
                    String str2 = "file://" + file.getAbsolutePath();
                    Log.d("MainPlugin", "change launchUrl to " + str2);
                    return str2;
                }
                d dVar = new d();
                Context context = this.f221cordova.getContext();
                dVar.d = a(context.getResources(), context.getResources().getIdentifier("config", "xml", context.getPackageName()));
                dVar.f21a = this.f221cordova;
                dVar.b = this.webView;
                dVar.c = this.preferences;
                dVar.c();
                String str3 = "file://" + file.getAbsolutePath();
                Log.d("MainPlugin", "change launchUrl to " + str3);
                return str3;
            }
        } catch (IOException e3) {
            Log.e("MainPlugin", e3.getMessage());
        }
        ConfigXmlParser configXmlParser = new ConfigXmlParser();
        configXmlParser.parse(this.f221cordova.getContext());
        return configXmlParser.getLaunchUrl();
    }

    public SharedPreferences getUpdateSharePreferences() {
        return this.f221cordova.getContext().getSharedPreferences(getCordovaActivity().getClass().getSimpleName(), 0);
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void initialize(CordovaInterface cordovaInterface, CordovaWebView cordovaWebView) {
        String string = "";
        super.initialize(cordovaInterface, cordovaWebView);
        try {
            try {
                Activity cordovaActivity = getCordovaActivity();
                string = cordovaActivity.getApplicationContext().getSharedPreferences(cordovaActivity.getClass().getSimpleName(), 0).getString(PROTECTED_SCREENSHOT, "");
            } catch (Exception e) {
                e.printStackTrace();
            }
            Log.d("MainPlugin", "##### privacyScreenOnOff = " + string);
            if (string == null || (!DebugKt.DEBUG_PROPERTY_VALUE_OFF.equalsIgnoreCase(string) && !"warn".equalsIgnoreCase(string))) {
                final Activity cordovaActivity2 = getCordovaActivity();
                cordovaActivity2.runOnUiThread(new Runnable() { // from class: com.ibm.tw.gbs.ixtein.MainPlugin.2
                    @Override // java.lang.Runnable
                    public void run() {
                        cordovaActivity2.getWindow().addFlags(8192);
                    }
                });
            }
        } catch (Exception e2) {
            Log.d("MainPlugin", "##### privacyScreenOnOff - set security flag failes " + e2.getMessage());
            e2.printStackTrace();
        }
        Context context = cordovaInterface.getContext();
        z.a();
        this.f16a = new z(context);
        if (Build.VERSION.SDK_INT >= 29) {
            getCordovaActivity().registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.ibm.tw.gbs.ixtein.MainPlugin.1
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityCreated(Activity activity, Bundle bundle) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityDestroyed(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityPaused(Activity activity) {
                    MainPlugin.this.f16a.c();
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityResumed(Activity activity) {
                    MainPlugin.this.f16a.a(activity);
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStarted(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStopped(Activity activity) {
                }
            });
        } else {
            LOG.w("IXTEIN", "API Level less than Q, screenshot listener not registered automatically");
        }
        IXtein.d = new IXtein(getCordovaActivity(), this, this.f16a);
        Log.d("MainPlugin", "Initializing MainPlugin");
    }
}
