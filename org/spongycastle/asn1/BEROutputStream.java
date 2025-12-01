package org.spongycastle.asn1;

import java.io.IOException;
import java.io.OutputStream;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class BEROutputStream extends DEROutputStream {
    public BEROutputStream(OutputStream outputStream) {
        super(outputStream);
    }

    public void writeObject(Object obj) throws IOException {
        if (obj == null) {
            writeNull();
        } else if (obj instanceof ASN1Primitive) {
            ((ASN1Primitive) obj).encode(this);
        } else {
            if (obj instanceof ASN1Encodable) {
                ((ASN1Encodable) obj).toASN1Primitive().encode(this);
                return;
            }
            throw new IOException("object not BEREncodable");
        }
    }
}
