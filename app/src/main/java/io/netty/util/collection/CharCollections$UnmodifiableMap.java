package io.netty.util.collection;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class CharCollections$UnmodifiableMap<V> implements CharObjectMap<V> {
    private Iterable<CharObjectMap$PrimitiveEntry<V>> entries;
    private Set<Map$Entry<Character, V>> entrySet;
    private Set<Character> keySet;
    private final CharObjectMap<V> map;
    private Collection<V> values;

    public CharCollections$UnmodifiableMap(CharObjectMap<V> charObjectMap) {
        this.map = charObjectMap;
    }

    public static /* synthetic */ CharObjectMap access$100(CharCollections$UnmodifiableMap charCollections$UnmodifiableMap) {
        return charCollections$UnmodifiableMap.map;
    }

    @Override // java.util.Map
    public void clear() {
        throw new UnsupportedOperationException("clear");
    }

    @Override // io.netty.util.collection.CharObjectMap
    public boolean containsKey(char c) {
        return this.map.containsKey(c);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return this.map.containsValue(obj);
    }

    @Override // io.netty.util.collection.CharObjectMap
    public Iterable<CharObjectMap$PrimitiveEntry<V>> entries() {
        Iterable<CharObjectMap$PrimitiveEntry<V>> iterable = this.entries;
        if (iterable != null) {
            return iterable;
        }
        CharCollections$UnmodifiableMap$1 charCollections$UnmodifiableMap$1 = new CharCollections$UnmodifiableMap$1(this);
        this.entries = charCollections$UnmodifiableMap$1;
        return charCollections$UnmodifiableMap$1;
    }

    @Override // java.util.Map
    public Set<Map$Entry<Character, V>> entrySet() {
        Set<Map$Entry<Character, V>> set = this.entrySet;
        if (set != null) {
            return set;
        }
        Set<Map$Entry<Character, V>> setUnmodifiableSet = Collections.unmodifiableSet(this.map.entrySet());
        this.entrySet = setUnmodifiableSet;
        return setUnmodifiableSet;
    }

    @Override // io.netty.util.collection.CharObjectMap
    public V get(char c) {
        return this.map.get(c);
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.map.isEmpty();
    }

    @Override // java.util.Map
    public Set<Character> keySet() {
        Set<Character> set = this.keySet;
        if (set != null) {
            return set;
        }
        Set<Character> setUnmodifiableSet = Collections.unmodifiableSet(this.map.keySet());
        this.keySet = setUnmodifiableSet;
        return setUnmodifiableSet;
    }

    @Override // io.netty.util.collection.CharObjectMap
    public V put(char c, V v) {
        throw new UnsupportedOperationException("put");
    }

    @Override // java.util.Map
    public void putAll(Map<? extends Character, ? extends V> map) {
        throw new UnsupportedOperationException("putAll");
    }

    @Override // io.netty.util.collection.CharObjectMap
    public V remove(char c) {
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
    public /* bridge */ /* synthetic */ Object put(Character ch, Object obj) {
        return put2(ch, obj);
    }

    @Override // java.util.Map
    public V remove(Object obj) {
        throw new UnsupportedOperationException("remove");
    }

    /* JADX INFO: renamed from: put, reason: avoid collision after fix types in other method */
    public V put2(Character ch, V v) {
        throw new UnsupportedOperationException("put");
    }
}
