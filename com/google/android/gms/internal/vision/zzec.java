package com.google.android.gms.internal.vision;

import com.google.android.gms.internal.vision.zzec;
import com.google.android.gms.internal.vision.zzed;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public abstract class zzec<MessageType extends zzec<MessageType, BuilderType>, BuilderType extends zzed<MessageType, BuilderType>> implements zzhf {
    private static boolean zzrj = false;
    protected int zzri = 0;

    protected static <T> void zza(Iterable<T> iterable, List<? super T> list) {
        zzga.checkNotNull(iterable);
        if (iterable instanceof zzgo) {
            List<?> listZzft = ((zzgo) iterable).zzft();
            zzgo zzgoVar = (zzgo) list;
            int size = list.size();
            for (Object obj : listZzft) {
                if (obj == null) {
                    String string = new StringBuilder(37).append("Element at index ").append(zzgoVar.size() - size).append(" is null.").toString();
                    for (int size2 = zzgoVar.size() - 1; size2 >= size; size2--) {
                        zzgoVar.remove(size2);
                    }
                    throw new NullPointerException(string);
                }
                if (obj instanceof zzeo) {
                    zzgoVar.zzc((zzeo) obj);
                } else {
                    zzgoVar.add((String) obj);
                }
            }
            return;
        }
        if (iterable instanceof zzhr) {
            list.addAll((Collection) iterable);
            return;
        }
        if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
            ((ArrayList) list).ensureCapacity(list.size() + ((Collection) iterable).size());
        }
        int size3 = list.size();
        for (T t : iterable) {
            if (t == null) {
                String string2 = new StringBuilder(37).append("Element at index ").append(list.size() - size3).append(" is null.").toString();
                for (int size4 = list.size() - 1; size4 >= size3; size4--) {
                    list.remove(size4);
                }
                throw new NullPointerException(string2);
            }
            list.add(t);
        }
    }

    public final byte[] toByteArray() {
        try {
            byte[] bArr = new byte[zzeq()];
            zzfe zzfeVarZzg = zzfe.zzg(bArr);
            zzb(zzfeVarZzg);
            zzfeVarZzg.zzea();
            return bArr;
        } catch (IOException e) {
            String name = getClass().getName();
            throw new RuntimeException(new StringBuilder(String.valueOf(name).length() + 62 + "byte array".length()).append("Serializing ").append(name).append(" to a byte array threw an IOException (should never happen).").toString(), e);
        }
    }

    @Override // com.google.android.gms.internal.vision.zzhf
    public final zzeo zzce() {
        try {
            zzev zzevVarZzaj = zzeo.zzaj(zzeq());
            zzb(zzevVarZzaj.zzdp());
            return zzevVarZzaj.zzdo();
        } catch (IOException e) {
            String name = getClass().getName();
            throw new RuntimeException(new StringBuilder(String.valueOf(name).length() + 62 + "ByteString".length()).append("Serializing ").append(name).append(" to a ByteString threw an IOException (should never happen).").toString(), e);
        }
    }

    int zzcf() {
        throw new UnsupportedOperationException();
    }

    void zzy(int i) {
        throw new UnsupportedOperationException();
    }
}
