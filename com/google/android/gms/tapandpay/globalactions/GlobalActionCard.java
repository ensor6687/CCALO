package com.google.android.gms.tapandpay.globalactions;

import android.app.PendingIntent;
import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: com.google.android.gms:play-services-tapandpay@@17.0.1 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class GlobalActionCard extends AbstractSafeParcelable {
    public static final Parcelable.Creator<GlobalActionCard> CREATOR = new zzf();
    private int zza;
    private String zzb;
    private Bitmap zzc;
    private String zzd;
    private String zze;
    private String zzf;
    private Bitmap zzg;
    private PendingIntent zzh;

    /* compiled from: com.google.android.gms:play-services-tapandpay@@17.0.1 */
    @Retention(RetentionPolicy.SOURCE)
    public @interface CardType {
        public static final int CTA = 3;
        public static final int GLOBAL_ACTIONS_DISMISSED = 4;
        public static final int PASS = 1;
        public static final int PAYMENT = 2;
        public static final int UNKNOWN = 0;
    }

    private GlobalActionCard() {
    }

    GlobalActionCard(int i, String str, Bitmap bitmap, String str2, String str3, String str4, Bitmap bitmap2, PendingIntent pendingIntent) {
        this.zza = i;
        this.zzb = str;
        this.zzc = bitmap;
        this.zzd = str2;
        this.zze = str3;
        this.zzf = str4;
        this.zzg = bitmap2;
        this.zzh = pendingIntent;
    }

    /* compiled from: com.google.android.gms:play-services-tapandpay@@17.0.1 */
    public static final class Builder {
        private final GlobalActionCard zza;

        public Builder() {
            this.zza = new GlobalActionCard();
        }

        public Builder(GlobalActionCard globalActionCard) {
            GlobalActionCard globalActionCard2 = new GlobalActionCard();
            this.zza = globalActionCard2;
            globalActionCard2.zza = globalActionCard.zza;
            globalActionCard2.zzb = globalActionCard.zzb;
            globalActionCard2.zzc = globalActionCard.zzc;
            globalActionCard2.zzd = globalActionCard.zzd;
            globalActionCard2.zze = globalActionCard.zze;
            globalActionCard2.zzf = globalActionCard.zzf;
            globalActionCard2.zzg = globalActionCard.zzg;
            globalActionCard2.zzh = globalActionCard.zzh;
        }

        public final Builder setCardType(int i) {
            this.zza.zza = i;
            return this;
        }

        public final Builder setCardId(String str) {
            this.zza.zzb = str;
            return this;
        }

        public final Builder setCardImage(Bitmap bitmap) {
            this.zza.zzc = bitmap;
            return this;
        }

        public final Builder setContentDescription(String str) {
            this.zza.zzd = str;
            return this;
        }

        public final Builder setMessageText(String str) {
            this.zza.zze = str;
            return this;
        }

        public final Builder setDeviceLockedMessageText(String str) {
            this.zza.zzf = str;
            return this;
        }

        public final Builder setMessageIcon(Bitmap bitmap) {
            this.zza.zzg = bitmap;
            return this;
        }

        public final Builder setPendingIntent(PendingIntent pendingIntent) {
            this.zza.zzh = pendingIntent;
            return this;
        }

        public final GlobalActionCard build() {
            return this.zza;
        }
    }

    public final int getCardType() {
        return this.zza;
    }

    public final String getCardId() {
        return this.zzb;
    }

    public final Bitmap getCardImage() {
        return this.zzc;
    }

    public final String getContentDescription() {
        return this.zzd;
    }

    public final String getMessageText() {
        return this.zze;
    }

    public final String getDeviceLockedMessageText() {
        return this.zzf;
    }

    public final Bitmap getMessageIcon() {
        return this.zzg;
    }

    public final PendingIntent getPendingIntent() {
        return this.zzh;
    }

    public final int hashCode() {
        return Objects.hashCode(Integer.valueOf(this.zza), this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GlobalActionCard) {
            GlobalActionCard globalActionCard = (GlobalActionCard) obj;
            if (Objects.equal(Integer.valueOf(this.zza), Integer.valueOf(globalActionCard.zza)) && Objects.equal(this.zzb, globalActionCard.zzb) && Objects.equal(this.zzc, globalActionCard.zzc) && Objects.equal(this.zzd, globalActionCard.zzd) && Objects.equal(this.zze, globalActionCard.zze) && Objects.equal(this.zzf, globalActionCard.zzf) && Objects.equal(this.zzg, globalActionCard.zzg) && Objects.equal(this.zzh, globalActionCard.zzh)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, getCardType());
        SafeParcelWriter.writeString(parcel, 2, getCardId(), false);
        SafeParcelWriter.writeParcelable(parcel, 3, getCardImage(), i, false);
        SafeParcelWriter.writeString(parcel, 4, getContentDescription(), false);
        SafeParcelWriter.writeString(parcel, 5, getMessageText(), false);
        SafeParcelWriter.writeParcelable(parcel, 6, getMessageIcon(), i, false);
        SafeParcelWriter.writeParcelable(parcel, 7, getPendingIntent(), i, false);
        SafeParcelWriter.writeString(parcel, 8, getDeviceLockedMessageText(), false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
