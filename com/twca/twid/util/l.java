package com.twca.twid.util;

import java.util.ArrayList;
import java.util.Iterator;
import org.slf4j.LoggerFactory;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f203a = 0;

    static {
        LoggerFactory.getLogger((Class<?>) l.class);
    }

    public static int a() {
        return Runtime.getRuntime().availableProcessors();
    }

    public static String a(ArrayList arrayList) {
        if (arrayList.size() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        Iterator it2 = arrayList.iterator();
        Object next = it2.next();
        sb.append(next instanceof CharSequence ? (CharSequence) next : next.toString());
        while (it2.hasNext()) {
            Object next2 = it2.next();
            sb.append("||").append(next2 instanceof CharSequence ? (CharSequence) next2 : next2.toString());
        }
        return sb.toString();
    }
}
