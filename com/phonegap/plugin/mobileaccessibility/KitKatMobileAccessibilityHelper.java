package com.phonegap.plugin.mobileaccessibility;

import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.CaptioningManager;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class KitKatMobileAccessibilityHelper extends JellyBeanMobileAccessibilityHelper {
    private CaptioningManager.CaptioningChangeListener mCaptioningChangeListener;
    private CaptioningManager mCaptioningManager;
    private AccessibilityManager.TouchExplorationStateChangeListener mTouchExplorationStateChangeListener;

    @Override // com.phonegap.plugin.mobileaccessibility.JellyBeanMobileAccessibilityHelper, com.phonegap.plugin.mobileaccessibility.DonutMobileAccessibilityHelper, com.phonegap.plugin.mobileaccessibility.AbstractMobileAccessibilityHelper
    public void initialize(MobileAccessibility mobileAccessibility) {
        super.initialize(mobileAccessibility);
        this.mCaptioningManager = (CaptioningManager) mobileAccessibility.f221cordova.getActivity().getSystemService("captioning");
    }

    @Override // com.phonegap.plugin.mobileaccessibility.IceCreamSandwichMobileAccessibilityHelper, com.phonegap.plugin.mobileaccessibility.DonutMobileAccessibilityHelper, com.phonegap.plugin.mobileaccessibility.AbstractMobileAccessibilityHelper
    public boolean isScreenReaderRunning() {
        return this.mAccessibilityManager.getEnabledAccessibilityServiceList(33).size() > 0;
    }

    @Override // com.phonegap.plugin.mobileaccessibility.DonutMobileAccessibilityHelper, com.phonegap.plugin.mobileaccessibility.AbstractMobileAccessibilityHelper
    public boolean isClosedCaptioningEnabled() {
        return this.mCaptioningManager.isEnabled();
    }

    @Override // com.phonegap.plugin.mobileaccessibility.DonutMobileAccessibilityHelper, com.phonegap.plugin.mobileaccessibility.AbstractMobileAccessibilityHelper
    public boolean isTouchExplorationEnabled() {
        return this.mAccessibilityManager.isTouchExplorationEnabled();
    }

    @Override // com.phonegap.plugin.mobileaccessibility.IceCreamSandwichMobileAccessibilityHelper, com.phonegap.plugin.mobileaccessibility.DonutMobileAccessibilityHelper, com.phonegap.plugin.mobileaccessibility.AbstractMobileAccessibilityHelper
    public void addStateChangeListeners() {
        super.addStateChangeListeners();
        if (this.mCaptioningChangeListener == null) {
            this.mCaptioningChangeListener = new CaptioningManager.CaptioningChangeListener() { // from class: com.phonegap.plugin.mobileaccessibility.KitKatMobileAccessibilityHelper.1
                @Override // android.view.accessibility.CaptioningManager.CaptioningChangeListener
                public void onEnabledChanged(boolean z) {
                    KitKatMobileAccessibilityHelper.this.onCaptioningEnabledChanged(z);
                }
            };
        }
        this.mCaptioningManager.addCaptioningChangeListener(this.mCaptioningChangeListener);
        if (this.mTouchExplorationStateChangeListener == null) {
            this.mTouchExplorationStateChangeListener = new InternalTouchExplorationStateChangeListener();
        }
        this.mAccessibilityManager.addTouchExplorationStateChangeListener(this.mTouchExplorationStateChangeListener);
    }

    @Override // com.phonegap.plugin.mobileaccessibility.IceCreamSandwichMobileAccessibilityHelper, com.phonegap.plugin.mobileaccessibility.DonutMobileAccessibilityHelper, com.phonegap.plugin.mobileaccessibility.AbstractMobileAccessibilityHelper
    public void removeStateChangeListeners() {
        super.removeStateChangeListeners();
        CaptioningManager.CaptioningChangeListener captioningChangeListener = this.mCaptioningChangeListener;
        if (captioningChangeListener != null) {
            this.mCaptioningManager.removeCaptioningChangeListener(captioningChangeListener);
            this.mCaptioningChangeListener = null;
        }
        if (this.mTouchExplorationStateChangeListener != null) {
            this.mAccessibilityManager.removeTouchExplorationStateChangeListener(this.mTouchExplorationStateChangeListener);
            this.mTouchExplorationStateChangeListener = null;
        }
    }

    public class InternalTouchExplorationStateChangeListener implements AccessibilityManager.TouchExplorationStateChangeListener {
        private InternalTouchExplorationStateChangeListener() {
        }

        @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
        public void onTouchExplorationStateChanged(boolean z) {
            KitKatMobileAccessibilityHelper.this.mMobileAccessibility.onTouchExplorationStateChanged(z);
        }
    }
}
