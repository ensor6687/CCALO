package com.google.android.gms.internal.vision;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
final class zzjq implements Cloneable {
    private Object value;
    private zzjo<?, ?> zzadm;
    private List<zzjv> zzadn = new ArrayList();

    zzjq() {
    }

    private final byte[] toByteArray() throws IOException {
        byte[] bArr = new byte[zzt()];
        zza(zzjl.zzk(bArr));
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzhs, reason: merged with bridge method [inline-methods] */
    public final zzjq clone() {
        zzjq zzjqVar = new zzjq();
        try {
            zzjqVar.zzadm = this.zzadm;
            List<zzjv> list = this.zzadn;
            if (list == null) {
                zzjqVar.zzadn = null;
            } else {
                zzjqVar.zzadn.addAll(list);
            }
            Object obj = this.value;
            if (obj != null) {
                if (obj instanceof zzjt) {
                    zzjqVar.value = (zzjt) ((zzjt) obj).clone();
                } else if (obj instanceof byte[]) {
                    zzjqVar.value = ((byte[]) obj).clone();
                } else {
                    int i = 0;
                    if (obj instanceof byte[][]) {
                        byte[][] bArr = (byte[][]) obj;
                        byte[][] bArr2 = new byte[bArr.length][];
                        zzjqVar.value = bArr2;
                        while (i < bArr.length) {
                            bArr2[i] = (byte[]) bArr[i].clone();
                            i++;
                        }
                    } else if (obj instanceof boolean[]) {
                        zzjqVar.value = ((boolean[]) obj).clone();
                    } else if (obj instanceof int[]) {
                        zzjqVar.value = ((int[]) obj).clone();
                    } else if (obj instanceof long[]) {
                        zzjqVar.value = ((long[]) obj).clone();
                    } else if (obj instanceof float[]) {
                        zzjqVar.value = ((float[]) obj).clone();
                    } else if (obj instanceof double[]) {
                        zzjqVar.value = ((double[]) obj).clone();
                    } else if (obj instanceof zzjt[]) {
                        zzjt[] zzjtVarArr = (zzjt[]) obj;
                        zzjt[] zzjtVarArr2 = new zzjt[zzjtVarArr.length];
                        zzjqVar.value = zzjtVarArr2;
                        while (i < zzjtVarArr.length) {
                            zzjtVarArr2[i] = (zzjt) zzjtVarArr[i].clone();
                            i++;
                        }
                    }
                }
            }
            return zzjqVar;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public final boolean equals(Object obj) {
        List<zzjv> list;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzjq)) {
            return false;
        }
        zzjq zzjqVar = (zzjq) obj;
        if (this.value == null || zzjqVar.value == null) {
            List<zzjv> list2 = this.zzadn;
            if (list2 != null && (list = zzjqVar.zzadn) != null) {
                return list2.equals(list);
            }
            try {
                return Arrays.equals(toByteArray(), zzjqVar.toByteArray());
            } catch (IOException e) {
                throw new IllegalStateException(e);
            }
        }
        zzjo<?, ?> zzjoVar = this.zzadm;
        if (zzjoVar != zzjqVar.zzadm) {
            return false;
        }
        if (!zzjoVar.zzadh.isArray()) {
            return this.value.equals(zzjqVar.value);
        }
        Object obj2 = this.value;
        return obj2 instanceof byte[] ? Arrays.equals((byte[]) obj2, (byte[]) zzjqVar.value) : obj2 instanceof int[] ? Arrays.equals((int[]) obj2, (int[]) zzjqVar.value) : obj2 instanceof long[] ? Arrays.equals((long[]) obj2, (long[]) zzjqVar.value) : obj2 instanceof float[] ? Arrays.equals((float[]) obj2, (float[]) zzjqVar.value) : obj2 instanceof double[] ? Arrays.equals((double[]) obj2, (double[]) zzjqVar.value) : obj2 instanceof boolean[] ? Arrays.equals((boolean[]) obj2, (boolean[]) zzjqVar.value) : Arrays.deepEquals((Object[]) obj2, (Object[]) zzjqVar.value);
    }

    public final int hashCode() {
        try {
            return Arrays.hashCode(toByteArray()) + 527;
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    final void zza(zzjl zzjlVar) throws IOException {
        if (this.value != null) {
            throw new NoSuchMethodError();
        }
        for (zzjv zzjvVar : this.zzadn) {
            zzjlVar.zzbv(zzjvVar.tag);
            zzjlVar.zzl(zzjvVar.zzse);
        }
    }

    final void zza(zzjv zzjvVar) throws IOException {
        List<zzjv> list = this.zzadn;
        if (list != null) {
            list.add(zzjvVar);
            return;
        }
        Object obj = this.value;
        if (!(obj instanceof zzjt)) {
            if (obj instanceof zzjt[]) {
                Collections.singletonList(zzjvVar);
                throw new NoSuchMethodError();
            }
            Collections.singletonList(zzjvVar);
            throw new NoSuchMethodError();
        }
        byte[] bArr = zzjvVar.zzse;
        zzjk zzjkVarZzk = zzjk.zzk(bArr, 0, bArr.length);
        int iZzdt = zzjkVarZzk.zzdt();
        if (iZzdt != bArr.length - zzjl.zzaw(iZzdt)) {
            throw zzjs.zzht();
        }
        zzjt zzjtVarZza = ((zzjt) this.value).zza(zzjkVarZzk);
        this.zzadm = this.zzadm;
        this.value = zzjtVarZza;
        this.zzadn = null;
    }

    final int zzt() {
        if (this.value != null) {
            throw new NoSuchMethodError();
        }
        int iZzbd = 0;
        for (zzjv zzjvVar : this.zzadn) {
            iZzbd += zzjl.zzbd(zzjvVar.tag) + zzjvVar.zzse.length;
        }
        return iZzbd;
    }
}
