package com.google.android.gms.internal.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzak extends zzm<zzaa> {
    private final zzal zzfa;

    public zzak(Context context, zzal zzalVar) {
        super(context, "TextNativeHandle", "text");
        this.zzfa = zzalVar;
        zzq();
    }

    @Override // com.google.android.gms.internal.vision.zzm
    protected final /* synthetic */ zzaa zza(DynamiteModule dynamiteModule, Context context) throws RemoteException, DynamiteModule.LoadingException {
        zzac zzadVar;
        IBinder iBinderInstantiate = dynamiteModule.instantiate("com.google.android.gms.vision.text.ChimeraNativeTextRecognizerCreator");
        if (iBinderInstantiate == null) {
            zzadVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinderInstantiate.queryLocalInterface("com.google.android.gms.vision.text.internal.client.INativeTextRecognizerCreator");
            zzadVar = iInterfaceQueryLocalInterface instanceof zzac ? (zzac) iInterfaceQueryLocalInterface : new zzad(iBinderInstantiate);
        }
        if (zzadVar == null) {
            return null;
        }
        return zzadVar.zza(ObjectWrapper.wrap(context), this.zzfa);
    }

    public final zzae[] zza(Bitmap bitmap, zzn zznVar, zzag zzagVar) {
        if (!isOperational()) {
            return new zzae[0];
        }
        try {
            return zzq().zza(ObjectWrapper.wrap(bitmap), zznVar, zzagVar);
        } catch (RemoteException e) {
            Log.e("TextNativeHandle", "Error calling native text recognizer", e);
            return new zzae[0];
        }
    }

    @Override // com.google.android.gms.internal.vision.zzm
    protected final void zzm() throws RemoteException {
        zzq().zzs();
    }
}
