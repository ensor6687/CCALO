package com.phonegap.plugin.mobileaccessibility;

import android.view.accessibility.AccessibilityManager;
import java.lang.reflect.InvocationTargetException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class IceCreamSandwichMobileAccessibilityHelper extends DonutMobileAccessibilityHelper {
    private AccessibilityManager.AccessibilityStateChangeListener mAccessibilityStateChangeListener;

    @Override // com.phonegap.plugin.mobileaccessibility.DonutMobileAccessibilityHelper, com.phonegap.plugin.mobileaccessibility.AbstractMobileAccessibilityHelper
    public boolean isScreenReaderRunning() {
        return this.mAccessibilityManager.getEnabledAccessibilityServiceList(1).size() > 0;
    }

    @Override // com.phonegap.plugin.mobileaccessibility.DonutMobileAccessibilityHelper, com.phonegap.plugin.mobileaccessibility.AbstractMobileAccessibilityHelper
    public void addStateChangeListeners() {
        if (this.mAccessibilityStateChangeListener == null) {
            this.mAccessibilityStateChangeListener = new InternalAccessibilityStateChangeListener();
        }
        this.mAccessibilityManager.addAccessibilityStateChangeListener(this.mAccessibilityStateChangeListener);
    }

    @Override // com.phonegap.plugin.mobileaccessibility.DonutMobileAccessibilityHelper, com.phonegap.plugin.mobileaccessibility.AbstractMobileAccessibilityHelper
    public void removeStateChangeListeners() {
        this.mAccessibilityManager.removeAccessibilityStateChangeListener(this.mAccessibilityStateChangeListener);
        this.mAccessibilityStateChangeListener = null;
    }

    @Override // com.phonegap.plugin.mobileaccessibility.DonutMobileAccessibilityHelper, com.phonegap.plugin.mobileaccessibility.AbstractMobileAccessibilityHelper
    public double getTextZoom() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            Object objInvoke = this.mView.getClass().getMethod("getSettings", new Class[0]).invoke(this.mView, new Object[0]);
            return Double.valueOf(objInvoke.getClass().getMethod("getTextZoom", new Class[0]).invoke(objInvoke, new Object[0]).toString()).doubleValue();
        } catch (ClassCastException e) {
            e.printStackTrace();
            return 100.0d;
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
            return 100.0d;
        } catch (NoSuchMethodException e3) {
            e3.printStackTrace();
            return 100.0d;
        } catch (InvocationTargetException e4) {
            e4.printStackTrace();
            return 100.0d;
        }
    }

    @Override // com.phonegap.plugin.mobileaccessibility.DonutMobileAccessibilityHelper, com.phonegap.plugin.mobileaccessibility.AbstractMobileAccessibilityHelper
    public void setTextZoom(double d) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            Object objInvoke = this.mView.getClass().getMethod("getSettings", new Class[0]).invoke(this.mView, new Object[0]);
            objInvoke.getClass().getMethod("setTextZoom", Integer.TYPE).invoke(objInvoke, Integer.valueOf((int) d));
        } catch (ClassCastException e) {
            e.printStackTrace();
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
        } catch (NoSuchMethodException e3) {
            e3.printStackTrace();
        } catch (InvocationTargetException e4) {
            e4.printStackTrace();
        }
    }

    public class InternalAccessibilityStateChangeListener implements AccessibilityManager.AccessibilityStateChangeListener {
        private InternalAccessibilityStateChangeListener() {
        }

        @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
        public void onAccessibilityStateChanged(boolean z) {
            IceCreamSandwichMobileAccessibilityHelper.this.mMobileAccessibility.onAccessibilityStateChanged(z);
        }
    }
}
