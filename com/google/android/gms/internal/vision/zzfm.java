package com.google.android.gms.internal.vision;

import com.google.android.gms.internal.vision.zzfy;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
final class zzfm extends zzfl<zzfy.zze> {
    zzfm() {
    }

    @Override // com.google.android.gms.internal.vision.zzfl
    final int zza(Map.Entry<?, ?> entry) {
        return ((zzfy.zze) entry.getKey()).number;
    }

    @Override // com.google.android.gms.internal.vision.zzfl
    final Object zza(zzfk zzfkVar, zzhf zzhfVar, int i) {
        return zzfkVar.zza(zzhfVar, i);
    }

    @Override // com.google.android.gms.internal.vision.zzfl
    final <UT, UB> UB zza(zzhv zzhvVar, Object obj, zzfk zzfkVar, zzfp<zzfy.zze> zzfpVar, UB ub, zzio<UT, UB> zzioVar) throws IOException {
        Object objZza;
        Object objZza2;
        ArrayList arrayList;
        zzfy.zzf zzfVar = (zzfy.zzf) obj;
        int i = zzfVar.zzww.number;
        if (zzfVar.zzww.zzws && zzfVar.zzww.zzwt) {
            switch (zzfn.zzrr[zzfVar.zzww.zzwr.ordinal()]) {
                case 1:
                    arrayList = new ArrayList();
                    zzhvVar.zza(arrayList);
                    break;
                case 2:
                    arrayList = new ArrayList();
                    zzhvVar.zzb(arrayList);
                    break;
                case 3:
                    arrayList = new ArrayList();
                    zzhvVar.zzd(arrayList);
                    break;
                case 4:
                    arrayList = new ArrayList();
                    zzhvVar.zzc(arrayList);
                    break;
                case 5:
                    arrayList = new ArrayList();
                    zzhvVar.zze(arrayList);
                    break;
                case 6:
                    arrayList = new ArrayList();
                    zzhvVar.zzf(arrayList);
                    break;
                case 7:
                    arrayList = new ArrayList();
                    zzhvVar.zzg(arrayList);
                    break;
                case 8:
                    arrayList = new ArrayList();
                    zzhvVar.zzh(arrayList);
                    break;
                case 9:
                    arrayList = new ArrayList();
                    zzhvVar.zzk(arrayList);
                    break;
                case 10:
                    arrayList = new ArrayList();
                    zzhvVar.zzm(arrayList);
                    break;
                case 11:
                    arrayList = new ArrayList();
                    zzhvVar.zzn(arrayList);
                    break;
                case 12:
                    arrayList = new ArrayList();
                    zzhvVar.zzo(arrayList);
                    break;
                case 13:
                    arrayList = new ArrayList();
                    zzhvVar.zzp(arrayList);
                    break;
                case 14:
                    arrayList = new ArrayList();
                    zzhvVar.zzl(arrayList);
                    ub = (UB) zzhy.zza(i, arrayList, zzfVar.zzww.zzwq, ub, zzioVar);
                    break;
                default:
                    String strValueOf = String.valueOf(zzfVar.zzww.zzwr);
                    throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf).length() + 23).append("Type cannot be packed: ").append(strValueOf).toString());
            }
            zzfpVar.zza((zzfp<zzfy.zze>) zzfVar.zzww, arrayList);
        } else {
            if (zzfVar.zzww.zzwr != zzjd.zzach) {
                switch (zzfn.zzrr[zzfVar.zzww.zzwr.ordinal()]) {
                    case 1:
                        objZza = Double.valueOf(zzhvVar.readDouble());
                        break;
                    case 2:
                        objZza = Float.valueOf(zzhvVar.readFloat());
                        break;
                    case 3:
                        objZza = Long.valueOf(zzhvVar.zzcq());
                        break;
                    case 4:
                        objZza = Long.valueOf(zzhvVar.zzcp());
                        break;
                    case 5:
                        objZza = Integer.valueOf(zzhvVar.zzcr());
                        break;
                    case 6:
                        objZza = Long.valueOf(zzhvVar.zzcs());
                        break;
                    case 7:
                        objZza = Integer.valueOf(zzhvVar.zzct());
                        break;
                    case 8:
                        objZza = Boolean.valueOf(zzhvVar.zzcu());
                        break;
                    case 9:
                        objZza = Integer.valueOf(zzhvVar.zzcx());
                        break;
                    case 10:
                        objZza = Integer.valueOf(zzhvVar.zzcz());
                        break;
                    case 11:
                        objZza = Long.valueOf(zzhvVar.zzda());
                        break;
                    case 12:
                        objZza = Integer.valueOf(zzhvVar.zzdb());
                        break;
                    case 13:
                        objZza = Long.valueOf(zzhvVar.zzdc());
                        break;
                    case 14:
                        throw new IllegalStateException("Shouldn't reach here.");
                    case 15:
                        objZza = zzhvVar.zzcw();
                        break;
                    case 16:
                        objZza = zzhvVar.readString();
                        break;
                    case 17:
                        objZza = zzhvVar.zzb(zzfVar.zzwv.getClass(), zzfkVar);
                        break;
                    case 18:
                        objZza = zzhvVar.zza(zzfVar.zzwv.getClass(), zzfkVar);
                        break;
                    default:
                        objZza = null;
                        break;
                }
            } else {
                int iZzcr = zzhvVar.zzcr();
                if (zzfVar.zzww.zzwq.zzf(iZzcr) == null) {
                    return (UB) zzhy.zza(i, iZzcr, ub, zzioVar);
                }
                objZza = Integer.valueOf(iZzcr);
            }
            if (zzfVar.zzww.zzws) {
                zzfpVar.zzb((zzfp<zzfy.zze>) zzfVar.zzww, objZza);
            } else {
                int i2 = zzfn.zzrr[zzfVar.zzww.zzwr.ordinal()];
                if ((i2 == 17 || i2 == 18) && (objZza2 = zzfpVar.zza((zzfp<zzfy.zze>) zzfVar.zzww)) != null) {
                    objZza = zzga.zza(objZza2, objZza);
                }
                zzfpVar.zza((zzfp<zzfy.zze>) zzfVar.zzww, objZza);
            }
        }
        return ub;
    }

    @Override // com.google.android.gms.internal.vision.zzfl
    final void zza(zzeo zzeoVar, Object obj, zzfk zzfkVar, zzfp<zzfy.zze> zzfpVar) throws IOException {
        byte[] bArr;
        zzfy.zzf zzfVar = (zzfy.zzf) obj;
        zzhf zzhfVarZzff = zzfVar.zzwv.zzfa().zzff();
        int size = zzeoVar.size();
        if (size == 0) {
            bArr = zzga.zzxn;
        } else {
            bArr = new byte[size];
            zzeoVar.zza(bArr, 0, 0, size);
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        if (!byteBufferWrap.hasArray()) {
            throw new IllegalArgumentException("Direct buffers not yet supported");
        }
        zzel zzelVar = new zzel(byteBufferWrap, true);
        zzhs.zzgl().zzs(zzhfVarZzff).zza(zzhfVarZzff, zzelVar, zzfkVar);
        zzfpVar.zza((zzfp<zzfy.zze>) zzfVar.zzww, zzhfVarZzff);
        if (zzelVar.zzcn() != Integer.MAX_VALUE) {
            throw zzgf.zzfl();
        }
    }

    @Override // com.google.android.gms.internal.vision.zzfl
    final void zza(zzhv zzhvVar, Object obj, zzfk zzfkVar, zzfp<zzfy.zze> zzfpVar) throws IOException {
        zzfy.zzf zzfVar = (zzfy.zzf) obj;
        zzfpVar.zza((zzfp<zzfy.zze>) zzfVar.zzww, zzhvVar.zza(zzfVar.zzwv.getClass(), zzfkVar));
    }

    @Override // com.google.android.gms.internal.vision.zzfl
    final void zza(zzjj zzjjVar, Map.Entry<?, ?> entry) throws IOException {
        zzfy.zze zzeVar = (zzfy.zze) entry.getKey();
        if (!zzeVar.zzws) {
            switch (zzfn.zzrr[zzeVar.zzwr.ordinal()]) {
                case 1:
                    zzjjVar.zza(zzeVar.number, ((Double) entry.getValue()).doubleValue());
                    break;
                case 2:
                    zzjjVar.zza(zzeVar.number, ((Float) entry.getValue()).floatValue());
                    break;
                case 3:
                    zzjjVar.zzi(zzeVar.number, ((Long) entry.getValue()).longValue());
                    break;
                case 4:
                    zzjjVar.zza(zzeVar.number, ((Long) entry.getValue()).longValue());
                    break;
                case 5:
                    zzjjVar.zze(zzeVar.number, ((Integer) entry.getValue()).intValue());
                    break;
                case 6:
                    zzjjVar.zzc(zzeVar.number, ((Long) entry.getValue()).longValue());
                    break;
                case 7:
                    zzjjVar.zzh(zzeVar.number, ((Integer) entry.getValue()).intValue());
                    break;
                case 8:
                    zzjjVar.zzb(zzeVar.number, ((Boolean) entry.getValue()).booleanValue());
                    break;
                case 9:
                    zzjjVar.zzf(zzeVar.number, ((Integer) entry.getValue()).intValue());
                    break;
                case 10:
                    zzjjVar.zzo(zzeVar.number, ((Integer) entry.getValue()).intValue());
                    break;
                case 11:
                    zzjjVar.zzj(zzeVar.number, ((Long) entry.getValue()).longValue());
                    break;
                case 12:
                    zzjjVar.zzg(zzeVar.number, ((Integer) entry.getValue()).intValue());
                    break;
                case 13:
                    zzjjVar.zzb(zzeVar.number, ((Long) entry.getValue()).longValue());
                    break;
                case 14:
                    zzjjVar.zze(zzeVar.number, ((Integer) entry.getValue()).intValue());
                    break;
                case 15:
                    zzjjVar.zza(zzeVar.number, (zzeo) entry.getValue());
                    break;
                case 16:
                    zzjjVar.zza(zzeVar.number, (String) entry.getValue());
                    break;
                case 17:
                    zzjjVar.zzb(zzeVar.number, entry.getValue(), zzhs.zzgl().zzf(entry.getValue().getClass()));
                    break;
                case 18:
                    zzjjVar.zza(zzeVar.number, entry.getValue(), zzhs.zzgl().zzf(entry.getValue().getClass()));
                    break;
            }
        }
        switch (zzfn.zzrr[zzeVar.zzwr.ordinal()]) {
            case 1:
                zzhy.zza(zzeVar.number, (List<Double>) entry.getValue(), zzjjVar, zzeVar.zzwt);
                break;
            case 2:
                zzhy.zzb(zzeVar.number, (List<Float>) entry.getValue(), zzjjVar, zzeVar.zzwt);
                break;
            case 3:
                zzhy.zzc(zzeVar.number, (List) entry.getValue(), zzjjVar, zzeVar.zzwt);
                break;
            case 4:
                zzhy.zzd(zzeVar.number, (List) entry.getValue(), zzjjVar, zzeVar.zzwt);
                break;
            case 5:
                zzhy.zzh(zzeVar.number, (List) entry.getValue(), zzjjVar, zzeVar.zzwt);
                break;
            case 6:
                zzhy.zzf(zzeVar.number, (List) entry.getValue(), zzjjVar, zzeVar.zzwt);
                break;
            case 7:
                zzhy.zzk(zzeVar.number, (List) entry.getValue(), zzjjVar, zzeVar.zzwt);
                break;
            case 8:
                zzhy.zzn(zzeVar.number, (List) entry.getValue(), zzjjVar, zzeVar.zzwt);
                break;
            case 9:
                zzhy.zzi(zzeVar.number, (List) entry.getValue(), zzjjVar, zzeVar.zzwt);
                break;
            case 10:
                zzhy.zzl(zzeVar.number, (List) entry.getValue(), zzjjVar, zzeVar.zzwt);
                break;
            case 11:
                zzhy.zzg(zzeVar.number, (List) entry.getValue(), zzjjVar, zzeVar.zzwt);
                break;
            case 12:
                zzhy.zzj(zzeVar.number, (List) entry.getValue(), zzjjVar, zzeVar.zzwt);
                break;
            case 13:
                zzhy.zze(zzeVar.number, (List) entry.getValue(), zzjjVar, zzeVar.zzwt);
                break;
            case 14:
                zzhy.zzh(zzeVar.number, (List) entry.getValue(), zzjjVar, zzeVar.zzwt);
                break;
            case 15:
                zzhy.zzb(zzeVar.number, (List) entry.getValue(), zzjjVar);
                break;
            case 16:
                zzhy.zza(zzeVar.number, (List<String>) entry.getValue(), zzjjVar);
                break;
            case 17:
                List list = (List) entry.getValue();
                if (list != null && !list.isEmpty()) {
                    zzhy.zzb(zzeVar.number, (List<?>) entry.getValue(), zzjjVar, zzhs.zzgl().zzf(list.get(0).getClass()));
                    break;
                }
                break;
            case 18:
                List list2 = (List) entry.getValue();
                if (list2 != null && !list2.isEmpty()) {
                    zzhy.zza(zzeVar.number, (List<?>) entry.getValue(), zzjjVar, zzhs.zzgl().zzf(list2.get(0).getClass()));
                    break;
                }
                break;
        }
    }

    @Override // com.google.android.gms.internal.vision.zzfl
    final void zza(Object obj, zzfp<zzfy.zze> zzfpVar) {
        ((zzfy.zzd) obj).zzwp = zzfpVar;
    }

    @Override // com.google.android.gms.internal.vision.zzfl
    final zzfp<zzfy.zze> zzc(Object obj) {
        return ((zzfy.zzd) obj).zzwp;
    }

    @Override // com.google.android.gms.internal.vision.zzfl
    final zzfp<zzfy.zze> zzd(Object obj) {
        zzfp<zzfy.zze> zzfpVarZzc = zzc(obj);
        if (!zzfpVarZzc.isImmutable()) {
            return zzfpVarZzc;
        }
        zzfp<zzfy.zze> zzfpVar = (zzfp) zzfpVarZzc.clone();
        zza(obj, zzfpVar);
        return zzfpVar;
    }

    @Override // com.google.android.gms.internal.vision.zzfl
    final void zze(Object obj) {
        zzc(obj).zzci();
    }

    @Override // com.google.android.gms.internal.vision.zzfl
    final boolean zze(zzhf zzhfVar) {
        return zzhfVar instanceof zzfy.zzd;
    }
}
