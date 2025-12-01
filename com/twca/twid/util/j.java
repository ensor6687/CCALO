package com.twca.twid.util;

import android.content.Context;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public static final Logger f202a = LoggerFactory.getLogger((Class<?>) j.class);

    public static void a(Context context, View view) {
        Logger logger = f202a;
        logger.trace("clearSoftInput, root view: {}", view);
        InputMethodManager inputMethodManager = (InputMethodManager) context.getSystemService("input_method");
        View viewFindFocus = view.findFocus();
        logger.trace("clearSoftInput, current focus: {}", viewFindFocus);
        if (inputMethodManager == null || viewFindFocus == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(viewFindFocus.getWindowToken(), 0);
    }
}
