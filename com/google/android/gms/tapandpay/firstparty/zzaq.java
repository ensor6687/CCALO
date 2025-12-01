package com.google.android.gms.tapandpay.firstparty;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* compiled from: com.google.android.gms:play-services-tapandpay@@17.0.1 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class zzaq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzaq> CREATOR = new zzap();
    private long zza;
    private long zzb;
    private int zzc;
    private float zzd;
    private float zze;
    private int zzf;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeLong(parcel, 1, this.zza);
        SafeParcelWriter.writeLong(parcel, 2, this.zzb);
        SafeParcelWriter.writeInt(parcel, 3, this.zzc);
        SafeParcelWriter.writeFloat(parcel, 4, this.zzd);
        SafeParcelWriter.writeFloat(parcel, 5, this.zze);
        SafeParcelWriter.writeInt(parcel, 6, this.zzf);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    public zzaq(long j, long j2, int i, float f, float f2, int i2) {
        this.zza = j;
        this.zzb = j2;
        this.zzc = i;
        this.zzd = f;
        this.zze = f2;
        this.zzf = i2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzaq) {
            zzaq zzaqVar = (zzaq) obj;
            if (Objects.equal(Long.valueOf(this.zza), Long.valueOf(zzaqVar.zza)) && Objects.equal(Long.valueOf(this.zzb), Long.valueOf(zzaqVar.zzb)) && Objects.equal(Integer.valueOf(this.zzc), Integer.valueOf(zzaqVar.zzc)) && Objects.equal(Float.valueOf(this.zzd), Float.valueOf(zzaqVar.zzd)) && Objects.equal(Float.valueOf(this.zze), Float.valueOf(zzaqVar.zze)) && Objects.equal(Integer.valueOf(this.zzf), Integer.valueOf(zzaqVar.zzf))) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(Long.valueOf(this.zza), Long.valueOf(this.zzb), Integer.valueOf(this.zzc), Float.valueOf(this.zzd), Float.valueOf(this.zze), Integer.valueOf(this.zzf));
    }

    public final String toString() {
        return Objects.toStringHelper(this).add("downTime", Long.valueOf(this.zza)).add("eventTime", Long.valueOf(this.zzb)).add("action", Integer.valueOf(this.zzc)).add("positionX", Float.valueOf(this.zzd)).add("positionY", Float.valueOf(this.zze)).add("metaState", Integer.valueOf(this.zzf)).toString();
    }
}
