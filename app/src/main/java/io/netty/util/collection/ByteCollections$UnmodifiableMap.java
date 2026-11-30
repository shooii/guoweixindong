package io.netty.util.collection;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ByteCollections$UnmodifiableMap<V> implements ByteObjectMap<V> {
    private Iterable<ByteObjectMap$PrimitiveEntry<V>> entries;
    private Set<Map$Entry<Byte, V>> entrySet;
    private Set<Byte> keySet;
    private final ByteObjectMap<V> map;
    private Collection<V> values;

    public ByteCollections$UnmodifiableMap(ByteObjectMap<V> byteObjectMap) {
        this.map = byteObjectMap;
    }

    public static /* synthetic */ ByteObjectMap access$100(ByteCollections$UnmodifiableMap byteCollections$UnmodifiableMap) {
        return byteCollections$UnmodifiableMap.map;
    }

    @Override // java.util.Map
    public void clear() {
        throw new UnsupportedOperationException("clear");
    }

    @Override // io.netty.util.collection.ByteObjectMap
    public boolean containsKey(byte b) {
        return this.map.containsKey(b);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return this.map.containsValue(obj);
    }

    @Override // io.netty.util.collection.ByteObjectMap
    public Iterable<ByteObjectMap$PrimitiveEntry<V>> entries() {
        Iterable<ByteObjectMap$PrimitiveEntry<V>> iterable = this.entries;
        if (iterable != null) {
            return iterable;
        }
        ByteCollections$UnmodifiableMap$1 byteCollections$UnmodifiableMap$1 = new ByteCollections$UnmodifiableMap$1(this);
        this.entries = byteCollections$UnmodifiableMap$1;
        return byteCollections$UnmodifiableMap$1;
    }

    @Override // java.util.Map
    public Set<Map$Entry<Byte, V>> entrySet() {
        Set<Map$Entry<Byte, V>> set = this.entrySet;
        if (set != null) {
            return set;
        }
        Set<Map$Entry<Byte, V>> setUnmodifiableSet = Collections.unmodifiableSet(this.map.entrySet());
        this.entrySet = setUnmodifiableSet;
        return setUnmodifiableSet;
    }

    @Override // io.netty.util.collection.ByteObjectMap
    public V get(byte b) {
        return this.map.get(b);
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.map.isEmpty();
    }

    @Override // java.util.Map
    public Set<Byte> keySet() {
        Set<Byte> set = this.keySet;
        if (set != null) {
            return set;
        }
        Set<Byte> setUnmodifiableSet = Collections.unmodifiableSet(this.map.keySet());
        this.keySet = setUnmodifiableSet;
        return setUnmodifiableSet;
    }

    @Override // io.netty.util.collection.ByteObjectMap
    public V put(byte b, V v) {
        throw new UnsupportedOperationException("put");
    }

    @Override // java.util.Map
    public void putAll(Map<? extends Byte, ? extends V> map) {
        throw new UnsupportedOperationException("putAll");
    }

    @Override // io.netty.util.collection.ByteObjectMap
    public V remove(byte b) {
        throw new UnsupportedOperationException("remove");
    }

    @Override // java.util.Map
    public int size() {
        return this.map.size();
    }

    @Override // java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.values;
        if (collection != null) {
            return collection;
        }
        Collection<V> collectionUnmodifiableCollection = Collections.unmodifiableCollection(this.map.values());
        this.values = collectionUnmodifiableCollection;
        return collectionUnmodifiableCollection;
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.map.containsKey(obj);
    }

    @Override // java.util.Map
    public V get(Object obj) {
        return this.map.get(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public /* bridge */ /* synthetic */ Object put(Byte b, Object obj) {
        return put2(b, obj);
    }

    @Override // java.util.Map
    public V remove(Object obj) {
        throw new UnsupportedOperationException("remove");
    }

    /* JADX INFO: renamed from: put, reason: avoid collision after fix types in other method */
    public V put2(Byte b, V v) {
        throw new UnsupportedOperationException("put");
    }
}
