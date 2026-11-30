package io.netty.util.collection;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class IntCollections$UnmodifiableMap<V> implements IntObjectMap<V> {
    private Iterable<IntObjectMap$PrimitiveEntry<V>> entries;
    private Set<Map$Entry<Integer, V>> entrySet;
    private Set<Integer> keySet;
    private final IntObjectMap<V> map;
    private Collection<V> values;

    public IntCollections$UnmodifiableMap(IntObjectMap<V> intObjectMap) {
        this.map = intObjectMap;
    }

    public static /* synthetic */ IntObjectMap access$100(IntCollections$UnmodifiableMap intCollections$UnmodifiableMap) {
        return intCollections$UnmodifiableMap.map;
    }

    @Override // java.util.Map
    public void clear() {
        throw new UnsupportedOperationException("clear");
    }

    @Override // io.netty.util.collection.IntObjectMap
    public boolean containsKey(int i) {
        return this.map.containsKey(i);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return this.map.containsValue(obj);
    }

    @Override // io.netty.util.collection.IntObjectMap
    public Iterable<IntObjectMap$PrimitiveEntry<V>> entries() {
        Iterable<IntObjectMap$PrimitiveEntry<V>> iterable = this.entries;
        if (iterable != null) {
            return iterable;
        }
        IntCollections$UnmodifiableMap$1 intCollections$UnmodifiableMap$1 = new IntCollections$UnmodifiableMap$1(this);
        this.entries = intCollections$UnmodifiableMap$1;
        return intCollections$UnmodifiableMap$1;
    }

    @Override // java.util.Map
    public Set<Map$Entry<Integer, V>> entrySet() {
        Set<Map$Entry<Integer, V>> set = this.entrySet;
        if (set != null) {
            return set;
        }
        Set<Map$Entry<Integer, V>> setUnmodifiableSet = Collections.unmodifiableSet(this.map.entrySet());
        this.entrySet = setUnmodifiableSet;
        return setUnmodifiableSet;
    }

    @Override // io.netty.util.collection.IntObjectMap
    public V get(int i) {
        return this.map.get(i);
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.map.isEmpty();
    }

    @Override // java.util.Map
    public Set<Integer> keySet() {
        Set<Integer> set = this.keySet;
        if (set != null) {
            return set;
        }
        Set<Integer> setUnmodifiableSet = Collections.unmodifiableSet(this.map.keySet());
        this.keySet = setUnmodifiableSet;
        return setUnmodifiableSet;
    }

    @Override // io.netty.util.collection.IntObjectMap
    public V put(int i, V v) {
        throw new UnsupportedOperationException("put");
    }

    @Override // java.util.Map
    public void putAll(Map<? extends Integer, ? extends V> map) {
        throw new UnsupportedOperationException("putAll");
    }

    @Override // io.netty.util.collection.IntObjectMap
    public V remove(int i) {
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
    public /* bridge */ /* synthetic */ Object put(Integer num, Object obj) {
        return put2(num, obj);
    }

    @Override // java.util.Map
    public V remove(Object obj) {
        throw new UnsupportedOperationException("remove");
    }

    /* JADX INFO: renamed from: put, reason: avoid collision after fix types in other method */
    public V put2(Integer num, V v) {
        throw new UnsupportedOperationException("put");
    }
}
