package com.vidyo.lmi;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Logger.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001:\u0001\u0006R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/vidyo/lmi/Loggable;", "", "logTag", "", "getLogTag", "()Ljava/lang/String;", "Tag", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public interface Loggable {
    String getLogTag();

    /* compiled from: Logger.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/vidyo/lmi/Loggable$Tag;", "Lcom/vidyo/lmi/Loggable;", "logTag", "", "(Ljava/lang/String;)V", "getLogTag", "()Ljava/lang/String;", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static class Tag implements Loggable {
        private final String logTag;

        public Tag(String logTag) {
            Intrinsics.checkNotNullParameter(logTag, "logTag");
            this.logTag = "Vc" + logTag;
        }

        @Override // com.vidyo.lmi.Loggable
        public String getLogTag() {
            return this.logTag;
        }
    }
}
