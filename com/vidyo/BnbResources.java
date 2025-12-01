package com.vidyo;

import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BanubaHelpers.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/vidyo/BnbResources;", "", "root", "Ljava/io/File;", "backgroundBlurEffect", "virtualBackgroundEffect", "(Ljava/io/File;Ljava/io/File;Ljava/io/File;)V", "getBackgroundBlurEffect", "()Ljava/io/File;", "getRoot", "getVirtualBackgroundEffect", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final /* data */ class BnbResources {
    private final File backgroundBlurEffect;
    private final File root;
    private final File virtualBackgroundEffect;

    public static /* synthetic */ BnbResources copy$default(BnbResources bnbResources, File file, File file2, File file3, int i, Object obj) {
        if ((i & 1) != 0) {
            file = bnbResources.root;
        }
        if ((i & 2) != 0) {
            file2 = bnbResources.backgroundBlurEffect;
        }
        if ((i & 4) != 0) {
            file3 = bnbResources.virtualBackgroundEffect;
        }
        return bnbResources.copy(file, file2, file3);
    }

    /* renamed from: component1, reason: from getter */
    public final File getRoot() {
        return this.root;
    }

    /* renamed from: component2, reason: from getter */
    public final File getBackgroundBlurEffect() {
        return this.backgroundBlurEffect;
    }

    /* renamed from: component3, reason: from getter */
    public final File getVirtualBackgroundEffect() {
        return this.virtualBackgroundEffect;
    }

    public final BnbResources copy(File root, File backgroundBlurEffect, File virtualBackgroundEffect) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(backgroundBlurEffect, "backgroundBlurEffect");
        Intrinsics.checkNotNullParameter(virtualBackgroundEffect, "virtualBackgroundEffect");
        return new BnbResources(root, backgroundBlurEffect, virtualBackgroundEffect);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BnbResources)) {
            return false;
        }
        BnbResources bnbResources = (BnbResources) other;
        return Intrinsics.areEqual(this.root, bnbResources.root) && Intrinsics.areEqual(this.backgroundBlurEffect, bnbResources.backgroundBlurEffect) && Intrinsics.areEqual(this.virtualBackgroundEffect, bnbResources.virtualBackgroundEffect);
    }

    public int hashCode() {
        return (((this.root.hashCode() * 31) + this.backgroundBlurEffect.hashCode()) * 31) + this.virtualBackgroundEffect.hashCode();
    }

    public String toString() {
        return "BnbResources(root=" + this.root + ", backgroundBlurEffect=" + this.backgroundBlurEffect + ", virtualBackgroundEffect=" + this.virtualBackgroundEffect + ")";
    }

    public BnbResources(File root, File backgroundBlurEffect, File virtualBackgroundEffect) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(backgroundBlurEffect, "backgroundBlurEffect");
        Intrinsics.checkNotNullParameter(virtualBackgroundEffect, "virtualBackgroundEffect");
        this.root = root;
        this.backgroundBlurEffect = backgroundBlurEffect;
        this.virtualBackgroundEffect = virtualBackgroundEffect;
    }

    public final File getRoot() {
        return this.root;
    }

    public final File getBackgroundBlurEffect() {
        return this.backgroundBlurEffect;
    }

    public final File getVirtualBackgroundEffect() {
        return this.virtualBackgroundEffect;
    }
}
