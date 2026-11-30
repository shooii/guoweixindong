package io.netty.util.collection;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class IntCollections$EmptyMap implements IntObjectMap<Object> {
    private IntCollections$EmptyMap() {
    }

    @Override // io.netty.util.collection.IntObjectMap
    public boolean containsKey(int i) {
        return false;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return false;
    }

    @Override // io.netty.util.collection.IntObjectMap
    public Iterable<IntObjectMap$PrimitiveEntry<Object>> entries() {
        return Collections.EMPTY_SET;
    }

    @Override // java.util.Map
    public Set<Map$Entry<Integer, Object>> entrySet() {
        return Collections.EMPTY_SET;
    }

    @Override // io.netty.util.collection.IntObjectMap
    public Object get(int i) {
        return null;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return true;
    }

    @Override // java.util.Map
    public Set<Integer> keySet() {
        return Collections.EMPTY_SET;
    }

    @Override // io.netty.util.collection.IntObjectMap
    public Object put(int i, Object obj) {
        throw new UnsupportedOperationException("put");
    }

    @Override // java.util.Map
    public void putAll(Map<? extends Integer, ?> map) {
        throw new UnsupportedOperationException();
    }

    @Override // io.netty.util.collection.IntObjectMap
    public Object remove(int i) {
        return null;
    }

    @Override // java.util.Map
    public int size() {
        return 0;
    }

    @Override // java.util.Map
    public Collection<Object> values() {
        return Collections.EMPTY_LIST;
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return false;
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        return null;
    }

    @Override // java.util.Map
    public Object remove(Object obj) {
        return null;
    }

    public /* synthetic */ IntCollections$EmptyMap(IntCollections$1 intCollections$1) {
        this();
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ Object put(Integer num, Object obj) {
        return put2(num, obj);
    }

    /* JADX INFO: renamed from: put, reason: avoid collision after fix types in other method */
    public Object put2(Integer num, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public void clear() {
    }
}
