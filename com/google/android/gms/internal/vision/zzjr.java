package com.google.android.gms.internal.vision;

import com.silkimen.http.HttpRequest;
import java.nio.charset.Charset;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzjr {
    protected static final Charset UTF_8 = Charset.forName(HttpRequest.CHARSET_UTF8);
    private static final Charset ISO_8859_1 = Charset.forName("ISO-8859-1");
    public static final Object zzado = new Object();

    public static void zza(zzjn zzjnVar, zzjn zzjnVar2) {
        if (zzjnVar.zzadg != null) {
            zzjnVar2.zzadg = (zzjp) zzjnVar.zzadg.clone();
        }
    }
}
