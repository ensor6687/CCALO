package com.google.android.gms.tapandpay.firstparty;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* compiled from: com.google.android.gms:play-services-tapandpay@@17.0.1 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class zze implements Parcelable.Creator<CardInfo> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ CardInfo[] newArray(int i) {
        return new CardInfo[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ CardInfo createFromParcel(Parcel parcel) {
        int iValidateObjectHeader = SafeParcelReader.validateObjectHeader(parcel);
        String strCreateString = null;
        int i = 0;
        long j = 0;
        byte[] bArrCreateByteArray = null;
        String strCreateString2 = null;
        String strCreateString3 = null;
        TokenStatus tokenStatus = null;
        String strCreateString4 = null;
        Uri uri = null;
        zzae zzaeVar = null;
        String strCreateString5 = null;
        zzaz zzazVar = null;
        String strCreateString6 = null;
        byte[] bArrCreateByteArray2 = null;
        zzac zzacVar = null;
        zzaa zzaaVar = null;
        String strCreateString7 = null;
        zzai[] zzaiVarArr = null;
        ArrayList arrayListCreateTypedList = null;
        String strCreateString8 = null;
        String strCreateString9 = null;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        long j2 = 0;
        long j3 = 0;
        while (parcel.dataPosition() < iValidateObjectHeader) {
            int header = SafeParcelReader.readHeader(parcel);
            switch (SafeParcelReader.getFieldId(header)) {
                case 2:
                    strCreateString = SafeParcelReader.createString(parcel, header);
                    break;
                case 3:
                    bArrCreateByteArray = SafeParcelReader.createByteArray(parcel, header);
                    break;
                case 4:
                    strCreateString2 = SafeParcelReader.createString(parcel, header);
                    break;
                case 5:
                    strCreateString3 = SafeParcelReader.createString(parcel, header);
                    break;
                case 6:
                    i = SafeParcelReader.readInt(parcel, header);
                    break;
                case 7:
                    tokenStatus = (TokenStatus) SafeParcelReader.createParcelable(parcel, header, TokenStatus.CREATOR);
                    break;
                case 8:
                    strCreateString4 = SafeParcelReader.createString(parcel, header);
                    break;
                case 9:
                    uri = (Uri) SafeParcelReader.createParcelable(parcel, header, Uri.CREATOR);
                    break;
                case 10:
                    i2 = SafeParcelReader.readInt(parcel, header);
                    break;
                case 11:
                    i3 = SafeParcelReader.readInt(parcel, header);
                    break;
                case 12:
                    zzaeVar = (zzae) SafeParcelReader.createParcelable(parcel, header, zzae.CREATOR);
                    break;
                case 13:
                    strCreateString5 = SafeParcelReader.createString(parcel, header);
                    break;
                case 14:
                case 19:
                default:
                    SafeParcelReader.skipUnknownField(parcel, header);
                    break;
                case 15:
                    zzazVar = (zzaz) SafeParcelReader.createParcelable(parcel, header, zzaz.CREATOR);
                    break;
                case 16:
                    strCreateString6 = SafeParcelReader.createString(parcel, header);
                    break;
                case 17:
                    bArrCreateByteArray2 = SafeParcelReader.createByteArray(parcel, header);
                    break;
                case 18:
                    i4 = SafeParcelReader.readInt(parcel, header);
                    break;
                case 20:
                    i5 = SafeParcelReader.readInt(parcel, header);
                    break;
                case 21:
                    i6 = SafeParcelReader.readInt(parcel, header);
                    break;
                case 22:
                    zzacVar = (zzac) SafeParcelReader.createParcelable(parcel, header, zzac.CREATOR);
                    break;
                case 23:
                    zzaaVar = (zzaa) SafeParcelReader.createParcelable(parcel, header, zzaa.CREATOR);
                    break;
                case 24:
                    strCreateString7 = SafeParcelReader.createString(parcel, header);
                    break;
                case 25:
                    zzaiVarArr = (zzai[]) SafeParcelReader.createTypedArray(parcel, header, zzai.CREATOR);
                    break;
                case 26:
                    z = SafeParcelReader.readBoolean(parcel, header);
                    break;
                case 27:
                    arrayListCreateTypedList = SafeParcelReader.createTypedList(parcel, header, zza.CREATOR);
                    break;
                case 28:
                    z2 = SafeParcelReader.readBoolean(parcel, header);
                    break;
                case 29:
                    z3 = SafeParcelReader.readBoolean(parcel, header);
                    break;
                case 30:
                    j = SafeParcelReader.readLong(parcel, header);
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                    j2 = SafeParcelReader.readLong(parcel, header);
                    break;
                case 32:
                    z4 = SafeParcelReader.readBoolean(parcel, header);
                    break;
                case 33:
                    j3 = SafeParcelReader.readLong(parcel, header);
                    break;
                case 34:
                    strCreateString8 = SafeParcelReader.createString(parcel, header);
                    break;
                case 35:
                    strCreateString9 = SafeParcelReader.createString(parcel, header);
                    break;
            }
        }
        SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader);
        return new CardInfo(strCreateString, bArrCreateByteArray, strCreateString2, strCreateString3, i, tokenStatus, strCreateString4, uri, i2, i3, zzaeVar, strCreateString5, zzazVar, strCreateString6, bArrCreateByteArray2, i4, i5, i6, zzacVar, zzaaVar, strCreateString7, zzaiVarArr, z, arrayListCreateTypedList, z2, z3, j, j2, z4, j3, strCreateString8, strCreateString9);
    }
}
