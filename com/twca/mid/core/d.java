package com.twca.mid.core;

import java.util.Objects;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public interface d<T, R> {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* synthetic */ default Object a(d dVar, Object obj) {
        return apply(dVar.apply(obj));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* synthetic */ default Object b(d dVar, Object obj) {
        return dVar.apply(apply(obj));
    }

    default <V> d<T, V> andThen(final d<? super R, ? extends V> dVar) {
        Objects.requireNonNull(dVar);
        return new d() { // from class: com.twca.mid.core.d$$ExternalSyntheticLambda0
            @Override // com.twca.mid.core.d
            public final Object apply(Object obj) {
                return this.f$0.b(dVar, obj);
            }
        };
    }

    R apply(T t);

    default <V> d<V, R> compose(final d<? super V, ? extends T> dVar) {
        Objects.requireNonNull(dVar);
        return new d() { // from class: com.twca.mid.core.d$$ExternalSyntheticLambda1
            @Override // com.twca.mid.core.d
            public final Object apply(Object obj) {
                return this.f$0.a(dVar, obj);
            }
        };
    }
}
