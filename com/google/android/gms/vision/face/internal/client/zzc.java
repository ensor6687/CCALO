package com.google.android.gms.vision.face.internal.client;

import android.content.Context;
import android.graphics.PointF;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.internal.vision.zzn;
import com.google.android.gms.internal.vision.zzp;
import com.google.android.gms.vision.face.Contour;
import com.google.android.gms.vision.face.Face;
import com.google.android.gms.vision.face.Landmark;
import java.nio.ByteBuffer;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzc extends com.google.android.gms.internal.vision.zzm<zzg> {
    private final zze zzda;

    public zzc(Context context, zze zzeVar) {
        super(context, "FaceNativeHandle", "face");
        this.zzda = zzeVar;
        zzq();
    }

    @Override // com.google.android.gms.internal.vision.zzm
    protected final /* synthetic */ zzg zza(DynamiteModule dynamiteModule, Context context) throws RemoteException, DynamiteModule.LoadingException {
        zzj zzjVarAsInterface = zzp.zza(context, "com.google.android.gms.vision.dynamite.face") ? zzk.asInterface(dynamiteModule.instantiate("com.google.android.gms.vision.face.NativeFaceDetectorV2Creator")) : zzk.asInterface(dynamiteModule.instantiate("com.google.android.gms.vision.face.ChimeraNativeFaceDetectorCreator"));
        if (zzjVarAsInterface == null) {
            return null;
        }
        return zzjVarAsInterface.newFaceDetector(ObjectWrapper.wrap(context), this.zzda);
    }

    public final Face[] zzb(ByteBuffer byteBuffer, zzn zznVar) {
        Landmark[] landmarkArr;
        Contour[] contourArr;
        int i = 0;
        if (!isOperational()) {
            return new Face[0];
        }
        try {
            FaceParcel[] faceParcelArrZzc = zzq().zzc(ObjectWrapper.wrap(byteBuffer), zznVar);
            Face[] faceArr = new Face[faceParcelArrZzc.length];
            int i2 = 0;
            while (i2 < faceParcelArrZzc.length) {
                FaceParcel faceParcel = faceParcelArrZzc[i2];
                int i3 = faceParcel.id;
                PointF pointF = new PointF(faceParcel.centerX, faceParcel.centerY);
                float f = faceParcel.width;
                float f2 = faceParcel.height;
                float f3 = faceParcel.zzdb;
                float f4 = faceParcel.zzdc;
                float f5 = faceParcel.zzdd;
                LandmarkParcel[] landmarkParcelArr = faceParcel.zzde;
                if (landmarkParcelArr == null) {
                    landmarkArr = new Landmark[i];
                } else {
                    landmarkArr = new Landmark[landmarkParcelArr.length];
                    while (i < landmarkParcelArr.length) {
                        LandmarkParcel landmarkParcel = landmarkParcelArr[i];
                        landmarkArr[i] = new Landmark(new PointF(landmarkParcel.x, landmarkParcel.y), landmarkParcel.type);
                        i++;
                    }
                }
                zza[] zzaVarArr = faceParcel.zzdf;
                if (zzaVarArr == null) {
                    contourArr = new Contour[0];
                } else {
                    contourArr = new Contour[zzaVarArr.length];
                    for (int i4 = 0; i4 < zzaVarArr.length; i4++) {
                        zza zzaVar = zzaVarArr[i4];
                        contourArr[i4] = new Contour(zzaVar.zzcz, zzaVar.type);
                    }
                }
                faceArr[i2] = new Face(i3, pointF, f, f2, f3, f4, f5, landmarkArr, contourArr, faceParcel.zzcg, faceParcel.zzch, faceParcel.zzci);
                i2++;
                i = 0;
            }
            return faceArr;
        } catch (RemoteException e) {
            Log.e("FaceNativeHandle", "Could not call native face detector", e);
            return new Face[0];
        }
    }

    public final boolean zzd(int i) {
        if (!isOperational()) {
            return false;
        }
        try {
            return zzq().zzd(i);
        } catch (RemoteException e) {
            Log.e("FaceNativeHandle", "Could not call native face detector", e);
            return false;
        }
    }

    @Override // com.google.android.gms.internal.vision.zzm
    protected final void zzm() throws RemoteException {
        zzq().zzn();
    }
}
