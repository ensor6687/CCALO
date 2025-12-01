package qe;

import okhttp3.HttpUrl$Builder$ParseResult;

/* renamed from: qe.kP, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public /* synthetic */ class C0360kP {
    public static final /* synthetic */ int[] UU;

    static {
        int[] iArr = new int[HttpUrl$Builder$ParseResult.values().length];
        UU = iArr;
        try {
            iArr[HttpUrl$Builder$ParseResult.SUCCESS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            UU[HttpUrl$Builder$ParseResult.INVALID_HOST.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            UU[HttpUrl$Builder$ParseResult.UNSUPPORTED_SCHEME.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            UU[HttpUrl$Builder$ParseResult.MISSING_SCHEME.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            UU[HttpUrl$Builder$ParseResult.INVALID_PORT.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
    }
}
