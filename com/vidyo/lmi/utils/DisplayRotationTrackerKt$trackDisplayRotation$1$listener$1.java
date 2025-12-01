package com.vidyo.lmi.utils;

import android.hardware.display.DisplayManager;
import android.view.Display;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: DisplayRotationTracker.kt */
@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0006\u0010\b\u001a\u00020\u0003¨\u0006\t"}, d2 = {"com/vidyo/lmi/utils/DisplayRotationTrackerKt$trackDisplayRotation$1$listener$1", "Landroid/hardware/display/DisplayManager$DisplayListener;", "onDisplayAdded", "", "displayId", "", "onDisplayChanged", "onDisplayRemoved", "trigger", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class DisplayRotationTrackerKt$trackDisplayRotation$1$listener$1 implements DisplayManager.DisplayListener {
    final /* synthetic */ ProducerScope<Integer> $$this$channelFlow;
    final /* synthetic */ DisplayManager $service;

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayAdded(int displayId) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayRemoved(int displayId) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    DisplayRotationTrackerKt$trackDisplayRotation$1$listener$1(DisplayManager displayManager, ProducerScope<? super Integer> producerScope) {
        this.$service = displayManager;
        this.$$this$channelFlow = producerScope;
    }

    public final void trigger() {
        int i;
        Display[] displays = this.$service.getDisplays();
        Intrinsics.checkNotNullExpressionValue(displays, "service.displays");
        Display display = (Display) ArraysKt.firstOrNull(displays);
        Integer numValueOf = display != null ? Integer.valueOf(display.getRotation()) : null;
        if (numValueOf != null && numValueOf.intValue() == 1) {
            i = 90;
        } else if (numValueOf != null && numValueOf.intValue() == 2) {
            i = 180;
        } else {
            i = (numValueOf != null && numValueOf.intValue() == 3) ? 270 : 0;
        }
        this.$$this$channelFlow.mo1988trySendJP2dKIU(Integer.valueOf(i));
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayChanged(int displayId) {
        BuildersKt__Builders_commonKt.launch$default(this.$$this$channelFlow, null, null, new DisplayRotationTrackerKt$trackDisplayRotation$1$listener$1$onDisplayChanged$1(this, null), 3, null);
    }
}
