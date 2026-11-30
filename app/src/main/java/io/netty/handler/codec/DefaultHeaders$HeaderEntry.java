package io.netty.handler.codec;

import io.netty.util.internal.ObjectUtil;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DefaultHeaders$HeaderEntry<K, V> implements Map$Entry<K, V> {
    protected DefaultHeaders$HeaderEntry<K, V> after;
    protected DefaultHeaders$HeaderEntry<K, V> before;
    protected final int hash;
    protected final K key;
    protected DefaultHeaders$HeaderEntry<K, V> next;
    protected V value;

    public DefaultHeaders$HeaderEntry(int i, K k, V v, DefaultHeaders$HeaderEntry<K, V> defaultHeaders$HeaderEntry, DefaultHeaders$HeaderEntry<K, V> defaultHeaders$HeaderEntry2) {
        this.hash = i;
        this.key = k;
        this.value = v;
        this.next = defaultHeaders$HeaderEntry;
        this.after = defaultHeaders$HeaderEntry2;
        this.before = defaultHeaders$HeaderEntry2.before;
        pointNeighborsToThis();
    }

    public final DefaultHeaders$HeaderEntry<K, V> after() {
        return this.after;
    }

    public final DefaultHeaders$HeaderEntry<K, V> before() {
        return this.before;
    }

    @Override // java.util.Map$Entry
    public boolean equals(Object obj) {
        if (!(obj instanceof Map$Entry)) {
            return false;
        }
        Map$Entry map$Entry = (Map$Entry) obj;
        if (getKey() != null ? getKey().equals(map$Entry.getKey()) : map$Entry.getKey() == null) {
            if (getValue() == null) {
                if (map$Entry.getValue() == null) {
                    return true;
                }
            } else if (getValue().equals(map$Entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map$Entry
    public final K getKey() {
        return this.key;
    }

    @Override // java.util.Map$Entry
    public final V getValue() {
        return this.value;
    }

    @Override // java.util.Map$Entry
    public int hashCode() {
        K k = this.key;
        int iHashCode = k == null ? 0 : k.hashCode();
        V v = this.value;
        return iHashCode ^ (v != null ? v.hashCode() : 0);
    }

    public final void pointNeighborsToThis() {
        this.before.after = this;
        this.after.before = this;
    }

    public void remove() {
        DefaultHeaders$HeaderEntry<K, V> defaultHeaders$HeaderEntry = this.before;
        defaultHeaders$HeaderEntry.after = this.after;
        this.after.before = defaultHeaders$HeaderEntry;
    }

    @Override // java.util.Map$Entry
    public final V setValue(V v) {
        ObjectUtil.checkNotNull(v, "value");
        V v2 = this.value;
        this.value = v;
        return v2;
    }

    public final String toString() {
        return this.key.toString() + '=' + this.value.toString();
    }

    public DefaultHeaders$HeaderEntry(int i, K k) {
        this.hash = i;
        this.key = k;
    }

    public DefaultHeaders$HeaderEntry() {
        this.hash = -1;
        this.key = null;
        this.after = this;
        this.before = this;
    }
}
