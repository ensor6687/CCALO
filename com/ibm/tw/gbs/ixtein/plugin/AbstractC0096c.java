package com.ibm.tw.gbs.ixtein.plugin;

import android.app.Activity;
import android.content.SharedPreferences;
import android.util.Log;
import java.util.Map;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaInterface;
import org.apache.cordova.CordovaPreferences;
import org.apache.cordova.CordovaWebView;
import org.json.JSONArray;

/* renamed from: com.ibm.tw.gbs.ixtein.plugin.c, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public abstract class AbstractC0096c {
    public static final String e = "Logger:".concat(AbstractC0096c.class.getName());

    /* renamed from: a, reason: collision with root package name */
    public CordovaInterface f21a;
    public CordovaWebView b;
    public CordovaPreferences c;
    public Map d;

    public SharedPreferences a() {
        Activity activity = (Activity) this.f21a.getContext();
        return activity.getApplicationContext().getSharedPreferences(activity.getClass().getSimpleName(), 0);
    }

    public abstract void a(JSONArray jSONArray, CallbackContext callbackContext);

    public final void a(String str, String str2) {
        String str3 = e;
        Log.d(str3, "##$## base task key = " + str);
        Log.d(str3, "##$## base task value = " + str2);
        SharedPreferences.Editor editorEdit = a().edit();
        editorEdit.putString(str, str2);
        editorEdit.commit();
    }

    public final void a(boolean z) {
        String str = e;
        Log.d(str, "##$## base task key = moveDirectUpdateOk");
        Log.d(str, "##$## base task value = " + z);
        SharedPreferences.Editor editorEdit = a().edit();
        editorEdit.putBoolean("moveDirectUpdateOk", z);
        editorEdit.commit();
    }
}
