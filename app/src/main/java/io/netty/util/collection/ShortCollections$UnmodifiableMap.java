package io.netty.util.collection;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ShortCollections$UnmodifiableMap<V> implements ShortObjectMap<V> {
    private Iterable<ShortObjectMap$PrimitiveEntry<V>> entries;
    private Set<Map$Entry<Short, V>> entrySet;
    private Set<Short> keySet;
    private final ShortObjectMap<V> map;
    private Collection<V> values;

    public ShortCollections$UnmodifiableMap(ShortObjectMap<V> shortObjectMap) {
        this.map = shortObjectMap;
    }

    public static /* synthetic */ ShortObjectMap access$100(ShortCollections$UnmodifiableMap shortCollections$UnmodifiableMap) {
        return shortCollections$UnmodifiableMap.map;
    }

    @Override // java.util.Map
    public void clear() {
        throw new UnsupportedOperationException("clear");
    }

    @Override // io.netty.util.collection.ShortObjectMap
    public boolean containsKey(short s) {
        return this.map.containsKey(s);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return this.map.containsValue(obj);
    }

    @Override // io.netty.util.collection.ShortObjectMap
    public Iterable<ShortObjectMap$PrimitiveEntry<V>> entries() {
        Iterable<ShortObjectMap$PrimitiveEntry<V>> iterable = this.entries;
        if (iterable != null) {
            return iterable;
        }
        ShortCollections$UnmodifiableMap$1 shortCollections$UnmodifiableMap$1 = new ShortCollections$UnmodifiableMap$1(this);
        this.entries = shortCollections$UnmodifiableMap$1;
        return shortCollections$UnmodifiableMap$1;
    }

    @Override // java.util.Map
    public Set<Map$Entry<Short, V>> entrySet() {
        Set<Map$Entry<Short, V>> set = this.entrySet;
        if (set != null) {
            return set;
        }
        Set<Map$Entry<Short, V>> setUnmodifiableSet = Collections.unmodifiableSet(this.map.entrySet());
        this.entrySet = setUnmodifiableSet;
        return setUnmodifiableSet;
    }

    @Override // io.netty.util.collection.ShortObjectMap
    public V get(short s) {
        return this.map.get(s);
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.map.isEmpty();
    }

    @Override // java.util.Map
    public Set<Short> keySet() {
        Set<Short> set = this.keySet;
        if (set != null) {
            return set;
        }
        Set<Short> setUnmodifiableSet = Collections.unmodifiableSet(this.map.keySet());
        this.keySet = setUnmodifiableSet;
        return setUnmodifiableSet;
    }

    @Override // io.netty.util.collection.ShortObjectMap
    public V put(short s, V v) {
        throw new UnsupportedOperationException("put");
    }

    @Override // java.util.Map
    public void putAll(Map<? extends Short, ? extends V> map) {
        throw new UnsupportedOperationException("putAll");
    }

    @Override // io.netty.util.collection.ShortObjectMap
    public V remove(short s) {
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
    public /* bridge */ /* synthetic */ Object put(Short sh, Object obj) {
        return put2(sh, obj);
    }

    @Override // java.util.Map
    public V remove(Object obj) {
        throw new UnsupportedOperationException("remove");
    }

    /* JADX INFO: renamed from: put, reason: avoid collision after fix types in other method */
    public V put2(Short sh, V v) {
        throw new UnsupportedOperationException("put");
    }
}
