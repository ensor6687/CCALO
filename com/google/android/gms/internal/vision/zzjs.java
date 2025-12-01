package com.google.android.gms.internal.vision;

import java.io.IOException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzjs extends IOException {
    public zzjs(String str) {
        super(str);
    }

    public zzjs(String str, Exception exc) {
        super(str, exc);
    }

    static zzjs zzht() {
        return new zzjs("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either than the input has been truncated or that an embedded message misreported its own length.");
    }

    static zzjs zzhu() {
        return new zzjs("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    static zzjs zzhv() {
        return new zzjs("CodedInputStream encountered a malformed varint.");
    }
}
