package com.google.android.gms.tapandpay.issuer;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* compiled from: com.google.android.gms:play-services-tapandpay@@17.0.1 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class UserAddress extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<UserAddress> CREATOR = new zzc();
    String zza;
    String zzb;
    String zzc;
    String zzd;
    String zze;
    String zzf;
    String zzg;
    String zzh;
    private String zzi;
    private String zzj;
    private String zzk;
    private String zzl;
    private boolean zzm;
    private String zzn;
    private String zzo;

    /* compiled from: com.google.android.gms:play-services-tapandpay@@17.0.1 */
    public final class Builder {
        public Builder() {
        }

        public final Builder setName(String str) {
            UserAddress.this.zza = str;
            return this;
        }

        public final Builder setAddress1(String str) {
            UserAddress.this.zzb = str;
            return this;
        }

        public final Builder setAddress2(String str) {
            UserAddress.this.zzc = str;
            return this;
        }

        public final Builder setAdministrativeArea(String str) {
            UserAddress.this.zzd = str;
            return this;
        }

        public final Builder setLocality(String str) {
            UserAddress.this.zze = str;
            return this;
        }

        public final Builder setCountryCode(String str) {
            UserAddress.this.zzf = str;
            return this;
        }

        public final Builder setPostalCode(String str) {
            UserAddress.this.zzg = str;
            return this;
        }

        public final Builder setPhoneNumber(String str) {
            UserAddress.this.zzh = str;
            return this;
        }

        public final UserAddress build() {
            return UserAddress.this;
        }
    }

    public static Builder newBuilder() {
        return new UserAddress().new Builder();
    }

    public static UserAddress fromIntent(Intent intent) {
        if (intent == null || !intent.hasExtra("com.google.android.gms.identity.intents.EXTRA_ADDRESS")) {
            return null;
        }
        return (UserAddress) intent.getParcelableExtra("com.google.android.gms.identity.intents.EXTRA_ADDRESS");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 2, this.zza, false);
        SafeParcelWriter.writeString(parcel, 3, this.zzb, false);
        SafeParcelWriter.writeString(parcel, 4, this.zzc, false);
        SafeParcelWriter.writeString(parcel, 5, this.zzi, false);
        SafeParcelWriter.writeString(parcel, 6, this.zzj, false);
        SafeParcelWriter.writeString(parcel, 7, this.zzk, false);
        SafeParcelWriter.writeString(parcel, 8, this.zzd, false);
        SafeParcelWriter.writeString(parcel, 9, this.zze, false);
        SafeParcelWriter.writeString(parcel, 10, this.zzf, false);
        SafeParcelWriter.writeString(parcel, 11, this.zzg, false);
        SafeParcelWriter.writeString(parcel, 12, this.zzl, false);
        SafeParcelWriter.writeString(parcel, 13, this.zzh, false);
        SafeParcelWriter.writeBoolean(parcel, 14, this.zzm);
        SafeParcelWriter.writeString(parcel, 15, this.zzn, false);
        SafeParcelWriter.writeString(parcel, 16, this.zzo, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    UserAddress(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, boolean z, String str13, String str14) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        this.zzi = str4;
        this.zzj = str5;
        this.zzk = str6;
        this.zzd = str7;
        this.zze = str8;
        this.zzf = str9;
        this.zzg = str10;
        this.zzl = str11;
        this.zzh = str12;
        this.zzm = z;
        this.zzn = str13;
        this.zzo = str14;
    }

    UserAddress() {
    }

    public final String getName() {
        return this.zza;
    }

    public final String getAddress1() {
        return this.zzb;
    }

    public final String getAddress2() {
        return this.zzc;
    }

    public final String getAddress3() {
        return this.zzi;
    }

    public final String getAddress4() {
        return this.zzj;
    }

    public final String getAddress5() {
        return this.zzk;
    }

    public final String getAdministrativeArea() {
        return this.zzd;
    }

    public final String getLocality() {
        return this.zze;
    }

    public final String getCountryCode() {
        return this.zzf;
    }

    public final String getPostalCode() {
        return this.zzg;
    }

    public final String getSortingCode() {
        return this.zzl;
    }

    public final String getPhoneNumber() {
        return this.zzh;
    }

    public final boolean isPostBox() {
        return this.zzm;
    }

    public final String getCompanyName() {
        return this.zzn;
    }

    public final String getEmailAddress() {
        return this.zzo;
    }
}
