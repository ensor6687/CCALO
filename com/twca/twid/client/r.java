package com.twca.twid.client;

import java.util.EnumMap;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public enum r {
    OK,
    TWID_NOT_INSTALLED,
    PARAM_INVALID,
    PLAINTEXT_ABSENT,
    APPNAME_UNAVAILABLE,
    TOKEN_UNAVAILABLE,
    APPNAME_INVALID,
    TOKEN_INVALID,
    TOKEN_EXPIRED,
    TOKEN_UNKNOWN_ERROR,
    CERT_NOT_APPLIED,
    CERT_UNAVAILABLE,
    SIGNING_TIME_UNAVAILABLE,
    GENERAL_ERROR,
    APP_OUT_OF_DATE;

    public static final EnumMap<r, String> p = new EnumMap<>(r.class);
}
