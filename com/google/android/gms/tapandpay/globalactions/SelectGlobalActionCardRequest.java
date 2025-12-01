package com.google.android.gms.tapandpay.globalactions;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* compiled from: com.google.android.gms:play-services-tapandpay@@17.0.1 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class SelectGlobalActionCardRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<SelectGlobalActionCardRequest> CREATOR = new zzh();
    private int zza;
    private String zzb;
    private int zzc;

    private SelectGlobalActionCardRequest() {
    }

    SelectGlobalActionCardRequest(int i, String str, int i2) {
        this.zza = i;
        this.zzb = str;
        this.zzc = i2;
    }

    /* compiled from: com.google.android.gms:play-services-tapandpay@@17.0.1 */
    public static final class Builder {
        private final SelectGlobalActionCardRequest zza;

        public Builder() {
            this.zza = new SelectGlobalActionCardRequest();
        }

        public Builder(SelectGlobalActionCardRequest selectGlobalActionCardRequest) {
            SelectGlobalActionCardRequest selectGlobalActionCardRequest2 = new SelectGlobalActionCardRequest();
            this.zza = selectGlobalActionCardRequest2;
            selectGlobalActionCardRequest2.zza = selectGlobalActionCardRequest.zza;
            selectGlobalActionCardRequest2.zzb = selectGlobalActionCardRequest.zzb;
            selectGlobalActionCardRequest2.zzc = selectGlobalActionCardRequest.zzc;
        }

        public final Builder setCardType(int i) {
            this.zza.zza = i;
            return this;
        }

        public final Builder setCardId(String str) {
            this.zza.zzb = str;
            return this;
        }

        public final Builder setSelectionTimeoutMs(int i) {
            this.zza.zzc = i;
            return this;
        }

        public final SelectGlobalActionCardRequest build() {
            return this.zza;
        }
    }

    public final int getCardType() {
        return this.zza;
    }

    public final String getCardId() {
        return this.zzb;
    }

    public final int getSelectionTimeoutMs() {
        return this.zzc;
    }

    public final int hashCode() {
        return Objects.hashCode(Integer.valueOf(this.zza), this.zzb, Integer.valueOf(this.zzc));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SelectGlobalActionCardRequest) {
            SelectGlobalActionCardRequest selectGlobalActionCardRequest = (SelectGlobalActionCardRequest) obj;
            if (Objects.equal(Integer.valueOf(this.zza), Integer.valueOf(selectGlobalActionCardRequest.zza)) && Objects.equal(this.zzb, selectGlobalActionCardRequest.zzb) && Objects.equal(Integer.valueOf(this.zzc), Integer.valueOf(selectGlobalActionCardRequest.zzc))) {
                return true;
            }
        }
        return false;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 2, getCardType());
        SafeParcelWriter.writeString(parcel, 3, getCardId(), false);
        SafeParcelWriter.writeInt(parcel, 4, getSelectionTimeoutMs());
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
