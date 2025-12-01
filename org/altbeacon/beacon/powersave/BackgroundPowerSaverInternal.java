package org.altbeacon.beacon.powersave;

import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.PowerManager;
import org.altbeacon.beacon.BeaconManager;
import org.altbeacon.beacon.logging.LogManager;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class BackgroundPowerSaverInternal implements Application.ActivityLifecycleCallbacks {
    private static final String TAG = "BackgroundPowerSaver";
    private final Context applicationContext;
    private final BeaconManager beaconManager;
    private int activeActivityCount = 0;
    private BroadcastReceiver screenOffReceiver = new BroadcastReceiver() { // from class: org.altbeacon.beacon.powersave.BackgroundPowerSaverInternal.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            BackgroundPowerSaverInternal.this.inferBackground("the screen going off");
            BackgroundPowerSaverInternal.this.applicationContext.getApplicationContext().unregisterReceiver(BackgroundPowerSaverInternal.this.screenOffReceiver);
        }
    };

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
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

    public BackgroundPowerSaverInternal(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.applicationContext = applicationContext;
        this.beaconManager = BeaconManager.getInstanceForApplication(applicationContext);
        ((Application) applicationContext).registerActivityLifecycleCallbacks(this);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        int i = this.activeActivityCount + 1;
        this.activeActivityCount = i;
        if (i < 1) {
            LogManager.d(TAG, "reset active activity count on resume.  It was %s", Integer.valueOf(i));
            this.activeActivityCount = 1;
        }
        this.beaconManager.setBackgroundMode(false);
        LogManager.d(TAG, "activity resumed: %s active activities: %s", activity, Integer.valueOf(this.activeActivityCount));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        int i = this.activeActivityCount - 1;
        this.activeActivityCount = i;
        LogManager.d(TAG, "activity paused: %s active activities: %s", activity, Integer.valueOf(i));
        if (this.activeActivityCount < 1) {
            LogManager.d(TAG, "setting background mode", new Object[0]);
            this.beaconManager.setBackgroundMode(true);
        }
    }

    public void enableDefaultBackgroundStateInference() {
        if (this.beaconManager.isBackgroundModeUninitialized()) {
            if (methodCalledByApplicationOnCreate()) {
                inferBackground("application.onCreate in the call stack");
            } else if (!((PowerManager) this.applicationContext.getSystemService("power")).isInteractive()) {
                inferBackground("the screen being off");
            } else {
                this.applicationContext.getApplicationContext().registerReceiver(this.screenOffReceiver, new IntentFilter("android.intent.action.SCREEN_OFF"));
            }
        }
        if (this.beaconManager.isBackgroundModeUninitialized()) {
            LogManager.i(TAG, "Background mode not set.  We assume we are in the foreground.", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void inferBackground(String str) {
        if (this.beaconManager.isBackgroundModeUninitialized()) {
            LogManager.i(TAG, "We have inferred by " + str + " that we are in the background.", new Object[0]);
            this.beaconManager.setBackgroundModeInternal(true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x004c, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean methodCalledByApplicationOnCreate() throws java.lang.ClassNotFoundException {
        /*
            r9 = this;
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            java.lang.StackTraceElement[] r7 = r0.getStackTrace()
            java.lang.Class<android.app.Application> r0 = android.app.Application.class
            java.lang.String r6 = r0.getCanonicalName()
            int r5 = r7.length
            r8 = 0
            r4 = r8
        L11:
            if (r4 >= r5) goto L4f
            r3 = r7[r4]
            java.lang.String r1 = r3.getMethodName()
            java.lang.String r0 = "onCreate"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L4c
            java.lang.String r0 = r3.getClassName()
            boolean r0 = r6.equals(r0)
            r2 = 1
            if (r0 == 0) goto L2d
            return r2
        L2d:
            java.lang.String r0 = r3.getClassName()
            if (r0 == 0) goto L4c
            java.lang.String r0 = r3.getClassName()     // Catch: java.lang.ClassNotFoundException -> L4c
            java.lang.Class r1 = java.lang.Class.forName(r0)     // Catch: java.lang.ClassNotFoundException -> L4c
        L3b:
            java.lang.Class r1 = r1.getSuperclass()     // Catch: java.lang.ClassNotFoundException -> L4c
            if (r1 == 0) goto L4c
            java.lang.String r0 = r1.getCanonicalName()     // Catch: java.lang.ClassNotFoundException -> L4c
            boolean r0 = r6.equals(r0)     // Catch: java.lang.ClassNotFoundException -> L4c
            if (r0 == 0) goto L3b
            return r2
        L4c:
            int r4 = r4 + 1
            goto L11
        L4f:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: org.altbeacon.beacon.powersave.BackgroundPowerSaverInternal.methodCalledByApplicationOnCreate():boolean");
    }
}
