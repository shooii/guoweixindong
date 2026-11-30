package io.netty.handler.codec;

import io.netty.util.HashingStrategy;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DefaultHeadersImpl<K, V> extends DefaultHeaders<K, V, DefaultHeadersImpl<K, V>> {
    public DefaultHeadersImpl(HashingStrategy<K> hashingStrategy, ValueConverter<V> valueConverter, DefaultHeaders$NameValidator<K> defaultHeaders$NameValidator) {
        super(hashingStrategy, valueConverter, defaultHeaders$NameValidator);
    }

    public DefaultHeadersImpl(HashingStrategy<K> hashingStrategy, ValueConverter<V> valueConverter, DefaultHeaders$NameValidator<K> defaultHeaders$NameValidator, int i, DefaultHeaders$ValueValidator<V> defaultHeaders$ValueValidator) {
        super(hashingStrategy, valueConverter, defaultHeaders$NameValidator, i, defaultHeaders$ValueValidator);
    }
}
