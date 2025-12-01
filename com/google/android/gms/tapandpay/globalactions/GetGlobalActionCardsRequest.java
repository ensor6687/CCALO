package com.google.android.gms.tapandpay.globalactions;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* compiled from: com.google.android.gms:play-services-tapandpay@@17.0.1 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class GetGlobalActionCardsRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<GetGlobalActionCardsRequest> CREATOR = new zzb();
    private int zza;
    private int zzb;
    private int zzc;

    private GetGlobalActionCardsRequest() {
    }

    GetGlobalActionCardsRequest(int i, int i2, int i3) {
        this.zza = i;
        this.zzb = i2;
        this.zzc = i3;
    }

    /* compiled from: com.google.android.gms:play-services-tapandpay@@17.0.1 */
    public static final class Builder {
        private final GetGlobalActionCardsRequest zza;

        public Builder() {
            this.zza = new GetGlobalActionCardsRequest();
        }

        public Builder(GetGlobalActionCardsRequest getGlobalActionCardsRequest) {
            GetGlobalActionCardsRequest getGlobalActionCardsRequest2 = new GetGlobalActionCardsRequest();
            this.zza = getGlobalActionCardsRequest2;
            getGlobalActionCardsRequest2.zza = getGlobalActionCardsRequest.zza;
            getGlobalActionCardsRequest2.zzb = getGlobalActionCardsRequest.zzb;
            getGlobalActionCardsRequest2.zzc = getGlobalActionCardsRequest.zzc;
        }

        public final Builder setMaxCards(int i) {
            this.zza.zza = i;
            return this;
        }

        public final Builder setCardWidthPx(int i) {
            this.zza.zzb = i;
            return this;
        }

        public final Builder setCardHeightPx(int i) {
            this.zza.zzc = i;
            return this;
        }

        public final GetGlobalActionCardsRequest build() {
            return this.zza;
        }
    }

    public final int getMaxCards() {
        return this.zza;
    }

    public final int getCardWidthPx() {
        return this.zzb;
    }

    public final int getCardHeightPx() {
        return this.zzc;
    }

    public final int hashCode() {
        return Objects.hashCode(Integer.valueOf(this.zza), Integer.valueOf(this.zzb), Integer.valueOf(this.zzc));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GetGlobalActionCardsRequest) {
            GetGlobalActionCardsRequest getGlobalActionCardsRequest = (GetGlobalActionCardsRequest) obj;
            if (Objects.equal(Integer.valueOf(this.zza), Integer.valueOf(getGlobalActionCardsRequest.zza)) && Objects.equal(Integer.valueOf(this.zzb), Integer.valueOf(getGlobalActionCardsRequest.zzb)) && Objects.equal(Integer.valueOf(this.zzc), Integer.valueOf(getGlobalActionCardsRequest.zzc))) {
                return true;
            }
        }
        return false;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, getMaxCards());
        SafeParcelWriter.writeInt(parcel, 2, getCardWidthPx());
        SafeParcelWriter.writeInt(parcel, 3, getCardHeightPx());
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
