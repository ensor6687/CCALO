package com.twca.twid.data.entity;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public abstract class f implements Comparable<f> {

    /* renamed from: a, reason: collision with root package name */
    public long f187a;
    public String b;
    public String c;

    @Override // java.lang.Comparable
    public final int compareTo(f fVar) {
        long j = this.f187a;
        long j2 = fVar.f187a;
        if (j < j2) {
            return -1;
        }
        return j == j2 ? 0 : 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.f187a == ((f) obj).f187a;
    }

    public final int hashCode() {
        long j = this.f187a;
        return (int) (j ^ (j >>> 32));
    }
}
