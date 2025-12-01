package org.spongycastle.cms;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
interface CMSSecureReadable {
    InputStream getInputStream() throws IOException, CMSException;
}
