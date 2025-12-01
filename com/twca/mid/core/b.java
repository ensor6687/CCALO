package com.twca.mid.core;

import android.util.Log;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;
import org.apache.commons.io.IOUtils;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f68a = false;
    public static final ArrayList b = new ArrayList();
    public static final int c = 2;

    public static void a(String str) {
        if (3 >= c) {
            if (f68a) {
                Log.d("b", str);
            }
            c("[debug]", str);
        }
    }

    public static void a(String str, String str2) {
        if (3 >= c) {
            if (f68a) {
                Log.d(str, str2);
            }
            c("[debug]", str2);
        }
    }

    public static void b(String str) {
        if (6 >= c) {
            if (f68a) {
                Log.e("b", str);
            }
            c("[error]", str);
        }
    }

    public static void b(String str, String str2) {
        if (6 >= c) {
            if (f68a) {
                Log.e(str, str2);
            }
            c("[error]", str2);
        }
    }

    public static void c(String str) {
        if (5 >= c) {
            if (f68a) {
                Log.w("b", str);
            }
            c("[warn]", str);
        }
    }

    public static void c(String str, String str2) {
        b.add(new SimpleDateFormat("yyyy/MM/dd HH:mm:ss", Locale.ENGLISH).format(Calendar.getInstance().getTime()) + ": " + str + " " + str2 + IOUtils.LINE_SEPARATOR_UNIX);
    }
}
