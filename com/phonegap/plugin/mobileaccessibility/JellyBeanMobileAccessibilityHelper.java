package com.phonegap.plugin.mobileaccessibility;

import android.view.accessibility.AccessibilityEvent;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class JellyBeanMobileAccessibilityHelper extends IceCreamSandwichMobileAccessibilityHelper {
    @Override // com.phonegap.plugin.mobileaccessibility.DonutMobileAccessibilityHelper, com.phonegap.plugin.mobileaccessibility.AbstractMobileAccessibilityHelper
    public void initialize(MobileAccessibility mobileAccessibility) {
        super.initialize(mobileAccessibility);
        this.mParent = this.mView.getParentForAccessibility();
    }

    @Override // com.phonegap.plugin.mobileaccessibility.DonutMobileAccessibilityHelper, com.phonegap.plugin.mobileaccessibility.AbstractMobileAccessibilityHelper
    public void announceForAccessibility(CharSequence charSequence) {
        if (!this.mAccessibilityManager.isEnabled() || this.mParent == null) {
            return;
        }
        this.mAccessibilityManager.interrupt();
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(16384);
        this.mView.onInitializeAccessibilityEvent(accessibilityEventObtain);
        accessibilityEventObtain.getText().add(charSequence);
        accessibilityEventObtain.setContentDescription(null);
        this.mParent.requestSendAccessibilityEvent(this.mView, accessibilityEventObtain);
    }
}
