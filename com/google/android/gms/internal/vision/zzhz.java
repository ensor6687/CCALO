package com.google.android.gms.internal.vision;

import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
class zzhz<K extends Comparable<K>, V> extends AbstractMap<K, V> {
    private final int zzaae;
    private List<zzig> zzaaf;
    private Map<K, V> zzaag;
    private volatile zzii zzaah;
    private Map<K, V> zzaai;
    private volatile zzic zzaaj;
    private boolean zztn;

    private zzhz(int i) {
        this.zzaae = i;
        this.zzaaf = Collections.emptyList();
        this.zzaag = Collections.emptyMap();
        this.zzaai = Collections.emptyMap();
    }

    /* synthetic */ zzhz(int i, zzia zziaVar) {
        this(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final int zza(K r5) {
        /*
            r4 = this;
            java.util.List<com.google.android.gms.internal.vision.zzig> r0 = r4.zzaaf
            int r1 = r0.size()
            int r3 = r1 + (-1)
            if (r3 < 0) goto L25
            java.util.List<com.google.android.gms.internal.vision.zzig> r0 = r4.zzaaf
            java.lang.Object r0 = r0.get(r3)
            com.google.android.gms.internal.vision.zzig r0 = (com.google.android.gms.internal.vision.zzig) r0
            java.lang.Object r0 = r0.getKey()
            java.lang.Comparable r0 = (java.lang.Comparable) r0
            int r0 = r5.compareTo(r0)
            if (r0 <= 0) goto L22
            int r0 = r1 + 1
        L20:
            int r0 = -r0
            return r0
        L22:
            if (r0 != 0) goto L25
            return r3
        L25:
            r2 = 0
        L26:
            if (r2 > r3) goto L48
            int r0 = r2 + r3
            int r1 = r0 / 2
            java.util.List<com.google.android.gms.internal.vision.zzig> r0 = r4.zzaaf
            java.lang.Object r0 = r0.get(r1)
            com.google.android.gms.internal.vision.zzig r0 = (com.google.android.gms.internal.vision.zzig) r0
            java.lang.Object r0 = r0.getKey()
            java.lang.Comparable r0 = (java.lang.Comparable) r0
            int r0 = r5.compareTo(r0)
            if (r0 >= 0) goto L43
            int r3 = r1 + (-1)
            goto L26
        L43:
            if (r0 <= 0) goto L4b
            int r2 = r1 + 1
            goto L26
        L48:
            int r0 = r2 + 1
            goto L20
        L4b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.vision.zzhz.zza(java.lang.Comparable):int");
    }

    static <FieldDescriptorType extends zzfr<FieldDescriptorType>> zzhz<FieldDescriptorType, Object> zzbo(int i) {
        return new zzia(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final V zzbq(int i) {
        zzgx();
        V v = (V) this.zzaaf.remove(i).getValue();
        if (!this.zzaag.isEmpty()) {
            Iterator<Map.Entry<K, V>> it2 = zzgy().entrySet().iterator();
            this.zzaaf.add(new zzig(this, it2.next()));
            it2.remove();
        }
        return v;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzgx() {
        if (this.zztn) {
            throw new UnsupportedOperationException();
        }
    }

    private final SortedMap<K, V> zzgy() {
        zzgx();
        if (this.zzaag.isEmpty() && !(this.zzaag instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.zzaag = treeMap;
            this.zzaai = treeMap.descendingMap();
        }
        return (SortedMap) this.zzaag;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        zzgx();
        if (!this.zzaaf.isEmpty()) {
            this.zzaaf.clear();
        }
        if (this.zzaag.isEmpty()) {
            return;
        }
        this.zzaag.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return zza((zzhz<K, V>) comparable) >= 0 || this.zzaag.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.zzaah == null) {
            this.zzaah = new zzii(this, null);
        }
        return this.zzaah;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzhz)) {
            return super.equals(obj);
        }
        zzhz zzhzVar = (zzhz) obj;
        int size = size();
        if (size != zzhzVar.size()) {
            return false;
        }
        int iZzgu = zzgu();
        if (iZzgu != zzhzVar.zzgu()) {
            return entrySet().equals(zzhzVar.entrySet());
        }
        for (int i = 0; i < iZzgu; i++) {
            if (!zzbp(i).equals(zzhzVar.zzbp(i))) {
                return false;
            }
        }
        if (iZzgu != size) {
            return this.zzaag.equals(zzhzVar.zzaag);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iZza = zza((zzhz<K, V>) comparable);
        return iZza >= 0 ? (V) this.zzaaf.get(iZza).getValue() : this.zzaag.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int iZzgu = zzgu();
        int iHashCode = 0;
        for (int i = 0; i < iZzgu; i++) {
            iHashCode += this.zzaaf.get(i).hashCode();
        }
        return this.zzaag.size() > 0 ? iHashCode + this.zzaag.hashCode() : iHashCode;
    }

    public final boolean isImmutable() {
        return this.zztn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public /* synthetic */ Object put(Object obj, Object obj2) {
        return zza((zzhz<K, V>) obj, (Comparable) obj2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        zzgx();
        Comparable comparable = (Comparable) obj;
        int iZza = zza((zzhz<K, V>) comparable);
        if (iZza >= 0) {
            return zzbq(iZza);
        }
        if (this.zzaag.isEmpty()) {
            return null;
        }
        return this.zzaag.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.zzaaf.size() + this.zzaag.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final V zza(K k, V v) {
        zzgx();
        int iZza = zza((zzhz<K, V>) k);
        if (iZza >= 0) {
            return (V) this.zzaaf.get(iZza).setValue(v);
        }
        zzgx();
        if (this.zzaaf.isEmpty() && !(this.zzaaf instanceof ArrayList)) {
            this.zzaaf = new ArrayList(this.zzaae);
        }
        int i = -(iZza + 1);
        if (i >= this.zzaae) {
            return zzgy().put(k, v);
        }
        int size = this.zzaaf.size();
        int i2 = this.zzaae;
        if (size == i2) {
            zzig zzigVarRemove = this.zzaaf.remove(i2 - 1);
            zzgy().put((Comparable) zzigVarRemove.getKey(), zzigVarRemove.getValue());
        }
        this.zzaaf.add(i, new zzig(this, k, v));
        return null;
    }

    public final Map.Entry<K, V> zzbp(int i) {
        return this.zzaaf.get(i);
    }

    public void zzci() {
        if (this.zztn) {
            return;
        }
        this.zzaag = this.zzaag.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.zzaag);
        this.zzaai = this.zzaai.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.zzaai);
        this.zztn = true;
    }

    public final int zzgu() {
        return this.zzaaf.size();
    }

    public final Iterable<Map.Entry<K, V>> zzgv() {
        return this.zzaag.isEmpty() ? zzid.zzha() : this.zzaag.entrySet();
    }

    final Set<Map.Entry<K, V>> zzgw() {
        if (this.zzaaj == null) {
            this.zzaaj = new zzic(this, null);
        }
        return this.zzaaj;
    }
}
