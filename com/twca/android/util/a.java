package com.twca.android.util;

import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class a {
    public static boolean a(Context context) throws IOException {
        Process processExec;
        BufferedReader bufferedReader;
        String str = Build.TAGS;
        if (str != null && str.contains("test-keys")) {
            return true;
        }
        HashSet hashSet = new HashSet(Arrays.asList("com.noshufou.android.su", "com.thirdparty.superuser", "eu.chainfire.supersu", "com.koushikdutta.superuser", "com.zachspong.temprootremovejb", "com.ramdroid.appquarantine", "de.robv.android.xposed.installer"));
        Iterator<PackageInfo> it2 = context.getPackageManager().getInstalledPackages(0).iterator();
        while (it2.hasNext()) {
            if (hashSet.contains(it2.next().packageName)) {
                return true;
            }
        }
        try {
            for (ActivityInfo activityInfo : context.getPackageManager().getPackageInfo("com.android.settings", 1).activities) {
                if (activityInfo.name.contains("superuser")) {
                    return true;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        for (String str2 : System.getenv("PATH").split(":")) {
            if (new File(str2, "su").exists()) {
                return true;
            }
        }
        String[] strArr = {"/data/local/bin/su", "/data/local/su", "/data/local/xbin/su", "/sbin/su", "/su/bin/su", "/system/app/Superuser.apk", "/system/usr/we-need-root/su-backup", "/system/bin/failsafe/su", "/system/bin/su", "/system/sd/xbin/su", "/system/xbin/su", "/system/xbin/mu"};
        for (int i = 0; i < 12; i++) {
            if (new File(strArr[i]).exists()) {
                return true;
            }
        }
        BufferedReader bufferedReader2 = null;
        try {
            processExec = Runtime.getRuntime().exec(new String[]{"sh", "-c", "ls -l /data/"});
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
            } catch (Throwable unused2) {
            }
            try {
            } catch (Throwable unused3) {
                bufferedReader2 = bufferedReader;
                c.a(bufferedReader2);
                if (processExec != null) {
                    processExec.destroy();
                }
                return false;
            }
        } catch (Throwable unused4) {
            processExec = null;
        }
        if (bufferedReader.readLine() != null) {
            c.a(bufferedReader);
            processExec.destroy();
            return true;
        }
        c.a(bufferedReader);
        processExec.destroy();
        return false;
    }
}
