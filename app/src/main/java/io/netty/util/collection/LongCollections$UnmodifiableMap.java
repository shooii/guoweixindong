package io.netty.util.collection;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class LongCollections$UnmodifiableMap<V> implements LongObjectMap<V> {
    private Iterable<LongObjectMap$PrimitiveEntry<V>> entries;
    private Set<Map$Entry<Long, V>> entrySet;
    private Set<Long> keySet;
    private final LongObjectMap<V> map;
    private Collection<V> values;

    public LongCollections$UnmodifiableMap(LongObjectMap<V> longObjectMap) {
        this.map = longObjectMap;
    }

    public static /* synthetic */ LongObjectMap access$100(LongCollections$UnmodifiableMap longCollections$UnmodifiableMap) {
        return longCollections$UnmodifiableMap.map;
    }

    @Override // java.util.Map
    public void clear() {
        throw new UnsupportedOperationException("clear");
    }

    @Override // io.netty.util.collection.LongObjectMap
    public boolean containsKey(long j) {
        return this.map.containsKey(j);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return this.map.containsValue(obj);
    }

    @Override // io.netty.util.collection.LongObjectMap
    public Iterable<LongObjectMap$PrimitiveEntry<V>> entries() {
        Iterable<LongObjectMap$PrimitiveEntry<V>> iterable = this.entries;
        if (iterable != null) {
            return iterable;
        }
        LongCollections$UnmodifiableMap$1 longCollections$UnmodifiableMap$1 = new LongCollections$UnmodifiableMap$1(this);
        this.entries = longCollections$UnmodifiableMap$1;
        return longCollections$UnmodifiableMap$1;
    }

    @Override // java.util.Map
    public Set<Map$Entry<Long, V>> entrySet() {
        Set<Map$Entry<Long, V>> set = this.entrySet;
        if (set != null) {
            return set;
        }
        Set<Map$Entry<Long, V>> setUnmodifiableSet = Collections.unmodifiableSet(this.map.entrySet());
        this.entrySet = setUnmodifiableSet;
        return setUnmodifiableSet;
    }

    @Override // io.netty.util.collection.LongObjectMap
    public V get(long j) {
        return this.map.get(j);
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.map.isEmpty();
    }

    @Override // java.util.Map
    public Set<Long> keySet() {
        Set<Long> set = this.keySet;
        if (set != null) {
            return set;
        }
        Set<Long> setUnmodifiableSet = Collections.unmodifiableSet(this.map.keySet());
        this.keySet = setUnmodifiableSet;
        return setUnmodifiableSet;
    }

    @Override // io.netty.util.collection.LongObjectMap
    public V put(long j, V v) {
        throw new UnsupportedOperationException("put");
    }

    @Override // java.util.Map
    public void putAll(Map<? extends Long, ? extends V> map) {
        throw new UnsupportedOperationException("putAll");
    }

    @Override // io.netty.util.collection.LongObjectMap
    public V remove(long j) {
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
    public /* bridge */ /* synthetic */ Object put(Long l, Object obj) {
        return put2(l, obj);
    }

    @Override // java.util.Map
    public V remove(Object obj) {
        throw new UnsupportedOperationException("remove");
    }

    /* JADX INFO: renamed from: put, reason: avoid collision after fix types in other method */
    public V put2(Long l, V v) {
        throw new UnsupportedOperationException("put");
    }
}
