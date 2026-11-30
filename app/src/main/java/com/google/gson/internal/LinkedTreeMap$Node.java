package com.google.gson.internal;

import com.huawei.hms.framework.common.ContainerUtils;
import defpackage.lj5;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class LinkedTreeMap$Node<K, V> implements Map$Entry<K, V> {
    final boolean allowNullValue;
    int height;
    final K key;
    LinkedTreeMap$Node<K, V> left;
    LinkedTreeMap$Node<K, V> next;
    LinkedTreeMap$Node<K, V> parent;
    LinkedTreeMap$Node<K, V> prev;
    LinkedTreeMap$Node<K, V> right;
    V value;

    public LinkedTreeMap$Node(boolean z, LinkedTreeMap$Node<K, V> linkedTreeMap$Node, K k, LinkedTreeMap$Node<K, V> linkedTreeMap$Node2, LinkedTreeMap$Node<K, V> linkedTreeMap$Node3) {
        this.parent = linkedTreeMap$Node;
        this.key = k;
        this.allowNullValue = z;
        this.height = 1;
        this.next = linkedTreeMap$Node2;
        this.prev = linkedTreeMap$Node3;
        linkedTreeMap$Node3.next = this;
        linkedTreeMap$Node2.prev = this;
    }

    @Override // java.util.Map$Entry
    public boolean equals(Object obj) {
        if (obj instanceof Map$Entry) {
            Map$Entry map$Entry = (Map$Entry) obj;
            K k = this.key;
            if (k != null ? k.equals(map$Entry.getKey()) : map$Entry.getKey() == null) {
                V v = this.value;
                if (v == null) {
                    if (map$Entry.getValue() == null) {
                        return true;
                    }
                } else if (v.equals(map$Entry.getValue())) {
                    return true;
                }
            }
        }
        return false;
    }

    public LinkedTreeMap$Node<K, V> first() {
        LinkedTreeMap$Node<K, V> linkedTreeMap$Node = this.left;
        while (true) {
            LinkedTreeMap$Node<K, V> linkedTreeMap$Node2 = linkedTreeMap$Node;
            LinkedTreeMap$Node<K, V> linkedTreeMap$Node3 = this;
            this = linkedTreeMap$Node2;
            if (this == null) {
                return linkedTreeMap$Node3;
            }
            linkedTreeMap$Node = this.left;
        }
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
    public int hashCode() {
        K k = this.key;
        int iHashCode = k == null ? 0 : k.hashCode();
        V v = this.value;
        return iHashCode ^ (v != null ? v.hashCode() : 0);
    }

    public LinkedTreeMap$Node<K, V> last() {
        LinkedTreeMap$Node<K, V> linkedTreeMap$Node = this.right;
        while (true) {
            LinkedTreeMap$Node<K, V> linkedTreeMap$Node2 = linkedTreeMap$Node;
            LinkedTreeMap$Node<K, V> linkedTreeMap$Node3 = this;
            this = linkedTreeMap$Node2;
            if (this == null) {
                return linkedTreeMap$Node3;
            }
            linkedTreeMap$Node = this.right;
        }
    }

    @Override // java.util.Map$Entry
    public V setValue(V v) {
        if (v == null && !this.allowNullValue) {
            lj5.a("value == null");
            return null;
        }
        V v2 = this.value;
        this.value = v;
        return v2;
    }

    public String toString() {
        return this.key + ContainerUtils.KEY_VALUE_DELIMITER + this.value;
    }

    public LinkedTreeMap$Node(boolean z) {
        this.key = null;
        this.allowNullValue = z;
        this.prev = this;
        this.next = this;
    }
}
