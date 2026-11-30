package io.netty.channel.group;

import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class DefaultChannelGroupFuture$DefaultEntry<K, V> implements Map$Entry<K, V> {
    private final K key;
    private final V value;

    public DefaultChannelGroupFuture$DefaultEntry(K k, V v) {
        this.key = k;
        this.value = v;
    }

    @Override // java.util.Map$Entry
    public K getKey() {
        return this.key;
    }

    @Override // java.util.Map$Entry
    public V getValue() {
        return this.value;
    }

    @Override // java.util.Map$Entry
    public V setValue(V v) {
        throw new UnsupportedOperationException("read-only");
    }
}
