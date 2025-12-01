package com.phonegap.plugin.mobileaccessibility;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import java.lang.reflect.InvocationTargetException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class DonutMobileAccessibilityHelper extends AbstractMobileAccessibilityHelper {
    AccessibilityManager mAccessibilityManager;
    View mView;

    @Override // com.phonegap.plugin.mobileaccessibility.AbstractMobileAccessibilityHelper
    public void addStateChangeListeners() {
    }

    @Override // com.phonegap.plugin.mobileaccessibility.AbstractMobileAccessibilityHelper
    public boolean isClosedCaptioningEnabled() {
        return false;
    }

    @Override // com.phonegap.plugin.mobileaccessibility.AbstractMobileAccessibilityHelper
    public boolean isTouchExplorationEnabled() {
        return false;
    }

    @Override // com.phonegap.plugin.mobileaccessibility.AbstractMobileAccessibilityHelper
    public void removeStateChangeListeners() {
    }

    @Override // com.phonegap.plugin.mobileaccessibility.AbstractMobileAccessibilityHelper
    public void initialize(MobileAccessibility mobileAccessibility) {
        this.mMobileAccessibility = mobileAccessibility;
        try {
            try {
                this.mView = (WebView) mobileAccessibility.webView;
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (NoSuchMethodException e2) {
                e2.printStackTrace();
            } catch (InvocationTargetException e3) {
                e3.printStackTrace();
            }
        } catch (ClassCastException unused) {
            this.mView = (View) mobileAccessibility.webView.getClass().getMethod("getView", new Class[0]).invoke(mobileAccessibility.webView, new Object[0]);
        }
        this.mAccessibilityManager = (AccessibilityManager) this.mMobileAccessibility.f221cordova.getActivity().getSystemService("accessibility");
    }

    @Override // com.phonegap.plugin.mobileaccessibility.AbstractMobileAccessibilityHelper
    public boolean isScreenReaderRunning() {
        return this.mAccessibilityManager.isEnabled();
    }

    @Override // com.phonegap.plugin.mobileaccessibility.AbstractMobileAccessibilityHelper
    public void onAccessibilityStateChanged(boolean z) {
        this.mMobileAccessibility.onAccessibilityStateChanged(z);
    }

    @Override // com.phonegap.plugin.mobileaccessibility.AbstractMobileAccessibilityHelper
    public void onCaptioningEnabledChanged(boolean z) {
        this.mMobileAccessibility.onCaptioningEnabledChanged(z);
    }

    @Override // com.phonegap.plugin.mobileaccessibility.AbstractMobileAccessibilityHelper
    public void onTouchExplorationStateChanged(boolean z) {
        this.mMobileAccessibility.onTouchExplorationStateChanged(z);
    }

    @Override // com.phonegap.plugin.mobileaccessibility.AbstractMobileAccessibilityHelper
    public void announceForAccessibility(CharSequence charSequence) {
        if (this.mAccessibilityManager.isEnabled()) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(8);
            accessibilityEventObtain.getText().add(charSequence);
            accessibilityEventObtain.setEnabled(this.mView.isEnabled());
            accessibilityEventObtain.setClassName(this.mView.getClass().getName());
            accessibilityEventObtain.setPackageName(this.mView.getContext().getPackageName());
            accessibilityEventObtain.setContentDescription(null);
            this.mAccessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
        }
    }

    @Override // com.phonegap.plugin.mobileaccessibility.AbstractMobileAccessibilityHelper
    public double getTextZoom() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        WebSettings.TextSize textSize = WebSettings.TextSize.NORMAL;
        try {
            Object objInvoke = this.mView.getClass().getMethod("getSettings", new Class[0]).invoke(this.mView, new Object[0]);
            textSize = (WebSettings.TextSize) objInvoke.getClass().getMethod("getTextSize", new Class[0]).invoke(objInvoke, new Object[0]);
        } catch (ClassCastException e) {
            e.printStackTrace();
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
        } catch (NoSuchMethodException e3) {
            e3.printStackTrace();
        } catch (InvocationTargetException e4) {
            e4.printStackTrace();
        }
        int i = AnonymousClass1.$SwitchMap$android$webkit$WebSettings$TextSize[textSize.ordinal()];
        if (i == 1) {
            return 200.0d;
        }
        if (i == 2) {
            return 150.0d;
        }
        if (i != 3) {
            return i != 4 ? 100.0d : 50.0d;
        }
        return 75.0d;
    }

    /* renamed from: com.phonegap.plugin.mobileaccessibility.DonutMobileAccessibilityHelper$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$android$webkit$WebSettings$TextSize;

        static {
            int[] iArr = new int[WebSettings.TextSize.values().length];
            $SwitchMap$android$webkit$WebSettings$TextSize = iArr;
            try {
                iArr[WebSettings.TextSize.LARGEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$android$webkit$WebSettings$TextSize[WebSettings.TextSize.LARGER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$android$webkit$WebSettings$TextSize[WebSettings.TextSize.SMALLER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$android$webkit$WebSettings$TextSize[WebSettings.TextSize.SMALLEST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @Override // com.phonegap.plugin.mobileaccessibility.AbstractMobileAccessibilityHelper
    public void setTextZoom(double d) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        WebSettings.TextSize textSize = WebSettings.TextSize.SMALLEST;
        if (d > 115.0d) {
            textSize = WebSettings.TextSize.LARGEST;
        } else if (d > 100.0d) {
            textSize = WebSettings.TextSize.LARGER;
        } else if (d == 100.0d) {
            textSize = WebSettings.TextSize.NORMAL;
        } else if (d > 50.0d) {
            textSize = WebSettings.TextSize.SMALLER;
        }
        try {
            Object objInvoke = this.mView.getClass().getMethod("getSettings", new Class[0]).invoke(this.mView, new Object[0]);
            objInvoke.getClass().getMethod("setTextSize", WebSettings.TextSize.class).invoke(objInvoke, textSize);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (NoSuchMethodException e2) {
            e2.printStackTrace();
        } catch (InvocationTargetException e3) {
            e3.printStackTrace();
        }
    }
}
