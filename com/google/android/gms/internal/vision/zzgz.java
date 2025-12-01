package com.google.android.gms.internal.vision;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzgz<K, V> extends LinkedHashMap<K, V> {
    private static final zzgz zzyy;
    private boolean zzrl;

    static {
        zzgz zzgzVar = new zzgz();
        zzyy = zzgzVar;
        zzgzVar.zzrl = false;
    }

    private zzgz() {
        this.zzrl = true;
    }

    private zzgz(Map<K, V> map) {
        super(map);
        this.zzrl = true;
    }

    public static <K, V> zzgz<K, V> zzfy() {
        return zzyy;
    }

    private final void zzga() {
        if (!this.zzrl) {
            throw new UnsupportedOperationException();
        }
    }

    private static int zzi(Object obj) {
        if (obj instanceof byte[]) {
            return zzga.hashCode((byte[]) obj);
        }
        if (obj instanceof zzgb) {
            throw new UnsupportedOperationException();
        }
        return obj.hashCode();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
        zzga();
        super.clear();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        return isEmpty() ? Collections.emptySet() : super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (this == map) {
            return true;
        }
        if (size() != map.size()) {
            return false;
        }
        for (Map.Entry<K, V> entry : entrySet()) {
            if (!map.containsKey(entry.getKey())) {
                return false;
            }
            V value = entry.getValue();
            Object obj2 = map.get(entry.getKey());
            if (!(((value instanceof byte[]) && (obj2 instanceof byte[])) ? Arrays.equals((byte[]) value, (byte[]) obj2) : value.equals(obj2))) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int iZzi = 0;
        for (Map.Entry<K, V> entry : entrySet()) {
            iZzi += zzi(entry.getValue()) ^ zzi(entry.getKey());
        }
        return iZzi;
    }

    public final boolean isMutable() {
        return this.zzrl;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final V put(K k, V v) {
        zzga();
        zzga.checkNotNull(k);
        zzga.checkNotNull(v);
        return (V) super.put(k, v);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void putAll(Map<? extends K, ? extends V> map) {
        zzga();
        for (K k : map.keySet()) {
            zzga.checkNotNull(k);
            zzga.checkNotNull(map.get(k));
        }
        super.putAll(map);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        zzga();
        return (V) super.remove(obj);
    }

    public final void zza(zzgz<K, V> zzgzVar) {
        zzga();
        if (zzgzVar.isEmpty()) {
            return;
        }
        putAll(zzgzVar);
    }

    public final void zzci() {
        this.zzrl = false;
    }

    public final zzgz<K, V> zzfz() {
        return isEmpty() ? new zzgz<>() : new zzgz<>(this);
    }
}
