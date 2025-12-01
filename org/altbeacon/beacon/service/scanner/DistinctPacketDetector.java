package org.altbeacon.beacon.service.scanner;

import java.nio.ByteBuffer;
import java.util.HashSet;
import java.util.Set;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class DistinctPacketDetector {
    private static final int MAX_PACKETS_TO_TRACK = 1000;
    private final Set<ByteBuffer> mDistinctPacketsDetected = new HashSet();

    public void clearDetections() {
        this.mDistinctPacketsDetected.clear();
    }

    public boolean isPacketDistinct(String str, byte[] bArr) {
        byte[] bytes = str.getBytes();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bytes.length + bArr.length);
        byteBufferAllocate.put(bytes);
        byteBufferAllocate.put(bArr);
        byteBufferAllocate.rewind();
        if (this.mDistinctPacketsDetected.size() == 1000) {
            return this.mDistinctPacketsDetected.contains(byteBufferAllocate);
        }
        return this.mDistinctPacketsDetected.add(byteBufferAllocate);
    }
}
