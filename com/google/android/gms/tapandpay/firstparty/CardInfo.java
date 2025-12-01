package com.google.android.gms.tapandpay.firstparty;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.util.Arrays;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-tapandpay@@17.0.1 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class CardInfo extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<CardInfo> CREATOR = new zze();
    private static final com.google.android.gms.internal.tapandpay.zzas<Integer> zza = com.google.android.gms.internal.tapandpay.zzas.zza(10, 9);
    private boolean zzaa;
    private long zzab;
    private long zzac;
    private boolean zzad;
    private long zzae;
    private String zzaf;
    private String zzag;
    private String zzb;
    private byte[] zzc;
    private String zzd;
    private String zze;
    private int zzf;
    private TokenStatus zzg;
    private String zzh;
    private Uri zzi;
    private int zzj;
    private int zzk;
    private zzae zzl;
    private String zzm;
    private zzaz zzn;
    private String zzo;
    private byte[] zzp;
    private int zzq;
    private int zzr;
    private int zzs;
    private zzac zzt;
    private zzaa zzu;
    private String zzv;
    private zzai[] zzw;
    private boolean zzx;
    private List<zza> zzy;
    private boolean zzz;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 2, this.zzb, false);
        SafeParcelWriter.writeByteArray(parcel, 3, this.zzc, false);
        SafeParcelWriter.writeString(parcel, 4, this.zzd, false);
        SafeParcelWriter.writeString(parcel, 5, this.zze, false);
        SafeParcelWriter.writeInt(parcel, 6, this.zzf);
        SafeParcelWriter.writeParcelable(parcel, 7, this.zzg, i, false);
        SafeParcelWriter.writeString(parcel, 8, this.zzh, false);
        SafeParcelWriter.writeParcelable(parcel, 9, this.zzi, i, false);
        SafeParcelWriter.writeInt(parcel, 10, this.zzj);
        SafeParcelWriter.writeInt(parcel, 11, this.zzk);
        SafeParcelWriter.writeParcelable(parcel, 12, this.zzl, i, false);
        SafeParcelWriter.writeString(parcel, 13, this.zzm, false);
        SafeParcelWriter.writeParcelable(parcel, 15, this.zzn, i, false);
        SafeParcelWriter.writeString(parcel, 16, this.zzo, false);
        SafeParcelWriter.writeByteArray(parcel, 17, this.zzp, false);
        SafeParcelWriter.writeInt(parcel, 18, this.zzq);
        SafeParcelWriter.writeInt(parcel, 20, this.zzr);
        SafeParcelWriter.writeInt(parcel, 21, this.zzs);
        SafeParcelWriter.writeParcelable(parcel, 22, this.zzt, i, false);
        SafeParcelWriter.writeParcelable(parcel, 23, this.zzu, i, false);
        SafeParcelWriter.writeString(parcel, 24, this.zzv, false);
        SafeParcelWriter.writeTypedArray(parcel, 25, this.zzw, i, false);
        SafeParcelWriter.writeBoolean(parcel, 26, this.zzx);
        SafeParcelWriter.writeTypedList(parcel, 27, this.zzy, false);
        SafeParcelWriter.writeBoolean(parcel, 28, this.zzz);
        SafeParcelWriter.writeBoolean(parcel, 29, this.zzaa);
        SafeParcelWriter.writeLong(parcel, 30, this.zzab);
        SafeParcelWriter.writeLong(parcel, 31, this.zzac);
        SafeParcelWriter.writeBoolean(parcel, 32, this.zzad);
        SafeParcelWriter.writeLong(parcel, 33, this.zzae);
        SafeParcelWriter.writeString(parcel, 34, this.zzaf, false);
        SafeParcelWriter.writeString(parcel, 35, this.zzag, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    CardInfo(String str, byte[] bArr, String str2, String str3, int i, TokenStatus tokenStatus, String str4, Uri uri, int i2, int i3, zzae zzaeVar, String str5, zzaz zzazVar, String str6, byte[] bArr2, int i4, int i5, int i6, zzac zzacVar, zzaa zzaaVar, String str7, zzai[] zzaiVarArr, boolean z, List<zza> list, boolean z2, boolean z3, long j, long j2, boolean z4, long j3, String str8, String str9) {
        this.zzb = str;
        this.zzc = bArr;
        this.zzd = str2;
        this.zze = str3;
        this.zzf = i;
        this.zzg = tokenStatus;
        this.zzh = str4;
        this.zzi = uri;
        this.zzj = i2;
        this.zzk = i3;
        this.zzl = zzaeVar;
        this.zzm = str5;
        this.zzn = zzazVar;
        this.zzo = str6;
        this.zzp = bArr2;
        this.zzq = i4;
        this.zzr = i5;
        this.zzs = i6;
        this.zzt = zzacVar;
        this.zzu = zzaaVar;
        this.zzv = str7;
        this.zzw = zzaiVarArr;
        this.zzx = z;
        this.zzy = list;
        this.zzz = z2;
        this.zzaa = z3;
        this.zzab = j;
        this.zzac = j2;
        this.zzad = z4;
        this.zzae = j3;
        this.zzaf = str8;
        this.zzag = str9;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof CardInfo) {
            CardInfo cardInfo = (CardInfo) obj;
            if (Objects.equal(this.zzb, cardInfo.zzb) && Arrays.equals(this.zzc, cardInfo.zzc) && Objects.equal(this.zzd, cardInfo.zzd) && Objects.equal(this.zze, cardInfo.zze) && this.zzf == cardInfo.zzf && Objects.equal(this.zzg, cardInfo.zzg) && Objects.equal(this.zzh, cardInfo.zzh) && Objects.equal(this.zzi, cardInfo.zzi) && this.zzj == cardInfo.zzj && this.zzk == cardInfo.zzk && Objects.equal(this.zzl, cardInfo.zzl) && Objects.equal(this.zzm, cardInfo.zzm) && Objects.equal(this.zzn, cardInfo.zzn) && this.zzq == cardInfo.zzq && this.zzr == cardInfo.zzr && this.zzs == cardInfo.zzs && Objects.equal(this.zzt, cardInfo.zzt) && Objects.equal(this.zzu, cardInfo.zzu) && Objects.equal(this.zzv, cardInfo.zzv) && Arrays.equals(this.zzw, cardInfo.zzw) && this.zzx == cardInfo.zzx && Objects.equal(this.zzy, cardInfo.zzy) && this.zzz == cardInfo.zzz && this.zzaa == cardInfo.zzaa && this.zzab == cardInfo.zzab && this.zzad == cardInfo.zzad && this.zzae == cardInfo.zzae && Objects.equal(this.zzaf, cardInfo.zzaf) && Objects.equal(this.zzag, cardInfo.zzag)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.zzb, this.zzc, this.zzd, this.zze, Integer.valueOf(this.zzf), this.zzg, this.zzh, this.zzi, Integer.valueOf(this.zzj), Integer.valueOf(this.zzk), this.zzm, this.zzn, Integer.valueOf(this.zzq), Integer.valueOf(this.zzr), Integer.valueOf(this.zzs), this.zzt, this.zzu, this.zzv, this.zzw, Boolean.valueOf(this.zzx), this.zzy, Boolean.valueOf(this.zzz), Boolean.valueOf(this.zzaa), Long.valueOf(this.zzab), Boolean.valueOf(this.zzad), Long.valueOf(this.zzae), this.zzaf, this.zzag);
    }

    public final String toString() {
        Objects.ToStringHelper toStringHelperAdd = Objects.toStringHelper(this).add("billingCardId", this.zzb);
        byte[] bArr = this.zzc;
        Objects.ToStringHelper toStringHelperAdd2 = toStringHelperAdd.add("serverToken", bArr == null ? null : Arrays.toString(bArr)).add("cardholderName", this.zzd).add("displayName", this.zze).add("cardNetwork", Integer.valueOf(this.zzf)).add("tokenStatus", this.zzg).add("panLastDigits", this.zzh).add("cardImageUrl", this.zzi).add("cardColor", Integer.valueOf(this.zzj)).add("overlayTextColor", Integer.valueOf(this.zzk));
        zzae zzaeVar = this.zzl;
        Objects.ToStringHelper toStringHelperAdd3 = toStringHelperAdd2.add("issuerInfo", zzaeVar == null ? null : zzaeVar.toString()).add("tokenLastDigits", this.zzm).add("transactionInfo", this.zzn);
        byte[] bArr2 = this.zzp;
        Objects.ToStringHelper toStringHelperAdd4 = toStringHelperAdd3.add("inAppCardToken", bArr2 == null ? null : Arrays.toString(bArr2)).add("cachedEligibility", Integer.valueOf(this.zzq)).add("paymentProtocol", Integer.valueOf(this.zzr)).add("tokenType", Integer.valueOf(this.zzs)).add("inStoreCvmConfig", this.zzt).add("inAppCvmConfig", this.zzu).add("tokenDisplayName", this.zzv);
        zzai[] zzaiVarArr = this.zzw;
        Objects.ToStringHelper toStringHelperAdd5 = toStringHelperAdd4.add("onlineAccountCardLinkInfos", zzaiVarArr != null ? Arrays.toString(zzaiVarArr) : null).add("allowAidSelection", Boolean.valueOf(this.zzx));
        String strJoin = TextUtils.join(", ", this.zzy);
        return toStringHelperAdd5.add("badges", new StringBuilder(String.valueOf(strJoin).length() + 2).append('[').append(strJoin).append(']').toString()).add("upgradeAvailable", Boolean.valueOf(this.zzz)).add("requiresSignature", Boolean.valueOf(this.zzaa)).add("googleTokenId", Long.valueOf(this.zzab)).add("isTransit", Boolean.valueOf(this.zzad)).add("googleWalletId", Long.valueOf(this.zzae)).add("devicePaymentMethodId", this.zzaf).add("cloudPaymentMethodId", this.zzag).toString();
    }
}
