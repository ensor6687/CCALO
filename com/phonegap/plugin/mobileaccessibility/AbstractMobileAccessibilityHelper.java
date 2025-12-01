package com.phonegap.plugin.mobileaccessibility;

import android.view.ViewParent;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
abstract class AbstractMobileAccessibilityHelper {
    MobileAccessibility mMobileAccessibility;
    ViewParent mParent;

    public abstract void addStateChangeListeners();

    public abstract void announceForAccessibility(CharSequence charSequence);

    public abstract double getTextZoom();

    public abstract void initialize(MobileAccessibility mobileAccessibility);

    public abstract boolean isClosedCaptioningEnabled();

    public abstract boolean isScreenReaderRunning();

    public abstract boolean isTouchExplorationEnabled();

    public abstract void onAccessibilityStateChanged(boolean z);

    public abstract void onCaptioningEnabledChanged(boolean z);

    public abstract void onTouchExplorationStateChanged(boolean z);

    public abstract void removeStateChangeListeners();

    public abstract void setTextZoom(double d);

    AbstractMobileAccessibilityHelper() {
    }
}
