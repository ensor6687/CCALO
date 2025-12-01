package org.altbeacon.beacon.logging;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
abstract class AbstractAndroidLogger implements Logger {
    AbstractAndroidLogger() {
    }

    protected String formatString(String str, Object... objArr) {
        return objArr.length == 0 ? str : String.format(str, objArr);
    }
}
