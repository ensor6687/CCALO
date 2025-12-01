package com.google.android.gms.internal.tapandpay;

import java.util.Iterator;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* compiled from: com.google.android.gms:play-services-tapandpay@@17.0.1 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public abstract class zzas<E> extends zzao<E> implements Set<E> {

    @NullableDecl
    private transient zzan<E> zza;

    /*  JADX ERROR: JadxOverflowException in pass: LoopRegionVisitor
        jadx.core.utils.exceptions.JadxOverflowException: LoopRegionVisitor.assignOnlyInLoop endless recursion
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static <E> com.google.android.gms.internal.tapandpay.zzas<E> zza(E r13, E r14) {
        /*
            r5 = 2
            java.lang.Object[] r10 = new java.lang.Object[r5]
            r9 = 0
            r10[r9] = r13
            r4 = 1
            r10[r4] = r14
        L9:
            if (r5 == 0) goto L6e
            if (r5 == r4) goto L66
            int r6 = zza(r5)
            java.lang.Object[] r12 = new java.lang.Object[r6]
            int r13 = r6 + (-1)
            r8 = r9
            r11 = r8
            r14 = r11
        L18:
            if (r8 >= r5) goto L42
            r0 = r10[r8]
            java.lang.Object r7 = com.google.android.gms.internal.tapandpay.zzau.zza(r0, r8)
            int r3 = r7.hashCode()
            int r2 = com.google.android.gms.internal.tapandpay.zzal.zza(r3)
        L28:
            r1 = r2 & r13
            r0 = r12[r1]
            if (r0 != 0) goto L39
            int r0 = r14 + 1
            r10[r14] = r7
            r12[r1] = r7
            int r11 = r11 + r3
            r14 = r0
        L36:
            int r8 = r8 + 1
            goto L18
        L39:
            boolean r0 = r0.equals(r7)
            if (r0 != 0) goto L36
            int r2 = r2 + 1
            goto L28
        L42:
            r0 = 0
            java.util.Arrays.fill(r10, r14, r5, r0)
            if (r14 != r4) goto L50
            r1 = r10[r9]
            com.google.android.gms.internal.tapandpay.zzay r0 = new com.google.android.gms.internal.tapandpay.zzay
            r0.<init>(r1, r11)
            return r0
        L50:
            int r1 = zza(r14)
            int r0 = r6 / 2
            if (r1 >= r0) goto L5a
            r5 = r14
            goto L9
        L5a:
            if (r14 >= r4) goto L60
            java.lang.Object[] r10 = java.util.Arrays.copyOf(r10, r14)
        L60:
            com.google.android.gms.internal.tapandpay.zzaw r9 = new com.google.android.gms.internal.tapandpay.zzaw
            r9.<init>(r10, r11, r12, r13, r14)
            return r9
        L66:
            r1 = r10[r9]
            com.google.android.gms.internal.tapandpay.zzay r0 = new com.google.android.gms.internal.tapandpay.zzay
            r0.<init>(r1)
            return r0
        L6e:
            com.google.android.gms.internal.tapandpay.zzaw<java.lang.Object> r0 = com.google.android.gms.internal.tapandpay.zzaw.zza
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.tapandpay.zzas.zza(java.lang.Object, java.lang.Object):com.google.android.gms.internal.tapandpay.zzas");
    }

    boolean zza() {
        return false;
    }

    private static int zza(int i) {
        int iMax = Math.max(i, 2);
        if (iMax >= 751619276) {
            if (iMax < 1073741824) {
                return 1073741824;
            }
            throw new IllegalArgumentException("collection too large");
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (iHighestOneBit * 0.7d < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    zzas() {
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(@NullableDecl Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof zzas) && zza() && ((zzas) obj).zza() && hashCode() != obj.hashCode()) {
            return false;
        }
        return zzav.zza(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        Iterator<E> it2 = iterator();
        int i = 0;
        while (it2.hasNext()) {
            E next = it2.next();
            i = ~(~(i + (next != null ? next.hashCode() : 0)));
        }
        return i;
    }

    @Override // com.google.android.gms.internal.tapandpay.zzao
    public final zzan<E> zzc() {
        zzan<E> zzanVar = this.zza;
        if (zzanVar != null) {
            return zzanVar;
        }
        zzan<E> zzanVarZzg = zzg();
        this.zza = zzanVarZzg;
        return zzanVarZzg;
    }

    zzan<E> zzg() {
        return zzan.zza(toArray());
    }

    @Override // com.google.android.gms.internal.tapandpay.zzao, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public /* synthetic */ Iterator iterator() {
        return iterator();
    }
}
