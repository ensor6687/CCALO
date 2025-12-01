package com.google.android.gms.internal.vision;

import com.google.android.gms.internal.vision.zzfy;
import com.google.android.gms.internal.vision.zzfy.zza;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public abstract class zzfy<MessageType extends zzfy<MessageType, BuilderType>, BuilderType extends zza<MessageType, BuilderType>> extends zzec<MessageType, BuilderType> {
    private static Map<Object, zzfy<?, ?>> zzwl = new ConcurrentHashMap();
    protected zzip zzwj = zzip.zzhe();
    private int zzwk = -1;

    public static abstract class zza<MessageType extends zzfy<MessageType, BuilderType>, BuilderType extends zza<MessageType, BuilderType>> extends zzed<MessageType, BuilderType> {
        private final MessageType zzwm;
        protected MessageType zzwn;
        protected boolean zzwo = false;

        protected zza(MessageType messagetype) {
            this.zzwm = messagetype;
            this.zzwn = (MessageType) messagetype.zza(zzg.zzxa, null, null);
        }

        private static void zza(MessageType messagetype, MessageType messagetype2) {
            zzhs.zzgl().zzs(messagetype).zzc(messagetype, messagetype2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.gms.internal.vision.zzed
        public /* synthetic */ Object clone() throws CloneNotSupportedException {
            zza zzaVar = (zza) this.zzwm.zza(zzg.zzxb, null, null);
            zzaVar.zza((zza) zzff());
            return zzaVar;
        }

        @Override // com.google.android.gms.internal.vision.zzhh
        public final boolean isInitialized() {
            return zzfy.zza(this.zzwn, false);
        }

        @Override // com.google.android.gms.internal.vision.zzed
        public final BuilderType zza(MessageType messagetype) {
            zzfc();
            zza(this.zzwn, messagetype);
            return this;
        }

        @Override // com.google.android.gms.internal.vision.zzed
        /* renamed from: zzcg */
        public final /* synthetic */ zzed clone() {
            return (zza) clone();
        }

        @Override // com.google.android.gms.internal.vision.zzhh
        public final /* synthetic */ zzhf zzfb() {
            return this.zzwm;
        }

        protected void zzfc() {
            if (this.zzwo) {
                MessageType messagetype = (MessageType) this.zzwn.zza(zzg.zzxa, null, null);
                zza(messagetype, this.zzwn);
                this.zzwn = messagetype;
                this.zzwo = false;
            }
        }

        @Override // com.google.android.gms.internal.vision.zzhg
        /* renamed from: zzfd, reason: merged with bridge method [inline-methods] */
        public MessageType zzff() {
            if (this.zzwo) {
                return this.zzwn;
            }
            MessageType messagetype = this.zzwn;
            zzhs.zzgl().zzs(messagetype).zze(messagetype);
            this.zzwo = true;
            return this.zzwn;
        }

        @Override // com.google.android.gms.internal.vision.zzhg
        /* renamed from: zzfe, reason: merged with bridge method [inline-methods] */
        public final MessageType zzfg() {
            MessageType messagetype = (MessageType) zzff();
            boolean zBooleanValue = Boolean.TRUE.booleanValue();
            byte bByteValue = ((Byte) messagetype.zza(zzg.zzwx, null, null)).byteValue();
            boolean zZzr = true;
            if (bByteValue != 1) {
                if (bByteValue == 0) {
                    zZzr = false;
                } else {
                    zZzr = zzhs.zzgl().zzs(messagetype).zzr(messagetype);
                    if (zBooleanValue) {
                        messagetype.zza(zzg.zzwy, zZzr ? messagetype : null, null);
                    }
                }
            }
            if (zZzr) {
                return messagetype;
            }
            throw new zzin(messagetype);
        }
    }

    public static class zzb<T extends zzfy<T, ?>> extends zzee<T> {
        private final T zzwm;

        public zzb(T t) {
            this.zzwm = t;
        }

        @Override // com.google.android.gms.internal.vision.zzhq
        public final /* synthetic */ Object zza(zzez zzezVar, zzfk zzfkVar) throws zzgf {
            return zzfy.zza(this.zzwm, zzezVar, zzfkVar);
        }
    }

    public static abstract class zzc<MessageType extends zzd<MessageType, BuilderType>, BuilderType extends zzc<MessageType, BuilderType>> extends zza<MessageType, BuilderType> implements zzhh {
        protected zzc(MessageType messagetype) {
            super(messagetype);
        }

        @Override // com.google.android.gms.internal.vision.zzfy.zza
        protected final void zzfc() {
            if (this.zzwo) {
                super.zzfc();
                ((zzd) this.zzwn).zzwp = (zzfp) ((zzd) this.zzwn).zzwp.clone();
            }
        }

        @Override // com.google.android.gms.internal.vision.zzfy.zza
        /* renamed from: zzfd */
        public /* synthetic */ zzfy zzff() {
            return (zzd) zzff();
        }

        @Override // com.google.android.gms.internal.vision.zzfy.zza, com.google.android.gms.internal.vision.zzhg
        public /* synthetic */ zzhf zzff() {
            if (this.zzwo) {
                return (zzd) this.zzwn;
            }
            ((zzd) this.zzwn).zzwp.zzci();
            return (zzd) super.zzff();
        }
    }

    /* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
    public static abstract class zzd<MessageType extends zzd<MessageType, BuilderType>, BuilderType extends zzc<MessageType, BuilderType>> extends zzfy<MessageType, BuilderType> implements zzhh {
        protected zzfp<zze> zzwp = zzfp.zzep();

        /* JADX WARN: Type inference failed for: r2v0, types: [Type, java.util.ArrayList, java.util.List] */
        public final <Type> Type zzc(zzfi<MessageType, Type> zzfiVar) {
            zzf zzfVarZza = zzfy.zza(zzfiVar);
            if (zzfVarZza.zzwu != ((zzfy) zzfb())) {
                throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
            }
            Type type = (Type) this.zzwp.zza((zzfp<zze>) zzfVarZza.zzww);
            if (type == null) {
                return zzfVarZza.zzgq;
            }
            if (!zzfVarZza.zzww.zzws) {
                return (Type) zzfVarZza.zzg(type);
            }
            if (zzfVarZza.zzww.zzwr.zzho() != zzji.ENUM) {
                return type;
            }
            ?? r2 = (Type) new ArrayList();
            Iterator it2 = ((List) type).iterator();
            while (it2.hasNext()) {
                r2.add(zzfVarZza.zzg(it2.next()));
            }
            return r2;
        }
    }

    public static final class zze implements zzfr<zze> {
        final zzjd zzwr;
        final zzgc<?> zzwq = null;
        final int number = 202056002;
        final boolean zzws = true;
        final boolean zzwt = false;

        zze(zzgc<?> zzgcVar, int i, zzjd zzjdVar, boolean z, boolean z2) {
            this.zzwr = zzjdVar;
        }

        @Override // java.lang.Comparable
        public final /* synthetic */ int compareTo(Object obj) {
            return this.number - ((zze) obj).number;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.gms.internal.vision.zzfr
        public final zzhg zza(zzhg zzhgVar, zzhf zzhfVar) {
            return ((zza) zzhgVar).zza((zza) zzhfVar);
        }

        @Override // com.google.android.gms.internal.vision.zzfr
        public final zzhm zza(zzhm zzhmVar, zzhm zzhmVar2) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.android.gms.internal.vision.zzfr
        public final zzjd zzes() {
            return this.zzwr;
        }

        @Override // com.google.android.gms.internal.vision.zzfr
        public final zzji zzet() {
            return this.zzwr.zzho();
        }

        @Override // com.google.android.gms.internal.vision.zzfr
        public final boolean zzeu() {
            return this.zzws;
        }

        @Override // com.google.android.gms.internal.vision.zzfr
        public final boolean zzev() {
            return this.zzwt;
        }

        @Override // com.google.android.gms.internal.vision.zzfr
        public final int zzr() {
            return this.number;
        }
    }

    public static class zzf<ContainingType extends zzhf, Type> extends zzfi<ContainingType, Type> {
        final Type zzgq;
        final ContainingType zzwu;
        final zzhf zzwv;
        final zze zzww;

        zzf(ContainingType containingtype, Type type, zzhf zzhfVar, zze zzeVar, Class cls) {
            if (containingtype == null) {
                throw new IllegalArgumentException("Null containingTypeDefaultInstance");
            }
            if (zzeVar.zzwr == zzjd.zzace && zzhfVar == null) {
                throw new IllegalArgumentException("Null messageDefaultInstance");
            }
            this.zzwu = containingtype;
            this.zzgq = type;
            this.zzwv = zzhfVar;
            this.zzww = zzeVar;
        }

        final Object zzg(Object obj) {
            return this.zzww.zzwr.zzho() == zzji.ENUM ? this.zzww.zzwq.zzf(((Integer) obj).intValue()) : obj;
        }
    }

    public enum zzg {
        public static final int zzwx = 1;
        public static final int zzwy = 2;
        public static final int zzwz = 3;
        public static final int zzxa = 4;
        public static final int zzxb = 5;
        public static final int zzxc = 6;
        public static final int zzxd = 7;
        private static final /* synthetic */ int[] zzxe = {1, 2, 3, 4, 5, 6, 7};
        public static final int zzxf = 1;
        public static final int zzxg = 2;
        private static final /* synthetic */ int[] zzxh = {1, 2};
        public static final int zzxi = 1;
        public static final int zzxj = 2;
        private static final /* synthetic */ int[] zzxk = {1, 2};

        public static int[] values$50KLMJ33DTMIUPRFDTJMOP9FE1P6UT3FC9QMCBQ7CLN6ASJ1EHIM8JB5EDPM2PR59HKN8P949LIN8Q3FCHA6UIBEEPNMMP9R0() {
            return (int[]) zzxe.clone();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <MessageType extends zzd<MessageType, BuilderType>, BuilderType extends zzc<MessageType, BuilderType>, T> zzf<MessageType, T> zza(zzfi<MessageType, T> zzfiVar) {
        return (zzf) zzfiVar;
    }

    public static <ContainingType extends zzhf, Type> zzf<ContainingType, Type> zza(ContainingType containingtype, zzhf zzhfVar, zzgc<?> zzgcVar, int i, zzjd zzjdVar, boolean z, Class cls) {
        return new zzf<>(containingtype, Collections.emptyList(), zzhfVar, new zze(null, 202056002, zzjdVar, true, false), cls);
    }

    static <T extends zzfy<T, ?>> T zza(T t, zzez zzezVar, zzfk zzfkVar) throws zzgf {
        T t2 = (T) t.zza(zzg.zzxa, null, null);
        try {
            zzhs.zzgl().zzs(t2).zza(t2, zzfc.zza(zzezVar), zzfkVar);
            zzhs.zzgl().zzs(t2).zze(t2);
            return t2;
        } catch (IOException e) {
            if (e.getCause() instanceof zzgf) {
                throw ((zzgf) e.getCause());
            }
            throw new zzgf(e.getMessage()).zzg(t2);
        } catch (RuntimeException e2) {
            if (e2.getCause() instanceof zzgf) {
                throw ((zzgf) e2.getCause());
            }
            throw e2;
        }
    }

    private static <T extends zzfy<T, ?>> T zza(T t, byte[] bArr) throws zzgf {
        T t2 = (T) t.zza(zzg.zzxa, null, null);
        try {
            zzhs.zzgl().zzs(t2).zza(t2, bArr, 0, bArr.length, new zzei());
            zzhs.zzgl().zzs(t2).zze(t2);
            if (t2.zzri == 0) {
                return t2;
            }
            throw new RuntimeException();
        } catch (IOException e) {
            if (e.getCause() instanceof zzgf) {
                throw ((zzgf) e.getCause());
            }
            throw new zzgf(e.getMessage()).zzg(t2);
        } catch (IndexOutOfBoundsException unused) {
            throw zzgf.zzfh().zzg(t2);
        }
    }

    private static <T extends zzfy<T, ?>> T zza(T t, byte[] bArr, zzfk zzfkVar) throws zzgf {
        zzez zzezVarZzf = zzez.zzf(bArr);
        T t2 = (T) zza(t, zzezVarZzf, zzfkVar);
        try {
            zzezVarZzf.zzak(0);
            return t2;
        } catch (zzgf e) {
            throw e.zzg(t2);
        }
    }

    protected static Object zza(zzhf zzhfVar, String str, Object[] objArr) {
        return new zzhu(zzhfVar, str, objArr);
    }

    static Object zza(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    protected static <T extends zzfy<?, ?>> void zza(Class<T> cls, T t) {
        zzwl.put(cls, t);
    }

    protected static final <T extends zzfy<T, ?>> boolean zza(T t, boolean z) {
        byte bByteValue = ((Byte) t.zza(zzg.zzwx, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        return zzhs.zzgl().zzs(t).zzr(t);
    }

    protected static <T extends zzfy<T, ?>> T zzb(T t, byte[] bArr) throws zzgf {
        T t2 = (T) zza(t, bArr);
        if (t2 != null) {
            boolean zBooleanValue = Boolean.TRUE.booleanValue();
            byte bByteValue = ((Byte) t2.zza(zzg.zzwx, null, null)).byteValue();
            boolean zZzr = true;
            if (bByteValue != 1) {
                if (bByteValue == 0) {
                    zZzr = false;
                } else {
                    zZzr = zzhs.zzgl().zzs(t2).zzr(t2);
                    if (zBooleanValue) {
                        t2.zza(zzg.zzwy, zZzr ? t2 : null, null);
                    }
                }
            }
            if (!zZzr) {
                throw new zzin(t2).zzhc().zzg(t2);
            }
        }
        return t2;
    }

    protected static <T extends zzfy<T, ?>> T zzb(T t, byte[] bArr, zzfk zzfkVar) throws zzgf {
        T t2 = (T) zza(t, bArr, zzfkVar);
        if (t2 != null) {
            boolean zBooleanValue = Boolean.TRUE.booleanValue();
            byte bByteValue = ((Byte) t2.zza(zzg.zzwx, null, null)).byteValue();
            boolean zZzr = true;
            if (bByteValue != 1) {
                if (bByteValue == 0) {
                    zZzr = false;
                } else {
                    zZzr = zzhs.zzgl().zzs(t2).zzr(t2);
                    if (zBooleanValue) {
                        t2.zza(zzg.zzwy, zZzr ? t2 : null, null);
                    }
                }
            }
            if (!zZzr) {
                throw new zzin(t2).zzhc().zzg(t2);
            }
        }
        return t2;
    }

    static <T extends zzfy<?, ?>> T zzd(Class<T> cls) throws ClassNotFoundException {
        zzfy<?, ?> zzfyVar = zzwl.get(cls);
        if (zzfyVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zzfyVar = zzwl.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (zzfyVar == null) {
            zzfyVar = (T) ((zzfy) zziu.zzh(cls)).zza(zzg.zzxc, (Object) null, (Object) null);
            if (zzfyVar == null) {
                throw new IllegalStateException();
            }
            zzwl.put(cls, zzfyVar);
        }
        return (T) zzfyVar;
    }

    protected static <E> zzge<E> zzey() {
        return zzht.zzgm();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (((zzfy) zza(zzg.zzxc, (Object) null, (Object) null)).getClass().isInstance(obj)) {
            return zzhs.zzgl().zzs(this).equals(this, (zzfy) obj);
        }
        return false;
    }

    public int hashCode() {
        if (this.zzri != 0) {
            return this.zzri;
        }
        this.zzri = zzhs.zzgl().zzs(this).hashCode(this);
        return this.zzri;
    }

    @Override // com.google.android.gms.internal.vision.zzhh
    public final boolean isInitialized() {
        boolean zBooleanValue = Boolean.TRUE.booleanValue();
        byte bByteValue = ((Byte) zza(zzg.zzwx, (Object) null, (Object) null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zZzr = zzhs.zzgl().zzs(this).zzr(this);
        if (zBooleanValue) {
            zza(zzg.zzwy, zZzr ? this : null, (Object) null);
        }
        return zZzr;
    }

    public String toString() {
        return zzhi.zza(this, super.toString());
    }

    protected abstract Object zza(int i, Object obj, Object obj2);

    @Override // com.google.android.gms.internal.vision.zzhf
    public final void zzb(zzfe zzfeVar) throws IOException {
        zzhs.zzgl().zzf(getClass()).zza(this, zzfg.zza(zzfeVar));
    }

    @Override // com.google.android.gms.internal.vision.zzec
    final int zzcf() {
        return this.zzwk;
    }

    @Override // com.google.android.gms.internal.vision.zzhf
    public final int zzeq() {
        if (this.zzwk == -1) {
            this.zzwk = zzhs.zzgl().zzs(this).zzp(this);
        }
        return this.zzwk;
    }

    @Override // com.google.android.gms.internal.vision.zzhf
    public final /* synthetic */ zzhg zzez() {
        zza zzaVar = (zza) zza(zzg.zzxb, (Object) null, (Object) null);
        zzaVar.zza((zza) this);
        return zzaVar;
    }

    @Override // com.google.android.gms.internal.vision.zzhf
    public final /* synthetic */ zzhg zzfa() {
        return (zza) zza(zzg.zzxb, (Object) null, (Object) null);
    }

    @Override // com.google.android.gms.internal.vision.zzhh
    public final /* synthetic */ zzhf zzfb() {
        return (zzfy) zza(zzg.zzxc, (Object) null, (Object) null);
    }

    @Override // com.google.android.gms.internal.vision.zzec
    final void zzy(int i) {
        this.zzwk = i;
    }
}
