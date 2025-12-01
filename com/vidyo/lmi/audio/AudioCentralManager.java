package com.vidyo.lmi.audio;

import android.content.Context;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AudioCentralManager.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0001J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u0001R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00010\u0006j\b\u0012\u0004\u0012\u00020\u0001`\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/vidyo/lmi/audio/AudioCentralManager;", "", "()V", "central", "Lcom/vidyo/lmi/audio/AudioCentral;", "tokens", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "obtain", "context", "Landroid/content/Context;", "token", "release", "", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class AudioCentralManager {
    private static AudioCentral central = null;
    public static final AudioCentralManager INSTANCE = new AudioCentralManager();
    private static final ArrayList<Object> tokens = new ArrayList<>();

    private AudioCentralManager() {
    }

    public final AudioCentral obtain(Context context, Object token) {
        AudioCentral audioCentral;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(token, "token");
        ArrayList<Object> arrayList = tokens;
        synchronized (arrayList) {
            arrayList.add(token);
            audioCentral = central;
            if (audioCentral == null) {
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
                audioCentral = new AudioCentral(applicationContext);
                central = audioCentral;
            }
        }
        return audioCentral;
    }

    public final void release(Object token) {
        Intrinsics.checkNotNullParameter(token, "token");
        ArrayList<Object> arrayList = tokens;
        synchronized (arrayList) {
            if (arrayList.remove(token) && arrayList.isEmpty()) {
                AudioCentral audioCentral = central;
                if (audioCentral != null) {
                    audioCentral.release();
                }
                central = null;
            }
            Unit unit = Unit.INSTANCE;
        }
    }
}
