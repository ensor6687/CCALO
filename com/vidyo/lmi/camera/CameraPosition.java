package com.vidyo.lmi.camera;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: CameraPosition.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0080\u0001\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lcom/vidyo/lmi/camera/CameraPosition;", "", "jniValue", "", "androidValue", "(Ljava/lang/String;III)V", "getAndroidValue", "()I", "getJniValue", "Front", "Back", "External", "Companion", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public enum CameraPosition {
    Front(0, 0),
    Back(1, 1),
    External(2, 2);


    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int androidValue;
    private final int jniValue;

    CameraPosition(int i, int i2) {
        this.jniValue = i;
        this.androidValue = i2;
    }

    public final int getAndroidValue() {
        return this.androidValue;
    }

    public final int getJniValue() {
        return this.jniValue;
    }

    /* compiled from: CameraPosition.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0015\u0010\b\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/vidyo/lmi/camera/CameraPosition$Companion;", "", "()V", "fromAndroid", "Lcom/vidyo/lmi/camera/CameraPosition;", "value", "", "(Ljava/lang/Integer;)Lcom/vidyo/lmi/camera/CameraPosition;", "fromJniValue", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final CameraPosition fromJniValue(Integer value) {
            CameraPosition cameraPosition;
            CameraPosition[] cameraPositionArrValues = CameraPosition.values();
            int length = cameraPositionArrValues.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    cameraPosition = null;
                    break;
                }
                cameraPosition = cameraPositionArrValues[i];
                int jniValue = cameraPosition.getJniValue();
                if (value != null && jniValue == value.intValue()) {
                    break;
                }
                i++;
            }
            return cameraPosition == null ? CameraPosition.External : cameraPosition;
        }

        public final CameraPosition fromAndroid(Integer value) {
            CameraPosition cameraPosition;
            CameraPosition[] cameraPositionArrValues = CameraPosition.values();
            int length = cameraPositionArrValues.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    cameraPosition = null;
                    break;
                }
                cameraPosition = cameraPositionArrValues[i];
                int androidValue = cameraPosition.getAndroidValue();
                if (value != null && androidValue == value.intValue()) {
                    break;
                }
                i++;
            }
            return cameraPosition == null ? CameraPosition.External : cameraPosition;
        }
    }
}
